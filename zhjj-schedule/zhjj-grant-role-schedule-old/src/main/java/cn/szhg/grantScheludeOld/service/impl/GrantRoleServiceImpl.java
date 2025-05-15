package cn.szhg.grantScheludeOld.service.impl;

import cn.szhg.grantScheludeOld.config.GrantConfig;
import cn.szhg.grantScheludeOld.domain.constant.DeptRoleConstant;
import cn.szhg.grantScheludeOld.domain.constant.GrantRuleConstant;
import cn.szhg.grantScheludeOld.domain.constant.NoticeType;
import cn.szhg.grantScheludeOld.domain.entity.SysUserDept;
import cn.szhg.grantScheludeOld.domain.entity.SysUserRole;
import cn.szhg.grantScheludeOld.infrastructure.mysql.mapper.SysUserRoleMapper;
import cn.szhg.grantScheludeOld.service.GrantRoleService;
import cn.szhg.grantScheludeOld.service.UserRoleManageService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
public class GrantRoleServiceImpl implements GrantRoleService {

    @Autowired
    private SysUserRoleMapper sysUserRoleMapper;

    @Autowired
    private GrantConfig grantConfig;


    @Autowired
    private UserRoleManageService userRoleManageService;

    /**
     * 执行授权操作
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void executeGrant() {
        try {
            log.info("============================>开始执行授权操作");
            // 1. 清除除党廉使用角色外的所有用户角色关系
            clearUserRolesExceptDangLian();

            //2. 处理基础授权
            //2.1 监察室/信息数据监督科授权
            grantJianChaShiXinXiGrant();

            //2.2 监察室/案件管理科授权
            grantJianChaShiAnjianGrant();

            //2.3 监察室/派驻监督科授权
            userRoleManageService.grantRolesToUsersByDeptIds(DeptRoleConstant.DEPT_JCS_PAIZHU, List.of(DeptRoleConstant.ROLE_PAIZHU));

            //2.4 监察室/办案科授权
            userRoleManageService.grantRolesToUsersByDeptIds(DeptRoleConstant.DEPT_JCS_BAAN, List.of(DeptRoleConstant.ROLE_BAAN));
            //2.5 监察室/主任授权
            grantJianChaShiLeaderGrant();

            //3. 授予巡查填报权限角色权限
            grantXunChaTianBaoRole();

            // 4. 授予巡查审批权限角色权限
            grantXunChaShenPiRole();

            // 5. 处理党廉使用角色特殊规则
            processDangLianSpecialRule();

            // 6. 处理深大管理员授权
            grantShenDaAdmin();

            log.info("<=======================================授权操作执行完成");
        } catch (Exception e) {
            log.error("授权操作执行失败", e);
            throw e;
        }
    }


    /**
     * 清除除党廉使用角色外的所有用户角色关系
     */
    private void clearUserRolesExceptDangLian() {
        // 获取党廉使用角色的ID
        String dangLianRoleId = DeptRoleConstant.ROLE_DANGLIAN;

        // 删除除党廉使用角色外的所有用户角色关系
        LambdaQueryWrapper<SysUserRole> wrapper = new LambdaQueryWrapper<>();
        wrapper.ne(SysUserRole::getRoleId, dangLianRoleId);
        sysUserRoleMapper.delete(wrapper);
    }

    /**
     * 处理监察室/信息数据监督科授权
     */
    private void grantJianChaShiXinXiGrant() {
        List<SysUserDept> userDepts = userRoleManageService.getUserDeptsByDeptIds(List.of(DeptRoleConstant.DEPT_JCS_XINXI));
        //1.为全部任务授予信息数据监督科角色
        userRoleManageService.grantRolesToUsersByUserDepts(userDepts, List.of(DeptRoleConstant.ROLE_XINXI));

        //2 .给前2名用户授予管理员权限
        List<SysUserDept> userDeptsTop2 = userDepts.stream().filter(
                userDept -> userDept.getUserSort().equals("000001") || userDept.getUserSort().equals("000002")
        ).toList();
        userRoleManageService.grantRolesToUsersByUserDepts(userDeptsTop2, List.of(DeptRoleConstant.ROLE_ADMIN));
    }

    /**
     * 处理监察室/案件管理科授权
     */
    private void grantJianChaShiAnjianGrant() {
        List<SysUserDept> userDepts = userRoleManageService.getUserDeptsByDeptIds(List.of(DeptRoleConstant.DEPT_JCS_ANJIAN));
        //1.为全部任务授予案件管理科角色
        userRoleManageService.grantRolesToUsersByUserDepts(userDepts, List.of(DeptRoleConstant.ROLE_ANJIAN));

        //2.为科长授予画像角色
        List<SysUserDept> keZhangDepts = userDepts.stream()
                .filter(userDept -> userDept.getUserSort().equals("000001"))
                .toList();
        userRoleManageService.grantRolesToUsersByUserDepts(keZhangDepts, List.of(DeptRoleConstant.ROLE_HUAXIANG));
    }

