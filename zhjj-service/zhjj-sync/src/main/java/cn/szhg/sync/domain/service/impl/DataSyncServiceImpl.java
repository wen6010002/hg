package cn.szhg.sync.domain.service.impl;


import cn.gov.customs.casp.sdk.h4a.entity.OrganizationChildren;
import cn.gov.customs.casp.sdk.h4a.entity.UsersInGroups;
import cn.szhg.sync.domain.constant.ApprovalDeptType;
import cn.szhg.sync.domain.constant.BaseConstants;
import cn.szhg.sync.domain.constant.DfljCommonComstants;
import cn.szhg.sync.domain.constant.OrganizationChildrenType;
import cn.szhg.sync.domain.service.DataConvertService;
import cn.szhg.sync.domain.entity.old.SysApproval;
import cn.szhg.sync.domain.entity.old.SysDept;
import cn.szhg.sync.domain.entity.old.SysUser;
import cn.szhg.sync.domain.entity.old.SysUserDept;
import cn.szhg.sync.domain.entity.sync.*;
import cn.szhg.sync.domain.service.DataSyncService;
import cn.szhg.sync.infrastructure.mysql.mapper.SysApprovalMapper;
import cn.szhg.sync.infrastructure.mysql.mapper.SysDeptMapper;
import cn.szhg.sync.infrastructure.mysql.mapper.SysUserDeptMapper;
import cn.szhg.sync.infrastructure.mysql.mapper.SysUserMapper;
import cn.szhg.sync.properties.ZkbhProperties;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.DefaultTransactionDefinition;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.Collectors;

@Service
@Slf4j
public class DataSyncServiceImpl implements DataSyncService {


    @Autowired
    private DataConvertService dataConvertService;

    @Autowired
    private ZkbhProperties zkbhProperties;


    @Autowired
    private SysDeptMapper sysDeptMapper;

    @Autowired
    private SysUserDeptMapper sysUserDeptMapper;

    @Autowired
    private SysApprovalMapper sysApprovalMapper;

    @Autowired
    private SysUserMapper sysUserMapper;

    @Autowired
    private PlatformTransactionManager transactionManager;

    private final ExecutorService executorService = new ThreadPoolExecutor(2, 8,
            120L, TimeUnit.SECONDS,
            new ArrayBlockingQueue<>(8), new ThreadPoolExecutor.CallerRunsPolicy());


    @Override
    public void syncAllOldUserInfo() {
        try {
            log.warn("==============================》开始从三通一正获取数据组织机构信息");
            Map<String, List<OrganizationChildren>> groupInfos = dataConvertService.getAllOrganizationChildren();
            log.warn("<============================== 三通一正数据获取完成组织机构信息,共{}条数据",
                    groupInfos.values().stream().mapToInt(List::size).sum());
            // 先进行用户撤全判断
            log.warn("==============================》开始用户撤权判断");
            judeIsOrNotChargeBack(groupInfos);
            log.warn("<============================== 用户撤权判断完成");
            // 第一阶段并行任务： 同步用户信息以及用户和部门中间表信息
            CompletableFuture<Void> stage1 = CompletableFuture.allOf(
                    runAsyncWithLog("用户和用户部门中间表信息同步",
                            () -> sychonizedUserInfo(groupInfos)),
                    runAsyncWithLog("部门信息同步",
                            () -> sychonizedDeptInfo(groupInfos))
            );
            //等待更新用户信息
            stage1.join();
            // 第二阶段并行任务： 更新领导信息
            sychonizedApprovalInfo(groupInfos);

            // 更新用户状态
            updateUserFlag();


        } catch (Exception e) {
            log.error("数据同步发生异常", e);
            throw new RuntimeException("数据同步失败", e);
        }
    }



