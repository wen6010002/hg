package cn.szhg.gateway.auth;

import cn.dev33.satoken.exception.NotLoginException;
import cn.dev33.satoken.exception.NotPermissionException;
import cn.dev33.satoken.exception.NotRoleException;
import cn.dev33.satoken.reactor.filter.SaReactorFilter;
import cn.dev33.satoken.router.SaRouter;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * sa-token的全局配置
 *
 * @author szdx Hollis
 */
@Configuration
@Slf4j
public class SaTokenConfigure {

    @Bean
    public SaReactorFilter getSaReactorFilter() {
        return new SaReactorFilter()
                // 拦截地址
                .addInclude("/**")
                // 开放地址
                .addExclude()
                // 鉴权方法：每次访问进入
                .setAuth(obj -> {
                    // 登录校验 -- 拦截所有路由，并排除/auth/** 用于开放登录
                    SaRouter.match("/**").notMatch("/auth/**").check(r -> StpUtil.checkLogin());
                    SaRouter.match("/profile/**").check(r -> StpUtil.checkRoleOr("profile_user", "superAdmin"));
                    SaRouter.match("/analysis/**").check(r -> StpUtil.checkRoleOr("analysis_user", "superAdmin"));
                    SaRouter.match("/warning/**").check(r -> StpUtil.checkRoleOr("warning_user", "superAdmin"));
                    SaRouter.match("/admin/**").check(r -> StpUtil.checkRoleOr("oa_admin", "superAdmin"));
                })
                // 异常处理方法：每次setAuth函数出现异常时进入
                .setError(this::getSaResult);
    }

    private SaResult getSaResult(Throwable throwable) {
        return switch (throwable) {
            case NotLoginException notLoginException -> {
                log.error("请先登录");
                yield SaResult.error("请先登录");
            }
            case NotRoleException notRoleException -> {
                log.error("您无权限进行此操作！");
                yield SaResult.error("您无权限进行此操作！");
            }
            case NotPermissionException notPermissionException -> {
                log.error("您无权限进行此操作！");
                yield SaResult.error("您无权限进行此操作！");
            }
            default -> SaResult.error(throwable.getMessage());
        };
    }
}
