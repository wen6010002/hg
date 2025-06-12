package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.nonlaw.UnpackingRiskAnalysisRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.nonlaw.UnpackingRiskAnalysisVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;

public interface UnpackingRiskAnalysisService {

    Page<UnpackingRiskAnalysisVo> queryUnpackingRiskAnalysis(Page<UnpackingRiskAnalysisRequestDto> page, UnpackingRiskAnalysisRequestDto UnpackingRiskAnalysisRequestDto);

    DataTopVo getUnpackingRiskAnalysisTop();

    AllCluesEntity createUnpackEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);
}
