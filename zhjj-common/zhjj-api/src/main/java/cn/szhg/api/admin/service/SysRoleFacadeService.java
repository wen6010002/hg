package cn.szhg.api.admin.service;

import cn.szhg.api.admin.request.RolePageQueryRequest;
import cn.szhg.api.admin.response.data.RoleInfo;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.PageResponse;
import cn.szhg.base.response.SingleResponse;

import java.util.List;

/**
 * 角色服务接口
 *
 * @author 30597
 * @since 2025-04-17 14:25
 */
public interface SysRoleFacadeService {

    /**
     * 通过角色ID获取角色信息
     *
     * @param roleId 角色ID
     * @return 角色信息
     */
    SingleResponse<RoleInfo> getRoleInfoById(String roleId);

    /**
     * 分页获取角色信息
     *
     * @param request 用户查询请求
     * @return 用户信息列表
     */
    PageResponse<RoleInfo> pageQuery(RolePageQueryRequest request);

    /**
     * 通过用户ID获取角色信息
     *
     * @param userId 用户ID
     * @return 角色信息
     */
    MultiResponse<RoleInfo> getRoleInfoByUserId(String userId);

    /**
     * 通过用户名获取角色信息
     *
     * @param username 用户名
     * @return 角色信息
     */
    MultiResponse<RoleInfo> getRoleInfoByUsername(String username);

    /**
     * 更新用户角色
     *
     * @param userId 用户ID
     * @param roleIds 角色ID列表
     * @return 是否成功
     */
    SingleResponse<Boolean> updateUserRoles(String userId, List<String> roleIds);
}