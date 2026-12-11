package com.reslibrarytwo.model;

import java.io.Serializable;

/**
 */

public class HnSignAddModel extends BaseResponseModel {


    /**
     * d : {"score":7,"special_goods_flg":"Y","special_goods_category":"avatar_frame","special_goods_name":"花嫁（7天）","special_goods_image":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572835499402386.png"}
     * r : 75.839996337891ms
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }


    public static class DBean implements Serializable{
        /**
         * score : 7
         * special_goods_flg : Y
         * special_goods_category : avatar_frame
         * special_goods_name : 花嫁（7天）
         * special_goods_image : https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572835499402386.png
         */

        private long score;
        private String special_goods_flg;
        private String special_goods_category;
        private String special_goods_name;
        private String special_goods_image;
        private String user_score;

        public String getUser_score() {
            return user_score;
        }

        public void setUser_score(String user_score) {
            this.user_score = user_score;
        }

        public long getScore() {
            return score;
        }

        public void setScore(long score) {
            this.score = score;
        }

        public String getSpecial_goods_flg() {
            return special_goods_flg;
        }

        public void setSpecial_goods_flg(String special_goods_flg) {
            this.special_goods_flg = special_goods_flg;
        }

        public String getSpecial_goods_category() {
            return special_goods_category;
        }

        public void setSpecial_goods_category(String special_goods_category) {
            this.special_goods_category = special_goods_category;
        }

        public String getSpecial_goods_name() {
            return special_goods_name;
        }

        public void setSpecial_goods_name(String special_goods_name) {
            this.special_goods_name = special_goods_name;
        }

        public String getSpecial_goods_image() {
            return special_goods_image;
        }

        public void setSpecial_goods_image(String special_goods_image) {
            this.special_goods_image = special_goods_image;
        }
    }
}
