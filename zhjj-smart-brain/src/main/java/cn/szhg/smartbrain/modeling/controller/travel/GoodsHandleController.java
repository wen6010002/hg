package cn.szhg.smartbrain.modeling.controller.travel;


import cn.szhg.api.customsbusiness.dto.travel.TravelDetailRequestDto;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.travel.GoodsHandleRequestDto;
import cn.szhg.smartbrain.modeling.entity.travel.GoodsHandleDetailEntity;
import cn.szhg.smartbrain.modeling.service.GoodsHandleService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.travel.GoodsHandleVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
@RequiredArgsConstructor
public class GoodsHandleController {


    private final GoodsHandleService goodsHandleService;


    /**
     * 物品处置列表页
     * @return 物品处置模型回参
     */
    @PostMapping ("/queryGoodsHandle")
    public ResponseEntity<Page<GoodsHandleVo>> queryGoodsHandle(Page<GoodsHandleRequestDto> page, @Validated @RequestBody GoodsHandleRequestDto GoodsHandleRequestDto) {
        return ResponseEntity.ok(goodsHandleService.queryGoodsHandle(page,GoodsHandleRequestDto));
    }


    /**
     * 物品处置顶部数量统计
     * @return 模型顶部数量统计
     */
    @GetMapping ("/getGoodsHandleTop")
    public ResponseEntity<DataTopVo> getGoodsHandleTop() {
        return ResponseEntity.ok(goodsHandleService.getGoodsHandleTop());
    }

    /**
     * 物品处置详情页
     * @return  物品处置模型实体
     */
    @PostMapping ("/queryGoodsHandleDetail")
    public ResponseEntity<List<GoodsHandleDetailEntity>> queryGoodsHandleDetail(@Validated @RequestBody TravelDetailRequestDto travelDetailRequestDto) {
        return ResponseEntity.ok(goodsHandleService.queryGoodsHandleDetail(travelDetailRequestDto));
    }
}
