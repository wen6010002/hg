package cn.szhg.gateway.config;

import cn.szhg.api.admin.service.SysRoleFacadeService;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Description
 *
 * @author jinwuang
 * @since 2025-04-30 16:41
 */
@Configuration("gateWayDubboConfig")
public class DubboConfig {


    @DubboReference(version = "1.0.0")
    private SysRoleFacadeService sysRoleFacadeService;

    @Bean
    @ConditionalOnMissingBean(name = "sysRoleFacadeService")
    public SysRoleFacadeService sysRoleFacadeService() {
        return sysRoleFacadeService;
    }
}
