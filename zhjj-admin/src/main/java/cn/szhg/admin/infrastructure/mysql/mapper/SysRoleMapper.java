package cn.szhg.admin.infrastructure.mysql.mapper;

import cn.szhg.admin.domain.entity.SysRole;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author 30597
* @description 针对表【sys_role】的数据库操作Mapper
* @createDate 2025-04-17 10:40:29
* @Entity cn.szhg.admin.domain.entity.SysRole
*/
@Mapper
public interface SysRoleMapper extends BaseMapper<SysRole> {

    /**
     * 根据模块类型获取角色名称列表
     */
    List<String> getRoleListByPermissionsId(@Param("ids") List<String> ids);
}