//package cn.szhg.machine.producer.config;
//
//import cn.szhg.api.customsbusiness.service.MachineFacadeService;
//import org.apache.dubbo.config.annotation.DubboReference;
//import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
///**
// * Description
// *
// * @author 30597
// * @since 2025-05-26 9:57
// */
//@Configuration
//public class DubboConfig {
//
//    @DubboReference(version = "1.0.0")
//    private MachineFacadeService machineFacadeService;
//
//
//    @Bean
//    @ConditionalOnMissingBean(name = "machineFacadeService")
//    public MachineFacadeService companyFacadeService(){return machineFacadeService;}
//}
