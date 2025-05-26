package cn.szhg.smartbrain.modeling.service;

import cn.szhg.smartbrain.modeling.dto.travel.TravelHallRequestDto;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.travel.TravelHallVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;


public interface TravelHallService {
    Page<TravelHallVo> queryTravelHall(Page<TravelHallRequestDto> page, TravelHallRequestDto TravelHallRequestDto);


    DataTopVo getTravelHallTop();

}
