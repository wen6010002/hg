package cn.szhg.machine.producer.controller;

import cn.szhg.machine.producer.domain.entity.SysLog;
import cn.szhg.machine.producer.domain.request.LogPageQueryRequest;
import cn.szhg.machine.producer.service.SysLogService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * 系统日志接口
 *
 * @author szdx claude
 */
@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/log")
public class SysLogController {

    private final SysLogService sysLogService;

    /**
     * 添加日志
     * @param sysLog 日志信息
     * @return 添加结果
     */
    @PostMapping("/add")
    public Result<String> addLog(@RequestBody SysLog sysLog) {
        try {
            log.info("添加日志: prompt={}, remarks={}", sysLog.getPrompt(), sysLog.getRemarks());
            String result = sysLogService.addLog(sysLog);
            return Result.success(result);
        } catch (Exception e) {
            log.error("添加日志异常", e);
            return Result.error("SYSTEM_ERROR", "添加日志失败");
        }
    }

    /**
     * 分页查询日志（默认按创建时间倒序）
     * @param request 查询参数（支持 username 和 realName 模糊查询）
     * @return 分页结果
     */
    @GetMapping("/page")
    public Result<?> getPage(LogPageQueryRequest request) {
        try {
            log.info("分页查询日志: currentPage={}, pageSize={}, username={}, realName={}",
                    request.getCurrentPage(), request.getPageSize(), request.getUsername(), request.getRealName());
            return Result.success(sysLogService.getPage(request));
        } catch (Exception e) {
            log.error("分页查询日志异常", e);
            return Result.error("SYSTEM_ERROR", "查询失败");
        }
    }

}
