package cn.szhg.api.admin.service;

import cn.szhg.api.admin.request.PermissionPageQueryRequest;
import cn.szhg.api.admin.response.data.PermissionInfo;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.PageResponse;
import cn.szhg.base.response.SingleResponse;

import java.util.List;

/**
 * 权限服务接口
 *
 * @author 30597
 * @since 2025-04-18 14:25
 */
public interface SysRolePermissionFacadeService {
    /**
     * 根据用户ID获取该用户拥有的所有权限信息
     * <p>
     * 通过用户ID查询用户关联的所有角色，并汇总这些角色的权限集合。
     * 返回用户最终拥有的权限列表（已去重）。
     * 用于权限验证、权限展示等场景。
     * </p>
     *
     * @param userId 用户唯一标识ID，不能为空
     * @return 包含权限信息列表的响应对象
     *         返回用户通过角色继承获得的所有权限，已去重
     * @apiNote 权限来源：用户 → 角色 → 权限的级联查询结果
     * @since 2025-04-18
     */
    MultiResponse<PermissionInfo> getPermissionInfoByUserId(String userId);

    /**
     * 根据角色ID获取该角色配置的所有权限信息
     * <p>
     * 查询指定角色直接关联的权限列表。
     * 用于角色权限管理、权限配置回显等场景。
     * </p>
     *
     * @param roleId 角色唯一标识ID，不能为空
     * @return 包含权限信息列表的响应对象
     *         返回角色关联的所有权限
     * @apiNote 用于角色管理模块的权限配置功能
     * @since 2025-04-18
     */
    MultiResponse<PermissionInfo> getPermissionInfoByRoleId(String roleId);

    /**
     * 更新角色的权限配置（批量设置）
     * <p>
     * 为指定角色重新分配权限，覆盖该角色原有的所有权限配置。
     * 操作流程：
     * <ol>
     *   <li>删除该角色现有的所有权限关联</li>
     *   <li>批量插入新的角色-权限关联关系</li>
     * </ol>
     * 该操作具有事务性，要么全部成功，要么全部失败。
     * </p>
     *
     * @param roleId        角色唯一标识ID，不能为空
     * @param permissionIds 权限ID列表，可以为空（表示清空该角色的所有权限）
     * @return 包含操作结果的响应对象
     *         返回true表示更新成功，false表示更新失败
     * @apiNote 用于角色管理页面的权限分配功能，操作具有事务性
     * @since 2025-04-18
     */
    SingleResponse<Boolean> updateRolePermissions(String roleId, List<String> permissionIds);
}
