package cn.szhg.admin.domain.service;

import cn.szhg.admin.domain.entity.SysPermission;
import cn.szhg.admin.domain.entity.SysRolePermission;
import cn.szhg.api.admin.response.data.PermissionInfo;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface SysRolePermissionService extends IService<SysRolePermission> {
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
     * 更新角色权限
     *
     * @param roleId 角色ID
     * @param permissionIds 权限ID列表
     * @return 是否成功
     */
    boolean updateRolePermissions(String roleId, List<String> permissionIds);

}
