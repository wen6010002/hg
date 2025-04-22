package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.check.ControlDeleteOrderRequestDto;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.ControlDeleteOrderVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

public interface ControlDeleteOrderService {

    Page<ControlDeleteOrderVo> queryControlDeleteOrder(Page<ControlDeleteOrderRequestDto> page, ControlDeleteOrderRequestDto controlDeleteOrderRequestDto);

    DataTopVo getControlDeleteOrderTop();

}
