package cn.szhg.profile.lianzheng.infrastructure.config;

import cn.szhg.api.admin.service.SysDeptFacadeService;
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
@Configuration("lianzhengDubboConfig")
public class DubboConfig {


    @DubboReference(version = "1.0.0")
    private SysDeptFacadeService sysDeptFacadeService;

    @Bean
    @ConditionalOnMissingBean(name = "sysDeptFacadeService")
    public SysDeptFacadeService sysDeptFacadeService() {
        return sysDeptFacadeService;
    }
}
