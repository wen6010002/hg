//package cn.szhg.tduck.system.service.impl;
//
//
//import cn.hutool.core.collection.CollUtil;
//import cn.hutool.core.lang.Validator;
//import cn.hutool.core.util.ObjectUtil;
//import cn.hutool.core.util.StrUtil;
//import cn.szhg.tduck.system.entity.SysMenuEntity;
//import cn.szhg.tduck.system.service.SysMenuService;
//import cn.szhg.tduck.system.vo.RouterVO;
//import cn.szhg.tduck.system.vo.TreeSelectVO;
//import com.baomidou.mybatisplus.core.toolkit.Wrappers;
//import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
//
//import lombok.RequiredArgsConstructor;
//import org.apache.commons.lang3.StringUtils;
//import org.springframework.stereotype.Service;
//
//import java.util.*;
//import java.util.stream.Collectors;
//
///**
// * 菜单 业务层处理
// *
// * @author smalljop
// */
//@Service
//@RequiredArgsConstructor
//public abstract class SysMenuServiceImpl  implements SysMenuService {
//
////    private final SysMenuMapper menuMapper;
////    private final SysRoleMapper roleMapper;
////    private final SysRoleMenuMapper roleMenuMapper;
////
////    /**
////     * 根据用户查询系统菜单列表(系统管理显示菜单)
////     *
////     * @param userId 用户ID
////     * @return 菜单列表
////     */
////    @Override
////    public List<SysMenuEntity> getMenuList(String userId) {
////        return getMenuList(new SysMenuEntity(), userId);
////    }
////
////    /**
////     * 查询系统菜单列表(系统管理显示菜单)
////     *
////     * @param menu 菜单信息
////     * @return 菜单列表
////     */
////    @Override
////    public List<SysMenuEntity> getMenuList(SysMenuEntity menu, String userId) {
////        List<SysMenuEntity> menuList;
////        // 管理员显示所有菜单信息
////        if (SysUserEntity.isAdmin(userId)) {
////            menuList = menuMapper.selectMenuList(menu);
////        } else {
////            menuList = menuMapper.selectMenuListByUserId(menu, userId);
////        }
////        return menuList;
////    }
////
////    /**
////     * 根据用户ID查询菜单(路由显示菜单)
////     *
////     * @param userId 用户名称
////     * @return 菜单列表
////     */
////    @Override
////    public List<SysMenuEntity> getMenuTreeByUserId(String userId) {
////        List<SysMenuEntity> menus;
////        if (SysUserEntity.isAdmin(userId)) {
////            menus = menuMapper.selectMenuTreeAll();
////        } else {
////            menus = menuMapper.selectMenuTreeByUserId(userId);
////        }
////        return buildRouterMenuList(menus, CommonConstants.MENU_ROOT_ID);
////    }
////
////    /**
////     * 获取菜单树信息 (没有使用过)
////     *
////     * @return 选中菜单列表
////     */
////    @Override
////    public List<SysMenuEntity> getMenuTreeAll() {
////        List<SysMenuEntity> menus = menuMapper.selectMenuTreeAll();
////        return buildRouterMenuList(menus, CommonConstants.MENU_ROOT_ID);
////    }
////
////    /**
////     * 根据用户ID查询权限
////     *
////     * @param userId 用户ID
////     * @return 权限列表
////     */
////    @Override
////    public Set<String> getMenuPermsByUserId(String userId) {
////        List<String> perms = menuMapper.selectMenuPermsByUserId(userId);
////        Set<String> permsSet = new HashSet<>();
////        for (String perm : perms) {
////            if (StringUtils.isNotEmpty(perm)) {
////                permsSet.addAll(Arrays.asList(perm.trim().split(",")));
////            }
////        }
////        return permsSet;
////    }
////
////    /**
////     * 根据角色ID查询菜单树信息
////     *
////     * @param roleId 角色ID
////     * @return 选中菜单列表
////     */
////    @Override
////    public List<String> getMenuListByRoleId(String roleId) {
////        SysRoleEntity role = roleMapper.selectById(roleId);
////        return menuMapper.selectMenuIdListByRoleId(roleId, role.getMenuCheckStrictly());
////    }
////
////    /**
////     * 根据菜单id判断是否存在菜单子节点
////     *
////     * @param menuId 菜单ID
////     * @return 结果
////     */
////    @Override
////    public boolean hasChildByMenuId(String menuId) {
////        long result = menuMapper.selectCount(Wrappers.<SysMenuEntity>lambdaQuery().eq(SysMenuEntity::getParentId, menuId));
////        return result > 0;
////    }
////
////    /**
////     * 查询菜单使用数量
////     *
////     * @param menuId 菜单ID
////     * @return 结果
////     */
////    @Override
////    public boolean checkMenuExistRole(String menuId) {
////        long result = roleMenuMapper.selectCount(Wrappers.<SysRoleMenuEntity>lambdaQuery().eq(SysRoleMenuEntity::getMenuId, menuId));
////        return result > 0;
////    }
////
////    /**
////     * 校验有同一父节点的菜单名称是否唯一
////     *
////     * @param menu 菜单信息
////     * @return 结果
////     */
////    @Override
////    public String checkMenuNameUnique(SysMenuEntity menu) {
////        String menuId = ObjectUtil.isNull(menu.getId()) ? "-1L" : menu.getId();
////        SysMenuEntity info = menuMapper.selectOne(Wrappers.<SysMenuEntity>lambdaQuery().eq(SysMenuEntity::getMenuName, menu.getMenuName()).eq(SysMenuEntity::getParentId, menu.getParentId()).last(CommonConstants.SQL_LIMIT_ONE));
////        if (ObjectUtil.isNotNull(info) && ObjectUtil.notEqual(info.getId(), menuId)) {
////            return UserConstants.NOT_UNIQUE;
////        }
////        return UserConstants.UNIQUE;
////    }
////
////    /**
////     * 构建前端路由所需要的菜单
////     *
////     * @param menus 菜单列表
////     * @return 路由列表
////     */
////    @Override
////    public List<RouterVO> buildRouterMenus(List<SysMenuEntity> menus) {
////        List<RouterVO> routers = new LinkedList<>();
////        for (SysMenuEntity menu : menus) {
////            RouterVO router = new RouterVO();
////            router.setName(getRouteName(menu));
////            router.setPath(getRouterPath(menu));
////            router.setComponent(getComponent(menu));
////            router.setMeta(new MetaVO(menu));
////            List<SysMenuEntity> cMenus = menu.getChildren();
////            // 有子菜单 并且是目录
////            if (CollUtil.isNotEmpty(cMenus) && UserConstants.TYPE_DIR.equals(menu.getMenuType())) {
////                router.setRedirect("noRedirect");
////                router.setChildren(buildRouterMenus(cMenus));
////            } else if (isNotMenuFrame(menu)) {
////                // 一级菜单非外外链
////                router.setPath(menu.getPath());
////                router.setComponent(menu.getComponent());
////                router.setName(StringUtils.capitalize(menu.getPath()));
////                router.setMeta(new MetaVO(menu));
////            }
////            routers.add(router);
////        }
////        return routers;
////    }
////
////    @Override
////    public List<SysMenuEntity> buildMenusEntity(List<SysMenuEntity> menus) {
////        List<SysMenuEntity> routers = new LinkedList<>();
////        for (SysMenuEntity menu : menus) {
////            List<SysMenuEntity> cMenus = menu.getChildren();
////            if (cMenus != null && !cMenus.isEmpty() && UserConstants.TYPE_DIR.equals(menu.getMenuType())) {
////                menu.setChildren(buildMenusEntity(cMenus));
////            }
////            if (cMenus != null && menu.getChildren().size() == 0) {
////                menu.setChildren(null);
////            }
////            routers.add(menu);
////        }
////        return routers;
////    }
////
////    /**
////     * 构建前端所需要下拉树结构
////     *
////     * @param menus 菜单列表
////     * @return 下拉树结构列表
////     */
////    @Override
////    public List<TreeSelectVO> buildMenuTreeSelect(List<SysMenuEntity> menus) {
////        List<TreeSelectVO> treeSelectVOList = menus.stream().map(TreeSelectVO::new).collect(Collectors.toList());
////        return TreeUtils.buildTreeSelect(treeSelectVOList);
////    }
////
////    /**
////     * 获取路由名称
////     *
////     * @param menu 菜单信息
////     * @return 路由名称
////     */
////    public String getRouteName(SysMenuEntity menu) {
////        String routerName = StringUtils.capitalize(menu.getPath());
////        // 非外链并且是一级目录（类型为目录）
////        if (isNotMenuFrame(menu)) {
////            routerName = StrUtil.EMPTY;
////        }
////        return routerName;
////    }
////
////    /**
////     * 获取路由地址
////     *
////     * @param menu 菜单信息
////     * @return 路由地址
////     */
////    public String getRouterPath(SysMenuEntity menu) {
////        String routerPath = menu.getPath();
////        // 非外链并且是一级目录（类型为目录）
////        if (ObjectUtil.equals(menu.getParentId(), CommonConstants.MENU_ROOT_ID) && UserConstants.TYPE_DIR.equals(menu.getMenuType()) && UserConstants.NO_FRAME.equals(menu.getIsFrame())) {
////            routerPath = CommonConstants.URL_SEPARATOR + menu.getPath();
////        }
////        // 非外链并且是一级目录（类型为菜单）
////        else if (isNotMenuFrame(menu)) {
////            routerPath = "/";
////        } else if (Validator.isUrl(menu.getPath())) {
////            routerPath = "/link" + menu.getId();
////        }
////        return routerPath;
////    }
////
////    /**
////     * 获取组件信息
////     *
////     * @param menu 菜单信息
////     * @return 组件信息
////     */
////    public String getComponent(SysMenuEntity menu) {
////        String component = UserConstants.PARENT_VIEW;
////        if (StringUtils.isNotEmpty(menu.getComponent()) && !isNotMenuFrame(menu)) {
////            component = menu.getComponent();
////        }
////        return component;
////    }
////
////    /**
////     * 不是菜单内嵌页面
////     *
////     * @param menu 菜单信息
////     * @return 结果
////     */
////    public boolean isNotMenuFrame(SysMenuEntity menu) {
////        return ObjectUtil.equals(menu.getParentId(), CommonConstants.MENU_ROOT_ID) && UserConstants.TYPE_MENU.equals(menu.getMenuType()) &&
////                menu.getIsFrame().equals(UserConstants.NO_FRAME);
////    }
////
////    /**
////     * 是否为parent_view组件 （没有使用到）
////     *
////     * @param menu 菜单信息
////     * @return 结果
////     */
////    public boolean isParentView(SysMenuEntity menu) {
////        return ObjectUtil.notEqual(menu.getParentId(), CommonConstants.MENU_ROOT_ID) && UserConstants.TYPE_DIR.equals(menu.getMenuType());
////    }
////
////    /**
////     * 构建以rootMenuId节点为根节点的路由菜单列表
////     *
////     * @param list       菜单列表
////     * @param rootMenuId 菜单根节点ID
////     * @return 构建好的路由菜单列表
////     */
////    public List<SysMenuEntity> buildRouterMenuList(List<SysMenuEntity> list, String rootMenuId) {
////        List<SysMenuEntity> returnList = new ArrayList<>();
////        for (SysMenuEntity t : list) {
////            // 一、根据传入的某个父节点ID,遍历该父节点的所有子节点
////            if (ObjectUtil.equals(t.getParentId(), rootMenuId)) {
////                recursionFn(list, t);
////                returnList.add(t);
////            }
////        }
////        return returnList;
////    }
////
////    /**
////     * 递归列表
////     *
////     * @param list 菜单子元素
////     * @param t    菜单父元素
////     */
////    private void recursionFn(List<SysMenuEntity> list, SysMenuEntity t) {
////        // 得到子节点列表
////        List<SysMenuEntity> childList = getChildList(list, t);
////        t.setChildren(childList);
////        for (SysMenuEntity tChild : childList) {
////            if (hasChild(list, tChild)) {
////                recursionFn(list, tChild);
////            }
////        }
////    }
////
////    /**
////     * 得到子节点列表
////     */
////    private List<SysMenuEntity> getChildList(List<SysMenuEntity> list, SysMenuEntity t) {
////        List<SysMenuEntity> tmpList = new ArrayList<>();
////        for (SysMenuEntity n : list) {
////            if (ObjectUtil.equals(n.getParentId(), t.getId())) {
////                tmpList.add(n);
////            }
////        }
////        return tmpList;
////    }
////
////    /**
////     * 判断是否有子节点
////     */
////    private boolean hasChild(List<SysMenuEntity> list, SysMenuEntity t) {
////        return getChildList(list, t).size() > 0;
////    }
//
//
//    @Override
//    public List<SysMenuEntity> getMenuList(String userId) {
//        return List.of();
//    }
//
//    @Override
//    public List<SysMenuEntity> getMenuList(SysMenuEntity menu, String userId) {
//        return List.of();
//    }
//
//    @Override
//    public List<SysMenuEntity> getMenuTreeByUserId(String userId) {
//        return List.of();
//    }
//
//    @Override
//    public List<SysMenuEntity> getMenuTreeAll() {
//        return List.of();
//    }
//
//    @Override
//    public Set<String> getMenuPermsByUserId(String userId) {
//        return Set.of();
//    }
//
//    @Override
//    public List<String> getMenuListByRoleId(String roleId) {
//        return List.of();
//    }
//
//    @Override
//    public boolean hasChildByMenuId(String menuId) {
//        return false;
//    }
//
//    @Override
//    public boolean checkMenuExistRole(String menuId) {
//        return false;
//    }
//
//    @Override
//    public String checkMenuNameUnique(SysMenuEntity menu) {
//        return "";
//    }
//
//    @Override
//    public List<RouterVO> buildRouterMenus(List<SysMenuEntity> menus) {
//        return List.of();
//    }
//
//    @Override
//    public List<SysMenuEntity> buildMenusEntity(List<SysMenuEntity> menus) {
//        return List.of();
//    }
//
//    @Override
//    public List<TreeSelectVO> buildMenuTreeSelect(List<SysMenuEntity> menus) {
//        return List.of();
//    }
//}
