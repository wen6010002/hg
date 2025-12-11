package cn.szhg.admin.domain.service;

import cn.szhg.admin.domain.entity.SysMenu;
import cn.szhg.admin.domain.entity.request.MenuCreateRequest;
import cn.szhg.admin.domain.entity.request.MenuPageQueryRequest;
import cn.szhg.admin.domain.entity.request.MenuUpdateRequest;
import cn.szhg.api.admin.response.data.MenhuMenuVo;
import cn.szhg.api.admin.response.data.MenuInfo;
import cn.szhg.base.response.PageResponse;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author 30597
* @description 针对表【sys_dept】的数据库操作Service
* @createDate 2025-04-14 10:40:50
*/
public interface SysMenuService extends IService<SysMenu> {

    /**
     * 根据用户ID查询对应的菜单列表
     * @param userId 用户ID
     * @return 菜单列表
     */
    List<MenhuMenuVo> getMenhuMenu(String userId);

    /**
     * 根据用户ID查询对应的菜单ID列表
     * @param userId 用户ID
     * @return 菜单ID列表
     */
    List<String> getMenuIdsByUserId(String userId,String type);

    /**
     * 根据用户ID查询对应的所有菜单
     * @param userId 用户ID
     * @return 菜单列表
     */
    List<MenuInfo> getMenusByUserId(String userId, String type);
    /**
     * 根据角色ID查询对应的所有菜单
     * @param roleId 角色id
     * @return 菜单列表
     */
    List<MenuInfo> getMenusByRoleId(String roleId, String type);

    /**
     * 根据类型查询权限ID
     * @param type 模块类型
     * @return 权限ID列表
     */
    List<String> getPermissionsIdByType(String type);

    PageResponse<SysMenu> pageQuery(MenuPageQueryRequest request);

    /**
     * 创建菜单
     * @param request 菜单创建请求
     * @return 创建的菜单ID
     */
    String createMenu(MenuCreateRequest request);

    /**
     * 更新菜单
     * @param request 菜单更新请求
     * @return 是否更新成功
     */
    boolean updateMenu(MenuUpdateRequest request);

    /**
     * 删除菜单及其所有子菜单
     * @param menuId 菜单ID
     * @return 是否删除成功
     */
    boolean deleteMenuWithChildren(String menuId);
}
