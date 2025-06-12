package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.tariff.GoodDiffPriceRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.tariff.GoodDiffPriceVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;

public interface GoodDiffPriceService {

    Page<GoodDiffPriceVo> queryGoodDiffPrice(Page<GoodDiffPriceRequestDto> page, GoodDiffPriceRequestDto GoodDiffPriceRequestDto);

    DataTopVo getGoodDiffPriceTop();

    AllCluesEntity createGoodsPriceEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);
}
