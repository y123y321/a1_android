package com.reslibrarytwo.model;

public class HnAcceptOrderModel extends BaseResponseModel {


    /**
     * d : {"status":"","countdown":""}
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
         * status :
         * countdown :
         */

        private String status;
        private String countdown;

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getCountdown() {
            return countdown;
        }

        public void setCountdown(String countdown) {
            this.countdown = countdown;
        }
    }
}
