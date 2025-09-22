package cn.szhg.profile.domain.service.lianzheng.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.api.admin.response.data.DeptInfo;
import cn.szhg.api.admin.service.SysDeptFacadeService;
import cn.szhg.base.entity.TreeNode;
import cn.szhg.profile.domain.constant.lianzheng.LianzhengConstant;
import cn.szhg.profile.vo.lianzheng.SysUserSynVO;
import cn.szhg.profile.infrastructure.mysql.mapper.LianzhengMapper;
import cn.szhg.profile.domain.service.lianzheng.LianzhengService;
import cn.szhg.profile.vo.lianzheng.UserNumInDeptVO;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;

/**
 * 干部廉政档案-业务实现
 *
 * @author jinwuang
 */
@RequiredArgsConstructor
@Service
public class LianzhengServiceImpl implements LianzhengService {

    private final RedisTemplate<String, Object> redisTemplate;

    private final LianzhengMapper lianzhengMapper;

    private static final ReentrantLock lock = new ReentrantLock();

    private final SysDeptFacadeService sysDeptFacadeService;

    @Override
    public List<TreeNode> getDeptTree() {
        String cacheKey = LianzhengConstant.DEPT_TREE_CACHE_KEY;
        List<TreeNode> tree = (List<TreeNode>) redisTemplate.opsForValue().get(cacheKey);
        // 缓存命中，直接返回
        if (CollUtil.isNotEmpty(tree)) {
            return tree;
        }
        // 缓存未命中，加锁重建缓存
        lock.lock();  // 获取锁
        try {
            // 双重检查：再次确认缓存是否已重建
            tree = (List<TreeNode>) redisTemplate.opsForValue().get(cacheKey);
            if (CollUtil.isNotEmpty(tree)) {
                return tree;
            }

            // 查询用户数据
            List<SysUserSynVO> userList = lianzhengMapper.getUserSynList();

            // 4. 遍历用户，统计每个部门的人数
            Map<String, Integer> deptUserCountMap = new HashMap<>();
            for (SysUserSynVO user : userList) {
                String path = user.getPath();
                if (path != null && path.contains(LianzhengConstant.SPLIT)) {
                    String[] ids = path.split(LianzhengConstant.SPLIT);
                    for (String idStr : ids) {
                        if(StrUtil.isNotBlank(idStr)){
                            deptUserCountMap.put(idStr, deptUserCountMap.getOrDefault(idStr, 0) + 1);
                        }
                    }
                }
            }
            List<DeptInfo> allDeptList = sysDeptFacadeService.getDeptList().getDatas();

            // 5. 构建最终的树结构
            tree = buildTree(allDeptList, deptUserCountMap, LianzhengConstant.DEPT_TREE_PARENT_ID);

            // 写入缓存
            redisTemplate.opsForValue().set(cacheKey, tree);

            // 返回处理后的结果
            return tree;
        } finally {
            lock.unlock();
        }
    }
    /**
     * 使用全量部门列表和缓存好的用户数映射，构建树（内存操作，无DB查询）
     */
    private List<TreeNode> buildTree(List<DeptInfo> allDeptList, Map<String, Integer> deptUserCountMap, String parentId) {
        return allDeptList.stream()
                .filter(dept -> Objects.equals(dept.getParentId(), parentId))
                .sorted(Comparator.comparing(DeptInfo::getSort)) // 按排序字段排序
                .map(dept -> {
                    TreeNode node = new TreeNode();
                    node.setId(dept.getId());
                    Integer count = deptUserCountMap.getOrDefault(dept.getId(), 0);
                    node.setLabel(dept.getName() + "(" + count + "人)");
                    // 递归构建子树（仍在内存中）
                    node.setChildren(buildTree(allDeptList, deptUserCountMap, dept.getId()));
                    return node;
                })
                .collect(Collectors.toList());
    }


    @Override
    public Page<SysUserSynVO> queryPage(Page<SysUserSynVO> page, String code, String name) {
        return lianzhengMapper.selectMyPage(page, code, name);
    }

    @Override
    public UserNumInDeptVO getCountByDept(String deptId){
        return  lianzhengMapper.getPeopleInfoByStatics(deptId);
    }

}
