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
     * 通过用户ID获取权限信息
     *
     * @param userId 用户ID
     * @return 权限信息
     */
    MultiResponse<PermissionInfo> getPermissionInfoByUserId(String userId);

    /**
     * 通过角色ID获取权限信息
     *
     * @param roleId 角色ID
     * @return 权限信息
     */
    MultiResponse<PermissionInfo> getPermissionInfoByRoleId(String roleId);

    /**
     * 更新用户权限信息
     * @param roleId 角色信息
     * @param permissionIds 权限id
     * @return 是否成功
     */
    SingleResponse<Boolean> updateRolePermissions(String roleId, List<String> permissionIds);
}
