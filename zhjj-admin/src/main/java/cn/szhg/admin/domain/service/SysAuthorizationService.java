package cn.szhg.admin.domain.service;

import cn.szhg.admin.domain.entity.request.AuthPermissionRequest;
import cn.szhg.admin.domain.entity.request.AuthRoleRequest;
import cn.szhg.admin.domain.entity.vo.PermissionVO;
import cn.szhg.admin.domain.entity.vo.RoleVO;
import cn.szhg.admin.domain.entity.vo.UserModelCustomVO;

import java.util.List;

public interface SysAuthorizationService {
    List<RoleVO> authRole(String userId);

    boolean authRole(AuthRoleRequest request);

    List<RoleVO> multChar();

    boolean multAuthRole(AuthRoleRequest request);

    List<UserModelCustomVO> authData(String userId);

    boolean authData(AuthRoleRequest request);

    /**
     * 获取角色已授权的权限（支持按条件筛选）
     * @param roleId 角色ID
     * @param name 权限名称（可选，模糊查询）
     * @param permit 权限标识（可选，模糊查询）
     * @param type 权限类型（可选，精确匹配）
     * @return 权限视图对象（包含筛选后的权限列表和该角色已有的权限ID列表）
     */
    PermissionVO authPermission(String roleId, String name, String permit, String type);

    /**
     * 为角色授权权限
     * @param request 授权权限请求
     * @return 是否成功
     */
    boolean authPermission(AuthPermissionRequest request);
}
