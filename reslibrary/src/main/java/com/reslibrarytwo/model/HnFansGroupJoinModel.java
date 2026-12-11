package com.reslibrarytwo.model;

public class HnFansGroupJoinModel extends BaseResponseModel {


    /**
     * d : {"fans_number":"","user_coin":"900","gift_name":"","gift_logo":"","gift_number":0}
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
         * fans_number :
         * user_coin : 900
         * gift_name :
         * gift_logo :
         * gift_number : 0
         */

        private String user_id;
        private String fans_number;
        private String user_coin;
        private String gift_name;
        private String gift_logo;
        private int gift_number;
        private int gift_duration;

        public int getGift_duration() {
            return gift_duration;
        }

        public void setGift_duration(int gift_duration) {
            this.gift_duration = gift_duration;
        }

        public String getUser_id() {
            return user_id;
        }

        public void setUser_id(String user_id) {
            this.user_id = user_id;
        }

        public String getFans_number() {
            return fans_number;
        }

        public void setFans_number(String fans_number) {
            this.fans_number = fans_number;
        }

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
    }
}
