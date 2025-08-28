package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.nonlaw.UnpackingRiskAnalysisRequestDto;
import cn.szhg.smartbrain.modeling.entity.nonlaw.UnpackingRiskAnalysisEntity;
import cn.szhg.smartbrain.modeling.vo.nonlaw.UnpackingRiskAnalysisVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UnpackingRiskAnalysisMapper extends BaseMapper<UnpackingRiskAnalysisEntity> {

    Page<UnpackingRiskAnalysisVo> queryUnpackingRiskAnalysisOther(Page<UnpackingRiskAnalysisRequestDto> page, @Param("dto") UnpackingRiskAnalysisRequestDto UnpackingRiskAnalysisRequestDto, @Param("activeList") List<String> activeList,@Param("customsCodeList") List<String> customsCodeList);

    Page<UnpackingRiskAnalysisVo> queryUnpackingRiskAnalysis(Page<UnpackingRiskAnalysisRequestDto> page, @Param("dto") UnpackingRiskAnalysisRequestDto UnpackingRiskAnalysisRequestDto,@Param("customsCodeList") List<String> customsCodeList);

    Integer selectCustomsNum();
}
