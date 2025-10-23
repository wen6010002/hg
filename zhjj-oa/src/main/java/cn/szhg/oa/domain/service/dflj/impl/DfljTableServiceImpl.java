package cn.szhg.oa.domain.service.dflj.impl;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.api.oa.response.data.DfljTableVO;
import cn.szhg.oa.domain.entity.dflj.BusDfljPerson;
import cn.szhg.oa.domain.entity.dflj.DfljTable;
import cn.szhg.oa.domain.entity.dflj.DfljTablePerson;
import cn.szhg.oa.domain.entity.dflj.request.DfljTablePageQueryRequest;
import cn.szhg.oa.domain.enums.common.type.OaModelTypeEnums;
import cn.szhg.oa.domain.enums.common.type.ProcessOperateTypeEnums;
import cn.szhg.oa.domain.enums.dflj.state.DfljStateEnum;
import cn.szhg.oa.domain.service.common.SysProcessService;
import cn.szhg.oa.domain.service.dflj.BusDfljPersonService;
import cn.szhg.oa.domain.service.dflj.DfljTablePersonService;
import cn.szhg.oa.domain.service.dflj.DfljTableService;
import cn.szhg.oa.infrastructure.mysql.mapper.DfljTableMapper;
import cn.szhg.web.vo.Result;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 档案流转表服务实现
 * @author system
 * @since 2025-08-20
 */
@Service
@RequiredArgsConstructor
public class DfljTableServiceImpl extends ServiceImpl<DfljTableMapper, DfljTable> implements DfljTableService {


    private  final DfljTablePersonService dfljTablePersonService;

    private final SysProcessService sysProcessService;

    private final BusDfljPersonService busDfljPersonService;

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
                .ge(ObjectUtil.isNotEmpty(request.getCallBackTimeStart()), DfljTable::getAdditDate, request.getCallBackTimeStart())
                .le(ObjectUtil.isNotEmpty(request.getCallBackTimeEnd()), DfljTable::getAdditDate, request.getCallBackTimeEnd())
                .ge(ObjectUtil.isNotEmpty(request.getCreateTimeStart()), DfljTable::getCreateTime, request.getCreateTimeStart())
                .le(ObjectUtil.isNotEmpty(request.getCreateTimeEnd()), DfljTable::getCreateTime, request.getCreateTimeEnd())
                .orderByDesc(DfljTable::getCreateDate);

        // 执行分页查询
        return page(page, queryWrapper);

    }

    @Override
    public IPage<DfljTable> queryPageForLianzheng(DfljTablePageQueryRequest request) {
//        Page<DfljTable> page=new Page<>(request.getCurrentPage(), request.getPageSize());
//
//        LambdaQueryWrapper<DfljTable> queryWrapper = new LambdaQueryWrapper<>();
//
//        queryWrapper
        return null;
    }

    @Override
    public boolean deleteById(String id) {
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
    public List<DfljTableVO> getDataByCodeAndStatus(String code, String status) {
        LambdaQueryWrapper<BusDfljPerson> personEntityWrapper = new LambdaQueryWrapper<>();
        personEntityWrapper.eq(BusDfljPerson::getCustomsNumber, code);
        Set<String> mainIdSet = busDfljPersonService.list(personEntityWrapper).stream().map(BusDfljPerson::getLjshId).collect(Collectors.toSet());
        if (mainIdSet.size() == 0) {
            return new ArrayList<>();
        }
        LambdaQueryWrapper<DfljTable> tableEntityWrapper = new LambdaQueryWrapper<>();
        tableEntityWrapper.in(DfljTable::getId, mainIdSet)
                .eq(DfljTable::getState, status)
                .orderByDesc(DfljTable::getProfileFinishTime);
        List<DfljTable> list = this.list(tableEntityWrapper);
        return list.stream()
                .filter(Objects::nonNull)
                .map(dfljTable -> {
                    DfljTableVO busDfljTable = new DfljTableVO();
                    busDfljTable.setDate(dfljTable.getProfileFinishTime().toLocalDate());
                    busDfljTable.setContent(dfljTable.getOriginComment());
                    busDfljTable.setBucket("dflj"); // todo 改为动态
                    busDfljTable.setProfilePath(dfljTable.getProfilePdfPath());
                    return busDfljTable;
                })
                .collect(Collectors.toList());
    }

    @Override
    public Boolean addDfljTable(DfljTable dfljTable) {
        dfljTable.setState(ProcessOperateTypeEnums.NOT_OPERATED.getCode());
        // 1.先存储 主表
        save(dfljTable);
        // 2.存储人物信息从表
        List<DfljTablePerson> list = dfljTable.getPersonList();
        dfljTablePersonService.saveBatch(list);
        // 3.生成流程信息(添加流程)
        sysProcessService.saveDraft(dfljTable.getId(), OaModelTypeEnums.DFLJ, "123",null,null,null);
        return true;
    }

    @Override
    public Boolean updateDfljTable(DfljTable dfljTable) {
        return updateById(dfljTable);
    }

    @Override
    public Boolean submitDfljTable(String id) {
        // 1.修改数据状态
        DfljTable dfljTable = getById(id);
        dfljTable.setState(ProcessOperateTypeEnums.PASS.getCode());
        updateById(dfljTable);
        // 2.添加流程信息

        return true;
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

    @Override
    public Result<?> rollBack(String id) {
        DfljTable dfljTable = getById(id);
        if (dfljTable == null) {
            return Result.error("404", "文件不存在！");
        }
        //可以撤回消息
        if (dfljTable.getState().equals(ProcessOperateTypeEnums.PASS.getCode())) {
            //更改消息撤回后的状态，修改流程信息
            dfljTable.setState(ProcessOperateTypeEnums.NOT_OPERATED.getCode());
            dfljTable.setAuditId(null);
            dfljTable.setAuditName(null);
            dfljTable.setAdditDate(null);
            updateById(dfljTable);
            return Result.success("可以撤回");
        }
        //消息不可撤回
        else {
            return Result.error("500", "文件被处理,不可以撤回");
        }
    }
}
