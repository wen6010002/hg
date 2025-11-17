package cn.szhg.profile.controller.lianzheng;

import cn.szhg.api.admin.request.LianzhengRequest;
import cn.szhg.profile.domain.service.lianzheng.LianzhengService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/**
 * 干部廉政档案控制器
 * 提供干部廉政档案相关的查询接口，包括单位树形查询、档案分页查询、
 * 按部门统计查询等功能
 *
 * @author jinwuang
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/lianzheng")
public class LianzhengController {

    private final LianzhengService lianzhengService;

    /**
     * 获取干部廉政档案-单位树形列表
     * 查询所有单位并构建树形结构，用于档案管理系统的部门导航
     *
     * @return 单位树形结构列表数据
     */
    @GetMapping("/getDeptTree")
    public Result<?> getDeptTree() {
        return Result.success(lianzhengService.getDeptTree());
    }

    /**
     * 获取干部廉政档案-分页查询
     * 根据查询条件分页获取干部廉政档案信息
     *
     * @param request 包含查询条件的请求参数（如单位名称、干部名称等）
     * @return 分页查询结果数据
     */
    @GetMapping("/queryPage")
    public Result<?> queryPage(LianzhengRequest request) {
        return Result.success(lianzhengService.queryPage(request));
    }

    /**
     * 获取干部廉政档案-按部门统计查询
     * 根据部门ID统计该部门下的干部廉政档案数量
     *
     * @param deptId 部门ID
     * @return 部门人员统计信息数据
     */
    @GetMapping("/getCountByDept")
    public Result<?> getCountByDept(String deptId)  {
        return Result.success(lianzhengService.getCountByDept(deptId));
    }
}
