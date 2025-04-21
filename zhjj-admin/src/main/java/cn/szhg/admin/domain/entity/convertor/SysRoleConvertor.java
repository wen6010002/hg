package cn.szhg.admin.domain.entity.convertor;

import cn.szhg.admin.domain.entity.SysRole;
import cn.szhg.api.admin.response.data.RoleInfo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValueCheckStrategy;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * Description
 *
 * @author 30597
 * @since 2025-04-17 14:48
 */
@Mapper(nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface SysRoleConvertor {
    SysRoleConvertor INSTANCE = Mappers.getMapper(SysRoleConvertor.class);

    @Mapping(target = "roleId", source = "sysRole.id")
    RoleInfo mapToVo(SysRole sysRole);

    @Mapping(target = "roleId", source = "sysRole.id")
    List<RoleInfo> mapToVo(List<SysRole> sysRole);

    @Mapping(target = "id", source = "roleInfo.roleId")
    SysRole mapToEntity(RoleInfo roleInfo);
}
