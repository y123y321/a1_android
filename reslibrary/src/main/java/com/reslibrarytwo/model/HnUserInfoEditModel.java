package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

/**
 */

public class HnUserInfoEditModel extends BaseResponseModel {

    /**
     * d : {"user_nickname":"绥化的阿施","user_avatar":"","user_avatar_frame":"0","user_gender":"unset","user_intro":"","user_voice_intro":"","user_voice_intro_duration":"0","user_birth":"","user_constellation":"","user_profession":"","user_city":"","user_get_stranger_msg_flg":"Y","user_rank_show_flg":"Y","user_enter_room_show_flg":"Y"}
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
         * user_nickname : 绥化的阿施
         * user_avatar :
         * user_avatar_frame : 0
         * user_gender : unset
         * user_intro :
         * user_voice_intro :
         * user_voice_intro_duration : 0
         * user_birth :
         * user_constellation :
         * user_profession :
         * user_city :
         * user_get_stranger_msg_flg : Y
         * user_rank_show_flg : Y
         * user_enter_room_show_flg : Y
         */

        private String user_nickname;
        private HnColorfulNicknameBean user_colorful_nickname;
        private String user_avatar;
        private String user_avatar_frame;
        private String user_gender;
        private String user_intro;
        private String user_voice_intro;
        private String user_voice_intro_duration;
        private String user_birth;
        private String user_constellation;
        private String user_profession;
        private String user_city;
        private String user_get_stranger_msg_flg;
        private String user_rank_show_flg;
        private String user_enter_room_show_flg;
        private List<ImagesBean> images;

        public List<ImagesBean> getImages() {
            return images;
        }

        public void setImages(List<ImagesBean> images) {
            this.images = images;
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

        public String getUser_gender() {
            return user_gender;
        }

        public void setUser_gender(String user_gender) {
            this.user_gender = user_gender;
        }

        public String getUser_intro() {
            return user_intro;
        }

        public void setUser_intro(String user_intro) {
            this.user_intro = user_intro;
        }

        public String getUser_voice_intro() {
            return user_voice_intro;
        }

        public void setUser_voice_intro(String user_voice_intro) {
            this.user_voice_intro = user_voice_intro;
        }

        public String getUser_voice_intro_duration() {
            return user_voice_intro_duration;
        }

        public void setUser_voice_intro_duration(String user_voice_intro_duration) {
            this.user_voice_intro_duration = user_voice_intro_duration;
        }

        public String getUser_birth() {
            return user_birth;
        }

        public void setUser_birth(String user_birth) {
            this.user_birth = user_birth;
        }

        public String getUser_constellation() {
            return user_constellation;
        }

        public void setUser_constellation(String user_constellation) {
            this.user_constellation = user_constellation;
        }

        public String getUser_profession() {
            return user_profession;
        }

        public void setUser_profession(String user_profession) {
            this.user_profession = user_profession;
        }

        public String getUser_city() {
            return user_city;
        }

        public void setUser_city(String user_city) {
            this.user_city = user_city;
        }

        public String getUser_get_stranger_msg_flg() {
            return user_get_stranger_msg_flg;
        }

        public void setUser_get_stranger_msg_flg(String user_get_stranger_msg_flg) {
            this.user_get_stranger_msg_flg = user_get_stranger_msg_flg;
        }

        public String getUser_rank_show_flg() {
            return user_rank_show_flg;
        }

        public void setUser_rank_show_flg(String user_rank_show_flg) {
            this.user_rank_show_flg = user_rank_show_flg;
        }

        public String getUser_enter_room_show_flg() {
            return user_enter_room_show_flg;
        }

        public void setUser_enter_room_show_flg(String user_enter_room_show_flg) {
            this.user_enter_room_show_flg = user_enter_room_show_flg;
        }

        public static class ImagesBean{
            private String user_image_url;

            public String getUser_image_url() {
                return user_image_url;
            }

            public void setUser_image_url(String user_image_url) {
                this.user_image_url = user_image_url;
            }
        }
    }
}
