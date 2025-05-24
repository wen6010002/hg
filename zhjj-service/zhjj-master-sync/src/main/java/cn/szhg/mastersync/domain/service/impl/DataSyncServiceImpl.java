package cn.szhg.mastersync.domain.service.impl;


import cn.gov.customs.casp.sdk.h4a.entity.OrganizationChildren;
import cn.gov.customs.casp.sdk.h4a.entity.UsersInGroups;
import cn.szhg.api.notice.service.NoticeFacadeService;
import cn.szhg.mastersync.domain.constant.ApprovalDeptType;
import cn.szhg.mastersync.domain.constant.BaseConstants;
import cn.szhg.mastersync.domain.constant.DfljCommonComstants;
import cn.szhg.mastersync.domain.entity.master.SysDept;
import cn.szhg.mastersync.domain.entity.master.SysUser;
import cn.szhg.mastersync.domain.entity.master.SysUserDept;
import cn.szhg.mastersync.domain.entity.master.SysUsersAndUserDepts;
import cn.szhg.mastersync.domain.entity.sync.*;
import cn.szhg.mastersync.domain.service.*;
import cn.szhg.mastersync.infrastructure.properties.NoticeProperties;
import cn.szhg.mastersync.infrastructure.mysql.mapper.SysDeptMapper;
import cn.szhg.mastersync.infrastructure.mysql.mapper.SysUserDeptMapper;
import cn.szhg.mastersync.infrastructure.mysql.mapper.SysUserMapper;
import com.alibaba.fastjson2.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.DefaultTransactionDefinition;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.*;
import java.util.concurrent.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@Slf4j
public class DataSyncServiceImpl implements DataSyncService {


    @Autowired
    private DataConvertService dataConvertService;

    @Autowired
    private NoticeProperties noticeConfig;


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
    @Autowired
    private NoticeFacadeService noticeFacadeService;

    @Override
    public void syncAllOldUserInfo() {
        try {
            log.warn("==============================》开始从三通一正获取数据组织机构信息");
            Map<String, List<OrganizationChildren>> groupInfos = dataConvertService.getAllOrganizationChildren();
            log.warn("<============================== 三通一正数据获取完成组织机构信息,共{}条数据", groupInfos.values().stream().mapToInt(List::size).sum());

            // 部门信息 新增、更新、删除
            log.warn("==============================》开始同步部门信息");
            sychonizedDeptInfo(groupInfos);
            log.warn("<============================== 部门信息同步完成");

            sychonizedAllUserInfoAndUserDept(groupInfos);
            log.warn("<========================================数据同步完成");

        } catch (Exception e) {
            log.error("数据同步发生异常", e);
            throw new RuntimeException("数据同步失败", e);
        }
    }


