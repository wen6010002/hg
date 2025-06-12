package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.check.ControlDeleteOrderRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.ControlDeleteOrderDetailVo;
import cn.szhg.smartbrain.modeling.vo.check.ControlDeleteOrderVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface ControlDeleteOrderService {

    Page<ControlDeleteOrderVo> queryControlDeleteOrder(Page<ControlDeleteOrderRequestDto> page, ControlDeleteOrderRequestDto controlDeleteOrderRequestDto);

    DataTopVo getControlDeleteOrderTop();

    AllCluesEntity createConDelEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    ControlDeleteOrderDetailVo queryControlDeleteOrderDetail(CheckDetailRequestDto checkDetailRequestDto);

}
