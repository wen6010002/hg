package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.inspect.DisclosureWorkRequestDto;
import cn.szhg.smartbrain.modeling.dto.travel.detail.TravelDetailRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.inspect.DisclosureWorkVo;
import cn.szhg.smartbrain.modeling.vo.inspect.detail.DisclosureWorkDetailVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;

public interface DisclosureWorkService {

    Page<DisclosureWorkVo> queryDisclosureWork(Page<DisclosureWorkRequestDto> page, DisclosureWorkRequestDto DisclosureWorkRequestDto);

    DataTopVo getDisclosureWorkTop();

    AllCluesEntity createDisclosureEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    DisclosureWorkDetailVo queryDisclosureWorkDetail(TravelDetailRequestDto travelDetailRequestDto);

}
