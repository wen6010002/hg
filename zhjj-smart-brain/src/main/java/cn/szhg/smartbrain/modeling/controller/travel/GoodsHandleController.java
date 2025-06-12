package cn.szhg.smartbrain.modeling.controller.travel;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.travel.GoodsHandleRequestDto;
import cn.szhg.smartbrain.modeling.dto.travel.detail.TravelDetailRequestDto;
import cn.szhg.smartbrain.modeling.entity.travel.GoodsHandleDetailEntity;
import cn.szhg.smartbrain.modeling.service.GoodsHandleService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.travel.GoodsHandleVo;
import cn.szhg.smartbrain.modeling.vo.travel.detail.DrivewayFocusDetailVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
public class GoodsHandleController {

    @Autowired
    private GoodsHandleService goodsHandleService;


    /**
     * 物品处置列表页
     * @return
     */
    @PostMapping ("/queryGoodsHandle")
    public ResponseEntity<Page<GoodsHandleVo>> queryGoodsHandle(Page<GoodsHandleRequestDto> page, @Validated @RequestBody GoodsHandleRequestDto GoodsHandleRequestDto) {
        return ResponseEntity.ok(goodsHandleService.queryGoodsHandle(page,GoodsHandleRequestDto));
    }


    /**
     * 物品处置顶部数量统计
     * @return
     */
    @GetMapping ("/getGoodsHandleTop")
    public ResponseEntity<DataTopVo> getGoodsHandleTop() {
        return ResponseEntity.ok(goodsHandleService.getGoodsHandleTop());
    }

    /**
     * 物品处置详情页
     * @return
     */
    @PostMapping ("/queryGoodsHandleDetail")
    public ResponseEntity<GoodsHandleDetailEntity> queryGoodsHandleDetail(@Validated @RequestBody TravelDetailRequestDto travelDetailRequestDto) {
        return ResponseEntity.ok(goodsHandleService.queryGoodsHandleDetail(travelDetailRequestDto));
    }
}
