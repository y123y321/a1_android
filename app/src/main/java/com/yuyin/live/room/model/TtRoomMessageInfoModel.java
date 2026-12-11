package com.yuyin.live.room.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.List;

/**
 * 房间信息
 */

public class TtRoomMessageInfoModel extends BaseResponseModel {


    /**
     * d : {"room":{"room_id":"1","room_number":"22011581","room_cover":"https://cskj-1257854899.image.myqcloud.com/image/2019/05/01/1556685174488.png","room_name":"我的小房间","room_background":"2","room_online_count":"2","room_total_coin":"0","room_total_collect":"0","owner_flg":"Y","admin_flg":"N"},"owner":{"user_id":"13","user_nickname":"啦啦啦","user_avatar":"","user_avatar_frame":"0"},"admin_list":[{"user_id":"12","user_nickname":"阿拉尔的小曹","user_avatar":"","user_avatar_frame":"0"},{"user_id":"13","user_nickname":"啦啦啦","user_avatar":"","user_avatar_frame":"0"}],"black_list":[{"user_id":"17","user_nickname":"呼伦贝尔的小卞","user_avatar":"","user_avatar_frame":"0"},{"user_id":"18","user_nickname":"咸宁的碰碰香","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/05/21/1558404577974.png","user_avatar_frame":"0"}]}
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
         * room : {"room_id":"1","room_number":"22011581","room_cover":"https://cskj-1257854899.image.myqcloud.com/image/2019/05/01/1556685174488.png","room_name":"我的小房间","room_background":"2","room_online_count":"2","room_total_coin":"0","room_total_collect":"0","owner_flg":"Y","admin_flg":"N"}
         * owner : {"user_id":"13","user_nickname":"啦啦啦","user_avatar":"","user_avatar_frame":"0"}
         * admin_list : [{"user_id":"12","user_nickname":"阿拉尔的小曹","user_avatar":"","user_avatar_frame":"0"},{"user_id":"13","user_nickname":"啦啦啦","user_avatar":"","user_avatar_frame":"0"}]
         * black_list : [{"user_id":"17","user_nickname":"呼伦贝尔的小卞","user_avatar":"","user_avatar_frame":"0"},{"user_id":"18","user_nickname":"咸宁的碰碰香","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/05/21/1558404577974.png","user_avatar_frame":"0"}]
         */

        private RoomBean room;
        private OwnerBean owner;
        private List<AdminListBean> admin_list;
        private List<AdminListBean> black_list;

        public RoomBean getRoom() {
            return room;
        }

        public void setRoom(RoomBean room) {
            this.room = room;
        }

        public OwnerBean getOwner() {
            return owner;
        }

        public void setOwner(OwnerBean owner) {
            this.owner = owner;
        }

        public List<AdminListBean> getAdmin_list() {
            return admin_list;
        }

        public void setAdmin_list(List<AdminListBean> admin_list) {
            this.admin_list = admin_list;
        }

        public List<AdminListBean> getBlack_list() {
            return black_list;
        }

        public void setBlack_list(List<AdminListBean> black_list) {
            this.black_list = black_list;
        }

        public static class RoomBean {
            /**
             * room_id : 1
             * room_number : 22011581
             * room_cover : https://cskj-1257854899.image.myqcloud.com/image/2019/05/01/1556685174488.png
             * room_name : 我的小房间
             * room_background : 2
             * room_online_count : 2
             * room_total_coin : 0
             * room_total_collect : 0
             * owner_flg : Y
             * admin_flg : N
             */

            private String room_id;
            private String room_number;
            private String room_cover;
            private String room_name;
            private int room_background;
            private String room_category;
            private String room_online_count;
            private String room_total_coin;
            private String room_total_collect;
            private String owner_role_flg;//允许值: 'normal(普通用户)', 'super_admin(超级管理员)', 'owner(房主)', 'admin(管理员)'
            private String host_flg;
            private String room_sign_flg;//是否签约

            public String getRoom_sign_flg() {
                return room_sign_flg;
            }

            public void setRoom_sign_flg(String room_sign_flg) {
                this.room_sign_flg = room_sign_flg;
            }

            public String getRoom_category() {
                return room_category;
            }

            public void setRoom_category(String room_category) {
                this.room_category = room_category;
            }

            public String getHost_flg() {
                return host_flg;
            }

            public void setHost_flg(String host_flg) {
                this.host_flg = host_flg;
            }

            public String getRoom_id() {
                return room_id;
            }

            public void setRoom_id(String room_id) {
                this.room_id = room_id;
            }

            public String getRoom_number() {
                return room_number;
            }

            public void setRoom_number(String room_number) {
                this.room_number = room_number;
            }

            public String getRoom_cover() {
                return room_cover;
            }

            public void setRoom_cover(String room_cover) {
                this.room_cover = room_cover;
            }

            public String getRoom_name() {
                return room_name;
            }

            public void setRoom_name(String room_name) {
                this.room_name = room_name;
            }

            public int getRoom_background() {
                return room_background;
            }

            public void setRoom_background(int room_background) {
                this.room_background = room_background;
            }

            public String getRoom_online_count() {
                return room_online_count;
            }

            public void setRoom_online_count(String room_online_count) {
                this.room_online_count = room_online_count;
            }

            public String getRoom_total_coin() {
                return room_total_coin;
            }

            public void setRoom_total_coin(String room_total_coin) {
                this.room_total_coin = room_total_coin;
            }

            public String getRoom_total_collect() {
                return room_total_collect;
            }

            public void setRoom_total_collect(String room_total_collect) {
                this.room_total_collect = room_total_collect;
            }

            public String getOwner_role_flg() {
                return owner_role_flg;
            }

            public void setOwner_role_flg(String owner_role_flg) {
                this.owner_role_flg = owner_role_flg;
            }
        }

        public static class OwnerBean {
            /**
             * user_id : 13
             * user_nickname : 啦啦啦
             * user_avatar :
             * user_avatar_frame : 0
             */

            private String user_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_avatar_frame;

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
        }

        public static class AdminListBean {
            public AdminListBean() {

            }
            public AdminListBean(String user_id) {
                this.user_id = user_id;
            }

            /**
             * user_id : 12
             * user_nickname : 阿拉尔的小曹
             * user_avatar :
             * user_avatar_frame : 0
             */

            private String user_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_avatar_frame;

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
        }


    }
}
