package cn.szhg.admin.domain.service;

import cn.szhg.admin.domain.entity.SysPermission;
import cn.szhg.api.admin.request.PermissionPageQueryRequest;
import cn.szhg.api.admin.response.data.PermissionInfo;
import cn.szhg.base.response.PageResponse;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * 权限表 服务接口
 */
public interface SysPermissionService extends IService<SysPermission> {


    /**
     * 根据角色ID获取权限列表
     *
     * @param roleId 角色ID
     * @return 权限列表
     */
    List<PermissionInfo> getPermissionsByRoleId(String roleId);

    /**
     * 根据用户ID获取权限列表
     *
     * @param userId 用户ID
     * @return 权限列表
     */
    List<PermissionInfo> getPermissionsByUserId(String userId);

    /**
     * 根据用户名获取权限列表
     *
     * @param username 用户名
     * @return 权限列表
     */
    List<PermissionInfo> getPermissionsByUsername(String username);

    /**
     * 分页查询权限信息
     *
     * @param request 查询请求
     * @return 分页结果
     */
    PageResponse<PermissionInfo> pageQuery(PermissionPageQueryRequest request);
    /**
     * 更新角色权限
     *
     * @param roleId 角色ID
     * @param permissionIds 权限ID列表
     * @return 是否成功
     */
    boolean updateRolePermissions(String roleId, List<String> permissionIds);
}