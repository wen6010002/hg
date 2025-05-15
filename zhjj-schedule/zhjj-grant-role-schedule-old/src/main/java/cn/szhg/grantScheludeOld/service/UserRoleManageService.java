package cn.szhg.grantScheludeOld.service;

import cn.szhg.grantScheludeOld.domain.constant.NoticeType;
import cn.szhg.grantScheludeOld.domain.entity.SysDept;
import cn.szhg.grantScheludeOld.domain.entity.SysUser;
import cn.szhg.grantScheludeOld.domain.entity.SysUserDept;
import cn.szhg.grantScheludeOld.domain.entity.SysUserRole;

import java.util.List;
import java.util.Map;

/**
 * 用户角色管理服务接口
 */
public interface UserRoleManageService {

    /**
     * 根据部门ID查询用户ID
     */
    List<String> getUserIdsByDeptIds(List<String> deptIds);

    /**
     * 根据部门ID查询用户-部门关系
     */
    List<SysUserDept> getUserDeptsByDeptIds(List<String> deptIds);


    /**
     * 根据角色id获取用户id
     */
    List<String> getUserIdsByRoleIds(List<String> roleIds);


    /**
     * 根据用户ID查询用户信息
     */
    List<SysUser> getUserByUserIds(List<String> userIds);

    List<SysDept> getDeptsByUserIds(List<String> id);

    /**
     * 获取所有角色ID
     */
    List<String> getAllRoleIds();

    /**
     * 根据部门名称获取第三级部门下所有的用户id
     */
    List<String> getUserIdsFromDeptAt3rdDepthByDeptNames(List<String> deptNames);
    /**
     * 根据部门名称获取二级部门下对应第三级部门下所有的用户id
     * <p>
     * key:二级部门名称 value:三级部门名称
     */
    List<String> getUserIdsFromDeptAt3rdDepthByDeptNamesAndParentDeptName(Map<String, List<String>> deptNames);

    /**
     * 为用户授予角色
     */
    void grantRolesToUsers(List<String> userIds, List<String> roleIds);

    /**
     * 为用户移除权限
     */
    void removeRolesFromUsers(List<String> userIds, List<String> roleIds);

    /**
     * 为用户授予角色（通过用户部门关系）
     */
    void grantRolesToUsersByUserDepts(List<SysUserDept> sysUserDepts, List<String> roleIds);

    /**
     * 为部门下所有用户授予角色
     */
    void grantRolesToUsersByDeptIds(List<String> deptIds, List<String> roleIds);

    /**
     * 通知用户
     */
    void noticeUsers(List<String> userIds, NoticeType type);
}