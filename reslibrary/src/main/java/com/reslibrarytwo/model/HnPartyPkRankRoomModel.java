package com.reslibrarytwo.model;

import java.util.List;

public class HnPartyPkRankRoomModel extends BaseResponseModel {


    /**
     * d : {"list":[{"room_id":"109","room_name":"丽水的鱼蛋粉的房间","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20210301/1614574720704336.jpeg","total_room_pk_value":"6660","accept_room_id":"108","accept_room_name":"六盘水的正明斋糕点的房间","accept_room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20201120/1605860906126269.png","accept_total_room_pk_value":"43956"}]}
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
        private String rule_url;

        public String getRule_url() {
            return rule_url;
        }

        public void setRule_url(String rule_url) {
            this.rule_url = rule_url;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * room_id : 109
             * room_name : 丽水的鱼蛋粉的房间
             * room_cover : https://tiantong-1259630769.image.myqcloud.com/image/20210301/1614574720704336.jpeg
             * total_room_pk_value : 6660
             * accept_room_id : 108
             * accept_room_name : 六盘水的正明斋糕点的房间
             * accept_room_cover : https://tiantong-1259630769.image.myqcloud.com/image/20201120/1605860906126269.png
             * accept_total_room_pk_value : 43956
             */

            private String room_id;
            private String room_name;
            private String room_cover;
            private String total_room_pk_value;
            private String accept_room_id;
            private String accept_room_name;
            private String accept_room_cover;
            private String accept_total_room_pk_value;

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

            public String getTotal_room_pk_value() {
                return total_room_pk_value;
            }

            public void setTotal_room_pk_value(String total_room_pk_value) {
                this.total_room_pk_value = total_room_pk_value;
            }

            public String getAccept_room_id() {
                return accept_room_id;
            }

            public void setAccept_room_id(String accept_room_id) {
                this.accept_room_id = accept_room_id;
            }

            public String getAccept_room_name() {
                return accept_room_name;
            }

            public void setAccept_room_name(String accept_room_name) {
                this.accept_room_name = accept_room_name;
            }

            public String getAccept_room_cover() {
                return accept_room_cover;
            }

            public void setAccept_room_cover(String accept_room_cover) {
                this.accept_room_cover = accept_room_cover;
            }

            public String getAccept_total_room_pk_value() {
                return accept_total_room_pk_value;
            }

            public void setAccept_total_room_pk_value(String accept_total_room_pk_value) {
                this.accept_total_room_pk_value = accept_total_room_pk_value;
            }
        }
    }
}
