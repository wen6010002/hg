package cn.szhg.tduck.system.controller;


import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.util.QueryWrapperUtils;
import cn.szhg.tduck.common.util.Result;
import cn.szhg.tduck.common.util.SecurityUtils;
import cn.szhg.tduck.framework.excel.core.ExcelResult;
import cn.szhg.tduck.framework.excel.util.ExcelUtils;
import cn.szhg.tduck.framework.oplog.annotation.Log;
import cn.szhg.tduck.framework.oplog.enums.BusinessType;
import cn.szhg.tduck.system.constant.UserConstants;
import cn.szhg.tduck.system.entity.SysRoleEntity;
import cn.szhg.tduck.system.entity.SysUserEntity;
import cn.szhg.tduck.system.listener.SysUserImportListener;
import cn.szhg.tduck.system.service.SysDeptPostService;
import cn.szhg.tduck.system.service.SysRoleService;
import cn.szhg.tduck.system.service.SysUserService;
import cn.szhg.tduck.system.util.PasswordUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 用户信息
 *
 * @author smalljop
 */
@Tag(name = "系统用户管理模块")
@RestController
@RequiredArgsConstructor
@RequestMapping("/system/user")
public class SysUserController {

    private final SysUserService userService;
    private final SysRoleService roleService;
    private final SysDeptPostService postService;

    /**
     * 分页获取用户列表
     */
    @Operation(summary = "分页获取用户列表")
    @GetMapping("/page")
    public Result<?> queryPage(Page<SysUserEntity> page, SysUserEntity user) {
        return Result.success(userService.page(page, user));
    }

    /**
     * 获取用户列表
     */
    @Operation(summary = "获取用户列表")
    @GetMapping("/list")
    public Result<?> list(@RequestParam("userIds") String userIds) {
        return Result.success(userService.list(Wrappers.<SysUserEntity>lambdaQuery()
                .in(StrUtil.isNotEmpty(userIds), SysUserEntity::getId, userIds.split(","))));
    }

    /**
     * 导出用户列表
     */
    @Operation(summary = "导出用户列表")
    @Log(title = "用户管理", businessType = BusinessType.EXPORT)
    @PreAuthorize("@ss.hasPermi('system:user:export')")
    @GetMapping("/export")
    public void export(SysUserEntity user) {
        List<SysUserEntity> list = userService.list(QueryWrapperUtils.toSimpleQuery(user));
        ExcelUtils.exportExcel(list, "用户数据", SysUserEntity.class);
    }
//
//    /**
//     * 导入用户列表
//     */
//    @Operation(summary = "导入用户列表")
//    @Log(title = "用户管理", businessType = BusinessType.IMPORT)
//    @PreAuthorize("@ss.hasPermi('system:user:import')")
//    @PostMapping("/importData")
//    public Result<?> importData(MultipartFile file, boolean updateSupport) throws Exception {
//        ExcelResult<SysUserEntity> result = ExcelUtils.importExcel(file.getInputStream(), SysUserEntity.class, new SysUserImportListener(updateSupport));
//        return Result.success(null, result.getAnalysis());
//    }

    /**
     * 下载导入用户数据模板
     */
    @Operation(summary = "下载导入用户数据模板")
    @GetMapping("/importTemplate")
    public void importTemplate() {
        ExcelUtils.downloadTemplate("用户导入模板", "/template/userImportTemplate.xlsx");
    }

    /**
     * 根据用户编号获取详细信息
     */
    @Operation(summary = "根据用户编号获取详细信息")
    @PreAuthorize("@ss.hasPermi('system:user:query')")
    @GetMapping(value = {"/", "/{userId}"})
    public Result<?> getInfo(@PathVariable(value = "userId", required = false) String userId) {
        Map<String, Object> result = new HashMap<>(16);
        userService.checkUserDataScope(userId);
        List<SysRoleEntity> roles = roleService.list();
        result.put("roles", SysUserEntity.isAdmin(userId) ? roles : roles.stream().filter(r -> !r.isAdmin()).collect(Collectors.toList()));
        if (ObjectUtil.isNotNull(userId)) {
            result.put("user", userService.getById(userId));
            result.put("postIds", postService.getDeptPostListByUserId(userId));
            result.put("roleIds", roleService.getRoleIdListByUserId(userId));
        }
        return Result.success(result);
    }

