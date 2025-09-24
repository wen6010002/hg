package cn.szhg.profile.controller.lianzheng;

import cn.szhg.profile.domain.service.lianzheng.LianzhengService;
import cn.szhg.profile.vo.lianzheng.SysUserSynVO;
import cn.szhg.web.vo.Result;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/**
 * 干部廉政档案
 *
 * @author jinwuang
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/lianzheng")
public class LianzhengController {

    private final LianzhengService lianzhengService;

    /**
     * 干部廉政档案-获取单位列表
     *
     * @return 单位树形结构列表
     */
    @GetMapping("/getDeptTree")
    public Result<?> getDeptTree() {
        return Result.success(lianzhengService.getDeptTree());
    }

    /**
     * 干部廉政档案-分页查询
     *
     * @param page 分页参数
     * @param code 关号
     * @param name 姓名
     * @return 分页查询结果
     */
    @GetMapping("/queryPage")
    public Result<?> queryPage(Page<SysUserSynVO> page, String code, String name) {
        return Result.success(lianzhengService.queryPage(page, code, name));
    }

    /**
     * 干部廉政档案-搜索(按部门搜索)统计
     *
     * @param deptId 部门Id
     * @return 部门人员统计信息
     */
    @GetMapping("/getCountByDept")
    public Result<?> getCountByDept(String deptId)  {
        return Result.success(lianzhengService.getCountByDept(deptId));
    }
}
