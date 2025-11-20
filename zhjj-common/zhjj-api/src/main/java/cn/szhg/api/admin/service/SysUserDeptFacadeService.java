package cn.szhg.api.admin.service;

import cn.szhg.api.admin.response.data.DeptInfo;
import cn.szhg.api.admin.response.data.UserDeptInfo;
import cn.szhg.api.admin.response.data.UserDeptRelation;
import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.base.entity.TreeNode;
import cn.szhg.base.response.MultiResponse;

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


    /**
     * @param userId 用户的id
     * @return 审批结构树
     */
    MultiResponse<TreeNode> getCheckUser(String userId);

    /**
     * 获取所有用户部门关系
     * @return 用户部门关系列表
     */
    MultiResponse<UserDeptRelation> getAllUserDeptRelations();
}
