package cn.szhg.oa.domain.service.common.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.oa.domain.entity.SysProcess;
import cn.szhg.oa.domain.enums.common.type.OaModelTypeEnums;
import cn.szhg.oa.domain.enums.common.type.ProcessCheckTypeEnums;
import cn.szhg.oa.domain.enums.common.type.ProcessOperateTypeEnums;
import cn.szhg.oa.infrastructure.mysql.mapper.SysProcessMapper;
import cn.szhg.oa.domain.service.common.SysProcessService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 系统流程表服务实现
 *
 * @author lichong
 * @since 2025-08-21
 */
@Slf4j
@Service
public class SysProcessServiceImpl extends ServiceImpl<SysProcessMapper, SysProcess> implements SysProcessService {

    private final SysProcessMapper sysProcessMapper;

    public SysProcessServiceImpl(SysProcessMapper sysProcessMapper) {
        this.sysProcessMapper = sysProcessMapper;
    }

    @Override
    public SysProcess saveDraft(@NotNull String mainId,
                                OaModelTypeEnums mainType,
                                String stageCreatorId,
                                String url,
                                String fileName,
                                String minioFileName) {

        SysProcess sysProcess = new SysProcess();
        sysProcess.setMainId(mainId);
        sysProcess.setCheckType(ProcessCheckTypeEnums.PERSON.getCode());
        sysProcess.setOperateType(ProcessOperateTypeEnums.CREATE.getCode());
        sysProcess.setMainType(mainType.getCode());

        // 获取用户信息
        String userId = (String) StpUtil.getLoginId();
        UserInfo user = (UserInfo) StpUtil.getSession().get(userId);
        String userInfo = String.format("【%s】%s ", user.getUsername(), user.getRealname());
        String info = String.format("%s 创建了%s", userInfo, mainType.getModelName());

        sysProcess.setStageCreatorId(stageCreatorId);
        sysProcess.setCurrentObjId(userId);
        sysProcess.setCurrentObjName(userInfo);
        sysProcess.setOperateAfterInfo(info);
        sysProcess.setExpectObjId(userId);
        sysProcess.setExpectObjName(userInfo);
        sysProcess.setCreateBy(userId);
        sysProcess.setUrl(url)
                .setFileName(fileName)
                .setMinioFileName(minioFileName);


        this.save(sysProcess);
        return sysProcess;
    }


    @Override
    public SysProcess submit(String preProcessId,
                             String expectObjDeptId,
                             OaModelTypeEnums mainType,
                             String url,
                             String fileName,
                             String minioFileName) {

        // 获取上一条记录
        SysProcess preProcess = getById(preProcessId);
        // 获取用户信息
        String userId = (String) StpUtil.getLoginId();
        UserInfo user = (UserInfo) StpUtil.getSession().get(userId);
        String userInfo = String.format("【%s】%s ", user.getUsername(), user.getRealname());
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
                .setUrl(url)
                .setFileName(fileName)
                .setMinioFileName(minioFileName)
                .setCreateBy(userId);



        save(submitSysProcess);
        // 更新上一条记录
        preProcess.setNextId(submitSysProcess.getId());
        saveOrUpdate(preProcess);

        return submitSysProcess;
    }


    @Override
    public SysProcess generateTodoProcess(
            String preProcessId,
            String expectObjDeptId,
            String expectObjId,
            String expectObjName,
            ProcessCheckTypeEnums checkType,
            Integer mainBeforeStatus,
            Integer mainAfterStatus,
            String stageCreatorId
    ) {
        String userId = (String) StpUtil.getLoginId();
        //查询记录
        SysProcess preProcess = getById(preProcessId);

        SysProcess sysProcess = new SysProcess();
        sysProcess
                .setMainId(preProcess.getMainId())
                .setExpectObjId(expectObjId)
                .setExpectObjName(expectObjName)
                .setExpectObjDeptId(expectObjDeptId)
                .setMainType(preProcess.getMainType())
                .setCheckType(checkType.getCode())
                .setOperateType(ProcessOperateTypeEnums.NOT_OPERATED.getCode())
                .setPreId(preProcessId)
                .setOperateBeforeMainStatus(mainBeforeStatus)
                .setOperateBeforeMainStatus(mainAfterStatus)
                .setStageCreatorId(stageCreatorId)
                .setCreateBy(userId);

        save(sysProcess);
        return sysProcess;
    }


    @Override
    public SysProcess check(String processId,
                            String checkUserId,
                            String checkUserName,
                            ProcessOperateTypeEnums operateType,
                            String suggest,
                            String opinion,
                            String nextProcessId,
                            Integer afterMainStatus,
                            String operateAfterInfo,
                            String url,
                            String fileName,
                            String minioFileName) {

        // 将当前待办理变成已办理
        String userId = (String) StpUtil.getLoginId();
        SysProcess process = getById(processId);
        process
                .setCurrentObjId(checkUserId)
                .setCurrentObjName(checkUserName)
                .setOperateType(operateType.getCode())
                .setSuggest(suggest)
                .setOperateOpinion(opinion)
                .setNextId(nextProcessId)
                .setUrl(url)
                .setFileName(fileName)
                .setMinioFileName(minioFileName)
                .setOperateAfterMainStatus(afterMainStatus)
                .setOperateAfterInfo(operateAfterInfo)
                .setStageCreatorId(process.getStageCreatorId())
                .setCreateBy(userId);

        updateById(process);
        return process;
    }

