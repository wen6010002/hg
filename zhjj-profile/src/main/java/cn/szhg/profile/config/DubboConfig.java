package cn.szhg.profile.config;

import cn.szhg.api.admin.service.ModelInfoFacadeService;
import cn.szhg.api.admin.service.SysDeptFacadeService;
import cn.szhg.api.admin.service.SysUserDeptFacadeService;
import cn.szhg.api.admin.service.SysUserFacadeService;
import cn.szhg.api.minio.service.MinioFacadeService;
import cn.szhg.api.neo4j.service.PersonGraphFacadeService;
import cn.szhg.api.oa.service.DfljTableFacadeService;
import cn.szhg.api.oa.service.SuperviseFacadeService;
import cn.szhg.api.oa.service.XfProblemFacadeService;
import cn.szhg.api.smartbrain.service.AllClueFacadeService;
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
    private SysUserFacadeService sysUserFacadeService;

    @DubboReference(version = "1.0.0")
    private XfProblemFacadeService xfProblemFacadeService;

    @DubboReference(version = "1.0.0")
    private DfljTableFacadeService dfljTableFacadeService;

    @DubboReference(version = "1.0.0")
    private PersonGraphFacadeService personGraphFacadeService;

    @DubboReference(version = "1.0.0")
    private MinioFacadeService minioFacadeService;

    @DubboReference(version = "1.0.0")
    private ModelInfoFacadeService modelInfoFacadeService;

    @DubboReference(version = "1.0.0")
    private SuperviseFacadeService superviseFacadeService;

    @DubboReference(version = "1.0.0")
    private AllClueFacadeService allClueFacadeService;

    @DubboReference(version = "1.0.0")
    private SysUserDeptFacadeService sysUserDeptFacadeService;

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

    @Bean
    @ConditionalOnMissingBean(name = "minioFacadeService")
    public MinioFacadeService minioFacadeService() {
        return minioFacadeService;
    }

    @Bean
    @ConditionalOnMissingBean(name = "modelInfoFacadeService")
    public ModelInfoFacadeService modelInfoFacadeService() {
        return modelInfoFacadeService;
    }

    @Bean
    @ConditionalOnMissingBean(name = "superviseFacade")
    public SuperviseFacadeService superviseFacade() {
        return superviseFacadeService;
    }

    @Bean
    @ConditionalOnMissingBean(name = "allClueFacadeService")
    public AllClueFacadeService allClueFacadeService() {
        return allClueFacadeService;
    }

    @Bean
    @ConditionalOnMissingBean(name = "allClueFacadeService")
    public SysUserFacadeService sysUserFacadeService() {
        return sysUserFacadeService;
    }

    @Bean
    @ConditionalOnMissingBean(name = "allClueFacadeService")
    public SysUserDeptFacadeService sysUserDeptFacadeService() {
        return sysUserDeptFacadeService;
    }
}
