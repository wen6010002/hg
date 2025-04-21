package cn.szhg.smartbrain.modeling.service;

import cn.szhg.smartbrain.modeling.dto.HandlingCluesRequestDto;
import cn.szhg.smartbrain.modeling.dto.OperateRecordRequestDto;
import cn.szhg.smartbrain.modeling.entity.ModelVersionEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.ModelProcessVo;
import cn.szhg.smartbrain.modeling.vo.ModelReferenceVo;
import cn.szhg.smartbrain.modeling.vo.OperateRecordVo;

import java.util.List;

public interface ModelPublicService {
    List<OperateRecordVo> getHistoryResult(OperateRecordRequestDto operateRecordRequestDto);

    Boolean HandlingClues(HandlingCluesRequestDto handlingCluesRequestDto);


    List<ModelVersionEntity> getModelVersion(String modelCode);

    List<ModelProcessVo> getModelProcess(String modelCode);

    List<ModelReferenceVo> getModelReference(String modelCode);

    Boolean withdrawClue(OperateRecordRequestDto operateRecordRequestDto);

}
