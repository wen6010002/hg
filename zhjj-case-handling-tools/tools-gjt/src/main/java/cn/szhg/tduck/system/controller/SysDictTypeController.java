package cn.szhg.tduck.system.controller;


import cn.szhg.tduck.common.util.QueryWrapperUtils;
import cn.szhg.tduck.common.util.Result;
import cn.szhg.tduck.common.util.SecurityUtils;
import cn.szhg.tduck.framework.excel.util.ExcelUtils;
import cn.szhg.tduck.framework.oplog.annotation.Log;
import cn.szhg.tduck.framework.oplog.enums.BusinessType;
import cn.szhg.tduck.system.constant.UserConstants;
import cn.szhg.tduck.system.entity.SysDictTypeEntity;
import cn.szhg.tduck.system.service.SysDictTypeService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.security.PermitAll;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 数据字典-字典类型模块
 *
 * @author smalljop
 */
@Tag(name = "数据字典-字典类型模块")
@RestController
@RequiredArgsConstructor
@RequestMapping("/system/dict/type")
public class SysDictTypeController {
    private final SysDictTypeService dictTypeService;

    /**
     * 分页字典类型列表
     */
    @Operation(summary = "分页字典类型列表")
    @PreAuthorize("@ss.hasPermi('system:dict:list')")
    @GetMapping("/page")
    public Result<?> queryPage(Page<SysDictTypeEntity> page, SysDictTypeEntity dictType) {
        return Result.success(dictTypeService.page(page, QueryWrapperUtils.toSimpleQuery(dictType)));
    }

    /**
     * 导出字典类型列表
     *
     * @param dictType 字典类型
     */
    @Operation(summary = "导出字典类型列表")
    @Log(title = "字典类型", businessType = BusinessType.EXPORT)
    @PreAuthorize("@ss.hasPermi('system:dict:export')")
    @GetMapping("/export")
    public void export(SysDictTypeEntity dictType) {
        List<SysDictTypeEntity> list = dictTypeService.list(QueryWrapperUtils.toSimpleQuery(dictType));
        ExcelUtils.exportExcel(list, "字典类型", SysDictTypeEntity.class);
    }

    /**
     * 查询字典类型详细
     */
    @Operation(summary = "查询字典类型详细")
    @PreAuthorize("@ss.hasPermi('system:dict:query')")
    @GetMapping(value = "/{dictId}")
    @PermitAll
    public Result<?> getInfo(@PathVariable String dictId) {
        return Result.success(dictTypeService.getById(dictId));
    }

    /**
     * 新增字典类型
     */
    @Operation(summary = "新增字典类型")
    @PreAuthorize("@ss.hasPermi('system:dict:add')")
    @Log(title = "字典类型", businessType = BusinessType.INSERT)
    @PostMapping
    public Result<?> save(@Validated @RequestBody SysDictTypeEntity dict) {
        if (UserConstants.NOT_UNIQUE.equals(dictTypeService.checkDictTypeUnique(dict))) {
            return Result.failed("新增字典'" + dict.getDictName() + "'失败,字典类型已存在");
        }
        dict.setCreateBy(SecurityUtils.getUsername());
        return Result.success(dictTypeService.saveDictType(dict));
    }

    /**
     * 修改字典类型
     */
    @Operation(summary = "修改字典类型")
    @PreAuthorize("@ss.hasPermi('system:dict:edit')")
    @Log(title = "字典类型", businessType = BusinessType.UPDATE)
    @PutMapping
    public Result<?> update(@Validated @RequestBody SysDictTypeEntity dict) {
        if (UserConstants.NOT_UNIQUE.equals(dictTypeService.checkDictTypeUnique(dict))) {
            return Result.failed("修改字典'" + dict.getDictName() + "'失败,字典类型已存在");
        }
        dict.setUpdateBy(SecurityUtils.getUsername());
        return Result.success(dictTypeService.updateDictType(dict));
    }

    /**
     * 删除字典类型
     */
    @Operation(summary = "删除字典类型")
    @PreAuthorize("@ss.hasPermi('system:dict:remove')")
    @Log(title = "字典类型", businessType = BusinessType.DELETE)
    @DeleteMapping("/{dictIds}")
    public Result<?> delete(@PathVariable List<String> dictIds) {
        dictTypeService.removeByIds(dictIds);
        return Result.success(true);
    }

    /**
     * 刷新字典缓存
     */
    @Operation(summary = "刷新字典缓存")
    @PreAuthorize("@ss.hasPermi('system:dict:remove')")
    @Log(title = "字典类型", businessType = BusinessType.CLEAN)
    @DeleteMapping("/refreshCache")
    public Result<?> refreshCache() {
        dictTypeService.resetDictCache();
        return Result.success(true);
    }

    /**
     * 获取字典选择框列表
     */
    @Operation(summary = "获取字典选择框列表")
    @GetMapping("/selectOption")
    public Result<?> selectOption() {
        List<SysDictTypeEntity> dictTypes = dictTypeService.list();
        return Result.success(dictTypes);
    }
}
