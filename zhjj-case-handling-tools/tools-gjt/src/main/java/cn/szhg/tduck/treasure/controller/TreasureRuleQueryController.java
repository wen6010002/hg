package cn.szhg.tduck.treasure.controller;

import cn.hutool.core.collection.CollUtil;
import cn.szhg.tduck.common.util.PageUtils;
import cn.szhg.tduck.common.util.QueryWrapperUtils;
import cn.szhg.tduck.common.util.Result;
import cn.szhg.tduck.common.util.SecurityUtils;
import cn.szhg.tduck.framework.oplog.annotation.Log;
import cn.szhg.tduck.framework.oplog.enums.BusinessType;
import cn.szhg.tduck.treasure.entity.TreasureRuleQueryEntity;
import cn.szhg.tduck.treasure.service.TreasureRuleQueryService;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * 数据宝典-查询规则管理
 *
 * @author tduck
 * @since 2023-12-05 09:30:38
 */
@Tag(name = "关纪通-查询规则管理模块")
@RequiredArgsConstructor
@RestController
@RequestMapping("/treasure/rule/query")
public class TreasureRuleQueryController {

    private final TreasureRuleQueryService treasureRuleQueryService;

    /**
     * 查询数据宝典-查询条件列表
     */
    @Operation(summary = "分页查询")
    @GetMapping("/page")
    public Result<?> queryPage(Page<TreasureRuleQueryEntity> page, TreasureRuleQueryEntity treasureRuleQuery) {
        PageUtils.setPageOrderByParams(page, treasureRuleQuery.getParams());
        return Result.success(treasureRuleQueryService.page(page, QueryWrapperUtils.toSimpleQuery(treasureRuleQuery)));
    }

    /**
     * 查询数据宝典-查询条件列表
     */
    @Operation(summary = "查询条件列表")
    @GetMapping("/list")
    public Result<?> listMyCreate(TreasureRuleQueryEntity treasureRuleQuery) {
        return Result.success(treasureRuleQueryService.list(QueryWrapperUtils.toSimpleQuery(treasureRuleQuery)));
    }

    /**
     * 获取数据宝典-查询条件详细信息
     *
     * @param id 主键
     */
    @Operation(summary = "获取详细信息")
    @GetMapping(value = "/{id}")
    public Result<TreasureRuleQueryEntity> getInfo(@PathVariable("id") String id) {
        return Result.success(treasureRuleQueryService.getById(id));
    }

    /**
     * 新增数据宝典-查询条件
     */
    @Operation(summary = "新增")
    @Log(title = "数据宝典-查询条件管理", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    public Result<?> add(@RequestBody TreasureRuleQueryEntity treasureRuleQuery) {
        boolean result = treasureRuleQueryService.save(treasureRuleQuery);
        if (result) {
            return Result.success(treasureRuleQuery, "添加成功");
        }
        return Result.success(treasureRuleQuery, "添加失败");
    }

    /**
     * 修改数据宝典-查询条件
     */
    @Operation(summary = "修改")
    @Log(title = "数据宝典-查询条件管理", businessType = BusinessType.UPDATE)
    @PostMapping("/update")
    public Result<?> update(@RequestBody TreasureRuleQueryEntity treasureRuleQuery) {
        boolean result = treasureRuleQueryService.updateById(treasureRuleQuery);
        if (result) {
            return Result.success(treasureRuleQuery, "修改成功");
        }
        return Result.success(treasureRuleQuery, "修改失败");
    }

    /**
     * 删除数据宝典-查询条件
     *
     * @param ids 主键串
     */
    @Operation(summary = "删除")
    @Log(title = "数据宝典-查询条件管理", businessType = BusinessType.DELETE)
    @GetMapping("/delete/{ids}")
    public Result<Boolean> delete(@PathVariable("ids") List<String> ids) {
        return Result.success(treasureRuleQueryService.remove(Wrappers.<TreasureRuleQueryEntity>lambdaQuery()
                .in(CollUtil.isNotEmpty(ids), TreasureRuleQueryEntity::getId, ids)
                .eq(TreasureRuleQueryEntity::getCreateBy, SecurityUtils.getUserId())
        ));
    }
}
