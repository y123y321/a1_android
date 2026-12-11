package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import com.reslibrarytwo.bean.HnUserBubbleBean;

import java.io.Serializable;

public class HnMusicRoomUserMessageModel extends BaseResponseModel {


    /**
     * d : {"user_id":"397","lock_sound":"","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex2.png","user_nickname":"淮安的阿鲁","is_follow":"N"}
     * r : 23.252964019775ms
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }


    public static class DBean implements Serializable {
        /**
         * user_id : 397
         * lock_sound :
         * user_avatar : https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex2.png
         * user_nickname : 淮安的阿鲁
         * is_follow : N
         */

        private String user_id;
        private String user_number;
        private String user_nickname;
        private HnColorfulNicknameBean user_colorful_nickname;
        private String user_avatar;
        private String user_avatar_frame;
        private String user_birth;
        private String user_gender;
        private String user_rich_level;
        private String user_charm_level;
        private String user_nobility_source;
        private String user_title_source;
        private String user_follow_flg;
        private String lock_sound;
        private String is_follow;
        private String user_frame_source;
        private String user_show_new = "N";
        private HnUserBubbleBean user_bubble_info;

        private String total_number;
        private String get_number;
        private String success_rate;

        public String getTotal_number() {
            return total_number;
        }

        public void setTotal_number(String total_number) {
            this.total_number = total_number;
        }

        public String getGet_number() {
            return get_number;
        }

        public void setGet_number(String get_number) {
            this.get_number = get_number;
        }

        public String getSuccess_rate() {
            return success_rate;
        }

        public void setSuccess_rate(String success_rate) {
            this.success_rate = success_rate;
        }

        public HnUserBubbleBean getUser_bubble_info() {
            return user_bubble_info;
        }

        public void setUser_bubble_info(HnUserBubbleBean user_bubble_info) {
            this.user_bubble_info = user_bubble_info;
        }

        public String getUser_frame_source() {
            return user_frame_source;
        }

        public void setUser_frame_source(String user_frame_source) {
            this.user_frame_source = user_frame_source;
        }

        public String getUser_show_new() {
            return user_show_new;
        }

        public void setUser_show_new(String user_show_new) {
            this.user_show_new = user_show_new;
        }

        public String getUser_number() {
            return user_number;
        }

        public void setUser_number(String user_number) {
            this.user_number = user_number;
        }

        public String getUser_avatar_frame() {
            return user_avatar_frame;
        }

        public void setUser_avatar_frame(String user_avatar_frame) {
            this.user_avatar_frame = user_avatar_frame;
        }

        public String getUser_birth() {
            return user_birth;
        }

        public void setUser_birth(String user_birth) {
            this.user_birth = user_birth;
        }

        public String getUser_gender() {
            return user_gender;
        }

        public void setUser_gender(String user_gender) {
            this.user_gender = user_gender;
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

        public String getUser_nobility_source() {
            return user_nobility_source;
        }

        public void setUser_nobility_source(String user_nobility_source) {
            this.user_nobility_source = user_nobility_source;
        }

        public String getUser_title_source() {
            return user_title_source;
        }

        public void setUser_title_source(String user_title_source) {
            this.user_title_source = user_title_source;
        }

        public String getUser_follow_flg() {
            return user_follow_flg;
        }

        public void setUser_follow_flg(String user_follow_flg) {
            this.user_follow_flg = user_follow_flg;
        }

        public String getUser_id() {
            return user_id;
        }

        public void setUser_id(String user_id) {
            this.user_id = user_id;
        }

        public String getLock_sound() {
            return lock_sound;
        }

        public void setLock_sound(String lock_sound) {
            this.lock_sound = lock_sound;
        }

        public String getUser_avatar() {
            return user_avatar;
        }
        public boolean getUserShowNew() {
            if ("Y".equals(user_show_new))
                return true;
            return false;
        }
        public void setUser_avatar(String user_avatar) {
            this.user_avatar = user_avatar;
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

        public String getIs_follow() {
            return is_follow;
        }

        public void setIs_follow(String is_follow) {
            this.is_follow = is_follow;
        }
    }
}
