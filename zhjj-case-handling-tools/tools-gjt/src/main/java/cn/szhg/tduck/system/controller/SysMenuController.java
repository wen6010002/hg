//package cn.szhg.tduck.system.controller;
//
//import cn.hutool.core.util.StrUtil;
//
//import cn.szhg.tduck.common.util.Result;
//import cn.szhg.tduck.common.util.SecurityUtils;
//import cn.szhg.tduck.system.constant.UserConstants;
//import cn.szhg.tduck.system.entity.SysMenuEntity;
//import cn.szhg.tduck.system.service.SysMenuService;
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import lombok.RequiredArgsConstructor;
//import org.apache.commons.lang3.StringUtils;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.validation.annotation.Validated;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//
///**
// * 菜单信息
// *
// * @author smalljop
// */
//@Tag(name = "菜单信息模块")
//@RestController
//@RequiredArgsConstructor
//@RequestMapping("/system/menu")
//public class SysMenuController {
//
//    private final SysMenuService menuService;
//
//    /**
//     * 获取菜单列表
//     */
//    @Operation(summary = "获取菜单列表")
//    @PreAuthorize("@ss.hasPermi('system:menu:list')")
//    @GetMapping("/list")
//    public Result<?> list(SysMenuEntity menu) {
//        String userId = SecurityUtils.getUserId();
//        List<SysMenuEntity> menus = menuService.getMenuList(menu, userId);
//        return Result.success(menus);
//    }
//
//    /**
//     * 根据菜单编号获取详细信息
//     */
//    @Operation(summary = "根据菜单编号获取详细信息")
//    @PreAuthorize("@ss.hasPermi('system:menu:query')")
//    @GetMapping(value = "/{menuId}")
//    public Result<?> getInfo(@PathVariable Long menuId) {
//        return Result.success(menuService.getById(menuId));
//    }
//
//    /**
//     * 获取菜单下拉树列表
//     */
//    @Operation(summary = "获取菜单下拉树列表")
//    @GetMapping("/treeSelect")
//    public Result<?> menuTreeSelect(SysMenuEntity menu) {
//        String userId = SecurityUtils.getUserId();
//        List<SysMenuEntity> menus = menuService.getMenuList(menu, userId);
//        return Result.success(menuService.buildMenuTreeSelect(menus));
//    }
//
//    /**
//     * 获取菜单树(没有使用过)
//     */
//    @Operation(summary = "获取菜单树")
//    @GetMapping("/getMenuTreeAll")
//    public Result<?> getMenuTreeAll() {
//        List<SysMenuEntity> menus = menuService.getMenuTreeAll();
//        return Result.success(menuService.buildMenusEntity(menus));
//    }
//
//    /**
//     * 加载对应角色菜单列表树
//     */
//    @Operation(summary = "加载对应角色菜单列表树")
//    @GetMapping(value = "/roleMenuTreeSelect/{roleId}")
//    public Result<?> roleMenuTreeSelect(@PathVariable("roleId") String roleId) {
//        String userId = SecurityUtils.getUserId();
//        List<SysMenuEntity> menus = menuService.getMenuList(userId);
//        Map<String, Object> result = new HashMap<>(16);
//        result.put("checkedKeys", menuService.getMenuListByRoleId(roleId));
//        result.put("menus", menuService.buildMenuTreeSelect(menus));
//        return Result.success(result);
//    }
//
//    /**
//     * 新增菜单
//     */
//    @Operation(summary = "新增菜单")
//    @PreAuthorize("@ss.hasPermi('system:menu:add')")
//    @PostMapping
//    public Result<?> save(@Validated @RequestBody SysMenuEntity menu) {
//        if (UserConstants.NOT_UNIQUE.equals(menuService.checkMenuNameUnique(menu))) {
//            return Result.failed("新增菜单'" + menu.getMenuName() + "'失败,菜单名称已存在");
//        } else if (UserConstants.YES_FRAME.equals(menu.getIsFrame())
//                && !StringUtils.startsWithAny(menu.getPath(), "http", "https")) {
//            return Result.failed("新增菜单'" + menu.getMenuName() + "'失败,地址必须以http(s)://开头");
//        }
//        if (StrUtil.isBlank(menu.getComponent())) {
//            menu.setComponent(menu.getComponent());
//        } else {
//            menu.setComponent(menu.getComponent().trim());
//        }
//        menu.setCreateBy(SecurityUtils.getUsername());
//        return Result.success(menuService.save(menu));
//    }
//
//    /**
//     * 修改菜单
//     */
//    @Operation(summary = "修改菜单")
//    @PreAuthorize("@ss.hasPermi('system:menu:edit')")
//    @PutMapping
//    public Result<?> update(@Validated @RequestBody SysMenuEntity menu) {
//        if (UserConstants.NOT_UNIQUE.equals(menuService.checkMenuNameUnique(menu))) {
//            return Result.failed("修改菜单'" + menu.getMenuName() + "'失败,菜单名称已存在");
//        } else if (UserConstants.YES_FRAME.equals(menu.getIsFrame())
//                && !StringUtils.startsWithAny(menu.getPath(), "http", "https")) {
//            return Result.failed("修改菜单'" + menu.getMenuName() + "'失败,地址必须以http(s)://开头");
//        } else if (menu.getId().equals(menu.getParentId())) {
//            return Result.failed("修改菜单'" + menu.getMenuName() + "'失败,上级菜单不能选择自己");
//        }
//        if (StrUtil.isBlank(menu.getComponent())) {
//            menu.setComponent(menu.getComponent());
//        } else {
//            menu.setComponent(menu.getComponent().trim());
//        }
//        menu.setUpdateBy(SecurityUtils.getUsername());
//        return Result.success(menuService.updateById(menu));
//    }
//
//    /**
//     * 删除菜单
//     */
//    @Operation(summary = "删除菜单")
//    @PreAuthorize("@ss.hasPermi('system:menu:remove')")
//    @DeleteMapping("/{menuId}")
//    public Result<?> delete(@PathVariable("menuId") String menuId) {
//        if (menuService.hasChildByMenuId(menuId)) {
//            return Result.failed("存在子菜单,不允许删除");
//        }
//        if (menuService.checkMenuExistRole(menuId)) {
//            return Result.failed("菜单已分配,不允许删除");
//        }
//        return Result.success(menuService.removeById(menuId));
//    }
//
//}
