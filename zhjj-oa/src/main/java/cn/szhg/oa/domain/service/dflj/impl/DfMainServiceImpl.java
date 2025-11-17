package cn.szhg.oa.domain.service.dflj.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.oa.domain.constant.DfljConstant;
import cn.szhg.oa.domain.entity.SysProcess;
import cn.szhg.oa.domain.entity.dflj.DfMain;
import cn.szhg.oa.domain.entity.dflj.DfPerson;
import cn.szhg.oa.domain.entity.dflj.request.DfljCheckRequest;
import cn.szhg.oa.domain.entity.dflj.request.DfljPageQueryRequest;
import cn.szhg.oa.domain.enums.common.type.OaModelTypeEnums;
import cn.szhg.oa.domain.enums.common.type.ProcessCheckTypeEnums;
import cn.szhg.oa.domain.enums.common.type.ProcessOperateTypeEnums;
import cn.szhg.oa.domain.enums.dflj.state.CheckResultStatusEnum;
import cn.szhg.oa.domain.enums.dflj.state.DfljStateEnum;
import cn.szhg.oa.domain.service.common.SysProcessService;
import cn.szhg.oa.domain.service.dflj.DfMainService;
import cn.szhg.oa.domain.service.dflj.DfPersonService;
import cn.szhg.oa.infrastructure.mysql.mapper.DfMainMapper;
import cn.szhg.oa.util.UserInfoUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.stream.Collectors;

/**
 * dflj主表服务实现
 *
 * @author jin
 */
@Service
@RequiredArgsConstructor
public class DfMainServiceImpl extends ServiceImpl<DfMainMapper, DfMain> implements DfMainService {

    private final Logger log = LoggerFactory.getLogger(DfMainServiceImpl.class);

    private final DfPersonService dfPersonService;

    private final SysProcessService sysProcessService;

    @Override
    public Boolean saveInfo(DfMain dfMain) {
        // 插入子表人员
        List<DfPerson> personList = dfMain.getPersonList();
        if (!CollectionUtils.isEmpty(personList)) {
            List<DfPerson> personsToSave = personList.stream().peek(person -> person.setMainId(dfMain.getId())).collect(Collectors.toList());
            //使用 MP 批量插入
            boolean personsSaved = dfPersonService.saveBatch(personsToSave);
            if (!personsSaved) {
                log.error("保存人员失败");
                return false;
            }
            // 更新主表人数
            dfMain.setPersonNumber(personsToSave.size());
        }
        dfMain.setState(DfljStateEnum.DRAFT.getCode());
        dfMain.setCheckResult(CheckResultStatusEnum.AFFILIATED_CUSTOMS_PROCESSING.getCode());
        // 插入主表
        boolean save = save(dfMain);
        if (save && StrUtil.isNotBlank(dfMain.getId())) {
            //生成保存流程
            sysProcessService.saveDraft(dfMain.getId(), OaModelTypeEnums.DFLJ, (String) StpUtil.getLoginId(), null, null, null);
            return true;
        }
        return false;
    }

    @Override
    public DfMain getInfoById(String id) {
        DfMain dfMain = this.getById(id);
        if (dfMain != null) {
            // 查询未删除的人员
            List<DfPerson> persons = dfPersonService.listByMainId(id);
            dfMain.setPersonList(persons);
        }
        return dfMain;
    }

    @Override
    public IPage<DfMain> queryPage(DfljPageQueryRequest request) {
        // 创建分页对象
        Page<DfMain> page = new Page<>(request.getCurrentPage(), request.getPageSize());

        // 创建查询条件
        LambdaQueryWrapper<DfMain> queryWrapper = new LambdaQueryWrapper<>();


        // 根据用户要求的字段构建查询条件
        queryWrapper.like(StrUtil.isNotBlank(request.getAppDeptName()), DfMain::getAppDeptName, request.getAppDeptName())
                .like(StrUtil.isNotBlank(request.getAuditName()), DfMain::getAuditName, request.getAuditName())
                .eq(StrUtil.isNotBlank(request.getState()), DfMain::getState, request.getState())
                .ge(ObjectUtil.isNotEmpty(request.getCallBackTimeStart()), DfMain::getAdditDate, request.getCallBackTimeStart())
                .le(ObjectUtil.isNotEmpty(request.getCallBackTimeEnd()), DfMain::getAdditDate, request.getCallBackTimeEnd())
                .ge(ObjectUtil.isNotEmpty(request.getCreateTimeStart()), DfMain::getCreateTime, request.getCreateTimeStart())
                .le(ObjectUtil.isNotEmpty(request.getCreateTimeEnd()), DfMain::getCreateTime, request.getCreateTimeEnd())
                .orderByDesc(DfMain::getCreateTime);

        // 执行分页查询
        return page(page, queryWrapper);

    }

