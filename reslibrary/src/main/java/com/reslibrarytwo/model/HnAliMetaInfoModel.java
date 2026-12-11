package com.reslibrarytwo.model;

public class HnAliMetaInfoModel extends BaseResponseModel {


    /**
     * d : {"order_id":"1231231233","certify_id":"1232131dfadsf"}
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
         * order_id : 1231231233
         * certify_id : 1232131dfadsf
         */

        private String order_id;
        private String certify_id;

        public String getOrder_id() {
            return order_id;
        }

        public void setOrder_id(String order_id) {
            this.order_id = order_id;
        }

        public String getCertify_id() {
            return certify_id;
        }

        public void setCertify_id(String certify_id) {
            this.certify_id = certify_id;
        }
    }
}
