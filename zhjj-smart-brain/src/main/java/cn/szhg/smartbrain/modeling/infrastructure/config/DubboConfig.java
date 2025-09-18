package cn.szhg.smartbrain.modeling.infrastructure.config;

import cn.szhg.api.admin.service.SysMenuFacadeService;
import cn.szhg.api.admin.service.SysUserFacadeService;
import cn.szhg.api.admin.service.SysUserModelCustomsFacadeService;
import cn.szhg.api.customsbusiness.service.*;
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

    @DubboReference(version = "1.0.0",timeout = 10000)
    private SysMenuFacadeService sysMenuFacadeService;
    @DubboReference(version = "1.0.0",timeout = 10000)
    private SysUserModelCustomsFacadeService sysUserModelCustomsFacadeService;

    @DubboReference(version = "1.0.0",timeout = 10000)
    private SysUserFacadeService sysUserFacadeService;
    @DubboReference(version = "1.0.0",timeout = 180000)
    private CheckFacadeService checkFacadeService;

    @DubboReference(version = "1.0.0",timeout = 180000)
    private TravelFacadeService travelFacadeService;

    @DubboReference(version = "1.0.0",timeout = 180000)
    private MailFacadeService mailFacadeService;

    @DubboReference(version = "1.0.0",timeout = 180000)
    private CrossFacadeService crossFacadeService;

    @DubboReference(version = "1.0.0",timeout = 180000)
    private AnimalPlantFacadeService animalPlantFacadeService;

    @DubboReference(version = "1.0.0",timeout = 10000)
    private CompanyFacadeService companyFacadeService;

    @Bean
    @ConditionalOnMissingBean(name = "checkFacadeService" )
    public CheckFacadeService checkFacadeService() {
        return checkFacadeService;
    }


    @Bean
    @ConditionalOnMissingBean(name = "travelFacadeService")
    public TravelFacadeService travelFacadeService() {
        return travelFacadeService;
    }


    @Bean
    @ConditionalOnMissingBean(name = "mailFacadeService")
    public MailFacadeService mailFacadeService() {
        return mailFacadeService;
    }

    @Bean
    @ConditionalOnMissingBean(name = "crossFacadeService")
    public CrossFacadeService crossFacadeService() {
        return crossFacadeService;
    }


    @Bean
    @ConditionalOnMissingBean(name = "animalPlantFacadeService")
    public AnimalPlantFacadeService animalPlantFacadeService() {
        return animalPlantFacadeService;
    }

    @Bean
    @ConditionalOnMissingBean(name = "sysMenuFacadeService")
    public SysMenuFacadeService sysMenuFacadeService() {
        return sysMenuFacadeService;
    }

    @Bean
    @ConditionalOnMissingBean(name = "sysUserModelCustomsFacadeService")
    public SysUserModelCustomsFacadeService sysUserModelCustomsFacadeService() {
        return sysUserModelCustomsFacadeService;
    }


    @Bean
    @ConditionalOnMissingBean(name = "SysUserFacadeService")
    public SysUserFacadeService sysUserFacadeService() {
        return sysUserFacadeService;
    }

    @Bean
    @ConditionalOnMissingBean(name = "companyFacadeService")
    public CompanyFacadeService companyFacadeService(){return companyFacadeService;}
}
