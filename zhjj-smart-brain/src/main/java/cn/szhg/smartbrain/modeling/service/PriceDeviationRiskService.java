package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.nonlaw.PriceDeviationRiskRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.nonlaw.PriceDeviationRiskVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;

public interface PriceDeviationRiskService {
    /**
     *
     * @param page
     * @param PriceDeviationRiskRequestDto
     * @return
     */
    Page<PriceDeviationRiskVo> queryPriceDeviationRisk(Page<PriceDeviationRiskRequestDto> page, PriceDeviationRiskRequestDto PriceDeviationRiskRequestDto);

    /**
     *
     * @return
     */
    DataTopVo getPriceDeviationRiskTop();

    /**
     *
     * @param modelCode
     * @param problemId
     * @param operateReason
     * @param handleTime
     * @param handlePerson
     * @return
     */
    AllCluesEntity createPriceDeviaEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);
}
