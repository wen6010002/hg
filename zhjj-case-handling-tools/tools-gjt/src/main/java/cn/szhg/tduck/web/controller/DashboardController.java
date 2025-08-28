//package cn.szhg.tduck.web.controller;
//
//import io.swagger.v3.oas.annotations.tags.Tag;
//import lombok.RequiredArgsConstructor;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//
///**
// * 首页报表
// *
// * @author : tduck
// * @description : 首页报表
// * @create :  2022/01/04 16:34
// **/
//@Tag(name = "首页报表模块(停用)")
//@RestController
//@RequiredArgsConstructor
//@RequestMapping("/dashboard/")
//public class DashboardController {
////    private final HistoryService historyService;
////    private final TaskService taskService;
////    private final ProcessTaskService processTaskService;
////
////    /**
////     * 获取流程数量
////     */
////    @Operation(summary = "获取流程数量")
////    @GetMapping("workflowCounts")
////    public Result getWorkflowCounts() {
////        String username = SecurityUtils.getUsername();
////        long startCount = historyService
////                .createHistoricProcessInstanceQuery()
////                .startedBy(username).count();
////        List<String> candidateGroups = processTaskService.getCandidateGroups();
////        long todoCount = taskService.createTaskQuery()
////                .active().includeProcessVariables()
////                // 查询候选组或者指定给我的
////                .or().taskCandidateGroupIn(candidateGroups).taskCandidateOrAssigned(username).endOr().count();
////        long finishCount = historyService.createHistoricTaskInstanceQuery()
////                .includeProcessVariables()
////                .finished()
////                .taskAssignee(username)
////                .count();
////        HashMap<String, Long> result = MapUtil.of("startCount", startCount);
////        result.put("todoCount", todoCount);
////        result.put("finishCount", finishCount);
////        return Result.success(result);
////    }
//
//
//}
