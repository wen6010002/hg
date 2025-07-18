package cn.szhg.tduck.system.service;

import cn.szhg.tduck.system.entity.SysRoleEntity;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;


import java.util.List;
import java.util.Set;

/**
 * 角色业务层
 *
 * @author smalljop
 */
public interface SysRoleService extends IService<SysRoleEntity> {

    /**
     * 分页查询
     *
     * @param page 分页
     * @param role 查询条件
     * @return 分页结果
     */
    Page<SysRoleEntity> page(Page<SysRoleEntity> page, SysRoleEntity role);

//    /**
//     * 根据用户ID查询角色列表
//     *
//     * @param userId 用户ID
//     * @return 角色列表
//     */
//    List<SysRoleEntity> getRolesByUserId(String userId);

    /**
     * 根据用户ID查询角色权限
     *
     * @param userId 用户ID
     * @return 权限列表
     */
    Set<String> getRolePermissionByUserId(String userId);

//    /**
//     * 根据用户ID获取该用户有的角色ID列表
//     *
//     * @param userId 用户ID
//     * @return 选中角色ID列表
//     */
//    List<String> getRoleIdListByUserId(String userId);
//
//    /**
//     * 校验角色名称是否唯一
//     *
//     * @param role 角色信息
//     * @return 结果
//     */
//    String checkRoleNameUnique(SysRoleEntity role);
//
//    /**
//     * 校验角色权限是否唯一
//     *
//     * @param role 角色信息
//     * @return 结果
//     */
//    String checkRoleKeyUnique(SysRoleEntity role);

//    /**
//     * 校验角色是否允许操作
//     *
//     * @param role 角色信息
//     */
//    void checkRoleAllowed(SysRoleEntity role);
//
//    /**
//     * 通过角色ID查询角色使用数量
//     *
//     * @param roleId 角色ID
//     * @return 结果
//     */
//    Long countUserRoleByRoleId(String roleId);

//    /**
//     * 新增保存角色信息
//     *
//     * @param role 角色信息
//     * @return 结果
//     */
//    int saveRole(SysRoleEntity role);
//
//    /**
//     * 修改保存角色信息
//     *
//     * @param role 角色信息
//     * @return 结果
//     */
//    int updateRole(SysRoleEntity role);
//
//    /**
//     * 修改角色状态
//     *
//     * @param role 角色信息
//     * @return 结果
//     */
//    int updateRoleStatus(SysRoleEntity role);
//
//    /**
//     * 修改数据权限信息
//     *
//     * @param role 角色信息
//     * @return 结果
//     */
//    int authDataScope(SysRoleEntity role);
//
//
//    /**
//     * 通过角色ID删除角色
//     *
//     * @param roleId 角色ID
//     * @return 结果
//     */
//    int deleteRoleById(String roleId);
//
//    /**
//     * 批量删除角色信息
//     *
//     * @param roleIds 需要删除的角色ID
//     * @return 结果
//     */
//    int deleteRoleByIds(List<String> roleIds);

}
