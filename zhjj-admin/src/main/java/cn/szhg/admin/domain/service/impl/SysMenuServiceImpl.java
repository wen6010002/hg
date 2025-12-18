package cn.szhg.admin.domain.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.szhg.admin.domain.constant.CacheNameConstant;
import cn.szhg.admin.domain.entity.SysMenu;
import cn.szhg.admin.domain.entity.SysUser;
import cn.szhg.admin.domain.entity.convertor.SysMenuConvertor;
import cn.szhg.admin.domain.entity.request.MenuCreateRequest;
import cn.szhg.admin.domain.entity.request.MenuUpdateRequest;
import cn.szhg.admin.domain.service.SysMenuService;
import cn.szhg.admin.domain.service.SysRolePermissionService;
import cn.szhg.admin.domain.service.SysUserService;
import cn.szhg.admin.infrastructure.exception.AdminErrorCode;
import cn.szhg.admin.infrastructure.mysql.mapper.SysMenuMapper;
import cn.szhg.api.admin.constant.MenuTypeEnum;
import cn.szhg.admin.domain.entity.request.MenuPageQueryRequest;
import cn.szhg.api.admin.response.data.MenhuMenuVo;
import cn.szhg.api.admin.response.data.MenuInfo;
import cn.szhg.api.admin.response.data.Meta;
import cn.szhg.api.admin.response.data.PermissionInfo;
import cn.szhg.base.exception.BizException;
import cn.szhg.base.response.PageResponse;
import com.alicp.jetcache.Cache;
import com.alicp.jetcache.CacheManager;
import com.alicp.jetcache.anno.CacheType;
import com.alicp.jetcache.template.QuickConfig;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author lichong
 * @description 针对表【sys_menu】的数据库操作Service实现
 * @createDate 2025-04-16 10:40:50
 */
