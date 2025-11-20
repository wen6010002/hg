package cn.szhg.oa.controller.dflj;

import cn.szhg.oa.domain.entity.dflj.DfMain;
import cn.szhg.oa.domain.entity.dflj.request.DfljCheckRequest;
import cn.szhg.oa.domain.entity.dflj.request.DfljPageQueryRequest;
import cn.szhg.oa.domain.service.dflj.DfMainService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 党风廉政意见回复信息控制器
 *
 * @author jin
 */
@RestController
@RequestMapping("/dflj_main")
@RequiredArgsConstructor
public class DfMainController {

    private final DfMainService dfMainService;

    /**
     * 保存主表及人员信息
     *
     * @param dfMain 主表及人员信息
     * @return 是否成功
     */
    @PostMapping("/save")
    public Result<?> saveInfo(@RequestBody DfMain dfMain) {
        return Result.success(dfMainService.saveInfo(dfMain));
    }

    /**
     * 根据ID查询详情（含人员）
     *
     * @param id 主表ID
     * @return 主表及人员信息
     */
    @GetMapping("/{id}")
    public Result<?> getById(@PathVariable String id) {
        return Result.success(dfMainService.getInfoById(id));
    }

    /**
     * 分页查询
     *
     * @param request 查询参数
     * @return 分页结果
     */
    @GetMapping("/page")
    public Result<?> queryPage(DfljPageQueryRequest request) {
        return Result.success(dfMainService.queryPage(request));
    }

    /**
     * 更新主表及人员
     */
    @PostMapping("update")
    public Result<?> updateInfo(@RequestBody DfMain dfMain) {
        return Result.success(dfMainService.updateInfo(dfMain));
    }

    /**
     * 删除（逻辑删除）
     */
    @PostMapping("delete/{id}")
    public Result<?> delete(@PathVariable String id) {
        return Result.success(dfMainService.deleteInfo(id));
    }

    /**
     * 提交
     *
     * @param id 主表ID
     * @return 是否提交成功
     */
    @PostMapping("/submit")
    public Result<?> submitInfo(@RequestParam String id, @RequestParam String checkManDeptId){
        return Result.success(dfMainService.submitInfo(id, checkManDeptId));
    }

    /**
     * 审批
     *
     * @param request request
     * @return 是否提交成功
     */
    @PostMapping("/submitCheck")
    public Result<?> submitCheck(@RequestBody DfljCheckRequest  request){
        return Result.success(dfMainService.submitCheck(request));
    }
}