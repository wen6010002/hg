package cn.szhg.tduck.treasure.controller;


import cn.szhg.tduck.common.util.QueryWrapperUtils;
import cn.szhg.tduck.common.util.Result;
import cn.szhg.tduck.common.validator.group.AddGroup;
import cn.szhg.tduck.framework.oplog.annotation.Log;
import cn.szhg.tduck.framework.oplog.enums.BusinessType;
import cn.szhg.tduck.treasure.entity.TreasureConditionEntity;
import cn.szhg.tduck.treasure.service.TreasureConditionService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 关纪通-条件管理
 *
 *
 */
@Tag(name = "关纪通-条件管理模块")
@RequiredArgsConstructor
@RestController
@RequestMapping("/treasure/condition")
public class TreasureConditionController {

    private final TreasureConditionService treasureConditionService;


    /**
     * 查询关纪通 -条件列表
     * @param page
     * @param treasureConditionEntity
     * @return
     */

    @Operation(summary = "分页查询")
    @GetMapping("/page")
    public Result<?> queryPage(Page<TreasureConditionEntity> page, TreasureConditionEntity treasureConditionEntity) {
        QueryWrapper<TreasureConditionEntity> wrapper = QueryWrapperUtils.toSimpleQuery(treasureConditionEntity);
        //获取条件的分页
        return Result.success(treasureConditionService.page(page, wrapper));
    }

    /**
     * 查询关纪通列表 todo
     */
    @Operation(summary = "查询关纪通列表")
    @GetMapping("/list/{id}")
    public Result<?> list(@PathVariable("id") String id) {
//        List<TreasureConditionEntity> list = treasureConditionService.lambdaQuery().eq(TreasureConditionEntity::getGroupId, id).list();
//        //过滤掉状态为禁用的
//        list=list.stream().filter(item->item.getOptionStatus().equals("0")).sorted(Comparator.comparingInt(TreasureConditionEntity::getOptionSort)).collect(Collectors.toList());
//
        List<TreasureConditionEntity> list = treasureConditionService.lambdaQuery()
                .eq(TreasureConditionEntity::getGroupId, id)
                .eq(TreasureConditionEntity::getOptionStatus, "0") // 数据库层面过滤
                .orderByAsc(TreasureConditionEntity::getOptionSort) // 数据库层面排序
                .list();

        return Result.success(list);
    }
    /**
     * 获取关纪通-条件管理详细信息
     *
     * @param id 主键
     */
    @Operation(summary = "获取关纪通-条件管理详细信息")
    @GetMapping(value = "/{id}")
    public Result<TreasureConditionEntity> getInfo(@PathVariable("id") String id) {
        return Result.success(treasureConditionService.getById(id));
    }


    /**
     * 新增关纪通-条件管理
     */
    @Operation(summary = "新增关纪通-条件管理")
    @Log(title = "关纪通-条件管理", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    public Result<Boolean> add(@Validated(AddGroup.class) @RequestBody TreasureConditionEntity treasureCondition) {
        // 利用数据库的唯一索引解决重复
        return Result.success(treasureConditionService.save(treasureCondition));
    }
    /**
     * 修改关纪通-条件分组管理
     */
    @Operation(summary = "修改关纪通-条件管理")
    @Log(title = "关纪通-条件管理", businessType = BusinessType.UPDATE)
    @PostMapping("/update")
    public Result<Boolean> update(@RequestBody TreasureConditionEntity treasureCondition) {
        return Result.success(treasureConditionService.updateById(treasureCondition));
    }

    /**
     * 删除关纪通-条件管理
     *
     * @param ids 主键串
     */
    @Operation(summary = "删除关纪通-条件管理")
    @Log(title = "关纪通-条件管理", businessType = BusinessType.DELETE)
    @GetMapping("/delete/{ids}")
    public Result<?> delete(@PathVariable("ids") List<String> ids) {
        treasureConditionService.deleteByIds(ids);
        return Result.success();
    }









}
