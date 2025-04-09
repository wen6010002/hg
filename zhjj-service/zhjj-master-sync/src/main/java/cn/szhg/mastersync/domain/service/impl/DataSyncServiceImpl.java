package cn.szhg.mastersync.domain.service.impl;


import cn.gov.customs.casp.sdk.h4a.entity.OrganizationChildren;
import cn.gov.customs.casp.sdk.h4a.entity.UsersInGroups;
import cn.szhg.mastersync.domain.constant.ApprovalDeptType;
import cn.szhg.mastersync.domain.constant.BaseConstants;
import cn.szhg.mastersync.domain.constant.DfljCommonComstants;
import cn.szhg.mastersync.domain.constant.OrganizationChildrenType;
import cn.szhg.mastersync.domain.entity.master.SysDept;
import cn.szhg.mastersync.domain.entity.master.SysUser;
import cn.szhg.mastersync.domain.entity.master.SysUserDept;
import cn.szhg.mastersync.domain.entity.sync.*;
import cn.szhg.mastersync.domain.service.*;
import cn.szhg.mastersync.infrastructure.mysql.mapper.SysDeptMapper;
import cn.szhg.mastersync.infrastructure.mysql.mapper.SysUserDeptMapper;
import cn.szhg.mastersync.infrastructure.mysql.mapper.SysUserMapper;
import cn.szhg.mastersync.properties.ZkbhProperties;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.DefaultTransactionDefinition;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.*;
import java.util.concurrent.*;
import java.util.function.Supplier;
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
    private SysDeptService sysDeptService;

    @Autowired
    private SysUserDeptMapper sysUserDeptMapper;

    @Autowired
    private SysUserDeptService sysUserDeptService;


    @Autowired
    private SysUserMapper sysUserMapper;

    @Autowired
    private SysUserService sysUserService;

    @Autowired // 指定事务管理器
    private PlatformTransactionManager transactionManager;

    @Autowired
    private TransactionTemplate transactionTemplate;

    private final ExecutorService executorService = new ThreadPoolExecutor(2, 8, 120L, TimeUnit.SECONDS, new ArrayBlockingQueue<>(8), new ThreadPoolExecutor.CallerRunsPolicy());


    @Override
    public void syncAllOldUserInfo() {
        try {
            log.warn("==============================》开始从三通一正获取数据组织机构信息");
            Map<String, List<OrganizationChildren>> groupInfos = dataConvertService.getAllOrganizationChildren();
            log.warn("<============================== 三通一正数据获取完成组织机构信息,共{}条数据", groupInfos.values().stream().mapToInt(List::size).sum());

            Future<Map<String, List<UsersInGroups>>> paizuUsersInGroupsFuture = executorService.submit(() -> dataConvertService.getAllUserInfoGroups(groupInfos, ApprovalDeptType.PAIZHU));
            Future<Map<String, List<UsersInGroups>>> leaderUsersInGroupsFuture = executorService.submit(() -> dataConvertService.getAllUserInfoGroups(groupInfos, ApprovalDeptType.LEADER));
            log.warn("==============================》开始同步部门信息");
            sychonizedDeptInfo(groupInfos);
            log.warn("<============================== 部门信息同步完成");
            // 第一阶段并行任务
            log.warn("==============================》开始同步用户和中间表用户信息");
            sychonizedUserInfo(groupInfos);
            log.warn("<============================== 用户和中间表信息同步完成");

            Map<String, List<UsersInGroups>> usersInGroups = paizuUsersInGroupsFuture.get();

            log.warn("==============================》开始同步派驻信息");
            syncPaizhuFromSanTongYiFomal(groupInfos, usersInGroups);
            log.warn("<============================== 同步派驻信息完成");

            Map<String, List<UsersInGroups>> leaderUsersInGroups = leaderUsersInGroupsFuture.get();
            log.warn("==============================》开始同步领导信息");
            syncDataFromSanTongYiFomal(groupInfos, leaderUsersInGroups);
            log.warn("<============================== 同步领导信息完成");

            updateUserFlag();
            updateDelInfo();


        } catch (Exception e) {
            log.error("数据同步发生异常", e);
            throw new RuntimeException("数据同步失败", e);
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

    private <T> CompletableFuture<T> supplyAsyncWithLog(String taskName, Supplier<T> supplier) {
        log.warn("==============================》开始{}", taskName);
        return CompletableFuture.supplyAsync(() -> {
            try {
                T result = supplier.get();
                log.warn("<============================== {}完成", taskName);
                return result;
            } catch (Exception e) {
                log.error("{}执行失败", taskName, e);
                throw e;
            }
        }, executorService);
    }

    /**
     * 根据部门三统一id获取部门id
     *
     * @param deptSantongyiIds 部门三统一id
     * @return 对应的部门id
     */
    private Map<String, String> getDeptSantongyiIdMap(List<String> deptSantongyiIds) {
        // 获取部门三统一id
        return sysDeptMapper.selectList(
                        new LambdaQueryWrapper<SysDept>()
//                                .in(SysDept::getDeptSantongyiId, deptSantongyiIds)
                                .select(SysDept::getId, SysDept::getDeptSantongyiId))
                .stream().collect(Collectors.toMap(SysDept::getDeptSantongyiId, SysDept::getId));
    }

    /**
     * 根据用户三统一id获取用户id
     *
     * @param userSantongyiIds 用户三统一id
     * @return 对应的用户id
     */
    private Map<String, String> getUserSantongyiIdMap(List<String> userSantongyiIds) {
        // 获取用户三统一id
        return sysUserMapper.selectList(
                        new LambdaQueryWrapper<SysUser>()
//                                .in(SysUser::getUserSantongyiId, userSantongyiIds)
                                .select(SysUser::getId, SysUser::getUserSantongyiId))
                .stream().collect(Collectors.toMap(SysUser::getUserSantongyiId, SysUser::getId));
    }

    /**
     * 根据部门和用户三统一id获取部门和用户id
     */
    private Map<String, String> getUserDeptSantongyiIdMap(List<SysUserDept> userDepts) {
        // 获取用户三统一id
        List<SysUserDept> santongyiUserIdAndsantongyiDeptIdList = userDepts.stream().map(userDept -> {
            SysUserDept userDept1 = new SysUserDept();
            userDept1.setUserSantongyiId(userDept.getUserSantongyiId());
            userDept1.setDeptSantongyiId(userDept.getDeptSantongyiId());
            return userDept1;
        }).filter(userDept -> ObjectUtils.allNotNull(userDept.getUserSantongyiId(), userDept.getDeptSantongyiId())).toList();
        return sysUserDeptMapper.selectList(
                        new LambdaQueryWrapper<SysUserDept>()
                                .select(SysUserDept::getId, SysUserDept::getUserSantongyiId, SysUserDept::getDeptSantongyiId))
                .stream().collect(Collectors.toMap(userDept -> userDept.getUserSantongyiId() + userDept.getDeptSantongyiId(), SysUserDept::getId));
    }


    /**
     * 同步部门信息
     */
    public void sychonizedDeptInfo(Map<String, List<OrganizationChildren>> groupInfos) {
        List<SyncDeptInfo> deptInfos = dataConvertService.convertToDeptInfo(groupInfos);
        List<SysDept> depts = deptInfos.stream().map(SysDept::of).toList();
        log.warn("<=========================部门信息,共{}条数据", depts.size());
        // 分批插入部门信息
        //查询statonyiIds和对应的id
        List<String> santongyiIds = depts.stream().map(SysDept::getDeptSantongyiId).toList();
        Map<String, String> deptSantongyiIdMap = this.getDeptSantongyiIdMap(santongyiIds);
        List<SysDept> updateDepts = new ArrayList<>();
        List<SysDept> insertDepts = new ArrayList<>();
        //去重
        Set<String> deptSantongyiIdSet = new HashSet<>();
        for (int i = 0; i < depts.size(); i++) {
            SysDept dept = depts.get(i);
            //去重
            if (deptSantongyiIdSet.contains(dept.getDeptSantongyiId())) {
                continue;
            }
            deptSantongyiIdSet.add(dept.getDeptSantongyiId());
            String id = deptSantongyiIdMap.get(dept.getDeptSantongyiId());
            if (id != null) {
                dept.setId(id);
                updateDepts.add(dept);
            } else {
                insertDepts.add(dept);
            }
        }

        int batchSize = 500;
        //新增
        for (int i = 0; i < insertDepts.size(); i += batchSize) {
            int end = Math.min(i + batchSize, depts.size());
            List<SysDept> subList = insertDepts.subList(i, end);
            transactionTemplate.execute(status -> {
                try {
                    sysDeptService.saveBatch(subList, batchSize);
                    return true;
                } catch (Exception e) {
                    log.error("<========================= 插入部门信息失败:{}", e.getMessage());
                    for (SysDept dept : subList) {
                        log.error("<=========================失败部门 id:{}", dept.getId());
                    }
                    return false;
                }
            });
        }

        //更新
        for (int i = 0; i < updateDepts.size(); i += batchSize) {
            int end = Math.min(i + batchSize, depts.size());
            List<SysDept> subList = updateDepts.subList(i, end);
            transactionTemplate.execute(status -> {
                try {
                    sysDeptService.updateBatchById(subList, batchSize);
                    return true;
                } catch (Exception e) {
                    e.printStackTrace();
                    log.error("<========================= 更新部门信息失败:{}", e.getMessage());
                    for (SysDept dept : subList) {
                        log.error("<=========================失败部门 id:{}", dept.getId());
                    }
                    return false;
                }
            });
        }

        log.warn("<=========================部门信息插入完成");

        log.warn("<=========================更新部门的父部门id");
        transactionTemplate.execute(status -> {
            try {
                List<SysDept> idAndParentIds = sysDeptMapper.selectAllIdAndParentIdForUpdate();
                sysDeptService.updateBatchById(idAndParentIds);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                log.warn("<=========================更新部门的父部门id失败" + e.getMessage());
                return false;
            }
        });
        log.warn("<=========================更新部门的父部门id完成");
    }

    private void syncByUsersAndUserDepts(List<SysUser> users, List<SysUserDept> userDepts, String mode) {
        //获取用户三统一id
        List<String> userSantongyiIds = users.stream().map(SysUser::getUserSantongyiId).distinct().toList();
        Map<String, String> userSantongyiIdToIdMap = this.getUserSantongyiIdMap(userSantongyiIds);


        // 根据三统一id补充新增用户和更新用户
        List<SysUser> insertUser = new ArrayList<>();
        List<SysUser> updateUser = new ArrayList<>();
        Set<String> userSantongyiIdSet = new HashSet<>();
        for (SysUser user : users) {
            //去重
            if (userSantongyiIdSet.contains(user.getUserSantongyiId())) {
                continue;
            }
            userSantongyiIdSet.add(user.getUserSantongyiId());

            String userId = userSantongyiIdToIdMap.get(user.getUserSantongyiId());
            if (userId != null) {
                user.setId(userId);
                updateUser.add(user);
            } else {
                insertUser.add(user);
            }
        }
        //批量更新用户信息
        // 分批插入用户信息
        int batchSize = 1000;
        log.warn("<=========================新增{}信息,共{}条数据", mode, insertUser.size());
        for (int i = 0; i < insertUser.size(); i += batchSize) {
            int end = Math.min(i + batchSize, insertUser.size());
            List<SysUser> subList = insertUser.subList(i, end);
            transactionTemplate.execute(status -> {
                try {
                    sysUserService.saveBatch(subList, batchSize);
                    return true;
                } catch (Exception e) {
                    log.error("<========================= 插入{}信息失败:{}", mode, e.getMessage());
                    for (SysUser user : subList) {
                        log.error("<=========================失败{}id:{}", mode, user.getId());
                    }
                    return false;
                }
            });
        }
        log.warn("<========================={}信息插入完成", mode);
        log.warn("<=========================更新{}信息,共{}条数据", mode, updateUser.size());
        for (int i = 0; i < updateUser.size(); i += batchSize) {
            int end = Math.min(i + batchSize, updateUser.size());
            List<SysUser> subList = updateUser.subList(i, end);
            transactionTemplate.execute(status -> {
                try {
                    sysUserService.updateBatchById(subList, batchSize);
                    return true;
                } catch (Exception e) {
                    log.error("<========================= 更新{}信息失败:{}", mode, e.getMessage());
                    for (SysUser user : subList) {
                        log.error("<=========================失败{} id:{}", mode, user.getId());
                    }
                    return false;
                }
            });
        }
        log.warn("<========================={}信息更新完成", mode);

        log.warn("<========================={}部门信息,共{}条数据", mode, userDepts.size());
        //根据三统一id补充新增用户和更新用户
        //获取三统一用户id+三统一部门id->用户部门中间表id
        //1.重新获取用户三统一id
        userSantongyiIdToIdMap = this.getUserSantongyiIdMap(userSantongyiIds);
        //2.获取部门三统一id
        List<String> deptSantongyiIds = userDepts.stream().map(SysUserDept::getDeptSantongyiId).distinct().toList();
        Map<String, String> deptSantongyiIdToIdMap = this.getDeptSantongyiIdMap(deptSantongyiIds);
        //3.获取用户三统一id+部门三统一id->用户部门中间表id
        Map<String, String> userDeptSantongyiIdToIdMap = this.getUserDeptSantongyiIdMap(userDepts);

        List<SysUserDept> updateUserDepts = new ArrayList<>();
        List<SysUserDept> insertUserDepts = new ArrayList<>();
        //去重
        Set<String> userDeptSantongyiIdSet = new HashSet<>();
        //根据三统一id补充新增用户和更新用户
        for (SysUserDept userDept : userDepts) {
            String userDeptSantongyiId = userDept.getUserSantongyiId() + userDept.getDeptSantongyiId();
            //去重
            if (userDeptSantongyiIdSet.contains(userDeptSantongyiId)) {
                continue;
            }
            userDeptSantongyiIdSet.add(userDeptSantongyiId);
            String userDeptId = userDeptSantongyiIdToIdMap.get(userDeptSantongyiId);
            if (userDeptId != null) {
                userDept.setId(userDeptId);
                updateUserDepts.add(userDept);
            } else {
                String userId = userSantongyiIdToIdMap.get(userDept.getUserSantongyiId());
                String deptId = deptSantongyiIdToIdMap.get(userDept.getDeptSantongyiId());
                if (userId != null && deptId != null) {
                    userDept.setUserId(userId);
                    userDept.setDeptId(deptId);
                    insertUserDepts.add(userDept);
                } else {
                    userDept.setUserId("");
                    userDept.setDeptId("");
                    insertUserDepts.add(userDept);
                }
            }
        }
        // 分批插入用户部门信息
        for (int i = 0; i < insertUserDepts.size(); i += batchSize) {
            int end = Math.min(i + batchSize, insertUserDepts.size());
            List<SysUserDept> subList = insertUserDepts.subList(i, end);
            transactionTemplate.execute(status -> {
                try {
                    sysUserDeptService.saveBatch(subList, batchSize);
                    return true;
                } catch (Exception e) {
                    log.error("<========================= 插入{}部门信息失败:{}", mode, e.getMessage());
                    for (SysUserDept userDept : subList) {
                        log.error("<=========================失败{}部门 id:{}", mode, userDept.getId());
                    }
                    return false;
                }
            });
        }
        log.warn("<========================={}部门信息插入完成", mode);

        // 分批更新用户部门信息
        for (int i = 0; i < updateUserDepts.size(); i += batchSize) {
            int end = Math.min(i + batchSize, updateUserDepts.size());
            List<SysUserDept> subList = updateUserDepts.subList(i, end);
            transactionTemplate.execute(status -> {
                try {
                    sysUserDeptService.updateBatchById(subList, batchSize);
                    return true;
                } catch (Exception e) {
                    log.error("<========================= 更新{}部门信息失败:{}", mode, e.getMessage());
                    for (SysUserDept userDept : subList) {
                        log.error("<=========================失败{}部门 id:{}", mode, userDept.getId());
                    }
                    return false;
                }
            });
        }
        log.warn("<========================={}部门信息更新完成", mode);
    }

    /**
     * 同步用户信息以及用户和部门中间表信息
     */
    public void sychonizedUserInfo(Map<String, List<OrganizationChildren>> groupInfos) {
        List<SyncUserAndUserDept> userAndUserDeptList = dataConvertService.convertToUserAndUserDept(groupInfos);


        List<SyncUserInfo> userInfos = userAndUserDeptList.stream().map(SyncUserAndUserDept::getUser).toList();
        List<SyncUserDeptInfo> userDeptList = userAndUserDeptList.stream().map(SyncUserAndUserDept::getUserDept).toList();

        List<SysUser> users = userInfos.stream().map(SysUser::fromSyncUserInfo).distinct().toList();
        List<SysUserDept> userDepts = userDeptList.stream().map(SysUserDept::of).distinct().toList();

        this.syncByUsersAndUserDepts(users, userDepts, "用户");
    }

    /**
     * 同步组派驻信息
     */
    private void syncPaizhuFromSanTongYiFomal(Map<String, List<OrganizationChildren>> groupInfos, Map<String, List<UsersInGroups>> usersInGroups) {
        List<SyncApprovalInfo> approvalInfos = dataConvertService.convertToPaizhuApprovalInfo(groupInfos, usersInGroups);
        List<SysUser> approvals = approvalInfos.stream().map(SysUser::fromSyncApprovalInfo).toList();
        List<SysUserDept> userDepts = approvalInfos.stream().map(SysUserDept::fromSyncApprovalInfo).toList();

        this.syncByUsersAndUserDepts(approvals, userDepts, "组派驻");
    }

    /**
     * 通过领导信息到 sys_approval表中
     */
    private void syncDataFromSanTongYiFomal(Map<String, List<OrganizationChildren>> groupInfos, Map<String, List<UsersInGroups>> usersInGroups) {
        List<SyncApprovalInfo> approvalInfos = dataConvertService.converToDataApprovalInfo(groupInfos, usersInGroups);
        List<SysUser> approvals = approvalInfos.stream().map(SysUser::fromSyncApprovalInfo).toList();
        List<SysUserDept> userDepts = approvalInfos.stream().map(SysUserDept::fromSyncApprovalInfo).toList();
        this.syncByUsersAndUserDepts(approvals, userDepts, "领导");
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
            deptEntityWrapper.in(SysDept::getName, BaseConstants.LISHUGAUN_LIST).eq(SysDept::getParentId, shenzhenDept.getId());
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


    /**
     * 同步数据后，更新没有被更新的数据
     * ok
     */
    public void updateDelInfo() {
        TransactionDefinition definition = new DefaultTransactionDefinition();
        TransactionStatus status = transactionManager.getTransaction(definition);
        try {
            log.warn("更新无效数据开始....");
            // 查询用户信息
            QueryWrapper<SysUser> sysUserEntityWrapper = new QueryWrapper<>();
            sysUserEntityWrapper.eq("del_flag", "0");
            sysUserEntityWrapper.apply("TO_DAYS(update_time) != TO_DAYS(now())");
            sysUserMapper.selectList(sysUserEntityWrapper).forEach(sysUser -> {
                log.warn("无效用户：【" + sysUser.getRealname() + "】 " + sysUser.getUsername());
                sysUser.setDelFlag("1");
                sysUserMapper.updateById(sysUser); // 设置不可用
            });

            // 查询部门
            QueryWrapper<SysDept> deptEntityWrapper = new QueryWrapper<>();
            deptEntityWrapper.eq("del_flag", "0");
            deptEntityWrapper.apply("TO_DAYS(update_time) != TO_DAYS(now())");
            sysDeptMapper.selectList(deptEntityWrapper).forEach(sysDept -> {
                log.warn("无效部门：【" + sysDept.getName() + "】 " + sysDept.getDeptAllPath());
                sysDept.setDelFlag("1");
                //
                sysDeptMapper.updateById(sysDept); // 设置不可用
            });

            // 查询用户和部门的中间表
            QueryWrapper<SysUserDept> userDeptEntityWrapper = new QueryWrapper<>();
            deptEntityWrapper.eq("del_flag", "0");
            userDeptEntityWrapper.apply("TO_DAYS(update_time) != TO_DAYS(now())");
            sysUserDeptMapper.selectList(userDeptEntityWrapper).forEach(userDept -> {
                log.warn("无效用户部门中间数据：【userId:" + userDept.getUserId() + "】 【deptId:" + userDept.getDeptId() + "】");
                userDept.setDelFlag("1");
                // 删除，再新增，为了保证id 是随机的
                sysUserDeptMapper.deleteById(userDept);
                sysUserDeptMapper.insert(userDept); // 设置不可用
            });


            // 默认为无效的数据，甲方确认无效的数据，但是在三统一中没有维护start。


            // 默认为无效的数据，甲方确认无效的数据，但是在三统一中没有维护end。
            log.warn("更新无效数据结束");
            transactionManager.commit(status);
        } catch (Exception e) {
            transactionManager.rollback(status);
            log.error("<========================= 更新无效数据失败:{}", e.getMessage());
        }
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
        if (!depts.isEmpty()) {
            // 添加父模块
            childrenDepts.add(parentDept);
            // 存在子模块
            depts.stream().forEach(dept -> findChildrenDept(dept, childrenDepts));
        } else {
            childrenDepts.add(parentDept);
        }
    }


}