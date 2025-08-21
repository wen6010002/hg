package cn.szhg.oa.controller;

import cn.szhg.oa.domain.entity.request.DfljTablePageQueryRequest;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.oa.domain.entity.DfljTable;
import cn.szhg.oa.service.DfljTableService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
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
    @PostMapping("/page")
    public ResponseEntity<IPage<DfljTable>> page(@RequestBody DfljTablePageQueryRequest request) {
        // 创建分页对象
        Page<DfljTable> page = new Page<>(request.getCurrentPage(), request.getPageSize());

        // 创建查询条件
        LambdaQueryWrapper<DfljTable> queryWrapper = new LambdaQueryWrapper<>();


        // 根据用户要求的字段构建查询条件
        queryWrapper.eq(request.getAppDeptId() != null, DfljTable::getAppDeptId, request.getAppDeptId())
                   .like(StringUtils.hasText(request.getApplicationDept()), DfljTable::getApplicationDept, request.getApplicationDept())
                   .eq(StringUtils.hasText(request.getState()), DfljTable::getState, request.getState())
                   .like(StringUtils.hasText(request.getAppName()), DfljTable::getAppName, request.getAppName())
                   .like(StringUtils.hasText(request.getDeptName()), DfljTable::getDeptName, request.getDeptName())
                   .ge(request.getStartTimeBegin() != null, DfljTable::getStartTime, request.getStartTimeBegin())
                   .le(request.getStartTimeEnd() != null, DfljTable::getStartTime, request.getStartTimeEnd())
                   .orderByDesc(DfljTable::getCreateDate);

        // 执行分页查询
        IPage<DfljTable> result = dfljTableService.page(page, queryWrapper);

        return ResponseEntity.ok(result);
    }
}
