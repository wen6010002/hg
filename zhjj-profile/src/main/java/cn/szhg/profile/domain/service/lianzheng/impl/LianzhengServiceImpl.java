package cn.szhg.profile.domain.service.lianzheng.impl;

import cn.hutool.core.collection.CollUtil;
import cn.szhg.api.admin.request.LianzhengRequest;
import cn.szhg.api.admin.response.data.*;
import cn.szhg.api.admin.service.SysDeptFacadeService;
import cn.szhg.api.admin.service.SysUserDeptFacadeService;
import cn.szhg.api.admin.service.SysUserFacadeService;
import cn.szhg.base.entity.TreeNode;
import cn.szhg.base.response.PageResponse;
import cn.szhg.profile.domain.constant.lianzheng.LianzhengConstant;
import cn.szhg.profile.domain.service.lianzheng.LianzhengService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.*;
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

    private final SysUserDeptFacadeService sysUserDeptFacadeService;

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

        // 缓存未命中，加锁重建
        LOCK.lock();
        try {
            // 双重检查
            cachedData = (List<TreeNode>) redisTemplate.opsForValue().get(cacheKey);
            if (CollUtil.isNotEmpty(cachedData)) {
                return cachedData;
            }

            // 1. 获取全量部门列表
            List<DeptInfo> allDeptList = sysDeptFacadeService.getDeptList().getDatas();

            // 2. 获取所有用户-部门关系，构建 deptId -> userId Set 映射
            List<UserDeptRelation> userDeptList = sysUserDeptFacadeService.getAllUserDeptRelations().getDatas();

            Map<String, Set<String>> deptToUserIdsMap = userDeptList.stream()
                    .filter(relation ->relation != null && relation.getDeptId() != null && relation.getUserId() != null)
                    .collect(Collectors.groupingBy(
                            UserDeptRelation::getDeptId,
                            Collectors.mapping(UserDeptRelation::getUserId, Collectors.toSet())
                    ));

            // 3. 构建带去重统计的树
            List<TreeNode> freshData = buildTreeWithUserCount(allDeptList, LianzhengConstant.DEPT_TREE_PARENT_ID, deptToUserIdsMap);

            // 4. 写入缓存
            redisTemplate.opsForValue().set(cacheKey, freshData);

            return freshData;
        } finally {
            LOCK.unlock();
        }
    }

    /**
     * 构建带有用户数量统计的部门树结构
     * 该方法会递归遍历所有部门，构建部门树，并统计每个部门及其子部门下的用户数量，
     * 同时会进行剪枝操作，只保留有用户或有有效子节点的部门节点
     *
     * @param allDeptList      所有部门信息列表
     * @param parentId         父级部门ID，用于筛选当前层级的部门
     * @param deptToUserIdsMap 部门ID到用户ID集合的映射关系
     * @return 包含用户数量统计的部门树节点列表
     */
    private List<TreeNode> buildTreeWithUserCount(
            List<DeptInfo> allDeptList,
            String parentId,
            Map<String, Set<String>> deptToUserIdsMap) {

        List<TreeNode> validNodes = new ArrayList<>();

        for (DeptInfo dept : allDeptList) {
            if (!Objects.equals(dept.getParentId(), parentId)) {
                continue;
            }

            // 递归构建子树（先深入）
            List<TreeNode> childNodes = buildTreeWithUserCount(allDeptList, dept.getId(), deptToUserIdsMap);

            // 收集当前部门及其子部门下的所有用户（用于统计）
            Set<String> allUserIds = new HashSet<>();
            collectUserIdsUnderDept(dept.getId(), allDeptList, deptToUserIdsMap, allUserIds);
            int totalCount = allUserIds.size();

            // 判断是否保留当前节点
            // 条件：自己有人，或者有子节点被保留（说明下属有有效数据）
            boolean hasUsers = totalCount > 0;
            boolean hasValidChildren = !childNodes.isEmpty();

            if (hasUsers || hasValidChildren) {
                TreeNode node = new TreeNode();
                node.setId(dept.getId());
                node.setLabel(dept.getName() + LianzhengConstant.LEFT_BRACKET + totalCount + LianzhengConstant.RIGHT_BRACKET);
                node.setChildren(childNodes);
                validNodes.add(node);
            }
            // else: 无人且无有效子节点 → 跳过（剪枝）
        }

        return validNodes;
    }

    /**
     * 递归收集指定部门及其所有子部门下的用户ID（自动去重）
     */
    private void collectUserIdsUnderDept(
            String deptId,
            List<DeptInfo> allDeptList,
            Map<String, Set<String>> deptToUserIdsMap,
            Set<String> result) {

        // 添加当前部门的用户
        Set<String> directUsers = deptToUserIdsMap.getOrDefault(deptId, Collections.emptySet());
        result.addAll(directUsers);

        // 递归处理子部门
        for (DeptInfo child : allDeptList) {
            if (Objects.equals(child.getParentId(), deptId)) {
                collectUserIdsUnderDept(child.getId(), allDeptList, deptToUserIdsMap, result);
            }
        }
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
    public UserNumInDeptVO getCountByDept(String deptId) {
        return sysUserFacadeService.getCountByDept(deptId).getData();
    }

}
