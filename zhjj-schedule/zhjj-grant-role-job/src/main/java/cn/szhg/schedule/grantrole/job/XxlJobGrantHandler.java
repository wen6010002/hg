package cn.szhg.schedule.grantrole.job;


import cn.szhg.schedule.grantrole.domain.constant.DeptCustomCodeConstant;
import cn.szhg.schedule.grantrole.domain.constant.RoleIdConstant;
import cn.szhg.schedule.grantrole.domain.entity.SysAnalysisUserRole;
import cn.szhg.schedule.grantrole.domain.entity.SysProfileUserRole;
import cn.szhg.schedule.grantrole.domain.entity.SysUserDept;
import cn.szhg.schedule.grantrole.domain.entity.SysUserRole;
import cn.szhg.schedule.grantrole.service.ISysAnalysisUserRoleService;
import cn.szhg.schedule.grantrole.service.ISysProfileUserRoleService;
import cn.szhg.schedule.grantrole.service.ISysUserDeptService;
import cn.szhg.schedule.grantrole.service.ISysUserRoleService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xxl.job.core.biz.model.ReturnT;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.stereotype.Component;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.DefaultTransactionDefinition;

import java.util.*;
import java.util.stream.Collectors;


@Component
@Slf4j
@RequiredArgsConstructor
public class XxlJobGrantHandler {
    private final DataSourceTransactionManager transactionManager;

    private final ISysUserDeptService sysUserDeptService;

    private final ISysUserRoleService sysUserRoleService;

    private final ISysAnalysisUserRoleService sysAnalysisUserRoleService;

    private final ISysProfileUserRoleService sysProfileUserRoleService;

    // 信息数据监督科分管主任
    @Value("${jcs.leaders}")
    private String[] leaders;
    // 监察科分管主任
    @Value("${jcs.leadersYk}")
    private String[] leadersYk;


    @XxlJob("grantRoleJobHandler")
    public ReturnT<String> grantJobHandler() throws Exception {
        // 初始化事务
        TransactionDefinition def = new DefaultTransactionDefinition();
        TransactionStatus status = transactionManager.getTransaction(def);
        try {
            log.info("授权【派驻组】所有角色");
            grantPaiZhuZu();
            log.info("授权【监察科】 权限");
            grantJiJianJianChaYiKe();
            log.info("授权【信息数据监督科】和【管理员】角色");
            grantXinXiShuJianDuKe();
            transactionManager.commit(status);
        } catch (Exception e) {
            log.info(String.valueOf(e));
            transactionManager.rollback(status);
            e.printStackTrace();
        }
        log.info("结束");
        return new ReturnT<String>("执行成功");
    }

