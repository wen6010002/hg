package cn.szhg.grantScheludeOld.service.impl;

import cn.szhg.grantScheludeOld.config.GrantConfig;
import cn.szhg.grantScheludeOld.domain.constant.DeptRoleConstant;
import cn.szhg.grantScheludeOld.domain.constant.NoticeType;
import cn.szhg.grantScheludeOld.domain.entity.SysAnalysisUserRole;
import cn.szhg.grantScheludeOld.domain.entity.SysProfileUserRole;
import cn.szhg.grantScheludeOld.domain.entity.SysUserDept;
import cn.szhg.grantScheludeOld.domain.entity.SysUserRole;
import cn.szhg.grantScheludeOld.infrastructure.mysql.mapper.SysAnalysisUserRoleMapper;
import cn.szhg.grantScheludeOld.infrastructure.mysql.mapper.SysProfileUserRoleMapper;
import cn.szhg.grantScheludeOld.infrastructure.mysql.mapper.SysUserRoleMapper;
import cn.szhg.grantScheludeOld.service.GrantRoleService;
import cn.szhg.grantScheludeOld.service.UserRoleManageService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Slf4j
@Service
public class GrantRoleServiceImpl implements GrantRoleService {

    @Autowired
    private SysUserRoleMapper sysUserRoleMapper;

    @Autowired
    private SysProfileUserRoleMapper sysProfileUserRoleMapper;

    @Autowired
    private SysAnalysisUserRoleMapper sysAnalysisUserRoleMapper;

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
            // 1. 清除除党廉使用角色外的所有用户、大脑数据库、画像数据库角色关系,
            log.info("清除除党廉使用角色外的所有用户、大脑数据库、画像数据库角色关系");
            clearUserRolesExceptDangLian();


            //2. 处理基础授权
            // 清除oa
            sysUserRoleMapper.delete(Wrappers.<SysUserRole>lambdaQuery().in(SysUserRole::getRoleId, DeptRoleConstant.ROLE_XINXI));
            sysUserRoleMapper.delete(Wrappers.<SysUserRole>lambdaQuery().in(SysUserRole::getRoleId, DeptRoleConstant.ROLE_ANJIAN));
            sysUserRoleMapper.delete(Wrappers.<SysUserRole>lambdaQuery().in(SysUserRole::getRoleId, DeptRoleConstant.ROLE_JIANDU_JIANCHA));
            sysUserRoleMapper.delete(Wrappers.<SysUserRole>lambdaQuery().in(SysUserRole::getRoleId, DeptRoleConstant.ROLE_ZHONGHEKE));
            sysUserRoleMapper.delete(Wrappers.<SysUserRole>lambdaQuery().in(SysUserRole::getRoleId, DeptRoleConstant.ROLE_PAIZHUZHU));
            sysUserRoleMapper.delete(Wrappers.<SysUserRole>lambdaQuery().eq(SysUserRole::getRoleId, DeptRoleConstant.ROLE_BANAN));
            sysUserRoleMapper.delete(Wrappers.<SysUserRole>lambdaQuery().eq(SysUserRole::getRoleId, DeptRoleConstant.ROLE_XUNCHASP));
            sysUserRoleMapper.delete(Wrappers.<SysUserRole>lambdaQuery().eq(SysUserRole::getRoleId, DeptRoleConstant.ROLE_XUNCHATB));
//            sysUserRoleMapper.delete(Wrappers.<SysUserRole>lambdaQuery().in(SysUserRole::getRoleId, DeptRoleConstant.ROLE_ADMIN));
//            sysUserRoleMapper.delete(Wrappers.<SysUserRole>lambdaQuery().in(SysUserRole::getRoleId, DeptRoleConstant.ROLE_HOUQIN));

            // 清除画像
            sysProfileUserRoleMapper.delete(Wrappers.<SysProfileUserRole>lambdaQuery().in(SysUserRole::getRoleId, DeptRoleConstant.ROLE_HUAXIANG));

