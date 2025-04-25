package cn.szhg.api.admin.service;


import cn.szhg.api.admin.response.data.DeptInfo;
import cn.szhg.api.admin.response.data.MenhuMenuVo;
import cn.szhg.api.admin.response.data.MenuInfo;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.SingleResponse;

/**
 * 菜单服务接口
 *
 * @author lichong
 * @since 2025-04-16 9:25
 */
public interface SysMenuFacadeService {


    /**
     * 根据id获取菜单信息
     */
    SingleResponse<MenuInfo> getMenuById(String id);

    /**
     * 根据id获取菜单信息
     */
    MultiResponse<MenhuMenuVo> getMenhuMenusByUsername(String username);

    /**
     * 根据用户ID查询对应的菜单ID列表
     *
     * @param userId 用户ID
     * @return 菜单ID列表
     */
    MultiResponse<MenhuMenuVo> getMenhuMenusByUserId(String userId);

    /**
     * 根据用户ID查询对应的菜单ID列表
     *
     * @param userId 用户ID
     * @param type   菜单类型
     * @return 菜单ID列表
     */
    MultiResponse<MenuInfo> getMenuInfosByUserId(String userId, String type);

    /**
     * 根据用户ID查询对应的菜单ID列表
     *
     * @param username 用户名
     * @param type     菜单类型
     * @return 菜单ID列表
     */
    MultiResponse<MenuInfo> getMenuInfosByUsername(String username, String type);

    /**
     * 根据角色id获取对应的菜单信息
     *
     * @param roleId 角色id
     * @return 菜单信息
     */
    MultiResponse<MenuInfo> getMenuByRoleId(String roleId, String type);

}
