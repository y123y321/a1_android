package com.yuyin.live.live.bean;

import com.reslibrarytwo.model.BaseResponseModel;

public class HnLiveRoomStartModel extends BaseResponseModel {


    /**
     * d : {"room_id":"1"}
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
         * room_id : 1
         */

        private String room_id;

        public String getRoom_id() {
            return room_id;
        }

        public void setRoom_id(String room_id) {
            this.room_id = room_id;
        }
    }
}
