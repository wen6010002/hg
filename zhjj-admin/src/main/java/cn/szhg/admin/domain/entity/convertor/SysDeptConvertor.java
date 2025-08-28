package cn.szhg.admin.domain.entity.convertor;

import cn.szhg.admin.domain.entity.SysDept;
import cn.szhg.api.admin.request.DeptPageQueryRequest;
import cn.szhg.api.admin.response.data.DeptInfo;
import org.mapstruct.Mapper;
import org.mapstruct.NullValueCheckStrategy;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * Description
 *
 * @author 30597
 * @since 2025-04-14 14:48
 */
@Mapper(nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface SysDeptConvertor {
    SysDeptConvertor INSTANCE = Mappers.getMapper(SysDeptConvertor.class);

    DeptInfo mapToVo(SysDept sysDept);

    List<DeptInfo> mapToVo(List<SysDept> sysDepts);

    SysDept mapToEntity(DeptInfo deptInfo);

    SysDept mapToEntity(DeptPageQueryRequest request);
}
