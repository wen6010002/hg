package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.vo.travel.TravelPassOutVo;
import cn.szhg.smartbrain.modeling.dto.travel.DrivewayFocusRequestDto;
import cn.szhg.api.customsbusiness.dto.travel.TravelDetailRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckStatisticsVo;
import cn.szhg.smartbrain.modeling.vo.travel.DrivewayFocusVo;
import cn.szhg.smartbrain.modeling.vo.travel.detail.DrivewayFocusDetailVo;
import cn.szhg.smartbrain.modeling.vo.travel.overview.TravelSplashedVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface DrivewayFocusService {

    Page<DrivewayFocusVo> queryDrivewayFocus(Page<DrivewayFocusRequestDto> page, DrivewayFocusRequestDto DrivewayFocusRequestDto);

    DataTopVo getDrivewayFocusTop();

    AllCluesEntity createDriveFocusEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    DrivewayFocusDetailVo queryDrivewayFocusDetail(TravelDetailRequestDto travelDetailRequestDto);

    TravelSplashedVo queryDrivewayFocusSplashed(TravelDetailRequestDto travelDetailRequestDto);

    List<TravelPassOutVo> queryDrivewayFocusPassOut(TravelDetailRequestDto travelDetailRequestDto);

    List<CheckStatisticsVo> queryTravelStatistics(TravelDetailRequestDto travelDetailRequestDto);
}
