package cn.szhg.admin.domain.entity.convertor;

import cn.szhg.admin.domain.entity.SysUserDept;
import cn.szhg.api.admin.request.DeptPageQueryRequest;
import cn.szhg.api.admin.response.data.UserDeptInfo;
import cn.szhg.api.admin.response.data.UserDeptRelation;
import org.mapstruct.Mapper;
import org.mapstruct.NullValueCheckStrategy;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * Description
 *
 * @author 30597
 * @since 2025-04-30 15:27
 */
@Mapper(nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface SysUserDeptConvertor {
    SysUserDeptConvertor INSTANCE = Mappers.getMapper(SysUserDeptConvertor.class);

    SysUserDept mapToEntity(UserDeptInfo userDeptInfo);

    UserDeptInfo mapToVo(SysUserDept sysUserDept);

    List<UserDeptInfo> mapToVo(List<SysUserDept> sysUserDept);

    SysUserDept mapToEntity(DeptPageQueryRequest request);

    SysUserDept mapToEntity(UserDeptRelation userDeptRelation);
}
