package cn.szhg.crypt.config;

import cn.szhg.crypt.CryptoUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 加密配置
 *
 * @author 30597
 * @since 2025-02-17 11:11
 */
@Configuration
@EnableConfigurationProperties(KeyProperty.class)
public class CryptConfiguration {
    @Autowired
    private KeyProperty keyProperty;

    @Bean
    public CryptoUtils.HybridEncryptor hybridEncryptor() {
        return new CryptoUtils.HybridEncryptor(keyProperty.getSendPublicKey(), keyProperty.getPrivateKey());
    }

    @Bean
    public CryptoUtils.HybridDecryptor hybridDecryptor() {
        return new CryptoUtils.HybridDecryptor(keyProperty.getSendPublicKey(), keyProperty.getPrivateKey());
    }
}
