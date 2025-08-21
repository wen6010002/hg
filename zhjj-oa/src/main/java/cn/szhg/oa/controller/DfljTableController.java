package cn.szhg.oa.controller;

import cn.szhg.oa.domain.entity.request.DfljTablePageQueryRequest;
import cn.szhg.oa.service.DfljTableService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 档案流转表控制器
 * @author system
 * @since 2025-08-20
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/dflj")
public class DfljTableController {

    private final DfljTableService dfljTableService;

    /**
     * 党廉申请分页查询
     * @param request 分页查询请求参数
     * @return 分页结果
     */
    @GetMapping("/page")
    public Result<?> page(DfljTablePageQueryRequest request) {
        return Result.success(dfljTableService.queryPage(request));
    }
}
