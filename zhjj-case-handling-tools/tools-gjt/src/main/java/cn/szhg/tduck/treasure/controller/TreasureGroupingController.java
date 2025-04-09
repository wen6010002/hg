package cn.szhg.tduck.treasure.controller;

import cn.szhg.tduck.common.constant.CommonConstants;
import cn.szhg.tduck.common.util.PageUtils;
import cn.szhg.tduck.common.util.QueryWrapperUtils;
import cn.szhg.tduck.common.util.Result;
import cn.szhg.tduck.common.util.SecurityUtils;
import cn.szhg.tduck.common.validator.group.AddGroup;
import cn.szhg.tduck.framework.oplog.annotation.Log;
import cn.szhg.tduck.framework.oplog.enums.BusinessType;
import cn.szhg.tduck.treasure.entity.TreasureGroupingEntity;
import cn.szhg.tduck.treasure.service.TreasureGroupingService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * 数据宝典-分组
 *
 * @author tduck
 * @since 2023-10-18 15:20:49
 */
@Tag(name = "关纪通-分组管理模块")
@RequiredArgsConstructor
@RestController
@RequestMapping("/treasure/grouping")
public class TreasureGroupingController {

    private final TreasureGroupingService treasureGroupingService;

    /**
     * 查询数据宝典-分组列表
     */
    @Operation(summary = "分页查询数据宝典-分组列表")
    @GetMapping("/page")
    public Result<?> queryPage(Page<TreasureGroupingEntity> page, TreasureGroupingEntity treasureGrouping) {
        PageUtils.setPageOrderByParams(page, treasureGrouping.getParams());
        treasureGrouping.setDelFlag(CommonConstants.FLAG_NO).setCreateBy(SecurityUtils.getUserId());
        return Result.success(treasureGroupingService.pageSelectGrouping(page, treasureGrouping));
    }

    /**
     * 获取数据宝典-分组详细信息
     *
     * @param id 主键
     */
    @Operation(summary = "获取数据宝典-分组详细信息")
    @GetMapping(value = "/{id}")
    public Result<TreasureGroupingEntity> getInfo(@PathVariable("id") String id) {
        return Result.success(treasureGroupingService.getById(id));
    }

    /**
     * 新增数据宝典-分组
     */
    @Operation(summary = "新增数据宝典-分组")
    @Log(title = "数据宝典-分组管理", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    public Result<Boolean> add(@Validated(AddGroup.class) @RequestBody TreasureGroupingEntity treasureGrouping) {
        return Result.success(treasureGroupingService.save(treasureGrouping));
    }

    /**
     * 修改数据宝典-分组
     */
    @Operation(summary = "修改数据宝典-分组")
    @Log(title = "数据宝典-分组管理", businessType = BusinessType.UPDATE)
    @PostMapping("/update")
    public Result<Boolean> update(@RequestBody TreasureGroupingEntity treasureGrouping) {
        return Result.success(treasureGroupingService.updateById(treasureGrouping));
    }

    /**
     * 删除数据宝典-分组
     *
     * @param ids 主键串
     */
    @Operation(summary = "删除数据宝典-分组")
    @Log(title = "数据宝典-分组管理", businessType = BusinessType.DELETE)
    @GetMapping("/delete/{ids}")
    public Result<Boolean> delete(@PathVariable("ids") List<String> ids) {
        return Result.success(treasureGroupingService.removeByIds(ids));
    }


    /**
     * 获取数据宝典-分组字典选择框列表
     */
    @Operation(summary = "获取字典选择框列表")
    @GetMapping("/option")
    public Result<?> optionSelect() {
        TreasureGroupingEntity treasureGrouping = new TreasureGroupingEntity();
        treasureGrouping.setDelFlag(CommonConstants.FLAG_NO).setCreateBy(SecurityUtils.getUserId());
        return Result.success(treasureGroupingService.list(QueryWrapperUtils.toSimpleQuery(treasureGrouping)));
    }
}
