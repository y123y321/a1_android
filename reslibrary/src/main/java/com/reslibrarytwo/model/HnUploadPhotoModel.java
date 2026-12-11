package com.reslibrarytwo.model;

/**
 * Copyright (C) 2016,  All rights reserved.
 * 类描述：图片上传签名   appid
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnUploadPhotoModel extends BaseResponseModel {


    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        /**
         * config : {"sign":"rGF0q1WfBgRmonA7/BQM+BOAZHxhPTEyNTU2NTEyNzMmYj1sZWJvbGl2ZSZrPUFLSUR0ZzFGSEI1VHFDeGs0TGJKelZpOE1PRnRMYm4yYTR1YSZlPTE1NDQ2OTk2NDkmdD0xNTQ0MDk0ODQ5JnI9MTA4NDAzNDM0MiZmPQ==","appId":"1255651273","bucket":"lebolive","region":"gz","image_cdn":"https://lebolive-1255651273.image.myqcloud.com"}
         * credentials : {"sessionToken":"471b6013f450ee47ac59791a2d7b1eec1dc25c1230001","tmpSecretId":"AKIDI9xfsQAK375L5mE8SlMMD76ELtw8p08B","tmpSecretKey":"AqQk7Uzl4cmsYkhjYjZyB1Et5OdtdHR8"}
         * expiredTime : 1544102050
         */

        private ConfigBean config;
        private CredentialsBean credentials;
        private long expiredTime;

        public ConfigBean getConfig() {
            return config;
        }

        public void setConfig(ConfigBean config) {
            this.config = config;
        }

        public CredentialsBean getCredentials() {
            return credentials;
        }

        public void setCredentials(CredentialsBean credentials) {
            this.credentials = credentials;
        }

        public long getExpiredTime() {
            return expiredTime;
        }

        public void setExpiredTime(long expiredTime) {
            this.expiredTime = expiredTime;
        }

        public static class ConfigBean {
            /**
             * sign : rGF0q1WfBgRmonA7/BQM+BOAZHxhPTEyNTU2NTEyNzMmYj1sZWJvbGl2ZSZrPUFLSUR0ZzFGSEI1VHFDeGs0TGJKelZpOE1PRnRMYm4yYTR1YSZlPTE1NDQ2OTk2NDkmdD0xNTQ0MDk0ODQ5JnI9MTA4NDAzNDM0MiZmPQ==
             * appId : 1255651273
             * bucket : lebolive
             * region : gz
             * image_cdn : https://lebolive-1255651273.image.myqcloud.com
             */

            private String sign;
            private String appId;
            private String bucket;
            private String region;
            private String image_cdn;

            public String getSign() {
                return sign;
            }

            public void setSign(String sign) {
                this.sign = sign;
            }

            public String getAppId() {
                return appId;
            }

            public void setAppId(String appId) {
                this.appId = appId;
            }

            public String getBucket() {
                return bucket;
            }

            public void setBucket(String bucket) {
                this.bucket = bucket;
            }

            public String getRegion() {
                return region;
            }

            public void setRegion(String region) {
                this.region = region;
            }

            public String getImage_cdn() {
                return image_cdn;
            }

            public void setImage_cdn(String image_cdn) {
                this.image_cdn = image_cdn;
            }
        }

        public static class CredentialsBean {
            /**
             * sessionToken : 471b6013f450ee47ac59791a2d7b1eec1dc25c1230001
             * tmpSecretId : AKIDI9xfsQAK375L5mE8SlMMD76ELtw8p08B
             * tmpSecretKey : AqQk7Uzl4cmsYkhjYjZyB1Et5OdtdHR8
             */

            private String sessionToken;
            private String tmpSecretId;
            private String tmpSecretKey;

            public String getSessionToken() {
                return sessionToken;
            }

            public void setSessionToken(String sessionToken) {
                this.sessionToken = sessionToken;
            }

            public String getTmpSecretId() {
                return tmpSecretId;
            }

            public void setTmpSecretId(String tmpSecretId) {
                this.tmpSecretId = tmpSecretId;
            }

            public String getTmpSecretKey() {
                return tmpSecretKey;
            }

            public void setTmpSecretKey(String tmpSecretKey) {
                this.tmpSecretKey = tmpSecretKey;
            }
        }
    }
}
