package cn.szhg.smartbrain.modeling.controller.nonlaw;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.nonlaw.UnpackingRiskAnalysisRequestDto;
import cn.szhg.smartbrain.modeling.service.UnpackingRiskAnalysisService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.nonlaw.UnpackingRiskAnalysisVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
public class UnpackingRiskAnalysisController {

    @Autowired
    private UnpackingRiskAnalysisService unpackingRiskAnalysisService;


    /**
     * 价格偏离风险列表页
     * @return
     */
    @PostMapping ("/queryUnpackingRiskAnalysis")
    public ResponseEntity<Page<UnpackingRiskAnalysisVo>> queryUnpackingRiskAnalysis(Page<UnpackingRiskAnalysisRequestDto> page, @Validated @RequestBody UnpackingRiskAnalysisRequestDto UnpackingRiskAnalysisRequestDto) {
        return ResponseEntity.ok(unpackingRiskAnalysisService.queryUnpackingRiskAnalysis(page,UnpackingRiskAnalysisRequestDto));
    }


    /**
     * 价格偏离风险顶部数量统计
     * @return
     */
    @GetMapping ("/getUnpackingRiskAnalysisTop")
    public ResponseEntity<DataTopVo> getUnpackingRiskAnalysisTop() {
        return ResponseEntity.ok(unpackingRiskAnalysisService.getUnpackingRiskAnalysisTop());
    }
}
