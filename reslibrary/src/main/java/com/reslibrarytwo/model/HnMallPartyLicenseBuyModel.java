package com.reslibrarytwo.model;

public class HnMallPartyLicenseBuyModel extends BaseResponseModel {


    /**
     * d : {"user_coin":"158826431","text":""}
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
         * user_coin : 158826431
         * text :
         */

        private String user_coin;
        private String text;

        public String getUser_coin() {
            return user_coin;
        }

        public void setUser_coin(String user_coin) {
            this.user_coin = user_coin;
        }

        public String getText() {
            return text;
        }

        public void setText(String text) {
            this.text = text;
        }
    }
}
