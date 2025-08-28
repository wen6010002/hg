package cn.szhg.tduck.system.service;

import cn.szhg.tduck.system.entity.SysMenuEntity;
import cn.szhg.tduck.system.vo.RouterVO;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Set;

/**
 * 菜单 业务层
 *
 * @author smalljop
 */
public interface SysMenuService extends IService<SysMenuEntity> {


//    /**
//     * 根据用户查询系统菜单列表(系统管理显示菜单)
//     *
//     * @param menu   菜单信息
//     * @param userId 用户ID
//     * @return 菜单列表
//     */
//    List<SysMenuEntity> getMenuList(SysMenuEntity menu, String userId);

    /**
     * 根据用户ID查询菜单树信息 (路由显示菜单)
     *
     * @param userId 用户ID
     * @return 菜单列表
     */
    List<SysMenuEntity> getMenuTreeByUserId(String userId);


    /**
     * 根据用户ID查询权限
     *
     * @param userId 用户ID
     * @return 权限列表
     */
    Set<String> getMenuPermsByUserId(String userId);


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


}
