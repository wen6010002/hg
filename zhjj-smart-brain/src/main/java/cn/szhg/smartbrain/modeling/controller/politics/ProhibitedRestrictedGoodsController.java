package cn.szhg.smartbrain.modeling.controller.politics;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.politics.ProhibitedRestrictedGoodsRequestDto;
import cn.szhg.smartbrain.modeling.service.ProhibitedRestrictedGoodsService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.politics.ProhibitedRestrictedGoodsVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
public class ProhibitedRestrictedGoodsController {

    @Autowired
    private ProhibitedRestrictedGoodsService prohibitedRestrictedGoodsService;


    /**
     * 出口管制商品监督列表页
     * @return
     */
    @PostMapping ("/queryProhibitedRestrictedGoods")
    public ResponseEntity<Page<ProhibitedRestrictedGoodsVo>> queryProhibitedRestrictedGoods(Page<ProhibitedRestrictedGoodsRequestDto> page, @Validated @RequestBody ProhibitedRestrictedGoodsRequestDto ProhibitedRestrictedGoodsRequestDto) {
        return ResponseEntity.ok(prohibitedRestrictedGoodsService.queryProhibitedRestrictedGoods(page,ProhibitedRestrictedGoodsRequestDto));
    }


    /**
     *出口管制商品监督顶部数量统计
     * @return
     */
    @GetMapping ("/getProhibitedRestrictedGoodsTop")
    public ResponseEntity<DataTopVo> getProhibitedRestrictedGoodsTop() {
        return ResponseEntity.ok(prohibitedRestrictedGoodsService.getProhibitedRestrictedGoodsTop());
    }


    /**
     * 出口管制商品监督详情页
     * @return
     */
    @PostMapping ("/queryProhibitedRestrictedGoodsDetail")
    public ResponseEntity<CheckDetailResponseVo> queryProhibitedRestrictedGoodsDetail(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(prohibitedRestrictedGoodsService.queryProhibitedRestrictedGoodsDetail(checkDetailRequestDto));
    }
}
