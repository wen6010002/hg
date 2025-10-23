package cn.szhg.oa.controller.jdgz;

import cn.szhg.oa.domain.entity.jdgz.JdgzydLabel;
import cn.szhg.oa.domain.entity.jdgz.PoliticalSupervise;
import cn.szhg.oa.domain.entity.jdgz.SuperviseWorkLog;
import cn.szhg.oa.domain.entity.jdgz.request.JdgzCheckRequest;
import cn.szhg.oa.domain.entity.jdgz.request.ZzjdFeedbackRequest;
import cn.szhg.oa.domain.entity.jdgz.request.ZzjdPageRequest;
import cn.szhg.oa.domain.enums.jdgz.type.JdgzTypeEnums;
import cn.szhg.oa.service.jdgz.PoliticalSuperviseService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 监督工作-政治监督控制器
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/jdgz/zzjd")
public class PoliticalSuperviseController {

    private final PoliticalSuperviseService superviseService;

    /**
     * 填报页分页查询
     * @param request 请求条件
     * @return 分页结果
     */
    @GetMapping("/pageCreate")
    public Result<?> pageQueryCreate(ZzjdPageRequest request){
        request.setType(JdgzTypeEnums.ZZJD.getCode());
        return Result.success(superviseService.pageQueryCreate(request));
    }

    /**
     * 审批页分页查询
     * @param request 请求条件
     * @return 分页结果
     */
    @GetMapping("/pageTodo")
    public Result<?> pageQueryTodo(ZzjdPageRequest request) {
        request.setType(JdgzTypeEnums.ZZJD.getCode());
        return Result.success(superviseService.pageQueryTodo(request));
    }

    /**
     * 汇总页分页查询
     * @param request 请求条件
     * @return 分页结果
     */
    @GetMapping("/pageSummary")
    public Result<?> pageQuerySummary(ZzjdPageRequest request) {
        request.setType(JdgzTypeEnums.ZZJD.getCode());
        return Result.success(superviseService.pageQuerySummary(request));
    }

    /**
     * 根据id查询
     * @param id 主表id
     * @return 主表信息
     */
    @GetMapping("/mainInfo/{id}")
    public Result<?> queryById(@PathVariable String id){
        return Result.success(superviseService.queryById(id));
    }

    /**
     * 根据主表id查询流程信息
     * @param id 主表id
     * @return 流程信息
     */
    @GetMapping("/processInfo/{id}")
    public Result<?> queryProcessById(@PathVariable String id){
        return Result.success(superviseService.queryProcessById(id));
    }

    /**
     * 根据id删除
     * @param id 主表id
     * @return 是否删除成功
     */
    @DeleteMapping("/delete/{id}")
    public Result<?> deleteById(@PathVariable String id) {
        return Result.success(superviseService.deleteById(id));
    }

    /**
     * 创建只保存
     * @param politicalSupervise 主表信息
     * @return 是否保存成功
     */
    @PostMapping("/save")
    public Result<?> createOnlySave(@RequestBody PoliticalSupervise politicalSupervise){
        politicalSupervise.setType(JdgzTypeEnums.ZZJD.getCode());
        return Result.success(superviseService.createOnlySave(politicalSupervise));
    }

    /**
     * 创建并提交
     * @param politicalSupervise 主表信息
     * @param checkManId 审批人id
     * @param checkManName 审批人姓名
     * @param checkManDeptId 审批人部门id
     * @return 是否提交成功
     */
    @PostMapping("/submit")
    public Result<?> createAndSubmit(@RequestBody PoliticalSupervise politicalSupervise,
                                     @RequestParam String checkManId,
                                     @RequestParam String checkManName,
                                     @RequestParam String checkManDeptId) {
        politicalSupervise.setType(JdgzTypeEnums.ZZJD.getCode());
        return Result.success(superviseService.createAndSubmit
                (politicalSupervise,checkManId,checkManName,checkManDeptId));
    }

    /**
     * 修改并保存
     * @param politicalSupervise 主表信息
     * @return 是否保存成功
     */
    @PostMapping("/updateAndSave")
    public Result<?> updateOnlySave(@RequestBody PoliticalSupervise politicalSupervise){
        return Result.success(superviseService.updateOnlySave(politicalSupervise));
    }

    /**
     * 修改并提交
     * @param politicalSupervise 主表信息
     * @param checkManId 审批人id
     * @param checkManName 审批人姓名
     * @param checkManDeptId 审批人部门id
     * @return 是否提交成功
     */
    @PostMapping("/updateAndSubmit")
    public Result<?> updateAndSubmit(@RequestBody PoliticalSupervise politicalSupervise,
                                     @RequestParam String checkManId,
                                     @RequestParam String checkManName,
                                     @RequestParam String checkManDeptId) {
        return Result.success(superviseService.updateAndSubmit
                (politicalSupervise,checkManId,checkManName,checkManDeptId));
    }

    /**
     * 审批
     * @param request 审批信息
     * @return 是否成功
     */
    @PostMapping("/check")
    public Result<?> check(@RequestBody JdgzCheckRequest request) {
        return Result.success(superviseService.check(request));
    }

    /**
     * 反馈
     * @param feedbackRequest 反馈信息
     * @return 是否成功
     */
    @PostMapping("/feedback")
    public Result<?> feedback(@RequestBody ZzjdFeedbackRequest feedbackRequest) {
        return Result.success(superviseService.feedback(feedbackRequest));
    }

    /**
     * 反馈审批
     * @param request 审批意见
     * @return 是否成功
     */
    @PostMapping("/feedbackCheck")
    public Result<?> feedbackCheck(@RequestBody JdgzCheckRequest request) {
        return Result.success(superviseService.feedbackCheck(request));
    }


    /**
     * 判断申请是否能撤回
     * @param id 主表id
     * @return 是否能撤回
     */
    @GetMapping("/checkWithdraw/{id}")
    public Result<?> checkWithdrew(@PathVariable String id) {
        return Result.success(superviseService.checkWithdraw(id));
    }

    /**
     * 撤回申请
     * @param id 主表id
     * @return 是否撤回成功
     */
    @DeleteMapping("/withdraw/{id}")
    public Result<?> withDrawSubmit(@PathVariable String id) {
        return Result.success(superviseService.withdrawSubmit(id));
    }
}