@Service
@RequiredArgsConstructor
public class SysMenuServiceImpl extends ServiceImpl<SysMenuMapper, SysMenu>
        implements SysMenuService {

    private final SysRolePermissionService sysRolePermissionService;

    private final CacheManager cacheManager;

    private Cache<String, List<MenhuMenuVo>> userMenuParentCache;

    private final SysUserService sysUserService;


    @PostConstruct
    public void init() {
        QuickConfig idQc = QuickConfig.newBuilder(CacheNameConstant.USER_MENHU_INFO_BY_USER_ID)
                .cacheType(CacheType.BOTH)
                .syncLocal(true)
                .expire(Duration.ofSeconds(CacheNameConstant.USER_MENHU_INFO_CACHE_EXPIRE))
                .build();
        userMenuParentCache = cacheManager.getOrCreateCache(idQc);
    }

    @Override
    //@Cached(name = CacheNameConstant.USER_MENHU_INFO_BY_USER_ID, key = "#userId", expire = CacheNameConstant.USER_MENHU_INFO_CACHE_EXPIRE,syncLocal = true, cacheType = CacheType.BOTH)
    public List<MenhuMenuVo> getMenhuMenu(String userId) {
        //获取当前用户信息
        SysUser sysUser = sysUserService.getById(userId);
        // 获取门户导航栏菜单并判断是否能进行访问
        // 1.查询门户菜单
        List<SysMenu> sysMenuList = baseMapper.getMenhuMenu(MenuTypeEnum.MENHU.name());

        // 2.查询用户菜单信息
        List<String> menuIdsByUserId = this.getMenuIdsByUserId(userId, MenuTypeEnum.MENHU.name());

        //3.将sysMenuList转化为 List<MenhuMenuVo> sysMenuVoList 通过权限id比对来设置visitFlag
        List<MenhuMenuVo> sysMenuVoList = sysMenuList.stream()
                .map(sysMenu -> {
                    MenhuMenuVo menhuMenuVo = new MenhuMenuVo();
                    menhuMenuVo.setId(sysMenu.getId());
                    menhuMenuVo.setName(sysMenu.getName());
                    menhuMenuVo.setUrl("5".equals(sysMenu.getParentId()) ? sysMenu.getUrl() + "?code=" + sysUser.getUsername() :sysMenu.getUrl());
                    menhuMenuVo.setVisitFlag("4".equals(sysMenu.getParentId()) || menuIdsByUserId.contains(sysMenu.getId()));
                    menhuMenuVo.setParentId(sysMenu.getParentId());
                    return menhuMenuVo;
                })
                .collect(Collectors.toCollection(ArrayList::new));


        //4.通过父级id来设置childMenhuMenu
        for (int i = 0; i < sysMenuVoList.size(); i++) {
            MenhuMenuVo sysMenuVo = sysMenuVoList.get(i);
            for (MenhuMenuVo childMenhuMenuVo : sysMenuVoList) {
                if (sysMenuVo.getId().equals(childMenhuMenuVo.getParentId())) {
                    if(CollUtil.isEmpty(sysMenuVo.getChildMenhuMenu()))sysMenuVo.setChildMenhuMenu(new ArrayList<>());
                    sysMenuVo.getChildMenhuMenu().add(childMenhuMenuVo);
                }
            }
        }
        return sysMenuVoList.stream()
                .filter(sysMenuVo -> StringUtils.isNotBlank(sysMenuVo.getParentId()) && CollUtil.isNotEmpty(sysMenuVo.getChildMenhuMenu()))
                .collect(Collectors.toList());
    }

    @Override
    public List<String> getMenuIdsByUserId(String userId, String type) {
        // 1.查询用户对应的权限
        List<PermissionInfo> permissions = sysRolePermissionService.getPermissionsByUserId(userId);

        if (permissions.isEmpty()) {
            return new ArrayList<>();
        }
        // 2.将权限转化为权限id
        List<String> permissionIds = permissions.stream()
                .map(PermissionInfo::getId)
                .toList();
        // 2.查询获取权限对应的菜单
        return baseMapper.getMenuIdsByPermissionIds(permissionIds, type);
    }

    @Override
    public List<MenuInfo> getMenusByUserId(String userId, String type) {

        //1. 直接调用Mapper中的方法查询用户对应的所有菜单
        List<String> menuIds = this.getMenuIdsByUserId(userId, type);
        // 2.通过menuIdsByUserId来查询用户对应的所有菜单
        if (menuIds.isEmpty()) {
            return new ArrayList<>();
        }
        //3. 使用 mp来查询sysMenu
        LambdaQueryWrapper<SysMenu> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(SysMenu::getId, menuIds);
        wrapper.orderByAsc(SysMenu::getSort);
        List<SysMenu> sysMenus = baseMapper.selectList(wrapper);

        //3. 将sysMenu转化为MenuInfo
        List<MenuInfo> menuInfos = SysMenuConvertor.INSTANCE.mapToVo(sysMenus);
        //4.并通过父级id来设置childMenu
        return buildTree(menuInfos);
    }

    @Override
    public List<MenuInfo> getMenusByRoleId(String roleId, String type) {
        // 1.查询角色对应的权限
        List<PermissionInfo> permissions = sysRolePermissionService.getPermissionsByRoleId(roleId);
        List<String> permissionIds = permissions.stream()
                .map(PermissionInfo::getId)
                .collect(Collectors.toList());
        if (permissionIds.isEmpty()) {
            return new ArrayList<>();
        }
        // 2.查询获取权限对应的菜单
        List<String> menuIds = baseMapper.getMenuIdsByPermissionIds(permissionIds, type);
        if (menuIds.isEmpty()) {
            return new ArrayList<>();
        }
        // 3.使用 mp来查询sysMenu
        LambdaQueryWrapper<SysMenu> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(SysMenu::getId, menuIds);
        wrapper.orderByAsc(SysMenu::getSort);
        List<SysMenu> sysMenus = baseMapper.selectList(wrapper);
        // 3.将sysMenu转化为MenuInfo
        List<MenuInfo> menuInfos = SysMenuConvertor.INSTANCE.mapToVo(sysMenus);
        // 4.并通过父级id来设置childMenu
        return buildTree(menuInfos);
    }

    @Override
    public List<String> getPermissionsIdByType(String type) {
        return this.baseMapper.getPermissionsIdByType(type);
    }

    @Override
    public PageResponse<SysMenu> pageQuery(MenuPageQueryRequest request) {

        if (request.getCurrentPage() <= 0 || request.getPageSize() <= 0) {
            return PageResponse.empty();
        }

        boolean hasName = StringUtils.isNotBlank(request.getName());
        boolean hasType = StringUtils.isNotBlank(request.getType());

        // ------- 情况1：按名称查询，返回匹配的菜单及其子菜单组成的树 -------
        if (hasName) {
            // 查找名称匹配的菜单（精准匹配或模糊匹配）
            LambdaQueryWrapper<SysMenu> nameWrapper = new LambdaQueryWrapper<>();
            nameWrapper.like(SysMenu::getName, request.getName());
            nameWrapper.eq(hasType, SysMenu::getType, request.getType());
            nameWrapper.orderByDesc(SysMenu::getSort);

            Page<SysMenu> page = this.page(buildPage(request), nameWrapper);
            List<SysMenu> matchedMenus = page.getRecords();

            if (matchedMenus.isEmpty()) {
                return PageResponse.of(matchedMenus, 0, request.getPageSize(), request.getCurrentPage());
            }

            // 获取匹配菜单的ID列表
            List<String> matchedIds = matchedMenus.stream().map(SysMenu::getId).toList();

            // 查询所有子菜单
            LambdaQueryWrapper<SysMenu> childWrapper = new LambdaQueryWrapper<>();
            childWrapper.in(SysMenu::getParentId, matchedIds);
            childWrapper.eq(hasType, SysMenu::getType, request.getType());
            childWrapper.orderByDesc(SysMenu::getSort);
            List<SysMenu> childMenus = this.list(childWrapper);

            // 构建 parentId -> children 映射
            Map<String, List<SysMenu>> childrenMap = childMenus.stream()
                    .collect(Collectors.groupingBy(SysMenu::getParentId));

            // 挂载子菜单
            for (SysMenu menu : matchedMenus) {
                List<SysMenu> children = childrenMap.get(menu.getId());
                if (children != null) {
                    menu.setChildren(children);
                }
            }

            // 设置meta字段
            setMetaForMenus(matchedMenus);

            return PageResponse.of(
                    matchedMenus,
                    (int) page.getTotal(),
                    request.getPageSize(),
                    request.getCurrentPage()
            );
        }

        // ------- 情况2：仅按类型查询，返回该类型的菜单树 -------
        if (hasType) {
            // 查询该类型的顶级菜单（分页）
            LambdaQueryWrapper<SysMenu> parentWrapper = new LambdaQueryWrapper<>();
            parentWrapper.eq(SysMenu::getType, request.getType());
            parentWrapper.isNull(SysMenu::getParentId);
            parentWrapper.orderByDesc(SysMenu::getSort);

            Page<SysMenu> page = this.page(buildPage(request), parentWrapper);
            List<SysMenu> parentNodes = page.getRecords();

            // 查询该类型的所有子菜单
            LambdaQueryWrapper<SysMenu> childWrapper = new LambdaQueryWrapper<>();
            childWrapper.eq(SysMenu::getType, request.getType());
            childWrapper.isNotNull(SysMenu::getParentId);
            childWrapper.orderByDesc(SysMenu::getSort);
            List<SysMenu> childNodes = this.list(childWrapper);

            // 如果没有该类型的父菜单，直接返回子菜单列表
            if (parentNodes.isEmpty() && !childNodes.isEmpty()) {
                // 对子菜单进行分页处理
                int total = childNodes.size();
                int start = (request.getCurrentPage() - 1) * request.getPageSize();
                int end = Math.min(start + request.getPageSize(), total);

                List<SysMenu> pagedChildNodes = start < total ? childNodes.subList(start, end) : new ArrayList<>();

                // 设置meta字段
                setMetaForMenus(pagedChildNodes);

                return PageResponse.of(
                        pagedChildNodes,
                        total,
                        request.getPageSize(),
                        request.getCurrentPage()
                );
            }

            // 构建 parentId -> children 映射
            Map<String, List<SysMenu>> childrenMap = childNodes.stream()
                    .collect(Collectors.groupingBy(SysMenu::getParentId));

            // 挂载子菜单
            for (SysMenu parent : parentNodes) {
                List<SysMenu> children = childrenMap.get(parent.getId());
                if (children != null) {
                    parent.setChildren(children);
                }
            }

            // 设置meta字段
            setMetaForMenus(parentNodes);

            return PageResponse.of(
                    parentNodes,
                    (int) page.getTotal(),
                    request.getPageSize(),
                    request.getCurrentPage()
            );
        }

        // ------- 情况3：无查询条件，返回所有菜单树 -------

        // 查顶级菜单（分页）
        LambdaQueryWrapper<SysMenu> wrapper = new LambdaQueryWrapper<>();
        wrapper.isNull(SysMenu::getParentId);
        wrapper.orderByDesc(SysMenu::getSort);

        Page<SysMenu> page = this.page(buildPage(request), wrapper);
        List<SysMenu> parentNodes = page.getRecords();

        // 查询所有子菜单
        LambdaQueryWrapper<SysMenu> childWrapper = new LambdaQueryWrapper<>();
        childWrapper.isNotNull(SysMenu::getParentId);
        childWrapper.orderByDesc(SysMenu::getSort);
        List<SysMenu> childNodes = this.list(childWrapper);

        // 构建 parentId -> children 映射
        Map<String, List<SysMenu>> childrenMap = childNodes.stream()
                .collect(Collectors.groupingBy(SysMenu::getParentId));

        // 挂载子菜单
        for (SysMenu parent : parentNodes) {
            List<SysMenu> children = childrenMap.get(parent.getId());
            if (children != null) {
                parent.setChildren(children);
            }
        }

        // 设置meta字段
        setMetaForMenus(parentNodes);

        return PageResponse.of(
                parentNodes,
                (int) page.getTotal(),
                request.getPageSize(),
                request.getCurrentPage()
        );
    }


    private Page<SysMenu> buildPage(MenuPageQueryRequest request) {
        return new Page<>(request.getCurrentPage(), request.getPageSize());
    }

    /**
     * 为菜单及其子菜单递归设置meta字段
     */
    private void setMetaForMenus(List<SysMenu> menus) {
        if (menus == null) {
            return;
        }
        for (SysMenu menu : menus) {
            Meta meta = new Meta();
            meta.setTitle(menu.getName());
            menu.setMeta(meta);
            if (menu.getChildren() != null) {
                setMetaForMenus(menu.getChildren());
            }
        }
    }

    private List<MenuInfo> buildTree(List<MenuInfo> menuInfos) {
        Map<String, MenuInfo> menuInfoMap = menuInfos.stream()
                .collect(Collectors.toMap(MenuInfo::getId, menuInfo -> menuInfo));

        //构建树形结构
        List<MenuInfo> root = new ArrayList<>();
        //构建属性结果
        for (MenuInfo current : menuInfos) {
            //获取当前
            if (current != null) {
                // 设置meta字段
                Meta meta = new Meta();
                meta.setTitle(current.getName());
                current.setMeta(meta);

                if (StringUtils.isBlank(current.getParentId())) {
                    root.add(current);
                } else {
                    MenuInfo parent = menuInfoMap.get(current.getParentId());
                    if (parent != null) {
                        if (parent.getChildMenu() == null) {
                            parent.setChildMenu(new ArrayList<>());
                        }
                        parent.getChildMenu().add(current);
                    }
                }
            }

        }
        return root;

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String createMenu(MenuCreateRequest request) {
        // 验证父菜单是否存在（如果有parentId）
        if (StringUtils.isNotBlank(request.getParentId())) {
            SysMenu parentMenu = this.getById(request.getParentId());
            if (parentMenu == null) {
                throw new BizException(AdminErrorCode.MENU_PARENT_NOT_FOUND);
            }
        }

        // 创建菜单实体
        SysMenu sysMenu = new SysMenu();
        BeanUtils.copyProperties(request, sysMenu);
        sysMenu.setId(IdUtil.getSnowflakeNextIdStr());

        // 保存菜单
        this.save(sysMenu);
        return sysMenu.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateMenu(MenuUpdateRequest request) {
        // 验证菜单是否存在
        SysMenu existingMenu = this.getById(request.getId());
        if (existingMenu == null) {
            throw new BizException(AdminErrorCode.MENU_NOT_FOUND);
        }

        // 更新菜单
        SysMenu updateMenu = new SysMenu();
        BeanUtils.copyProperties(request, updateMenu);
        return this.updateById(updateMenu);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteMenuWithChildren(String menuId) {
        // 验证菜单是否存在
        SysMenu menu = this.getById(menuId);
        if (menu == null) {
            throw new BizException(AdminErrorCode.MENU_NOT_FOUND);
        }

        // 递归删除所有子菜单
        deleteMenuAndChildrenRecursive(menuId);
        return true;
    }

    /**
     * 递归删除菜单及其所有子菜单
     * @param menuId 菜单ID
     */
    private void deleteMenuAndChildrenRecursive(String menuId) {
        // 查询所有子菜单
        LambdaQueryWrapper<SysMenu> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysMenu::getParentId, menuId);
        List<SysMenu> children = this.list(wrapper);

        // 递归删除所有子菜单
        for (SysMenu child : children) {
            deleteMenuAndChildrenRecursive(child.getId());
        }

        // 删除当前菜单
        this.removeById(menuId);
    }


}




