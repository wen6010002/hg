package cn.szhg.api.admin.service;

import cn.szhg.api.admin.response.data.RoleInfo;
import cn.szhg.base.response.SingleResponse;

/**
 * 角色服务接口
 *
 * @author 30597
 * @since 2025-04-17 14:25
 */
public interface SysRoleFacadeService {

    /**
     * 通过用户ID获取角色信息
     *
     * @param userId 用户ID
     * @return 角色信息
     */
    SingleResponse<RoleInfo> getRoleInfoByUserId(String userId);

    /**
     * 通过角色ID获取角色信息
     *
     * @param roleId 角色ID
     * @return 角色信息
     */
    SingleResponse<RoleInfo> getRoleInfoById(String roleId);
} 