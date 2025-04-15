package cn.szhg.admin.domain.convertor;

import cn.szhg.admin.domain.entity.SysDept;
import cn.szhg.admin.domain.entity.SysUser;
import cn.szhg.api.admin.response.data.DeptInfo;
import cn.szhg.api.admin.response.data.UserInfo;
import org.mapstruct.Mapper;
import org.mapstruct.NullValueCheckStrategy;
import org.mapstruct.factory.Mappers;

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

    SysDept mapToEntity(DeptInfo deptInfo);
}
