package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

public class HnRoomTopRecomModel extends BaseResponseModel {


    /**
     * d : {"list":[{"room_id":"56","room_number":11,"room_category":"normal","room_host_user_id":"0","user_avatar":null,"user_nickname":null}]}
     * r : 2339.6759033203ms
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
            public ListBean(String room_id) {
                this.room_id = room_id;
            }
            public ListBean() {
            }
            /**
             * room_id : 56
             * room_number : 11
             * room_category : normal
             * room_host_user_id : 0
             * user_avatar : null
             * user_nickname : null
             */

            private String room_id;
            private int room_number;
            private String room_category;
            private String room_host_user_id;
            private String room_cover;
            private String room_name;
            private String user_avatar;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;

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

            public String getRoom_id() {
                return room_id;
            }

            public void setRoom_id(String room_id) {
                this.room_id = room_id;
            }

            public int getRoom_number() {
                return room_number;
            }

            public void setRoom_number(int room_number) {
                this.room_number = room_number;
            }

            public String getRoom_category() {
                return room_category;
            }

            public void setRoom_category(String room_category) {
                this.room_category = room_category;
            }

            public String getRoom_host_user_id() {
                return room_host_user_id;
            }

            public void setRoom_host_user_id(String room_host_user_id) {
                this.room_host_user_id = room_host_user_id;
            }

            public String getUser_avatar() {
                return user_avatar;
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
        }
    }
}
