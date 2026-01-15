package cn.szhg.admin.config;

import cn.szhg.api.minio.service.MinioFacadeService;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Dubbo远程服务配置类
 *
 * @author claude
 */
@Configuration("adminDubboConfig")
public class DubboConfig {

    /**
     * MinIO对象存储远程服务接口
     */
    @DubboReference(version = "1.0.0")
    private MinioFacadeService minioFacadeService;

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
}