    private void grantJiJianJianChaYiKe(){
        // 授权 纪检监察一科 和 分管 主任 权限
        LambdaQueryWrapper<SysUserDept> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(SysUserDept::getDeptId, DeptCustomCodeConstant.JIJIANJIANCHAYIKE, DeptCustomCodeConstant.JIANDUERKE,DeptCustomCodeConstant.JIANDUYIKE,DeptCustomCodeConstant.JIANDUSANKE)
                .eq(SysUserDept::getDelFlag,'0');
        List<SysUserDept> list = sysUserDeptService.list(wrapper);
        List<String> jianDuKeIds = list.stream().map(i -> i.getUserId()).collect(Collectors.toList());

        //List<String> strings = Arrays.asList("1863496490187198465","f0b1fc79e74042e68361e996379946a7","1765928739093069825");
        //List<String> strings2 = Arrays.asList("1863496490187198465");
        jianDuKeIds.addAll(new ArrayList(Arrays.asList(leadersYk)));

        // 清除一科(jianDuKeIds)所有人的权限
        LambdaQueryWrapper<SysUserRole> queryWrapper2 = new LambdaQueryWrapper<>();
        queryWrapper2.in(SysUserRole::getUserId, jianDuKeIds);
        sysUserRoleService.remove(queryWrapper2);

        // 清除 所有有 【监察科】权限的人的权限
        RoleIdConstant.OA_JDK_ROLE_ID.forEach(i -> {
            LambdaQueryWrapper<SysUserRole> sysUserRoleLambdaQueryWrapper = new LambdaQueryWrapper<>();
            sysUserRoleLambdaQueryWrapper.eq(SysUserRole::getRoleId, i);
            sysUserRoleService.remove(sysUserRoleLambdaQueryWrapper);
        });

        // 给监察科赋权
        RoleIdConstant.OA_JDK_ROLE_ID.forEach(i -> {
            List<SysUserRole> sysUserRoles = new ArrayList<>();
            jianDuKeIds.forEach(j -> {
                SysUserRole sysUserRole = new SysUserRole();
                sysUserRole.setUserId(j);
                sysUserRole.setRoleId(i);
                sysUserRoles.add(sysUserRole);
            });
            sysUserRoleService.saveBatch(sysUserRoles);
        });



        // 清除一科大脑(jianDuKeIds)所有人的权限
        LambdaQueryWrapper<SysAnalysisUserRole> analysisWrapper = new LambdaQueryWrapper<>();
        analysisWrapper.in(SysAnalysisUserRole::getUserId, jianDuKeIds);
        sysAnalysisUserRoleService.remove(analysisWrapper);

        // 清除 所有大脑有 【监察科】权限的人的权限
        RoleIdConstant.ANALYSIS_JDK_ROLE_ID.forEach(i -> {
            LambdaQueryWrapper<SysAnalysisUserRole> sysUserRoleLambdaQueryWrapper = new LambdaQueryWrapper<>();
            sysUserRoleLambdaQueryWrapper.eq(SysAnalysisUserRole::getRoleId, i);
            sysAnalysisUserRoleService.remove(sysUserRoleLambdaQueryWrapper);
        });

        // 给监察科大脑赋权
        RoleIdConstant.ANALYSIS_JDK_ROLE_ID.forEach(i -> {
            List<SysAnalysisUserRole> sysUserRoles = new ArrayList<>();
            jianDuKeIds.forEach(j -> {
                SysAnalysisUserRole sysUserRole = new SysAnalysisUserRole();
                sysUserRole.setUserId(j);
                sysUserRole.setRoleId(i);
                sysUserRoles.add(sysUserRole);
            });
            sysAnalysisUserRoleService.saveBatch(sysUserRoles);
        });


        // 清除一科(jianDuKeIds)所有人的画像权限
        LambdaQueryWrapper<SysProfileUserRole> profileWrapper = new LambdaQueryWrapper<>();
        profileWrapper.in(SysProfileUserRole::getUserId, jianDuKeIds);
        sysProfileUserRoleService.remove(profileWrapper);

    }


