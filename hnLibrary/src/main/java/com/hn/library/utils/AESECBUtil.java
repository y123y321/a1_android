package com.hn.library.utils;

import android.util.Base64;

import com.hn.library.config.NetConstant;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/**
 */

public class AESECBUtil {

    public AESECBUtil() {
    }

    /**
     * 解密
     *
     * @param content
     * @param key
     * @return
     */
    public static String decrypt(String content, String key) {
        String result = null;
        Object var3 = null;

        try {
            byte[] contentBytes = Base64.decode(content, 0);

            SecretKeySpec skeySpec = new SecretKeySpec(key.getBytes("UTF-8"), "AES");
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(2, skeySpec);
            byte[] decryptResult = cipher.doFinal(contentBytes);
            if (decryptResult != null) {
                result = new String(decryptResult, "UTF-8");
            }
        } catch (Exception var7) {
            var7.printStackTrace();
        }

        return result;
    }

    public static String decrypt(String content) {
        return decrypt(content,  NetConstant.AES_KEY);
    }

    public static String encrypt(String content) {
        return encrypt(content, NetConstant.AES_KEY);
    }

    /**
     * 加密
     *
     * @param content
     * @param key
     * @return
     */
    public static String encrypt(String content, String key) {
        byte[] encryptResult = null;
        String result = null;

        try {
            byte[] contentBytes = content.getBytes("UTF-8");
            SecretKeySpec skeySpec = new SecretKeySpec(key.getBytes("UTF-8"), "AES");
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(1, skeySpec);
            encryptResult = cipher.doFinal(contentBytes);
        } catch (Exception var7) {
            var7.printStackTrace();
        }

        if (encryptResult != null) {
            result = Base64.encodeToString(encryptResult, 0);
        }

        return result;
    }
}
