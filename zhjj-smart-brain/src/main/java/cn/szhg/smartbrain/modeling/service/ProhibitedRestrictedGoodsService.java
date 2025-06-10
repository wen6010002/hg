package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.politics.ProhibitedRestrictedGoodsRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.politics.ProhibitedRestrictedGoodsVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface ProhibitedRestrictedGoodsService {

    Page<ProhibitedRestrictedGoodsVo> queryProhibitedRestrictedGoods(Page<ProhibitedRestrictedGoodsRequestDto> page, ProhibitedRestrictedGoodsRequestDto ProhibitedRestrictedGoodsRequestDto);

    DataTopVo getProhibitedRestrictedGoodsTop();

    AllCluesEntity createProhibGoodsEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    CheckDetailResponseVo queryProhibitedRestrictedGoodsDetail(CheckDetailRequestDto checkDetailRequestDto);
}
