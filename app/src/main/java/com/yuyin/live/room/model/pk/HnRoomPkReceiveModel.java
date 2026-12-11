package com.yuyin.live.room.model.pk;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.List;

public class HnRoomPkReceiveModel extends BaseResponseModel {


    /**
     * d : {"list":[{"room_pk_invite_id":"5","room_id":"14","room_number":"22027416","room_name":"克拉玛依的铁甲蛹的房间","room_cover":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex1.png","room_pk_invite_create_time":"1609925874"}],"rule":"https://www.baidu.com"}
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
         * list : [{"room_pk_invite_id":"5","room_id":"14","room_number":"22027416","room_name":"克拉玛依的铁甲蛹的房间","room_cover":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex1.png","room_pk_invite_create_time":"1609925874"}]
         * rule : https://www.baidu.com
         */

        private String rule;
        private List<ListBean> list;

        public String getRule() {
            return rule;
        }

        public void setRule(String rule) {
            this.rule = rule;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * room_pk_invite_id : 5
             * room_id : 14
             * room_number : 22027416
             * room_name : 克拉玛依的铁甲蛹的房间
             * room_cover : https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex1.png
             * room_pk_invite_create_time : 1609925874
             */

            private String room_pk_invite_id;
            private String room_id;
            private String room_number;
            private String room_name;
            private String room_cover;
            private String room_pk_invite_create_time;

            public String getRoom_pk_invite_id() {
                return room_pk_invite_id;
            }

            public void setRoom_pk_invite_id(String room_pk_invite_id) {
                this.room_pk_invite_id = room_pk_invite_id;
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

            public String getRoom_pk_invite_create_time() {
                return room_pk_invite_create_time;
            }

            public void setRoom_pk_invite_create_time(String room_pk_invite_create_time) {
                this.room_pk_invite_create_time = room_pk_invite_create_time;
            }
        }
    }
}
