package cn.szhg.smartbrain.modeling.controller.politics;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.politics.ProhibitedRestrictedGoodsRequestDto;
import cn.szhg.smartbrain.modeling.service.ProhibitedRestrictedGoodsService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.politics.ProhibitedRestrictedGoodsVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
public class ProhibitedRestrictedGoodsController {

    @Autowired
    private ProhibitedRestrictedGoodsService ProhibitedRestrictedGoodsService;


    /**
     * 出口管制商品监督列表页
     * @return
     */
    @PostMapping ("/queryProhibitedRestrictedGoods")
    public ResponseEntity<Page<ProhibitedRestrictedGoodsVo>> queryProhibitedRestrictedGoods(Page<ProhibitedRestrictedGoodsRequestDto> page, @Validated @RequestBody ProhibitedRestrictedGoodsRequestDto ProhibitedRestrictedGoodsRequestDto) {
        return ResponseEntity.ok(ProhibitedRestrictedGoodsService.queryProhibitedRestrictedGoods(page,ProhibitedRestrictedGoodsRequestDto));
    }


    /**
     *出口管制商品监督顶部数量统计
     * @return
     */
    @GetMapping ("/getProhibitedRestrictedGoodsTop")
    public ResponseEntity<DataTopVo> getProhibitedRestrictedGoodsTop() {
        return ResponseEntity.ok(ProhibitedRestrictedGoodsService.getProhibitedRestrictedGoodsTop());
    }
}
