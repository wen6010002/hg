package cn.szhg.tduck.treasure.controller.mange;

import cn.szhg.tduck.common.util.PageUtils;
import cn.szhg.tduck.common.util.QueryWrapperUtils;
import cn.szhg.tduck.common.util.Result;
import cn.szhg.tduck.common.validator.group.AddGroup;
import cn.szhg.tduck.framework.excel.util.ExcelUtils;
import cn.szhg.tduck.framework.oplog.annotation.Log;
import cn.szhg.tduck.framework.oplog.enums.BusinessType;
import cn.szhg.tduck.treasure.entity.manage.TreasureRelationEntity;
import cn.szhg.tduck.treasure.service.mange.TreasureRelationService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * 数据宝典-人员关系
 *
 * @author tduck
 * @since 2024-02-05 14:18:58
 */
@Tag(name = "关纪通-人员关系管理模块")
@RequiredArgsConstructor
@RestController
@RequestMapping("/treasure/relation")
public class TreasureRelationController {

    private final TreasureRelationService treasureRelationService;

    /**
     * 查询人员关系列表
     */
    @Operation(summary = "分页查询")
    @GetMapping("/page")
    public Result<?> queryPage(Page<TreasureRelationEntity> page, TreasureRelationEntity treasureRelation) {
        PageUtils.setPageOrderByParams(page, treasureRelation.getParams());
        return Result.success(treasureRelationService.page(page, QueryWrapperUtils.toSimpleQuery(treasureRelation)));
    }

    /**
     * 导出人员关系列表
     */
    @Operation(summary = "导出")
    @Log(title = "数据宝典-人员关系", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public void export(TreasureRelationEntity treasureRelation) {
        List<TreasureRelationEntity> list = treasureRelationService.list(QueryWrapperUtils.toSimpleQuery(treasureRelation));
        ExcelUtils.exportExcel(list, "人员关系数据", TreasureRelationEntity.class);
    }

    /**
     * 获取人员关系详细信息
     *
     * @param id 主键
     */
    @Operation(summary = "获取详细信息")
    @GetMapping(value = "/{id}")
    public Result<TreasureRelationEntity> getInfo(@PathVariable("id") String id) {
        return Result.success(treasureRelationService.getById(id));
    }

    /**
     * 新增人员关系
     */
    @Operation(summary = "新增")
    @Log(title = "数据宝典-人员关系", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    public Result<Boolean> add(@Validated(AddGroup.class) @RequestBody TreasureRelationEntity treasureRelation) {
        return Result.success(treasureRelationService.saveTreasureRelationEntity(treasureRelation));
    }

    /**
     * 修改人员关系
     */
    @Operation(summary = "修改")
    @Log(title = "数据宝典-人员关系", businessType = BusinessType.UPDATE)
    @PostMapping("/update")
    public Result<Boolean> update(@RequestBody TreasureRelationEntity treasureRelation) {
        return Result.success(treasureRelationService.updateById(treasureRelation));
    }

    /**
     * 删除人员关系
     *
     * @param ids 主键串
     */
    @Operation(summary = "删除")
    @Log(title = "数据宝典-人员关系", businessType = BusinessType.DELETE)
    @GetMapping("/delete/{ids}")
    public Result<Boolean> delete(@PathVariable("ids") List<String> ids) {
        return Result.success(treasureRelationService.removeByIds(ids));
    }
}
