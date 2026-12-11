package com.reslibrarytwo.model;

/**
 */

public class HnRoomRadioGuradMessageModel extends BaseResponseModel {

    /**
     * d : {"gold_flg":"Y","silver_flg":"Y","bronze_flg":"N","gold_show":"8天","silver_show":"5小时","bronze_show":"未开通"}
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
         * gold_flg : Y
         * silver_flg : Y
         * bronze_flg : N
         * gold_show : 8天
         * silver_show : 5小时
         * bronze_show : 未开通
         */

        private String gold_flg;
        private String silver_flg;
        private String bronze_flg;
        private String gold_show;
        private String silver_show;
        private String bronze_show;

        private String  user_coin;

        public String getUser_coin() {
            return user_coin;
        }

        public void setUser_coin(String user_coin) {
            this.user_coin = user_coin;
        }

        public String getGold_flg() {
            return gold_flg;
        }

        public void setGold_flg(String gold_flg) {
            this.gold_flg = gold_flg;
        }

        public String getSilver_flg() {
            return silver_flg;
        }

        public void setSilver_flg(String silver_flg) {
            this.silver_flg = silver_flg;
        }

        public String getBronze_flg() {
            return bronze_flg;
        }

        public void setBronze_flg(String bronze_flg) {
            this.bronze_flg = bronze_flg;
        }

        public String getGold_show() {
            return gold_show;
        }

        public void setGold_show(String gold_show) {
            this.gold_show = gold_show;
        }

        public String getSilver_show() {
            return silver_show;
        }

        public void setSilver_show(String silver_show) {
            this.silver_show = silver_show;
        }

        public String getBronze_show() {
            return bronze_show;
        }

        public void setBronze_show(String bronze_show) {
            this.bronze_show = bronze_show;
        }
    }
}
