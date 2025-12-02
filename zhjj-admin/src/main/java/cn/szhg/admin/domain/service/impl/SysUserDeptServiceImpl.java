package cn.szhg.admin.domain.service.impl;

import cn.szhg.admin.domain.constant.CacheNameConstant;
import cn.szhg.admin.domain.entity.SysDept;
import cn.szhg.admin.domain.entity.SysUser;
import cn.szhg.admin.domain.entity.SysUserDept;
import cn.szhg.admin.domain.service.SysUserDeptService;
import cn.szhg.admin.infrastructure.mysql.mapper.SysDeptMapper;
import cn.szhg.admin.infrastructure.mysql.mapper.SysUserDeptMapper;
import cn.szhg.admin.infrastructure.mysql.mapper.SysUserMapper;
import cn.szhg.api.admin.response.data.UserDeptRelation;
import cn.szhg.base.entity.TreeNode;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * @author 30597
 * @description 针对表【sys_user_dept(用户-部门表)】的数据库操作Service实现
 * @createDate 2025-04-14 10:40:01
 */
@Service
@RequiredArgsConstructor
public class SysUserDeptServiceImpl extends ServiceImpl<SysUserDeptMapper, SysUserDept> implements SysUserDeptService {

    private final SysDeptMapper sysDeptMapper;

    private final SysUserMapper sysUserMapper;

    private final SysUserDeptMapper sysUserDeptMapper;

    @Override
    public List<SysDept> getDeptsByUserId(String userId) {
        List<String> deptIds=this.lambdaQuery()
                .eq(SysUserDept::getUserId, userId)
                .select(SysUserDept::getDeptId)
                .list()
                .stream()
                .map(SysUserDept::getDeptId)
                .toList();
        if (deptIds.isEmpty()) {
            return new ArrayList<>();
        }
        return sysDeptMapper.selectBatchIds(deptIds);
    }
    @Override
    public List<SysUser> getUsersByDeptId(String deptId) {
        List<String> userIds=this.lambdaQuery()
                .eq(SysUserDept::getDeptId, deptId)
                .select(SysUserDept::getUserId)
                .list()
                .stream()
                .map(SysUserDept::getUserId)
                .toList();
        if (userIds.isEmpty()) {
            return new ArrayList<>();
        }
        return sysUserMapper.selectBatchIds(userIds);
    }

    @Override
    public List<SysUserDept> getUserDeptsByDeptIds(List<String> deptIds) {
        if (deptIds == null || deptIds.isEmpty()) {
            return new ArrayList<>();
        }
        LambdaQueryWrapper<SysUserDept> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(SysUserDept::getDeptId, deptIds);
        return baseMapper.selectList(queryWrapper);
    }

    @Override
    public List<TreeNode> getCheckUser(String userId) {
        // 1. 查询当前用户
        SysUser currentUser = sysUserMapper.selectById(userId);
        if (currentUser == null) {
            return new ArrayList<>();
        }

        // 2. 获取用户所属的所有部门
        List<SysDept> userDepts = sysDeptMapper.getByUserId(userId);
        if (userDepts.isEmpty()) {
            return new ArrayList<>();
        }

        // 用于按 parentDept 聚合
        Map<String, TreeNode> parentDeptMap = new LinkedHashMap<>();

        for (SysDept dept : userDepts) {
            // 查询用户在该部门的排序
            SysUserDept userDeptRel = sysUserDeptMapper.getByUserIdAndDeptId(userId, dept.getId());
            Integer userSort = userDeptRel != null ? userDeptRel.getUserSort() : null;
            boolean isLeader = Integer.valueOf(1).equals(userSort);

            // 获取上级部门（parent）
            String parentId = dept.getParentId();
            if (parentId == null) {
                continue;
            }

            SysDept parentDept = sysDeptMapper.selectById(parentId);
            if (parentDept == null) continue;

            // 确保 parentDept 在 map 中
            if (!parentDeptMap.containsKey(parentId)) {
                TreeNode parentTreeNode = new TreeNode();
                parentTreeNode.setId(parentDept.getId());
                parentTreeNode.setLabel(parentDept.getName());
                parentTreeNode.setType(CacheNameConstant.TREE_NODE_TYPE_DEPT);
                parentTreeNode.setChildren(new ArrayList<>());
                parentDeptMap.put(parentId, parentTreeNode);
            }
            TreeNode parentTreeNode = parentDeptMap.get(parentId);

            if (!isLeader) {
                // 普通员工：只看自己所在部门的领导
                List<SysUser> leaders = sysUserDeptMapper.getUsersByDeptIdAndSort(dept.getId(), 1);
                TreeNode deptNode = findOrCreateDeptNode(parentTreeNode, dept);
                addUserNodes(deptNode, leaders);
            } else {
                // 部门领导：两个分支

                // 分支1：上级部门下排名第一的子部门的所有人
                List<SysDept> siblingDepts = sysDeptMapper.selectList(
                        new LambdaQueryWrapper<SysDept>()
                                .eq(SysDept::getParentId, parentId)
                                .orderByAsc(SysDept::getSort)
                );

                if (!siblingDepts.isEmpty()) {
                    SysDept topDept = siblingDepts.getFirst();
                    TreeNode topDeptNode = findOrCreateDeptNode(parentTreeNode, topDept);

                    // 查询 topDept 下的所有用户
                    List<SysUser> topDeptUsers = getUsersByDeptId(topDept.getId());

                    // 判断是否包含当前用户
                    boolean containsSelf = topDeptUsers.stream()
                            .anyMatch(user -> userId.equals(user.getId()));

                    if (containsSelf) {
                        // 如果包含自己：只显示自己
                        TreeNode selfNode = new TreeNode(currentUser.getId(), currentUser.getRealname(), CacheNameConstant.TREE_NODE_TYPE_USER, null);
                        topDeptNode.getChildren().clear();
                        topDeptNode.getChildren().add(selfNode);
                    } else {
                        // 不包含自己：显示所有人
                        addUserNodes(topDeptNode, topDeptUsers);
                    }
                }

                // 分支2：自己所在部门，只显示自己
                TreeNode selfDeptNode = findOrCreateDeptNode(parentTreeNode, dept);
                // 只添加自己
                TreeNode selfNode = new TreeNode(currentUser.getId(), currentUser.getRealname(), CacheNameConstant.TREE_NODE_TYPE_USER, null);
                boolean exists = selfDeptNode.getChildren().stream()
                        .anyMatch(n -> n.getId().equals(selfNode.getId()));
                if (!exists) {
                    selfDeptNode.getChildren().add(selfNode);
                }
            }
        }

        return filterEmptyDeptNodes(new ArrayList<>(parentDeptMap.values()));
    }

