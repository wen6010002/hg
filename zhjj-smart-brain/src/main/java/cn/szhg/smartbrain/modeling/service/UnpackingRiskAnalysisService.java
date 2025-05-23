package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.nonlaw.UnpackingRiskAnalysisRequestDto;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.nonlaw.UnpackingRiskAnalysisVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

public interface UnpackingRiskAnalysisService {

    Page<UnpackingRiskAnalysisVo> queryUnpackingRiskAnalysis(Page<UnpackingRiskAnalysisRequestDto> page, UnpackingRiskAnalysisRequestDto UnpackingRiskAnalysisRequestDto);

    DataTopVo getUnpackingRiskAnalysisTop();

}
