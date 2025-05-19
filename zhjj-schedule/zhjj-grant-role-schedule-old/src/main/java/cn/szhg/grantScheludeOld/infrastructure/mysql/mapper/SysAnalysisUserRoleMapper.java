package cn.szhg.grantScheludeOld.infrastructure.mysql.mapper;


import cn.szhg.grantScheludeOld.domain.entity.SysAnalysisUserRole;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

public interface SysAnalysisUserRoleMapper extends BaseMapper<SysAnalysisUserRole> {

    void truncate();
}
