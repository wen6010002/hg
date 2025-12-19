package cn.szhg.admin.infrastructure.mysql.mapper;

import cn.szhg.admin.domain.entity.SysPermissionMenu;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 权限菜单关联表 数据层
 */
@Mapper
public interface SysPermissionMenuMapper extends BaseMapper<SysPermissionMenu> {

    /**
     * 根据菜单ID获取权限标识列表
     *
     * @param menuId 菜单ID
     * @return 权限标识列表
     */
    List<String> getPermitsByMenuId(@Param("menuId") String menuId);

    /**
     * 根据菜单ID删除权限菜单关联
     *
     * @param menuId 菜单ID
     * @return 删除的行数
     */
    int deleteByMenuId(@Param("menuId") String menuId);
}
