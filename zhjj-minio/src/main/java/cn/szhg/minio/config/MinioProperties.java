package cn.szhg.minio.config;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * <p>
 * 用途
 * <p>
 *
 * &#064;Description
 * &#064;Author  10045
 * &#064;Date  2023/6/14 10:11
 **/

@Data
@Component
@ConfigurationProperties(prefix = "minio")
public class MinioProperties {

    /**
     * 连接地址
     */
    @Value("${minio.endpoint: http://localhost:8999}")
    private String endpoint;
    /**
     * 用户名
     */
    @Value("${minio.accessKey: minioadmin}")
    private String accessKey;
    /**
     * 密码
     */
    @Value("${minio.secretKey: minioadmin}")
    private String secretKey;
    /**
     * 域名
     */
    @Value("${minio.nginxHost: http://localhost}")
    private String nginxHost;

}
