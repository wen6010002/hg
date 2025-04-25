package cn.szhg.smartbrain.modeling.controller.check;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.check.GoodsShiftRequestDto;
import cn.szhg.smartbrain.modeling.service.GoodsShiftService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.GoodsShiftVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
public class GoodsShiftController {

    @Autowired
    private GoodsShiftService GoodsShiftService;


    /**
     * 结关放行列表页
     * @return
     */
    @PostMapping ("/queryGoodsShift")
    public ResponseEntity<Page<GoodsShiftVo>> queryGoodsShift(Page<GoodsShiftRequestDto> page, @Validated @RequestBody GoodsShiftRequestDto GoodsShiftRequestDto) {
        return ResponseEntity.ok(GoodsShiftService.queryGoodsShift(page,GoodsShiftRequestDto));
    }


    /**
     * 结关放行顶部数量统计
     * @return
     */
    @GetMapping ("/getGoodsShiftTop")
    public ResponseEntity<DataTopVo> getGoodsShiftTop() {
        return ResponseEntity.ok(GoodsShiftService.getGoodsShiftTop());
    }
}