    /**
     * 同步用户信息以及用户和部门中间表信息
     */
    public void sychonizedUserInfo(Map<String, List<OrganizationChildren>> groupInfos) {
        List<SyncUserAndUserDept> userAndUserDeptList = dataConvertService.convertToUserAndUserDept(groupInfos);

        List<SyncUserInfo> userInfos = userAndUserDeptList.stream().map(SyncUserAndUserDept::getUser).toList();
        List<SyncUserDeptInfo> userDeptList = userAndUserDeptList.stream().map(SyncUserAndUserDept::getUserDept).toList();

        List<SysUser> users = userInfos.stream().map(SysUser::of).toList();
        List<SysUserDept> userDepts = userDeptList.stream().map(SysUserDept::of).toList();


        Set<String> oldUserIds = sysUserMapper.selectList(Wrappers.<SysUser>lambdaQuery().select(SysUser::getId).eq(SysUser::getDelFlag, "0")).stream()
                .map(SysUser::getId).collect(Collectors.toSet());

        // 分批插入用户信息
        int batchSize = 1000;
        log.warn("<=========================用户信息,共{}条数据", users.size());
        for (int i = 0; i < users.size(); i += batchSize) {
            int end = Math.min(i + batchSize, users.size());
            TransactionDefinition definition = new DefaultTransactionDefinition();
            TransactionStatus status = transactionManager.getTransaction(definition);
            List<SysUser> subList = users.subList(i, end);
            try {

                sysUserMapper.insertOrUpdateBatch(subList);
                transactionManager.commit(status);
            } catch (Exception e) {
                transactionManager.rollback(status);
                log.error("<========================= 插入用户信息失败:{}", e.getMessage());
                for (SysUser user : subList) {
                    log.error("<=========================失败用户 id:{}", user.getId());
                }

            }
        }
        log.warn("<=========================用户信息插入完成");


        // 查询深大管理员
        SysUser shenDaAdmin = sysUserMapper.selectOne(Wrappers.<SysUser>lambdaQuery().eq(SysUser::getUsername, DfljCommonComstants.SZHG_ADMIN_USERNAME).eq(SysUser::getDelFlag, "0").last("limit 1"));
        // 查询用户信息
        Set<String> newUserIds = users.stream().map(SysUser::getId).collect(Collectors.toSet());
        if (shenDaAdmin != null) {
            newUserIds.add(shenDaAdmin.getId());
        }
        // 移除不存在的用户
        List<String> delUserIds = oldUserIds.stream()
                .filter(id -> !newUserIds.contains(id))
                .toList();
        if (!delUserIds.isEmpty()) {
            log.warn("无效用户信息,共{}条数据", delUserIds.size());
            // 删除不存在的用户
            sysUserMapper.update(Wrappers.<SysUser>lambdaUpdate()
                    .set(SysUser::getDelFlag, "1")
                    .in(SysUser::getId, delUserIds));
        }

        log.warn("无效用户信息更新完成");


        Set<String> oldUserDeptIds = sysUserDeptMapper.selectList(Wrappers.<SysUserDept>lambdaQuery().select(SysUserDept::getId).eq(SysUserDept::getDelFlag, "0")).stream()
                .map(SysUserDept::getId).collect(Collectors.toSet());

        log.warn("<=========================用户部门信息,共{}条数据", userDepts.size());
        // 分批插入用户部门信息
        for (int i = 0; i < userDepts.size(); i += batchSize) {
            int end = Math.min(i + batchSize, userDepts.size());
            List<SysUserDept> subList = userDepts.subList(i, end);
            TransactionDefinition definition = new DefaultTransactionDefinition();
            TransactionStatus status = transactionManager.getTransaction(definition);
            try {
                sysUserDeptMapper.insertOrUpdateBatch(subList);
                transactionManager.commit(status);
            } catch (Exception e) {
                transactionManager.rollback(status);
                log.error("<========================= 插入用户部门信息失败:{}", e.getMessage());
                for (SysUserDept userDept : subList) {
                    log.error("<=========================失败用户部门 id:{}", userDept.getId());
                }
            }
        }
        log.warn("<=========================用户部门信息插入完成");
        // 查询用户和部门的中间表信息
        Set<String> newUserDeptIds = userDepts.stream().map(SysUserDept::getId).collect(Collectors.toSet());
        if (shenDaAdmin != null) {
            // 添加深大管理员的用户部门中间表信息
            List<String> shenDaAdminUserDepts = sysUserDeptMapper.selectList(
                            Wrappers.<SysUserDept>lambdaQuery()
                                    .select(SysUserDept::getId)
                                    .eq(SysUserDept::getUserId, shenDaAdmin.getId())
                                    .eq(SysUserDept::getDelFlag, "0")
                    ).stream()
                    .map(SysUserDept::getId)
                    .toList();
            newUserDeptIds.addAll(shenDaAdminUserDepts);
        }
        // 移除不存在的用户部门中间表
        List<String> delUserDeptIds = oldUserDeptIds.stream()
                .filter(id -> !newUserDeptIds.contains(id))
                .toList();
        if (!delUserDeptIds.isEmpty()) {
            log.warn("无效用户部门中间表信息,共{}条数据", delUserDeptIds.size());
            // 删除不存在的用户部门中间表
            sysUserDeptMapper.update(Wrappers.<SysUserDept>lambdaUpdate()
                    .set(SysUserDept::getDelFlag, "1")
                    .in(SysUserDept::getId, delUserDeptIds));
        }
        log.warn("无效用户部门中间表信息更新完成");

    }

