package cn.szhg.api.admin.service;

import cn.szhg.api.admin.request.DeptPageQueryRequest;
import cn.szhg.api.admin.request.PermissionPageQueryRequest;
import cn.szhg.api.admin.response.data.DeptInfo;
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
public interface SysPermissionFacadeService {
    /**
     * 通过用户名获取权限信息
     *
     * @param username 用户名
     * @return 权限信息
     */
    MultiResponse<PermissionInfo> getPermissionInfoByUsername(String username);

    /**
     * 分页获取权限信息
     *
     * @param request 用户查询请求
     * @return 用户信息列表
     */
    PageResponse<PermissionInfo> pageQuery(PermissionPageQueryRequest request);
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
     * 通过权限ID获取权限信息
     *
     * @param permissionId 权限ID
     * @return 权限信息
     */
    SingleResponse<PermissionInfo> getPermissionInfoById(String permissionId);

    SingleResponse<Boolean> updateRolePermissions(String roleId, List<String> permissionIds);
}
