package com.yuyin.live.room.game.turntable.model;

import com.reslibrarytwo.model.BaseResponseModel;

public class HnTurntableSettingModel extends BaseResponseModel {


    /**
     * d : {"status":"N"}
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
         * status : N
         */

        private String status;

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }
    }
}
