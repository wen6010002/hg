package cn.szhg.oa.controller;

import cn.szhg.oa.domain.entity.request.DfljTablePageQueryRequest;
import cn.szhg.oa.domain.enums.dflj.type.DfljTypeEnum;
import cn.szhg.oa.service.DfljTableService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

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

    /**
     * 删除档案流转记录（仅草稿状态可删除）
     * @param id 记录ID
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    public Result<?> delete(@PathVariable Long id) {
        return Result.success(dfljTableService.deleteById(id));
    }

    /**
     * 查询所有调风链纪类型枚举
     * @return 类型列表
     */
    @GetMapping("/types")
    public Result<List<DfljTypeEnum>> getAllTypes() {
        List<DfljTypeEnum> typeList = Arrays.asList(DfljTypeEnum.values());
        return Result.success(typeList);
    }
}
