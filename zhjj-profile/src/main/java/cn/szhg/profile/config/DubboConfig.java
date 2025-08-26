package cn.szhg.profile.config;

import cn.szhg.api.admin.service.SysDeptFacadeService;
import cn.szhg.api.neo4j.service.PersonGraphFacadeService;
import cn.szhg.api.oa.service.DfljTableFacadeService;
import cn.szhg.api.oa.service.XfProblemFacadeService;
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
@Configuration("profileDubboConfig")
public class DubboConfig {


    @DubboReference(version = "1.0.0")
    private SysDeptFacadeService sysDeptFacadeService;

    @DubboReference(version = "1.0.0")
    private XfProblemFacadeService xfProblemFacadeService;

    @DubboReference(version = "1.0.0")
    private DfljTableFacadeService dfljTableFacadeService;

    @DubboReference(version = "1.0.0")
    private PersonGraphFacadeService personGraphFacadeService;

    @Bean
    @ConditionalOnMissingBean(name = "sysDeptFacadeService")
    public SysDeptFacadeService sysDeptFacadeService() {
        return sysDeptFacadeService;
    }

    @Bean
    @ConditionalOnMissingBean(name = "xfProblemFacadeService")
    public XfProblemFacadeService xfProblemFacadeService() {
        return xfProblemFacadeService;
    }

    @Bean
    @ConditionalOnMissingBean(name = "dfljTableFacadeService")
    public DfljTableFacadeService dfljTableFacadeService() {
        return dfljTableFacadeService;
    }

    @Bean
    @ConditionalOnMissingBean(name = "personGraphFacadeService")
    public PersonGraphFacadeService personGraphFacadeService() {
        return personGraphFacadeService;
    }
}
