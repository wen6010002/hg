package cn.szhg.tduck.system.service;

import cn.szhg.tduck.system.entity.SysMenuEntity;
import cn.szhg.tduck.system.vo.RouterVO;
import cn.szhg.tduck.system.vo.TreeSelectVO;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Set;

/**
 * 菜单 业务层
 *
 * @author smalljop
 */
public interface SysMenuService extends IService<SysMenuEntity> {

    /**
     * 根据用户查询系统菜单列表(系统管理显示菜单)
     *
     * @param userId 用户ID
     * @return 菜单列表
     */
    List<SysMenuEntity> getMenuList(String userId);

    /**
     * 根据用户查询系统菜单列表(系统管理显示菜单)
     *
     * @param menu   菜单信息
     * @param userId 用户ID
     * @return 菜单列表
     */
    List<SysMenuEntity> getMenuList(SysMenuEntity menu, String userId);

    /**
     * 根据用户ID查询菜单树信息 (路由显示菜单)
     *
     * @param userId 用户ID
     * @return 菜单列表
     */
    List<SysMenuEntity> getMenuTreeByUserId(String userId);

    /**
     * 获取菜单树信息(没有使用过)
     *
     * @return 选中菜单列表
     */
    List<SysMenuEntity> getMenuTreeAll();

    /**
     * 根据用户ID查询权限
     *
     * @param userId 用户ID
     * @return 权限列表
     */
    Set<String> getMenuPermsByUserId(String userId);

    /**
     * 根据角色ID查询菜单树信息
     *
     * @param roleId 角色ID
     * @return 选中菜单列表
     */
    List<String> getMenuListByRoleId(String roleId);

    /**
     * 根据菜单id判断是否存在菜单子节点
     *
     * @param menuId 菜单ID
     * @return 结果 true 存在 false 不存在
     */
    boolean hasChildByMenuId(String menuId);

    /**
     * 查询菜单是否存在角色
     *
     * @param menuId 菜单ID
     * @return 结果 true 存在 false 不存在
     */
    boolean checkMenuExistRole(String menuId);

    /**
     * 校验有同一父节点的菜单名称是否唯一
     *
     * @param menu 菜单信息
     * @return 结果
     */
    String checkMenuNameUnique(SysMenuEntity menu);

    /**
     * 构建前端路由所需要的菜单
     *
     * @param menus 菜单列表
     * @return 路由列表
     */
    List<RouterVO> buildRouterMenus(List<SysMenuEntity> menus);

    /**
     * 构建前端路由所需要的菜单
     *
     * @param menus 菜单列表
     * @return 路由列表
     */
    List<SysMenuEntity> buildMenusEntity(List<SysMenuEntity> menus);

    /**
     * 构建前端所需要下拉树结构
     *
     * @param menus 菜单列表
     * @return 下拉树结构列表
     */
    List<TreeSelectVO> buildMenuTreeSelect(List<SysMenuEntity> menus);

}
