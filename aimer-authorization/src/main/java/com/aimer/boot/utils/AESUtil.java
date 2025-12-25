/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/4/3 14:49
 */
package com.aimer.boot.utils;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

public class AESUtil {

    private static final String AES = "AES";
    // 默认的加密算法
    private static final String AES_ALGORITHM = "AES/CBC/PKCS5Padding";
    // 默认的密钥长度
    private static final int KEY_SIZE = 128;
    // 默认的初始化向量
    private static final String DEFAULT_IV = "0102030405060708";
    // 默认的密钥
    private static final String DEFAULT_KEY = "AimerSecretKeyLhzh";

    /**
     * 生成AES密钥
     *
     * @return Base64编码的AES密钥
     */
    public static String generateKey() {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance(AES);
            keyGenerator.init(KEY_SIZE, new SecureRandom());
            SecretKey secretKey = keyGenerator.generateKey();
            return Base64.getEncoder().encodeToString(secretKey.getEncoded());
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("生成AES密钥失败", e);
        }
    }

    /**
     * 使用默认密钥加密
     *
     * @param content 需要加密的内容
     * @return 加密后的Base64字符串
     */
    public static String encrypt(String content) {
        return encrypt(content, DEFAULT_KEY);
    }

    /**
     * 使用指定密钥加密
     *
     * @param content 需要加密的内容
     * @param key     加密密钥
     * @return 加密后的Base64字符串
     */
    public static String encrypt(String content, String key) {
        try {
            byte[] keyBytes = getKeyBytes(key);
            byte[] ivBytes = DEFAULT_IV.getBytes(StandardCharsets.UTF_8);

            Cipher cipher = Cipher.getInstance(AES_ALGORITHM);
            SecretKeySpec keySpec = new SecretKeySpec(keyBytes, AES);
            IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);

            cipher.init(Cipher.ENCRYPT_MODE, keySpec, ivSpec);
            byte[] encryptedBytes = cipher.doFinal(content.getBytes(StandardCharsets.UTF_8));

            return Base64.getEncoder().encodeToString(encryptedBytes);
        } catch (Exception e) {
            throw new RuntimeException("AES加密失败", e);
        }
    }

    /**
     * 使用默认密钥解密
     *
     * @param encryptedContent 加密后的Base64字符串
     * @return 解密后的内容
     */
    public static String decrypt(String encryptedContent) {
        return decrypt(encryptedContent, DEFAULT_KEY);
    }

    /**
     * 使用指定密钥解密
     *
     * @param encryptedContent 加密后的Base64字符串
     * @param key              解密密钥
     * @return 解密后的内容
     */
    public static String decrypt(String encryptedContent, String key) {
        try {
            byte[] keyBytes = getKeyBytes(key);
            byte[] ivBytes = DEFAULT_IV.getBytes(StandardCharsets.UTF_8);
            byte[] encryptedBytes = Base64.getDecoder().decode(encryptedContent);

            Cipher cipher = Cipher.getInstance(AES_ALGORITHM);
            SecretKeySpec keySpec = new SecretKeySpec(keyBytes, AES);
            IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);

            cipher.init(Cipher.DECRYPT_MODE, keySpec, ivSpec);
            byte[] decryptedBytes = cipher.doFinal(encryptedBytes);

            return new String(decryptedBytes, StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new RuntimeException("AES解密失败", e);
        }
    }

    /**
     * 获取密钥字节数组，确保长度为16字节
     *
     * @param key 密钥字符串
     * @return 16字节的密钥字节数组
     */
    private static byte[] getKeyBytes(String key) {
        byte[] keyBytes = key.getBytes(StandardCharsets.UTF_8);
        byte[] result = new byte[16]; // AES-128需要16字节密钥

        // 如果密钥长度不足16字节，则填充0；如果超过16字节，则截取前16字节
        System.arraycopy(keyBytes, 0, result, 0, Math.min(keyBytes.length, 16));

        return result;
    }
}
