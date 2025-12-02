package cn.szhg.admin.domain.service;

import cn.szhg.admin.domain.entity.SysUserRole;
import cn.szhg.api.admin.response.data.RoleInfo;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author 30597
* @description 针对表【sys_user_role】的数据库操作Service
* @createDate 2025-04-17 10:40:29
*/
public interface SysUserRoleService extends IService<SysUserRole> {
    /**
     * 根据用户ID获取角色列表
     *
     * @param userId 用户ID
     * @return 角色列表
     */
    List<RoleInfo> getRolesByUserId(String userId);

    List<String> getRolesIdsByUserId(String userId);

    /**
     * 更新用户角色
     *
     * @param userId 用户ID
     * @param roleIds 角色ID列表
     * @return 是否成功
     */
    boolean updateUserRoles(String userId, List<String> roleIds);

} 