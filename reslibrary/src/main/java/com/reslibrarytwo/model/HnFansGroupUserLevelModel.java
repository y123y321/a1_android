package com.reslibrarytwo.model;

public class HnFansGroupUserLevelModel extends BaseResponseModel {


    /**
     * d : {"level":0}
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
         * level : 0
         */

        private String level;

        public String getLevel() {
            return level;
        }

        public void setLevel(String level) {
            this.level = level;
        }
    }
}
