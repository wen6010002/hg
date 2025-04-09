package cn.szhg.mastersync.infrastructure.mysql.mapper;

import cn.szhg.mastersync.domain.entity.master.SysUser;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
* @author 30597
* @description 针对表【sys_user】的数据库操作Mapper
* @createDate 2025-03-28 15:07:49
* @Entity cn.szhg.mastersync.domain.entity.master.SysUser
*/
public interface SysUserMapper extends BaseMapper<SysUser> {

    String getIdByUserSantongyiId(String userSantongyiId);

}




