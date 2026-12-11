package com.yuyin.live.room.model;

import com.reslibrarytwo.model.BaseResponseModel;

/**
 */

public class TtRoomMicOperateModel extends BaseResponseModel {

    /**
     * d : {"room_id":2,"seat_number":1,"open_flg":"Y"}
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
         * room_id : 2
         * seat_number : 1
         * open_flg : Y
         */

        private int room_id;
        private int seat_number;
        private String open_flg;

        public int getRoom_id() {
            return room_id;
        }

        public void setRoom_id(int room_id) {
            this.room_id = room_id;
        }

        public int getSeat_number() {
            return seat_number;
        }

        public void setSeat_number(int seat_number) {
            this.seat_number = seat_number;
        }

        public String getOpen_flg() {
            return open_flg;
        }

        public void setOpen_flg(String open_flg) {
            this.open_flg = open_flg;
        }
    }
}
