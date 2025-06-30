package cn.szhg.tduck.treasure.controller;


import cn.szhg.tduck.common.util.QueryWrapperUtils;
import cn.szhg.tduck.common.util.Result;
import cn.szhg.tduck.common.validator.group.AddGroup;
import cn.szhg.tduck.framework.excel.util.ExcelUtils;
import cn.szhg.tduck.framework.oplog.annotation.Log;
import cn.szhg.tduck.framework.oplog.enums.BusinessType;
import cn.szhg.tduck.treasure.entity.TreasureConditionEntity;
import cn.szhg.tduck.treasure.entity.TreasureConditionGroupEntity;
import cn.szhg.tduck.treasure.service.TreasureConditionGroupService;
import cn.szhg.tduck.treasure.service.TreasureConditionService;
import cn.szhg.tduck.treasure.vo.ConditionVO;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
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
 * 关纪通-条件分组管理
 *
 *
 */
@Tag(name = "关纪通-条件分组管理模块")
@RequiredArgsConstructor
@RestController
@RequestMapping("/treasure/condition/group")
public class TreasureConditionGroupController {

    private final TreasureConditionGroupService treasureConditionGroupService;
    private final TreasureConditionService treasureConditionService;


    /**
     * 查询关纪通 -条件分组列表
     * @param page
     * @param treasureConditionGroupEntity
     * @return
     */

    @Operation(summary = "分页查询")
    @GetMapping("/page")
    public Result<?> queryPage(Page<TreasureConditionGroupEntity> page, TreasureConditionGroupEntity treasureConditionGroupEntity) {
        QueryWrapper<TreasureConditionGroupEntity> wrapper = QueryWrapperUtils.toSimpleQuery(treasureConditionGroupEntity);
        //获取过滤规则组的分页
        return Result.success(treasureConditionGroupService.page(page, wrapper));
    }



    /**
     *查询关纪通列表
     */
    @Operation(summary = "查询关纪通列表")
    @GetMapping("/list")
    public Result<?> list(){
        List<TreasureConditionGroupEntity> list = treasureConditionGroupService.list(new LambdaQueryWrapper<TreasureConditionGroupEntity>()
                .eq(TreasureConditionGroupEntity::getStatus, "0")
                .orderByAsc(TreasureConditionGroupEntity::getDictSort));
        List<TreasureConditionEntity> list2 = treasureConditionService.lambdaQuery()
                .eq(TreasureConditionEntity::getOptionStatus, "0") // 数据库层面过滤
                .orderByAsc(TreasureConditionEntity::getOptionSort) // 数据库层面排序
                .list();
        // 根据 groupId 和TreasureConditionGroupEntity 的id 进行匹配 set Children
        list.forEach(group -> {
            List<TreasureConditionEntity> children = list2.stream()
                    .filter(condition -> condition.getGroupId().equals(group.getId()))
                    .sorted(Comparator.comparingInt(TreasureConditionEntity::getOptionSort))
                    .collect(Collectors.toList());
            group.setChildren(children);
        });
        return Result.success(list);
    }



    /**
     * 新增关纪通-条件分组管理
     */
    @Operation(summary = "新增关纪通-条件分组管理")
    @Log(title = "关纪通-条件分组管理", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    public Result<Boolean> add(@Validated(AddGroup.class) @RequestBody TreasureConditionGroupEntity treasureConditionGroup) {
        // 利用数据库的唯一索引解决重复
        return Result.success(treasureConditionGroupService.save(treasureConditionGroup));
    }

    /**
     * 修改关纪通-条件分组管理
     */
    @Operation(summary = "修改关纪通-条件分组管理")
    @Log(title = "关纪通-条件分组管理", businessType = BusinessType.UPDATE)
    @PostMapping("/update")
    public Result<Boolean> update(@RequestBody TreasureConditionGroupEntity treasureConditionGroup) {
        return Result.success(treasureConditionGroupService.updateById(treasureConditionGroup));
    }



    /**
     * 删除关纪通-条件分组管理
     *
     * @param ids 主键串
     */
    @Operation(summary = "删除关纪通-条件分组管理")
    @Log(title = "关纪通-条件分组管理", businessType = BusinessType.DELETE)
    @GetMapping("/delete/{ids}")
    public Result<?> delete(@PathVariable("ids") List<String> ids) {
        treasureConditionGroupService.removeByMyself(ids);
        return Result.success();
    }

    /**
     * 获取关纪通-条件分组管理详细信息
     *
     * @param id 主键
     */
    @Operation(summary = "获取关纪通-条件分组管理详细信息")
    @GetMapping(value = "/{id}")
    public Result<TreasureConditionGroupEntity> getInfo(@PathVariable("id") String id) {
        return Result.success(treasureConditionGroupService.getById(id));
    }
    /**
     * 根据groupId获取condition
     * @param groupId
     * @return
     */
    @Operation(summary = "根据groupid获取condition")
    @GetMapping("/getCondition/{groupId}")
    public Result<List<TreasureConditionEntity>> getCondition(@PathVariable("groupId") String groupId) {
        return Result.success(treasureConditionGroupService.getCondition(groupId));
    }



    /**
     * 导出关纪通-条件分组管理列表
     */
    @Operation(summary = "导出关纪通-条件分组管理列表")
    @Log(title = "关纪通-条件分组管理", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public void export(TreasureConditionGroupEntity treasureConditionGroupEntity) {
        List<TreasureConditionGroupEntity> list = treasureConditionGroupService.list(QueryWrapperUtils.toSimpleQuery(treasureConditionGroupEntity));
        ExcelUtils.exportExcel(list, "关纪通-条件分组管理数据", TreasureConditionGroupEntity.class);
    }

    /**
     * 获取group以及对应的condition
     */
    @Operation(summary = "获取group以及对应的condition")
    @GetMapping("/getGroup")
    public Result<List<ConditionVO>> getGroup() {
        return Result.success(treasureConditionGroupService.getGroup());
    }











}
