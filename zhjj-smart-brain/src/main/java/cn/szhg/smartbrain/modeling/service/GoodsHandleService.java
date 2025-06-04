package cn.szhg.smartbrain.modeling.service;

import cn.szhg.smartbrain.modeling.dto.travel.GoodsHandleRequestDto;
import cn.szhg.smartbrain.modeling.dto.travel.detail.TravelDetailRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.travel.GoodsHandleDetailEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.travel.GoodsHandleVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;


public interface GoodsHandleService {
    Page<GoodsHandleVo> queryGoodsHandle(Page<GoodsHandleRequestDto> page, GoodsHandleRequestDto GoodsHandleRequestDto);


    DataTopVo getGoodsHandleTop();

    AllCluesEntity createGoodsHandleEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    GoodsHandleDetailEntity queryGoodsHandleDetail(TravelDetailRequestDto travelDetailRequestDto);

}
