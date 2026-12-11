package com.reslibrarytwo.model;

/**
 */

public class HnRoomBlindEnterFriendSelectModel extends BaseResponseModel {


    /**
     * d : {"room_id":"4","room_step":"1"}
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
         * room_id : 4
         * room_step : 1
         */

        private String room_id;
        private String room_step;

        public String getRoom_id() {
            return room_id;
        }

        public void setRoom_id(String room_id) {
            this.room_id = room_id;
        }

        public String getRoom_step() {
            return room_step;
        }

        public void setRoom_step(String room_step) {
            this.room_step = room_step;
        }
    }
}
