package cn.szhg.tduck.framework.security.controller;

import cn.hutool.core.map.MapUtil;

import cn.szhg.tduck.common.entity.security.LoginUserEntity;
import cn.szhg.tduck.common.entity.security.SysUserVO;
import cn.szhg.tduck.common.util.Result;
import cn.szhg.tduck.framework.security.service.SysLoginService;
import cn.szhg.tduck.framework.security.service.SysPermissionService;
import cn.szhg.tduck.framework.security.service.TokenService;
import cn.szhg.tduck.system.constant.enums.AcheNameEnum;
import cn.szhg.tduck.system.entity.SysMenuEntity;
import cn.szhg.tduck.system.request.LoginRequest;
import cn.szhg.tduck.system.service.SysMenuService;
import cn.szhg.tduck.system.util.PasswordUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 登录验证
 *
 * @author smalljop
 */
@Tag(name = "登录验证模块")
@RestController
@RequiredArgsConstructor
@Slf4j
public class SysLoginController {
    private final SysLoginService loginService;
    private final SysMenuService menuService;
    private final SysPermissionService permissionService;
    private final TokenService tokenService;

    @Qualifier("redisTemplate")
    private RedisTemplate redisTemplate;

    /**
     * 登录方法
     *
     * @param loginBody 登录信息
     * @return 结果
     */
    @Operation(summary = "通过账号密码登录")
    @PostMapping("/login")
    public Result<?> login(@RequestBody LoginRequest loginBody) {
        if (loginBody == null) {
            System.out.println("登录请求体为空");
        }
        else {
            System.out.println(loginBody.toString());
        }

        System.out.println("登录开始");
        // 生成令牌
        try{
            String token = loginService.login(loginBody.getUsername(), PasswordUtils.decryptPassword(loginBody.getPassword()));
            System.out.println("登录结束");
            return Result.success(token);
        }catch(Exception e){
            e.printStackTrace();
            System.out.println("登录失败:"+e.getMessage());
            return Result.failed("登录失效，请重新登录");
        }

    }

    /**
     * 通过redisToken登录
     *
     * @param token 智慧纪检token
     * @return 结果
     */
    @Operation(summary = "通过redisToken登录")
    @GetMapping("/authLoginByRedisToken")
    public Result<?> authLoginByRedisToken(@RequestParam String token) {
        System.out.println("redisToken登录开始");
        String isLogin = "isLogin";
        if (!redisTemplate.opsForHash().hasKey(token, isLogin)) {
            return Result.failed("用户门户未登录");
        }
        String username = (String) redisTemplate.opsForValue().get(AcheNameEnum.TOKEN.getAcheName() + token);
        // 生成token
        String resultToken = loginService.loginByUsername(username);

        return Result.success(resultToken);
    }

    /**
     * 获取用户信息
     *
     * @return 用户信息
     */
    @Operation(summary = "获取用户信息")
    @GetMapping("/getInfo")
    public Result<?> getInfo(HttpServletRequest request) {
        System.out.println("-------------------------------");
        LoginUserEntity loginUser = tokenService.getLoginUser(request);
        SysUserVO user = loginUser.getUser();
        // 角色集合
        Set<String> roles = permissionService.getRolePermission(user);
        // 权限集合
        Set<String> permissions = permissionService.getMenuPermission(user);
        Map<String, Object> result = MapUtil.newHashMap();
        result.put("user", user);
        result.put("roles", roles);
        result.put("permissions", permissions);
        return Result.success(result);
    }

    /**
     * 获取路由信息
     *
     * @return 路由信息
     */
    @Operation(summary = "获取路由信息")
    @GetMapping("/getRouters")
    public Result<?> getRouters(HttpServletRequest request) {
        LoginUserEntity loginUser = tokenService.getLoginUser(request);
        // 用户信息
        SysUserVO user = loginUser.getUser();
        List<SysMenuEntity> menus = menuService.getMenuTreeByUserId(user.getId());
        return Result.success(menuService.buildRouterMenus(menus));
    }

}
