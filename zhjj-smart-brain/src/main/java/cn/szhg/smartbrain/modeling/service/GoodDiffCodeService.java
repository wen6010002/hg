package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.tariff.GoodDiffCodeRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.tariff.GoodDiffCodeVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;

public interface GoodDiffCodeService {

    Page<GoodDiffCodeVo> queryGoodDiffCode(Page<GoodDiffCodeRequestDto> page, GoodDiffCodeRequestDto GoodDiffCodeRequestDto);

    DataTopVo getGoodDiffCodeTop();

    AllCluesEntity createGoodsCodeEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);
}
