package com.reslibrarytwo.model;

public class HnAliResultModel extends BaseResponseModel {


    /**
     * d : {"check_flg":"Y"}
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
         * check_flg : Y
         */

        private String check_flg;

        public String getCheck_flg() {
            return check_flg;
        }

        public void setCheck_flg(String check_flg) {
            this.check_flg = check_flg;
        }
    }
}
