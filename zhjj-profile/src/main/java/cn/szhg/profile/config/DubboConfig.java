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
 * Dubbo远程服务配置类
 * 配置并注入各个远程Dubbo服务接口，包括用户管理、部门管理、文件存储、
 * 图数据库、智慧大脑等多个微服务模块的Facade接口
 *
 * @author jinwuang
 * @since 2025-04-30 16:41
 */
@Configuration("profileDubboConfig")
public class DubboConfig {


    /**
     * 系统部门远程服务接口
     */
    @DubboReference(version = "1.0.0")
    private SysDeptFacadeService sysDeptFacadeService;

    /**
     * 系统用户远程服务接口
     */
    @DubboReference(version = "1.0.0")
    private SysUserFacadeService sysUserFacadeService;

    /**
     * 信访问题远程服务接口
     */
    @DubboReference(version = "1.0.0")
    private XfProblemFacadeService xfProblemFacadeService;

    /**
     * 党风廉政征询表远程服务接口
     */
    @DubboReference(version = "1.0.0")
    private DfljTableFacadeService dfljTableFacadeService;

    /**
     * 人物关系图数据库远程服务接口
     */
    @DubboReference(version = "1.0.0")
    private PersonGraphFacadeService personGraphFacadeService;

    /**
     * MinIO对象存储远程服务接口
     */
    @DubboReference(version = "1.0.0")
    private MinioFacadeService minioFacadeService;

    /**
     * 模型信息远程服务接口
     */
    @DubboReference(version = "1.0.0")
    private ModelInfoFacadeService modelInfoFacadeService;

    /**
     * 监督管理远程服务接口
     */
    @DubboReference(version = "1.0.0")
    private SuperviseFacadeService superviseFacadeService;

    /**
     * 智慧大脑线索分析远程服务接口
     */
    @DubboReference(version = "1.0.0")
    private AllClueFacadeService allClueFacadeService;

    /**
     * 用户部门关系远程服务接口
     */
    @DubboReference(version = "1.0.0")
    private SysUserDeptFacadeService sysUserDeptFacadeService;

    /**
     * 注册系统部门服务Bean
     * 当容器中不存在同名Bean时才注册，避免重复
     *
     * @return 系统部门远程服务实例
     */
    @Bean
    @ConditionalOnMissingBean(name = "sysDeptFacadeService")
    public SysDeptFacadeService sysDeptFacadeService() {
        return sysDeptFacadeService;
    }

    /**
     * 注册信访问题服务Bean
     *
     * @return 信访问题远程服务实例
     */
    @Bean
    @ConditionalOnMissingBean(name = "xfProblemFacadeService")
    public XfProblemFacadeService xfProblemFacadeService() {
        return xfProblemFacadeService;
    }

    /**
     * 注册党风廉政征询服务Bean
     *
     * @return 党风廉政征询远程服务实例
     */
    @Bean
    @ConditionalOnMissingBean(name = "dfljTableFacadeService")
    public DfljTableFacadeService dfljTableFacadeService() {
        return dfljTableFacadeService;
    }

    /**
     * 注册人物关系图服务Bean
     *
     * @return 人物关系图远程服务实例
     */
    @Bean
    @ConditionalOnMissingBean(name = "personGraphFacadeService")
    public PersonGraphFacadeService personGraphFacadeService() {
        return personGraphFacadeService;
    }

    /**
     * 注册MinIO对象存储服务Bean
     *
     * @return MinIO远程服务实例
     */
    @Bean
    @ConditionalOnMissingBean(name = "minioFacadeService")
    public MinioFacadeService minioFacadeService() {
        return minioFacadeService;
    }

    /**
     * 注册模型信息服务Bean
     *
     * @return 模型信息远程服务实例
     */
    @Bean
    @ConditionalOnMissingBean(name = "modelInfoFacadeService")
    public ModelInfoFacadeService modelInfoFacadeService() {
        return modelInfoFacadeService;
    }

    /**
     * 注册监督管理服务Bean
     *
     * @return 监督管理远程服务实例
     */
    @Bean
    @ConditionalOnMissingBean(name = "superviseFacade")
    public SuperviseFacadeService superviseFacade() {
        return superviseFacadeService;
    }

    /**
     * 注册智慧大脑线索分析服务Bean
     *
     * @return 智慧大脑远程服务实例
     */
    @Bean
    @ConditionalOnMissingBean(name = "allClueFacadeService")
    public AllClueFacadeService allClueFacadeService() {
        return allClueFacadeService;
    }

    /**
     * 注册系统用户服务Bean
     *
     * @return 系统用户远程服务实例
     */
    @Bean
    @ConditionalOnMissingBean(name = "sysUserFacadeService")
    public SysUserFacadeService sysUserFacadeService() {
        return sysUserFacadeService;
    }

    /**
     * 注册用户部门关系服务Bean
     *
     * @return 用户部门关系远程服务实例
     */
    @Bean
    @ConditionalOnMissingBean(name = "sysUserDeptFacadeService")
    public SysUserDeptFacadeService sysUserDeptFacadeService() {
        return sysUserDeptFacadeService;
    }
}
