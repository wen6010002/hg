package cn.szhg.admin.domain.entity.convertor;

import cn.szhg.admin.domain.entity.SysUserDept;
import cn.szhg.admin.domain.entity.SysUserModelCustoms;
import cn.szhg.api.admin.request.DeptPageQueryRequest;
import cn.szhg.api.admin.response.data.UserDeptInfo;
import cn.szhg.api.admin.response.data.UserModelCustomInfo;
import org.mapstruct.Mapper;
import org.mapstruct.NullValueCheckStrategy;
import org.mapstruct.factory.Mappers;
import org.springframework.stereotype.Component;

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

    SysUserModelCustoms mapToEntity(UserModelCustomInfo userDeptInfo);

    UserModelCustomInfo mapToVo(SysUserModelCustoms sysUserDept);

    List<UserModelCustomInfo> mapToVo(List<SysUserModelCustoms> sysUserDept);



}
