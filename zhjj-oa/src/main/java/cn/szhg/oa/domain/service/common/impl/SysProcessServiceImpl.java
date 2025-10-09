package cn.szhg.oa.domain.service.common.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.oa.domain.entity.SysProcess;
import cn.szhg.oa.domain.enums.common.type.OaModelTypeEnums;
import cn.szhg.oa.domain.enums.common.type.ProcessCheckTypeEnums;
import cn.szhg.oa.domain.enums.common.type.ProcessOperateTypeEnums;
import cn.szhg.oa.infrastructure.mysql.mapper.SysProcessMapper;
import cn.szhg.oa.domain.service.common.SysProcessService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 系统流程表服务实现
 * @author lichong
 * @since 2025-08-21
 */
@Slf4j
@Service
public class SysProcessServiceImpl extends ServiceImpl<SysProcessMapper, SysProcess> implements SysProcessService {

    @Override
    public Boolean saveDraft(@NotNull String mainId, OaModelTypeEnums mainType, String stageCreatorId) {
        SysProcess sysProcess = new SysProcess();
        sysProcess.setMainId(mainId);
        sysProcess.setCheckType(ProcessCheckTypeEnums.PERSON.getCode());
        sysProcess.setOperateType(ProcessOperateTypeEnums.CREATE.getCode());
        sysProcess.setMainType(mainType.getCode());

        // 获取用户信息
        String userId = (String) StpUtil.getLoginId();
        UserInfo user = (UserInfo) StpUtil.getSession().get(userId);
        String userInfo = String.format("【%s】%s ",user.getUsername(), user.getRealname());
        String info = String.format("%s 创建了%s", userInfo, mainType.getModelName());

        sysProcess.setStageCreatorId(stageCreatorId);
        sysProcess.setCurrentObjId(userId);
        sysProcess.setCurrentObjName(userInfo);
        sysProcess.setOperateAfterInfo(info);
        sysProcess.setExpectObjId(userId);
        sysProcess.setExpectObjName(userInfo);
        return this.save(sysProcess);
    }


    @Override
    public Boolean submit(String preProcessId,
                          String expectObjDeptId,
                          OaModelTypeEnums mainType) {

        // 获取上一条记录
        SysProcess preProcess = getById(preProcessId);
        // 获取用户信息
        String userId = (String) StpUtil.getLoginId();
        UserInfo user = (UserInfo) StpUtil.getSession().get(userId);
        String userInfo = String.format("【%s】%s ",user.getUsername(), user.getRealname());
        String info = String.format("%s 提交了%s", userInfo, mainType.getModelName());
        // 1.生成一条提交记录
        SysProcess submitSysProcess = new SysProcess();
        submitSysProcess
                .setMainId(preProcess.getMainId())
                .setCurrentObjId(userId)
                .setCurrentObjName(userInfo)
                .setExpectObjId(userId)
                .setExpectObjName(userInfo)
                .setExpectObjDeptId(expectObjDeptId)
                .setMainType(preProcess.getMainType())
                .setCheckType(ProcessCheckTypeEnums.PERSON.getCode())
                .setOperateType(ProcessOperateTypeEnums.COMMON_SUBMIT.getCode())
                .setPreId(preProcessId)
                .setOperateAfterInfo(info)
                .setStageCreatorId(preProcess.getStageCreatorId())
        ;
        save(submitSysProcess);
        // 更新上一条记录
        preProcess.setNextId(submitSysProcess.getId());
        return saveOrUpdate(preProcess);
    }



    @Override
    public Boolean generateTodoProcess(
            String preProcessId,
            String expectObjDeptId,
            String expectObjId,
            String expectObjName,
            ProcessCheckTypeEnums checkType,
            Integer mainBeforeStatus,
            Integer mainAfterStatus
    ) {
        //查询记录
        SysProcess preProcess = getById(preProcessId);

        SysProcess sysProcess = new SysProcess();
        sysProcess
                .setExpectObjId(expectObjId)
                .setExpectObjName(expectObjName)
                .setExpectObjDeptId(expectObjDeptId)
                .setMainType(preProcess.getMainType())
                .setCheckType(checkType.getCode())
                .setOperateType(ProcessOperateTypeEnums.NOT_OPERATED.getCode())
                .setPreId(preProcessId)
                .setOperateBeforeMainStatus(mainBeforeStatus)
                .setOperateBeforeMainStatus(mainAfterStatus)
                .setStageCreatorId(preProcess.getStageCreatorId());

        return null;
    }


