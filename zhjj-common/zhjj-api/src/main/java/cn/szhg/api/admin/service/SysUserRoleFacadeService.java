package cn.szhg.api.admin.service;

import cn.szhg.api.admin.response.data.DeptInfo;
import cn.szhg.api.admin.response.data.RoleInfo;
import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.SingleResponse;

import java.util.List;

/**
 * Description
 *
 * @author 30597
 * @since 2025-04-30 15:20
 */
public interface SysUserRoleFacadeService {


    MultiResponse<RoleInfo> getRoleInfoByUserId(String userId);

    SingleResponse<Boolean> updateUserRoles(String userId, List<String> roleIds);
}
