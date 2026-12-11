package com.reslibrarytwo.model;

public class HnFansGroupStateModel extends BaseResponseModel {


    /**
     * d : {"flg":"Y"}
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
         * flg : Y
         */

        private String flg;

        public String getFlg() {
            return flg;
        }

        public void setFlg(String flg) {
            this.flg = flg;
        }
    }
}
