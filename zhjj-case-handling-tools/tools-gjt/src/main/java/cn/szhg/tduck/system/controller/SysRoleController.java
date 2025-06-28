//package cn.szhg.tduck.system.controller;
//
//import cn.szhg.tduck.common.util.QueryWrapperUtils;
//import cn.szhg.tduck.common.util.Result;
//import cn.szhg.tduck.common.util.SecurityUtils;
//import cn.szhg.tduck.framework.excel.util.ExcelUtils;
//import cn.szhg.tduck.framework.oplog.annotation.Log;
//import cn.szhg.tduck.framework.oplog.enums.BusinessType;
//import cn.szhg.tduck.system.constant.UserConstants;
//import cn.szhg.tduck.system.entity.SysRoleEntity;
//import cn.szhg.tduck.system.service.SysRoleService;
//import com.baomidou.mybatisplus.core.toolkit.Wrappers;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.validation.annotation.Validated;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//
///**
// * 角色信息
// *
// * @author smalljop
// */
//@Tag(name = "角色管理模块")
//@RestController
//@RequiredArgsConstructor
//@RequestMapping("/system/role")
//public class SysRoleController {
//
//    private final SysRoleService roleService;
//
//    /**
//     * 分页角色列表
//     */
//    @Operation(summary = "分页角色列表")
//    @GetMapping("/page")
//    public Result<?> queryPage(Page<SysRoleEntity> page, SysRoleEntity role) {
//        return Result.success(roleService.page(page, role));
//    }
//
//    /**
//     * 获取角色列表
//     */
//    @Operation(summary = "获取角色列表")
//    @GetMapping("/list")
//    public Result<?> list(@RequestParam("roleIds") List<Long> roleIds) {
//        return Result.success(roleService.list(Wrappers.<SysRoleEntity>lambdaQuery().in(SysRoleEntity::getId, roleIds)));
//    }
//
//    /**
//     * 导出角色列表
//     */
//    @Operation(summary = "导出角色列表")
//    @Log(title = "角色管理", businessType = BusinessType.EXPORT)
//    @PreAuthorize("@ss.hasPermi('system:role:export')")
//    @GetMapping("/export")
//    public void export(SysRoleEntity role) {
//        List<SysRoleEntity> list = roleService.list(QueryWrapperUtils.toSimpleQuery(role));
//        ExcelUtils.exportExcel(list, "角色数据", SysRoleEntity.class);
//    }
//
//    /**
//     * 根据角色编号获取详细信息
//     */
//    @Operation(summary = "根据角色编号获取详细信息")
//    @PreAuthorize("@ss.hasPermi('system:role:query')")
//    @GetMapping(value = "/{roleId}")
//    public Result<?> getInfo(@PathVariable Long roleId) {
//        return Result.success(roleService.getById(roleId));
//    }
//
//    /**
//     * 新增角色
//     */
//    @Operation(summary = "新增角色")
//    @PreAuthorize("@ss.hasPermi('system:role:add')")
//    @Log(title = "角色管理", businessType = BusinessType.INSERT)
//    @PostMapping
//    public Result<?> save(@Validated @RequestBody SysRoleEntity role) {
//        if (UserConstants.NOT_UNIQUE.equals(roleService.checkRoleNameUnique(role))) {
//            return Result.failed("新增角色'" + role.getRoleName() + "'失败,角色名称已存在");
//        } else if (UserConstants.NOT_UNIQUE.equals(roleService.checkRoleKeyUnique(role))) {
//            return Result.failed("新增角色'" + role.getRoleName() + "'失败,角色权限已存在");
//        }
//        role.setCreateBy(SecurityUtils.getUsername());
//        return Result.success(roleService.saveRole(role));
//
//    }
//
//    /**
//     * 修改保存角色
//     */
//    @Operation(summary = "修改保存角色")
//    @PreAuthorize("@ss.hasPermi('system:role:edit')")
//    @Log(title = "角色管理", businessType = BusinessType.UPDATE)
//    @PutMapping
//    public Result<?> update(@Validated @RequestBody SysRoleEntity role) {
//        roleService.checkRoleAllowed(role);
//        if (UserConstants.NOT_UNIQUE.equals(roleService.checkRoleNameUnique(role))) {
//            return Result.failed("修改角色'" + role.getRoleName() + "'失败,角色名称已存在");
//        } else if (UserConstants.NOT_UNIQUE.equals(roleService.checkRoleKeyUnique(role))) {
//            return Result.failed("修改角色'" + role.getRoleName() + "'失败,角色权限已存在");
//        }
//        role.setUpdateBy(SecurityUtils.getUsername());
//        int updateResult = roleService.updateRole(role);
//        if (updateResult > 0) {
////            // 更新缓存用户权限 todo 更新缓存
////            LoginUserEntity loginUser = tokenService.getLoginUser(ServletUtils.getRequest());
////            if (ObjectUtil.isNotNull(loginUser.getUser()) && !loginUser.getUser().isAdmin()) {
////                loginUser.setPermissions(permissionService.getMenuPermission(loginUser.getUser()));
////                SysUserEntity user = userService.getUserByUsername(loginUser.getUser().getUsername());
////                SysUserVO sysUserVO = JsonUtils.objToObj(user, SysUserVO.class);
////                loginUser.setUser(sysUserVO);
////                tokenService.setLoginUser(loginUser);
////            }
//            return Result.success(true);
//        }
//        return Result.failed("修改角色'" + role.getRoleName() + "'失败,请联系管理员");
//    }
//
//    /**
//     * 修改保存数据权限
//     */
//    @Operation(summary = "修改保存数据权限")
//    @PreAuthorize("@ss.hasPermi('system:role:edit')")
//    @Log(title = "角色管理", businessType = BusinessType.UPDATE)
//    @PutMapping("/dataScope")
//    public Result<?> dataScope(@RequestBody SysRoleEntity role) {
//        roleService.checkRoleAllowed(role);
//        return Result.success(roleService.authDataScope(role));
//    }
//
//    /**
//     * 状态修改
//     */
//    @Operation(summary = "状态修改")
//    @PreAuthorize("@ss.hasPermi('system:role:edit')")
//    @Log(title = "角色管理", businessType = BusinessType.UPDATE)
//    @PutMapping("/changeStatus")
//    public Result<?> changeStatus(@RequestBody SysRoleEntity role) {
//        roleService.checkRoleAllowed(role);
//        role.setUpdateBy(SecurityUtils.getUsername());
//        return Result.success(roleService.updateRoleStatus(role));
//    }
//
//    /**
//     * 删除角色
//     */
//    @Operation(summary = "删除角色")
//    @PreAuthorize("@ss.hasPermi('system:role:remove')")
//    @Log(title = "角色管理", businessType = BusinessType.DELETE)
//    @DeleteMapping("/{roleIds}")
//    public Result<?> delete(@PathVariable List<String> roleIds) {
//        return Result.success(roleService.deleteRoleByIds(roleIds));
//    }
//
//    /**
//     * 获取角色选择框列表
//     */
//    @Operation(summary = "获取角色选择框列表")
//    @PreAuthorize("@ss.hasPermi('system:role:query')")
//    @GetMapping("/selectOption")
//    public Result<?> selectOption() {
//        return Result.success(roleService.list());
//    }
//
//}
