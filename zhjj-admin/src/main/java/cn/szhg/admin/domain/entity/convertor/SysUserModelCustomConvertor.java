package cn.szhg.admin.domain.entity.convertor;

import cn.szhg.admin.domain.entity.SysUserDept;
import cn.szhg.admin.domain.entity.SysUserModelCustom;
import cn.szhg.api.admin.request.DeptPageQueryRequest;
import cn.szhg.api.admin.response.data.UserDeptInfo;
import cn.szhg.api.admin.response.data.UserModelCustomInfo;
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
public interface SysUserModelCustomConvertor {
    SysUserModelCustomConvertor INSTANCE = Mappers.getMapper(SysUserModelCustomConvertor.class);

    SysUserModelCustom mapToEntity(UserModelCustomInfo userDeptInfo);

    UserModelCustomInfo mapToVo(SysUserModelCustom sysUserDept);

    List<UserModelCustomInfo> mapToVo(List<SysUserModelCustom> sysUserDept);

}
