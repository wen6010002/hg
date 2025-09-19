package cn.szhg.admin.infrastructure.mysql.mapper;

import cn.szhg.admin.domain.entity.SysMenu;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author lichong
 * @description 针对表【sys_menu】的数据库操作Mapper
 * @createDate 2025-04-16 10:40:50
 * @Entity cn.szhg.admin.domain.po.SysDept
 */
public interface SysMenuMapper extends BaseMapper<SysMenu> {

    List<SysMenu> getMenhuMenu(String name);

    /**
     * 根据权限ID列表获取菜单ID列表
     *
     * @param permissionIds 权限ID列表
     * @param type          权限类型
     * @return 菜单ID列表
     */
    List<String> getMenuIdsByPermissionIds(@Param("permissionIds") List<String> permissionIds,@Param("type") String type);

    /**
     * 根据类型查询权限ID
     * @param type 模块类型
     * @return 权限ID列表
     */
    List<String> getPermissionsIdByType(@Param("type") String type);
}




