package cn.szhg.oa.service.xczg.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.api.admin.response.data.DeptInfo;
import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.api.admin.service.SysDeptFacadeService;
import cn.szhg.api.admin.service.SysUserDeptFacadeService;
import cn.szhg.api.admin.service.SysUserFacadeService;
import cn.szhg.api.minio.service.MinioFacadeService;
import cn.szhg.oa.domain.entity.SysProcess;
import cn.szhg.oa.domain.entity.xczg.Examine;
import cn.szhg.oa.domain.entity.xczg.request.ExamineCheckRequest;
import cn.szhg.oa.domain.entity.xczg.request.ExaminePageRequest;
import cn.szhg.oa.domain.enums.common.type.OaModelTypeEnums;
import cn.szhg.oa.domain.enums.common.type.ProcessCheckTypeEnums;
import cn.szhg.oa.domain.enums.common.type.ProcessOperateTypeEnums;
import cn.szhg.oa.domain.enums.xczg.ExamineStatusEnums;
import cn.szhg.oa.domain.enums.xczg.XczgTypeEnums;
import cn.szhg.oa.infrastructure.mysql.mapper.ExamineMapper;
import cn.szhg.oa.service.common.SysProcessService;
import cn.szhg.oa.service.xczg.ExamineService;
import cn.szhg.oa.util.UserInfoUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExamineServiceImpl extends ServiceImpl<ExamineMapper, Examine> implements ExamineService {

    private final SysProcessService sysProcessService;

    private final SysUserDeptFacadeService sysUserDeptFacadeService;

    private final SysUserFacadeService sysUserFacadeService;

    private final SysDeptFacadeService sysDeptFacadeService;

    private final MinioFacadeService minioFacadeService;

    @Override
    public Page<Examine> pageCreate(ExaminePageRequest pageRequest) {
        Page<Examine> page = new Page(pageRequest.getCurrentPage(), pageRequest.getPageSize());

        LambdaQueryWrapper<Examine> queryWrapper = new LambdaQueryWrapper<>();

        //查询标题
        queryWrapper.like(StrUtil.isNotBlank(pageRequest.getTitle()), Examine::getTitle, pageRequest.getTitle());

        // 获取当前用户id
        String currentUserId = (String) StpUtil.getLoginId();
        queryWrapper.eq(StrUtil.isNotBlank(currentUserId), Examine::getCreateBy, currentUserId);

        // 根据主表类型查询
        queryWrapper.eq(Examine::getType,pageRequest.getType());

        // 排序
        if (StrUtil.isNotBlank(pageRequest.getOrderByColumn())) {
            if (StrUtil.equals(pageRequest.getOrderByColumn(), "createTime")) {
                queryWrapper.orderBy(true, pageRequest.getIsAsc(), Examine::getCreateTime);
            }
        }
        // 查询状态为创建中和待修改的方案
        queryWrapper.in(Examine::getStatus, ExamineStatusEnums.EXAMINE_CREATING.getCode(), ExamineStatusEnums.EXAMINE_UPDATE.getCode());

        return baseMapper.selectPage(page, queryWrapper);
    }

    @Override
    public Page<Examine> pageCheck(ExaminePageRequest pageRequest) {
        Page<Examine> page = new Page<>(pageRequest.getCurrentPage(), pageRequest.getPageSize());

        LambdaQueryWrapper<SysProcess> queryWrapper = new LambdaQueryWrapper<>();

        // 获取当前用户id
        String currentUserId = (String) StpUtil.getLoginId();

        // 获取当前用户的部门Id
        List<DeptInfo> deptId = sysUserDeptFacadeService.getDeptsByUserId(currentUserId).getDatas();
        List<String> deptIdList = deptId.stream()
                .map(DeptInfo::getId)
                .collect(Collectors.toList());

        // 查询目标操作id为部门id或用户id
        queryWrapper.select(SysProcess::getMainId)
                .eq(SysProcess::getMainType,pageRequest.getType())
                .eq(SysProcess::getOperateType, ProcessOperateTypeEnums.NOT_OPERATED.getCode())
                .eq(SysProcess::getMainType,pageRequest.getType())
                .and(wrapper -> wrapper
                        .eq(SysProcess::getExpectObjId, currentUserId)
                        .or()
                        .in(SysProcess::getExpectObjId, deptIdList)
                );

        List<String> mainIds = sysProcessService.listObjs(queryWrapper);

        // 只查询状态为待审核
        LambdaQueryWrapper<Examine> pageWrapper = new LambdaQueryWrapper<>();
        pageWrapper.in(Examine::getId, mainIds)
                .notIn(Examine::getStatus, ExamineStatusEnums.EXAMINE_CREATING.getCode(),
                        ExamineStatusEnums.EXAMINE_FINISH.getCode(),
                        ExamineStatusEnums.EXAMINE_UPDATE.getCode());

        pageWrapper.like(StrUtil.isNotBlank(pageRequest.getTitle()), Examine::getTitle, pageRequest.getTitle());
        pageWrapper.eq(StrUtil.isNotBlank(currentUserId), Examine::getCreateBy, currentUserId);

        // 根据主表类型查询
        pageWrapper.eq(Examine::getType,pageRequest.getType());

        // 排序
        if (StrUtil.isNotBlank(pageRequest.getOrderByColumn())) {
            if (StrUtil.equals(pageRequest.getOrderByColumn(), "createTime")) {
                pageWrapper.orderBy(true, pageRequest.getIsAsc(), Examine::getCreateTime);
            }
        }

        return baseMapper.selectPage(page, pageWrapper);
    }

    @Override
    public Page<Examine> pageFind(ExaminePageRequest pageRequest) {
        Page<Examine> page = new Page(pageRequest.getCurrentPage(), pageRequest.getPageSize());

        // 查询出是当前用户创建或者审批的主表id
        LambdaQueryWrapper<SysProcess> queryWrapper = new LambdaQueryWrapper<>();
        String currentUserId = (String) StpUtil.getLoginId();

        // 获取当前用户的部门Id
        List<DeptInfo> deptId = sysUserDeptFacadeService.getDeptsByUserId(currentUserId).getDatas();
        List<String> deptIdList = deptId.stream()
                .map(DeptInfo::getId)
                .collect(Collectors.toList());

        // 查询当前操作人为当前用户id或者目标操作id为部门id或用户id
        queryWrapper.select(SysProcess::getMainId)
                .eq(SysProcess::getMainType,pageRequest.getType())
                .and(wrapper->wrapper
                        .eq(SysProcess::getExpectObjId, currentUserId)
                        .or()
                        .in(SysProcess::getExpectObjId, deptIdList)
                        .or()
                        .eq(SysProcess::getCurrentObjId,currentUserId)
                );

        List<String> mainIds = sysProcessService.listObjs(queryWrapper);

        LambdaQueryWrapper<Examine> pageWrapper = new LambdaQueryWrapper<>();
        //根据条件查询
        pageWrapper.in(Examine::getId,mainIds)
                .like(StrUtil.isNotBlank(pageRequest.getTitle()), Examine::getTitle, pageRequest.getTitle())
                .eq(StrUtil.isNotBlank(currentUserId), Examine::getCreateBy, currentUserId)
                .eq(Examine::getType,pageRequest.getType());

        // 排序
        if (StrUtil.isNotBlank(pageRequest.getOrderByColumn())) {
            if (StrUtil.equals(pageRequest.getOrderByColumn(), "createTime")) {
                pageWrapper.orderBy(true, pageRequest.getIsAsc(), Examine::getCreateTime);
            }
        }
        return baseMapper.selectPage(page, pageWrapper);
    }

    @Override
    public Examine queryById(String id) {
        Examine examine = getById(id);

        // 返回创建人信息
        String creatorId = examine.getCreateBy();
        UserInfo userInfo = sysUserFacadeService.getUserInfoByUserId(creatorId).getData();
        examine.setCreateUsername(UserInfoUtil.formatUserName(userInfo.getUsername(), userInfo.getRealname()));
        examine.setCreateRealname(userInfo.getRealname());

        // 获取预览地址和下载地址
        String previewURL = minioFacadeService.getPreviewUrl(examine.getMinioFileName(), XczgTypeEnums.BUCKET_NAME , examine.getUrl()).getData();
        String downloadURL = minioFacadeService.getDownloadUrl(examine.getDownloadUrl(), XczgTypeEnums.BUCKET_NAME ,examine.getUrl()).getData();

        examine.setPreviewUrl(previewURL);
        examine.setDownloadUrl(downloadURL);

        return examine;
    }

    @Override
    public List<SysProcess> queryProcessById(String mainId) {

        LambdaQueryWrapper<SysProcess> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SysProcess::getMainId,mainId)
                .groupBy(SysProcess::getStageCreatorId);

        List<Map<String, Object>> processList = sysProcessService.listMaps(queryWrapper);
        // TODO 不同操作人有不同的查询权限

        // TODO 获取预览地址和下载地址

        return sysProcessService.getListByMainId(mainId);
    }

    @Override
    public Boolean deleteById(String id) {
        return removeById(id) && sysProcessService.remove(new LambdaQueryWrapper<SysProcess>().eq(SysProcess::getMainId, id));
    }

    @Override
    public Boolean createOnlySave(Examine examine) {
        // 设置状态
        examine.setStatus(ExamineStatusEnums.EXAMINE_CREATING.getCode());

        //设置创建人
        String userId = (String) StpUtil.getLoginId();
        examine.setCreateBy(userId);

        //insert到计划表中
        save(examine);

        if (StrUtil.isNotBlank(examine.getId())) {
            //生成保存流程
            sysProcessService.saveDraft(examine.getId(), OaModelTypeEnums.getByCode(examine.getType()), userId,
                    examine.getUrl(), examine.getFileName(), examine.getMinioFileName());
            return true;
        }

        return false;
    }

    @Override
    public Boolean createAndSubmit(Examine examine, String checkManId, String checkManName, String checkManDeptId) {

        // 设置状态
        examine.setStatus(ExamineStatusEnums.EXAMINE_CREATING.getCode());

        //设置创建人
        String userId = (String) StpUtil.getLoginId();
        examine.setCreateBy(userId);

        //insert到会议表中
        save(examine);

        //获取主表id
        if (StrUtil.isNotBlank(examine.getId())) {
            //生成保存操作的流程记录
            SysProcess saveProcess = sysProcessService.saveDraft(examine.getId(), OaModelTypeEnums.getByCode(examine.getType()), userId,
                    examine.getUrl(), examine.getFileName(), examine.getMinioFileName());

            //生成提交操作的流程记录
            SysProcess submitProcess = sysProcessService.submit(saveProcess.getId(), checkManDeptId, OaModelTypeEnums.getByCode(examine.getType()),
                    examine.getUrl(), examine.getFileName(), examine.getMinioFileName());

            // Todo 判断当前操作人是否为科长，若为科长，状态应改为关领导待审批
            //生成待科长审批操作流程记录
            sysProcessService.generateTodoProcess(submitProcess.getId(), checkManDeptId, checkManId,
                    checkManName, ProcessCheckTypeEnums.PERSON, ExamineStatusEnums.EXAMINE_CREATING.getCode(),
                    ExamineStatusEnums.EXAMINE_DIVISION_LEADER_TODO_APPROVE.getCode(), submitProcess.getStageCreatorId());

            //更新当前会议状态为待审批
            examine.setStatus(ExamineStatusEnums.EXAMINE_DIVISION_LEADER_TODO_APPROVE.getCode());
            return updateById(examine);
        }
        return false;
    }

    @Override
    public Boolean updateAndSave(Examine examine) {
        return updateById(examine);
    }

    @Override
    public Boolean updateAndSubmit(Examine examine, String checkManId, String checkManName, String checkManDeptId) {

        // 根据主表id查询流程信息id
        String saveId = sysProcessService.getRecentProcess(examine.getId(), null).getId();
        // 生成提交操作的流程信息
        SysProcess submitProcess = sysProcessService.submit(saveId, checkManDeptId, OaModelTypeEnums.getByCode(examine.getType()),
                examine.getUrl(), examine.getFileName(), examine.getMinioFileName());
        // Todo 判断当前操作人是否为科长，若为科长，状态应改为关领导待审批
        // 生成待科长审批操作流程信息记录
        sysProcessService.generateTodoProcess(submitProcess.getId(), checkManDeptId, checkManId,
                checkManName, ProcessCheckTypeEnums.PERSON, examine.getStatus(),
                ExamineStatusEnums.EXAMINE_DIVISION_LEADER_TODO_APPROVE.getCode(), submitProcess.getStageCreatorId());

        //更新当前会议状态为待审批
        examine.setStatus(ExamineStatusEnums.EXAMINE_DIVISION_LEADER_TODO_APPROVE.getCode());
        return updateById(examine);
    }

    @Override
    public Boolean submitCheck(ExamineCheckRequest request) {
        String userId = (String) StpUtil.getLoginId();
        UserInfo user = (UserInfo) StpUtil.getSession().get(userId);

        Examine examine = getById(request.getMainId());

        //获取最新的待审批流程
        SysProcess latestProcess = sysProcessService.getRecentProcess(request.getMainId(), null);
        if (StrUtil.equals(request.getResult(), ProcessOperateTypeEnums.AGREE.getLabel())) {
            // TODO 判断是否为科长
            if (latestProcess != null) {
                // 科长审批
                SysProcess checkProcess = sysProcessService.check(
                        latestProcess.getId(),
                        userId,
                        UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()),
                        ProcessOperateTypeEnums.PASS,
                        request.getResult(),
                        request.getOpinion(),
                        null,
                        ExamineStatusEnums.EXAMINE_UNIT_LEADER_TODO_APPROVE.getCode(),
                        UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()) + " 审批完成，待" + request.getCheckManName() + "审批",
                        request.getUrl(), request.getFileName(), request.getMinioFileName());
                // 生成待关领导审批操作流程信息记录
                SysProcess nextProcess = sysProcessService.generateTodoProcess(checkProcess.getId(), request.getCheckManDeptId(), request.getCheckManId(),
                        request.getCheckManName(), ProcessCheckTypeEnums.PERSON, ExamineStatusEnums.EXAMINE_DIVISION_LEADER_TODO_APPROVE.getCode(),
                        ExamineStatusEnums.EXAMINE_UNIT_LEADER_TODO_APPROVE.getCode(),
                        checkProcess.getStageCreatorId());

                // 更新审批流程的下一个流程Id
                checkProcess.setNextId(nextProcess.getId());
                sysProcessService.updateById(checkProcess);

                // 更新主表状态
                examine.setStatus(ExamineStatusEnums.EXAMINE_UNIT_LEADER_TODO_APPROVE.getCode());

            } else {
                // 关领导审批
                SysProcess checkProcess = sysProcessService.check(
                        latestProcess.getId(),
                        userId,
                        UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()),
                        ProcessOperateTypeEnums.PASS,
                        request.getResult(),
                        request.getOpinion(),
                        null,
                        ExamineStatusEnums.EXAMINE_SUPERVISE_DEPT_TODO_APPROVE.getCode(),
                        UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()) + " 审批完成，待提出意见",
                        request.getUrl(),
                        request.getFileName(),
                        request.getMinioFileName());
                // 通过监督部门来生成多条待办记录
                String[] deptIds = examine.getCheckDeptList().split(",");

                // 生成多条待办记录
                StringBuilder nextProcessId = new StringBuilder();
                for (String deptId : deptIds) {
                    // 获取部门名称
                    String deptName = sysDeptFacadeService.getDeptInfo(deptId).getData().getName();
                    // 生成代办记录
                    SysProcess nextProcess = sysProcessService.generateTodoProcess(checkProcess.getId(),
                            deptId, deptId, deptName, ProcessCheckTypeEnums.DEPT,
                            ExamineStatusEnums.EXAMINE_UNIT_LEADER_TODO_APPROVE.getCode(),
                            ExamineStatusEnums.EXAMINE_SUPERVISE_DEPT_TODO_APPROVE.getCode(),
                            deptId);

                    nextProcessId.append(nextProcess.getId());
                }

                // 更新审批流程的下一个流程Id
                checkProcess.setNextId(nextProcessId.toString());

                // 更新主表状态
                examine.setStatus(ExamineStatusEnums.EXAMINE_SUPERVISE_DEPT_TODO_APPROVE.getCode());
            }

        } else if (StrUtil.equals(request.getResult(), ProcessOperateTypeEnums.DISAGREE.getLabel())) {
            // 审批不通过
            SysProcess checkProcess = sysProcessService.check(
                    latestProcess.getId(),
                    userId,
                    UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()),
                    ProcessOperateTypeEnums.NO_PASS,
                    request.getResult(),
                    request.getOpinion(),
                    null,
                    ExamineStatusEnums.EXAMINE_UPDATE.getCode(),
                    UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()) + "审批不通过，待重新修改后提交",
                    request.getUrl(), request.getFileName(), request.getMinioFileName());

            // 获取最近一条流程信息
            SysProcess recentProcess = sysProcessService.getById(latestProcess.getPreId());
            String stageCreatorId = recentProcess.getStageCreatorId();
            UserInfo userInfo = sysUserFacadeService.getUserInfoByUserId(stageCreatorId).getData();
            String name = userInfo.getUsername();

            // 新增待修改流程记录
            SysProcess modifyProcess = sysProcessService.toModifyProcess(latestProcess.getId(), stageCreatorId, name, ExamineStatusEnums.EXAMINE_UPDATE.getCode());

            // 更新审批流程的下一个流程Id
            checkProcess.setNextId(modifyProcess.getId());
            sysProcessService.updateById(checkProcess);

            //更新主表状态
            examine.setStatus(ExamineStatusEnums.EXAMINE_UPDATE.getCode());
        }

        return updateById(examine);
    }

    @Override
    public Boolean checkWithdraw(String id) {
        return sysProcessService.checkWithdraw(id);
    }

    @Override
    public Boolean withdrawSubmit(String mainId) {
        String userId = (String) StpUtil.getLoginId();

        // 获取阶段审批人
        String stageCreatorId = sysProcessService.getOne(new LambdaQueryWrapper<SysProcess>()
                .eq(SysProcess::getMainId, mainId)
                .eq(SysProcess::getCurrentObjId, userId)).getStageCreatorId();

        // 获取当前操作人为当前用户的最近的一条流程
        SysProcess recentProcess = sysProcessService.getRecentProcess(mainId, stageCreatorId);

        // 撤回
        if (StrUtil.equals(recentProcess.getCurrentObjId(),userId)
                && recentProcess.getOperateType().equals(ProcessOperateTypeEnums.NOT_OPERATED.getCode())) return false;
        sysProcessService.revokeCheck(recentProcess.getCurrentObjId(), mainId);

        // 恢复主表状态
        Examine examine = getById(mainId);
        examine.setStatus(recentProcess.getOperateBeforeMainStatus());

        return updateById(examine);
    }

    @Override
    public Boolean supervisoryApproval(ExamineCheckRequest request) {
        // 获取当前用户信息
        String userId = (String) StpUtil.getLoginId();
        UserInfo user = (UserInfo) StpUtil.getSession().get(userId);

        // 获取阶段审批人
        String stageCreatorId = sysProcessService.getOne(new LambdaQueryWrapper<SysProcess>()
                .eq(SysProcess::getMainId, request.getMainId())
                .eq(SysProcess::getCurrentObjId, userId)).getStageCreatorId();

        // 获取最近的一条流程
        SysProcess recentProcess = sysProcessService.getRecentProcess(request.getMainId(), stageCreatorId);

        // TODO 判断当前操作人是否为领导
        if (StrUtil.isNotBlank(request.getCheckManId())) {
            // 审批，operationType为pass
            SysProcess checkProcess = sysProcessService.check(
                    recentProcess.getId(),
                    userId,
                    UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()),
                    ProcessOperateTypeEnums.PASS,
                    request.getResult(),
                    request.getOpinion(),
                    null,
                    ExamineStatusEnums.EXAMINE_SUPERVISE_DEPT_TODO_APPROVE.getCode(),
                    UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()) + "审批完成，待" + request.getCheckManName() + "审批",
                    request.getUrl(),
                    request.getFileName(),
                    request.getMinioFileName()
            );

            // 生成下一个审批人待办
            SysProcess nextProcess = sysProcessService.generateTodoProcess(
                    checkProcess.getId(),
                    request.getCheckManDeptId(),
                    request.getCheckManId(),
                    checkProcess.getExpectObjName(),
                    ProcessCheckTypeEnums.PERSON,
                    ExamineStatusEnums.EXAMINE_SUPERVISE_DEPT_TODO_APPROVE.getCode(),
                    ExamineStatusEnums.EXAMINE_SUPERVISE_DEPT_TODO_APPROVE.getCode(),
                    checkProcess.getStageCreatorId()
            );

            // 更新审批流程的下一个流程id
            checkProcess.setNextId(nextProcess.getId());
            sysProcessService.updateById(checkProcess);
        } else {
            // 审批
            SysProcess checkProcess = sysProcessService.check(
                    recentProcess.getId(),
                    userId,
                    UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()),
                    StrUtil.equals(request.getResult(), ProcessOperateTypeEnums.AGREE.getLabel()) ? ProcessOperateTypeEnums.AGREE : ProcessOperateTypeEnums.DISAGREE,
                    request.getResult(),
                    request.getOpinion(),
                    null,
                    ExamineStatusEnums.EXAMINE_SUPERVISE_DEPT_TODO_APPROVE.getCode(),
                    "此部门最终意见为：" + request.getResult(),
                    request.getUrl(),
                    request.getFileName(),
                    request.getMinioFileName()
            );

            // 判断流程表中是否存在待办
            boolean existTodo = sysProcessService.count(
                    new LambdaQueryWrapper<SysProcess>()
                            .eq(SysProcess::getMainId, request.getMainId())
                            .eq(SysProcess::getOperateType, ProcessOperateTypeEnums.NOT_OPERATED.getCode())) > 0;
            // 若不存在，则查找流程表中是否存在operationType为不同意
            if (!existTodo) {

                // 获取主表信息
                Examine examine = getById(request.getMainId());

                boolean existDisagree = sysProcessService.count(
                        new LambdaQueryWrapper<SysProcess>()
                                .eq(SysProcess::getMainId, request.getMainId())
                                .eq(SysProcess::getOperateType, ProcessOperateTypeEnums.DISAGREE.getCode())) > 0;

                // 若存在不同意，则退回到创建人
                if (existDisagree) {
                    // 获取创建人用户名
                    String creatorName = sysUserFacadeService.getUserInfoByUserId(examine.getCreateBy()).getData().getUsername();

                    // 新增待修改 TODO 审批流程的下一个流程id
                    sysProcessService.toModifyProcess(checkProcess.getId(), examine.getCreateBy(), creatorName, ExamineStatusEnums.EXAMINE_UPDATE.getCode());

                    // 更新主表状态
                    examine.setStatus(ExamineStatusEnums.EXAMINE_UPDATE.getCode());
                } else {
                    // 若不存在不同意则办结
                    sysProcessService.completeProcess(ExamineStatusEnums.EXAMINE_SUPERVISE_DEPT_TODO_APPROVE.getCode(),
                            ExamineStatusEnums.EXAMINE_FINISH.getCode(),
                            checkProcess.getId());

                    // 更新主表状态
                    examine.setStatus(ExamineStatusEnums.EXAMINE_FINISH.getCode());
                    examine.setFinalTime(LocalDateTime.now().toString());
                }

                // 更新主表
                updateById(examine);
            }
        }
        return true;
    }

    @Override
    public SysProcess getPreOpinion(String mainId) {

        // 获取阶段审批人
        String stageCreatorId = sysProcessService.getOne(new LambdaQueryWrapper<SysProcess>()
                .eq(SysProcess::getMainId, mainId)
                .eq(SysProcess::getCurrentObjId, mainId)).getStageCreatorId();

        // 获取当前操作人为当前用户的最近的一条流程
        SysProcess recentProcess = sysProcessService.getRecentProcess(mainId, stageCreatorId);

        // 返回该流程的上一条流程
        return sysProcessService.getById(recentProcess.getPreId());
    }

}
