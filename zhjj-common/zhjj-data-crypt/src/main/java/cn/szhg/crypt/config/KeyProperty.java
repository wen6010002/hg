package cn.szhg.crypt.config;

import cn.szhg.crypt.util.RsaUtils;
import jakarta.annotation.PostConstruct;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.HashMap;
import java.util.Map;

/**
 * Description
 *
 * @author 30597
 * @since 2025-01-12 12:15
 */
@Component
@ConfigurationProperties(prefix = "key")
@Slf4j
@Data
public class KeyProperty {
    /**
     * RSA公钥路径
     */
    private String publicKeyStr;
    /**
     * RSA私钥路径
     */
    private String privateKeyStr;

    /**
     * 其他人RSA公钥路径
     */
    private String otherPublicKeyStr;




    private static PublicKey publicKey;
    private static PrivateKey privateKey;
    private static PublicKey sendPublicKey;

    public PublicKey getPublicKey() {
        return publicKey;
    }

    public PrivateKey getPrivateKey() {
        return privateKey;
    }

    public PublicKey getSendPublicKey() {
        return sendPublicKey;
    }


    @PostConstruct
    public void init() {
        try {
            publicKey = RsaUtils.getPublicKey(publicKeyStr);
        } catch (Exception e) {
            log.error("获取公钥失败");
        }
        try {
            privateKey = RsaUtils.getPrivateKey(privateKeyStr);
        } catch (Exception e) {
            log.error("获取私钥失败");
        }
        try {
            sendPublicKey = RsaUtils.getPublicKey(otherPublicKeyStr);
        } catch (Exception e) {
            log.error("获取发送者公钥失败");
        }
    }
}
