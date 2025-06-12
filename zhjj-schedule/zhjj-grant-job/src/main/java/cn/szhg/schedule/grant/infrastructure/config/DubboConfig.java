package cn.szhg.schedule.grant.infrastructure.config;

import cn.szhg.api.admin.service.ModelInfoFacadeService;
import cn.szhg.api.admin.service.SysDeptFacadeService;
import cn.szhg.api.admin.service.SysUserDeptFacadeService;
import cn.szhg.api.admin.service.SysUserFacadeService;
import cn.szhg.api.notice.service.NoticeFacadeService;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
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
    private SysUserDeptFacadeService sysUserDeptFacadeService;

    @DubboReference(version = "1.0.0")
    private SysUserFacadeService sysUserFacadeService;

    @DubboReference(version = "1.0.0")
    private SysDeptFacadeService sysDeptFacadeService;

    @DubboReference(version = "1.0.0")
    private ModelInfoFacadeService modelInfoFacadeService;


//    @Bean
//    @ConditionalOnMissingBean(name = "sysUserDeptFacadeService")
//    public SysUserDeptFacadeService sysUserDeptFacadeService() {
//        return sysUserDeptFacadeService;
//    }
//    @Bean
//    @ConditionalOnMissingBean(name = "sysUserFacadeService")
//    public SysUserFacadeService sysUserFacadeService() {
//        return sysUserFacadeService;
//    }
////
//    @Bean
//    @ConditionalOnMissingBean(name = "sysDeptFacadeService")
//    public SysDeptFacadeService sysDeptFacadeService() {
//        return sysDeptFacadeService;
//    }
//    @Bean
//    @ConditionalOnMissingBean(name = "modelInfoFacadeService")
//    public ModelInfoFacadeService modelInfoFacadeService() {
//        return modelInfoFacadeService;
//    }
}
