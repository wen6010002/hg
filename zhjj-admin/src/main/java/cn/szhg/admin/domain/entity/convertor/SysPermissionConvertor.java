package cn.szhg.admin.domain.entity.convertor;

import cn.szhg.admin.domain.entity.SysPermission;
import cn.szhg.api.admin.request.PermissionPageQueryRequest;
import cn.szhg.api.admin.response.data.PermissionInfo;
import org.mapstruct.Mapper;
import org.mapstruct.NullValueCheckStrategy;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 权限转换器
 *
 * @author 30597
 * @since 2025-04-18 14:48
 */
@Mapper(nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface SysPermissionConvertor {
    SysPermissionConvertor INSTANCE = Mappers.getMapper(SysPermissionConvertor.class);

    PermissionInfo mapToVo(SysPermission sysPermission);

    List<PermissionInfo> mapToVo(List<SysPermission> sysPermissions);

    SysPermission mapToEntity(PermissionInfo permissionInfo);

    SysPermission mapToEntity(PermissionPageQueryRequest request);
}
