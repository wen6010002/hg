package cn.szhg.mastersync.infrastructure.config;

import cn.szhg.api.notice.service.NoticeFacadeService;
import cn.szhg.api.sync.service.DataFromEncryptService;
import cn.szhg.api.sync.service.DataFromService;
import cn.szhg.crypt.CryptoUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 同步dubbo接口配置
 *
 * @author 30597
 * @since 2025-02-17 15:29
 */
@Configuration
public class SyncDubboConfiguration {
    @DubboReference(version = "1.0.0")
    private DataFromEncryptService dataFromEncryptService;

    @Autowired
    private CryptoUtils.HybridEncryptor hybridEncryptor;
    @Autowired
    private CryptoUtils.HybridDecryptor hybridDecryptor;

    @DubboReference(version = "1.0.0")
    private NoticeFacadeService noticeFacadeService;


    @Bean
    @ConditionalOnMissingBean(name = "dataFromService")
    public DataFromService dataFromService() {
        return new DataFromServerConsumerImpl(dataFromEncryptService, hybridEncryptor, hybridDecryptor);
    }

    @Bean
    @ConditionalOnMissingBean(name = "noticeFacadeService")
    public NoticeFacadeService noticeFacadeService() {
        return noticeFacadeService;
    }
}
