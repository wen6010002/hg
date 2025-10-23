package cn.szhg.oa.config;

import cn.szhg.api.admin.service.SysDeptFacadeService;
import cn.szhg.api.admin.service.SysUserDeptFacadeService;
import cn.szhg.api.admin.service.SysUserFacadeService;
import cn.szhg.api.minio.service.MinioFacadeService;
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

    @DubboReference(version = "1.0.0")
    private SysDeptFacadeService sysDeptFacadeService;

    @DubboReference(version = "1.0.0")
    private MinioFacadeService minioFacadeService;

    @Bean
    @ConditionalOnMissingBean(name = "sysDeptFacadeService")
    public SysDeptFacadeService sysDeptFacadeService() {
        return sysDeptFacadeService;
    }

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

    @Bean
    @ConditionalOnMissingBean(name = "minioFacadeService")
    public MinioFacadeService minioFacadeService(){
        return minioFacadeService;
    }
}
