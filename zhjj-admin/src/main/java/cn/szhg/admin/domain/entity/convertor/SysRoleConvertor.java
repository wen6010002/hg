package cn.szhg.admin.domain.entity.convertor;

import cn.szhg.admin.domain.entity.SysRole;
import cn.szhg.api.admin.request.RolePageQueryRequest;
import cn.szhg.api.admin.response.data.RoleInfo;
import org.mapstruct.Mapper;
import org.mapstruct.NullValueCheckStrategy;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 角色转换器
 *
 * @author 30597
 * @since 2025-04-17 14:48
 */
@Mapper(nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface SysRoleConvertor {
    SysRoleConvertor INSTANCE = Mappers.getMapper(SysRoleConvertor.class);

    RoleInfo mapToVo(SysRole sysRole);

    List<RoleInfo> mapToVo(List<SysRole> sysRoles);

    SysRole mapToEntity(RoleInfo roleInfo);

    SysRole mapToEntity(RolePageQueryRequest request);
}
