package cn.szhg.api.admin.service;

import cn.szhg.api.admin.request.DeptPageQueryRequest;
import cn.szhg.api.admin.response.data.DeptInfo;
import cn.szhg.api.admin.response.data.UserDeptInfo;
import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.PageResponse;
import cn.szhg.base.response.SingleResponse;

import java.util.List;

/**
 * Description
 *
 * @author 30597
 * @since 2025-04-30 15:20
 */
public interface SysUserDeptFacadeService {

    MultiResponse<DeptInfo> getDeptsByUserId(String userId);

    MultiResponse<UserInfo> getUsersByDeptId(String deptId);


    MultiResponse<UserDeptInfo> getUserDeptsByDeptIds(List<String> deptIds);

}
