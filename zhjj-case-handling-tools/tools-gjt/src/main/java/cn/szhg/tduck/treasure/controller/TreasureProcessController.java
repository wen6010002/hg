//package cn.szhg.tduck.treasure.controller;
//
//
//import cn.szhg.tduck.common.util.Result;
//import cn.szhg.tduck.treasure.util.AsyncRunProcessUtils;
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
///**
// * TreasureProcessController 数据宝典-进程相关
// *
// * @author WuChaoRun
// * @createTime 2024/1/5 14:26:14
// */
//@Tag(name = "关纪通-进程管理模块")
//@Slf4j
//@RequiredArgsConstructor
//@RestController
//@RequestMapping("/treasure/process")
//public class TreasureProcessController {
//
//    /**
//     * 获取异步处理进度
//     *
//     * @param key 唯一标识
//     */
//    @Operation(summary = "获取异步处理进度")
//    @GetMapping("/{key}")
//    public Result<?> getTaskProcess(@PathVariable("key") String key) {
//        return Result.success(AsyncRunProcessUtils.getProcess(key));
//    }
//
//}
