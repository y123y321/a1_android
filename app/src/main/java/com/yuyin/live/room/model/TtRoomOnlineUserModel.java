package com.yuyin.live.room.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.text.TextUtils;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.List;

/**
 * 房间在线用户
 */

public class TtRoomOnlineUserModel extends BaseResponseModel{


    /**
     * d : {"room_owner_info":{"user_id":"13","user_number":"1311111","user_nickname":"绥化的阿施","user_avatar":"","user_avatar_frame":"0","user_birth":"","user_gender":"unset","user_rich_level":"1","user_charm_level":"1","user_on_room_flg":"Y"},"list":[{"user_id":"12","user_number":"1311131","user_nickname":"阿拉尔的小曹","user_avatar":"","user_avatar_frame":"0","user_birth":"","user_gender":"unset","user_rich_level":"1","user_charm_level":"1","room_admin_flg":"N","room_user_chat_forbidden_flg":"N"}]}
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
         * room_owner_info : {"user_id":"13","user_number":"1311111","user_nickname":"绥化的阿施","user_avatar":"","user_avatar_frame":"0","user_birth":"","user_gender":"unset","user_rich_level":"1","user_charm_level":"1","user_on_room_flg":"Y"}
         * list : [{"user_id":"12","user_number":"1311131","user_nickname":"阿拉尔的小曹","user_avatar":"","user_avatar_frame":"0","user_birth":"","user_gender":"unset","user_rich_level":"1","user_charm_level":"1","room_admin_flg":"N","room_user_chat_forbidden_flg":"N"}]
         */

        private OnlineUserBean room_owner_info;
        private int room_online_count;
        private int can_follow_user_count;
        private List<OnlineUserBean> list;
        private List<OnlineUserBean> super_admin_list;
        private LikeCpBean like_cp;

        public int getCan_follow_user_count() {
            return can_follow_user_count;
        }

        public void setCan_follow_user_count(int can_follow_user_count) {
            this.can_follow_user_count = can_follow_user_count;
        }

        public LikeCpBean getLike_cp() {
            return like_cp;
        }

        public void setLike_cp(LikeCpBean like_cp) {
            this.like_cp = like_cp;
        }

        public int getRoom_online_count() {
            return room_online_count;
        }

        public void setRoom_online_count(int room_online_count) {
            this.room_online_count = room_online_count;
        }

        public List<OnlineUserBean> getSuper_admin_list() {
            return super_admin_list;
        }

        public void setSuper_admin_list(List<OnlineUserBean> super_admin_list) {
            this.super_admin_list = super_admin_list;
        }

        public OnlineUserBean getRoom_owner_info() {
            return room_owner_info;
        }

        public void setRoom_owner_info(OnlineUserBean room_owner_info) {
            this.room_owner_info = room_owner_info;
        }

        public List<OnlineUserBean> getList() {
            return list;
        }

        public void setList(List<OnlineUserBean> list) {
            this.list = list;
        }


        public static class OnlineUserBean {
            /**
             * user_id : 12
             * user_number : 1311131
             * user_nickname : 阿拉尔的小曹
             * user_avatar :
             * user_avatar_frame : 0
             * user_birth :
             * user_gender : unset
             * user_rich_level : 1
             * user_charm_level : 1
             * room_admin_flg : N
             * room_user_chat_forbidden_flg : N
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

            private String room_black_flg;//是否拉黑
            private String user_role_flg;//允许值: 'normal(普通用户)', 'super_admin(超级管理员)', 'owner(房主)', 'admin(管理员)'
            private String room_user_chat_forbidden_flg;//是否被禁言允许值: 'Y', 'N'
            private String user_on_room_flg;//房主是否在房间允许值: 'Y', 'N'
            private String room_seat_number;//麦序位置 0为主持位
            private String room_seat_flg="N";//是否在麦上
            private boolean isCp = false;//是否是cp
            private String cp_flg;//后台返回是否是cp

            private long enter_room_duration;//进房时长，-1为自己不显示
            private int follow_flg;//关注标识，-1为自己不显示，0未关注，1已关注

            public long getEnter_room_duration() {
                return enter_room_duration;
            }

            public void setEnter_room_duration(long enter_room_duration) {
                this.enter_room_duration = enter_room_duration;
            }

            public int getFollow_flg() {
                return follow_flg;
            }

            public void setFollow_flg(int follow_flg) {
                this.follow_flg = follow_flg;
            }

            public String getCp_flg() {
                return cp_flg;
            }

            public void setCp_flg(String cp_flg) {
                this.cp_flg = cp_flg;
            }

            public boolean isCp() {
                if (TextUtils.isEmpty(cp_flg) || "N".equals(cp_flg)){
                    return false;
                }
                return true;
            }

            public String getUser_title_source() {
                return user_title_source;
            }

            public void setUser_title_source(String user_title_source) {
                this.user_title_source = user_title_source;
            }

            public String getUser_nobility_source() {
                return user_nobility_source;
            }

            public void setUser_nobility_source(String user_nobility_source) {
                this.user_nobility_source = user_nobility_source;
            }

            public String getRoom_seat_flg() {
                return room_seat_flg;
            }

            public void setRoom_seat_flg(String room_seat_flg) {
                this.room_seat_flg = room_seat_flg;
            }

            public String getUser_role_flg() {
                return user_role_flg;
            }

            public void setUser_role_flg(String user_role_flg) {
                this.user_role_flg = user_role_flg;
            }

            public String getRoom_black_flg() {
                return room_black_flg;
            }

            public void setRoom_black_flg(String room_black_flg) {
                this.room_black_flg = room_black_flg;
            }


            public String getRoom_seat_number() {
                return room_seat_number;
            }

            public void setRoom_seat_number(String room_seat_number) {
                this.room_seat_number = room_seat_number;
            }

            public String getUser_on_room_flg() {
                return user_on_room_flg;
            }

            public void setUser_on_room_flg(String user_on_room_flg) {
                this.user_on_room_flg = user_on_room_flg;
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



            public String getRoom_user_chat_forbidden_flg() {
                return room_user_chat_forbidden_flg;
            }

            public void setRoom_user_chat_forbidden_flg(String room_user_chat_forbidden_flg) {
                this.room_user_chat_forbidden_flg = room_user_chat_forbidden_flg;
            }
        }

        public static class LikeCpBean{
            /**
             * cp_user_id :
             * cp_user_name :
             * cp_user_avatar :
             * cp_user_rich_level :
             * cp_user_charm_level :
             */

            private String cp_user_id;
            private String cp_user_name;
            private String cp_user_avatar;
            private String cp_user_rich_level;
            private String cp_user_charm_level;

            public String getCp_user_id() {
                return cp_user_id;
            }

            public void setCp_user_id(String cp_user_id) {
                this.cp_user_id = cp_user_id;
            }

            public String getCp_user_name() {
                return cp_user_name;
            }

            public void setCp_user_name(String cp_user_name) {
                this.cp_user_name = cp_user_name;
            }

            public String getCp_user_avatar() {
                return cp_user_avatar;
            }

            public void setCp_user_avatar(String cp_user_avatar) {
                this.cp_user_avatar = cp_user_avatar;
            }

            public String getCp_user_rich_level() {
                return cp_user_rich_level;
            }

            public void setCp_user_rich_level(String cp_user_rich_level) {
                this.cp_user_rich_level = cp_user_rich_level;
            }

            public String getCp_user_charm_level() {
                return cp_user_charm_level;
            }

            public void setCp_user_charm_level(String cp_user_charm_level) {
                this.cp_user_charm_level = cp_user_charm_level;
            }



        }
    }
}
