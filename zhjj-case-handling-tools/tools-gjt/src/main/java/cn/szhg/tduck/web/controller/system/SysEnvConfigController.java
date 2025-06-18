//package cn.szhg.tduck.web.controller.system;
//
//
//import cn.szhg.tduck.common.util.Result;
//import cn.szhg.tduck.framework.envconfig.entity.SysEnvConfigEntity;
//import cn.szhg.tduck.framework.envconfig.service.SysEnvConfigService;
//import cn.szhg.tduck.framework.oplog.annotation.Log;
//import cn.szhg.tduck.framework.oplog.enums.BusinessType;
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.validation.annotation.Validated;
//import org.springframework.web.bind.annotation.*;
//
//
///**
// * 系统参数配置 信息操作处理
// *
// * @author smalljop
// */
//@Tag(name = "系统参数配置模块")
//@RestController
//@RequiredArgsConstructor
//@RequestMapping("/system/env/config")
//public class SysEnvConfigController {
//
////    private final SysEnvConfigService configService;
////
////    /**
////     * 保存系统环境配置
////     */
////    @Operation(summary = "保存系统环境配置")
////    @PreAuthorize("@ss.hasPermi('system:envconfig:save')")
////    @Log(title = "修改系统配置", businessType = BusinessType.OTHER)
////    @PostMapping("/save")
////    public Result<?> save(@RequestBody @Validated SysEnvConfigEntity config) {
////        configService.saveConfig(config);
////        return Result.success();
////    }
////
////    /**
////     * 根据参数编号获取详细信息
////     */
////    @Operation(summary = "根据参数编号获取详细信息")
////    @GetMapping(value = "/{configKey}")
////    @PreAuthorize("@ss.hasPermi('system:envconfig:save')")
////    public Result<?> getInfo(@PathVariable String configKey) {
////        return Result.success(configService.getByKey(configKey));
////    }
////
////    /**
////     * 根据参数编号获取详细信息
////     */
////    @Operation(summary = "根据参数编号获取详细信息")
////    @GetMapping(value = "/value/{configKey}")
////    @PreAuthorize("@ss.hasPermi('system:envconfig:save')")
////    public Result<?> getConfigValue(@PathVariable String configKey) {
////        return Result.success(configService.getValueByKey(configKey));
////    }
//
//}
