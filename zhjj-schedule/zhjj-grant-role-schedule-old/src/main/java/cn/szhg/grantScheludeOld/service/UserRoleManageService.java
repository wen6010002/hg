package cn.szhg.grantScheludeOld.service;

import cn.szhg.grantScheludeOld.domain.constant.NoticeType;
import cn.szhg.grantScheludeOld.domain.entity.SysDept;
import cn.szhg.grantScheludeOld.domain.entity.SysUser;
import cn.szhg.grantScheludeOld.domain.entity.SysUserDept;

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
     * 查询派驻纪检组的用户id
     */
    List<String> getPaiZhuJiJianZuUserIds();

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
     * 为画像用户授予角色
     *
     * @param deptIds
     * @param roleIds
     */
    void grantProfileRolesToUsersByDeptIds(List<String> deptIds, List<String> roleIds);
    /**
     * 为画像用户授予角色
     *
     * @param userIds 用户id
     * @param roleIds 角色id
     */
    void grantProfileRolesToUsersByUserIds(List<String> userIds, List<String> roleIds);

    void grantAnalysisRolesToUsersByUserIds(List<String> userIds, List<String> roleIds);

    /**
     * 为分析用户授予角色
     *
     * @param deptIds
     * @param roleIds
     */
    void grantAnalysisRolesToUsersByDeptIds(List<String> deptIds, List<String> roleIds);

    /**
     * 通知用户
     */
//    void noticeUsers(List<String> userIds, NoticeType type);

    List<String> getUserIdsByUsernames(List<String> usernames);
}