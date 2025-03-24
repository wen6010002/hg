package cn.szhg.minio.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Description
 *
 * @author 30597
 * @since 2025-02-14 18:25
 */
@ConfigurationProperties(prefix = MinioProperties.PREFIX)
public class MinioProperties {
    public static final String PREFIX = "minio";

    private String endpoint;
    private String accessKey;
    private String secretKey;
    private String nginxHost;
    private String bucketName;

    public String getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(String endpoint) {
        this.endpoint = endpoint;
    }

    public String getAccessKey() {
        return accessKey;
    }

    public void setAccessKey(String accessKey) {
        this.accessKey = accessKey;
    }

    public String getSecretKey() {
        return secretKey;
    }

    public void setSecretKey(String secretKey) {
        this.secretKey = secretKey;
    }

    public String getNginxHost() {
        return nginxHost;
    }

    public void setNginxHost(String nginxHost) {
        this.nginxHost = nginxHost;
    }

    public String getBucketName() {
        return bucketName;
    }

    public void setBucketName(String bucketName) {
        this.bucketName = bucketName;
    }


}
