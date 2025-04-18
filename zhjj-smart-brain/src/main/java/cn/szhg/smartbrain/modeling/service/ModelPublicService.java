package cn.szhg.smartbrain.modeling.service;

import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.HandlingCluesRequestDto;
import cn.szhg.smartbrain.modeling.dto.OperateRecordRequestDto;
import cn.szhg.smartbrain.modeling.vo.OperateRecordVo;

import java.util.List;

public interface ModelPublicService {
    ResponseEntity<List<OperateRecordVo>> getHistoryResult(OperateRecordRequestDto operateRecordRequestDto);

    Boolean HandlingClues(HandlingCluesRequestDto handlingCluesRequestDto);

    String test(String num);
}
