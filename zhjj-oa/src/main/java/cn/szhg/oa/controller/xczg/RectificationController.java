package cn.szhg.oa.controller.xczg;

import cn.szhg.oa.domain.entity.xczg.Examine;
import cn.szhg.oa.domain.entity.xczg.request.ExamineCheckRequest;
import cn.szhg.oa.domain.entity.xczg.request.ExaminePageRequest;
import cn.szhg.oa.domain.enums.xczg.XczgTypeEnums;
import cn.szhg.oa.domain.service.xczg.ExamineService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 巡察整改-整改任务落实-整改方案控制器
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/xczg/rectification")
public class RectificationController {

    private final ExamineService examineService;

    /**
     * 整改方案录入页分页查询
     * @param pageRequest 请求条件
     * @return 分页结果
     */
    @GetMapping("/pageCreate")
    public Result<?> pageQueryCreate(ExaminePageRequest pageRequest) {
        pageRequest.setType(XczgTypeEnums.RECTIFICATION.getCode());
        return Result.success(examineService.pageCreate(pageRequest));
    }

    /**
     * 整改方案审批页分页查询
     * @param pageRequest 请求条件
     * @return 分页结果
     */
    @GetMapping("/pageApproval")
    public Result<?> pageQueryApproval(ExaminePageRequest pageRequest) {
        pageRequest.setType(XczgTypeEnums.RECTIFICATION.getCode());
        return Result.success(examineService.pageCheck(pageRequest));
    }

    /**
     * 整改方案查询页分页查询
     * @param pageRequest 请求条件
     * @return 分页结果
     */
    @GetMapping("/pageFind")
    public Result<?> pageQueryFind(ExaminePageRequest pageRequest){
        pageRequest.setType(XczgTypeEnums.RECTIFICATION.getCode());
        return Result.success(examineService.pageFind(pageRequest));
    }


    /**
     * 根据id查询
     * @param id 主表id
     * @return 计划信息
     */
    @GetMapping("/mainInfo/{id}")
    public Result<?> queryById(@PathVariable String id){
        return Result.success(examineService.queryById(id));
    }

    /**
     * 根据主表id查询流程信息
     * @param id 主表id
     * @return 流程信息
     */
    @GetMapping("/processInfo/{id}")
    public Result<?> queryProcessById(@PathVariable String id){
        return Result.success(examineService.queryProcessById(id));
    }

    /**
     * 根据id删除
     * @param id 主表id
     * @return 是否删除成功
     */
    @DeleteMapping("/delete/{id}")
    public Result<?> deleteById(@PathVariable String id) {
        return Result.success(examineService.deleteById(id));
    }

    /**
     * 创建只保存
     * @param examine 计划信息
     * @return 是否保存成功
     */
    @PostMapping("/save")
    public Result<?> saveExamine(@RequestBody Examine examine){
        examine.setType(XczgTypeEnums.RECTIFICATION.getCode());
        return Result.success(examineService.createOnlySave(examine));
    }

    /**
     * 创建并提交
     * @param examine 主表信息
     * @param checkManId 审批人id
     * @param checkManName 审批人姓名
     * @param checkManDeptId 审批人部门id
     * @return 是否提交成功
     */
    @PostMapping("/submit")
    public Result<?> createAndSubmit(@RequestBody Examine examine,
                                     @RequestParam String checkManId,
                                     @RequestParam String checkManName,
                                     @RequestParam String checkManDeptId){
        examine.setType(XczgTypeEnums.RECTIFICATION.getCode());
        return Result.success(examineService.createAndSubmit(
                examine, checkManId, checkManName, checkManDeptId
        ));
    }

    /**
     * 修改只保存
     * @param examine 计划信息
     * @return 是否提交成功
     */
    @PostMapping("/updateAndSave")
    public Result<?> updateAndSave(@RequestBody Examine examine){
        examine.setType(XczgTypeEnums.RECTIFICATION.getCode());
        return Result.success(examineService.updateAndSave(examine));
    }

    /**
     * 修改并提交
     * @param examine 主表信息
     * @param checkManId 审批人id
     * @param checkManName 审批人姓名
     * @param checkManDeptId 审批人部门id
     * @return 是否提交成功
     */
    @PostMapping("/updateAndSubmit")
    public Result<?> updateAndSubmit(@RequestBody Examine examine,
                                     @RequestParam String checkManId,
                                     @RequestParam String checkManName,
                                     @RequestParam String checkManDeptId) {
        examine.setType(XczgTypeEnums.RECTIFICATION.getCode());
        return Result.success(examineService.updateAndSubmit(
                examine,checkManId,checkManName,checkManDeptId
        ));
    }

    /**
     * 科长/关领导审批
     * @param request 审批信息
     * @return 是否成功
     */
    @PostMapping("/submitCheck")
    public Result<?> submitCheck(@RequestBody ExamineCheckRequest request) {
        return Result.success(examineService.submitCheck(request));
    }

    /**
     * 判断申请是否能撤回
     * @param id 主表id
     * @return 是否能撤回
     */
    @GetMapping("/checkWithdraw/{id}")
    public Result<?> checkWithdrew(@PathVariable String id) {
        return Result.success(examineService.checkWithdraw(id));
    }

    /**
     * 撤回申请
     * @param id 主表id
     * @return 是否撤回成功
     */
    @DeleteMapping("/withdraw/{id}")
    public Result<?> withDrawSubmit(@PathVariable String id) {
        return Result.success(examineService.withdrawSubmit(id));
    }

    /**
     * 监督部门审批
     * @param examineCheckRequest 审批信息
     * @return 是否成功
     */
    @PostMapping("/supervise/check")
    public Result<?> supervisoryApproval(ExamineCheckRequest examineCheckRequest){
        return Result.success(examineService.supervisoryApproval(examineCheckRequest));
    }

    /**
     * 监督部门审批时，获取前一个人的审批信息
     * @param mainId
     * @return
     */
    @GetMapping("/getPreOpinion/{mainId}")
    public Result<?> getPreOpinion(@PathVariable String mainId){
        return Result.success(examineService.getPreOpinion(mainId));
    }

}
