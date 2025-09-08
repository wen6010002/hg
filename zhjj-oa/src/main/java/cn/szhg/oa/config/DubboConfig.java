package cn.szhg.oa.config;

import cn.szhg.api.admin.service.SysUserDeptFacadeService;
import cn.szhg.api.admin.service.SysUserFacadeService;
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
@Configuration("oaDubboConfig")
public class DubboConfig {


    @DubboReference(version = "1.0.0")
    private SysUserDeptFacadeService sysUserDeptFacadeService;

    @DubboReference(version = "1.0.0")
    private SysUserFacadeService sysUserFacadeService;

    @Bean
    @ConditionalOnMissingBean(name = "sysUserDeptFacadeService")
    public SysUserDeptFacadeService sysUserDeptFacadeService() {
        return sysUserDeptFacadeService;
    }
    @Bean
    @ConditionalOnMissingBean(name = "sysUserFacadeService")
    public SysUserFacadeService sysUserFacadeService() {
        return sysUserFacadeService;
    }
}
