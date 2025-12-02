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
     * 根据菜单ID获取菜单详细信息
     * <p>
     * 查询指定菜单的完整信息，包括菜单名称、路径、图标、父菜单等。
     * 用于菜单编辑、详情展示等场景。
     * </p>
     *
     * @param id 菜单唯一标识ID，不能为空
     * @return 包含菜单详细信息的响应对象
     *         如果菜单不存在，返回success=false的响应
     * @apiNote 通过Dubbo RPC调用
     * @since 2025-04-16
     */
    SingleResponse<MenuInfo> getMenuById(String id);


    /**
     * 根据用户ID查询该用户有权访问的门户菜单列表
     * <p>
     * 查询用户通过角色分配获得的门户级别菜单（一级菜单）。
     * 门户菜单通常是系统的主要模块入口，如"业务管理"、"系统管理"等。
     * 返回结果已根据用户的角色权限进行过滤。
     * </p>
     *
     * @param userId 用户唯一标识ID，不能为空
     * @return 包含门户菜单列表的响应对象
     *         返回用户可访问的门户菜单，已按sort字段排序
     * @apiNote 用于系统首页门户展示，仅返回顶级菜单
     * @see #getMenuInfosByUserId(String, String) 获取具体类型的菜单列表
     * @since 2025-04-16
     */
    MultiResponse<MenhuMenuVo> getMenhuMenusByUserId(String userId);

    /**
     * 根据用户ID和菜单类型查询用户有权访问的菜单列表
     * <p>
     * 查询指定用户在特定菜单类型下的所有可访问菜单。
     * 根据用户的角色权限进行过滤，支持多级菜单结构。
     * 常用于构建左侧导航菜单树。
     * </p>
     *
     * @param userId 用户唯一标识ID，不能为空
     * @param type   菜单类型，例如："menu"（普通菜单）、"button"（按钮权限）等
     * @return 包含菜单信息列表的响应对象
     *         返回指定类型的菜单列表，已按层级和sort排序
     * @apiNote 支持通过type参数区分不同类型的菜单资源
     * @since 2025-04-16
     */
    MultiResponse<MenuInfo> getMenuInfosByUserId(String userId, String type);


    /**
     * 根据角色ID和菜单类型查询该角色拥有的菜单列表
     * <p>
     * 查询特定角色配置的菜单权限。
     * 用于角色权限管理、权限分配等场景，返回该角色已分配的所有菜单。
     * </p>
     *
     * @param roleId 角色唯一标识ID，不能为空
     * @param type   菜单类型，例如："menu"（普通菜单）、"button"（按钮权限）等
     * @return 包含菜单信息列表的响应对象
     *         返回角色关联的菜单列表，用于权限配置页面的数据回显
     * @apiNote 用于角色管理模块的菜单权限配置功能
     * @since 2025-04-16
     */
    MultiResponse<MenuInfo> getMenuByRoleId(String roleId, String type);

}
