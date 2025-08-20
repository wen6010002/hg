package cn.szhg.oa.service.impl;

import cn.szhg.api.oa.request.DfljTablePageQueryRequest;
import cn.szhg.base.response.PageResponse;
import cn.szhg.oa.domain.entity.DfljTable;
import cn.szhg.oa.infrastructure.mysql.mapper.DfljTableMapper;
import cn.szhg.oa.service.DfljTableService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 档案流转表服务实现
 * @author system
 * @since 2025-08-20
 */
@Service
public class DfljTableServiceImpl extends ServiceImpl<DfljTableMapper, DfljTable> implements DfljTableService {

    @Override
    public PageResponse<DfljTable> pageQuery(DfljTablePageQueryRequest request) {
        Page<DfljTable> page = new Page<>(request.getCurrentPage(), request.getPageSize());
        
        LambdaQueryWrapper<DfljTable> queryWrapper = new LambdaQueryWrapper<>();
        
        // 构建查询条件
        if (StringUtils.isNotBlank(request.getAppDeptId())) {
            queryWrapper.eq(DfljTable::getAppDeptId, request.getAppDeptId());
        }
        if (StringUtils.isNotBlank(request.getNumber())) {
            queryWrapper.like(DfljTable::getNumber, request.getNumber());
        }
        if (StringUtils.isNotBlank(request.getCustomsNumber())) {
            queryWrapper.like(DfljTable::getCustomsNumber, request.getCustomsNumber());
        }
        if (StringUtils.isNotBlank(request.getApplicationDept())) {
            queryWrapper.like(DfljTable::getApplicationDept, request.getApplicationDept());
        }
        if (request.getStartTimeBegin() != null) {
            queryWrapper.ge(DfljTable::getStartTime, request.getStartTimeBegin());
        }
        if (request.getStartTimeEnd() != null) {
            queryWrapper.le(DfljTable::getStartTime, request.getStartTimeEnd());
        }
        if (StringUtils.isNotBlank(request.getState())) {
            queryWrapper.eq(DfljTable::getState, request.getState());
        }
        if (StringUtils.isNotBlank(request.getAppId())) {
            queryWrapper.eq(DfljTable::getAppId, request.getAppId());
        }
        if (StringUtils.isNotBlank(request.getAppName())) {
            queryWrapper.like(DfljTable::getAppName, request.getAppName());
        }
        if (StringUtils.isNotBlank(request.getDeptId())) {
            queryWrapper.eq(DfljTable::getDeptId, request.getDeptId());
        }
        if (StringUtils.isNotBlank(request.getDeptName())) {
            queryWrapper.like(DfljTable::getDeptName, request.getDeptName());
        }
        
        // 添加删除标志过滤
        queryWrapper.ne(DfljTable::getDelFlag, "1");
        
        // 按创建时间倒序
        queryWrapper.orderByDesc(DfljTable::getCreateDate);
        
        IPage<DfljTable> pageResult = this.page(page, queryWrapper);
        
        PageResponse<DfljTable> response = new PageResponse<>();
        response.setSuccess(true);
        response.setDatas(pageResult.getRecords());
        response.setCurrentPage((int) pageResult.getCurrent());
        response.setPageSize((int) pageResult.getSize());
        response.setTotal((int) pageResult.getTotal());
        response.setTotalPage((int) pageResult.getPages());
        
        return response;
    }

    @Override
    public List<DfljTable> getByAppDeptId(String appDeptId) {
        LambdaQueryWrapper<DfljTable> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(DfljTable::getAppDeptId, appDeptId)
                   .ne(DfljTable::getDelFlag, "1")
                   .orderByDesc(DfljTable::getCreateDate);
        return this.list(queryWrapper);
    }

    @Override
    public List<DfljTable> getByState(String state) {
        LambdaQueryWrapper<DfljTable> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(DfljTable::getState, state)
                   .ne(DfljTable::getDelFlag, "1")
                   .orderByDesc(DfljTable::getCreateDate);
        return this.list(queryWrapper);
    }

    @Override
    public List<DfljTable> getByAppId(String appId) {
        LambdaQueryWrapper<DfljTable> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(DfljTable::getAppId, appId)
                   .ne(DfljTable::getDelFlag, "1")
                   .orderByDesc(DfljTable::getCreateDate);
        return this.list(queryWrapper);
    }
}