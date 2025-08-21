package cn.szhg.oa.service.impl;

import cn.hutool.core.util.StrUtil;
import cn.szhg.oa.domain.entity.DfljTable;
import cn.szhg.oa.domain.entity.request.DfljTablePageQueryRequest;
import cn.szhg.oa.infrastructure.mysql.mapper.DfljTableMapper;
import cn.szhg.oa.service.DfljTableService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 档案流转表服务实现
 * @author system
 * @since 2025-08-20
 */
@Service
public class DfljTableServiceImpl extends ServiceImpl<DfljTableMapper, DfljTable> implements DfljTableService {

    @Override
    public IPage<DfljTable> queryPage(DfljTablePageQueryRequest request) {
        // 创建分页对象
        Page<DfljTable> page = new Page<>(request.getCurrentPage(), request.getPageSize());

        // 创建查询条件
        LambdaQueryWrapper<DfljTable> queryWrapper = new LambdaQueryWrapper<>();


        // 根据用户要求的字段构建查询条件
        queryWrapper.like(StrUtil.isNotBlank(request.getProfileFromName()), DfljTable::getProfileFromName, request.getProfileFromName())
                .like(StrUtil.isNotBlank(request.getPersonInfoDetail()), DfljTable::getPersonInfoDetail, request.getPersonInfoDetail())
                .eq(StrUtil.isNotBlank(request.getState()), DfljTable::getState, request.getState())
                .ge(request.getCallBackTimeStart() != null, DfljTable::getAdditDate, request.getCallBackTimeStart())
                .le(request.getCallBackTimeEnd() != null, DfljTable::getAdditDate, request.getCallBackTimeEnd())
                .ge(request.getCreateTimeStart() != null, DfljTable::getCreateTime, request.getCreateTimeStart())
                .le(request.getCreateTimeEnd() != null, DfljTable::getCreateTime, request.getCreateTimeEnd())
                .orderByDesc(DfljTable::getCreateDate);

        // 执行分页查询
        return page(page, queryWrapper);
    }
}