    @Override
    public Boolean updateInfo(DfMain dfMain) {
        DfMain existing = this.getById(dfMain.getId());
        if (existing == null) {
            log.error("主表不存在");
            return false;
        }

        // 处理子表：先逻辑删除原人员，再插入新人员
        List<String> ids = dfPersonService.listByMainId(dfMain.getId()).stream().map(DfPerson::getId).toList();
        dfPersonService.removeByIds(ids);
        // 插入新人员
        List<DfPerson> newPersons = dfMain.getPersonList();
        if (!CollectionUtils.isEmpty(newPersons)) {
            dfPersonService.saveBatch(newPersons);
            // 更新主表人数
            dfMain.setPersonNumber(newPersons.size());
        }
        return updateById(dfMain);
    }

    @Override
    public Boolean deleteInfo(String id) {
        // 逻辑删除子表人员
        LambdaQueryWrapper<DfPerson> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DfPerson::getMainId, id);
        if (!dfPersonService.remove(wrapper)) {
            log.error("删除主表失败");
        }
        return removeById(id);
    }

    @Override
    public Boolean submitInfo(String id, String checkManDeptId) {
        //获取主表id
        if (StrUtil.isNotBlank(id)) {
            DfMain dfMain = getById(id);
            //生成提交操作的流程记录
            SysProcess submitProcess = sysProcessService.submit(id, checkManDeptId, OaModelTypeEnums.DFLJ,
                    null, null, null);

            //生成待科长审批操作流程记录
            sysProcessService.generateTodoProcess(submitProcess.getId(), checkManDeptId, dfMain.getAuditId(),
                    dfMain.getAuditName(), ProcessCheckTypeEnums.PERSON, DfljStateEnum.DRAFT.getCode(),
                    DfljStateEnum.SUBMIT_TODO_APPROVE.getCode(), submitProcess.getStageCreatorId());

            //更新状态为待审批
            dfMain.setState(DfljStateEnum.SUBMIT_TODO_APPROVE.getCode());
            return updateById(dfMain);
        }
        return false;
    }

    @Override
    public Boolean submitCheck(DfljCheckRequest request) {
        String userId = (String) StpUtil.getLoginId();
        UserInfo user = (UserInfo) StpUtil.getSession().get(userId);
        DfMain dfMain = getById(request.getMainId());

        //获取最新的待审批流程
        SysProcess latestProcess = sysProcessService.getRecentProcess(request.getMainId(), null);
        if (StrUtil.equals(request.getResult(), ProcessOperateTypeEnums.AGREE.getLabel())) {
            if(StrUtil.equals(dfMain.getCheckResult(), CheckResultStatusEnum.AFFILIATED_CUSTOMS_PROCESSING.getCode())){
                SysProcess checkProcess = sysProcessService.check(
                        latestProcess.getId(),
                        userId,
                        UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()),
                        ProcessOperateTypeEnums.PASS,
                        request.getResult(),
                        request.getOpinion(),
                        null,
                        DfljStateEnum.SUBMIT_TODO_APPROVE.getCode(),
                        UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()) + " 审批完成，待" + request.getCheckManName() + "审批",
                        null, null, null);
                //TODO 判断是否为科长
                if (true) {
                    // 科长审批
                    // 生成待关领导审批操作流程信息记录
                    SysProcess nextProcess = sysProcessService.generateTodoProcess(checkProcess.getId(), request.getCheckManDeptId(), request.getCheckManId(),
                            request.getCheckManName(), ProcessCheckTypeEnums.PERSON, DfljStateEnum.SUBMIT_TODO_APPROVE.getCode(),
                            DfljStateEnum.SUBMIT_TODO_APPROVE.getCode(),
                            checkProcess.getStageCreatorId());
                    // 更新审批流程的下一个流程Id
                    checkProcess.setNextId(nextProcess.getId());
                    sysProcessService.updateById(checkProcess);

                    // 更新主表状态
                    dfMain.setState(DfljStateEnum.SUBMIT_TODO_APPROVE.getCode());

                } else {
                    // 关领导审批
                    // 生成待监察室办理操作流程信息记录
                    SysProcess nextProcess = sysProcessService.generateTodoProcess(checkProcess.getId(), DfljConstant.ANJIAN_DEPT_ID, null,
                            null, ProcessCheckTypeEnums.DEPT, DfljStateEnum.SUBMIT_TODO_APPROVE.getCode(),
                            DfljStateEnum.JIANCHA_TODO_HANDLE.getCode(),
                            checkProcess.getStageCreatorId());
                    // 更新审批流程的下一个流程Id
                    checkProcess.setNextId(nextProcess.getId());
                    sysProcessService.updateById(checkProcess);
                    // 更新主表状态
                    dfMain.setState(DfljStateEnum.JIANCHA_TODO_HANDLE.getCode());
                    dfMain.setCheckResult(CheckResultStatusEnum.SUPERVISION_OFFICE_PROCESSING.getCode());
                }
            }
            else if(StrUtil.equals(dfMain.getCheckResult(), CheckResultStatusEnum.SUPERVISION_OFFICE_PROCESSING.getCode())){
                if(StrUtil.isBlank(request.getCheckManId())){
                    // 审批
                    SysProcess checkProcess = sysProcessService.check(
                            latestProcess.getId(),
                            userId,
                            user.getUsername(),
                            ProcessOperateTypeEnums.AGREE,
                            request.getResult(),
                            request.getOpinion(),
                            null,
                            DfljStateEnum.FINISH.getCode(),
                            '[' + user.getUsername() + ']' + user.getRealname() + "审批通过",
                            null, null, null);
                    // 办结
                    SysProcess completeProcess = sysProcessService.completeProcess(DfljStateEnum.JIANCHA_TODO_APPROVE.getCode(), DfljStateEnum.FINISH.getCode(), checkProcess.getId());

                    // 更新审批流程的下一个流程id信息
                    checkProcess.setNextId(completeProcess.getId());
                    sysProcessService.updateById(checkProcess);
                    // 更新主表状态
                    dfMain.setState(DfljStateEnum.FINISH.getCode());
                }else{
                    SysProcess checkProcess = sysProcessService.check(
                            latestProcess.getId(),
                            userId,
                            UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()),
                            ProcessOperateTypeEnums.PASS,
                            request.getResult(),
                            request.getOpinion(),
                            null,
                            DfljStateEnum.JIANCHA_TODO_APPROVE.getCode(),
                            UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()) + " 审批完成，待" + request.getCheckManName() + "审批",
                            null, null, null);
                    SysProcess nextProcess = sysProcessService.generateTodoProcess(checkProcess.getId(), request.getCheckManDeptId(), request.getCheckManId(),
                            request.getCheckManName(), ProcessCheckTypeEnums.PERSON, DfljStateEnum.JIANCHA_TODO_HANDLE.getCode(),
                            DfljStateEnum.JIANCHA_TODO_APPROVE.getCode(),
                            checkProcess.getStageCreatorId());
                    // 更新审批流程的下一个流程Id
                    checkProcess.setNextId(nextProcess.getId());
                    sysProcessService.updateById(checkProcess);

                    // 更新主表状态
                    dfMain.setState(DfljStateEnum.JIANCHA_TODO_APPROVE.getCode());
                }
            }
        } else if (StrUtil.equals(request.getResult(), ProcessOperateTypeEnums.DISAGREE.getLabel())) {
//            // 审批不通过
//            SysProcess checkProcess = sysProcessService.check(
//                    latestProcess.getId(),
//                    userId,
//                    UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()),
//                    ProcessOperateTypeEnums.NO_PASS,
//                    request.getResult(),
//                    request.getOpinion(),
//                    null,
//                    ExamineStatusEnums.EXAMINE_UPDATE.getCode(),
//                    UserInfoUtil.formatUserName(user.getUsername(), user.getRealname()) + "审批不通过，待重新修改后提交",
//                    request.getUrl(), request.getFileName(), request.getMinioFileName());
//
//            // 获取最近一条流程信息
//            SysProcess recentProcess = sysProcessService.getById(latestProcess.getPreId());
//            String stageCreatorId = recentProcess.getStageCreatorId();
//            UserInfo userInfo = sysUserFacadeService.getUserInfoByUserId(stageCreatorId).getData();
//            String name = userInfo.getUsername();
//
//            // 新增待修改流程记录
//            SysProcess modifyProcess = sysProcessService.toModifyProcess(latestProcess.getId(), stageCreatorId, name, ExamineStatusEnums.EXAMINE_UPDATE.getCode());
//
//            // 更新审批流程的下一个流程Id
//            checkProcess.setNextId(modifyProcess.getId());
//            sysProcessService.updateById(checkProcess);
//
//            //更新主表状态
//            examine.setStatus(ExamineStatusEnums.EXAMINE_UPDATE.getCode());
        }

        return updateById(dfMain);
    }
}