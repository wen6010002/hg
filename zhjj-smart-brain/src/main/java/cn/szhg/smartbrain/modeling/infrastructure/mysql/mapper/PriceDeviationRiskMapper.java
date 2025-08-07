package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.nonlaw.PriceDeviationRiskRequestDto;
import cn.szhg.smartbrain.modeling.entity.nonlaw.PriceDeviationRiskEntity;
import cn.szhg.smartbrain.modeling.vo.nonlaw.PriceDeviationRiskVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PriceDeviationRiskMapper extends BaseMapper<PriceDeviationRiskEntity> {

    Page<PriceDeviationRiskVo> queryPriceDeviationRiskOther(Page<PriceDeviationRiskRequestDto> page, @Param("dto") PriceDeviationRiskRequestDto PriceDeviationRiskRequestDto, @Param("activeList") List<String> activeList,@Param("customsCodeList") List<String> customsCodeList);

    Page<PriceDeviationRiskVo> queryPriceDeviationRisk(Page<PriceDeviationRiskRequestDto> page, @Param("dto") PriceDeviationRiskRequestDto PriceDeviationRiskRequestDto,@Param("customsCodeList") List<String> customsCodeList);

    Integer selectCustomsNum();

}
