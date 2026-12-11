package com.yuyin.live.room.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.text.TextUtils;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.List;

public class HnRoomOnlineUserModel extends BaseResponseModel {


    /**
     * d : {"list":[{"user_id":"1174","user_number":"66766193","user_nickname":"游走的咸鱼","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/11/24/1637724377270.png","user_avatar_frame":"169","user_birth":"1999-10-26","user_gender":"male","user_rich_level":"48","user_charm_level":"18","user_group_flg":"N","user_nobility_level":"4","user_nobility_flg":"Y","user_title_id":"0","user_room_id":"0","user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20211101/1635740348390604.png","user_title_source":"","user_role_flg":"normal","room_user_chat_forbidden_flg":"N","room_seat_flg":"N","enter_room_duration":0,"follow_flg":0,"cp_flg":"N"}],"room_online_count":"","room_robot_count":""}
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
         * list : [{"user_id":"1174","user_number":"66766193","user_nickname":"游走的咸鱼","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/11/24/1637724377270.png","user_avatar_frame":"169","user_birth":"1999-10-26","user_gender":"male","user_rich_level":"48","user_charm_level":"18","user_group_flg":"N","user_nobility_level":"4","user_nobility_flg":"Y","user_title_id":"0","user_room_id":"0","user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20211101/1635740348390604.png","user_title_source":"","user_role_flg":"normal","room_user_chat_forbidden_flg":"N","room_seat_flg":"N","enter_room_duration":0,"follow_flg":0,"cp_flg":"N"}]
         * room_online_count :
         * room_robot_count :
         */

        private String room_online_count;
        private String room_robot_count;
        private List<ListBean> list;

        public String getRoom_online_count() {
            return room_online_count;
        }

        public void setRoom_online_count(String room_online_count) {
            this.room_online_count = room_online_count;
        }

        public String getRoom_robot_count() {
            return room_robot_count;
        }

        public void setRoom_robot_count(String room_robot_count) {
            this.room_robot_count = room_robot_count;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * user_id : 1174
             * user_number : 66766193
             * user_nickname : 游走的咸鱼
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/2021/11/24/1637724377270.png
             * user_avatar_frame : 169
             * user_birth : 1999-10-26
             * user_gender : male
             * user_rich_level : 48
             * user_charm_level : 18
             * user_group_flg : N
             * user_nobility_level : 4
             * user_nobility_flg : Y
             * user_title_id : 0
             * user_room_id : 0
             * user_nobility_source : https://tiantong-1259630769.image.myqcloud.com/image/20211101/1635740348390604.png
             * user_title_source :
             * user_role_flg : normal
             * room_user_chat_forbidden_flg : N
             * room_seat_flg : N
             * enter_room_duration : 0
             * follow_flg : 0
             * cp_flg : N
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
            private String user_group_flg;
            private String user_nobility_level;
            private String user_nobility_flg;
            private String user_title_id;
            private String user_room_id;
            private String user_nobility_source;
            private String user_title_source;
            private String user_role_flg;
            private String room_user_chat_forbidden_flg;
            private String room_seat_flg;
            private int enter_room_duration;
            private int follow_flg;
            private String cp_flg;
            private String room_black_flg;//是否拉黑
            private String is_last_month_super_user;//是否拉黑
            private boolean isCp = false;//是否是cp

            private String sudGameProgress;


            public String getSudGameProgress() {
                return sudGameProgress;
            }

            public void setSudGameProgress(String sudGameProgress) {
                this.sudGameProgress = sudGameProgress;
            }

            public String getIs_last_month_super_user() {
                return is_last_month_super_user;
            }

            public void setIs_last_month_super_user(String is_last_month_super_user) {
                this.is_last_month_super_user = is_last_month_super_user;
            }

            public String getRoom_black_flg() {
                return room_black_flg;
            }

            public void setRoom_black_flg(String room_black_flg) {
                this.room_black_flg = room_black_flg;
            }

            public boolean isCp() {
                if (TextUtils.isEmpty(cp_flg) || "N".equals(cp_flg)) {
                    return false;
                }
                return true;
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

            public String getUser_group_flg() {
                return user_group_flg;
            }

            public void setUser_group_flg(String user_group_flg) {
                this.user_group_flg = user_group_flg;
            }

            public String getUser_nobility_level() {
                return user_nobility_level;
            }

            public void setUser_nobility_level(String user_nobility_level) {
                this.user_nobility_level = user_nobility_level;
            }

            public String getUser_nobility_flg() {
                return user_nobility_flg;
            }

            public void setUser_nobility_flg(String user_nobility_flg) {
                this.user_nobility_flg = user_nobility_flg;
            }

            public String getUser_title_id() {
                return user_title_id;
            }

            public void setUser_title_id(String user_title_id) {
                this.user_title_id = user_title_id;
            }

            public String getUser_room_id() {
                return user_room_id;
            }

            public void setUser_room_id(String user_room_id) {
                this.user_room_id = user_room_id;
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

            public String getUser_role_flg() {
                return user_role_flg;
            }

            public void setUser_role_flg(String user_role_flg) {
                this.user_role_flg = user_role_flg;
            }

            public String getRoom_user_chat_forbidden_flg() {
                return room_user_chat_forbidden_flg;
            }

            public void setRoom_user_chat_forbidden_flg(String room_user_chat_forbidden_flg) {
                this.room_user_chat_forbidden_flg = room_user_chat_forbidden_flg;
            }

            public String getRoom_seat_flg() {
                return room_seat_flg;
            }

            public void setRoom_seat_flg(String room_seat_flg) {
                this.room_seat_flg = room_seat_flg;
            }

            public int getEnter_room_duration() {
                return enter_room_duration;
            }

            public void setEnter_room_duration(int enter_room_duration) {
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
        }
    }
}