    private void grantXinXiShuJianDuKe() {
        // 查询信息数据监督科里的所有人 和 信息数据监督科分管主任 权限
        LambdaQueryWrapper<SysUserDept> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(SysUserDept::getDeptId, DeptCustomCodeConstant.XINXISHUJUJIANDUKE)
                .eq(SysUserDept::getDelFlag,'0');
        List<SysUserDept> list = sysUserDeptService.list(wrapper);
        List<String> xinxiIds = list.stream().map(i -> i.getUserId()).collect(Collectors.toList());


        // 查询监察室主任
        LambdaQueryWrapper<SysUserDept> wrapper2 = new LambdaQueryWrapper<>();
        wrapper2.in(SysUserDept::getDeptId, DeptCustomCodeConstant.SHILINGDAO)
                .eq(SysUserDept::getDelFlag,'0');
        //list按userSort进行排序然后取前两个返回一个list
        String LeaderId = sysUserDeptService.list(wrapper2).stream().sorted(Comparator.comparing(SysUserDept::getUserSort)).limit(1).map(i -> i.getUserId()).collect(Collectors.toList()).get(0);
        List<String> leaderAndXinxiIds = new ArrayList<>(Arrays.asList(LeaderId));
        // 添加监察室主任和分管主任
        leaderAndXinxiIds.addAll(xinxiIds);
        leaderAndXinxiIds.addAll(List.of(leaders));





        //List<String> analysisRoleIds = Arrays.asList("1810250130365542401");
        // 清空 大脑的【信息数据监督科】角色权限
        RoleIdConstant.ANALYSIS_XXSHHDJ_ROLE_ID.forEach(i -> {
            LambdaQueryWrapper<SysAnalysisUserRole> sysUserRoleLambdaQueryWrapper = new LambdaQueryWrapper<>();
            sysUserRoleLambdaQueryWrapper.eq(SysAnalysisUserRole::getRoleId, i);
            sysAnalysisUserRoleService.remove(sysUserRoleLambdaQueryWrapper);
        });

        // 清空信息数据监督科大脑所有的权限
        LambdaQueryWrapper<SysAnalysisUserRole> queryWrapper2 = new LambdaQueryWrapper<>();
        queryWrapper2.in(SysAnalysisUserRole::getUserId, leaderAndXinxiIds);
        sysAnalysisUserRoleService.remove(queryWrapper2);




        // 给信息数据监督科授权 大脑

        RoleIdConstant.ANALYSIS_XXSHHDJ_ROLE_ID.forEach(i -> {
            List<SysAnalysisUserRole> sysUserRoles = new ArrayList<>();
            leaderAndXinxiIds.forEach(j -> {
                SysAnalysisUserRole sysAnalysisUserRole = new SysAnalysisUserRole();
                sysAnalysisUserRole.setUserId(j);
                sysAnalysisUserRole.setRoleId(i);
                sysUserRoles.add(sysAnalysisUserRole);
            });
            sysAnalysisUserRoleService.saveBatch(sysUserRoles);
        });


        // 清空 oa的【信息数据监督科】角色权限
         RoleIdConstant.OA_XXSHHDJ_ROLE_ID.forEach(i -> {
            LambdaQueryWrapper<SysUserRole> sysUserRoleLambdaQueryWrapper = new LambdaQueryWrapper<>();
            sysUserRoleLambdaQueryWrapper.eq(SysUserRole::getRoleId, i);
            sysUserRoleService.remove(sysUserRoleLambdaQueryWrapper);
        });

        // 清空信息数据监督科人员所有的权限
        LambdaQueryWrapper<SysUserRole> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(SysUserRole::getUserId, leaderAndXinxiIds);
        sysUserRoleService.remove(queryWrapper);

        // 给信息数据监督科授权 oa
        RoleIdConstant.OA_XXSHHDJ_ROLE_ID.forEach(i -> {
            List<SysUserRole> sysUserRoles = new ArrayList<>();
            leaderAndXinxiIds.forEach(j -> {
                SysUserRole sysUserRole = new SysUserRole();
                sysUserRole.setUserId(j);
                sysUserRole.setRoleId(i);
                sysUserRoles.add(sysUserRole);
            });
            sysUserRoleService.saveBatch(sysUserRoles);
        });






        // 给排位第一和第二的授 管理员权限

        // 将xinxinxiIds里的人进行排序然后取前两个返回一个list
        List<String> sortUserIds = list.stream().sorted(Comparator.comparing(SysUserDept::getUserSort)).limit(2).map(i->i.getUserId()).collect(Collectors.toList());
        sortUserIds.add("f6b2206a9b794804b360a472216e0cd0");
        //List<String> oaAdminRoleIds = Arrays.asList("1767119964227743745","e200bd0293e34d26a1b89ffc0c41a9ff");
        RoleIdConstant.OA_ADMIN_ROLE_IDS.forEach(i -> {
            List<SysUserRole> sysUserRoles = new ArrayList<>();
            sortUserIds.forEach(j -> {
                SysUserRole sysUserRole = new SysUserRole();
                sysUserRole.setUserId(j);
                sysUserRole.setRoleId(i);
                sysUserRoles.add(sysUserRole);
            });
            sysUserRoleService.saveBatch(sysUserRoles);
        });


        // 清空 信息数据监督科 画像权限
        LambdaQueryWrapper<SysProfileUserRole> queryWrapper3 = new LambdaQueryWrapper<>();
        queryWrapper3.in(SysProfileUserRole::getUserId, leaderAndXinxiIds);
        sysProfileUserRoleService.remove(queryWrapper3);

        // 清空 画像的【信息数据监督科】角色权限
        //List<String> profileRoleIds = Arrays.asList("297c559bb0a8494e8ef062a69d411c54");
        RoleIdConstant.PROFILE_ROLE_IDS.forEach(i -> {
            LambdaQueryWrapper<SysProfileUserRole> profileUserRoleLambdaQueryWrapper = new LambdaQueryWrapper<>();
            profileUserRoleLambdaQueryWrapper.eq(SysProfileUserRole::getRoleId, i);
            sysProfileUserRoleService.remove(profileUserRoleLambdaQueryWrapper);
        });

        // 授权信息数据监督科 前 1、2 加上主任 画像权限
        sortUserIds.addAll(Collections.singleton(LeaderId));
        RoleIdConstant.PROFILE_ROLE_IDS.forEach(i -> {
            List<SysProfileUserRole> sysUserRoles = new ArrayList<>();
            sortUserIds.forEach(j -> {
                SysProfileUserRole sysUserRole = new SysProfileUserRole();
                sysUserRole.setUserId(j);
                sysUserRole.setRoleId(i);
                sysUserRoles.add(sysUserRole);
            });
            sysProfileUserRoleService.saveBatch(sysUserRoles);
        });

    }