    /**
     * 同步部门信息
     */
    @Override
    public void sychonizedDeptInfo(Map<String, List<OrganizationChildren>> groupInfos) {
        List<SyncDeptInfo> deptInfos = dataConvertService.convertToDeptInfo(groupInfos);
        List<SysDept> newDepts = deptInfos.stream().map(SysDept::of).toList();
        log.warn("<=========================部门信息,共{}条数据", newDepts.size());
        // 分批插入部门信息
        //查询statonyiIds和对应的id
        List<SysDept> oldAllDepts = sysDeptMapper.selectList(null);
        Map<String, String> getDeptIdByDeptSTYID = oldAllDepts.stream().collect(Collectors.toMap(SysDept::getDeptSantongyiId, SysDept::getId));
        List<SysDept> updateDepts = new ArrayList<>();
        List<SysDept> insertDepts = new ArrayList<>();
        List<String> deleteDepts = new ArrayList<>();

        //去重
        Set<String> deptSantongyiIdSet = new HashSet<>();
        for (SysDept dept : newDepts) {
            //去重
            if (deptSantongyiIdSet.contains(dept.getDeptSantongyiId())) {
                continue;
            }
            deptSantongyiIdSet.add(dept.getDeptSantongyiId());
            String id = getDeptIdByDeptSTYID.get(dept.getDeptSantongyiId());
            if (id != null) {
                dept.setId(id);
                updateDepts.add(dept);
                //移除掉 map 中的对应用户
                getDeptIdByDeptSTYID.remove(dept.getDeptSantongyiId());
            } else {
                insertDepts.add(dept);
            }
        }
        //剩余的就是要删除的部门
        deleteDepts = getDeptIdByDeptSTYID.values().stream().toList();


        //新增
        BatchFun(sysDeptService::saveBatch, insertDepts, (list -> {
            for (SysDept dept : list) {
                log.error("<=========================新增部门失败 id:{}", dept.getId());
            }
        }), 500);
        log.warn("<=========================新增部门信息,共{}条数据", insertDepts.size());
        //更新

        BatchFun(sysDeptService::updateBatchById, updateDepts, (list -> {
            for (SysDept dept : list) {
                log.error("<=========================更新部门失败 id:{}", dept.getId());
            }
        }), 500);
        log.warn("<=========================更新部门信息,共{}条数据", updateDepts.size());

        // 删除 多余的部门
        BatchFun(sysDeptService::removeBatchByIds, deleteDepts, (list -> {
            for (String dept : list) {
                log.error("<=========================删除部门失败 id:{}", dept);
            }
        }), 500);
        log.warn("<=========================删除部门信息,共{}条数据", deleteDepts.size());
        // 查询当前部门id和父部门id
        List<SysDept> idAndParentIds = sysDeptMapper.selectAllIdAndParentIdForUpdate();
        BatchFun(sysDeptService::updateBatchById, idAndParentIds, (list -> {
            for (SysDept dept : list) {
                log.error("<=========================更新部门的父部门id失败 id:{}", dept.getId());
            }
        }), 500);
        log.warn("<=========================更新部门的父部门id完成");
    }

    @Override
    public void sychonizedAllUserInfoAndUserDept(Map<String, List<OrganizationChildren>> groupInfos) {
        List<CompletableFuture<SysUsersAndUserDepts>> syncFutures = List.of(
                CompletableFuture.supplyAsync(() -> sychonizedUserInfo(groupInfos)),
                CompletableFuture.supplyAsync(() -> syncPaizhuFromSanTongYiFomal(groupInfos)),
                CompletableFuture.supplyAsync(() -> syncDataFromSanTongYiFomal(groupInfos))
        );
        // 等待所有异步任务完成
        CompletableFuture.allOf(syncFutures.toArray(new CompletableFuture[0])).join();
        List<SysUsersAndUserDepts> allUserDepts = syncFutures.stream().map(CompletableFuture::join).toList();
        List<SysUser> allNewUsers = allUserDepts.stream().flatMap(userDept -> userDept.getUsers().stream()).toList();

        // 用户部门信息插入用户部门信息
        List<SysUserDept> allNewUserDeptsList = syncFutures.getFirst().join().getUserDepts();

        log.warn("<=========================同步用户部门中间表信息,共{}条数据", allNewUserDeptsList.size());

        List<SysUserDept> oldUserDept = sysUserDeptMapper.selectList(null);
        syncUserDepts(oldUserDept, allNewUserDeptsList);
        log.warn("<========================================同步用户部门中间信息完成");

        updateUserDelInfo(allNewUsers);

        updateUserFlag();

        // 通知用户部门变更
        log.warn("<=========================通知用户部门变更");
        notifyUserDeptChange(oldUserDept);
        log.warn("<=========================通知用户部门变更完成");

    }