    @Override
    public SysProcess completeProcess(Integer beforeMainStatus,
                                      Integer afterMainStatus,
                                      String preProcessId
    ) {

        SysProcess preProcess = getById(preProcessId);
        // 生成一条流程
        SysProcess sysProcess = new SysProcess();

        // 获取用户信息
        String userId = (String) StpUtil.getLoginId();
        UserInfo user = (UserInfo) StpUtil.getSession().get(userId);
        String userInfo = String.format("【%s】%s ", user.getUsername(), user.getRealname());
        sysProcess
                .setOperateType(ProcessOperateTypeEnums.FINISH_COMPLETION.getCode())
                .setMainId(preProcess.getMainId())
                .setMainType(preProcess.getMainType())
                .setOperateAfterInfo("流程办结")
                .setPreId(preProcessId)
                .setOperateAfterMainStatus(beforeMainStatus)
                .setOperateBeforeMainStatus(afterMainStatus)
                .setCurrentObjId(userId)
                .setCurrentObjName(userInfo)
                .setCreateBy(userId);
        save(sysProcess);
        return sysProcess;
    }

    @Override
    public SysProcess toModifyProcess(String preProcessId,
                                      String expectObjId,
                                      String expectObjName,
                                      Integer operationAfterMainStatus) {
        // 查询前一条记录
        SysProcess preProcess = getById(preProcessId);
        String userId = (String) StpUtil.getLoginId();

        // 改成未操作
        SysProcess sysProcess = new SysProcess();
        sysProcess
                .setMainId(preProcess.getMainId())
                .setMainType(preProcess.getMainType())
                .setCheckType(preProcess.getCheckType())
                .setPreId(preProcessId)
                .setExpectObjId(expectObjId)
                .setExpectObjName(expectObjName)
                .setOperateType(ProcessOperateTypeEnums.RETURN_SUBMIT.getCode())
                .setOperateAfterMainStatus(operationAfterMainStatus)
                .setCreateBy(userId);
        save(sysProcess);
        return sysProcess;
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

        // 若待办前一条流程为提交，直接删除该记录
        SysProcess preProcess = getById(preId);
        if (StrUtil.equals(preProcess.getOperateType(), ProcessOperateTypeEnums.COMMON_SUBMIT.getCode())) {
            int ret = baseMapper.deleteById(preProcess.getId());
            if (ret > 0) {
                log.info("成功删除最后一条提交流程记录，ID: {}", lastProcess.getId());
            } else {
                log.error("删除失败");
            }
            return ret > 0;
        } else {
            // 2.将已办记录恢复为待办记录
            LambdaQueryWrapper<SysProcess> toTodoWrapper = new LambdaQueryWrapper<>();
            toTodoWrapper.eq(SysProcess::getId, preId);
            SysProcess process = getOne(toTodoWrapper);
            // 将 文字信息替换、实际审核人清空、修改状态为待审核、
            process
                    .setCurrentObjId(null)
                    .setCurrentObjName(null)
                    .setOperateType(ProcessOperateTypeEnums.NOT_OPERATED.getCode())
                    .setOperateOpinion(null)
                    .setFileName(null)
                    .setMinioFileName(null)
                    .setUrl(null)
                    // 将操作信息替换为操作前的信息
                    .setOperateAfterInfo(process.getOperateBeforeInfo());
            return saveOrUpdate(process);
        }
    }

    @Override
    public List<SysProcess> getListByMainId(String mainId) {
        LambdaQueryWrapper<SysProcess> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SysProcess::getMainId, mainId)
                .orderByAsc(SysProcess::getCreateTime)
                .orderByAsc(SysProcess::getId);

        return sysProcessMapper.selectList(queryWrapper);
    }


    @Override
    public SysProcess getRecentProcess(String mainId, String stageCreatorId) {
        return baseMapper.selectOne(new LambdaQueryWrapper<SysProcess>()
                .eq(SysProcess::getMainId, mainId)
                .eq(StrUtil.isNotBlank(stageCreatorId), SysProcess::getStageCreatorId, stageCreatorId)
                .orderByDesc(SysProcess::getCreateTime)
                .last("LIMIT 1"));
    }


    public SysProcess getRecentProcess(String mainId, String userId, List<String> deptIdList, Integer operationType) {
        LambdaQueryWrapper<SysProcess> queryWrapper = new LambdaQueryWrapper<>();
        if (ObjUtil.isNotNull(operationType)) {
            queryWrapper.eq(SysProcess::getOperateType, operationType);
        }
        queryWrapper.eq(SysProcess::getMainId, mainId)
                .eq(SysProcess::getOperateType, operationType)
                .and(o -> {
                    o.eq(SysProcess::getExpectObjId, userId)
                            .or()
                            .in(CollectionUtil.isNotEmpty(deptIdList), SysProcess::getExpectObjId, deptIdList);
                })
                .orderByDesc(SysProcess::getCreateTime)
                .last("LIMIT 1");

        return baseMapper.selectOne(queryWrapper);
    }

    @Override
    public Boolean checkWithdraw(String mainId) {
        String userId = (String) StpUtil.getLoginId();

        // 获取阶段审批人
        String stageCreatorId = getOne(new LambdaQueryWrapper<SysProcess>()
                .eq(SysProcess::getMainId, mainId)
                .eq(SysProcess::getCurrentObjId, userId)).getStageCreatorId();

        // 获取当前操作人为当前用户的最近的一条流程
        SysProcess recentProcess = getRecentProcess(mainId, stageCreatorId);

        // 撤回
        return !StrUtil.equals(recentProcess.getCurrentObjId(), userId)
                || !recentProcess.getOperateType().equals(ProcessOperateTypeEnums.NOT_OPERATED.getCode());
    }

}
