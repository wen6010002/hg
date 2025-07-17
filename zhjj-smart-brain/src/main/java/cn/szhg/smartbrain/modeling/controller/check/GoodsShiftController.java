package cn.szhg.smartbrain.modeling.controller.check;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.check.GoodsShiftRequestDto;
import cn.szhg.smartbrain.modeling.service.GoodsShiftService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.GoodsShiftVo;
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
public class GoodsShiftController {


    private final GoodsShiftService goodsShiftService;


    /**
     * 通关漂移列表页
     * @return  通关漂移模型回参
     */
    @PostMapping ("/queryGoodsShift")
    public ResponseEntity<Page<GoodsShiftVo>> queryGoodsShift(Page<GoodsShiftRequestDto> page, @Validated @RequestBody GoodsShiftRequestDto GoodsShiftRequestDto) {
        return ResponseEntity.ok(goodsShiftService.queryGoodsShift(page,GoodsShiftRequestDto));
    }


    /**
     * 通关漂移顶部数量统计
     * @return 模型顶部数量统计
     */
    @GetMapping ("/getGoodsShiftTop")
    public ResponseEntity<DataTopVo> getGoodsShiftTop() {
        return ResponseEntity.ok(goodsShiftService.getGoodsShiftTop());
    }
}
