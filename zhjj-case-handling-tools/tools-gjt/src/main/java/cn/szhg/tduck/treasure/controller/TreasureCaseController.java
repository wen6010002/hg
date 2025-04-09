package cn.szhg.tduck.treasure.controller;

import cn.szhg.tduck.common.util.PageUtils;
import cn.szhg.tduck.common.util.QueryWrapperUtils;
import cn.szhg.tduck.common.util.Result;
import cn.szhg.tduck.common.util.SecurityUtils;
import cn.szhg.tduck.common.validator.group.AddGroup;
import cn.szhg.tduck.framework.oplog.annotation.Log;
import cn.szhg.tduck.framework.oplog.enums.BusinessType;
import cn.szhg.tduck.treasure.entity.TreasureCaseEntity;
import cn.szhg.tduck.treasure.service.TreasureCaseService;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * 数据宝典-专案
 *
 * @author tduck
 * @since 2023-10-18 15:20:48
 */
@Tag(name = "关纪通-专案管理模块")
@RequiredArgsConstructor
@RestController
@RequestMapping("/treasure/case")
public class TreasureCaseController {

    private final TreasureCaseService treasureCaseService;

    /**
     * 查询数据宝典-专案列表
     */
    @Operation(summary = "分页查询")
    @GetMapping("/page")
    public Result<?> queryPage(Page<TreasureCaseEntity> page, TreasureCaseEntity treasureCase) {
        PageUtils.setPageOrderByParams(page, treasureCase.getParams());
        treasureCase.setCreateBy(SecurityUtils.getUserId());
        return Result.success(treasureCaseService.page(page, QueryWrapperUtils.toSimpleQuery(treasureCase)));
    }

    /**
     * 获取数据宝典-专案详细信息
     *
     * @param id 主键
     */
    @Operation(summary = "获取数据宝典-专案详细信息")
    @GetMapping(value = "/{id}")
    public Result<TreasureCaseEntity> getInfo(@PathVariable("id") String id) {
        return Result.success(treasureCaseService.getById(id));
    }

    /**
     * 新增数据宝典-专案
     */
    @Operation(summary = "新增数据宝典-专案")
    @Log(title = "数据宝典-专案管理", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    public Result<Boolean> add(@Validated(AddGroup.class) @RequestBody TreasureCaseEntity treasureCase) {
        return Result.success(treasureCaseService.save(treasureCase));
    }

    /**
     * 修改数据宝典-专案
     */
    @Operation(summary = "修改数据宝典-专案")
    @Log(title = "数据宝典-专案管理", businessType = BusinessType.UPDATE)
    @PostMapping("/update")
    public Result<Boolean> update(@RequestBody TreasureCaseEntity treasureCase) {
        return Result.success(treasureCaseService.updateById(treasureCase));
    }

    /**
     * 删除数据宝典-专案
     *
     * @param ids 主键串
     */
    @Operation(summary = "删除数据宝典-专案")
    @Log(title = "数据宝典-专案管理", businessType = BusinessType.DELETE)
    @GetMapping("/delete/{ids}")
    public Result<Boolean> delete(@PathVariable("ids") List<String> ids) {
        return Result.success(treasureCaseService.removeByIds(ids));
    }

    /**
     * 获取数据宝典-专案字典选择框列表
     */
    @Operation(summary = "获取字典选择框列表")
    @GetMapping("/option")
    public Result<?> optionSelect() {
        return Result.success(treasureCaseService.list(Wrappers.<TreasureCaseEntity>lambdaQuery().eq(TreasureCaseEntity::getCreateBy, SecurityUtils.getUserId())));
    }
}
