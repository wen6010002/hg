package cn.szhg.tduck.treasure.controller.mange;


import cn.szhg.tduck.common.util.QueryWrapperUtils;
import cn.szhg.tduck.common.util.Result;
import cn.szhg.tduck.common.validator.group.AddGroup;
import cn.szhg.tduck.framework.excel.util.ExcelUtils;
import cn.szhg.tduck.framework.oplog.annotation.Log;
import cn.szhg.tduck.framework.oplog.enums.BusinessType;
import cn.szhg.tduck.treasure.entity.manage.TreasureRuleFilterEntity;
import cn.szhg.tduck.treasure.entity.TreasureRuleGroupEntity;
import cn.szhg.tduck.treasure.service.rule.TreasureRuleGroupService;
import cn.szhg.tduck.treasure.vo.RuleFilterVO;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 关纪通-过滤规则组管理
 *
 * @author tduck
 * @since 2024-03-29 14:25:52
 */
@Tag(name = "关纪通-过滤规则组管理模块")
@RequiredArgsConstructor
@RestController
@RequestMapping("/treasure/rule/filter_group")
public class TreasureRuleFilterGroupController {

    private final TreasureRuleGroupService treasureRuleGroupService;


    /**
     * 查询关纪通 -过滤规则组列表
     * @param page 分页参数
     * @param treasureRuleGroupEntity 查询参数
     * @return  Result
     */

    @Operation(summary = "分页查询")
    @GetMapping("/page")
    public Result<?> queryPage(Page<TreasureRuleGroupEntity> page, TreasureRuleGroupEntity treasureRuleGroupEntity) {
        QueryWrapper<TreasureRuleGroupEntity> wrapper = QueryWrapperUtils.toSimpleQuery(treasureRuleGroupEntity);
        //获取过滤规则组的分页
        return Result.success(treasureRuleGroupService.page(page, wrapper));
    }

    /**
     * 导出关纪通-过滤规则组管理列表
     */
    @Operation(summary = "导出关纪通-过滤规则组管理列表")
    @Log(title = "关纪通-过滤规则管理", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public void export(TreasureRuleGroupEntity treasureRuleGroupEntity) {
        List<TreasureRuleGroupEntity> list = treasureRuleGroupService.list(QueryWrapperUtils.toSimpleQuery(treasureRuleGroupEntity));
        ExcelUtils.exportExcel(list, "关纪通-过滤规则管理数据", TreasureRuleGroupEntity.class);
    }


    /**
     * 获取关纪通-过滤规则组管理详细信息
     *
     * @param id 主键
     */
    @Operation(summary = "获取关纪通-过滤规则组管理详细信息")
    @GetMapping(value = "/{id}")
    public Result<RuleFilterVO> getInfo(@PathVariable("id") String id) {
        return Result.success(treasureRuleGroupService.getByMyself(id));
    }


    /**
     * 新增关纪通-过滤规则组管理
     */
    @Operation(summary = "新增关纪通-过滤规则组管理")
    @Log(title = "关纪通-过滤规则组管理", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    public Result<Boolean> add(@Validated(AddGroup.class) @RequestBody RuleFilterVO ruleFilterVO) {
        // 利用数据库的唯一索引解决重复
        return Result.success(treasureRuleGroupService.saveByMyself(ruleFilterVO));
    }

    /**
     * 修改关纪通-过滤规则组管理 todo 改成文字匹配而不是sql屏蔽
     */
    @Operation(summary = "修改关纪通-过滤规则组管理")
    @Log(title = "关纪通-过滤规则组管理", businessType = BusinessType.UPDATE)
    @PostMapping("/update")
    public Result<Boolean> update(@RequestBody RuleFilterVO ruleFilterVO) {
        return Result.success(treasureRuleGroupService.updateByMyself(ruleFilterVO));
    }



    /**
     * 删除关纪通-过滤规则管理
     *
     * @param ids 主键串
     */
    @Operation(summary = "删除关纪通-过滤规则管理")
    @Log(title = "关纪通-过滤规则管理", businessType = BusinessType.DELETE)
    @GetMapping("/delete/{ids}")
    public Result<Boolean> delete(@PathVariable("ids") List<String> ids) {
        return Result.success(treasureRuleGroupService.removeByMyself(ids));
    }

    /**
     * 根据groupId获取filter
     * @param groupId
     * @return
     */
    @Operation(summary = "根据groupid获取filter")
    @GetMapping("/getFilter/{groupId}")
    public Result<List<TreasureRuleFilterEntity>> getFilter(@PathVariable("groupId") String groupId) {
        return Result.success(treasureRuleGroupService.getFilter(groupId));
    }








}
