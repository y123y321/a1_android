package com.yuyin.live.room.game.nugget.model;

import com.reslibrarytwo.model.BaseResponseModel;

public class HnNuggetSettingModel extends BaseResponseModel {

    /**
     * d : {"notice_gift_flg":"N"}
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
         * notice_gift_flg : N
         */

        private String notice_gift_flg;

        public String getNotice_gift_flg() {
            return notice_gift_flg;
        }

        public void setNotice_gift_flg(String notice_gift_flg) {
            this.notice_gift_flg = notice_gift_flg;
        }
    }
}
