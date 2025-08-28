//package cn.szhg.tduck.web.controller.system;
//
//import cn.hutool.core.util.CharUtil;
//import cn.hutool.core.util.IdUtil;
//import cn.hutool.core.util.StrUtil;
//import cn.szhg.tduck.common.entity.security.LoginUserEntity;
//import cn.szhg.tduck.common.entity.security.SysUserVO;
//import cn.szhg.tduck.common.util.Result;
//import cn.szhg.tduck.common.util.ServletUtils;
//import cn.szhg.tduck.framework.oplog.annotation.Log;
//import cn.szhg.tduck.framework.oplog.enums.BusinessType;
//import cn.szhg.tduck.system.entity.SysUserEntity;
//import cn.szhg.tduck.system.service.SysUserService;
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.core.token.TokenService;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.multipart.MultipartFile;
//
//import java.io.IOException;
//import java.util.HashMap;
//import java.util.Map;
//
//
///**
// * 个人信息
// *
// * @author smalljop
// */
//@Tag(name = "个人信息模块")
//@RestController
//@RequiredArgsConstructor
//@RequestMapping("/system/user/profile")
//public class SysProfileController {
//
////    private final SysUserService userService;
////
////    private final TokenService tokenService;
//
//    /**
//     * 获取个人信息
//     */
////    @Operation(summary = "获取个人信息")
////    @GetMapping
////    public Result<?> profile() {
//////        LoginUserEntity loginUser = tokenService.getLoginUser(ServletUtils.getRequest());
//////        SysUserVO user = loginUser.getUser();
//////        Map<String, Object> result = new HashMap<>(2);
//////        result.put("user", user);
//////        result.put("roleGroup", userService.getUserRoleGroup(loginUser.getUsername()));
//////        result.put("postGroup", userService.getUserPostGroup(loginUser.getUsername()));
////        return Result.success();
////    }
//
////    /**
////     * 修改用户
////     */
////    @Operation(summary = "修改用户")
////    @Log(title = "个人信息", businessType = BusinessType.UPDATE)
////    @PutMapping
////    public Result<?> updateProfile(@RequestBody SysUserEntity user) {
////        if (StrUtil.isNotEmpty(user.getPhone()) && UserConstants.NOT_UNIQUE.equals(userService.checkPhoneUnique(user))) {
////            return Result.failed("修改用户'" + user.getUsername() + "'失败，手机号码已存在");
////        }
////        if (StrUtil.isNotEmpty(user.getEmail()) && UserConstants.NOT_UNIQUE.equals(userService.checkEmailUnique(user))) {
////            return Result.failed("修改用户'" + user.getUsername() + "'失败，邮箱账号已存在");
////        }
////        userService.checkUserDataScope(user.getId());
////        if (userService.updateUserProfile(user) > 0) {
////            LoginUserEntity loginUser = tokenService.getLoginUser(ServletUtils.getRequest());
////            // 更新缓存用户信息
////            loginUser.getUser().setRealname(user.getRealname());
////            loginUser.getUser().setPhone(user.getPhone());
////            loginUser.getUser().setEmail(user.getEmail());
////            loginUser.getUser().setSex(user.getSex());
////            tokenService.setLoginUser(loginUser);
////            return Result.success();
////        }
////        return Result.failed("修改个人信息异常，请联系管理员");
////    }
////
////    /**
////     * 重置密码
////     */
////    @Operation(summary = "重置密码")
////    @Log(title = "个人信息", businessType = BusinessType.UPDATE)
////    @PutMapping("/updatePwd")
////    public Result<?> updatePwd(String oldPassword, String newPassword) {
////        // 解密用户密码
////        oldPassword = PasswordUtils.decryptPassword(oldPassword);
////        newPassword = PasswordUtils.decryptPassword(newPassword);
////        LoginUserEntity loginUser = tokenService.getLoginUser(ServletUtils.getRequest());
////        String username = loginUser.getUsername();
////        String password = loginUser.getPassword();
////        PasswordUtils.checkPassword(newPassword);
////        if (!SecurityUtils.matchesPassword(oldPassword, password)) {
////            return Result.failed("修改密码失败，旧密码错误");
////        }
////        if (SecurityUtils.matchesPassword(newPassword, password)) {
////            return Result.failed("新密码不能与旧密码相同");
////        }
////        if (userService.resetUserPwd(username, SecurityUtils.encryptPassword(newPassword)) > 0) {
////            // 更新缓存用户密码
////            loginUser.getUser().setPassword(SecurityUtils.encryptPassword(newPassword));
////            tokenService.setLoginUser(loginUser);
////            return Result.success();
////        }
////        return Result.failed("修改密码异常，请联系管理员");
////    }
////
////    /**
////     * 头像上传
////     */
////    @Operation(summary = "头像上传")
////    @Log(title = "用户头像", businessType = BusinessType.UPDATE)
////    @PostMapping("/portrait")
////    public Result<?> portrait(@RequestParam("portraitfile") MultipartFile file) throws IOException {
////        if (!file.isEmpty()) {
////            String path = "portrait" + IdUtil.simpleUUID() + CharUtil.DOT + "png";
////            String portrait = OssStorageFactory.getStorageService().upload(file.getInputStream(), path);
////            LoginUserEntity loginUser = tokenService.getLoginUser(ServletUtils.getRequest());
////            if (userService.updateUserPortrait(loginUser.getUsername(), portrait)) {
////                Map<String, Object> ajax = new HashMap<>(16);
////                ajax.put("imgUrl", portrait);
////                // 更新缓存用户头像
////                loginUser.getUser().setPortrait(portrait);
////                tokenService.setLoginUser(loginUser);
////                return Result.success(ajax);
////            }
////        }
////        return Result.failed("上传图片异常，请联系管理员");
////    }
//
//
//}
//
//
//
