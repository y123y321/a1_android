package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import com.reslibrarytwo.bean.HnUserBubbleBean;

import java.util.List;

/**
 */

public class HnUserListModel extends BaseResponseModel {

    /**
     * d : {"list":[{"user_id":"16","user_number":"161111","user_nickname":"中山的老元","user_avatar":"","user_avatar_frame":"0","user_birth":"","user_gender":"unset","user_rich_level":"1","user_charm_level":"1","user_voice_intro":"","user_voice_intro_duration":"0","user_enter_room_id":"0","user_follow_flg":"Y"}]}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private List<ListBean> list;

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * user_id : 16
             * user_number : 161111
             * user_nickname : 中山的老元
             * user_avatar :
             * user_avatar_frame : 0
             * user_birth :
             * user_gender : unset
             * user_rich_level : 1
             * user_charm_level : 1
             * user_voice_intro :
             * user_voice_intro_duration : 0
             * user_enter_room_id : 0
             * user_follow_flg : Y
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
            private String user_intro;
            private String user_voice_intro;
            private String user_voice_intro_duration;
            private String user_enter_room_id;
            private String user_follow_flg;
            private String user_own_room_id;//用户自己的房间，0则没有
            private String user_online_flg;
            private String user_frame_source;
            private HnUserBubbleBean user_bubble_info;
            private String is_admin="N";
            private String is_black="N";

            public String getIs_admin() {
                return is_admin;
            }

            public void setIs_admin(String is_admin) {
                this.is_admin = is_admin;
            }

            public String getIs_black() {
                return is_black;
            }

            public void setIs_black(String is_black) {
                this.is_black = is_black;
            }

            public String getUser_nobility_source() {
                return user_nobility_source;
            }

            public void setUser_nobility_source(String user_nobility_source) {
                this.user_nobility_source = user_nobility_source;
            }

            public String getUser_online_flg() {
                return user_online_flg;
            }

            public void setUser_online_flg(String user_online_flg) {
                this.user_online_flg = user_online_flg;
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


            public String getUser_intro() {
                return user_intro;
            }

            public void setUser_intro(String user_intro) {
                this.user_intro = user_intro;
            }

            public String getUser_own_room_id() {
                return user_own_room_id;
            }

            public void setUser_own_room_id(String user_own_room_id) {
                this.user_own_room_id = user_own_room_id;
            }

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getUser_number() {
                return user_number;
            }

            public void setUser_number(String user_number) {
                this.user_number = user_number;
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

            public String getUser_enter_room_id() {
                return user_enter_room_id;
            }

            public void setUser_enter_room_id(String user_enter_room_id) {
                this.user_enter_room_id = user_enter_room_id;
            }

            public String getUser_follow_flg() {
                return user_follow_flg;
            }

            public void setUser_follow_flg(String user_follow_flg) {
                this.user_follow_flg = user_follow_flg;
            }
        }
    }
}
