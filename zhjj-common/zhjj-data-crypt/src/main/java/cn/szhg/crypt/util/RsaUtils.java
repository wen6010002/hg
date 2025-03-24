package cn.szhg.crypt.util;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.*;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;


/**
 * Description
 *
 * @author 30597
 * @since 2025-01-11 14:20
 */
public class RsaUtils {

    /**
     * 密钥算法
     */
    private static final String ALGORITHM = "RSA";
    /**
     * 加密/解密算法
     */
    private static final String TRANSFORMATION = "RSA";
    /**
     * 签名算法
     */
    private static final String SIGNATURE_ALGORITHM = "SHA256withRSA";
    /**
     * 密钥长度 2048,1024,512
     */
    private static final int KEY_SIZE = 2048;

    /**
     * 根据地址生成公钥与密钥
     */
    public static void generateKey(String publicKeyPath, String privateKeyPath) throws NoSuchAlgorithmException, IOException {
        // 生成公钥与密钥
        // 创建KeyPairGenerator对象，指定算法为RSA
        KeyPairGenerator keyPairGen = KeyPairGenerator.getInstance(ALGORITHM);
        // 初始化KeyPairGenerator对象，指定密钥长度为2048位
        keyPairGen.initialize(KEY_SIZE);
        // 生成密钥对
        KeyPair keyPair = keyPairGen.generateKeyPair();
        // 获取公钥
        PublicKey publicKey = keyPair.getPublic();
        // 获取私钥
        PrivateKey privateKey = keyPair.getPrivate();

        // 将公钥和私钥保存到指定文件
        saveKey(publicKey.getEncoded(), publicKeyPath);
        saveKey(privateKey.getEncoded(), privateKeyPath);
    }

    public static KeyPair generateKey() throws NoSuchAlgorithmException, IOException {
        // 创建KeyPairGenerator对象，指定算法为RSA
        KeyPairGenerator keyPairGen = KeyPairGenerator.getInstance(ALGORITHM);
        // 初始化KeyPairGenerator对象，指定密钥长度为2048位
        keyPairGen.initialize(KEY_SIZE);
        // 生成密钥对
        return keyPairGen.generateKeyPair();
    }


    public static PublicKey getPublicKey(byte[] keyBytes) throws  NoSuchAlgorithmException, InvalidKeySpecException {
        return KeyFactory.getInstance(ALGORITHM).generatePublic(new X509EncodedKeySpec(keyBytes));
    }

    public static PublicKey getPublicKey(String base64key) throws NoSuchAlgorithmException, InvalidKeySpecException {
        byte[] keyBytes = Base64.getDecoder().decode(base64key);
        return getPublicKey(keyBytes);
    }

    public static PublicKey getPublicKeyFromPath(String publicKeyPath) throws IOException, NoSuchAlgorithmException, InvalidKeySpecException {
        byte[] keyBytes = Files.readAllBytes(Paths.get(publicKeyPath));
        byte[] decode = Base64.getDecoder().decode(keyBytes);
        return getPublicKey(decode);
    }


    public static PrivateKey getPrivateKey(byte[] keyBytes) throws NoSuchAlgorithmException, InvalidKeySpecException {
        return KeyFactory.getInstance(ALGORITHM).generatePrivate(new PKCS8EncodedKeySpec(keyBytes));
    }

    public static PrivateKey getPrivateKey(String base64key) throws NoSuchAlgorithmException, InvalidKeySpecException {
        byte[] keyBytes = Base64.getDecoder().decode(base64key);
        return getPrivateKey(keyBytes);
    }
    public static PrivateKey getPrivateKeyFromPath(String privateKeyPath) throws IOException, NoSuchAlgorithmException, InvalidKeySpecException {
        byte[] keyBytes = Files.readAllBytes(Paths.get(privateKeyPath));
        byte[] decode = Base64.getDecoder().decode(keyBytes);
        return getPrivateKey(decode);
    }

    /**
     * 将密钥保存到文件
     */
    private static void saveKey(byte[] key, String filePath) throws IOException {
        String encode = Base64.getEncoder().encodeToString(key);
        Files.writeString(Paths.get(filePath), encode);
    }

    /**
     * 使用公钥进行加密
     *
     * @param data       待加密数据
     * @param publicKey 公钥
     * @return 加密后的数据
     */
    public static byte[] encrypt(byte[] data, PublicKey publicKey) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, BadPaddingException, IllegalBlockSizeException, InvalidKeySpecException {

        // 创建Cipher对象，指定算法为RSA
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        // 初始化Cipher对象，使用公钥进行加密
        cipher.init(Cipher.ENCRYPT_MODE, publicKey);
        // 加密
        return cipher.doFinal(data);
    }

    /**
     * 使用私钥进行解密
     *
     * @param data        待解密数据
     * @param privateKey 私钥
     */
    public static byte[] decrypt(byte[] data, PrivateKey privateKey) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, BadPaddingException, IllegalBlockSizeException, InvalidKeySpecException {

        // 创建Cipher对象，指定算法为RSA
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        // 初始化Cipher对象，使用私钥进行解密
        cipher.init(Cipher.DECRYPT_MODE, privateKey);
        // 解密
        return cipher.doFinal(data);
    }

    /**
     * 使用公钥进行加密
     *
     * @param data       待加密数据
     * @param publicKey 公钥字节码
     * @return 加密后的数据
     */
    public static String encryptToBase64(byte[] data, PublicKey publicKey) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, BadPaddingException, IllegalBlockSizeException, InvalidKeySpecException {
        byte[] encrypt = encrypt(data, publicKey);
        return Base64.getEncoder().encodeToString(encrypt);
    }

    /**
     * 使用私钥进行解密
     *
     * @param data        待加密数据
     * @param privateKey 私钥字节码
     * @return 加密后的数据
     */
    public static byte[] decryptFromBase64(String data, PrivateKey privateKey) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, BadPaddingException, IllegalBlockSizeException, InvalidKeySpecException {
        byte[] decode = Base64.getDecoder().decode(data);
        return decrypt(decode, privateKey);
    }


    /**
     * 使用私钥进行签名
     *
     * @param data        待签名数据
     * @param privateKey 私钥
     * @return base64编码的签名
     */
    public static String sign(byte[] data, PrivateKey privateKey) throws NoSuchAlgorithmException, InvalidKeyException, SignatureException, InvalidKeySpecException {

        // 创建Signature对象，指定算法为SHA256withRSA
        Signature signature = Signature.getInstance(SIGNATURE_ALGORITHM);
        // 初始化Signature对象，使用私钥进行签名
        signature.initSign(privateKey);
        // 更新签名内容
        signature.update(data);
        // 签名
        return Base64.getEncoder().encodeToString(signature.sign());
    }

    /**
     * 使用公钥进行验签
     *
     * @param data      待验签数据
     * @param publicKey 公钥
     * @param sign      签名(Base64编码)
     */
    public static boolean verify(byte[] data, PublicKey publicKey, String sign) throws NoSuchAlgorithmException, InvalidKeyException, SignatureException {
        // 创建Signature对象，指定算法为SHA256withRSA
        Signature signature = Signature.getInstance(SIGNATURE_ALGORITHM);
        // 初始化Signature对象，使用公钥进行验签
        signature.initVerify(publicKey);
        // 更新验签内容
        signature.update(data);
        // 获取签名字节码
        byte[] signBytes = Base64.getDecoder().decode(sign);
        // 验签
        return signature.verify(signBytes);
    }


}
