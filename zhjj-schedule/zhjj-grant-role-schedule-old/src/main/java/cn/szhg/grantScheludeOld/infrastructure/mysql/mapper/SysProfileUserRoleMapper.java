package cn.szhg.grantScheludeOld.infrastructure.mysql.mapper;


import cn.szhg.grantScheludeOld.domain.entity.SysProfileUserRole;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;


public interface SysProfileUserRoleMapper extends BaseMapper<SysProfileUserRole> {
    void truncate();
}
