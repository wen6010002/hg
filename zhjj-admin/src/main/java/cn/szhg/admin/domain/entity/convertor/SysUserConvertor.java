package cn.szhg.admin.domain.entity.convertor;

import cn.szhg.admin.domain.entity.SysUser;
import cn.szhg.admin.domain.entity.SysUserDept;
import cn.szhg.api.admin.request.UserPageQueryRequest;
import cn.szhg.api.admin.response.data.UserDeptRelation;
import cn.szhg.api.admin.response.data.UserInfo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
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
public interface SysUserConvertor {
    SysUserConvertor INSTANCE = Mappers.getMapper(SysUserConvertor.class);

    @Mapping(target = "userId", source = "sysUser.id")
    UserInfo mapToVo(SysUser sysUser);

    @Mapping(target = "userId", source = "sysUser.id")
    List<UserInfo> mapToVo(List<SysUser> sysUser);

    @Mapping(target = "id", source = "sysUserDTO.userId")
    SysUser mapToEntity(UserInfo sysUserDTO);

    @Mapping(target = "id", source = "request.userId")
    SysUser mapToEntity(UserPageQueryRequest request);

    SysUser mapToEntity(UserDeptRelation userDeptRelation);
}
