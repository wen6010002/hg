package cn.szhg.smartbrain.modeling.service;

import cn.szhg.smartbrain.modeling.dto.travel.GoodsHandleRequestDto;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.travel.GoodsHandleVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;


public interface GoodsHandleService {
    Page<GoodsHandleVo> queryGoodsHandle(Page<GoodsHandleRequestDto> page, GoodsHandleRequestDto GoodsHandleRequestDto);


    DataTopVo getGoodsHandleTop();

}
