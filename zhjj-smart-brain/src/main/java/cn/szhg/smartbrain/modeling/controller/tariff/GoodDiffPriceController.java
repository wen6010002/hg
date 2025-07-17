package cn.szhg.smartbrain.modeling.controller.tariff;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.tariff.GoodDiffPriceRequestDto;
import cn.szhg.smartbrain.modeling.service.GoodDiffPriceService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.tariff.GoodDiffPriceVo;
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
public class GoodDiffPriceController {


    private final GoodDiffPriceService goodDiffPriceService;


    /**
     * 商品低报价列表页
     * @return 商品低报价模型出参
     */
    @PostMapping ("/queryGoodDiffPrice")
    public ResponseEntity<Page<GoodDiffPriceVo>> queryGoodDiffPrice(Page<GoodDiffPriceRequestDto> page, @Validated @RequestBody GoodDiffPriceRequestDto GoodDiffPriceRequestDto) {
        return ResponseEntity.ok(goodDiffPriceService.queryGoodDiffPrice(page,GoodDiffPriceRequestDto));
    }


    /**
     * 商品低报价顶部数量统计
     * @return  模型顶部数量统计
     */
    @GetMapping ("/getGoodDiffPriceTop")
    public ResponseEntity<DataTopVo> getGoodDiffPriceTop() {
        return ResponseEntity.ok(goodDiffPriceService.getGoodDiffPriceTop());
    }
}
