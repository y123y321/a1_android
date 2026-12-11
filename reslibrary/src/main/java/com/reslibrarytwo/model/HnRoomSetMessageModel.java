package com.reslibrarytwo.model;

import java.util.List;

/**
 */

public class HnRoomSetMessageModel extends BaseResponseModel {

    /**
     * d : {"room_id":"","room_number":"","room_name":"绥化的阿施的房间","room_cover":"","room_background":"1","room_auth_flg":"N","room_live_model":"auth","room_open_flg":"Y","room_category":"normal"}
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
         * room_id :
         * room_number :
         * room_name : 绥化的阿施的房间
         * room_cover :
         * room_background : 1
         * room_auth_flg : N
         * room_live_model : auth
         * room_open_flg : Y
         * room_category : normal
         */

        private String room_id;
        private String room_number;
        private String room_name;
        private String room_cover;
        private int room_background;
        private String room_auth_flg;
        private String room_live_model;
        private String room_open_flg;
        private String room_category;
        private String room_heart_stat_open_flg;
        private String owner_role_flg;//自己在房间角色 允许值: 'super_admin(超级管理员)', 'owner(房主)', 'admin(管理员)'\

        private String room_cover_check_status;// 状态  Y通过  C审核中， N 拒绝
        private String room_cover_check_image;//  审核的图片 状态为 C 和N  取 room_cover_check_image 并且显示相应的状态
        private String room_offline_mode_flg;//离线模式：0=关，1=开

        private String show_room_password;// 状态  Y开  N 关

        private List<RoomBackgroundListBean> room_background_list;

        public List<RoomBackgroundListBean> getRoom_background_list() {
            return room_background_list;
        }

        public String getShow_room_password() {
            return show_room_password;
        }

        public void setShow_room_password(String show_room_password) {
            this.show_room_password = show_room_password;
        }

        public void setRoom_background_list(List<RoomBackgroundListBean> room_background_list) {
            this.room_background_list = room_background_list;
        }

        public String getRoom_offline_mode_flg() {
            return room_offline_mode_flg;
        }

        public void setRoom_offline_mode_flg(String room_offline_mode_flg) {
            this.room_offline_mode_flg = room_offline_mode_flg;
        }

        public String getRoom_cover_check_status() {
            return room_cover_check_status;
        }

        public void setRoom_cover_check_status(String room_cover_check_status) {
            this.room_cover_check_status = room_cover_check_status;
        }

        public String getRoom_cover_check_image() {
            return room_cover_check_image;
        }

        public void setRoom_cover_check_image(String room_cover_check_image) {
            this.room_cover_check_image = room_cover_check_image;
        }

        public String getRoom_heart_stat_open_flg() {
            return room_heart_stat_open_flg;
        }

        public void setRoom_heart_stat_open_flg(String room_heart_stat_open_flg) {
            this.room_heart_stat_open_flg = room_heart_stat_open_flg;
        }

        public String getOwner_role_flg() {
            return owner_role_flg;
        }

        public void setOwner_role_flg(String owner_role_flg) {
            this.owner_role_flg = owner_role_flg;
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

        public String getRoom_name() {
            return room_name;
        }

        public void setRoom_name(String room_name) {
            this.room_name = room_name;
        }

        public String getRoom_cover() {
            return room_cover;
        }

        public void setRoom_cover(String room_cover) {
            this.room_cover = room_cover;
        }

        public int getRoom_background() {
            return room_background;
        }

        public void setRoom_background(int room_background) {
            this.room_background = room_background;
        }

        public String getRoom_auth_flg() {
            return room_auth_flg;
        }

        public void setRoom_auth_flg(String room_auth_flg) {
            this.room_auth_flg = room_auth_flg;
        }

        public String getRoom_live_model() {
            return room_live_model;
        }

        public void setRoom_live_model(String room_live_model) {
            this.room_live_model = room_live_model;
        }

        public String getRoom_open_flg() {
            return room_open_flg;
        }

        public void setRoom_open_flg(String room_open_flg) {
            this.room_open_flg = room_open_flg;
        }

        public String getRoom_category() {
            return room_category;
        }

        public void setRoom_category(String room_category) {
            this.room_category = room_category;
        }

        public static class RoomBackgroundListBean{
            private String room_background_id;
            private String room_background_url;
            private String room_background_source;
            private String selected;
            private String room_background_name;
            private String room_categorys;
            public RoomBackgroundListBean() {
            }

            public RoomBackgroundListBean(String room_background_id) {
                this.room_background_id = room_background_id;
            }

            public String getRoom_categorys() {
                return room_categorys;
            }

            public void setRoom_categorys(String room_categorys) {
                this.room_categorys = room_categorys;
            }

            public String getRoom_background_name() {
                return room_background_name;
            }

            public void setRoom_background_name(String room_background_name) {
                this.room_background_name = room_background_name;
            }

            public String getRoom_background_id() {
                return room_background_id;
            }

            public void setRoom_background_id(String room_background_id) {
                this.room_background_id = room_background_id;
            }

            public String getRoom_background_url() {
                return room_background_url;
            }

            public void setRoom_background_url(String room_background_url) {
                this.room_background_url = room_background_url;
            }

            public String getRoom_background_source() {
                return room_background_source;
            }

            public void setRoom_background_source(String room_background_source) {
                this.room_background_source = room_background_source;
            }

            public String getSelected() {
                return selected;
            }

            public void setSelected(String selected) {
                this.selected = selected;
            }
        }
    }
}
