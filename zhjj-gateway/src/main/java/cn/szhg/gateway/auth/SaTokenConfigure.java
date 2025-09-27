package cn.szhg.gateway.auth;

import cn.dev33.satoken.exception.NotLoginException;
import cn.dev33.satoken.exception.NotPermissionException;
import cn.dev33.satoken.exception.NotRoleException;
import cn.dev33.satoken.reactor.filter.SaReactorFilter;
import cn.dev33.satoken.router.SaRouter;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.hutool.core.collection.CollUtil;
import cn.szhg.api.admin.service.SysRoleFacadeService;
import cn.szhg.gateway.enums.ModuleTypeEnum;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * sa-token的全局配置
 *
 * @author szdx Hollis
 */
@Configuration
@Slf4j
@RequiredArgsConstructor
public class SaTokenConfigure {

    private final SysRoleFacadeService sysRoleFacadeService;

    @Bean
    public SaReactorFilter getSaReactorFilter() {
        return new SaReactorFilter()
                // 拦截地址
                .addInclude("/**")
                // 开放地址
                .addExclude()
                // 动态鉴权
                .setAuth(obj -> {
                    // 1. 登录校验：所有请求必须登录（除了 /auth/**）
                    SaRouter.match("/**")
                            .notMatch("/auth/**","/warning-api/**")
                            .check(r -> StpUtil.checkLogin());

                    // 获取动态映射关系（模块 -> 角色列表）
                    Map<String, List<String>> roleToModuleMapping = new HashMap<>();
                    for(ModuleTypeEnum moduleTypeEnum : ModuleTypeEnum.values()){
                        roleToModuleMapping.put(moduleTypeEnum.getCode(), sysRoleFacadeService.getRoleListByType(moduleTypeEnum.getCode()).getDatas());
                    }
                    System.out.println("roleToModuleMapping: " + roleToModuleMapping);
                    // 2. 模块级权限校验：动态注册
                    roleToModuleMapping.forEach((module, roles) -> {
                        SaRouter.match("/" + ModuleTypeEnum.getPrefix(module) + "/**").check(r -> {
                            if(CollUtil.isEmpty(roles)) {
                                throw new NotRoleException("required any role", StpUtil.getLoginType()).setCode(11041);
                            }
                            // 检查是否拥有该模块的任意角色
                            StpUtil.checkRoleOr(roles.toArray(new String[0]));
                        });
                    });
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
