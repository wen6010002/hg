//package cn.szhg.tduck.system.service.impl;
//
//import cn.hutool.core.util.ObjectUtil;
//import cn.szhg.tduck.system.entity.SysRoleEntity;
//import cn.szhg.tduck.system.service.SysRoleService;
//import com.baomidou.mybatisplus.core.toolkit.Wrappers;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.util.*;
//
///**
// * 角色 业务层处理
// *
// * @author smalljop
// */
//@Service
//@RequiredArgsConstructor
//public abstract class SysRoleServiceImpl implements SysRoleService {
//
////    private final SysRoleMapper roleMapper;
////    private final SysRoleMenuMapper roleMenuMapper;
////    private final SysUserRoleMapper userRoleMapper;
////    private final SysRoleDeptMapper roleDeptMapper;
////
////
////    @Override
////    public Page<SysRoleEntity> page(Page<SysRoleEntity> page, SysRoleEntity role) {
////        return roleMapper.selectRolePage(page, role);
////    }
////
////    /**
////     * 根据用户ID查询角色
////     *
////     * @param userId 用户ID
////     * @return 角色列表
////     */
////    @Override
////    public List<SysRoleEntity> getRolesByUserId(String userId) {
////        List<String> userRoles = roleMapper.selectRolePermissionByUserId(userId);
////        List<SysRoleEntity> roles = this.list();
////        for (SysRoleEntity role : roles) {
////            if (userRoles.contains(role.getRoleKey())) {
////                role.setFlag(true);
////                break;
////            }
////        }
////        return roles;
////    }
////
////    /**
////     * 根据用户ID查询权限
////     *
////     * @param userId 用户ID
////     * @return 权限列表
////     */
////    @Override
////    public Set<String> getRolePermissionByUserId(String userId) {
////        List<String> perms = roleMapper.selectRolePermissionByUserId(userId);
////        Set<String> permsSet = new HashSet<>();
////        for (String perm : perms) {
////            if (ObjectUtil.isNotNull(perm)) {
////                permsSet.addAll(Arrays.asList(perm.trim().split(",")));
////            }
////        }
////        return permsSet;
////    }
////
////    /**
////     * 根据用户ID获取该用户有的角色ID列表
////     *
////     * @param userId 用户ID
////     * @return 选中角色ID列表
////     */
////    @Override
////    public List<String> getRoleIdListByUserId(String userId) {
////        return roleMapper.selectRoleIdListByUserId(userId);
////    }
////
////    /**
////     * 校验角色名称是否唯一
////     *
////     * @param role 角色信息
////     * @return 结果
////     */
////    @Override
////    public String checkRoleNameUnique(SysRoleEntity role) {
////        String roleId = ObjectUtil.isNull(role.getId()) ? "-1L" : role.getId();
////        SysRoleEntity info = roleMapper.checkRoleNameUnique(role.getRoleName());
////        if (ObjectUtil.isNotNull(info) && ObjectUtil.notEqual(info.getId(), roleId)) {
////            return UserConstants.NOT_UNIQUE;
////        }
////        return UserConstants.UNIQUE;
////    }
////
////    /**
////     * 校验角色权限是否唯一
////     *
////     * @param role 角色信息
////     * @return 结果
////     */
////    @Override
////    public String checkRoleKeyUnique(SysRoleEntity role) {
////        String roleId = ObjectUtil.isNull(role.getId()) ? "-1L" : role.getId();
////        SysRoleEntity info = roleMapper.checkRoleKeyUnique(role.getRoleKey());
////        if (ObjectUtil.isNotNull(info) && ObjectUtil.notEqual(info.getId(), roleId)) {
////            return UserConstants.NOT_UNIQUE;
////        }
////        return UserConstants.UNIQUE;
////    }
////
////    /**
////     * 校验角色是否允许操作
////     *
////     * @param role 角色信息
////     */
////    @Override
////    public void checkRoleAllowed(SysRoleEntity role) {
////        if (ObjectUtil.isNotNull(role.getId()) && role.isAdmin()) {
////            throw new BaseException("不允许操作超级管理员角色");
////        }
////    }
////
////    /**
////     * 通过角色ID查询角色使用数量
////     *
////     * @param roleId 角色ID
////     * @return 结果
////     */
////    @Override
////    public Long countUserRoleByRoleId(String roleId) {
////
////        return userRoleMapper.selectCount(Wrappers.<SysUserRoleEntity>lambdaQuery().eq(SysUserRoleEntity::getRoleId, roleId));
////    }
////
////    /**
////     * 新增保存角色信息
////     *
////     * @param role 角色信息
////     * @return 结果
////     */
////    @Override
////    @Transactional(rollbackFor = Exception.class)
////    public int saveRole(SysRoleEntity role) {
////        // 新增角色信息
////        roleMapper.insert(role);
////        return insertRoleMenu(role);
////    }
////
////    /**
////     * 修改保存角色信息
////     *
////     * @param role 角色信息
////     * @return 结果
////     */
////    @Override
////    @Transactional(rollbackFor = Exception.class)
////    public int updateRole(SysRoleEntity role) {
////        // 修改角色信息
////        roleMapper.updateById(role);
////        // 删除角色与菜单关联
////        roleMenuMapper.delete(Wrappers.<SysRoleMenuEntity>lambdaQuery().eq(SysRoleMenuEntity::getRoleId, role.getId()));
////        return insertRoleMenu(role);
////    }
////
////    /**
////     * 修改角色状态
////     *
////     * @param role 角色信息
////     * @return 结果
////     */
////    @Override
////    public int updateRoleStatus(SysRoleEntity role) {
////        return roleMapper.updateById(role);
////    }
////
////    /**
////     * 修改数据权限信息
////     *
////     * @param role 角色信息
////     * @return 结果
////     */
////    @Override
////    @Transactional(rollbackFor = Exception.class)
////    public int authDataScope(SysRoleEntity role) {
////        // 修改角色信息
////        roleMapper.updateById(role);
////        // 删除角色与部门关联
////        roleDeptMapper.delete(Wrappers.<SysRoleDeptEntity>lambdaQuery().eq(SysRoleDeptEntity::getRoleId, role.getId()));
////        // 新增角色与部门的关系信息（数据权限）
////        return insertRoleDept(role);
////    }
////
////    /**
////     * 新增角色菜单信息
////     *
////     * @param role 角色对象
////     */
////    public int insertRoleMenu(SysRoleEntity role) {
////        int rows = 1;
////        // 新增用户与角色管理
////        List<SysRoleMenuEntity> list = new ArrayList<>();
////        for (String menuId : role.getMenuIds()) {
////            SysRoleMenuEntity rm = new SysRoleMenuEntity();
////            rm.setRoleId(role.getId());
////            rm.setMenuId(menuId);
////            list.add(rm);
////        }
////        if (list.size() > 0) {
////            list.forEach(roleMenuMapper::insert);
////        }
////        return rows;
////    }
////
////    /**
////     * 新增角色与部门的关系信息(数据权限)
////     *
////     * @param role 角色对象
////     */
////    public int insertRoleDept(SysRoleEntity role) {
////        int rows = 1;
////        // 新增角色与部门（数据权限）管理
////        List<SysRoleDeptEntity> list = new ArrayList<>();
////        for (String deptId : role.getDeptIds()) {
////            SysRoleDeptEntity rd = new SysRoleDeptEntity();
////            rd.setRoleId(role.getId());
////            rd.setDeptId(deptId);
////            list.add(rd);
////        }
////        if (list.size() > 0) {
////            list.forEach(roleDeptMapper::insert);
////        }
////        return rows;
////    }
////
////    /**
////     * 通过角色ID删除角色
////     *
////     * @param roleId 角色ID
////     * @return 结果
////     */
////    @Override
////    @Transactional(rollbackFor = Exception.class)
////    public int deleteRoleById(String roleId) {
////        // 删除角色与菜单关联
////        roleMenuMapper.delete(Wrappers.<SysRoleMenuEntity>lambdaQuery().eq(SysRoleMenuEntity::getRoleId, roleId));
////        // 删除角色与部门关联
////        roleDeptMapper.delete(Wrappers.<SysRoleDeptEntity>lambdaQuery().eq(SysRoleDeptEntity::getRoleId, roleId));
////        return roleMapper.deleteById(roleId);
////    }
////
////    /**
////     * 批量删除角色信息
////     *
////     * @param roleIds 需要删除的角色ID
////     * @return 结果
////     */
////    @Override
////    @Transactional(rollbackFor = Exception.class)
////    public int deleteRoleByIds(List<String> roleIds) {
////        for (String roleId : roleIds) {
////            checkRoleAllowed(new SysRoleEntity(roleId));
////            SysRoleEntity role = this.getById(roleId);
////            if (countUserRoleByRoleId(roleId) > 0) {
////                throw new BaseException(String.format("%1$s已分配,不能删除", role.getRoleName()));
////            }
////        }
////        // 删除角色与菜单关联
////        roleMenuMapper.delete(Wrappers.<SysRoleMenuEntity>lambdaQuery().in(SysRoleMenuEntity::getRoleId, roleIds));
////        // 删除角色与部门关联
////        roleDeptMapper.delete(Wrappers.<SysRoleDeptEntity>lambdaQuery().in(SysRoleDeptEntity::getRoleId, roleIds));
////        return roleMapper.deleteBatchIds(roleIds);
////    }
//
//
//    @Override
//    public Page<SysRoleEntity> page(Page<SysRoleEntity> page, SysRoleEntity role) {
//        return null;
//    }
//
//    @Override
//    public List<SysRoleEntity> getRolesByUserId(String userId) {
//        return List.of();
//    }
//
//    @Override
//    public Set<String> getRolePermissionByUserId(String userId) {
//        return Set.of();
//    }
//
//    @Override
//    public List<String> getRoleIdListByUserId(String userId) {
//        return List.of();
//    }
//
//    @Override
//    public String checkRoleNameUnique(SysRoleEntity role) {
//        return "";
//    }
//
//    @Override
//    public String checkRoleKeyUnique(SysRoleEntity role) {
//        return "";
//    }
//
//    @Override
//    public void checkRoleAllowed(SysRoleEntity role) {
//
//    }
//
//    @Override
//    public Long countUserRoleByRoleId(String roleId) {
//        return 0L;
//    }
//
//    @Override
//    public int saveRole(SysRoleEntity role) {
//        return 0;
//    }
//
//    @Override
//    public int updateRole(SysRoleEntity role) {
//        return 0;
//    }
//
//    @Override
//    public int updateRoleStatus(SysRoleEntity role) {
//        return 0;
//    }
//
//    @Override
//    public int authDataScope(SysRoleEntity role) {
//        return 0;
//    }
//
//    @Override
//    public int deleteRoleById(String roleId) {
//        return 0;
//    }
//
//    @Override
//    public int deleteRoleByIds(List<String> roleIds) {
//        return 0;
//    }
//}
