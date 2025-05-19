package cn.szhg.grantScheludeOld.infrastructure.mysql.mapper;

import cn.szhg.grantScheludeOld.domain.entity.SysUserRole;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;


public interface SysUserRoleMapper extends BaseMapper<SysUserRole> {

    void deleteWithOutRoleId(String roleId);

    void truncate();
}




