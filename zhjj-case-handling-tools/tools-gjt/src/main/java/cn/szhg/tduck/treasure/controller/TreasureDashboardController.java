package cn.szhg.tduck.treasure.controller;


import cn.szhg.tduck.treasure.service.TreasureGroupingService;
import cn.szhg.tduck.treasure.service.TreasureObjectService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/**
 * 数据宝典-面板
 *
 * @author tduck
 * @since 2023-10-18 15:20:48
 */
@Tag(name = "关纪通-面板管理模块")
@RequiredArgsConstructor
@RestController
@RequestMapping("/treasure/dashboard")
public class TreasureDashboardController {

    private final TreasureGroupingService treasureGroupingService;
    private final TreasureObjectService treasureObjectService;


}
