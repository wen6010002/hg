package cn.szhg.smartbrain.modeling.controller.nonlaw;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.nonlaw.PriceDeviationRiskRequestDto;
import cn.szhg.smartbrain.modeling.service.PriceDeviationRiskService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.nonlaw.PriceDeviationRiskVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
public class PriceDeviationRiskController {

    @Autowired
    private PriceDeviationRiskService PriceDeviationRiskService;


    /**
     * 价格偏离风险列表页
     * @return
     */
    @PostMapping ("/queryPriceDeviationRisk")
    public ResponseEntity<Page<PriceDeviationRiskVo>> queryPriceDeviationRisk(Page<PriceDeviationRiskRequestDto> page, @Validated @RequestBody PriceDeviationRiskRequestDto PriceDeviationRiskRequestDto) {
        return ResponseEntity.ok(PriceDeviationRiskService.queryPriceDeviationRisk(page,PriceDeviationRiskRequestDto));
    }


    /**
     * 价格偏离风险顶部数量统计
     * @return
     */
    @GetMapping ("/getPriceDeviationRiskTop")
    public ResponseEntity<DataTopVo> getPriceDeviationRiskTop() {
        return ResponseEntity.ok(PriceDeviationRiskService.getPriceDeviationRiskTop());
    }
}