    @Override
    public List<UserDeptRelation> getAllUserDeptRelations() {
        return sysUserDeptMapper.getAllUserDeptRelations();
    }

    @Override
    public List<String> getUserIdsByDeptId(String deptId) {
        return this.list(
                new LambdaQueryWrapper<SysUserDept>()
                        .eq(SysUserDept::getDeptId, deptId)
        ).stream().map(SysUserDept::getUserId).toList();
    }

    @Override
    public List<UserDeptRelation> getAllUsersWithDept() {
        return sysUserDeptMapper.getAllUserDeptRelations();
    }


    // 工具方法：查找或创建部门节点
    private TreeNode findOrCreateDeptNode(TreeNode parentTreeNode, SysDept dept) {
        return parentTreeNode.getChildren().stream()
                .filter(n -> dept.getId().equals(n.getId()))
                .findFirst()
                .orElseGet(() -> {
                    TreeNode node = new TreeNode(dept.getId(), dept.getName(), CacheNameConstant.TREE_NODE_TYPE_DEPT, new ArrayList<>());
                    parentTreeNode.getChildren().add(node);
                    return node;
                });
    }

    // 工具方法：向部门节点添加用户（去重）
    private void addUserNodes(TreeNode deptNode, List<SysUser> users) {
        for (SysUser user : users) {
            boolean exists = deptNode.getChildren().stream()
                    .anyMatch(u -> u.getId().equals(user.getId()));
            if (!exists) {
                TreeNode userNode = new TreeNode(user.getId(), user.getRealname(), CacheNameConstant.TREE_NODE_TYPE_USER, null);
                deptNode.getChildren().add(userNode);
            }
        }
    }

    /**
     * 清理 TreeNode 列表：移除所有 children 为空的部门节点（递归）
     */
    private List<TreeNode> filterEmptyDeptNodes(List<TreeNode> nodes) {
        if (nodes == null) return null;

        List<TreeNode> result = new ArrayList<>();
        for (TreeNode node : nodes) {
            if (CacheNameConstant.TREE_NODE_TYPE_DEPT.equals(node.getType()) && node.getChildren() != null) {
                // 递归清理子节点
                List<TreeNode> filteredChildren = filterEmptyDeptNodes(node.getChildren());
                // 清理后如果还有子节点，则保留该部门节点
                if (!filteredChildren.isEmpty()) {
                    TreeNode newNode = new TreeNode();
                    newNode.setId(node.getId());
                    newNode.setLabel(node.getLabel());
                    newNode.setType(node.getType());
                    newNode.setChildren(filteredChildren);
                    result.add(newNode);
                }
                // 如果清理后无子节点，则不加入 result（即丢弃该 dept）
            } else {
                // 非 dept 节点（如 user），或 children 为 null，直接保留（但 user 不应有 children）
                result.add(node);
            }
        }
        return result;
    }
}




