package com.reslibrarytwo.model;

/**
 */

public class HnUserEggInfoModel extends BaseResponseModel {

    /**
     * d : {"user_coin":6270,"hammer_number":0,"eggs_hammer_coin":200,"notice_gift_flg":"Y","activity_rule_url":"https://h5.dev.tiantongkeji.cn/index/egg"}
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
         * user_coin : 6270
         * hammer_number : 0
         * eggs_hammer_coin : 200
         * notice_gift_flg : Y
         * activity_rule_url : https://h5.dev.tiantongkeji.cn/index/egg
         */

        private int user_coin;
        private int hammer_number;
        private int eggs_hammer_coin;
        private String notice_gift_flg;
        private String activity_rule_url;

        public int getUser_coin() {
            return user_coin;
        }

        public void setUser_coin(int user_coin) {
            this.user_coin = user_coin;
        }

        public int getHammer_number() {
            return hammer_number;
        }

        public void setHammer_number(int hammer_number) {
            this.hammer_number = hammer_number;
        }

        public int getEggs_hammer_coin() {
            return eggs_hammer_coin;
        }

        public void setEggs_hammer_coin(int eggs_hammer_coin) {
            this.eggs_hammer_coin = eggs_hammer_coin;
        }

        public String getNotice_gift_flg() {
            return notice_gift_flg;
        }

        public void setNotice_gift_flg(String notice_gift_flg) {
            this.notice_gift_flg = notice_gift_flg;
        }

        public String getActivity_rule_url() {
            return activity_rule_url;
        }

        public void setActivity_rule_url(String activity_rule_url) {
            this.activity_rule_url = activity_rule_url;
        }
    }
}
