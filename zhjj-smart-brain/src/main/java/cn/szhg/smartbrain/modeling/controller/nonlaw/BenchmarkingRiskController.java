package cn.szhg.smartbrain.modeling.controller.nonlaw;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.nonlaw.BenchmarkingRiskRequestDto;
import cn.szhg.smartbrain.modeling.service.BenchmarkingRiskService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.nonlaw.BenchmarkingRiskVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
public class BenchmarkingRiskController {

    @Autowired
    private BenchmarkingRiskService BenchmarkingRiskService;


    /**
     * 围标风险列表页
     * @return
     */
    @PostMapping ("/queryBenchmarkingRisk")
    public ResponseEntity<Page<BenchmarkingRiskVo>> queryBenchmarkingRisk(Page<BenchmarkingRiskRequestDto> page, @Validated @RequestBody BenchmarkingRiskRequestDto BenchmarkingRiskRequestDto) {
        return ResponseEntity.ok(BenchmarkingRiskService.queryBenchmarkingRisk(page,BenchmarkingRiskRequestDto));
    }


    /**
     * 围标风险顶部数量统计
     * @return
     */
    @GetMapping ("/getBenchmarkingRiskTop")
    public ResponseEntity<DataTopVo> getBenchmarkingRiskTop() {
        return ResponseEntity.ok(BenchmarkingRiskService.getBenchmarkingRiskTop());
    }
}
