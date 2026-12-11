package com.reslibrarytwo.model;

public class HnFansGroupSignModel extends BaseResponseModel {


    /**
     * d : {"user_coin":"300","gift_name":"","gift_logo":"","gift_number":0,"need_sign_in":""}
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
         * user_coin : 300
         * gift_name :
         * gift_logo :
         * gift_number : 0
         * need_sign_in :
         */

        private String user_coin;
        private String gift_name;
        private String gift_logo;
        private int gift_number;
        private String need_sign_in;

        public String getUser_coin() {
            return user_coin;
        }

        public void setUser_coin(String user_coin) {
            this.user_coin = user_coin;
        }

        public String getGift_name() {
            return gift_name;
        }

        public void setGift_name(String gift_name) {
            this.gift_name = gift_name;
        }

        public String getGift_logo() {
            return gift_logo;
        }

        public void setGift_logo(String gift_logo) {
            this.gift_logo = gift_logo;
        }

        public int getGift_number() {
            return gift_number;
        }

        public void setGift_number(int gift_number) {
            this.gift_number = gift_number;
        }

        public String getNeed_sign_in() {
            return need_sign_in;
        }

        public void setNeed_sign_in(String need_sign_in) {
            this.need_sign_in = need_sign_in;
        }
    }
}
