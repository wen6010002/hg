package cn.szhg.mastersync.infrastructure.mysql.mapper;

import cn.szhg.mastersync.domain.entity.master.SysUserDept;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.codehaus.groovy.runtime.StreamGroovyMethods;

import java.util.List;

/**
* @author 30597
* @description 针对表【sys_user_dept(用户-部门表)】的数据库操作Mapper
* @createDate 2025-03-28 15:07:03
* @Entity cn.szhg.mastersync.domain.SysUserDept
*/
public interface SysUserDeptMapper extends BaseMapper<SysUserDept> {

    String getIdByUserSantongyiIdAndDeptSantongyiId(String userSantongyiId, String deptSantongyiId);

    List<SysUserDept> selectIdsByUserSantongyiIdAndDeptSantongyiId(@Param("pair") List<SysUserDept> santongyiUserIdAndsantongyiDeptIdList);
}




