package cn.szhg.machine.producer.controller;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.SecureUtil;
import cn.szhg.machine.producer.domain.entity.SysUser;
import cn.szhg.machine.producer.domain.enums.UserRoleEnum;
import cn.szhg.machine.producer.domain.request.UserPageQueryRequest;
import cn.szhg.machine.producer.service.SysUserService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * 管理界面接口
 *
 * @author szdx lichong
 */
@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/admin")
public class SysUserController {

    private final SysUserService sysUserService;

    /**
     * 客户端登录接口
     * @param username 用户名称
     * @param password 密码
     * @return 登录结果（包含token信息）
     */
    @PostMapping("/login")
    public Result<?> login(@RequestParam("username") String username, @RequestParam("password") String password) {
        try {
            // 参数校验
            if (StrUtil.isBlank(username) || StrUtil.isBlank(password)) {
                log.warn("登录失败：用户名或密码为空");
                return Result.error("PARAM_ERROR", "用户名或密码不能为空");
            }

            // 查询管理员信息
            SysUser user = sysUserService.getByUsername(username);
            if (user == null) {
                log.warn("登录失败：用户不存在, username={}", username);
                return Result.error("LOGIN_ERROR", "用户名或密码错误");
            }

            // 验证密码（使用MD5加密比对）
            String encryptedPassword = SecureUtil.md5(password);
            if (!encryptedPassword.equals(user.getPassword())) {
                log.warn("登录失败：密码错误, username={}", username);
                return Result.error("LOGIN_ERROR", "用户名或密码错误");
            }

            // 判断用户角色，如果是管理员则颁发token
            UserRoleEnum userRole = UserRoleEnum.getByCode(user.getRole());
            if (userRole.isAdmin()) {
                // 登录成功，颁发token
                StpUtil.login(user.getId());
                String token = StpUtil.getTokenValue();
                Long tokenExpiration = StpUtil.getTokenSessionTimeout();

                log.info("管理员登录成功: username={}, userId={}, token={}", username, user.getId(), token);

                // 返回包含token的登录信息
                return Result.success(new LoginResponse(user.getId(), username, token, tokenExpiration));
            }

            log.info("普通用户登录成功: username={}", username);
            return Result.success(Boolean.TRUE);
        } catch (Exception e) {
            log.error("登录异常: username={}", username, e);
            return Result.error("SYSTEM_ERROR", "登录失败，请稍后重试");
        }
    }

    /**
     * 登录响应对象
     */
    public record LoginResponse(String userId, String username, String token, Long tokenExpiration) {
    }

    /**
     * 添加用户
     * @param sysUser 用户信息
     * @return 添加结果
     */
    @PostMapping("/add")
    public Result<String> addUser(@RequestBody SysUser sysUser) {
        try {
            if(ObjectUtil.isEmpty(sysUser)){
                return Result.error("PARAM_ERROR", "参数不能为空");
            }
            String username = sysUser.getUsername();
            String password = sysUser.getPassword();
            // 参数校验
            if (StrUtil.isBlank(username) || StrUtil.isBlank(password)) {
                log.warn("添加用户失败：用户名或密码为空");
                return Result.error("PARAM_ERROR", "用户名或密码不能为空");
            }
            // 密码使用MD5加密
            sysUser.setPassword(SecureUtil.md5(password));

            String result = sysUserService.addAdmin(sysUser);
            log.info("添加用户: username={}, result={}", username, result);
            return Result.success(result);
        } catch (Exception e) {
            log.error("添加用户异常:", e);
            return Result.error("SYSTEM_ERROR", "添加用户失败");
        }
    }

    /**
     * 删除用户
     * @param id 用户ID
     * @return 删除结果
     */
    @GetMapping("/delete")
    public Result<String> deleteUser(@RequestParam("id") String id) {
        try {
            // 参数校验
            if (StrUtil.isBlank(id)) {
                log.warn("删除用户失败：用户ID为空");
                return Result.error("PARAM_ERROR", "用户ID不能为空");
            }

            String result = sysUserService.deleteAdmin(id);
            log.info("删除用户: id={}, result={}", id, result);
            return Result.success(result);
        } catch (Exception e) {
            log.error("删除用户异常: id={}", id, e);
            return Result.error("SYSTEM_ERROR", "删除用户失败");
        }
    }

    /**
     * 修改用户信息
     * @param sysUser 用户信息
     * @return 修改结果
     */
    @PostMapping("/update")
    public Result<String> updateUser(@RequestBody SysUser sysUser) {
        try {
            if (ObjectUtil.isEmpty(sysUser)){
                return Result.error("PARAM_ERROR", "参数不能为空");
            }
            String id = sysUser.getId();
            String password = sysUser.getPassword();
            // 参数校验
            if (StrUtil.isBlank(id)) {
                log.warn("修改用户失败：用户ID为空");
                return Result.error("PARAM_ERROR", "用户ID不能为空");
            }


            if (StrUtil.isNotBlank(password)) {
                // 密码使用MD5加密
                sysUser.setPassword(SecureUtil.md5(password));
            }

            String result = sysUserService.updateAdmin(sysUser);
            log.info("修改用户: id={}, result={}", id, result);
            return Result.success(result);
        } catch (Exception e) {
            log.error("修改用户异常:", e);
            return Result.error("SYSTEM_ERROR", "修改用户失败");
        }
    }

    /**
     * 分页查询用户
     * @param request 查询参数（支持 username、realName、role 查询）
     * @return 分页结果
     */
    @GetMapping("/page")
    public Result<?> getPage(UserPageQueryRequest request) {
        try {
            log.info("分页查询用户: currentPage={}, pageSize={}, username={}, realName={}, role={}",
                    request.getCurrentPage(), request.getPageSize(), request.getUsername(),
                    request.getRealName(), request.getRole());
            return Result.success(sysUserService.getPage(request));
        } catch (Exception e) {
            log.error("分页查询用户异常", e);
            return Result.error("SYSTEM_ERROR", "查询失败");
        }
    }
}
