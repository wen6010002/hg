package cn.szhg.smartbrain.modeling.controller.check;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;

import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.check.ControlDeleteOrderRequestDto;
import cn.szhg.smartbrain.modeling.service.ControlDeleteOrderService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.ControlDeleteOrderDetailVo;
import cn.szhg.smartbrain.modeling.vo.check.ControlDeleteOrderVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
@RequiredArgsConstructor
public class ControlDeleteOrderController {


    private final ControlDeleteOrderService controlDeleteOrderService;


    /**
     * 解控前删单列表页
     * @return 解控前删单模型回参
     */
    @PostMapping ("/queryControlDeleteOrder")
    public ResponseEntity<Page<ControlDeleteOrderVo>> queryControlDeleteOrder(Page<ControlDeleteOrderRequestDto> page, @Validated @RequestBody ControlDeleteOrderRequestDto ControlDeleteOrderRequestDto) {
        return ResponseEntity.ok(controlDeleteOrderService.queryControlDeleteOrder(page,ControlDeleteOrderRequestDto));
    }


    /**
     * 解控前删单顶部数量统计
     * @return 模型顶部数量统计
     */
    @GetMapping ("/getControlDeleteOrderTop")
    public ResponseEntity<DataTopVo> getControlDeleteOrderTop() {
        return ResponseEntity.ok(controlDeleteOrderService.getControlDeleteOrderTop());
    }

    /**
     * 解控删单详情页
     * @return 解控前删单回参
     */
    @PostMapping ("/queryControlDeleteOrderDetail")
    public ResponseEntity<ControlDeleteOrderDetailVo> queryControlDeleteOrderDetail(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(controlDeleteOrderService.queryControlDeleteOrderDetail(checkDetailRequestDto));
    }

}
