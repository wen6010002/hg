package cn.szhg.tduck.system.controller;

import cn.szhg.tduck.common.util.QueryWrapperUtils;
import cn.szhg.tduck.common.util.Result;
import cn.szhg.tduck.common.util.SecurityUtils;
import cn.szhg.tduck.framework.excel.util.ExcelUtils;
import cn.szhg.tduck.framework.oplog.annotation.Log;
import cn.szhg.tduck.framework.oplog.enums.BusinessType;
import cn.szhg.tduck.system.constant.UserConstants;
import cn.szhg.tduck.system.entity.SysConfigEntity;
import cn.szhg.tduck.system.service.ConfigCacheService;
import cn.szhg.tduck.system.service.SysConfigService;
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
 * 参数配置
 * <p>信息操作处理</p>
 *
 * @author smalljop
 */
@Tag(name = "参数配置模块")
@RestController
@RequiredArgsConstructor
@RequestMapping("/system/config")
public class SysConfigController {
    private final SysConfigService sysconfigService;
    private final ConfigCacheService configCacheService;

    /**
     * 获取参数配置列表
     */
    @Operation(summary = "获取参数配置列表")
    @PreAuthorize("@ss.hasPermi('system:config:list')")
    @GetMapping("/page")
    public Result<?> queryPage(Page<SysConfigEntity> page, SysConfigEntity config) {
        return Result.success(sysconfigService.page(page, QueryWrapperUtils.toSimpleQuery(config)));
    }

    /**
     * 导出参数
     */
    @Operation(summary = "导出参数")
    @PreAuthorize("@ss.hasPermi('system:config:export')")
    @Log(title = "参数管理导出参数", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public void export(SysConfigEntity config) {
        List<SysConfigEntity> list = sysconfigService.list(QueryWrapperUtils.toSimpleQuery(config));
        ExcelUtils.exportExcel(list, "参数数据", SysConfigEntity.class);
    }

    /**
     * 根据参数编号获取详细信息
     */
    @Operation(summary = "根据参数编号获取详细信息")
    @PreAuthorize("@ss.hasPermi('system:config:query')")
    @GetMapping(value = "/{configId}")
    public Result<?> getInfo(@PathVariable Long configId) {
        return Result.success(sysconfigService.getById(configId));
    }

    /**
     * 根据参数键key查询参数对象
     */
    @Operation(summary = "根据参数键key查询参数对象")
    @GetMapping(value = "/{configKey}/obj")
    public Result<?> getConfig(@PathVariable String configKey) {
        return Result.success(sysconfigService.getConfigByKey(configKey));
    }

    /**
     * 根据参数键名查询参数值
     */
    @Operation(summary = "根据参数键名查询参数值")
    @GetMapping(value = "/{configKey}/configValue")
    @PermitAll
    public Result<?> getConfigValue(@PathVariable String configKey) {
        return Result.success(sysconfigService.getConfigValueByKey(configKey));
        /*String configValue = configCacheService.getConfigValueByKey(configKey);
        return Result.success(configValue);*/
    }

    /**
     * 新增参数配置
     */
    @Operation(summary = "新增参数配置")
    @PreAuthorize("@ss.hasPermi('system:config:add')")
    @Log(title = "参数管理", businessType = BusinessType.INSERT)
    @PostMapping
    public Result<?> save(@Validated @RequestBody SysConfigEntity config) {
        if (UserConstants.NOT_UNIQUE.equals(sysconfigService.checkConfigKeyUnique(config))) {
            return Result.failed("新增参数'" + config.getConfigName() + "'失败,参数键名已存在");
        }
        config.setCreateBy(SecurityUtils.getUsername());
        return Result.success(sysconfigService.saveConfig(config));
    }

    /**
     * 修改参数配置
     */
    @Operation(summary = "修改参数配置")
    @PreAuthorize("@ss.hasPermi('system:config:edit')")
    @Log(title = "参数管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public Result<?> update(@Validated @RequestBody SysConfigEntity config) {
        if (UserConstants.NOT_UNIQUE.equals(sysconfigService.checkConfigKeyUnique(config))) {
            return Result.failed("修改参数'" + config.getConfigName() + "'失败,参数键名已存在");
        }
        config.setUpdateBy(SecurityUtils.getUsername());
        return Result.success(sysconfigService.updateConfig(config));
    }

    /**
     * 删除参数配置
     */
    @Operation(summary = "删除参数配置")
    @PreAuthorize("@ss.hasPermi('system:config:remove')")
    @Log(title = "参数管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{configIds}")
    public Result<?> delete(@PathVariable List<String> configIds) {
        sysconfigService.deleteConfigByIds(configIds);
        return Result.success();
    }

    /**
     * 刷新参数缓存
     */
    @Operation(summary = "刷新参数缓存")
    @PreAuthorize("@ss.hasPermi('system:config:remove')")
    @Log(title = "参数管理", businessType = BusinessType.CLEAN)
    @DeleteMapping("/refreshCache")
    public Result<?> refreshCache() {
        sysconfigService.resetConfigCache();
        return Result.success();
    }

}
