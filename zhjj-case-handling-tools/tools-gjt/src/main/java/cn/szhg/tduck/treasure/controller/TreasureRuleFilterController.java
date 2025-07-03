package cn.szhg.tduck.treasure.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.util.Result;
import cn.szhg.tduck.common.util.SecurityUtils;
import cn.szhg.tduck.framework.oplog.annotation.Log;
import cn.szhg.tduck.framework.oplog.enums.BusinessType;
import cn.szhg.tduck.treasure.entity.manage.TreasureRuleFilterEntity;
import cn.szhg.tduck.treasure.service.rule.TreasureRuleFilterService;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Iterator;
import java.util.List;


/**
 * 关纪通-过滤规则管理
 *
 * @author tduck
 * @since 2024-03-29 14:25:52
 */
@Tag(name = "关纪通-过滤规则管理模块")
@RequiredArgsConstructor
@RestController
@RequestMapping("/treasure/rule/filter")
public class TreasureRuleFilterController {

    private final TreasureRuleFilterService treasureRuleFilterService;



//    /**
//     * 查询关纪通-过滤规则管理列表
//     * */
//
//
//    @Operation(summary = "分页查询")
//    @GetMapping("/page")
//    public Result<?> queryPage(Page<TreasureRuleFilterEntity> page, TreasureRuleFilterEntity treasureRuleFilter) {
//    QueryWrapper<TreasureRuleFilterEntity> wrapper = QueryWrapperUtils.toSimpleQuery(treasureRuleFilter);
//
//
//        return Result.success(treasureRuleFilterService.page(page, wrapper));
//    }





//
//    /**
//     * 导出关纪通-过滤规则管理列表
//     */
//    @Operation(summary = "导出关纪通-过滤规则管理列表")
//    @Log(title = "关纪通-过滤规则管理", businessType = BusinessType.EXPORT)
//    @GetMapping("/export")
//    public void export(TreasureRuleFilterEntity treasureRuleFilter) {
//        List<TreasureRuleFilterEntity> list = treasureRuleFilterService.list(QueryWrapperUtils.toSimpleQuery(treasureRuleFilter));
//        ExcelUtils.exportExcel(list, "关纪通-过滤规则管理数据", TreasureRuleFilterEntity.class);
//    }
//
//    /**
//     * 获取关纪通-过滤规则管理详细信息
//     *
//     * @param id 主键
//     */
//    @Operation(summary = "获取关纪通-过滤规则管理详细信息")
//    @GetMapping(value = "/{id}")
//    public Result<TreasureRuleFilterEntity> getInfo(@PathVariable("id") String id) {
//        return Result.success(treasureRuleFilterService.getById(id));
//    }


    /**
     * 修改关纪通-过滤规则管理
     */
    @Operation(summary = "修改关纪通-过滤规则管理")
    @Log(title = "关纪通-过滤规则管理", businessType = BusinessType.UPDATE)
    @PostMapping("/update")
    public Result<Boolean> update(@RequestBody TreasureRuleFilterEntity treasureRuleFilter) {
        return Result.success(treasureRuleFilterService.updateById(treasureRuleFilter));
    }


    /**
     * 通过用户id获取该用户的符合filterType过滤类型规则的专案列表
     */
    @Operation(summary = "获取专案列表")
    @GetMapping(value = "/selectCaseList/{filterType}")
    public Result<?> selectCaseListByUserId(@PathVariable("filterType") String filterType) {
        return Result.success(treasureRuleFilterService.selectCaseListByUserId(SecurityUtils.getUserId(), filterType));
    }
    /**
     * 通过专案id复制过滤规则
     */
    @Operation(summary = "通过专案id复制规则")
    @GetMapping(value = "/copy/{sourceCaseId}/{targetCaseId}/{filterType}")
    public Result<?> copyRuleListByCaseId(@PathVariable("sourceCaseId") String sourceCaseId, @PathVariable("targetCaseId") String targetCaseId, @PathVariable("filterType") String filterType) {
        if (ObjectUtil.equals(sourceCaseId, targetCaseId)) {
            return Result.success();
        }
        List<TreasureRuleFilterEntity> sourceList = treasureRuleFilterService.list(Wrappers.<TreasureRuleFilterEntity>lambdaQuery().eq(TreasureRuleFilterEntity::getCaseId, sourceCaseId)
                .eq(StrUtil.isNotEmpty(filterType) && !StrUtil.equals(filterType, "null", true), TreasureRuleFilterEntity::getFilterType, filterType));
        List<TreasureRuleFilterEntity> targetList = treasureRuleFilterService.list(Wrappers.<TreasureRuleFilterEntity>lambdaQuery().eq(TreasureRuleFilterEntity::getCaseId, targetCaseId)
                .eq(StrUtil.isNotEmpty(filterType) && !StrUtil.equals(filterType, "null", true), TreasureRuleFilterEntity::getFilterType, filterType));
        //  去重判断
        Iterator<TreasureRuleFilterEntity> iterator = sourceList.iterator();
        while (iterator.hasNext()) {
            TreasureRuleFilterEntity element = iterator.next();
            element.setId(null);
            element.setCaseId(targetCaseId);
            for (TreasureRuleFilterEntity targetElement : targetList) {
                if (ObjectUtil.equals(element.getTableFieldName(), targetElement.getTableFieldName())
                        && ObjectUtil.equals(element.getVal(), targetElement.getVal())) {
                    iterator.remove();
                    break;
                }
            }
        }
        if (CollUtil.isEmpty(sourceList)) {
            return Result.success(true);
        }
        return Result.success(treasureRuleFilterService.saveBatch(sourceList));
    }



}
