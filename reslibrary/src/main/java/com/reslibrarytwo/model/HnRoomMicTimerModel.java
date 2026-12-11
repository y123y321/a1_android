package com.reslibrarytwo.model;

/**
 */

public class HnRoomMicTimerModel extends BaseResponseModel {

    /**
     * d : {"room_id":"4","seat_number":"2","count_down_second":"30","open_flg":"Y"}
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
         * seat_number : 2
         * count_down_second : 30
         * open_flg : Y
         */

        private String room_id;
        private String seat_number;
        private int count_down_second;
        private String open_flg;

        public String getRoom_id() {
            return room_id;
        }

        public void setRoom_id(String room_id) {
            this.room_id = room_id;
        }

        public String getSeat_number() {
            return seat_number;
        }

        public void setSeat_number(String seat_number) {
            this.seat_number = seat_number;
        }

        public int getCount_down_second() {
            return count_down_second;
        }

        public void setCount_down_second(int count_down_second) {
            this.count_down_second = count_down_second;
        }

        public String getOpen_flg() {
            return open_flg;
        }

        public void setOpen_flg(String open_flg) {
            this.open_flg = open_flg;
        }
    }
}
