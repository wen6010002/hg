//package cn.szhg.tduck.system.controller;
//
//import cn.szhg.tduck.common.util.QueryWrapperUtils;
//import cn.szhg.tduck.common.util.Result;
//import cn.szhg.tduck.framework.excel.util.ExcelUtils;
//import cn.szhg.tduck.framework.oplog.annotation.Log;
//import cn.szhg.tduck.framework.oplog.enums.BusinessType;
//import cn.szhg.tduck.system.entity.SysOperLogEntity;
//import cn.szhg.tduck.system.service.SysOperLogService;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
///**
// * 操作日志记录
// *
// * @author smalljop
// */
//@Tag(name = "操作日志记录模块")
//@RestController
//@RequiredArgsConstructor
//@RequestMapping("/monitor/operlog")
//public class SysOperLogController {
//
//    private final SysOperLogService operLogService;
//
//    /**
//     * 获取操作日志列表
//     *
//     * @param page    分页
//     * @param operLog 操作日志
//     * @return 操作日志列表
//     */
//    @Operation(summary = "获取操作日志列表")
//    @PreAuthorize("@ss.hasPermi('monitor:operlog:list')")
//    @GetMapping("/page")
//    public Result<?> queryPage(Page<SysOperLogEntity> page, SysOperLogEntity operLog) {
//        return Result.success(operLogService.page(page, QueryWrapperUtils.toSimpleQuery(operLog)));
//    }
//
//    /**
//     * 导出操作日志列表
//     *
//     * @param operLog 操作日志
//     */
//    @Operation(summary = "导出操作日志列表")
//    @Log(title = "操作日志", businessType = BusinessType.EXPORT)
//    @PreAuthorize("@ss.hasPermi('monitor:operlog:export')")
//    @GetMapping("/export")
//    public void export(SysOperLogEntity operLog) {
//        List<SysOperLogEntity> list = operLogService.list(QueryWrapperUtils.toSimpleQuery(operLog));
//        ExcelUtils.exportExcel(list, "操作日志", SysOperLogEntity.class);
//    }
//
//    /**
//     * 删除操作日志
//     *
//     * @param operIds 操作日志ID
//     * @return 结果
//     */
//    @Operation(summary = "删除操作日志")
//    @Log(title = "操作日志", businessType = BusinessType.DELETE)
//    @PreAuthorize("@ss.hasPermi('monitor:operlog:remove')")
//    @DeleteMapping("/{operIds}")
//    public Result<?> remove(@PathVariable List<String> operIds) {
//        return Result.success(operLogService.removeByIds(operIds));
//    }
//
//    /**
//     * 清空操作日志
//     */
//    @Operation(summary = "清空操作日志")
//    @Log(title = "操作日志", businessType = BusinessType.CLEAN)
//    @PreAuthorize("@ss.hasPermi('monitor:operlog:remove')")
//    @DeleteMapping("/clean")
//    public Result<?> clean() {
//        operLogService.cleanOperLog();
//        return Result.success(true);
//    }
//
//}
