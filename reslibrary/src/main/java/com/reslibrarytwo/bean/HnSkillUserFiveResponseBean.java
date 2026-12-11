package com.reslibrarytwo.bean;

import com.reslibrarytwo.model.BaseResponseModel;

public class HnSkillUserFiveResponseBean extends BaseResponseModel {


    /**
     * d : {"five_response_flg":"Y"}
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
         * five_response_flg : Y
         */

        private String five_response_flg;

        public String getFive_response_flg() {
            return five_response_flg;
        }

        public void setFive_response_flg(String five_response_flg) {
            this.five_response_flg = five_response_flg;
        }
    }
}
