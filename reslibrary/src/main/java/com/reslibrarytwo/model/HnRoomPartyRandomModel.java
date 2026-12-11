package com.reslibrarytwo.model;

import java.util.List;

public class HnRoomPartyRandomModel extends BaseResponseModel {


    /**
     * d : {"list":[{"room_id":"98","room_name":"珍珠奶茶88发顺丰安抚暗示法萨芬安抚安抚","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20210408/1617864694231105.jpg","room_party_category_id":"3","room_seat_list":["https://tiantong-1259630769.image.myqcloud.com/image/2021/04/28/1619602875152.png","https://tiantong-1259630769.image.myqcloud.com/static/avatar/against.png","https://tiantong-1259630769.image.myqcloud.com/static/avatar/against.png"],"party_tag_bg":"https://tiantong-1259630769.image.myqcloud.com/image/20210707/1625653960494718.png"}]}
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
             * room_id : 98
             * room_name : 珍珠奶茶88发顺丰安抚暗示法萨芬安抚安抚
             * room_cover : https://tiantong-1259630769.image.myqcloud.com/image/20210408/1617864694231105.jpg
             * room_party_category_id : 3
             * room_seat_list : ["https://tiantong-1259630769.image.myqcloud.com/image/2021/04/28/1619602875152.png","https://tiantong-1259630769.image.myqcloud.com/static/avatar/against.png","https://tiantong-1259630769.image.myqcloud.com/static/avatar/against.png"]
             * party_tag_bg : https://tiantong-1259630769.image.myqcloud.com/image/20210707/1625653960494718.png
             */

            private String room_id;
            private String room_name;
            private String room_cover;
            private String room_party_category_id;
            private String party_tag_bg;
            private String room_auth_flg;
            private String room_cover_gif;
            private List<String> room_seat_list;

            public String getRoom_cover_gif() {
                return room_cover_gif;
            }

            public void setRoom_cover_gif(String room_cover_gif) {
                this.room_cover_gif = room_cover_gif;
            }

            public String getRoom_auth_flg() {
                return room_auth_flg;
            }

            public void setRoom_auth_flg(String room_auth_flg) {
                this.room_auth_flg = room_auth_flg;
            }

            public String getRoom_id() {
                return room_id;
            }

            public void setRoom_id(String room_id) {
                this.room_id = room_id;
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

            public String getRoom_party_category_id() {
                return room_party_category_id;
            }

            public void setRoom_party_category_id(String room_party_category_id) {
                this.room_party_category_id = room_party_category_id;
            }

            public String getParty_tag_bg() {
                return party_tag_bg;
            }

            public void setParty_tag_bg(String party_tag_bg) {
                this.party_tag_bg = party_tag_bg;
            }

            public List<String> getRoom_seat_list() {
                return room_seat_list;
            }

            public void setRoom_seat_list(List<String> room_seat_list) {
                this.room_seat_list = room_seat_list;
            }
        }
    }
}
