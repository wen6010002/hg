package cn.szhg.oa.service.dflj.impl;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.api.oa.response.data.BusDfljTable;
import cn.szhg.oa.domain.entity.dflj.DfljTable;
import cn.szhg.oa.domain.entity.dflj.request.DfljTablePageQueryRequest;
import cn.szhg.oa.domain.enums.dflj.state.DfljStateEnum;
import cn.szhg.oa.infrastructure.mysql.mapper.DfljTableMapper;
import cn.szhg.oa.service.dflj.DfljTableService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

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
                .ge(ObjectUtil.isNotEmpty(request.getCallBackTimeStart() ), DfljTable::getAdditDate, request.getCallBackTimeStart())
                .le(ObjectUtil.isNotEmpty(request.getCallBackTimeEnd()), DfljTable::getAdditDate, request.getCallBackTimeEnd())
                .ge(ObjectUtil.isNotEmpty(request.getCreateTimeStart()), DfljTable::getCreateTime, request.getCreateTimeStart())
                .le(ObjectUtil.isNotEmpty(request.getCreateTimeEnd()), DfljTable::getCreateTime, request.getCreateTimeEnd())
                .orderByDesc(DfljTable::getCreateDate);

        // 执行分页查询
        return page(page, queryWrapper);
    }

    @Override
    public boolean deleteById(Long id) {
        // 检查记录是否存在
        DfljTable dfljTable = getById(id);
        // 检查状态是否为草稿
        if (dfljTable == null || !String.valueOf(DfljStateEnum.DRAFT.getCode()).equals(dfljTable.getState())) {
            return Boolean.FALSE;
        }
        // 执行删除操作
        return removeById(id);
    }

    @Override
    public List<BusDfljTable> getDataByCodeAndStatus(String code, String status) {
        LambdaQueryWrapper<DfljTable> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(DfljTable::getCustomsNumber, code)
                .eq(DfljTable::getState, status);
        List<DfljTable> list = list(queryWrapper);
        List<BusDfljTable> busDfljTableList = new ArrayList<>();
        for(DfljTable dfljTable : list){
            BusDfljTable busDfljTable = new BusDfljTable();
            busDfljTable.setDate(dfljTable.getCreateDate());
            busDfljTable.setContent(dfljTable.getOriginComment());
            busDfljTableList.add(busDfljTable);
        }
        return busDfljTableList;
    }

    @Override
    public Boolean addDfljTable(DfljTable dfljTable) {
        // 1.先存储 主表

        // 2.存储人物信息从表

        // 3.生成流程信息(添加流程)
        return null;
    }

    @Override
    public Boolean updateDfljTable(DfljTable dfljTable) {
        return updateById(dfljTable);
    }

    @Override
    public Boolean submitDfljTable(String id) {
        // 1.修改数据状态

        // 2.添加流程信息

        return null;
    }

    @Override
    public DfljTable previewDfljTable(String id) {
        // 1.查询主表数据
        DfljTable dfljTable = getById(id);
        // 2.查询人物信息从表数据

        // 3.查询流程信息

        return dfljTable;
    }

    @Override
    public Object statisticsDfljTable(LocalDate createTimeStart, LocalDate createTimeEnd) {
        return null;
    }

    @Override
    public void exportDataDfljTable(DfljTablePageQueryRequest request) {
        // 查询数据然后导出
    }

    @Override
    public void exportLetterDfljTable(DfljTablePageQueryRequest request) {
        // 查询文件信息 然后打包成zip 然后导出

    }
}
