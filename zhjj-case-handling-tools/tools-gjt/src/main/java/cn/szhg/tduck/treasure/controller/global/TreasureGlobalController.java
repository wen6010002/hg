package cn.szhg.tduck.treasure.controller.global;


import cn.szhg.tduck.common.constant.CacheConstants;
import cn.szhg.tduck.common.util.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;




/**
 * 全局配置
 *
 * @author lichong
 * @since 2025
 */
@Tag(name = "全局配置")
@RequiredArgsConstructor
@RestController
@RequestMapping("/global")
public class TreasureGlobalController {

    private final CaffeineUtils caffeineUtils;

    /**
     * 设置过滤条件全局生效
     */
    @Operation(summary = "分页查询-自定义查询银行流水交易信息列表")
    @PostMapping("/globalConditions")
    public Result<?> pageQueryCustom(@RequestParam("globalShield") Boolean globalShield,@RequestParam("caseId") String caseId) {
        // 设置全局规则生效
        caffeineUtils.put(CacheConstants.GLOBAL_CONDITIONS_FLAG + caseId, globalShield);
        return Result.success(Boolean.TRUE);
    }



}