    @Override
    public void notifyUserDeptChange(List<SysUserDept> oldUserDepts) {
        // 根据用户->部门分组
        Map<String, Set<String>> getOldUserDeptSetByUserId = oldUserDepts.stream().filter(s -> StringUtils.isNoneEmpty(s.getUserId(), s.getDeptId()))
                .collect(Collectors.groupingBy(SysUserDept::getUserId,
                        Collectors.mapping(SysUserDept::getDeptId, Collectors.toSet())));
        List<SysUserDept> newUserDepts = sysUserDeptMapper.selectList(null);
        Map<String, Set<String>> getNewUserDeptSetByUserId = newUserDepts.stream().filter(s -> StringUtils.isNoneEmpty(s.getUserId(), s.getDeptId()))
                .collect(Collectors.groupingBy(SysUserDept::getUserId,
                        Collectors.mapping(SysUserDept::getDeptId, Collectors.toSet())));
        List<String> changeUserIds = new ArrayList<>();
        // 计算用户部门变更
        //1. 遍历旧的用户部门信息，和新的用户部门信息进行对比，获取到变更的用户id,获取更改和删除的用户id
        for (Map.Entry<String, Set<String>> entry : getOldUserDeptSetByUserId.entrySet()) {
            String userId = entry.getKey();
            Set<String> oldDeptIds = entry.getValue();
            Set<String> newDeptIds = getNewUserDeptSetByUserId.get(userId);
            if (newDeptIds == null || !oldDeptIds.equals(newDeptIds)) {
                changeUserIds.add(userId);
            }
        }
        //2. 获取新增的用户信息
        changeUserIds.addAll(getNewUserDeptSetByUserId.keySet().stream()
                .filter(userId -> !getOldUserDeptSetByUserId.containsKey(userId))
                .toList());

        //3. 查询用户信息
        if (changeUserIds.isEmpty()) {
            log.warn("<=========================没有用户部门变更");
            return;
        }
        log.warn("<=========================用户部门变更,共{}条数据", changeUserIds.size());

        // 查询变更的用户信息
        LambdaQueryWrapper<SysUser> userEntityWrapper = new LambdaQueryWrapper<>();
        userEntityWrapper.in(SysUser::getId, changeUserIds);
        userEntityWrapper.select(SysUser::getId, SysUser::getUserSantongyiId, SysUser::getUsername, SysUser::getRealname);
        List<SysUser> users = sysUserMapper.selectList(userEntityWrapper);
        // 查询部门信息 部门id->部门名称
        LambdaQueryWrapper<SysDept> deptEntityWrapper = new LambdaQueryWrapper<>();
        deptEntityWrapper.select(SysDept::getId, SysDept::getDeptAllPath);
        List<SysDept> depts = sysDeptMapper.selectList(deptEntityWrapper);
        Map<String, String> getDeptNameByDeptId = depts.stream()
                .collect(Collectors.toMap(SysDept::getId, SysDept::getDeptAllPath));

        // 需要发送通知的部门
        // 需要通知的部门id
        Set<String> needNoticeDeptIds = depts.stream()
                .filter(dept -> noticeConfig.getFilterDeptName().stream().anyMatch(dept.getDeptAllPath()::contains))
                .map(SysDept::getId)
                .collect(Collectors.toSet());


        StringBuilder messageBuilder = new StringBuilder();
        for (SysUser user : users) {
            String userId = user.getId();
            String userSantongyiId = user.getUserSantongyiId();
            String username = user.getUsername();
            String realname = Optional.ofNullable(user.getRealname()).orElse("");
            if (StringUtils.isBlank(userSantongyiId) || StringUtils.isBlank(username)) {
                continue;
            }

            Set<String> newDeptIds = getNewUserDeptSetByUserId.getOrDefault(userId, new HashSet<>());
            Set<String> oldDeptIds = getOldUserDeptSetByUserId.getOrDefault(userId, new HashSet<>());
            // 新旧部门都不在需要通知的范围内，则跳过
            if (needNoticeDeptIds.stream().noneMatch(oldDeptIds::contains) && needNoticeDeptIds.stream().noneMatch(newDeptIds::contains)) {
                continue;
            }
            // 计算新增的部门
            List<String> addDeptNames = newDeptIds.stream()
                    .filter(id -> !oldDeptIds.contains(id))
                    .map(getDeptNameByDeptId::get)
                    .filter(Objects::nonNull)
                    .distinct()
                    .toList();
            // 计算删除的的部门
            List<String> deleteDeptNames = oldDeptIds.stream()
                    .filter(id -> !newDeptIds.contains(id))
                    .map(getDeptNameByDeptId::get)
                    .filter(Objects::nonNull)
                    .distinct()
                    .toList();

            // 发送通知
            messageBuilder.append("【").append(username).append("】").append(realname);
            if (!deleteDeptNames.isEmpty()) {
                messageBuilder.append("\n调出:").append(String.join(",", deleteDeptNames));
            }
            if (!addDeptNames.isEmpty()) {
                messageBuilder.append("\n调入:").append(String.join(",", addDeptNames));
            }
            messageBuilder.append("\n");
        }
        log.warn("用户部门变更通知:{}", messageBuilder.toString());
        List<String> noticeUsernames = noticeConfig.getUsernames();
        if (noticeUsernames.isEmpty()) {
            log.warn("<=========================没有需要通知的用户");
            return;
        }

        List<SysUser> noticeUsers = sysUserMapper.selectList(
                new LambdaQueryWrapper<SysUser>()
                        .in(SysUser::getUsername, noticeUsernames)
                        .select(SysUser::getId, SysUser::getUserSantongyiId, SysUser::getUsername, SysUser::getRealname));
        for (SysUser user : noticeUsers) {
            String userId = user.getId();
            String userSantongyiId = user.getUserSantongyiId();
            String username = user.getUsername();
            String realname = Optional.ofNullable(user.getRealname()).orElse("");
            if (StringUtils.isBlank(userSantongyiId) || StringUtils.isBlank(username)) {
                continue;
            }
            // 发送通知
            Thread.ofVirtual().start(() -> {
                log.info("<=========================发送通知给用户:【{}】 {}", username, realname);
                noticeFacadeService.sendH2012Notice(userSantongyiId, username, messageBuilder.toString());
            });
        }

    }

