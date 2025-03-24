package cn.szhg.crypt;

import cn.szhg.crypt.util.AesUtils;
import cn.szhg.crypt.util.EncryptData;
import cn.szhg.crypt.util.RsaUtils;
import org.apache.commons.lang3.StringUtils;

import javax.crypto.SecretKey;
import java.security.GeneralSecurityException;
import java.security.PrivateKey;
import java.security.PublicKey;

/**
 * 密码工具类
 *
 * @author 30597
 * @since 2025-01-12 10:57
 */
public class CryptoUtils {
    public interface Encryptor {
        EncryptData encrypt(byte[] data) throws GeneralSecurityException;
    }

    public interface Decryptor {
        byte[] decrypt(String encryptedData, String encryptedKey, String sign) throws GeneralSecurityException;
    }


    /**
     * 使用接受方的RSA公钥加密AES密钥，使用AES密钥加密数据，使用自己RSA私钥签名
     */
    public static class HybridEncryptor implements Encryptor {
        private final PublicKey receiverRsaPublicKey;
        private final PrivateKey ownerRsaPrivateKey;

        public HybridEncryptor(PublicKey receiverRsaPublicKey, PrivateKey ownerRsaPrivateKey) {
            this.receiverRsaPublicKey = receiverRsaPublicKey;
            this.ownerRsaPrivateKey = ownerRsaPrivateKey;
        }

        /**
         * 使用接受方的RSA公钥加密AES密钥，使用AES密钥加密数据，使用自己RSA私钥对加密后的私钥进行签名
         *
         * @param data 明文数据
         * @return 加密后的数据
         * @throws GeneralSecurityException 生成密钥失败
         */
        @Override
        public EncryptData encrypt(byte[] data) throws GeneralSecurityException {
            SecretKey aesKey = AesUtils.generateKey();
            if (data == null) {
                data = new byte[0];
            }
            String encryptedData = AesUtils.encryptToBase64(data, aesKey.getEncoded());
            String encryptedKey = RsaUtils.encryptToBase64(aesKey.getEncoded(), receiverRsaPublicKey);
            String sign = RsaUtils.sign(data, ownerRsaPrivateKey);
            return EncryptData.builder()
                    .data(encryptedData)
                    .key(encryptedKey)
                    .sign(sign)
                    .build();
        }
    }

    /**
     * 使用自己的RSA私钥解密AES密钥，使用AES密钥解密数据，使用发送方RSA公钥验证签名
     */
    public static class HybridDecryptor implements Decryptor {
        private final PublicKey senderRsaPublicKey;
        private final PrivateKey ownerRsaPrivateKey;

        public HybridDecryptor(PublicKey senderRsaPublicKey, PrivateKey ownerRsaPrivateKey) {
            this.senderRsaPublicKey = senderRsaPublicKey;
            this.ownerRsaPrivateKey = ownerRsaPrivateKey;
        }

        /**
         * 使用自己的RSA私钥解密AES密钥，使用AES密钥解密数据，使用发送方RSA公钥验证签名
         *
         * @param encryptedData 加密数据(base64)
         * @param encryptedKey  加密的key
         * @param sign          签名
         * @return 解密后的数据
         * @throws GeneralSecurityException 校验失败
         */
        @Override
        public byte[] decrypt(String encryptedData, String encryptedKey, String sign) throws GeneralSecurityException {
            //校验参数
            if (StringUtils.isBlank(encryptedKey)) {
                throw new GeneralSecurityException("key is empty");
            }
            if (StringUtils.isBlank(sign)) {
                throw new GeneralSecurityException("Signature is empty");
            }

            if (StringUtils.isBlank(encryptedData)) {
                return new byte[0];
            }
            try {
                //1.使用自己的RSA私钥解密AES密钥
                byte[] aesKeyBytes = RsaUtils.decryptFromBase64(encryptedKey, ownerRsaPrivateKey);
                //2.使用AES密钥解密数据
                byte[] data = AesUtils.decryptFromBase64(encryptedData, aesKeyBytes);
                boolean verify = false;
                //3.使用发送方RSA公钥验证签名
                try {
                    verify = RsaUtils.verify(data, senderRsaPublicKey, sign);
                } catch (Exception e) {
                    throw new GeneralSecurityException("Signature verification failed");
                }
                //校验失败
                if (!verify) {
                    throw new GeneralSecurityException("Signature verification failed");
                }
                //4.返回解密后的数据
                return data;
            } catch (Exception e) {
                throw new GeneralSecurityException("Decryption failed: " + e.getMessage());
            }
        }
    }


}
