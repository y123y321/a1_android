package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.TtRoomWaitNumBean;

/**
 */

public class HnRoomExitModel extends BaseResponseModel {

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {

        private String is_notify;
        private String room_id;
        private String room_name;
        private String room_cover;


        public String getIs_notify() {
            return is_notify;
        }

        public void setIs_notify(String is_notify) {
            this.is_notify = is_notify;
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
    }
}
