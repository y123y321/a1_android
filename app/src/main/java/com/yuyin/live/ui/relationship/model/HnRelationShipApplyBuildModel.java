package com.yuyin.live.ui.relationship.model;

import com.reslibrarytwo.model.BaseResponseModel;

public class HnRelationShipApplyBuildModel extends BaseResponseModel {


    /**
     * d : {"user_coin":"123"}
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
         * user_coin : 123
         */

        private String user_coin;

        public String getUser_coin() {
            return user_coin;
        }

        public void setUser_coin(String user_coin) {
            this.user_coin = user_coin;
        }
    }
}
