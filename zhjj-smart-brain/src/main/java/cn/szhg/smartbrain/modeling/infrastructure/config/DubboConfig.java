package cn.szhg.smartbrain.modeling.infrastructure.config;

import cn.szhg.api.admin.service.SysMenuFacadeService;
import cn.szhg.api.admin.service.SysUserModelCustomsFacadeService;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Description
 *
 * @author 30597
 * @since 2025-05-26 9:57
 */
@Configuration
public class DubboConfig {

    @DubboReference(version = "1.0.0")
    private SysMenuFacadeService sysMenuFacadeService;
    @DubboReference(version = "1.0.0")
    private SysUserModelCustomsFacadeService sysUserModelCustomFacadeService;


    @Bean
    @ConditionalOnMissingBean(name = "sysMenuFacadeService")
    public SysMenuFacadeService sysMenuFacadeService() {
        return sysMenuFacadeService;
    }

    @Bean
    @ConditionalOnMissingBean(name = "sysUserModelCustomFacadeService")
    public SysUserModelCustomsFacadeService sysUserModelCustomFacadeService() {
        return sysUserModelCustomFacadeService;
    }
}
