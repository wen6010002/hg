package cn.szhg.admin.domain.entity.convertor;

import cn.szhg.admin.domain.entity.SysPermission;
import cn.szhg.api.admin.response.data.PermissionInfo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValueCheckStrategy;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 权限对象转换器
 *
 * @author 30597
 * @since 2025-04-18 14:48
 */
@Mapper(nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface SysPermissionConvertor {
    SysPermissionConvertor INSTANCE = Mappers.getMapper(SysPermissionConvertor.class);

    @Mapping(target = "permissionId", source = "sysPermission.id")
    PermissionInfo mapToVo(SysPermission sysPermission);

    @Mapping(target = "permissionId", source = "sysPermission.id")
    List<PermissionInfo> mapToVo(List<SysPermission> sysPermission);

    @Mapping(target = "id", source = "permissionInfo.permissionId")
    SysPermission mapToEntity(PermissionInfo permissionInfo);
}