            // 清除大脑
            sysAnalysisUserRoleMapper.delete(Wrappers.<SysAnalysisUserRole>lambdaQuery().in(SysUserRole::getRoleId, DeptRoleConstant.ROLE_DAONAO_PAIZHUZHU));
            sysAnalysisUserRoleMapper.delete(Wrappers.<SysAnalysisUserRole>lambdaQuery().in(SysUserRole::getRoleId, DeptRoleConstant.ROLE_DAONAO_XINXI));
            sysAnalysisUserRoleMapper.delete(Wrappers.<SysAnalysisUserRole>lambdaQuery().in(SysUserRole::getRoleId, DeptRoleConstant.ROLE_DAONAO_XINXI));

            //2.1 监察室/信息数据监督科授权
            log.info("处理基础授权");
            log.info("处理监察室/信息数据监督科授权");
            grantJianChaShiXinXiGrant();

            //2.2 监察室/案件管理科授权
            log.info("处理监察室/案件管理科授权");
            grantJianChaShiAnjianGrant();

            //2.3 监察室/派驻监督科授权 (派驻监督管理一科，派驻监督管理二科，派驻监督管理三科，纪检监察一科)
            log.info("处理监察室/派驻监督科授权(派驻监督管理一科，派驻监督管理二科，派驻监督管理三科，纪检监察一科)");
            grantJCSPaiZhuJianDuGrant();

            //2.4 监察室/办案科授权
            log.info("处理监察室/办案科授权");
            grantJCSPanAnZhuGrant();

            //2.5 监察室/主任授权
            log.info("处理监察室/主任授权");
            grantJianChaShiLeaderGrant();

            //2.6 处理派驻组授权
            log.info("处理派驻组授权");
            grantJCSPaiZhuZHu();

            //2.7 处理监察室/综合科授权
            log.info("处理监察室/综合科授权");
            grantJCSDangWeiZhongHeKeGrant();

            //3. 授予巡查填报权限角色权限
            log.info("处理巡查填报权限角色授权");
            grantXunChaTianBaoRole();

            // 4. 授予巡查审批权限角色权限
            log.info("处理巡查审批权限角色授权");
            grantXunChaShenPiRole();

            // 5. 处理党廉使用角色特殊规则
            log.info("处理党廉使用角色特殊规则");
            processDangLianSpecialRule();

//            // 6. 处理深大管理员授权
//            log.info("处理深大管理员授权");
//            grantShenDaAdmin();
//
//            //8.后勤管理中心
//            log.info("处理后勤管理中心授权");
//            grantHouQinRole();

