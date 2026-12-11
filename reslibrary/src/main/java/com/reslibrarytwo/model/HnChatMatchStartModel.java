package com.reslibrarytwo.model;

public class HnChatMatchStartModel extends BaseResponseModel {


    /**
     * d : {"min_wait_seconds":3,"max_wait_seconds":10}
     * r : 1014.7190093994ms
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
         * min_wait_seconds : 3
         * max_wait_seconds : 10
         */

        private int min_wait_seconds;
        private int max_wait_seconds;

        public int getMin_wait_seconds() {
            return min_wait_seconds;
        }

        public void setMin_wait_seconds(int min_wait_seconds) {
            this.min_wait_seconds = min_wait_seconds;
        }

        public int getMax_wait_seconds() {
            return max_wait_seconds;
        }

        public void setMax_wait_seconds(int max_wait_seconds) {
            this.max_wait_seconds = max_wait_seconds;
        }
    }
}