    /**
     * 同步部门信息
     */
    public void sychonizedDeptInfo(Map<String, List<OrganizationChildren>> groupInfos) {
        List<SyncDeptInfo> deptInfos = dataConvertService.convertToDeptInfo(groupInfos);

        Set<String> oldDeptIds = sysDeptMapper.selectList(Wrappers.<SysDept>lambdaQuery().select(SysDept::getId).eq(SysDept::getDelFlag, "0")).stream()
                .map(SysDept::getId).collect(Collectors.toSet());

        List<SysDept> depts = deptInfos.stream().map(SysDept::of).toList();
//        sysDeptService.saveOrUpdateBatch(depts, 1000);
        log.warn("<=========================部门信息,共{}条数据", depts.size());
        // 分批插入部门信息
        int batchSize = 1000;
        for (int i = 0; i < depts.size(); i += batchSize) {
            int end = Math.min(i + batchSize, depts.size());
            TransactionDefinition definition = new DefaultTransactionDefinition();
            TransactionStatus status = transactionManager.getTransaction(definition);
            try {
                List<SysDept> subList = depts.subList(i, end);
                sysDeptMapper.insertOrUpdateBatch(subList);
                transactionManager.commit(status);
            } catch (Exception e) {
                transactionManager.rollback(status);
                log.error("<========================= 插入部门信息失败:{}", e.getMessage());
                for (SysDept dept : depts) {
                    log.error("<=========================失败部门 id:{}", dept.getId());
                }
            }
        }
        log.warn("<=========================部门信息插入完成");

        Set<String> newDeptIds = depts.stream().map(SysDept::getId).collect(Collectors.toSet());
        //移除不存在的部门
        List<String> delDeptIds = oldDeptIds.stream()
                .filter(id -> !newDeptIds.contains(id))
                .toList();
        if (!delDeptIds.isEmpty()) {
            log.warn("无效部门信息,共{}条数据", delDeptIds.size());
            // 删除不存在的部门
            sysDeptMapper.update(Wrappers.<SysDept>lambdaUpdate()
                    .set(SysDept::getDelFlag, "1")
                    .in(SysDept::getId, delDeptIds));
        }
        log.warn("无效部门信息更新完成");
    }

