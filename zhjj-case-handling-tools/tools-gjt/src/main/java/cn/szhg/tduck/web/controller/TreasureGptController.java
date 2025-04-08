package cn.szhg.tduck.web.controller;


import cn.szhg.tduck.common.util.Result;
import cn.szhg.tduck.treasure.entity.TreasureGptAnalysisDTO;
import cn.szhg.tduck.treasure.service.TreasureGptService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.security.PermitAll;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * TreasureGptController gpt分析流水数据
 *
 * @author WuChaoRun
 * @createTime 2025/2/24 14:34:43
 */
@Tag(name = "关纪通- gpt分析流水数据模块")
@RequiredArgsConstructor
@RestController
@RequestMapping("/treasure/gpt")
public class TreasureGptController {
    @Autowired
    private TreasureGptService treasureGptService;

    @Operation(summary = "gpt分析流水数据总结")
    @PostMapping("/analysis")
    @PermitAll
    public Result<String> generateLicense(/*@RequestBody @Validated TreasureGptAnalysisDTO param*/) {
        //String ans=treasureGptService.getResponse(param);
        return Result.success("success");
    }
}
