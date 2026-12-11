package com.reslibrarytwo.model;

/**
 */

public class HnRoomHeartBeatModel extends BaseResponseModel {

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {

        private String heart_gift_flg;
        private String on_live_flg;
        private int heart_gift_duration;
        private String can_use_seat_count;//可以使用的麦位数量
        private int pk_step;
        private String fans_group_gift_flg;//粉丝团免费礼物，Y=可以领取，N=不可领取，""=不是粉丝团成员
        private String live_hot_rank;//热度排名
        private String room_id;

        public String getRoom_id() {
            return room_id;
        }

        public void setRoom_id(String room_id) {
            this.room_id = room_id;
        }

        public String getLive_hot_rank() {
            return live_hot_rank;
        }

        public void setLive_hot_rank(String live_hot_rank) {
            this.live_hot_rank = live_hot_rank;
        }

        public String getFans_group_gift_flg() {
            return fans_group_gift_flg;
        }

        public void setFans_group_gift_flg(String fans_group_gift_flg) {
            this.fans_group_gift_flg = fans_group_gift_flg;
        }

        public int getPk_step() {
            return pk_step;
        }

        public void setPk_step(int pk_step) {
            this.pk_step = pk_step;
        }

        public String getCan_use_seat_count() {
            return can_use_seat_count;
        }

        public void setCan_use_seat_count(String can_use_seat_count) {
            this.can_use_seat_count = can_use_seat_count;
        }

        public String getOn_live_flg() {
            return on_live_flg;
        }

        public void setOn_live_flg(String on_live_flg) {
            this.on_live_flg = on_live_flg;
        }

        public String getHeart_gift_flg() {
            return heart_gift_flg;
        }

        public void setHeart_gift_flg(String heart_gift_flg) {
            this.heart_gift_flg = heart_gift_flg;
        }

        public int getHeart_gift_duration() {
            return heart_gift_duration;
        }

        public void setHeart_gift_duration(int heart_gift_duration) {
            this.heart_gift_duration = heart_gift_duration;
        }
    }
}
