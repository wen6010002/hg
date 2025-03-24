package cn.szhg.sync.infrastructure.mysql.mapper;

import cn.szhg.sync.domain.entity.old.SysUserDept;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author 30597
 * @description 针对表【sys_user_dept(用户-部门表)】的数据库操作Mapper
 * @createDate 2025-02-06 02:17:46
 * @Entity com.zkbh.santongyi.sync.entity.SysUserDept
 */
public interface SysUserDeptMapper extends BaseMapper<SysUserDept> {

    Integer insertOrUpdateBatch(@Param("entities") List<SysUserDept> entities);

}




