package com.yuyin.live.room.game.turntable.model;

import android.text.TextUtils;

import com.reslibrarytwo.model.BaseResponseModel;

public class HnTurntableBuyResultModel extends BaseResponseModel {

    /**
     * d : {"user_coin":162088796,"turntable_coupon_number":500}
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
         * user_coin : 162088796
         * turntable_coupon_number : 500
         */

        private String user_coin;
        private String turntable_coupon_number;

        public String getUser_coin() {
            if (TextUtils.isEmpty(user_coin)){
                user_coin = "0";
            }
            return user_coin;
        }

        public void setUser_coin(String user_coin) {
            this.user_coin = user_coin;
        }

        public String getTurntable_coupon_number() {
            if (TextUtils.isEmpty(turntable_coupon_number)){
                turntable_coupon_number = "0";
            }
            return turntable_coupon_number;
        }

        public void setTurntable_coupon_number(String turntable_coupon_number) {
            this.turntable_coupon_number = turntable_coupon_number;
        }
    }
}
