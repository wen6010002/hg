package cn.szhg.smartbrain.modeling.service;

import cn.szhg.smartbrain.modeling.dto.check.TravelDrivewayRequestDto;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.TravelDrivewayVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;


public interface TravelDrivewayService {
    Page<TravelDrivewayVo> queryTravelDriveway(Page<TravelDrivewayRequestDto> page, TravelDrivewayRequestDto TravelDrivewayRequestDto);


    DataTopVo getTravelDrivewayTop();

}