    /**
     * 同步领导表
     *
     * @param groupInfos
     */
    private void sychonizedApprovalInfo(Map<String, List<OrganizationChildren>> groupInfos) {
        Set<String> oldApprovalIds = sysApprovalMapper.selectList(Wrappers.<SysApproval>lambdaQuery().select(SysApproval::getId).eq(SysApproval::getDelFlag, "0")).stream()
                .map(SysApproval::getId).collect(Collectors.toSet());

        // 1. 根据当前用户先更新approval信息的基础信息
        List<SysApproval> approvals = sysUserMapper.selectAsApprovals().stream().peek(
                a->{
                    a.setUpdateBy("admin");
                    a.setUpdateTime(LocalDateTime.now());
                    a.setUpdateDate(LocalDateTime.now());
                    a.setCreateBy("admin");
                    a.setCreateTime(LocalDateTime.now());
                    a.setCreateDate(LocalDateTime.now());
                    a.setDelFlag("0");
                }
        ).toList();
        int batchSize = 500;
        for (int i = 0; i < approvals.size(); i += batchSize) {
            int end = Math.min(i + batchSize, approvals.size());
            List<SysApproval> subList = approvals.subList(i, end);
            TransactionDefinition definition = new DefaultTransactionDefinition();
            TransactionStatus status = transactionManager.getTransaction(definition);
            try {
                sysApprovalMapper.insertOrUpdateBatch(subList);
                transactionManager.commit(status);
            } catch (Exception e) {
                transactionManager.rollback(status);
                log.error("<========================= 插入领导信息失败:{}", e.getMessage());
                for (SysApproval approval : subList) {
                    log.error("<=========================失败领导 id:{}", approval.getId());
                }
            }
        }
        //2. 查询当前新的领导信息
        Set<String> newApprovalIds = approvals.stream().map(SysApproval::getId).collect(Collectors.toSet());
        // 移除不存在的领导
        List<String> delApprovalIds = oldApprovalIds.stream()
                .filter(id -> !newApprovalIds.contains(id))
                .toList();
        if (!delApprovalIds.isEmpty()) {
            log.warn("无效领导信息,共{}条数据", delApprovalIds.size());
            // 删除不存在的领导
            sysApprovalMapper.update(Wrappers.<SysApproval>lambdaUpdate()
                    .set(SysApproval::getDelFlag, "1")
                    .in(SysApproval::getId, delApprovalIds));
        }

        log.warn("无效领导信息更新完成");

        // 3. 第二阶段并行任务 : 同步组派驻信息以及领导信息 ,进行更新
        CompletableFuture<Void> stage2 = CompletableFuture.allOf(
                runAsyncWithLog("获取组派驻组信息",
                        () -> syncPaizhuFromSanTongYiFomal(groupInfos,newApprovalIds)),
                runAsyncWithLog("获取领导信息",
                        () -> syncDataFromSanTongYiFomal(groupInfos,newApprovalIds)));
        stage2.join();


    }

    /**
     * 同步组派驻信息
     */
    private void syncPaizhuFromSanTongYiFomal(Map<String, List<OrganizationChildren>> groupInfos, Set<String> newApprovalIds) {
        // 远程获取领导信息 部门全路径-> 对应的领导信息
        Map<String, List<UsersInGroups>> usersInGroups = dataConvertService.getAllUserInfoGroups(groupInfos, ApprovalDeptType.PAIZHU);
        log.warn("<============================== 组派驻组信息完成,共{}条数据", usersInGroups.values().stream().mapToInt(List::size).sum());

        List<SyncApprovalInfo> approvalInfos = dataConvertService.convertToPaizhuApprovalInfo(groupInfos, usersInGroups);
        List<SysApproval> approvals = approvalInfos.stream().map(SysApproval::of)
                .filter(a->newApprovalIds.contains(a.getId())).toList();

        // 分批插入组派驻信息
        log.warn("<=========================组派驻信息,共{}条数据", approvals.size());
        int batchSize = 1000;
        for (int i = 0; i < approvals.size(); i += batchSize) {
            int end = Math.min(i + batchSize, approvals.size());
            List<SysApproval> subList = approvals.subList(i, end);
            TransactionDefinition definition = new DefaultTransactionDefinition();
            TransactionStatus status = transactionManager.getTransaction(definition);
            try {
                for(SysApproval approval:subList) {
                    sysApprovalMapper.updateById(approval);
                }
                transactionManager.commit(status);
            } catch (Exception e) {
                transactionManager.rollback(status);
                log.error("<========================= 插入组派驻信息失败:{}", e.getMessage());
                for (SysApproval approval : subList) {
                    log.error("<========================= 失败组派驻 id:{}", approval.getId());
                }
            }
        }
        log.warn("<=========================组派驻信息插入完成");
    }

