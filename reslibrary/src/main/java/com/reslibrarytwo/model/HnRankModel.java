package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.text.TextUtils;

import java.util.List;

/**
 */

public class HnRankModel extends BaseResponseModel {


    /**
     * d : {"rank":[{"user_id":20,"user_nickname":"丽江的小钭","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex1.png","user_avatar_frame":"0","rank_score":540}],"deadline":"1561996799"}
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
         * rank : [{"user_id":20,"user_nickname":"丽江的小钭","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex1.png","user_avatar_frame":"0","rank_score":540}]
         * deadline : 1561996799
         */

        private List<RankBean> rank;
        private String my_index;

        public String getMy_index() {
            return my_index;
        }

        public void setMy_index(String my_index) {
            this.my_index = my_index;
        }

        public List<RankBean> getRank() {
            return rank;
        }

        public void setRank(List<RankBean> rank) {
            this.rank = rank;
        }

        public static class RankBean {
            /**
             * user_id : 20
             * user_nickname : 丽江的小钭
             * user_avatar : https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex1.png
             * user_avatar_frame : 0
             * rank_score : 540
             */

            private String user_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_rich_level;
            private String user_charm_level;
            private String user_number;
            private String user_nobility_source;
            private String user_avatar_frame;
            private String user_rank_show_flg = "Y";
            private long rank_score;
            private String cp_flg;//是否是cp

            public boolean isCp(){
                if (TextUtils.isEmpty(cp_flg) || "N".equals(cp_flg)){
                    return false;
                }
                return true;
            }

            public String getCp_flg() {
                return cp_flg;
            }

            public void setCp_flg(String cp_flg) {
                this.cp_flg = cp_flg;
            }

            public String getUser_rich_level() {
                return user_rich_level;
            }

            public void setUser_rich_level(String user_rich_level) {
                this.user_rich_level = user_rich_level;
            }

            public String getUser_charm_level() {
                return user_charm_level;
            }

            public void setUser_charm_level(String user_charm_level) {
                this.user_charm_level = user_charm_level;
            }

            public String getUser_number() {
                return user_number;
            }

            public void setUser_number(String user_number) {
                this.user_number = user_number;
            }

            public String getUser_nobility_source() {
                return user_nobility_source;
            }

            public void setUser_nobility_source(String user_nobility_source) {
                this.user_nobility_source = user_nobility_source;
            }

            public String getUser_rank_show_flg() {
                return user_rank_show_flg;
            }

            public void setUser_rank_show_flg(String user_rank_show_flg) {
                this.user_rank_show_flg = user_rank_show_flg;
            }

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

            public String getUser_avatar_frame() {
                return user_avatar_frame;
            }

            public void setUser_avatar_frame(String user_avatar_frame) {
                this.user_avatar_frame = user_avatar_frame;
            }

            public long getRank_score() {
                return rank_score;
            }

            public void setRank_score(long rank_score) {
                this.rank_score = rank_score;
            }
        }
    }
}
