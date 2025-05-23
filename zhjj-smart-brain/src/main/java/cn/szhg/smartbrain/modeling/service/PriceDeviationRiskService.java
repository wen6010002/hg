package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.nonlaw.PriceDeviationRiskRequestDto;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.nonlaw.PriceDeviationRiskVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

public interface PriceDeviationRiskService {

    Page<PriceDeviationRiskVo> queryPriceDeviationRisk(Page<PriceDeviationRiskRequestDto> page, PriceDeviationRiskRequestDto PriceDeviationRiskRequestDto);

    DataTopVo getPriceDeviationRiskTop();

}
