package cn.szhg.admin.domain.service;

import cn.szhg.admin.domain.entity.SysMenu;
import cn.szhg.admin.domain.entity.request.MenuPageQueryRequest;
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
}
