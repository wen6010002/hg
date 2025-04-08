package cn.szhg.tduck.system.controller;

import cn.hutool.core.util.ObjectUtil;
import cn.szhg.tduck.common.util.QueryWrapperUtils;
import cn.szhg.tduck.common.util.Result;
import cn.szhg.tduck.common.util.SecurityUtils;
import cn.szhg.tduck.framework.excel.util.ExcelUtils;
import cn.szhg.tduck.framework.oplog.annotation.Log;
import cn.szhg.tduck.framework.oplog.enums.BusinessType;
import cn.szhg.tduck.system.entity.SysDictDataEntity;
import cn.szhg.tduck.system.service.SysDictDataService;
import cn.szhg.tduck.system.service.SysDictTypeService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.security.PermitAll;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * 数据字典-字典数据模块
 *
 * @author smalljop
 */
@Tag(name = "数据字典-字典数据模块")
@RestController
@RequiredArgsConstructor
@RequestMapping("/system/dict/data")
public class SysDictDataController {

    private final SysDictDataService dictDataService;
    private final SysDictTypeService dictTypeService;

    /**
     * 分页字典数据列表
     */
    @Operation(summary = "分页字典数据列表")
    @PreAuthorize("@ss.hasPermi('system:dict:list')")
    @GetMapping("/page")
    public Result<?> queryPage(Page<SysDictDataEntity> page, SysDictDataEntity dictData) {
        return Result.success(dictDataService.page(page, QueryWrapperUtils.toSimpleQuery(dictData)));
    }

    /**
     * 导出字典数据列表
     *
     * @param dictData 字典数据
     */
    @Operation(summary = "导出字典数据列表")
    @Log(title = "字典数据", businessType = BusinessType.EXPORT)
    @PreAuthorize("@ss.hasPermi('system:dict:export')")
    @GetMapping("/export")
    public void export(SysDictDataEntity dictData) {
        List<SysDictDataEntity> list = dictDataService.list(QueryWrapperUtils.toSimpleQuery(dictData));
        ExcelUtils.exportExcel(list, "字典数据", SysDictDataEntity.class);
    }

    /**
     * 查询字典数据详细
     */
    @Operation(summary = "查询字典数据详细")
    @PreAuthorize("@ss.hasPermi('system:dict:query')")
    @GetMapping(value = "/{dictCode}")
    public Result<?> getInfo(@PathVariable String dictCode) {
        return Result.success(dictDataService.getById(dictCode));
    }

    /**
     * 根据字典类型查询字典数据信息
     */
    @Operation(summary = "根据字典类型查询字典数据信息")
    @GetMapping(value = "/type/{dictType}")
    @PermitAll
    public Result<?> dictType(@PathVariable String dictType) {
        List<SysDictDataEntity> data = dictTypeService.getDictDataByType(dictType);
        if (ObjectUtil.isNull(data)) {
            data = new ArrayList<>();
        }
        return Result.success(data);
    }

    /**
     * 新增字典类型
     */
    @Operation(summary = "新增字典类型")
    @PreAuthorize("@ss.hasPermi('system:dict:add')")
    @Log(title = "字典数据", businessType = BusinessType.INSERT)
    @PostMapping
    public Result<?> save(@Validated @RequestBody SysDictDataEntity dict) {
        dict.setCreateBy(SecurityUtils.getUsername());
        return Result.success(dictDataService.saveDictData(dict));
    }

    /**
     * 修改保存字典类型
     */
    @Operation(summary = "修改保存字典类型")
    @PreAuthorize("@ss.hasPermi('system:dict:edit')")
    @Log(title = "字典数据", businessType = BusinessType.UPDATE)
    @PutMapping
    public Result<?> update(@Validated @RequestBody SysDictDataEntity dict) {
        dict.setUpdateBy(SecurityUtils.getUsername());
        return Result.success(dictDataService.updateDictData(dict));
    }

    /**
     * 删除字典类型
     */
    @Operation(summary = "删除字典类型")
    @PreAuthorize("@ss.hasPermi('system:dict:remove')")
    @Log(title = "字典类型", businessType = BusinessType.DELETE)
    @DeleteMapping("/{dictIds}")
    public Result<?> delete(@PathVariable List<String> dictIds) {
        dictDataService.deleteDictDataByIds(dictIds);
        return Result.success(true);
    }
}
