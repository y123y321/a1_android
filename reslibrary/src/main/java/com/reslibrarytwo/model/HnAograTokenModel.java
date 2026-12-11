package com.reslibrarytwo.model;

/**
 */

public class HnAograTokenModel extends BaseResponseModel {

    /**
     * d : {"agora_token":"sdfasfswfsdfsfsdf"}
     * t : 1534911421
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }


    public static class DBean {
        /**
         * agora_token : sdfasfswfsdfsfsdf
         */

        private String agora_token;
        private String token;

        public String getToken() {
            return token;
        }

        public void setToken(String token) {
            this.token = token;
        }

        public String getAgora_token() {
            return agora_token;
        }

        public void setAgora_token(String agora_token) {
            this.agora_token = agora_token;
        }
    }
}
