//package com.hn.library.control;
//
//import com.tencent.cos.xml.exception.CosXmlClientException;
//import com.tencent.cos.xml.utils.StringUtils;
//import com.tencent.qcloud.core.auth.BasicLifecycleCredentialProvider;
//import com.tencent.qcloud.core.auth.BasicQCloudCredentials;
//import com.tencent.qcloud.core.auth.QCloudLifecycleCredentials;
//
//import java.io.UnsupportedEncodingException;
//import java.security.InvalidKeyException;
//import java.security.NoSuchAlgorithmException;
//
//import javax.crypto.Mac;
//import javax.crypto.SecretKey;
//import javax.crypto.spec.SecretKeySpec;
//
///**
// * Copyright (C) 2016,  All rights reserved.
// * 类描述：上传
// * 创建人：刘勇
// * 创建时间：2017/2/22 16:22
// * 修改人：刘勇
// * 修改时间：2017/2/22 16:34
// * 修改备注：
// * Version:  1.0.0
// */
//public class LocalCredentialProvider extends BasicLifecycleCredentialProvider {
//    private String secretKey;
//    private long keyDuration;
//    private String secretId;
//
//    public LocalCredentialProvider(String secretId, String secretKey, long keyDuration) {
//        this.secretId = secretId;
//        this.secretKey = secretKey;
//        this.keyDuration = keyDuration;
//    }
//
//    /**
//     返回 BasicQCloudCredentials
//     */
//    @Override
//    public QCloudLifecycleCredentials fetchNewCredentials() throws CosXmlClientException {
//        long current = System.currentTimeMillis() / 1000L;
//        long expired = current + 600000;
//        String keyTime = current+";"+expired;
//        return new BasicQCloudCredentials(secretId, secretKeyToSignKey(secretKey, keyTime), keyTime);
//    }
//
//    private String secretKeyToSignKey(String secretKey, String keyTime) {
//        String signKey = null;
//        try {
//            if (secretKey == null) {
//
//            }
//            if (keyTime == null) {
//
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        try {
//            byte[] byteKey = secretKey.getBytes("utf-8");
//            SecretKey hmacKey = new SecretKeySpec(byteKey, "HmacSHA1");
//            Mac mac = Mac.getInstance("HmacSHA1");
//            mac.init(hmacKey);
//            signKey = StringUtils.toHexString(mac.doFinal(keyTime.getBytes("utf-8")));
//        } catch (Exception e) {
//
//        }
//        return signKey;
//    }
//}
