package cn.szhg.neo4j.config;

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
@Configuration("neo4jDubboConfig")
public class DubboConfig {


    @DubboReference(version = "1.0.0")
    private MinioFacadeService minioFacadeService;

    @Bean
    @ConditionalOnMissingBean(name = "minioFacadeService")
    public MinioFacadeService minioFacadeService() {
        return minioFacadeService;
    }
}
