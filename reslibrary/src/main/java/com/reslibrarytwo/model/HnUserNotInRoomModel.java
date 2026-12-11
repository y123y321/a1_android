package com.reslibrarytwo.model;

public class HnUserNotInRoomModel extends BaseResponseModel {


    /**
     * d : {"extra_msg":"Y"}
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
         * extra_msg : Y
         */

        private String extra_msg;

        public String getExtra_msg() {
            return extra_msg;
        }

        public void setExtra_msg(String extra_msg) {
            this.extra_msg = extra_msg;
        }
    }
}
