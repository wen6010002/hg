package cn.szhg.smartbrain.modeling.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.lang.UUID;
import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.smartbrain.modeling.dto.HandlingCluesRequestDto;
import cn.szhg.smartbrain.modeling.dto.OperateRecordRequestDto;
import cn.szhg.smartbrain.modeling.entity.ModelVersionEntity;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.ModelPublicMapper;
import cn.szhg.smartbrain.modeling.service.ModelPublicService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.ModelProcessVo;
import cn.szhg.smartbrain.modeling.vo.ModelReferenceVo;
import cn.szhg.smartbrain.modeling.vo.OperateRecordVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;



@Service
@Slf4j
public class ModelPublicServiceImpl implements ModelPublicService {

    @Autowired
    private ModelPublicMapper modelPublicMapper;

    @Override
    public List<OperateRecordVo> getHistoryResult(OperateRecordRequestDto operateRecordRequestDto) {
        return modelPublicMapper.getHistoryResult(operateRecordRequestDto);
    }

    @Override
    public Boolean HandlingClues(HandlingCluesRequestDto handlingCluesRequestDto) {
        HandlingCluesRequestDto handlingCluesRequestNew = new HandlingCluesRequestDto();
        // TODO: 2025/4/17  操作人
        handlingCluesRequestNew.setHandlePerson(handlingCluesRequestDto.getHandlePerson());
        handlingCluesRequestNew.setModelCode(handlingCluesRequestDto.getModelCode());
        handlingCluesRequestNew.setStatus(handlingCluesRequestDto.getStatus());
        handlingCluesRequestNew.setOperateReason(handlingCluesRequestDto.getOperateReason());
        handlingCluesRequestNew.setProblemId(handlingCluesRequestDto.getProblemId());
        handlingCluesRequestNew.setHandleTime(LocalDateTime.now());
        handlingCluesRequestNew.setUuid(UUID.randomUUID().toString().replace("-", ""));

        /**
         * 更新线索状态
         */
        try {
            modelPublicMapper.updateClue(handlingCluesRequestNew);
        } catch (Exception e) {
            log.error("线索更新失败：{}", e.getMessage());
            throw new RuntimeException("线索更新失败:" + e.getMessage());
        }

        /**
         * 添加处理记录
         */
        try {
            modelPublicMapper.addClue(handlingCluesRequestNew);
        } catch (Exception e) {
            log.error("添加处理记录失败：{}", e.getMessage());
            throw new RuntimeException("添加处理记录失败：" + e.getMessage());
        }

        /**
         * 添加到总处理记录
         */
        // TODO: 2025/4/18 需要完成所有模型表的实体类
//        try{
//            List<AllCluesEntity> allCluesEntityNew =  modelPublicMapper.selectHandleClue(handlingCluesRequestNew.getModelCode(),handlingCluesRequestNew.getProblemId());
//
//            modelPublicMapper.addClue(handlingCluesRequestNew);
//        }catch (Exception e){
//            log.error("添加处理记录到总表失败：{}", e.getMessage());
//            throw new RuntimeException("添加处理记录到总表失败:"+e.getMessage());
//        }
        return Boolean.TRUE;
    }


    /**
     * 获取模型版本更新信息
     */
    @Override
    public List<ModelVersionEntity> getModelVersion(String modelCode) {
        return modelPublicMapper.getModelVersion(modelCode);
    }


    /**
     * 获取模型原理信息及逻辑图地址
     */
    @Override
    public List<ModelProcessVo> getModelProcess(String modelCode) {
        return modelPublicMapper.getModelProcess(modelCode);
    }


    /**
     * 获取模型参考指引信息
     */
    @Override
    public List<ModelReferenceVo> getModelReference(String modelCode) {
        return modelPublicMapper.getModelReference(modelCode);
    }


    /**
     * 线索撤回
     * 判断线索处理最新的操作人和当前人是否相同（system除外）
     */
    @Override
    public Boolean withdrawClue(OperateRecordRequestDto operateRecordRequestDto) {
        String operator = modelPublicMapper.selectRecentOperator(operateRecordRequestDto);
        // TODO: 2025/4/18 获取当前登录人员
        String currentUserId = (String) StpUtil.getLoginId();
        UserInfo userInfo = (UserInfo) StpUtil.getSession().get(currentUserId);
        String currentUser = "%s %s.".formatted(userInfo.getUsername(), userInfo.getRealname());
        log.info("当前操作人:" + currentUser);
        log.info("线索最新操作人:" + operator);
        if (operator.equals("system") || currentUser.equals(operator)) {
            try {
                HandlingCluesRequestDto withDrawNew = new HandlingCluesRequestDto();
                // TODO: 2025/4/18  操作人
                withDrawNew.setHandlePerson(currentUser);
                withDrawNew.setModelCode(operateRecordRequestDto.getModelCode());
                withDrawNew.setStatus(HandelStatus.WITHDRAW.getCode());
                withDrawNew.setOperateReason(currentUser);
                withDrawNew.setProblemId(operateRecordRequestDto.getProblemId());
                withDrawNew.setHandleTime(LocalDateTime.now());
                withDrawNew.setUuid(UUID.randomUUID().toString().replace("-", ""));

                modelPublicMapper.addClue(withDrawNew);

                modelPublicMapper.updateClue(withDrawNew);

                return Boolean.TRUE;
            } catch (Exception e) {
                log.error("线索撤回失败：{}", e.getMessage());
                throw new RuntimeException("线索撤回失败：" + e.getMessage());
            }
        }

        return Boolean.FALSE;
    }
}