    /**
     * 通过领导信息到 sys_approval表中
     */
    private void syncDataFromSanTongYiFomal(Map<String, List<OrganizationChildren>> groupInfos, Set<String> newApprovalIds) {
        // 远程获取领导信息 部门全路径-> 对应的领导信息
        Map<String, List<UsersInGroups>> usersInGroups = dataConvertService.getAllUserInfoGroups(groupInfos, ApprovalDeptType.LEADER);
        log.warn("<============================== 领导信息完成,共{}条数据", usersInGroups.values().stream().mapToInt(List::size).sum());
        // 根据groupInfos和usersInGroups，转换为最新的领导信息
        List<SyncApprovalInfo> approvalInfos = dataConvertService.converToDataApprovalInfo(groupInfos, usersInGroups);
        List<SysApproval> approvals = approvalInfos.stream().map(SysApproval::of)
                .filter(a->newApprovalIds.contains(a.getId())).toList();
//        sysApprovalService.saveOrUpdateBatch(approvals);
        log.warn("<=========================领导信息,共{}条数据", approvals.size());
        // 分批插入领导信息
        int batchSize = 1000;
        for (int i = 0; i < approvals.size(); i += batchSize) {
            int end = Math.min(i + batchSize, approvals.size());
            List<SysApproval> subList = approvals.subList(i, end);
            TransactionDefinition definition = new DefaultTransactionDefinition();
            TransactionStatus status = transactionManager.getTransaction(definition);
            try {
                for(SysApproval approval:subList) {
                    sysApprovalMapper.updateById(approval);
                }


                transactionManager.commit(status);
            } catch (Exception e) {
                transactionManager.rollback(status);
                log.error("<========================= 插入领导信息失败:{}", e.getMessage());
                for (SysApproval approval : subList) {
                    log.error("<=========================失败领导 id:{}", approval.getId());
                }
            }
        }
        log.warn("<=========================领导信息插入完成");
    }

    /**
     * 根据同步后的数据，更新用户的userFlag字段，该字段维护在用户和部门的中间表中
     */

    public void updateUserFlag() {
        TransactionDefinition definition = new DefaultTransactionDefinition();
        TransactionStatus status = transactionManager.getTransaction(definition);
        try {
            /**
             *1. 查询出 拥有派驻组的三级部门
             * 2. 查询出符合条件的所有子部门
             * 3. 根据部门id匹配出所有的用户信息
             * 4. 更新相应的字段值
             */
            SysDept shenzhenDept = findAllParentDept();
            //查询出 拥有派驻组的三级部门
            LambdaQueryWrapper<SysDept> deptEntityWrapper = new LambdaQueryWrapper<>();
            deptEntityWrapper.in(SysDept::getName, BaseConstants.LISHUGAUN_LIST)
                    .eq(SysDept::getParentId, shenzhenDept.getId())
            ;
            List<SysDept> deptList = sysDeptMapper.selectList(deptEntityWrapper);

            //查询出符合条件的所有子部门
            List<SysDept> retDepts = new ArrayList<>();
            deptList.forEach(parentDept -> findChildrenDept(parentDept, retDepts));

            //根据部门id匹配出所有的用户信息
            List<String> deptIds = retDepts.stream().map(SysDept::getId).collect(Collectors.toList());
            // 查询出匹配的信息，设置userFlag为隶属关
            LambdaQueryWrapper<SysUserDept> userDeptEntityWrapper = new LambdaQueryWrapper<>();
            userDeptEntityWrapper.in(SysUserDept::getDeptId, deptIds);
            sysUserDeptMapper.selectList(userDeptEntityWrapper).forEach(userDept -> {
                userDept.setUserFlag(DfljCommonComstants.USER_FLAG_LISHUGUAN);
                sysUserDeptMapper.updateById(userDept);
            });
            // 查询出不匹配的信息，设置userFlag为职能单位
            LambdaQueryWrapper<SysUserDept> userDeptEntityWrapper2 = new LambdaQueryWrapper<>();
            userDeptEntityWrapper2.notIn(SysUserDept::getDeptId, deptIds);
            sysUserDeptMapper.selectList(userDeptEntityWrapper2).forEach(userDept -> {
                userDept.setUserFlag(DfljCommonComstants.USER_FLAG_ZHINENG);
                sysUserDeptMapper.updateById(userDept);
            });
            transactionManager.commit(status);
        } catch (Exception e) {
            transactionManager.rollback(status);
            log.error("<========================= 更新用户状态标志失败:{}", e.getMessage());
        }
    }