    @Override
    public Boolean check(String processId,
                          String checkUserId,
                          String checkUserInfo,
                          ProcessOperateTypeEnums operateType,
                          String opinion,
                          String nextProcessId,
                          Integer afterMainStatus,
                          String info) {
        // 将当前待办理变成已办理
        SysProcess process = getById(processId);
        process
                .setCurrentObjId(checkUserId)
                .setCurrentObjName(checkUserInfo)
                .setOperateType(operateType.getCode())
                .setOperateOpinion(opinion)
                .setNextId(nextProcessId)
                .setOperateAfterMainStatus(afterMainStatus)
                .setOperateAfterInfo(info);
        return save(process);
    }

    @Override
    public Boolean completeProcess(Integer beforeMainStatus,
                                   Integer afterMainStatus,
                                   String preProcessId
    ) {

        SysProcess preProcess = getById(preProcessId);
        // 生成一条流程
        SysProcess sysProcess = new SysProcess();

        // 获取用户信息
        String userId = (String) StpUtil.getLoginId();
        UserInfo user = (UserInfo) StpUtil.getSession().get(userId);
        String userInfo = String.format("【%s】%s ",user.getUsername(), user.getRealname());
        sysProcess
                .setOperateType(ProcessOperateTypeEnums.FINISH_COMPLETION.getCode())
                .setMainId(preProcess.getMainId())
                .setMainType(preProcess.getMainType())
                .setOperateAfterInfo("流程办结")
                .setPreId(preProcessId)
                .setOperateAfterMainStatus(beforeMainStatus)
                .setOperateBeforeMainStatus(afterMainStatus)
                .setCurrentObjId(userId)
                .setCurrentObjName(userInfo);
        return save(sysProcess);
    }

    @Override
    public Boolean revokeCheck(String stageCreatorId, String mainId) {

        // 1. 构建查询条件，查找符合条件的待办记录，并按创建时间降序取最后一条
        LambdaQueryWrapper<SysProcess> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysProcess::getStageCreatorId, stageCreatorId)
                .eq(SysProcess::getMainId, mainId)
                .eq(SysProcess::getOperateType, ProcessOperateTypeEnums.NOT_OPERATED)
                .orderByDesc(SysProcess::getCreateTime)
                .last("LIMIT 1"); // 只取一条记录

        // 2. 查询最后一条待办记录
        SysProcess lastProcess = baseMapper.selectOne(wrapper);
        String preId = lastProcess.getPreId();
        // 3. 删除该记录
        int result = baseMapper.deleteById(lastProcess.getId());
        if (result > 0) {
            log.info("成功删除最后一条待办流程记录，ID: {}", lastProcess.getId());
        } else {
            log.error("删除失败");
        }

        // 2.将已办记录恢复为待办记录
        LambdaQueryWrapper<SysProcess> toTodoWrapper = new LambdaQueryWrapper<>();
        toTodoWrapper.eq(SysProcess::getId,preId);
        SysProcess process = getOne(toTodoWrapper);
        // 将 文字信息替换、实际审核人清空、修改状态为待审核、
        process
                .setCurrentObjId(null)
                .setCurrentObjName( null)
                .setOperateType(ProcessOperateTypeEnums.NOT_OPERATED.getCode())
                .setOperateOpinion(null)
                .setFileName( null)
                .setMinioFileName( null)
                .setUrl(null)
                // 将操作信息替换为操作前的信息
                .setOperateAfterInfo(process.getOperateBeforeInfo());
        return saveOrUpdate(process);


    }


}
