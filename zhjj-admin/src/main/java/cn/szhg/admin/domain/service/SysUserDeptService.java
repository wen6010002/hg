package cn.szhg.admin.domain.service;

import cn.szhg.admin.domain.entity.SysDept;
import cn.szhg.admin.domain.entity.SysUser;
import cn.szhg.admin.domain.entity.SysUserDept;
import cn.szhg.api.admin.response.data.UserDeptRelation;
import cn.szhg.base.entity.TreeNode;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author 30597
* @description 针对表【sys_user_dept(用户-部门表)】的数据库操作Service
* @createDate 2025-04-14 10:40:01
*/
public interface SysUserDeptService extends IService<SysUserDept> {

    /**
     * 根据用户ID获取部门列表
     *
     * @param userId 用户ID
     * @return 部门列表
     */
    List<SysDept> getDeptsByUserId(String userId);

    /**
     * 根据部门ID获取用户列表
     *
     * @param deptId 部门ID
     * @return 用户列表
     */
    List<SysUser> getUsersByDeptId(String deptId);

    /**
     * 根据部门ID列表获取用户-部门信息
     *
     * @param deptIds 部门ID列表
     * @return 用户-部门信息列表
     */
    List<SysUserDept> getUserDeptsByDeptIds(List<String> deptIds);

    /**
     * @param userId 用户的id
     * @return 审批结构树
     */
    List<TreeNode> getCheckUser(String userId);

    /**
     * 获取所有用户-部门信息
     * @return 用户-部门信息列表
     */
    List<UserDeptRelation> getAllUserDeptRelations();

    List<String> getUserIdsByDeptId(String deptId);

    List<UserDeptRelation> getAllUsersWithDept();
}
