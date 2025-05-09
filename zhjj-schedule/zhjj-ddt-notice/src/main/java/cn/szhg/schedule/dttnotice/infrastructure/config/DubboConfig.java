package cn.szhg.schedule.dttnotice.infrastructure.config;

import cn.szhg.api.admin.service.SysUserDeptFacadeService;
import cn.szhg.api.admin.service.SysUserFacadeService;
import cn.szhg.api.notice.service.NoticeFacadeService;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Description
 *
 * @author 30597
 * @since 2025-04-30 16:41
 */
@Configuration
public class DubboConfig {
    @DubboReference(version = "1.0.0")
    private NoticeFacadeService noticeFacadeService;
    @DubboReference(version = "1.0.0")
    private SysUserDeptFacadeService sysUserDeptFacadeService;
    @DubboReference(version = "1.0.0")
    private SysUserFacadeService sysUserFacadeService;

    @Bean
    public NoticeFacadeService noticeFacadeService() {
        return noticeFacadeService;
    }

    @Bean
    public SysUserDeptFacadeService sysUserDeptFacadeService() {
        return sysUserDeptFacadeService;
    }
    @Bean
    public SysUserFacadeService sysUserFacadeService() {
        return sysUserFacadeService;
    }
}
