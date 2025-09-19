package cn.szhg.api.admin.service;

import cn.szhg.api.admin.request.RolePageQueryRequest;
import cn.szhg.api.admin.response.data.RoleInfo;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.PageResponse;
import cn.szhg.base.response.SingleResponse;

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
     * 获取所有角色信息
     */
    MultiResponse<String> getRoleListByType(String type);
}