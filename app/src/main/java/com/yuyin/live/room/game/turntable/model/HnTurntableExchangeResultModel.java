package com.yuyin.live.room.game.turntable.model;

import android.text.TextUtils;

import com.reslibrarytwo.model.BaseResponseModel;

public class HnTurntableExchangeResultModel extends BaseResponseModel {


    /**
     * d : {"user_gift_patch":"6","user_ornament_patch":"1"}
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
         * user_gift_patch : 6
         * user_ornament_patch : 1
         */

        private String user_gift_patch;
        private String user_ornament_patch;

        public String getUser_gift_patch() {
            if (TextUtils.isEmpty(user_gift_patch)){
                user_gift_patch = "0";
            }
            return user_gift_patch;
        }

        public void setUser_gift_patch(String user_gift_patch) {
            this.user_gift_patch = user_gift_patch;
        }

        public String getUser_ornament_patch() {
            if (TextUtils.isEmpty(user_ornament_patch)){
                user_ornament_patch = "0";
            }
            return user_ornament_patch;
        }

        public void setUser_ornament_patch(String user_ornament_patch) {
            this.user_ornament_patch = user_ornament_patch;
        }
    }
}