    /**
     * 同步用户信息以及用户和部门中间表信息
     *
     * @return
     */
    public SysUsersAndUserDepts sychonizedUserInfo(Map<String, List<OrganizationChildren>> groupInfos) {

        List<SyncUserAndUserDept> userAndUserDeptList = dataConvertService.convertToUserAndUserDept(groupInfos);
        List<SyncUserInfo> userInfos = userAndUserDeptList.stream().map(SyncUserAndUserDept::getUser).toList();
        List<SysUser> users = userInfos.stream().map(SysUser::fromSyncUserInfo).toList();
        List<SysUserDept> userDepts = (userAndUserDeptList.stream().map(SyncUserAndUserDept::getUserDept).map(SysUserDept::fromSyncUserDeptInfo).toList());
        //  只新增或更新用户表
        this.syncUsers(users);
        return new SysUsersAndUserDepts(users, userDepts);
    }

    /**
     * 同步组派驻信息
     */
    private SysUsersAndUserDepts syncPaizhuFromSanTongYiFomal(Map<String, List<OrganizationChildren>> groupInfos) {
        // 先远程获取数据
        Map<String, List<UsersInGroups>> paizuUsersInGroups = dataConvertService.getAllUserInfoGroups(groupInfos, ApprovalDeptType.PAIZHU);

//        log.warn("<=========================派驻组信息,共{}条数据", paizuUsersInGroups.values().stream().mapToInt(List::size).sum());
//        if (!paizuUsersInGroups.values().isEmpty()) {
//            paizuUsersInGroups.values().stream().flatMap(List::stream).limit(10).forEach(usersInGroups -> {
//                log.warn("<=========================派驻组信息:{}", JSON.toJSONString(usersInGroups));
//            });
//        }
        // 再将数据进行转换
        List<SyncApprovalInfo> approvalInfos = dataConvertService.convertToPaizhuApprovalInfo(groupInfos, paizuUsersInGroups);
        List<SysUser> approvals = approvalInfos.stream().map(SysUser::fromSyncApprovalInfo).toList();
        List<SysUserDept> userDepts = approvalInfos.stream().map(SysUserDept::fromSyncApprovalInfo).toList();
//        log.warn("<=========================转换后派驻组信息,共{}条数据", approvals.size());
//        // 打印
//        if (!approvals.isEmpty()) {
//            approvals.stream().limit(10).forEach(sysUser -> {
//                log.warn("<=========================派驻组信息:{}", sysUser);
//            });
//        }
//        log.warn("<=========================派驻组部门信息,共{}条数据", userDepts.size());
//        if (!userDepts.isEmpty()) {
//            userDepts.stream().limit(10).forEach(sysUserDept -> {
//                log.warn("<=========================派驻组部门信息:{}", sysUserDept);
//            });
//        }
        //只更新或新增用户表
        this.syncUsers(approvals);
        return new SysUsersAndUserDepts(approvals, userDepts);
    }