    // 封装带日志的异步执行方法
    private CompletableFuture<Void> runAsyncWithLog(String taskName, Runnable task) {
        log.warn("==============================》开始{}", taskName);
        return CompletableFuture.runAsync(() -> {
            try {
                task.run();
                log.warn("<============================== {}完成", taskName);
            } catch (Exception e) {
                log.error("{}执行失败", taskName, e);
                throw e;
            }
        }, executorService);
    }

    /**
     * 查询深圳海关的部门信息
     *
     * @return
     */
    private SysDept findAllParentDept() {
        LambdaQueryWrapper<SysDept> deptEntityWrapper = new LambdaQueryWrapper<>();
        deptEntityWrapper.eq(SysDept::getName, "深圳海关");
        return sysDeptMapper.selectOne(deptEntityWrapper);
    }

    /**
     * 查询一个模块下的所有子模块
     *
     * @param parentDept
     * @param childrenDepts
     */
    private void findChildrenDept(SysDept parentDept, List<SysDept> childrenDepts) {
        LambdaQueryWrapper<SysDept> menuEntityWrapper = new LambdaQueryWrapper<>();
        menuEntityWrapper.eq(SysDept::getParentId, parentDept.getId());
        List<SysDept> depts = sysDeptMapper.selectList(menuEntityWrapper);
        if (depts.size() > 0) {
            // 添加父模块
            childrenDepts.add(parentDept);
            // 存在子模块
            depts.stream().forEach(dept -> findChildrenDept(dept, childrenDepts));
        } else {
            childrenDepts.add(parentDept);
        }
    }

    public void judeIsOrNotChargeBack(Map<String, List<OrganizationChildren>> groupInfos) {

        List<OrganizationChildren> userInfoGroup = groupInfos.get(OrganizationChildrenType.USERS.getValue());
        if( userInfoGroup == null || userInfoGroup.isEmpty()) {
            return;
        }
        // 如果是智慧管理，需要执行以下判断
        if (Integer.valueOf(1).equals(zkbhProperties.getSystemFlag())) {
            // 根据用户信息进行分组,处理处有岗位变更的用户信息
            Map<String, List<OrganizationChildren>> userDeptInfoMap = userInfoGroup.stream().collect(Collectors.groupingBy(OrganizationChildren::getUser_guid));
            List<OrganizationChildren> hasChangedUserIdList = new ArrayList<>();
            userDeptInfoMap.forEach((k, v) -> {
                String userId = k.replaceAll("-", "");
                List<String> userDeptIdSet = v.stream().map(t -> t.getParent_guid().replaceAll("-", "")).collect(Collectors.toList());
                QueryWrapper<SysUserDept> userDeptEntityWrapper = new QueryWrapper<>();
                if (Boolean.TRUE.equals(zkbhProperties.getFlagAllHistory())) {
                    // 对全量的历史数据进行对比撤权
                    userDeptEntityWrapper.eq("user_id", userId);
                } else {
                    userDeptEntityWrapper.eq("user_id", userId).eq("del_flag", "0");
                }
                List<String> origionUserDeptSet = sysUserDeptMapper.selectList(userDeptEntityWrapper).stream().map(SysUserDept::getDeptId).collect(Collectors.toList());
                // 判断原数据中是否在指定的科室信息中（包含 派驻纪检组 | 人事政工科 | 人事科 | 党风党纪科 | 综合科）
                Boolean retFlag = judgeIsOrNotChargeBackPermissionDept(origionUserDeptSet, userDeptIdSet, v.get(0));
                if (retFlag) {
                    // 说明需要撤回权限
                    hasChangedUserIdList.add(v.get(0));
                }
            });
            log.warn("被撤回权限的信息汇总：共：" + hasChangedUserIdList.size() + ",分别是：" + hasChangedUserIdList.stream().map(org -> "【" + org.getDisplay_name() + "-" + org.getPerson_id() + "】").collect(Collectors.joining(",")));
        } else {
            // 对于执纪审查，需要判断是否调出监察室，如果调出监察室，就需要撤回权限
            // 根据用户信息进行分组,处理处有岗位变更的用户信息
            Map<String, List<OrganizationChildren>> userDeptInfoMap = userInfoGroup.stream().collect(Collectors.groupingBy(OrganizationChildren::getUser_guid));
            List<OrganizationChildren> hasChangedUserIdList = new ArrayList<>();
            userDeptInfoMap.forEach((k, v) -> {
                String userId = k.replaceAll("-", "");
                List<String> userDeptIdSet = v.stream().map(t -> t.getParent_guid().replaceAll("-", "")).collect(Collectors.toList());
                LambdaQueryWrapper<SysUserDept> userDeptEntityWrapper = new LambdaQueryWrapper<>();

                if (Boolean.TRUE.equals(zkbhProperties.getFlagAllHistory())) {
                    // 对全量的历史数据进行对比撤权
                    userDeptEntityWrapper.eq(SysUserDept::getUserId, userId);
                } else {
                    userDeptEntityWrapper.eq(SysUserDept::getUserId, userId).eq(SysUserDept::getDelFlag, "0");
                }
                List<String> origionUserDeptSet = sysUserDeptMapper.selectList(userDeptEntityWrapper).stream().map(SysUserDept::getDeptId).collect(Collectors.toList());
                // 判断原数据中是否在指定的科室信息中（包含 监察室）
                Boolean retFlag = judgeIsOrNotChargeBackPermissionDeptFromZJSC(origionUserDeptSet, userDeptIdSet, v.get(0));
                if (retFlag) {
                    // 说明需要撤回权限
                    hasChangedUserIdList.add(v.get(0));
                }
            });
            log.warn("被撤回权限的信息汇总：共：" + hasChangedUserIdList.size() + ",分别是：" + hasChangedUserIdList.stream().map(org -> "【" + org.getDisplay_name() + "-" + org.getPerson_id() + "】").collect(Collectors.joining(",")));

        }
    }

