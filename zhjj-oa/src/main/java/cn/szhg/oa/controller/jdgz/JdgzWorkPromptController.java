package cn.szhg.oa.controller.jdgz;

import cn.szhg.oa.domain.entity.jdgz.JdgzydLabel;
import cn.szhg.oa.domain.entity.jdgz.request.JdgzCheckRequest;
import cn.szhg.oa.domain.entity.jdgz.request.JdgzydPageRequest;
import cn.szhg.oa.domain.enums.jdgz.type.JdgzydLabelType;
import cn.szhg.oa.domain.service.jdgz.JdgzKeyPointService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 监督工作-工作提示控制器
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/jdgz/workPrompt")
public class JdgzWorkPromptController {

    private final JdgzKeyPointService jdgzKeyPointService;

    /**
     * 录入页分页查询
     * @param request 请求条件
     * @return 分页结果
     */
    @GetMapping("/pageCreate")
    public Result<?> pageQueryCreate(JdgzydPageRequest request){
        // 设置请求类型为工作提示
        request.setModelType(JdgzydLabelType.WORK_PROMPT.getCode());
        return Result.success(jdgzKeyPointService.pageQueryCreate(request));
    }

    /**
     * 审核页分页查询
     * @param request 请求条件
     * @return 分页结果
     */
    @GetMapping("/pageTodo")
    public Result<?> pageQueryTodo(JdgzydPageRequest request) {
        // 设置请求类型为工作提示
        request.setModelType(JdgzydLabelType.WORK_PROMPT.getCode());
        return Result.success(jdgzKeyPointService.pageQueryTodo(request));
    }

    /**
     * 查询页分页查询
     * @param request 请求条件
     * @return 分页结果
     */
    @GetMapping("/pageSummary")
    public Result<?> pageQuerySummary(JdgzydPageRequest request) {
        // 设置请求类型为工作提示
        request.setModelType(JdgzydLabelType.WORK_PROMPT.getCode());
        return Result.success(jdgzKeyPointService.pageQuerySummary(request));
    }

    /**
     * 根据id查询
     * @param id 主表id
     * @return 主表信息
     */
    @GetMapping("/mainInfo/{id}")
    public Result<?> queryById(@PathVariable String id){
        return Result.success(jdgzKeyPointService.queryById(id));
    }

    /**
     * 根据主表id查询流程信息
     * @param id 主表id
     * @return 流程信息
     */
    @GetMapping("/processInfo/{id}")
    public Result<?> queryProcessById(@PathVariable String id){
        return Result.success(jdgzKeyPointService.queryProcessById(id));
    }

    /**
     * 根据id删除
     * @param id 主表id
     * @return 是否删除成功
     */
    @DeleteMapping("/delete/{id}")
    public Result<?> deleteById(@PathVariable String id) {
        return Result.success(jdgzKeyPointService.deleteById(id));
    }

    /**
     * 创建只保存
     * @param jdgzydLabel 主表信息
     * @return 是否保存成功
     */
    @PostMapping("/save")
    public Result<?> createOnlySave(@RequestBody JdgzydLabel jdgzydLabel){
        // 设置类型为工作提示
        jdgzydLabel.setModelType(JdgzydLabelType.WORK_PROMPT.getCode());
        return Result.success(jdgzKeyPointService.createOnlySave(jdgzydLabel));
    }

    /**
     * 创建并提交
     * @param label 主表信息
     * @param checkManId 审批人id
     * @param checkManName 审批人姓名
     * @param checkManDeptId 审批人部门id
     * @return 是否提交成功
     */
    @PostMapping("/submit")
    public Result<?> createAndSubmit(@RequestBody JdgzydLabel label,
                                     @RequestParam String checkManId,
                                     @RequestParam String checkManName,
                                     @RequestParam String checkManDeptId) {
        // 设置类型为工作提示
        label.setModelType(JdgzydLabelType.WORK_PROMPT.getCode());
        return Result.success(jdgzKeyPointService.createAndSubmit
                (label,checkManId,checkManName,checkManDeptId));
    }

    /**
     * 修改并保存
     * @param jdgzydLabel 主表信息
     * @return 是否保存成功
     */
    @PostMapping("/updateAndSave")
    public Result<?> updateOnlySave(@RequestBody JdgzydLabel jdgzydLabel){
        // 设置类型为工作提示
        jdgzydLabel.setModelType(JdgzydLabelType.WORK_PROMPT.getCode());
        return Result.success(jdgzKeyPointService.updateOnlySave(jdgzydLabel));
    }

    /**
     * 修改并提交
     * @param label 主表信息
     * @param checkManId 审批人id
     * @param checkManName 审批人姓名
     * @param checkManDeptId 审批人部门id
     * @return
     */
    @PostMapping("/updateAndSubmit")
    public Result<?> updateAndSubmit(@RequestBody JdgzydLabel label,
                                     @RequestParam String checkManId,
                                     @RequestParam String checkManName,
                                     @RequestParam String checkManDeptId) {
        // 设置类型为工作提示
        label.setModelType(JdgzydLabelType.WORK_PROMPT.getCode());
        return Result.success(jdgzKeyPointService.updateAndSubmit
                (label,checkManId,checkManName,checkManDeptId));
    }

    /**
     * 科长审批
     * @param request 审批信息
     * @return 是否成功
     */
    @PostMapping("/submitCheck")
    public Result<?> submitCheck(@RequestBody JdgzCheckRequest request) {
        return Result.success(jdgzKeyPointService.submitCheck(request));
    }

    /**
     * 判断申请是否能撤回
     * @param id 主表id
     * @return 是否能撤回
     */
    @GetMapping("/checkWithdraw/{id}")
    public Result<?> checkWithdrew(@PathVariable String id) {
        return Result.success(jdgzKeyPointService.checkWithdraw(id));
    }

    /**
     * 撤回申请
     * @param id 主表id
     * @return 是否撤回成功
     */
    @DeleteMapping("/withdraw/{id}")
    public Result<?> withDrawSubmit(@PathVariable String id) {
        return Result.success(jdgzKeyPointService.withdrawSubmit(id));
    }

}