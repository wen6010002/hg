package cn.szhg.tduck.treasure.controller;

import cn.szhg.tduck.common.constant.CommonConstants;
import cn.szhg.tduck.common.util.PageUtils;
import cn.szhg.tduck.common.util.QueryWrapperUtils;
import cn.szhg.tduck.common.util.Result;
import cn.szhg.tduck.common.util.SecurityUtils;
import cn.szhg.tduck.common.validator.group.AddGroup;
import cn.szhg.tduck.framework.oplog.annotation.Log;
import cn.szhg.tduck.framework.oplog.enums.BusinessType;
import cn.szhg.tduck.treasure.entity.manage.TreasureRuleTransformEntity;
import cn.szhg.tduck.treasure.service.TreasureRuleTransformService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * 关纪通-转换规则
 *
 * @author tduck
 * @since 2024-01-02 15:18:39
 */
@Tag(name = "关纪通-转换规则管理模块")
@RequiredArgsConstructor
@RestController
@RequestMapping("/treasure/rule/transform")
public class TreasureRuleTransformController {

    private final TreasureRuleTransformService treasureRuleTransformService;

    /**
     * 查询转换规则列表
     */
    @Operation(summary = "分页查询")
    @GetMapping("/page")
    public Result<?> queryPage(Page<TreasureRuleTransformEntity> page, TreasureRuleTransformEntity treasureTransform) {
        PageUtils.setPageOrderByParams(page, treasureTransform.getParams());
        treasureTransform.setDelFlag(CommonConstants.FLAG_NO).setCreateBy(SecurityUtils.getUserId());
        return Result.success(treasureRuleTransformService.page(page, QueryWrapperUtils.toSimpleQuery(treasureTransform)));
    }

    /**
     * 查询转换规则列表
     */
    @Operation(summary = "分页查询")
    @GetMapping("/list")
    public Result<?> listQuery(TreasureRuleTransformEntity treasureTransform) {
        return Result.success(treasureRuleTransformService.list());
    }

    /**
     * 获取转换规则详细信息
     *
     * @param id 主键
     */
    @Operation(summary = "获取详细信息")
    @GetMapping(value = "/{id}")
    public Result<TreasureRuleTransformEntity> getInfo(@PathVariable("id") String id) {
        return Result.success(treasureRuleTransformService.getById(id));
    }

    /**
     * 新增转换规则
     */
    @Operation(summary = "新增")
    @Log(title = "数据宝典-转换规则管理", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    public Result<Boolean> add(@Validated(AddGroup.class) @RequestBody TreasureRuleTransformEntity treasureTransform) {
        return Result.success(treasureRuleTransformService.save(treasureTransform));
    }

    /**
     * 修改转换规则
     */
    @Operation(summary = "修改")
    @Log(title = "数据宝典-转换规则管理", businessType = BusinessType.UPDATE)
    @PostMapping("/update")
    public Result<Boolean> update(@RequestBody TreasureRuleTransformEntity treasureTransform) {
        return Result.success(treasureRuleTransformService.updateById(treasureTransform));
    }

    /**
     * 删除转换规则
     *
     * @param ids 主键串
     */
    @Operation(summary = "删除")
    @Log(title = "数据宝典-转换规则管理", businessType = BusinessType.DELETE)
    @GetMapping("/delete/{ids}")
    public Result<Boolean> delete(@PathVariable("ids") List<String> ids) {
        return Result.success(treasureRuleTransformService.removeByIds(ids));
    }
}