    public void grantPaiZhuZu() {
        // 查询数据库中所有派驻组的人
        LambdaQueryWrapper<SysUserDept> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(SysUserDept::getDeptId, DeptCustomCodeConstant.paiZhuDeptList)
                .eq(SysUserDept::getDelFlag,'0');
        List<SysUserDept> list = sysUserDeptService.list(wrapper);
        List<String> paiZhuUserIds = list.stream().map(i -> i.getUserId()).collect(Collectors.toList());
        // 清空派驻组的人的所有的权限
        LambdaQueryWrapper<SysUserRole> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(SysUserRole::getUserId, paiZhuUserIds);
        sysUserRoleService.remove(queryWrapper);
        // 清空所有用派驻组权限 举例几个 派驻组权限的id
        //List<String> roleIds = Arrays.asList("1765283749333553153","1765928851085180929");
        RoleIdConstant.OA_PZZ_ROLE_ID.forEach(i -> {
            LambdaQueryWrapper<SysUserRole> queryWrapper1 = new LambdaQueryWrapper<>();
            queryWrapper1.eq(SysUserRole::getRoleId, i);
            sysUserRoleService.remove(queryWrapper1);
        });
        // 给派驻纪检组的所有人重新赋派驻组的角色权限
        RoleIdConstant.OA_PZZ_ROLE_ID.forEach(i -> {
            List<SysUserRole> sysUserRoles = new ArrayList<>();
            paiZhuUserIds.forEach(j -> {
                SysUserRole sysUserRole = new SysUserRole();
                sysUserRole.setUserId(j);
                sysUserRole.setRoleId(i);
                sysUserRoles.add(sysUserRole);
            });
            sysUserRoleService.saveBatch(sysUserRoles);
        });
        // 清除派驻组大脑授权
        LambdaQueryWrapper<SysAnalysisUserRole> queryWrapper2 = new LambdaQueryWrapper<>();
        queryWrapper2.in(SysAnalysisUserRole::getUserId, paiZhuUserIds);
        sysAnalysisUserRoleService.remove(queryWrapper2);
        // 派驻组大脑库授权
        RoleIdConstant.ANALYSIS_PZZ_ROLE_ID.forEach(i -> {
            List<SysAnalysisUserRole> sysUserRoles = new ArrayList<>();
            paiZhuUserIds.forEach(j -> {
                SysAnalysisUserRole sysAnalysisUserRole = new SysAnalysisUserRole();
                sysAnalysisUserRole.setUserId(j);
                sysAnalysisUserRole.setRoleId(i);
                sysUserRoles.add(sysAnalysisUserRole);
            });
            sysAnalysisUserRoleService.saveBatch(sysUserRoles);
        });

        // 清除派驻组画像授权
        LambdaQueryWrapper<SysProfileUserRole> queryWrapper3 = new LambdaQueryWrapper<>();
        queryWrapper3.in(SysProfileUserRole::getUserId, paiZhuUserIds);
        sysProfileUserRoleService.remove(queryWrapper3);

    }

}
