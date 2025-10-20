package cn.szhg.oa.service.jdgz.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.api.admin.response.data.DeptInfo;
import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.api.admin.service.SysUserDeptFacadeService;
import cn.szhg.oa.domain.entity.SysProcess;
import cn.szhg.oa.domain.entity.jdgz.JdgzydLabel;
import cn.szhg.oa.domain.entity.jdgz.PoliticalSupervise;
import cn.szhg.oa.domain.entity.jdgz.SuperviseWorkLog;
import cn.szhg.oa.domain.entity.jdgz.request.JdgzCheckRequest;
import cn.szhg.oa.domain.entity.jdgz.request.ZzjdFeedbackRequest;
import cn.szhg.oa.domain.entity.jdgz.request.ZzjdPageRequest;
import cn.szhg.oa.domain.enums.common.type.OaModelTypeEnums;
import cn.szhg.oa.domain.enums.common.type.ProcessCheckTypeEnums;
import cn.szhg.oa.domain.enums.common.type.ProcessOperateTypeEnums;
import cn.szhg.oa.domain.enums.jdgz.status.PoliticalSuperviseStatusEnums;
import cn.szhg.oa.domain.enums.jdgz.type.SuperviseApplicationTypeEnums;
import cn.szhg.oa.domain.enums.jdgz.type.SuperviseWorkLogTypeEnums;
import cn.szhg.oa.infrastructure.mysql.mapper.PoliticalSuperviseMapper;
import cn.szhg.oa.service.common.SysProcessService;
import cn.szhg.oa.service.jdgz.PoliticalSuperviseService;
import cn.szhg.oa.service.jdgz.SuperviseWorkLogService;
import cn.szhg.oa.util.UserInfoUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PoliticalSuperviseServiceImpl extends ServiceImpl<PoliticalSuperviseMapper, PoliticalSupervise> implements PoliticalSuperviseService {

    private final SysProcessService sysProcessService;

    private final SysUserDeptFacadeService sysUserDeptFacadeService;

    private final SuperviseWorkLogService superviseWorkLogService;

    @Override
    public Page<PoliticalSupervise> pageQueryCreate(ZzjdPageRequest request) {
        Page<PoliticalSupervise> page = new Page<>(request.getCurrentPage(), request.getPageSize());

        // 获取当前用户id
        String userId = (String) StpUtil.getLoginId();

        // 查询创建者为当前用户
        LambdaQueryWrapper<PoliticalSupervise> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(PoliticalSupervise::getCreateBy, userId);

        // 设置监督类型
        queryWrapper.eq(PoliticalSupervise::getType,request.getType());

        // 查询主表状态为【保存】、【已退回】、【待反馈】、【反馈后已退回，待反馈】
        queryWrapper.in(PoliticalSupervise::getStatus,
                PoliticalSuperviseStatusEnums.SAVE.getValue(),
                PoliticalSuperviseStatusEnums.RETURNED.getValue(),
                PoliticalSuperviseStatusEnums.TODO_FEEDBACK.getValue(),
                PoliticalSuperviseStatusEnums.FEEDBACK_AND_RETURNED.getValue());

        // 条件查询
        // 监督工作情况
        queryWrapper.like(StrUtil.isNotBlank(request.getWorkSituation()), PoliticalSupervise::getWorkSituation, request.getWorkSituation());
        // 标签id
        queryWrapper.eq(StrUtil.isNotBlank(request.getLabelId()), PoliticalSupervise::getLabelId, request.getLabelId());
        // 创建人部门
        queryWrapper.eq(StrUtil.isNotBlank(request.getDeptName()), PoliticalSupervise::getDeptName, request.getDeptName());
        // 创建时间
        queryWrapper.between(ObjUtil.isNotNull(request.getStartDate()),
                PoliticalSupervise::getCreateTime,
                request.getStartDate(),
                request.getEndDate());
        // 状态
        queryWrapper.eq(ObjUtil.isNotNull(request.getStatus()), PoliticalSupervise::getStatus, request.getStatus());

        // 排序
        if (StrUtil.isNotBlank(request.getOrderByColumn())) {
            if (StrUtil.equals(request.getOrderByColumn(), "startDate")) {
                queryWrapper.orderBy(true, request.getIsAsc(), PoliticalSupervise::getStartDate);
            } else if (StrUtil.equals(request.getOrderByColumn(), "createTime")) {
                queryWrapper.orderBy(true, request.getIsAsc(), PoliticalSupervise::getCreateTime);
            }
        }

        return page(page, queryWrapper);
    }

    @Override
    public Page<PoliticalSupervise> pageQueryTodo(ZzjdPageRequest request) {
        Page<PoliticalSupervise> page = new Page<>(request.getCurrentPage(), request.getPageSize());

        // 获取当前用户id
        String currentUserId = (String) StpUtil.getLoginId();

        // 获取当前用户的部门Id
        List<DeptInfo> deptId = sysUserDeptFacadeService.getDeptsByUserId(currentUserId).getDatas();
        List<String> deptIdList = deptId.stream()
                .map(DeptInfo::getId)
                .collect(Collectors.toList());

        // 查询待办流程的预期操作对象为当前对象
        List<String> mainIds = sysProcessService.listObjs(new LambdaQueryWrapper<SysProcess>()
                        .select(SysProcess::getMainId)
                        .and(wrapper -> wrapper
                                .eq(SysProcess::getExpectObjId, currentUserId)
                                .or()
                                .in(SysProcess::getExpectObjId, deptIdList)
                                .or()
                                .eq(SysProcess::getCurrentObjId, currentUserId)
                        )
                        .eq(SysProcess::getMainType, request.getType()),
                obj -> (String) obj
        );

        LambdaQueryWrapper<PoliticalSupervise> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(PoliticalSupervise::getId, mainIds);
        // 查询主表状态为【待派驻组组长审批】、【待纪检监察一科审批】、【待监察室室领导审批】、【反馈,待派驻组组长审批】
        queryWrapper.in(PoliticalSupervise::getStatus,
                PoliticalSuperviseStatusEnums.TODO_APPROVE_GROUP.getValue(),
                PoliticalSuperviseStatusEnums.TODO_APPROVE_JC_YK.getValue(),
                PoliticalSuperviseStatusEnums.TODO_APPROVE_JC_LEADER.getValue(),
                PoliticalSuperviseStatusEnums.FEEDBACK_AND_TODO_APPROVE_GROUP.getValue());

        // 条件查询
        // 监督工作情况
        queryWrapper.like(StrUtil.isNotBlank(request.getWorkSituation()), PoliticalSupervise::getWorkSituation, request.getWorkSituation());
        // 标签id
        queryWrapper.eq(StrUtil.isNotBlank(request.getLabelId()), PoliticalSupervise::getLabelId, request.getLabelId());
        // 创建人部门
        queryWrapper.eq(StrUtil.isNotBlank(request.getDeptName()), PoliticalSupervise::getDeptName, request.getDeptName());
        // 创建时间
        queryWrapper.between(ObjUtil.isNotNull(request.getStartDate()),
                PoliticalSupervise::getCreateTime,
                request.getStartDate(),
                request.getEndDate());
        // 状态
        queryWrapper.eq(ObjUtil.isNotNull(request.getStatus()), PoliticalSupervise::getStatus, request.getStatus());

        // 排序
        if (StrUtil.isNotBlank(request.getOrderByColumn())) {
            if (StrUtil.equals(request.getOrderByColumn(), "startDate")) {
                queryWrapper.orderBy(true, request.getIsAsc(), PoliticalSupervise::getStartDate);
            } else if (StrUtil.equals(request.getOrderByColumn(), "createTime")) {
                queryWrapper.orderBy(true, request.getIsAsc(), PoliticalSupervise::getCreateTime);
            }
        }

        return page(page, queryWrapper);
    }

    @Override
    public Page<PoliticalSupervise> pageQuerySummary(ZzjdPageRequest request) {
        Page<PoliticalSupervise> page = new Page<>(request.getCurrentPage(), request.getPageSize());

        // 获取当前用户id
        String currentUserId = (String) StpUtil.getLoginId();

        // 查询待办流程的预期操作对象为当前对象
        List<String> mainIds = sysProcessService.listObjs(new LambdaQueryWrapper<SysProcess>()
                        .select(SysProcess::getMainId)
                        .and(wrapper -> wrapper
                                .eq(SysProcess::getExpectObjId, currentUserId)
                                .or()
                                .eq(SysProcess::getCurrentObjId, currentUserId)
                        )
                        .eq(SysProcess::getMainId, request.getType()),
                obj -> (String) obj
        );

        LambdaQueryWrapper<PoliticalSupervise> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(PoliticalSupervise::getId, mainIds);

        // 条件查询
        // 监督工作情况
        queryWrapper.like(StrUtil.isNotBlank(request.getWorkSituation()), PoliticalSupervise::getWorkSituation, request.getWorkSituation());
        // 标签id
        queryWrapper.eq(StrUtil.isNotBlank(request.getLabelId()), PoliticalSupervise::getLabelId, request.getLabelId());
        // 创建人部门
        queryWrapper.eq(StrUtil.isNotBlank(request.getDeptName()), PoliticalSupervise::getDeptName, request.getDeptName());
        // 创建时间
        queryWrapper.between(ObjUtil.isNotNull(request.getStartDate()),
                PoliticalSupervise::getCreateTime,
                request.getStartDate(),
                request.getEndDate());
        // 状态
        queryWrapper.eq(ObjUtil.isNotNull(request.getStatus()), PoliticalSupervise::getStatus, request.getStatus());

        // 排序
        if (StrUtil.isNotBlank(request.getOrderByColumn())) {
            if (StrUtil.equals(request.getOrderByColumn(), "startDate")) {
                queryWrapper.orderBy(true, request.getIsAsc(), PoliticalSupervise::getStartDate);
            } else if (StrUtil.equals(request.getOrderByColumn(), "createTime")) {
                queryWrapper.orderBy(true, request.getIsAsc(), PoliticalSupervise::getCreateTime);
            }
        }

        return page(page, queryWrapper);
    }

    @Override
    public PoliticalSupervise queryById(String id) {

        // 获取发现问题内容
        List<String> problemContents = superviseWorkLogService.listObjs(
                new LambdaQueryWrapper<SuperviseWorkLog>()
                        .select(SuperviseWorkLog::getContent)
                        .eq(SuperviseWorkLog::getMainId, id)
                        .eq(SuperviseWorkLog::getType, SuperviseWorkLogTypeEnums.PROBLEM.getCode()),
                obj -> (String) obj
        );

        // 获取提出意见内容
        List<String> suggestionContents = superviseWorkLogService.listObjs(
                new LambdaQueryWrapper<SuperviseWorkLog>()
                        .select(SuperviseWorkLog::getContent)
                        .eq(SuperviseWorkLog::getMainId, id)
                        .eq(SuperviseWorkLog::getType, SuperviseWorkLogTypeEnums.SUGGESTION.getCode()),
                obj -> (String) obj
        );

        // 查询主表
        PoliticalSupervise supervise = getById(id);
        supervise.setProblemContents(problemContents);
        supervise.setSuggestionContents(suggestionContents);

        return supervise;
    }

    @Override
    public List<SysProcess> queryProcessById(String id) {
        return sysProcessService.getListByMainId(id);
    }

    @Override
    public Boolean deleteById(String id) {
        // 删除问题和意见记录
        superviseWorkLogService.remove(new LambdaQueryWrapper<SuperviseWorkLog>().eq(SuperviseWorkLog::getMainId,id));

        return removeById(id) && sysProcessService.remove(new LambdaQueryWrapper<SysProcess>().eq(SysProcess::getMainId, id));
    }

    @Transactional
    public Boolean createOnlySave(PoliticalSupervise politicalSupervise) {

        // 获取当前用户id
        String userId = (String) StpUtil.getLoginId();
        // 获取用户信息
        UserInfo user = (UserInfo) StpUtil.getSession().get(userId);

        // 设置状态
        politicalSupervise.setStatus(PoliticalSuperviseStatusEnums.SAVE.getValue());
        // 设置创建人信息
        politicalSupervise.setCreateBy(userId);
        politicalSupervise.setCreateName(UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()));

        // 保存主表
        save(politicalSupervise);

        // 保存监督问题记录
        if(CollUtil.isNotEmpty(politicalSupervise.getProblemContents())){
            List<SuperviseWorkLog> workLogs = new ArrayList<>();

            for(String problem : politicalSupervise.getProblemContents()){
                SuperviseWorkLog workLog = new SuperviseWorkLog();
                workLog.setMainId(politicalSupervise.getId());
                workLog.setType(SuperviseWorkLogTypeEnums.PROBLEM.getCode());
                workLog.setContent(problem);
                workLogs.add(workLog);
            }

            // 批处理
            superviseWorkLogService.saveBatch(workLogs);
        }

        if (StrUtil.isBlank(politicalSupervise.getId())) {
            // 生成保存流程
            sysProcessService.saveDraft(
                    politicalSupervise.getId(),
                    OaModelTypeEnums.getByCode(politicalSupervise.getType()),
                    politicalSupervise.getCreateBy(),
                    null, null, null
            );
            return true;
        }
        return false;
    }

    @Transactional
    public Boolean createAndSubmit(PoliticalSupervise politicalSupervise, String checkManId, String checkManName, String checkManDeptId) {

        // 保存监督问题记录
        if(CollUtil.isNotEmpty(politicalSupervise.getProblemContents())){
            List<SuperviseWorkLog> workLogs = new ArrayList<>();

            for(String problem : politicalSupervise.getProblemContents()){
                SuperviseWorkLog workLog = new SuperviseWorkLog();
                workLog.setMainId(politicalSupervise.getId());
                workLog.setType(SuperviseWorkLogTypeEnums.PROBLEM.getCode());
                workLog.setContent(problem);
                workLogs.add(workLog);
            }

            // 批处理
            superviseWorkLogService.saveBatch(workLogs);
        }

        // 获取当前用户id
        String userId = (String) StpUtil.getLoginId();
        // 获取用户信息
        UserInfo user = (UserInfo) StpUtil.getSession().get(userId);

        // 设置状态
        politicalSupervise.setStatus(PoliticalSuperviseStatusEnums.SAVE.getValue());
        // 设置创建人信息
        politicalSupervise.setCreateBy(userId);
        politicalSupervise.setCreateName(UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()));

        // 保存主表
        save(politicalSupervise);

        if (StrUtil.isBlank(politicalSupervise.getId())) {

            // 生成保存流程
            SysProcess saveProcess = sysProcessService.saveDraft(
                    politicalSupervise.getId(),
                    OaModelTypeEnums.getByCode(politicalSupervise.getType()),
                    politicalSupervise.getCreateBy(),
                    null, null, null
            );

            // 生成提交流程
            SysProcess submit = sysProcessService.submit(
                    saveProcess.getId(),
                    checkManDeptId,
                    OaModelTypeEnums.getByCode(politicalSupervise.getType()),
                    null, null, null
            );

            // 生成待派驻组组长审批流程
            sysProcessService.generateTodoProcess(
                    submit.getId(),
                    checkManDeptId,
                    checkManId,
                    checkManName,
                    ProcessCheckTypeEnums.PERSON,
                    PoliticalSuperviseStatusEnums.SAVE.getValue(),
                    PoliticalSuperviseStatusEnums.TODO_APPROVE_GROUP.getValue(),
                    userId
            );

            // 更新主表状态
            politicalSupervise.setStatus(PoliticalSuperviseStatusEnums.TODO_APPROVE_GROUP.getValue());
            return updateById(politicalSupervise);
        }
        return false;
    }

    @Override
    public Boolean updateOnlySave(PoliticalSupervise politicalSupervise) {

        // 删除监督问题记录
        superviseWorkLogService.remove(new LambdaQueryWrapper<SuperviseWorkLog>().eq(SuperviseWorkLog::getMainId,politicalSupervise.getId()));

        // 保存监督问题记录
        if(CollUtil.isNotEmpty(politicalSupervise.getProblemContents())){
            List<SuperviseWorkLog> workLogs = new ArrayList<>();

            for(String problem : politicalSupervise.getProblemContents()){
                SuperviseWorkLog workLog = new SuperviseWorkLog();
                workLog.setMainId(politicalSupervise.getId());
                workLog.setType(SuperviseWorkLogTypeEnums.PROBLEM.getCode());
                workLog.setContent(problem);
                workLogs.add(workLog);
            }

            // 批处理
            superviseWorkLogService.saveBatch(workLogs);
        }

        return updateById(politicalSupervise);
    }

    @Override
    public Boolean updateAndSubmit(PoliticalSupervise politicalSupervise, String checkManId, String checkManName, String checkManDeptId) {

        // 删除监督问题记录
        superviseWorkLogService.remove(new LambdaQueryWrapper<SuperviseWorkLog>().eq(SuperviseWorkLog::getMainId,politicalSupervise.getId()));

        // 保存监督问题记录
        if(CollUtil.isNotEmpty(politicalSupervise.getProblemContents())){
            List<SuperviseWorkLog> workLogs = new ArrayList<>();

            for(String problem : politicalSupervise.getProblemContents()){
                SuperviseWorkLog workLog = new SuperviseWorkLog();
                workLog.setMainId(politicalSupervise.getId());
                workLog.setType(SuperviseWorkLogTypeEnums.PROBLEM.getCode());
                workLog.setContent(problem);
                workLogs.add(workLog);
            }

            // 批处理
            superviseWorkLogService.saveBatch(workLogs);
        }

        // 获取当前用户id
        String userId = (String) StpUtil.getLoginId();

        // 获取最新的流程记录
        SysProcess recentProcess = sysProcessService.getRecentProcess(politicalSupervise.getId(), userId);

        // 生成提交流程
        SysProcess submit = sysProcessService.submit(
                recentProcess.getId(),
                checkManDeptId,
                OaModelTypeEnums.getByCode(politicalSupervise.getType()),
                null, null, null
        );

        // 生成待派驻组组长审批流程
        sysProcessService.generateTodoProcess(
                submit.getId(),
                checkManDeptId,
                checkManId,
                checkManName,
                ProcessCheckTypeEnums.PERSON,
                PoliticalSuperviseStatusEnums.SAVE.getValue(),
                PoliticalSuperviseStatusEnums.TODO_APPROVE_GROUP.getValue(),
                userId
        );

        // 更新主表状态
        politicalSupervise.setStatus(PoliticalSuperviseStatusEnums.TODO_APPROVE_GROUP.getValue());
        return updateById(politicalSupervise);
    }

    @Override
    public Boolean check(JdgzCheckRequest request) {


        // 审批同意
        if (StrUtil.equals(request.getResult(), ProcessOperateTypeEnums.AGREE.getLabel())) {

            // TODO 判断当前用户为哪个部门哪个职位
            // 派驻组组长/监察室室领导审批

            // 纪检监察一科科长

        } else if (StrUtil.equals(request.getResult(), ProcessOperateTypeEnums.DISAGREE.getLabel())) {

            // 获取当前用户id
            String userId = (String) StpUtil.getLoginId();
            // 获取当前用户信息
            UserInfo user = (UserInfo) StpUtil.getSession().get(userId);
            // 获取当前表信息
            PoliticalSupervise supervise = getById(request.getMainId());
            // 获取最近一条流程记录
            SysProcess recentProcess = sysProcessService.getRecentProcess(request.getMainId(), userId);

            // 审批不同意
            SysProcess check = sysProcessService.check(
                    recentProcess.getId(),
                    userId, UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()),
                    ProcessOperateTypeEnums.DISAGREE,
                    request.getResult(), request.getRemarks(), null,
                    PoliticalSuperviseStatusEnums.RETURNED.getValue(),
                    UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()) + "审批不通过",
                    null, null, null
            );

            // 生成待修改流程
            sysProcessService.toModifyProcess(
                    check.getId(),
                    supervise.getCreateBy(),
                    supervise.getCreateName(),
                    PoliticalSuperviseStatusEnums.RETURNED.getValue()
            );

            // 更新状态
            supervise.setStatus(PoliticalSuperviseStatusEnums.RETURNED.getValue());
            updateById(supervise);
        }
        return true;
    }

    /**
     * 派驻组组长/监察室组长审批
     *
     * @param request 审批意见
     * @return
     */
    private Boolean leaderCheck(JdgzCheckRequest request) {

        // 获取当前用户id
        String userId = (String) StpUtil.getLoginId();
        // 获取当前用户信息
        UserInfo user = (UserInfo) StpUtil.getSession().get(userId);
        // 获取当前表信息
        PoliticalSupervise supervise = getById(request.getMainId());
        // 获取最近一条流程记录
        SysProcess recentProcess = sysProcessService.getRecentProcess(request.getMainId(), userId);

        // TODO 或者是监察室室领导
        if (supervise.getApplicationResults().equals(SuperviseApplicationTypeEnums.NO_FILE.getValue())) {

            if (supervise.getProblemNum() > 0) {
                // 发现问题，生成待反馈记录

                // 审批同意
                SysProcess check = sysProcessService.check(recentProcess.getId(),
                        userId, UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()),
                        ProcessOperateTypeEnums.PASS,
                        request.getResult(), request.getRemarks(), null,
                        PoliticalSuperviseStatusEnums.TODO_FEEDBACK.getValue(),
                        UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()) + user.getRealname() + "审批通过",
                        null, null, null
                );

                // 生成待反馈流程,下一个代办人为创建人
                sysProcessService.generateTodoProcess(
                        check.getId(),
                        null,
                        supervise.getCreateBy(),
                        supervise.getCreateName(),
                        ProcessCheckTypeEnums.PERSON,
                        PoliticalSuperviseStatusEnums.TODO_APPROVE_GROUP.getValue(),
                        PoliticalSuperviseStatusEnums.TODO_FEEDBACK.getValue(),
                        supervise.getCreateBy());

                // 更新主表状态
                supervise.setStatus(PoliticalSuperviseStatusEnums.TODO_FEEDBACK.getValue());
                updateById(supervise);
            } else {
                // 未发现问题，办结
                // 审批同意
                SysProcess check = sysProcessService.check(recentProcess.getId(),
                        userId, UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()),
                        ProcessOperateTypeEnums.PASS,
                        request.getResult(), request.getRemarks(), null,
                        PoliticalSuperviseStatusEnums.FINISH.getValue(),
                        UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()) + "审批通过",
                        null, null, null
                );

                // 生成办结流程
                sysProcessService.completeProcess(
                        PoliticalSuperviseStatusEnums.TODO_APPROVE_GROUP.getValue(),
                        PoliticalSuperviseStatusEnums.FINISH.getValue(),
                        check.getId()
                );

                // 更新主表状态
                supervise.setStatus(PoliticalSuperviseStatusEnums.FINISH.getValue());
                updateById(supervise);
            }
        } else {
            // 审批同意
            SysProcess check = sysProcessService.check(recentProcess.getId(),
                    userId, UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()),
                    ProcessOperateTypeEnums.PASS,
                    request.getResult(), request.getRemarks(), null,
                    PoliticalSuperviseStatusEnums.TODO_APPROVE_JC_YK.getValue(),
                    UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()) + "审批通过",
                    null, null, null
            );

            // 生成纪检监察一科审批流程
            // 生成待反馈流程,下一个代办人为创建人
            sysProcessService.generateTodoProcess(
                    check.getId(),
                    null,
                    supervise.getCreateBy(),
                    supervise.getCreateName(),
                    ProcessCheckTypeEnums.DEPT,
                    PoliticalSuperviseStatusEnums.TODO_APPROVE_GROUP.getValue(),
                    PoliticalSuperviseStatusEnums.TODO_APPROVE_JC_YK.getValue(),
                    supervise.getCreateBy());

            // 更新主表状态
            supervise.setStatus(PoliticalSuperviseStatusEnums.TODO_APPROVE_JC_YK.getValue());
            updateById(supervise);
        }
        return true;
    }

    /**
     * 纪检监察一科审批
     *
     * @param request 审批信息
     * @return 是否成功
     */
    private Boolean jcYkCheck(JdgzCheckRequest request) {

        // 获取当前用户id
        String userId = (String) StpUtil.getLoginId();
        // 获取当前用户信息
        UserInfo user = (UserInfo) StpUtil.getSession().get(userId);
        // 获取当前表信息
        PoliticalSupervise supervise = getById(request.getMainId());
        // 获取最近一条流程记录
        SysProcess recentProcess = sysProcessService.getRecentProcess(request.getMainId(), userId);

        // TODO 判断下一个人是否为处级领导
        if (request.getCheckManId() != null) {
            // 是处级领导
            // 审批同意
            SysProcess check = sysProcessService.check(recentProcess.getId(),
                    userId, UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()),
                    ProcessOperateTypeEnums.PASS,
                    request.getResult(), request.getRemarks(), null,
                    PoliticalSuperviseStatusEnums.TODO_APPROVE_JC_LEADER.getValue(),
                    UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()) + "审批通过",
                    null, null, null
            );

            // 生成待室领导审批流程
            sysProcessService.generateTodoProcess(
                    check.getId(),
                    request.getCheckManDeptId(),
                    request.getCheckManId(),
                    request.getCheckManName(),
                    ProcessCheckTypeEnums.PERSON,
                    PoliticalSuperviseStatusEnums.TODO_APPROVE_JC_YK.getValue(),
                    PoliticalSuperviseStatusEnums.TODO_APPROVE_JC_LEADER.getValue(),
                    supervise.getCreateBy()
            );

            // 更新主表状态
            supervise.setStatus(PoliticalSuperviseStatusEnums.TODO_APPROVE_JC_LEADER.getValue());
            updateById(supervise);
        } else {
            // 不是处级领导
            // 审批同意
            SysProcess check = sysProcessService.check(recentProcess.getId(),
                    userId, UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()),
                    ProcessOperateTypeEnums.PASS,
                    request.getResult(), request.getRemarks(), null,
                    PoliticalSuperviseStatusEnums.TODO_APPROVE_JC_YK.getValue(),
                    UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()) + "审批通过",
                    null, null, null
            );

            // 生成纪检监察一科审批流程
            sysProcessService.generateTodoProcess(
                    check.getId(),
                    request.getCheckManDeptId(),
                    request.getCheckManId(),
                    request.getCheckManName(),
                    ProcessCheckTypeEnums.PERSON,
                    PoliticalSuperviseStatusEnums.TODO_APPROVE_JC_YK.getValue(),
                    PoliticalSuperviseStatusEnums.TODO_APPROVE_JC_YK.getValue(),
                    supervise.getCreateBy()
            );
        }
        return true;
    }

    @Override
    public Boolean feedback(ZzjdFeedbackRequest feedbackRequest) {

        // 将提出意见清空
        LambdaQueryWrapper<SuperviseWorkLog> logQuery = new LambdaQueryWrapper<>();
        logQuery.eq(SuperviseWorkLog::getMainId, feedbackRequest.getMainId())
                .eq(SuperviseWorkLog::getType, SuperviseWorkLogTypeEnums.SUGGESTION.getValue());

        superviseWorkLogService.remove(logQuery);
        // 存入新的提出意见
        List<String> contents = feedbackRequest.getContents();
        if (CollUtil.isNotEmpty(contents)) {
            List<SuperviseWorkLog> logList = new ArrayList<>();
            for (String content : contents) {
                SuperviseWorkLog log = new SuperviseWorkLog();
                log.setMainId(feedbackRequest.getMainId());
                log.setType(SuperviseWorkLogTypeEnums.SUGGESTION.getCode());
                log.setContent(content);
                logList.add(log);
            }
            superviseWorkLogService.saveBatch(logList);
        }

        // 获取最新一条记录
        SysProcess recentProcess = sysProcessService.getRecentProcess(feedbackRequest.getMainId(), null);

        // 生成待派驻组组长审批反馈流程
        sysProcessService.generateTodoProcess(
                recentProcess.getId(),
                feedbackRequest.getCheckManDeptId(),
                feedbackRequest.getCheckManId(),
                feedbackRequest.getCheckManName(),
                ProcessCheckTypeEnums.PERSON,
                PoliticalSuperviseStatusEnums.TODO_FEEDBACK.getValue(),
                PoliticalSuperviseStatusEnums.FEEDBACK_AND_TODO_APPROVE_GROUP.getValue(),
                recentProcess.getStageCreatorId()
        );

        // 更新主表的反馈文件
        PoliticalSupervise supervise = getById(feedbackRequest.getMainId());
        supervise.setFeedbackFileId(feedbackRequest.getFeedbackFileId());
        // 更新主表状态
        supervise.setStatus(PoliticalSuperviseStatusEnums.FEEDBACK_AND_TODO_APPROVE_GROUP.getValue());

        return updateById(supervise);
    }

    @Override
    public Boolean feedbackCheck(JdgzCheckRequest request) {

        // 获取当前用户id
        String userId = (String) StpUtil.getLoginId();
        // 获取当前用户信息
        UserInfo user = (UserInfo) StpUtil.getSession().get(userId);
        // 获取当前表信息
        PoliticalSupervise supervise = getById(request.getMainId());
        // 获取最近一条流程记录
        SysProcess recentProcess = sysProcessService.getRecentProcess(request.getMainId(), userId);

        if (StrUtil.equals(request.getResult(), ProcessOperateTypeEnums.AGREE.getLabel())) {
            // 反馈审批同意
            SysProcess check = sysProcessService.check(recentProcess.getId(),
                    userId, UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()),
                    ProcessOperateTypeEnums.PASS,
                    request.getResult(), request.getRemarks(), null,
                    PoliticalSuperviseStatusEnums.FINISH.getValue(),
                    UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()) + "审批通过",
                    null, null, null
            );

            // 生成办结流程
            sysProcessService.completeProcess(
                    PoliticalSuperviseStatusEnums.FEEDBACK_AND_TODO_APPROVE_GROUP.getValue(),
                    PoliticalSuperviseStatusEnums.FINISH.getValue(),
                    check.getId()
            );

            // 更新主表状态
            supervise.setStatus(PoliticalSuperviseStatusEnums.FINISH.getValue());
            return updateById(supervise);

        } else if (StrUtil.equals(request.getResult(), ProcessOperateTypeEnums.DISAGREE.getLabel())) {
            // 反馈审批不同意
            SysProcess check = sysProcessService.check(
                    recentProcess.getId(),
                    userId, UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()),
                    ProcessOperateTypeEnums.DISAGREE,
                    request.getResult(), request.getRemarks(), null,
                    PoliticalSuperviseStatusEnums.FEEDBACK_AND_RETURNED.getValue(),
                    UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()) + "审批不通过",
                    null, null, null
            );

            // 生成待修改流程
            sysProcessService.toModifyProcess(
                    check.getId(),
                    supervise.getCreateBy(),
                    supervise.getCreateName(),
                    PoliticalSuperviseStatusEnums.FEEDBACK_AND_RETURNED.getValue()
            );

            // 更新状态
            supervise.setStatus(PoliticalSuperviseStatusEnums.RETURNED.getValue());
            return updateById(supervise);
        }

        return true;
    }

    @Override
    public Boolean checkWithdraw(String id) {
        return sysProcessService.checkWithdraw(id);
    }

    @Override
    public Boolean withdrawSubmit(String id) {
        if(!checkWithdraw(id)) return false;
        // 撤回
        SysProcess recentProcess = sysProcessService.getRecentProcess(id,null);
        sysProcessService.revokeCheck(recentProcess.getStageCreatorId(),id);

        // 恢复主表状态
        PoliticalSupervise supervise = getById(id);
        supervise.setStatus(recentProcess.getOperateBeforeMainStatus());

        return updateById(supervise);
    }

}