    /**
     * 新增用户
     */
    @Operation(summary = "新增用户")
    @PreAuthorize("@ss.hasPermi('system:user:add')")
    @Log(title = "用户管理", businessType = BusinessType.INSERT)
    @PostMapping
    public Result<?> save(@Validated @RequestBody SysUserEntity user) {
        if (UserConstants.NOT_UNIQUE.equals(userService.checkUsernameUnique(user.getUsername()))) {
            return Result.failed("新增用户'" + user.getUsername() + "'失败,登录账号已存在");
        } else if (StrUtil.isNotEmpty(user.getPhone())
                && UserConstants.NOT_UNIQUE.equals(userService.checkPhoneUnique(user))) {
            return Result.failed("新增用户'" + user.getUsername() + "'失败,手机号码已存在");
        } else if (StrUtil.isNotEmpty(user.getEmail())
                && UserConstants.NOT_UNIQUE.equals(userService.checkEmailUnique(user))) {
            return Result.failed("新增用户'" + user.getUsername() + "'失败,邮箱账号已存在");
        }
        user.setCreateBy(SecurityUtils.getUsername());
        user.setPassword(SecurityUtils.encryptPassword(user.getPassword()));
        return Result.success(userService.insertUser(user));
    }

    /**
     * 修改用户
     */
    @Operation(summary = "修改用户")
    @PreAuthorize("@ss.hasPermi('system:user:edit')")
    @Log(title = "用户管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public Result<?> update(@Validated @RequestBody SysUserEntity user) {
        userService.checkUserAllowed(user);
        userService.checkUserDataScope(user.getId());
        if (StrUtil.isNotEmpty(user.getPhone())
                && UserConstants.NOT_UNIQUE.equals(userService.checkPhoneUnique(user))) {
            return Result.failed("修改用户'" + user.getUsername() + "'失败,手机号码已存在");
        } else if (StrUtil.isNotEmpty(user.getEmail())
                && UserConstants.NOT_UNIQUE.equals(userService.checkEmailUnique(user))) {
            return Result.failed("修改用户'" + user.getUsername() + "'失败,邮箱账号已存在");
        }
        user.setUpdateBy(SecurityUtils.getUsername());
        return Result.success(userService.updateUser(user));
    }

    /**
     * 删除用户
     */
    @Operation(summary = "删除用户")
    @PreAuthorize("@ss.hasPermi('system:user:remove')")
    @Log(title = "用户管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{userIds}")
    public Result<?> delete(@PathVariable List<String> userIds) {
        return Result.success(userService.deleteUserByIds(userIds));
    }

    /**
     * 重置密码
     */
    @Operation(summary = "重置密码")
    @PreAuthorize("@ss.hasPermi('system:user:resetPwd')")
    @Log(title = "用户管理", businessType = BusinessType.UPDATE)
    @PutMapping("/resetPwd")
    public Result<?> resetPwd(@RequestBody SysUserEntity user) {
        userService.checkUserAllowed(user);
        userService.checkUserDataScope(user.getId());
        PasswordUtils.checkPassword(user.getPassword());
        user.setPassword(SecurityUtils.encryptPassword(user.getPassword()));
        user.setUpdateBy(SecurityUtils.getUsername());
        return Result.success(userService.resetPwd(user));
    }

    /**
     * 状态修改
     */
    @Operation(summary = "状态修改")
    @PreAuthorize("@ss.hasPermi('system:user:edit')")
    @Log(title = "用户管理", businessType = BusinessType.UPDATE)
    @PutMapping("/changeStatus")
    public Result<?> changeStatus(@RequestBody SysUserEntity user) {
        userService.checkUserAllowed(user);
        userService.checkUserDataScope(user.getId());
        user.setUpdateBy(SecurityUtils.getUsername());
        return Result.success(userService.updateUserStatus(user));
    }

    /**
     * 根据用户编号获取授权角色
     */
    @Operation(summary = "根据用户编号获取授权角色")
    @PreAuthorize("@ss.hasPermi('system:user:query')")
    @GetMapping("/authRole/{userId}")
    public Result<?> authRole(@PathVariable("userId") String userId) {
        Map<String, Object> ajax = new HashMap<>(16);
        SysUserEntity user = userService.getById(userId);
        List<SysRoleEntity> roles = roleService.getRolesByUserId(userId);
        ajax.put("user", user);
        ajax.put("roles", SysUserEntity.isAdmin(userId) ? roles : roles.stream().filter(r -> !r.isAdmin()).collect(Collectors.toList()));
        return Result.success(ajax);
    }

    /**
     * 用户授权角色
     */
    @Operation(summary = "用户授权角色")
    @PreAuthorize("@ss.hasPermi('system:user:edit')")
    @Log(title = "用户管理", businessType = BusinessType.GRANT)
    @PutMapping("/authRole")
    public Result<?> insertAuthRole(String userId, @RequestParam("roleIds") List<String> roleIds) {
        userService.checkUserDataScope(userId);
        userService.insertUserAuth(userId, roleIds);
        return Result.success();
    }

}