    /* 1  查到的所有的部门包含指定部门的人，2.当前H4a中的uer_id对于dept_id的list*/
    private Boolean judgeIsOrNotChargeBackPermissionDept
    (List<String> deptIdSetOrigion, List<String> deptIdListNew, OrganizationChildren org) {
        if (deptIdSetOrigion.size() == 0) {
            deptIdSetOrigion.add("-1");
        }
        LambdaQueryWrapper<SysDept> deptEntityWrapper = new LambdaQueryWrapper<>();
//        deptEntityWrapper.in("id", deptIdSetOrigion);
        deptEntityWrapper.in(SysDept::getId, deptIdSetOrigion);
        List<SysDept> deptList = sysDeptMapper.selectList(deptEntityWrapper);
        List<String> deptNameList = deptList.stream().map(SysDept::getDeptAllPath).collect(Collectors.toList());
        List<String> origion = deptNameList.stream().filter(path ->
                (path.contains("派驻纪检组") && path.contains("党委第"))
                        || path.contains("人事政工科")
                        || path.contains("人事科")
                        || path.contains("党风党纪科")
                        || path.contains("综合科")
                        || path.contains("监察室")
        ).collect(Collectors.toList());
        if (origion.size() == 0) {
            return false; // 不需要撤销权限
        }
        // 如果满足的部门信息中，有一个被调离了，那么需要撤销所有权限
        if (deptIdListNew.size() == 0) {
            deptIdListNew.add("-1");
        }
        LambdaQueryWrapper<SysDept> deptEntityWrapper1 = new LambdaQueryWrapper<>();
        deptEntityWrapper1.in(SysDept::getId, deptIdListNew);
        List<SysDept> deptList1 = sysDeptMapper.selectList(deptEntityWrapper);
        // 新的部门
        List<String> newDeptNameList = deptList1.stream().map(SysDept::getDeptAllPath).collect(Collectors.toList());
        // 老的部门


        if (origion.stream().allMatch(name -> newDeptNameList.contains(name))) {
            // 不需要撤销权限
            return false;
        } else {
            // 发送消息
            log.warn("老部门：" + org + "|| 新部门" + newDeptNameList);
            String detailContent = "【智慧纪检】提示您，【" + org.getPerson_id() + "】" + org.getFirst_name() + org.getLast_name() + "有部门调动，原部门" + origion + "新部门" + newDeptNameList;
            String hrefContent = "【智慧纪检】权限清除需要您操作";

            // 查询信息数据监督科所有人选
            LambdaQueryWrapper<SysUserDept> wrapper = new LambdaQueryWrapper<>();
//            wrapper.where("dept_id={0}","");
            wrapper.eq(SysUserDept::getDeptId, "");
            List<SysUserDept> userDepts = sysUserDeptMapper.selectList(wrapper);
            userDepts.forEach(user_id -> {
                LambdaQueryWrapper<SysUser> sysUserEntityWrapper = new LambdaQueryWrapper<>();
                sysUserEntityWrapper.eq(SysUser::getId, user_id);
                SysUser currentUser = sysUserMapper.selectOne(sysUserEntityWrapper);
                String toId = currentUser.getUserSantongyiId();
                String toName = currentUser.getRealname();

//                try {
//                    RestUtils.sendMsgDefault("新增待办项目", "权限删除有一条待办记录", toId, toName);
//                } catch (IOException var7) {
//                    throw new RuntimeException(var7);
//                }

//                try {
//                    Object deptResult = RestUtils.sendMsgDefault("新增待办项目",
//                            "权限删除有一条待办记录",
//                            toId,
//                            toName
//                    );
//                } catch (IOException e) {
//                    throw new RuntimeException(e);
//                }

                // todo
//                CommonServiceImpl commonService = new CommonServiceImpl();
//                commonService.sendMsgToHB2012(detailContent , hrefContent , fromId , fromName , toId , toName);


            });

            return true;
        }
    }