    /**
     * 同步领导信息
     */
    private SysUsersAndUserDepts syncDataFromSanTongYiFomal(Map<String, List<OrganizationChildren>> groupInfos) {
        // 先远程获取数据
        Map<String, List<UsersInGroups>> paizuUsersInGroups = dataConvertService.getAllUserInfoGroups(groupInfos, ApprovalDeptType.LEADER);
//        log.warn("<=========================领导组信息,共{}条数据", paizuUsersInGroups.values().stream().mapToInt(List::size).sum());
//        if (!paizuUsersInGroups.values().isEmpty()) {
//            paizuUsersInGroups.values().stream().flatMap(List::stream).limit(10).forEach(usersInGroups -> {
//                log.warn("<=========================领导组信息:{}", JSON.toJSONString(usersInGroups));
//            });
//        }
        // 再将数据进行转换
        List<SyncApprovalInfo> approvalInfos = dataConvertService.converToDataApprovalInfo(groupInfos, paizuUsersInGroups);
        List<SysUser> approvals = approvalInfos.stream().map(SysUser::fromSyncApprovalInfo).toList();
        List<SysUserDept> userDepts = approvalInfos.stream().map(SysUserDept::fromSyncApprovalInfo).toList();

//        log.warn("<=========================领导组信息,共{}条数据", approvals.size());
//        if (!approvals.isEmpty()) {
//            approvals.stream().limit(10).forEach(sysUser -> {
//                log.warn("<=========================领导组信息:{}", sysUser);
//            });
//        }
//        log.warn("<=========================领导组部门信息,共{}条数据", userDepts.size());
//        if (!userDepts.isEmpty()) {
//            userDepts.stream().limit(10).forEach(sysUserDept -> {
//                log.warn("<=========================领导组部门信息:{}", sysUserDept);
//            });
//        }
        // 只更新或新增用户表
        this.syncUsers(approvals);
        return new SysUsersAndUserDepts(approvals, userDepts);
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

    public void updateUserDelInfo(List<SysUser> allNewUsers) {
        // 删除无用用户信息
        Set<String> newUserSTYIdSet = allNewUsers.stream().map(SysUser::getUserSantongyiId).collect(Collectors.toSet());
        // 查询所有用户的三统一id和对应的id
        Map<String, String> getUserIdByUserSantongyiId = getUserIdByUserSantongyiIdMap();
        // 获取待删除的用户id
        List<String> deleteUserIds = getUserIdByUserSantongyiId.entrySet().stream()
                .filter(entry -> !newUserSTYIdSet.contains(entry.getKey()))
                .map(Map.Entry::getValue)
                .toList();
        // 删除无用用户信息
        log.warn("<=========================删除无用用户信息,共{}条数据", deleteUserIds.size());
        BatchFun(sysUserService::removeBatchByIds, deleteUserIds, (list -> {
            for (String userId : list) {
                log.error("<=========================删除用户失败 id:{}", userId);
            }
        }), 500);
        log.warn("<=========================删除无用用户信息完成");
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

    /**
     * 根据部门三统一id获取部门id
     *
     * @param deptSantongyiIds 部门三统一id
     * @return 对应的部门id
     */
    private Map<String, String> getDeptIdByDeptSantongyiIdMap(List<String> deptSantongyiIds) {
        if (deptSantongyiIds.isEmpty()) {
            return new HashMap<>();
        }
        // 获取部门三统一id
        return sysDeptMapper.selectList(
                        new LambdaQueryWrapper<SysDept>()
                                .in(SysDept::getDeptSantongyiId, deptSantongyiIds)
                                .select(SysDept::getId, SysDept::getDeptSantongyiId))
                .stream().collect(Collectors.toMap(SysDept::getDeptSantongyiId, SysDept::getId));
    }

    private Map<String, String> getUserIdByUserSantongyiIdMap() {
        return sysUserMapper.selectList(
                        new LambdaQueryWrapper<SysUser>()
                                .select(SysUser::getId, SysUser::getUserSantongyiId))
                .stream().collect(Collectors.toMap(SysUser::getUserSantongyiId, SysUser::getId));
    }

    /**
     * 根据用户三统一id获取用户id
     *
     * @param userSantongyiIds 用户三统一id
     * @return 对应的用户id
     */
    private Map<String, String> getUserIdByUserSantongyiIdMap(List<String> userSantongyiIds) {
        if (userSantongyiIds.isEmpty()) {
            return new HashMap<>();
        }
        // 获取用户三统一id
        return sysUserMapper.selectList(
                        new LambdaQueryWrapper<SysUser>()
                                .in(SysUser::getUserSantongyiId, userSantongyiIds)
                                .select(SysUser::getId, SysUser::getUserSantongyiId))
                .stream().collect(Collectors.toMap(SysUser::getUserSantongyiId, SysUser::getId));
    }

    private void syncUsers(List<SysUser> newUsers) {
        //获取用户三统一id
        List<String> userSantongyiIds = newUsers.stream().map(SysUser::getUserSantongyiId).distinct().toList();
        Map<String, String> getUserIdByUserSantongyiId = this.getUserIdByUserSantongyiIdMap(userSantongyiIds);


        // 根据三统一id补充新增用户和更新用户
        List<SysUser> insertUser = new ArrayList<>();
        List<SysUser> updateUser = new ArrayList<>();
        Set<String> userSantongyiIdSet = new HashSet<>();
        for (SysUser user : newUsers) {
            //去重
            if (userSantongyiIdSet.contains(user.getUserSantongyiId())) {
                continue;
            }
            userSantongyiIdSet.add(user.getUserSantongyiId());

            String userId = getUserIdByUserSantongyiId.get(user.getUserSantongyiId());
            if (userId != null) {
                user.setId(userId);
                updateUser.add(user);
            } else {
                insertUser.add(user);
            }
        }
        //批量更新用户信息
        // 分批插入用户信息
        log.warn("<=========================新增用户信息,共{}条数据", insertUser.size());

        BatchFun(sysUserService::saveBatch, insertUser, (list -> {
            for (SysUser user : list) {
                log.error("<=========================新增用户失败 id:{}", user.getId());
            }
        }));
        log.warn("<=========================更新用户信息,共{}条数据", updateUser.size());
        BatchFun(sysUserService::updateBatchById, updateUser, (list -> {
            for (SysUser user : list) {
                log.error("<=========================更新用户失败 id:{}", user.getId());
            }
        }));
        log.warn("<=========================用户信息更新完成");
        ;

    }

    public void syncUserDepts(List<SysUserDept> currUserDept, List<SysUserDept> newUserDepts) {
        List<String> userSantongyiIds = newUserDepts.stream().map(SysUserDept::getUserSantongyiId).distinct().toList();
        //1.重新获取用户三统一id
        Map<String, String> getUserIdByUserSantongyiId = this.getUserIdByUserSantongyiIdMap(userSantongyiIds);
        //2.获取部门三统一id
        List<String> deptSantongyiIds = newUserDepts.stream().map(SysUserDept::getDeptSantongyiId).distinct().toList();
        Map<String, String> getDeptIdByDeptSantongyiId = this.getDeptIdByDeptSantongyiIdMap(deptSantongyiIds);


        // 1. 查出原先所有的用户部门中间表，
        //2.  以部门为key,对信息进行分组 三统一部门id->三统一用户id->当前的中间表的id
        Map<String, Map<String, String>> currUserSTYIdMapGetByDeptSTY =
                currUserDept.stream().collect(Collectors.groupingBy(SysUserDept::getDeptSantongyiId,
                        Collectors.toMap(SysUserDept::getUserSantongyiId, SysUserDept::getId)));

        //3.  遍历当前的用户中间表，判断是否存在，如果存在则添加到待更新的集合中，并且原先的集合移除掉；如果不存在则添加到待新增的集合中；剩下的就是待删除的集合
        List<SysUserDept> updateUserDepts = new ArrayList<>();
        List<SysUserDept> insertUserDepts = new ArrayList<>();
        List<String> deleteUserDepts = new ArrayList<>();
        Map<String, Set<String>> getFindUserSTYIdSetByDeptSTYId = new HashMap<>();
        for (SysUserDept userDept : newUserDepts) {
            // 如果重复则跳过
            if (getFindUserSTYIdSetByDeptSTYId.getOrDefault(userDept.getDeptSantongyiId(), Set.of()).contains(userDept.getUserSantongyiId())) {
                continue;
            }
            // 插入已发现的 用户部门id，避免重复
            getFindUserSTYIdSetByDeptSTYId.computeIfAbsent(userDept.getDeptSantongyiId(), k -> new HashSet<>()).add(userDept.getUserSantongyiId());

            Map<String, String> getUserDeptIdByUserSTYId = currUserSTYIdMapGetByDeptSTY.get(userDept.getDeptSantongyiId());
            if (getUserDeptIdByUserSTYId != null) {
                String currUserDeptId = getUserDeptIdByUserSTYId.get(userDept.getUserSantongyiId());
                if (currUserDeptId != null) {
                    userDept.setId(currUserDeptId);
                    userDept.setUserId(getUserIdByUserSantongyiId.get(userDept.getUserSantongyiId()));
                    userDept.setDeptId(getDeptIdByDeptSantongyiId.get(userDept.getDeptSantongyiId()));
                    updateUserDepts.add(userDept);

                    //移除掉 map 中的对应用户
                    getUserDeptIdByUserSTYId.remove(userDept.getUserSantongyiId());
                } else {
                    userDept.setUserId(getUserIdByUserSantongyiId.get(userDept.getUserSantongyiId()));
                    userDept.setDeptId(getDeptIdByDeptSantongyiId.get(userDept.getDeptSantongyiId()));
                    insertUserDepts.add(userDept);
                }
            } else {
                userDept.setUserId(getUserIdByUserSantongyiId.get(userDept.getUserSantongyiId()));
                userDept.setDeptId(getDeptIdByDeptSantongyiId.get(userDept.getDeptSantongyiId()));
                insertUserDepts.add(userDept);
            }
        }
        // 遍历剩余的map
        deleteUserDepts = currUserSTYIdMapGetByDeptSTY.values().stream()
                .flatMap(map -> map.values().stream())
                .toList();

        log.warn("<=========================用户部门中间表信息,共{}条数据", newUserDepts.size());
        log.warn("<=========================新增用户部门中间表信息,共{}条数据", insertUserDepts.size());
        // 分批插入用户信息
        BatchFun(sysUserDeptService::saveBatch, insertUserDepts, (list -> {
            for (SysUserDept userDept : list) {
                log.error("<=========================新增用户失败 userId:{},deptId:{}", userDept.getUserId(), userDept.getDeptId());
            }
        }));

        log.warn("<=========================更新用户部门中间表信息,共{}条数据", updateUserDepts.size());
        // 分批更新用户部门信息
        BatchFun(sysUserDeptService::updateBatchById, updateUserDepts, (list -> {
            for (SysUserDept userDept : list) {
                log.error("<=========================更新用户部门中间表失败 id:{}", userDept.getId());
            }
        }));
        log.warn("<=========================删除用户部门中间表信息,共{}条数据", deleteUserDepts.size());
        // 分批次删除用户信息
        BatchFun(sysUserDeptService::removeByIds, deleteUserDepts, (list -> {
            for (String userDeptId : list) {
                log.error("<=========================删除用户部门中间表失败 id:{}", userDeptId);
            }
        }));

    }

    /**
     * 批量执行方法
     *
     * @param fun    执行方法
     * @param datas  数据
     * @param logger 打印日志
     */
    public <T> void BatchFun(Function<List<T>, Boolean> fun, List<T> datas, Consumer<List<T>> logger) {
        BatchFun(fun, datas, logger, 1000);
    }

    /**
     * 批量执行方法
     *
     * @param fun       执行方法
     * @param datas     数据
     * @param logger    打印日志
     * @param batchsize 批量大小
     */

    public <T> void BatchFun(Function<List<T>, Boolean> fun, List<T> datas, Consumer<List<T>> logger,
                             int batchsize) {
        for (int i = 0; i < datas.size(); i += batchsize) {
            int end = Math.min(i + batchsize, datas.size());
            List<T> subList = datas.subList(i, end);
            transactionTemplate.execute(status -> {
                try {
                    return fun.apply(subList);
                } catch (Exception e) {
                    logger.accept(subList);
                    return false;
                }
            });
        }
    }


}