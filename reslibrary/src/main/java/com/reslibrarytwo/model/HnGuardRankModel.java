package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

/**
 */

public class HnGuardRankModel extends BaseResponseModel {


    /**
     * d : {"rank":[{"user_id":"12","user_nickname":"小助手","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/07/17/0f2b68172c.jpg","show_time":"8天","gold_flg":"Y","silver_flg":"Y","bronze_flg":"Y"},{"user_id":"63","user_nickname":"hhhhh","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132","show_time":"1小时","gold_flg":"Y","silver_flg":"Y","bronze_flg":"N"}]}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private List<RankBean> rank;
        private int total;

        public int getTotal() {
            return total;
        }

        public void setTotal(int total) {
            this.total = total;
        }

        public List<RankBean> getRank() {
            return rank;
        }

        public void setRank(List<RankBean> rank) {
            this.rank = rank;
        }

        public static class RankBean {
            /**
             * user_id : 12
             * user_nickname : 小助手
             * user_avatar : https://lebolive-1255651273.image.myqcloud.com/image/2019/07/17/0f2b68172c.jpg
             * show_time : 8天
             * gold_flg : Y
             * silver_flg : Y
             * bronze_flg : Y
             */

            private String user_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String show_time;
            private String gold_flg;
            private String silver_flg;
            private String bronze_flg;

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getUser_nickname() {
                return user_nickname;
            }

            public void setUser_nickname(String user_nickname) {
                this.user_nickname = user_nickname;
            }

            public HnColorfulNicknameBean getUser_colorful_nickname() {
                return user_colorful_nickname;
            }

            public void setUser_colorful_nickname(HnColorfulNicknameBean user_colorful_nickname) {
                this.user_colorful_nickname = user_colorful_nickname;
            }

            public String getUser_avatar() {
                return user_avatar;
            }

            public void setUser_avatar(String user_avatar) {
                this.user_avatar = user_avatar;
            }

            public String getShow_time() {
                return show_time;
            }

            public void setShow_time(String show_time) {
                this.show_time = show_time;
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
        }
    }
}
