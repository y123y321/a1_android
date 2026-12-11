package com.yuyin.live.room.model;

import com.reslibrarytwo.bean.TtRoomWaitNumBean;
import com.reslibrarytwo.model.BaseResponseModel;

/**
 * 麦的操作
 */

public class HnSeatOperationModel extends BaseResponseModel {


    /**
     * d : {"live_model":"free","save_seat_number":"1"}
     * t : 1534911421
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
         * live_model : free
         * save_seat_number : 1
         */

        private String live_model;
        private String save_seat_number;
        private String seat_voice_flg;
        private TtRoomWaitNumBean new_wait_count;

        public TtRoomWaitNumBean getNew_wait_count() {
            if(new_wait_count==null)new_wait_count=new TtRoomWaitNumBean();
            return new_wait_count;
        }

        public void setNew_wait_count(TtRoomWaitNumBean new_wait_count) {
            this.new_wait_count = new_wait_count;
        }

        public String getSeat_voice_flg() {
            return seat_voice_flg;
        }

        public void setSeat_voice_flg(String seat_voice_flg) {
            this.seat_voice_flg = seat_voice_flg;
        }



        public String getLive_model() {
            return live_model;
        }

        public void setLive_model(String live_model) {
            this.live_model = live_model;
        }

        public String getSave_seat_number() {
            return save_seat_number;
        }

        public void setSave_seat_number(String save_seat_number) {
            this.save_seat_number = save_seat_number;
        }
    }
}
