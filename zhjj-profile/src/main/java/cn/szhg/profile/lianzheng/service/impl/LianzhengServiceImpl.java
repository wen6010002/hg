package cn.szhg.profile.lianzheng.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.szhg.api.admin.response.data.DeptInfo;
import cn.szhg.api.admin.service.SysDeptFacadeService;
import cn.szhg.base.entity.TreeNode;
import cn.szhg.profile.lianzheng.domain.constant.LianzhengConstant;
import cn.szhg.profile.lianzheng.domain.entity.SysUserSyn;
import cn.szhg.profile.lianzheng.vo.UserNumInDeptVO;
import cn.szhg.profile.lianzheng.infrastructure.mysql.mapper.LianzhengMapper;
import cn.szhg.profile.lianzheng.service.LianzhengService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
    @SuppressWarnings("unchecked")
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

            // 1. 查询部门数据
            List<DeptInfo> deptList = sysDeptFacadeService.getDeptList(LianzhengConstant.DEPT_TREE_PARENT_ID).getDatas();

            // 2. 查询用户数据
            List<SysUserSyn> userList = lianzhengMapper.getUserSynList();

            // 3. 构建部门 id -> 人数 的映射
            Map<String, Integer> deptUserCountMap = new HashMap<>();
            for (DeptInfo dept : deptList) {
                deptUserCountMap.put(dept.getId(), 0);
            }

            // 4. 遍历用户，统计每个部门的人数
            for (SysUserSyn user : userList) {
                String path = user.getPath();
                if (path != null && path.contains(LianzhengConstant.SPLIT)) {
                    String[] ids = path.split(LianzhengConstant.SPLIT);
                    for (String idStr : ids) {
                        try {
                            if (deptUserCountMap.containsKey(idStr)) {
                                deptUserCountMap.put(idStr, deptUserCountMap.get(idStr) + 1);
                            }
                        } catch (NumberFormatException ignored) {
                        }
                    }
                }
            }

            // 5. 构建最终的树结构
            tree = buildTree(deptList, deptUserCountMap, LianzhengConstant.DEPT_TREE_PARENT_ID);

            // 写入缓存
            redisTemplate.opsForValue().set(cacheKey, tree);

            // 返回处理后的结果
            return tree;
        } finally {
            lock.unlock();
        }
    }

    /**
     *  构建树结构
     */
    private List<TreeNode> buildTree(List<DeptInfo> deptList, Map<String, Integer> deptUserCountMap, String parentId) {
        return deptList.stream()
                .filter(dept -> dept.getParentId() != null && dept.getParentId().equals(parentId))
                .sorted(Comparator.comparing(DeptInfo::getSort))
                .map(dept -> {
                    Integer count = deptUserCountMap.getOrDefault(dept.getId(), 0);
                    TreeNode node = new TreeNode();
                    node.setId(dept.getId());
                    node.setLabel(dept.getName() + "(" + count + "人)");
                    node.setChildren(buildTree(deptList, deptUserCountMap, dept.getId())); // 递归
                    return node;
                })
                .collect(Collectors.toList());
    }

    @Override
    public Page<SysUserSyn> getPeopleInfoByDept(Page<SysUserSyn> page, String code, String name) {
        return lianzhengMapper.selectMyPage(page, code, name);
    }

    @Override
    public UserNumInDeptVO getPeopleInfoByDeptStatics(String deptId){
        return  lianzhengMapper.getPeopleInfoByStatics(deptId);
    }

}
