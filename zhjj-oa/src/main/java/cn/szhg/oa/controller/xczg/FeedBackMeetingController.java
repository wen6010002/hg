package cn.szhg.oa.controller.xczg;

import cn.szhg.oa.domain.entity.xczg.FeedBackMeeting;
import cn.szhg.oa.domain.entity.xczg.request.FeedBackMeetingQueryPageRequest;
import cn.szhg.oa.domain.service.xczg.FeedBackMeetingService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 巡察整改-整改任务落实-反馈会议控制器
 * @since 2025-09-12
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/xczg/feedBackMeeting")
public class FeedBackMeetingController {

    private final FeedBackMeetingService feedBackMeetingService;

    @GetMapping("/login")
    public void login(){
        feedBackMeetingService.login();
    }

    /**
     * 录入页分页查询
     * @param request 查询条件
     * @return 分页结果
     */
    @GetMapping("/pageCreate")
    public Result<?> queryPageCreate(FeedBackMeetingQueryPageRequest request){
        return Result.success(feedBackMeetingService.queryPageCreate(request));
    }


    /**
     * 审批页分页查询
     * @param request 查询条件
     * @return 分页结果
     */
    @GetMapping("/pageApproval")
    public Result<?> queryPageApproval(FeedBackMeetingQueryPageRequest request) {
        return Result.success(feedBackMeetingService.queryPageApproval(request));
    }

    /**
     * 查询页分页查询
     * @param request 查询条件
     * @return 分页结果
     */
    @GetMapping("/pageFind")
    public Result<?> queryPageFind(FeedBackMeetingQueryPageRequest request){
        return Result.success(feedBackMeetingService.queryPageFind(request));
    }

    /**
     * 根据id查询
     * @param id 会议id
     * @return 会议信息
     */
    @GetMapping("/mainInfo/{id}")
    public Result<?> queryById(@PathVariable String id){
        return Result.success(feedBackMeetingService.queryById(id));
    }

    /**
     * 根据主表id查询流程信息
     * @param id 会议id
     * @return 流程信息
     */
    @GetMapping("/processInfo/{id}")
    public Result<?> queryProcessById(@PathVariable String id){
        return Result.success(feedBackMeetingService.queryProcessById(id));
    }

    /**
     * 根据id删除
     * @param id 会议id
     * @return 是否删除成功
     */
    @DeleteMapping("/delete/{id}")
    public Result<?> deleteById(@PathVariable String id) {
        return Result.success(feedBackMeetingService.deleteById(id));
    }

    /**
     * 创建只保存会议
     * @param feedBackMeeting 会议信息
     * @return 是否保存成功
     */
    @PostMapping("/save")
    public Result<?> saveFeedBackMeeting(@RequestBody FeedBackMeeting feedBackMeeting){
        return Result.success(feedBackMeetingService.createOnlySave(feedBackMeeting));
    }

    /**
     * 创建并提交会议
     * @param feedBackMeeting 会议信息
     * @param checkManId 审批人id
     * @param checkManName 审批人姓名
     * @param checkManDeptId 审批人部门id
     * @return 是否提交成功
     */
    @PostMapping("/submit")
    public Result<?> submitFeedBackMeeting(@RequestBody FeedBackMeeting feedBackMeeting,
                                           @RequestParam String checkManId,
                                           @RequestParam String checkManName,
                                           @RequestParam String checkManDeptId){
        return Result.success(feedBackMeetingService.createAndSubmit(
                feedBackMeeting,checkManId,checkManName,checkManDeptId));
    }

    /**
     * 修改只保存
     * @param feedBackMeeting 修改后的会议信息
     * @return 是否修改成功
     */
    @PostMapping("/updateAndSave")
    public Result<?> updateFeedBackMeeting(@RequestBody FeedBackMeeting feedBackMeeting) {
        return Result.success(feedBackMeetingService.updateOnlySave(feedBackMeeting));
    }

    /**
     * 修改并提交
     * @param feedBackMeeting 会议信息
     * @param checkManId 审批人id
     * @param checkManName 审批人姓名
     * @param checkManDeptId 审批人部门id
     * @return 是否提交成功
     */
    @PostMapping("/updateAndSubmit")
    public Result<?> updateAndSubmit(@RequestBody FeedBackMeeting feedBackMeeting,
                                     @RequestParam String checkManId,
                                     @RequestParam String checkManName,
                                     @RequestParam String checkManDeptId) {
        return Result.success(feedBackMeetingService.updateAndSubmit(
                feedBackMeeting,checkManId,checkManName,checkManDeptId));
    }

    /**
     * 科长审批
     * @param feedBackMeeting 审批结果
     * @return 是否成功
     */
    @PostMapping("/submitCheck")
    public Result<?> submitCheck(@RequestBody FeedBackMeeting feedBackMeeting) {
        return Result.success(feedBackMeetingService.submitCheck(feedBackMeeting));
    }

    /**
     * 判断申请是否能撤回
     * @param id 主表id
     * @return 是否能撤回
     */
    @GetMapping("/checkWithdraw/{id}")
    public Result<?> checkWithdrew(@PathVariable String id) {
        return Result.success(feedBackMeetingService.checkWithdraw(id));
    }

    /**
     * 撤回申请
     * @param id 主表id
     * @return 是否撤回成功
     */
    @DeleteMapping("/withdraw/{id}")
    public Result<?> withDrawSubmit(@PathVariable String id) {
        return Result.success(feedBackMeetingService.withdrawSubmit(id));
    }




}


