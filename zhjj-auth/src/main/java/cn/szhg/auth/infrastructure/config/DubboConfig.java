package cn.szhg.auth.infrastructure.config;

import cn.szhg.api.admin.service.SysMenuFacadeService;
import cn.szhg.api.admin.service.SysUserFacadeService;
import cn.szhg.api.notice.service.NoticeFacadeService;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Description
 *
 * @author 30597
 * @since 2025-04-14 17:31
 */
@Configuration
public class DubboConfig {
    @DubboReference(version = "1.0.0")
    private SysUserFacadeService userFacadeService;

    @DubboReference(version = "1.0.0")
    private SysMenuFacadeService sysMenuFacadeService;

    @DubboReference(version = "1.0.0")
    private NoticeFacadeService noticeFacadeService;

    @Bean
    public SysUserFacadeService getUserFacadeService() {
        return userFacadeService;
    }

    @Bean
    public SysMenuFacadeService getSysMenuFacadeService() {
        return sysMenuFacadeService;
    }

    @Bean
    public NoticeFacadeService getNoticeFacadeService() {
        return noticeFacadeService;
    }
}
