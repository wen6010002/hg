package cn.szhg.tduck.system.mapper;

import cn.szhg.tduck.system.entity.SysMenuEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 菜单表 数据层
 *
 * @author smalljop
 */

public interface SysMenuMapper extends BaseMapper<SysMenuEntity> {

    /**
     * 查询所有的【可正常使用】的【未删除】的【可显示】的菜单列表(路由显示菜单)
     *
     * @return 菜单列表
     */
    List<SysMenuEntity> selectMenuTreeAll();

    /**
     * 根据用户ID查询该用户所有的【可正常使用】的【未删除】的【可显示】的菜单列表(路由显示菜单)
     *
     * @param userId 用户ID
     * @return 菜单列表
     */
    List<SysMenuEntity> selectMenuTreeByUserId(@Param("userId") String userId);

    /**
     * 查询所有菜单列表(系统管理显示菜单)
     *
     * @param menu 查询条件
     * @return 菜单列表
     */
    List<SysMenuEntity> selectMenuList(@Param("entity") SysMenuEntity menu);

    /**
     * 通过用户id查询该用户的所有菜单列表(系统管理显示菜单)
     *
     * @param menu   查询条件
     * @param userId 用户id
     * @return 用户的菜单列表
     */
    List<SysMenuEntity> selectMenuListByUserId(@Param("entity") SysMenuEntity menu, @Param("userId") String userId);

    /**
     * 根据角色ID查询其拥有菜单id列表
     *
     * @param roleId            角色ID
     * @param menuCheckStrictly 菜单树选择项是否关联显示
     * @return 菜单id列表
     */
    List<String> selectMenuIdListByRoleId(@Param("roleId") String roleId, @Param("menuCheckStrictly") boolean menuCheckStrictly);

    /**
     * 根据用户ID查询权限列表
     *
     * @param userId 用户ID
     * @return 权限列表
     */
    List<String> selectMenuPermsByUserId(@Param("userId") String userId);

}