    /**
     * 处理巡查填报权限角色授权
     */
    private void grantXunChaTianBaoRole() {
        // 获取所有巡查填报权限角色的用户ID
        List<String> needsUserIds = userRoleManageService.getUserIdsFromDeptAt3rdDepthByDeptNames(grantConfig.getXunChaTianBaoRoleDepartmentNameList());
        //授予当前所有巡查填报权限角色的用户ID
        userRoleManageService.grantRolesToUsers(needsUserIds, List.of(DeptRoleConstant.ROLE_XUNCHASP));
    }

    /**
     * 处理巡查审批权限角色授权
     */
    private void grantXunChaShenPiRole() {
        // 获取所有巡查审批权限角色的用户ID
        List<String> needsUserIds = new ArrayList<>();
        List<String> needIds1 = userRoleManageService.getUserIdsFromDeptAt3rdDepthByDeptNames(grantConfig.getXunChaShenPiRoleDepartmentNameList());
        needsUserIds.addAll(needIds1);
        List<String> needIds2 = userRoleManageService.getUserIdsFromDeptAt3rdDepthByDeptNamesAndParentDeptName(grantConfig.getXunChaShenPiRoleDepartmentNameListMap());
        needsUserIds.addAll(needIds2);
        //授予当前所有巡查审批权限角色的用户ID
        userRoleManageService.grantRolesToUsers(needsUserIds, List.of(DeptRoleConstant.ROLE_XUNCHASP));
    }

    /**
     * 处理监察室/主任授权
     */
    private void grantJianChaShiLeaderGrant() {
        // 获取所有监察室领导
        List<SysUserDept> allUserDepts = userRoleManageService.getUserDeptsByDeptIds(List.of(DeptRoleConstant.DEPT_JCS_LEADER));
        //1. 处理主任授权
        List<SysUserDept> directors = allUserDepts.stream()
                .filter(userDept -> userDept.getUserSort().equals("000001"))
                .toList();
        userRoleManageService.grantRolesToUsersByUserDepts(directors, List.of(DeptRoleConstant.ROLE_XINXI, DeptRoleConstant.ROLE_ANJIAN));

        //2. 处理副主任授权
        List<SysUserDept> deputyDepts = allUserDepts.stream()
                .filter(userDept -> !userDept.getUserSort().equals("000001"))
                .toList();
        // 从配置中获取副主任权限配置
        //2.1 信息数据副主任授权
        List<String> deputyXinxiUserIds = new ArrayList<>(grantConfig.getJianchaXinjianFuZhuRenList());
        List<SysUserDept> deputyXinxiDepts = deputyDepts.stream()
                .filter(userDept -> deputyXinxiUserIds.contains(userDept.getUserId()))
                .toList();
        userRoleManageService.grantRolesToUsersByUserDepts(deputyXinxiDepts, List.of(DeptRoleConstant.ROLE_XINXI));
        //2.2 案件管理副主任授权
        List<String> deputyAnJianUserIds = new ArrayList<>(grantConfig.getJianchaAnJianFuZhuRenList());
        List<SysUserDept> deputyAnJianDepts = deputyDepts.stream()
                .filter(userDept -> deputyAnJianUserIds.contains(userDept.getUserId()))
                .toList();
        userRoleManageService.grantRolesToUsersByUserDepts(deputyAnJianDepts, List.of(DeptRoleConstant.ROLE_ANJIAN));
    }

    /**
     * 处理党廉使用角色特殊规则
     */
    private void processDangLianSpecialRule() {
        // 1. 获取所有应当授予党廉使用角色的用户ID
        List<String> needsUserIds = userRoleManageService.getUserIdsFromDeptAt3rdDepthByDeptNames(grantConfig.getDangLianRoleDepartmentNameList());
        // 2. 获取当前所有的党廉使用角色的用户ID
        List<String> currentUserIds = userRoleManageService.getUserIdsByRoleIds(List.of(DeptRoleConstant.ROLE_DANGLIAN));
        // 3. 找出需要取消党廉使用角色的人员
        List<String> usersToRemove = currentUserIds.stream()
                .filter(userId -> !needsUserIds.contains(userId))
                .distinct()
                .toList();
        // 4. 取消这些人员的党廉使用角色
        userRoleManageService.removeRolesFromUsers(usersToRemove, List.of(DeptRoleConstant.ROLE_DANGLIAN));
        //5. 记录下来 并发送通知
        userRoleManageService.noticeUsers(usersToRemove, NoticeType.DELETE_ROLE);

    }


    /**
     * 处理深大管理员授权
     */
    private void grantShenDaAdmin() {
        // 给深大管理员授所有权限
        List<String> allRoleIds = userRoleManageService.getAllRoleIds();
        userRoleManageService.grantRolesToUsers(Collections.singletonList(GrantRuleConstant.SHENDA_ADMIN_ID), allRoleIds);
    }
}