    private Boolean judgeIsOrNotChargeBackPermissionDeptFromZJSC
            (List<String> deptIdSetOrigion, List<String> deptIdListNew, OrganizationChildren org) {
        if (deptIdSetOrigion.size() == 0) {
            deptIdSetOrigion.add("-1");
        }
//        EntityWrapper<Dept> deptEntityWrapper = new EntityWrapper<>();
        LambdaQueryWrapper<SysDept> deptEntityWrapper = new LambdaQueryWrapper<>();
//        deptEntityWrapper.in("id", deptIdSetOrigion);
        deptEntityWrapper.in(SysDept::getId, deptIdSetOrigion);
        List<SysDept> deptList = sysDeptMapper.selectList(deptEntityWrapper);
        List<String> deptNameList = deptList.stream().map(SysDept::getDeptAllPath).collect(Collectors.toList());
        List<String> origion = deptNameList.stream().filter(path -> path.contains("监察室")).collect(Collectors.toList());
        if (origion.size() == 0) {
            return false; // 不需要撤销权限
        }
        // 如果满足的部门信息中，有一个被调离了，那么需要撤销所有权限
        if (deptIdListNew.size() == 0) {
            deptIdListNew.add("-1");
        }
        LambdaQueryWrapper<SysDept> deptEntityWrapper1 = new LambdaQueryWrapper<>();
//        deptEntityWrapper1.in("id", deptIdListNew);
        deptEntityWrapper1.in(SysDept::getId, deptIdListNew);
        List<SysDept> deptList1 = sysDeptMapper.selectList(deptEntityWrapper1);
        List<String> newDeptNameList = deptList1.stream().map(SysDept::getDeptAllPath).collect(Collectors.toList());
        if (origion.stream().allMatch(name -> newDeptNameList.contains(name))) {
            // 不需要撤销权限
            return false;
        } else {
            // 需要撤销权限 todo 排除 5317901
//            if("f6b2206a9b794804b360a472216e0cd0".equals(org.getUser_guid().replaceAll("-", "")) || "5317901".equals(org.getPerson_id())){
//                System.out.println("白名单");
//                System.out.println("白名单");
//                System.out.println("白名单");
//                System.out.println("白名单");
//                System.out.println("白名单");
//                System.out.println("白名单");
//                System.out.println("白名单");
//                System.out.println("白名单");
//                System.out.println("白名单");
//                System.out.println("白名单");
//                System.out.println("白名单");
//                System.out.println("白名单");
//            }else{
//                chargeBackPermission(org, org.getUser_guid().replaceAll("-", ""));
//            }
//            chargeBackPermission(org, org.getUser_guid().replaceAll("-", ""));
            return true;
        }
    }


}