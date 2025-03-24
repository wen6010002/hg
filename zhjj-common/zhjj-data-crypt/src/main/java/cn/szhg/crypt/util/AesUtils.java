package cn.szhg.crypt.util;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

/**
 * AES加密工具类
 *
 * @author 30597
 * @since 2025-01-11 23:54
 */
public class AesUtils {

    /**
     * 加密算法
     */
    public static final String ALGORITHM = "AES";
    /**
     * 加密算法/工作模式/填充方式
     */
    public static final String TRANSFORMATION = "AES/CBC/PKCS5Padding";
    /**
     * 密钥大小 128、192、256
     */
    public static final int KEY_SIZE = 256;
    /**
     * IV大小
     */
    private static final int IV_SIZE = 16;

    /**
     * 加密
     *
     * @param key  加密密钥
     * @param data 待加密的数据
     * @return 加密后的密文
     * @throws GeneralSecurityException
     */
    public static byte[] encrypt(byte[] data, byte[] key) throws GeneralSecurityException {
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        SecretKeySpec keySpec = new SecretKeySpec(key, ALGORITHM);
        // CBC模式需要生成一个16 bytes的initialization vector:
        SecureRandom sr = SecureRandom.getInstanceStrong();
        byte[] iv = sr.generateSeed(IV_SIZE);
        IvParameterSpec ivps = new IvParameterSpec(iv);
        cipher.init(Cipher.ENCRYPT_MODE, keySpec, ivps);
        byte[] encryptData = cipher.doFinal(data);
        // IV不需要保密，把IV和密文一起返回:
        return join(iv, encryptData);
    }
    /**
     * 解密
     *
     * @param key  密钥
     * @param data 密文
     * @return 明文
     * @throws GeneralSecurityException 异常
     */
    public static byte[] decrypt(byte[] data, byte[] key) throws GeneralSecurityException {
        // 把输入的数据分割成IV和密文:
        byte[] iv = new byte[IV_SIZE];
        byte[] encrypt = new byte[data.length - IV_SIZE];
        System.arraycopy(data, 0, iv, 0, IV_SIZE);
        System.arraycopy(data, IV_SIZE, encrypt, 0, encrypt.length);
        // 解密:
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        SecretKeySpec keySpec = new SecretKeySpec(key, ALGORITHM);
        IvParameterSpec ivps = new IvParameterSpec(iv);
        cipher.init(Cipher.DECRYPT_MODE, keySpec, ivps);
        return cipher.doFinal(encrypt);
    }


    /**
     * 加密
     *
     * @param key  加密密钥
     * @param data 待加密的字符串
     * @return 加密后的密文并转换为Base64
     * @throws GeneralSecurityException
     */
    public static String encryptToBase64(byte[] data, byte[] key) throws GeneralSecurityException {
        byte[] encrypted = encrypt( data, key);
        return Base64.getEncoder().encodeToString(encrypted);
    }

    /**
     * 解密
     *
     * @param key        密钥
     * @param Base64data 密文
     * @return 明文
     * @throws GeneralSecurityException 异常
     */
    public static byte[] decryptFromBase64(String Base64data, byte[] key) throws GeneralSecurityException {
        byte[] inputBytes = Base64.getDecoder().decode(Base64data);
        return decrypt(inputBytes, key);
    }


    public static byte[] join(byte[] bs1, byte[] bs2) {
        byte[] r = new byte[bs1.length + bs2.length];
        System.arraycopy(bs1, 0, r, 0, bs1.length);
        System.arraycopy(bs2, 0, r, bs1.length, bs2.length);
        return r;
    }

    /**
     * 生成密钥
     *
     * @return 密钥
     * @throws NoSuchAlgorithmException 异常
     */
    public static SecretKey generateKey() throws NoSuchAlgorithmException {
        return generateKey(KEY_SIZE);
    }

    /**
     * 生成密钥
     *
     * @param n 密钥长度
     * @return 密钥
     * @throws NoSuchAlgorithmException 异常
     */
    public static SecretKey generateKey(int n) throws NoSuchAlgorithmException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance(ALGORITHM);
        keyGenerator.init(n);
        return keyGenerator.generateKey();
    }


}
