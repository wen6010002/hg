package cn.szhg.smartbrain.modeling.service;

import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.check.CheckSplashedRequestDto;
import cn.szhg.api.customsbusiness.vo.check.*;
import cn.szhg.smartbrain.modeling.dto.HandlingCluesRequestDto;
import cn.szhg.smartbrain.modeling.dto.OperateRecordRequestDto;
import cn.szhg.smartbrain.modeling.entity.ModelVersionEntity;
import cn.szhg.smartbrain.modeling.vo.ModelProcessVo;
import cn.szhg.smartbrain.modeling.vo.ModelReferenceVo;
import cn.szhg.smartbrain.modeling.vo.OperateRecordVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.util.List;

public interface ModelPublicService {
    List<OperateRecordVo> getHistoryResult(OperateRecordRequestDto operateRecordRequestDto);

    Boolean HandlingClues(HandlingCluesRequestDto handlingCluesRequestDto);


    List<ModelVersionEntity> getModelVersion(String modelCode);

    List<ModelProcessVo> getModelProcess(String modelCode);

    List<ModelReferenceVo> getModelReference(String modelCode);

    Boolean withdrawClue(OperateRecordRequestDto operateRecordRequestDto);

    Page<CheckDetailWorkFlowVo> queryWorkflowDetail(Page<CheckDetailRequestDto> page, CheckDetailRequestDto checkDetailRequestDto);

    Page<CheckDetailGoodsVo> queryGoodsDetail(Page<CheckDetailRequestDto> page, CheckDetailRequestDto checkDetailRequestDto);

    Page<CheckDetailLabVo> queryLabDetail(Page<CheckDetailRequestDto> page, CheckDetailRequestDto checkDetailRequestDto);

    Page<CheckDetailEntryWorkFlowVo> queryEntryWorkflowDetail(Page<CheckDetailRequestDto> page, CheckDetailRequestDto checkDetailRequestDto);

    List<CheckDetailResponseVo> getDeclarationHead(CheckSplashedRequestDto checkRequestDto);

    Page<CheckDetailResponseVo> getDeclarationBody(Page<CheckSplashedRequestDto> page, CheckSplashedRequestDto checkDetailRequestDto);

    Page<CheckSplashedFlowVo> getWorkFlow(Page<CheckSplashedRequestDto> page, CheckSplashedRequestDto checkDetailRequestDto);

    Page<CheckDetailResponseVo> getDeclarationInstr(Page<CheckSplashedRequestDto> page, CheckSplashedRequestDto checkDetailRequestDto);

    Page<CheckDetailResponseVo> getDeclarationExam(Page<CheckSplashedRequestDto> page, CheckSplashedRequestDto checkDetailRequestDto);

    List<CheckDetailResponseVo> getChangPending(CheckSplashedRequestDto checkDetailRequestDto);

    List<String> getActiveListByCode(Integer activeCode);
}
