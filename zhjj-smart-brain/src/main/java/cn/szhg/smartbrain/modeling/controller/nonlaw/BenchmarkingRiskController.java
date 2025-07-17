package cn.szhg.smartbrain.modeling.controller.nonlaw;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.nonlaw.BenchmarkingRiskRequestDto;
import cn.szhg.smartbrain.modeling.service.BenchmarkingRiskService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.nonlaw.BenchmarkingRiskVo;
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
public class BenchmarkingRiskController {


    private final BenchmarkingRiskService benchmarkingRiskService;


    /**
     * 围标风险列表页
     * @return 围标风险模型回参
     */
    @PostMapping ("/queryBenchmarkingRisk")
    public ResponseEntity<Page<BenchmarkingRiskVo>> queryBenchmarkingRisk(Page<BenchmarkingRiskRequestDto> page, @Validated @RequestBody BenchmarkingRiskRequestDto benchmarkingRiskRequestDto) {
        return ResponseEntity.ok(benchmarkingRiskService.queryBenchmarkingRisk(page,benchmarkingRiskRequestDto));
    }


    /**
     * 围标风险顶部数量统计
     * @return 模型顶部数量统计
     */
    @GetMapping ("/getBenchmarkingRiskTop")
    public ResponseEntity<DataTopVo> getBenchmarkingRiskTop() {
        return ResponseEntity.ok(benchmarkingRiskService.getBenchmarkingRiskTop());
    }
}
