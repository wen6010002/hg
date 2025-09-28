package cn.szhg.profile.domain.service.lianzheng.impl;

import cn.hutool.core.collection.CollUtil;
import cn.szhg.api.admin.response.data.DeptTreeInfo;
import cn.szhg.api.admin.response.data.SysUserSynVO;
import cn.szhg.api.admin.response.data.UserNumInDeptVO;
import cn.szhg.api.admin.service.SysDeptFacadeService;
import cn.szhg.api.admin.service.SysUserFacadeService;
import cn.szhg.base.entity.TreeNode;
import cn.szhg.base.response.PageResponse;
import cn.szhg.profile.domain.constant.lianzheng.LianzhengConstant;
import cn.szhg.api.admin.request.LianzhengRequest;
import cn.szhg.profile.domain.service.lianzheng.LianzhengService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;

/**
 * 干部廉政档案-业务实现
 * 提供部门树构建、用户分页查询、部门人员统计等核心业务功能
 *
 * @author jinwuang
 */
@RequiredArgsConstructor
@Service
public class LianzhengServiceImpl implements LianzhengService {

    private final SysDeptFacadeService sysDeptFacadeService;

    private final SysUserFacadeService sysUserFacadeService;

    private final RedisTemplate<String, Object> redisTemplate;

    private static final ReentrantLock LOCK = new ReentrantLock();
    @Override
    public List<TreeNode> getDeptTree() {
        String cacheKey = LianzhengConstant.DEPT_TREE_CACHE_KEY;
        List<TreeNode> cachedData = (List<TreeNode>) redisTemplate.opsForValue().get(cacheKey);

        // 缓存命中，直接返回
        if (CollUtil.isNotEmpty(cachedData)) {
            return cachedData;
        }
        // 缓存未命中，加锁重建缓存
        LOCK.lock();
        try {
            // 双重检查：再次确认缓存是否已重建
            cachedData = (List<TreeNode>) redisTemplate.opsForValue().get(cacheKey);
            if (CollUtil.isNotEmpty(cachedData)) {
                return cachedData;
            }
            // 1. 获取全量部门列表
            List<DeptTreeInfo> allDeptList = sysDeptFacadeService.getDeptListAndNum().getDatas();
            // 2. 构建最终的树结构
            List<TreeNode> freshData = buildTree(allDeptList, LianzhengConstant.DEPT_TREE_PARENT_ID);
            // 写入缓存
            redisTemplate.opsForValue().set(cacheKey, freshData);
            System.out.println("---------------");
            System.out.println(redisTemplate.opsForValue().get(cacheKey));
            System.out.println("---------------");

            return freshData;
        } finally {
            LOCK.unlock();
        }
    }

    /**
     * 使用全量部门列表和缓存好的用户数映射，构建树（内存操作，无DB查询）
     * 递归构建部门树结构，并在节点标签中包含部门人员数量
     *
     * @param allDeptList       所有部门信息列表
     * @param parentId          父级部门ID，用于筛选当前层级的部门
     * @return 构建完成的树节点列表
     */
    private List<TreeNode> buildTree(List<DeptTreeInfo> allDeptList, String parentId) {
        return allDeptList.stream()
                .filter(dept -> Objects.equals(dept.getParentId(), parentId))
                // 按排序字段排序
                .map(dept -> {
                    TreeNode node = new TreeNode();
                    node.setId(dept.getDeptId());
                    node.setLabel(dept.getDeptName() + LianzhengConstant.LEFT_BRACKET + dept.getDeptCnt() + LianzhengConstant.RIGHT_BRACKET);
                    // 递归构建子树（仍在内存中）
                    node.setChildren(buildTree(allDeptList, dept.getDeptId()));
                    return node;
                })
                .collect(Collectors.toList());
    }


    @Override
    public Page<SysUserSynVO> queryPage(LianzhengRequest request) {
        Page<SysUserSynVO> page = new Page<>(request.getCurrent(), request.getSize());
        PageResponse<SysUserSynVO> response = sysUserFacadeService.selectMyPage(request);
        page.setRecords(response.getDatas());
        page.setTotal(response.getTotal());
        page.setPages(response.getTotalPage());
        return page;
    }

    @Override
    public UserNumInDeptVO getCountByDept(String deptId){
        return  sysUserFacadeService.getCountByDept(deptId).getData();
    }

}