            log.info("<=======================================授权操作执行完成");
        } catch (Exception e) {
            log.error("授权操作执行失败", e);
            throw e;
        }
    }

    /**
     * 处理监察室(党委纪检组)/综合科授权
     */
    private void grantJCSDangWeiZhongHeKeGrant() {
        userRoleManageService.grantRolesToUsersByDeptIds(DeptRoleConstant.DEPT_JCS_DANGWEI_ZHONGHEKE, List.of(DeptRoleConstant.ROLE_ZHONGHEKE));
    }


    /**
     * 清除除党廉使用角色外的所有用户角色关系
     */
    private void clearUserRolesExceptDangLian() {
        // 获取党廉使用角色的ID
        String dangLianRoleId = DeptRoleConstant.ROLE_DANGLIAN;

//        // 删除除党廉使用角色外的所有用户角色关系
//        List<SysUserRole> dangLianUserDepts = sysUserRoleMapper.selectList(
//                new LambdaQueryWrapper<SysUserRole>()
//                        .eq(SysUserRole::getRoleId, dangLianRoleId)
//        );
//        sysUserRoleMapper.truncate();
//        dangLianUserDepts.forEach(userDept -> {
//            sysUserRoleMapper.insert(userDept);
//        });
//
//        // 清空分析角色
//        sysAnalysisUserRoleMapper.truncate();
//        sysProfileUserRoleMapper.truncate();

    }

    /**
     * 处理监察室/信息数据监督科授权
     */
    private void grantJianChaShiXinXiGrant() {
        List<SysUserDept> userDepts = userRoleManageService.getUserDeptsByDeptIds(List.of(DeptRoleConstant.DEPT_JCS_XINXI));
        List<String> allUserIds = userDepts.stream()
                .map(SysUserDept::getUserId)
                .distinct()
                .toList();
        //1.为全部任务授予信息数据监督科角色
        userRoleManageService.grantRolesToUsers(allUserIds, DeptRoleConstant.ROLE_XINXI);
        //2. 所有用户授予大脑角色
        userRoleManageService.grantAnalysisRolesToUsersByUserIds(allUserIds, DeptRoleConstant.ROLE_DAONAO_XINXI);

        //3.给前3名用户授予管理员权限
        List<String> userDeptsTop2UserIds = userDepts.stream()
                .filter(userDept -> userDept.getUserSort().equals("000001") || userDept.getUserSort().equals("000002") || userDept.getUserSort().equals("000003"))
                .map(SysUserDept::getUserId)
                .distinct()
                .toList();

        // 授予管理员权限
        userRoleManageService.grantRolesToUsers(userDeptsTop2UserIds, DeptRoleConstant.ROLE_ADMIN);
        // 授权画像
        userRoleManageService.grantProfileRolesToUsersByUserIds(userDeptsTop2UserIds, List.of(DeptRoleConstant.ROLE_HUAXIANG));
    }

    /**
     * 处理监察室/案件管理科授权
     */
    public void grantJianChaShiAnjianGrant() {
        List<SysUserDept> userDepts = userRoleManageService.getUserDeptsByDeptIds(List.of(DeptRoleConstant.DEPT_JCS_ANJIAN));
        //1.为全部任务授予案件管理科角色
        userRoleManageService.grantRolesToUsersByUserDepts(userDepts, List.of(DeptRoleConstant.ROLE_ANJIAN));

        //2.为科长授予画像角色
        List<String> keZhangUserIds = userDepts.stream()
                .sorted(Comparator.comparing(SysUserDept::getUserSort))
                .limit(1)
                .map(SysUserDept::getUserId)
                .distinct()
                .toList();
        // 授权画像
        userRoleManageService.grantProfileRolesToUsersByUserIds(keZhangUserIds, List.of(DeptRoleConstant.ROLE_HUAXIANG));
        userRoleManageService.grantAnalysisRolesToUsersByUserIds(keZhangUserIds, DeptRoleConstant.ROLE_DAONAO_XINXI);
    }

    /**
     * 处理监察室/派驻监督科授权
     */
    public void grantJCSPaiZhuJianDuGrant() {
        //派驻监督管理一科，派驻监督管理二科，派驻监督管理三科，纪检监察一科
        // 获取所有监察室/派驻监督科的用户ID
        List<String> userIds = userRoleManageService.getUserIdsByDeptIds(DeptRoleConstant.DEPT_JCS_PAIZHU_JINDU);
        //TODO
        userRoleManageService.grantRolesToUsers(userIds, DeptRoleConstant.ROLE_PAIZHU_JIANDU_JIANCHA);
        userRoleManageService.grantAnalysisRolesToUsersByUserIds(userIds, DeptRoleConstant.ROLE_DAONAO_PAIZHUZHU);

    }

    /**
     * 处理监察室/办案科授权
     */
    public void grantJCSPanAnZhuGrant() {
        userRoleManageService.grantRolesToUsersByDeptIds(DeptRoleConstant.DEPT_JCS_BAAN, List.of(DeptRoleConstant.ROLE_BANAN));
    }

    /**
     * 处理监察室/派驻组授权
     */
    private void grantJCSPaiZhuZHu() {
        List<String> userIds = new ArrayList<>(userRoleManageService.getPaiZhuJiJianZuUserIds());

        // 查询XX中心下的单位领导的纪委书记id
        List<String> jiweiIds = userRoleManageService.getJiweiShujiIds();
        userIds.addAll(jiweiIds);
        userRoleManageService.grantRolesToUsers(userIds, DeptRoleConstant.ROLE_PAIZHUZHU);
        userRoleManageService.grantAnalysisRolesToUsersByUserIds(userIds, DeptRoleConstant.ROLE_DAONAO_PAIZHUZHU);
    }

    /**
     * 处理巡查填报权限角色授权
     */
    public void grantXunChaTianBaoRole() {
        // 获取所有巡查填报权限角色的用户ID
        List<String> needsUserIds = userRoleManageService.getUserIdsFromDeptAt3rdDepthByDeptNames(grantConfig.getXunChaTianBaoRoleDepartmentNameList());
        //授予当前所有巡查填报权限角色的用户ID
        userRoleManageService.grantRolesToUsers(needsUserIds, List.of(DeptRoleConstant.ROLE_XUNCHATB));
    }

    /**
     * 处理巡查审批权限角色授权
     */
    public void grantXunChaShenPiRole() {
        // 获取所有巡查审批权限角色的用户ID
        List<String> needsUserIds = new ArrayList<>();
        List<String> needIds1 = userRoleManageService.getUserIdsFromDeptAt3rdDepthByDeptNames(grantConfig.getXunChaShenPiRoleDepartmentNameList());
        needsUserIds.addAll(needIds1);
        List<String> needIds2 = userRoleManageService.getUserIdsFromDeptAt3rdDepthByDeptNamesAndParentDeptName(grantConfig.getXunChaShenPiRoleDepartmentNameListMap());
        needsUserIds.addAll(needIds2);
        //获取派驻组用户id
        List<String> jianJianZuUserIds = userRoleManageService.getPaiZhuJiJianZuUserIds();
        //获取派驻组部门id
        needsUserIds.addAll(jianJianZuUserIds);
        //授予当前所有巡查审批权限角色的用户ID
        userRoleManageService.grantRolesToUsers(needsUserIds, List.of(DeptRoleConstant.ROLE_XUNCHASP));
    }

    /**
     * 处理监察室/主任授权
     */
    public void grantJianChaShiLeaderGrant() {
        // 5 一正4副         oa 案件管理角色、纪检监察一科角色。    profile 信息数据监督科角色 analysis 信息数据监督科角色
        //  第一组： oa 案件管理角色  综合             profile: 案件管理角色  analysis: 信息数据监督科角色
        //  第二组： oa 信息数据监督科角色，纪检监察一科  profile： 无         analysis: 信息数据监督科角色

        //1 处理主任授权
        //获取主任Id
        List<String> deputyJianchaZhengZhuRen = new ArrayList<>(grantConfig.getJianchaZhengZhuRenList());
        List<String> directorsIds = userRoleManageService.getUserIdsByUsernames(deputyJianchaZhengZhuRen);
        //获取角色Id
        List<String> roleIds = new ArrayList<>();
        roleIds.add(DeptRoleConstant.ROLE_JIANDU_JIANCHA);
        roleIds.add(DeptRoleConstant.ROLE_ANJIAN);
        // 授权oa
        userRoleManageService.grantRolesToUsers(directorsIds, roleIds);
        // 授权画像
        userRoleManageService.grantProfileRolesToUsersByUserIds(directorsIds, List.of(DeptRoleConstant.ROLE_HUAXIANG));
        // 授权大脑
        userRoleManageService.grantAnalysisRolesToUsersByUserIds(directorsIds, DeptRoleConstant.ROLE_DAONAO_XINXI);

        //2 处理副主任授权
        //2.1 信息数据副主任授权
        List<String> deputyXinxiUserIds = userRoleManageService.getUserIdsByUsernames(grantConfig.getJianchaXinjianFuZhuRenList());
        System.out.println("----" + deputyXinxiUserIds);
        // oa授权
        userRoleManageService.grantRolesToUsers(deputyXinxiUserIds, DeptRoleConstant.ROLE_XINXI);
        userRoleManageService.grantRolesToUsers(deputyXinxiUserIds, List.of(DeptRoleConstant.ROLE_JIANDU_JIANCHA));
        //授权大脑
        userRoleManageService.grantAnalysisRolesToUsersByUserIds(deputyXinxiUserIds, DeptRoleConstant.ROLE_DAONAO_XINXI);

        //2.2 案件管理副主任授权
        List<String> deputyAnJianUserIds = userRoleManageService.getUserIdsByUsernames(grantConfig.getJianchaAnjianFuZhuRenList());
        System.out.println("----" + grantConfig.getJianchaAnjianFuZhuRenList());
        // oa授权
        userRoleManageService.grantRolesToUsers(deputyAnJianUserIds, List.of(DeptRoleConstant.ROLE_ANJIAN));
        userRoleManageService.grantRolesToUsers(deputyAnJianUserIds, List.of(DeptRoleConstant.ROLE_ZHONGHEKE));
        // 授权画像
        userRoleManageService.grantProfileRolesToUsersByUserIds(deputyAnJianUserIds, List.of(DeptRoleConstant.ROLE_HUAXIANG));
        // 授权大脑
        userRoleManageService.grantAnalysisRolesToUsersByUserIds(deputyAnJianUserIds, DeptRoleConstant.ROLE_DAONAO_XINXI);
    }

    /**
     * 处理党廉使用角色特殊规则
     */
    public void processDangLianSpecialRule() {
        // 1. 获取所有应当授予党廉使用角色的用户ID
        List<String> needsUserIdsByDeptNames = userRoleManageService.getUserIdsFromDeptAt3rdDepthByDeptNames(grantConfig.getDangLianRoleDepartmentNameList());
        List<String> needsUserIdsByDeptIds = userRoleManageService.getUserIdsByDeptIds(grantConfig.getDangLianRoleDepartmentIdList());
        List<String> needsUserIds = new ArrayList<>();
        needsUserIds.addAll(needsUserIdsByDeptNames);
        needsUserIds.addAll(needsUserIdsByDeptIds);
        // 2. 获取当前所有的党廉使用角色的用户ID
        List<String> currentUserIds = userRoleManageService.getUserIdsByRoleIds(List.of(DeptRoleConstant.ROLE_DANGLIAN));
        // 3. 找出需要取消党廉使用角色的人员
        List<String> usersToRemove = currentUserIds.stream()
                .filter(userId -> !needsUserIds.contains(userId))
                .distinct()
                .toList();
        // 4. 取消这些人员的党廉使用角色
        userRoleManageService.removeRolesFromUsers(usersToRemove, List.of(DeptRoleConstant.ROLE_DANGLIAN));
//        //5. 记录下来 并发送通知
//        userRoleManageService.noticeUsers(usersToRemove, NoticeType.DELETE_ROLE);

    }


    /**
     * 处理深大管理员授权
     */
    private void grantShenDaAdmin() {
        // 给深大管理员授所有权限
        List<String> userIds = userRoleManageService.getUserIdsByUsernames(grantConfig.getShenDaAdminUsernameList());
        userRoleManageService.grantRolesToUsers(userIds, DeptRoleConstant.ROLE_ADMIN);
        userRoleManageService.grantAnalysisRolesToUsersByUserIds(userIds, DeptRoleConstant.ROLE_DAONAO_XINXI);
        userRoleManageService.grantProfileRolesToUsersByUserIds(userIds, List.of(DeptRoleConstant.ROLE_HUAXIANG));
    }

    /**
     * 处理后勤管理中心授权
     */
    public void grantHouQinRole() {
        List<String> userIds = userRoleManageService.getUserIdsByUsernames(grantConfig.getHouQinAdminUsernameList());
        userRoleManageService.grantRolesToUsers(userIds, DeptRoleConstant.ROLE_HOUQIN);
    }
}