package com.reslibrarytwo.model;

import java.util.List;

public class HnSearchResultRoomModel extends BaseResponseModel {


    /**
     * d : {"list":[{"room_id":"109","room_number":"55555","room_user_id":"429","room_name":"丽水的鱼蛋粉的房间","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20210301/1614574720704336.jpeg","room_auth_flg":"N","room_open_flg":"N","category_bg":"https://tiantong-1259630769.image.myqcloud.com/image/20210707/1625653989484816.png"},{"room_id":"258","room_number":"22049510","room_user_id":"753","room_name":"丽水的阿苍的房间哦哦哦","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20210924/1632482213329719.jpg","room_auth_flg":"N","room_open_flg":"Y","category_bg":""},{"room_id":"319","room_number":"22040641","room_user_id":"858","room_name":"丽水的阿苍的房间","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20210527/1622097718142827.png","room_auth_flg":"N","room_open_flg":"Y","category_bg":""}]}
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
             * room_id : 109
             * room_number : 55555
             * room_user_id : 429
             * room_name : 丽水的鱼蛋粉的房间
             * room_cover : https://tiantong-1259630769.image.myqcloud.com/image/20210301/1614574720704336.jpeg
             * room_auth_flg : N
             * room_open_flg : N
             * category_bg : https://tiantong-1259630769.image.myqcloud.com/image/20210707/1625653989484816.png
             */

            private String room_id;
            private String room_number;
            private String room_user_id;
            private String room_name;
            private String room_cover;
            private String room_auth_flg;
            private String room_open_flg;
            private String category_bg;
            private String room_category;
            private String collectFlg;

            private String room_number_pretty_flg;


            public String getRoom_number_pretty_flg() {
                return room_number_pretty_flg;
            }

            public void setRoom_number_pretty_flg(String room_number_pretty_flg) {
                this.room_number_pretty_flg = room_number_pretty_flg;
            }

            public String getCollectFlg() {
                return collectFlg;
            }

            public void setCollectFlg(String collectFlg) {
                this.collectFlg = collectFlg;
            }

            public String getRoom_category() {
                return room_category;
            }

            public void setRoom_category(String room_category) {
                this.room_category = room_category;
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

            public String getRoom_user_id() {
                return room_user_id;
            }

            public void setRoom_user_id(String room_user_id) {
                this.room_user_id = room_user_id;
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

            public String getRoom_auth_flg() {
                return room_auth_flg;
            }

            public void setRoom_auth_flg(String room_auth_flg) {
                this.room_auth_flg = room_auth_flg;
            }

            public String getRoom_open_flg() {
                return room_open_flg;
            }

            public void setRoom_open_flg(String room_open_flg) {
                this.room_open_flg = room_open_flg;
            }

            public String getCategory_bg() {
                return category_bg;
            }

            public void setCategory_bg(String category_bg) {
                this.category_bg = category_bg;
            }
        }
    }
}
