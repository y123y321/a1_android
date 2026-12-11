package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

/**
 */

public class HnRoomFriendModel   extends BaseResponseModel{

    /**
     * d : {"list":[{"user_id":"19","user_nickname":"澎湖快乐","user_avatar_frame":"1","user_frame_source":"https://lebolive-1255651273.image.myqcloud.com/image/2019/07/02/3471a97307.jpg","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/07/02/3471a97307.jpg","user_birth":"1984-05-15","user_gender":"male","user_rich_level":"31","user_charm_level":"51","user_show_new":"N","invite_count_down":0}]}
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
             * user_id : 19
             * user_nickname : 澎湖快乐
             * user_avatar_frame : 1
             * user_frame_source : https://lebolive-1255651273.image.myqcloud.com/image/2019/07/02/3471a97307.jpg
             * user_avatar : https://lebolive-1255651273.image.myqcloud.com/image/2019/07/02/3471a97307.jpg
             * user_birth : 1984-05-15
             * user_gender : male
             * user_rich_level : 31
             * user_charm_level : 51
             * user_show_new : N
             * invite_count_down : 0
             */

            private String user_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar_frame;
            private String user_frame_source;
            private String user_avatar;
            private String user_birth;
            private String user_gender;
            private String user_rich_level;
            private String user_charm_level;
            private String user_show_new;
            private int invite_count_down;
            private String invite_flg;

            public String getInvite_flg() {
                return invite_flg;
            }

            public void setInvite_flg(String invite_flg) {
                this.invite_flg = invite_flg;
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

            public String getUser_avatar_frame() {
                return user_avatar_frame;
            }

            public void setUser_avatar_frame(String user_avatar_frame) {
                this.user_avatar_frame = user_avatar_frame;
            }

            public String getUser_frame_source() {
                return user_frame_source;
            }

            public void setUser_frame_source(String user_frame_source) {
                this.user_frame_source = user_frame_source;
            }

            public String getUser_avatar() {
                return user_avatar;
            }

            public void setUser_avatar(String user_avatar) {
                this.user_avatar = user_avatar;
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

            public String getUser_show_new() {
                return user_show_new;
            }

            public void setUser_show_new(String user_show_new) {
                this.user_show_new = user_show_new;
            }

            public int getInvite_count_down() {
                return invite_count_down;
            }

            public void setInvite_count_down(int invite_count_down) {
                this.invite_count_down = invite_count_down;
            }
        }
    }
}
