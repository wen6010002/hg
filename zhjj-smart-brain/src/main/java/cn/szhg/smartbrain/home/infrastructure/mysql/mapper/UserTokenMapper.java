package cn.szhg.smartbrain.home.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.home.entity.UserEntity;
import org.apache.ibatis.annotations.*;

@Mapper
public interface UserTokenMapper {

    UserEntity selectOne(@Param("token") String token);
}
