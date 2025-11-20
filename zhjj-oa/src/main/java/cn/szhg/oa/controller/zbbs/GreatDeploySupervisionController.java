package cn.szhg.oa.controller.zbbs;

import cn.szhg.oa.domain.entity.zbbs.GreatDeploySupervision;
import cn.szhg.oa.domain.entity.zbbs.request.GreatDeploySupervisionPageQueryRequest;
import cn.szhg.oa.domain.service.zbbs.GreatDeploySupervisionService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 重大部署监督检查表控制器
 * @author jinwuang
 * @since 2025-08-28
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/zbbs")
public class GreatDeploySupervisionController {

    private final GreatDeploySupervisionService greatDeploySupervisionService;

    /**
     * 分页查询
     * @param request 查询条件
     * @return 分页结果
     */
    @GetMapping("/page")
    public Result<?> page(GreatDeploySupervisionPageQueryRequest request) {
        return Result.success(greatDeploySupervisionService.queryPage(request));
    }

    /**
     * 新增重大部署监督检查记录
     * @param greatDeploySupervision 记录信息
     * @return 新增结果
     */
    @PostMapping("/add")
    public Result<?> add(@RequestBody GreatDeploySupervision greatDeploySupervision) {
        return Result.success(greatDeploySupervisionService.addGreatDeploySupervision(greatDeploySupervision));
    }

    /**
     * 根据ID查询详情
     * @param id 主键ID
     * @return 详情信息
     */
    @GetMapping("/{id}")
    public Result<?> detail(@PathVariable String id) {
        return Result.success(greatDeploySupervisionService.getById(id));
    }


    /**
     * 修改重大部署监督检查记录
     * @param greatDeploySupervision 记录信息
     * @return 修改结果
     */
    @PostMapping("/update")
    public Result<?> update(@RequestBody GreatDeploySupervision greatDeploySupervision) {
        return Result.success(greatDeploySupervisionService.updateGreatDeploySupervision(greatDeploySupervision));
    }

    /**
     * 删除重大部署监督检查记录
     * @param id 记录ID
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    public Result<?> delete(@PathVariable String id) {
        return Result.success(greatDeploySupervisionService.deleteById(id));
    }

    /**
     * 提交重大部署监督检查记录
     * @param id 记录ID
     * @return 提交结果
     */
    @PostMapping("/submit/{id}")
    public Result<?> submit(@PathVariable String id) {
        return Result.success(greatDeploySupervisionService.submitGreatDeploySupervision(id));
    }
}