package com.reslibrarytwo.model;

/**
 */

public class HnRoomEarningsModel extends BaseResponseModel {

    /**
     * d : {"total_coin":1050374,"today_coin":50,"yesterday_coin":0,"last_week_coin":1028389}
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
         * total_coin : 1050374
         * today_coin : 50
         * yesterday_coin : 0
         * last_week_coin : 1028389
         */

        private long total_coin;
        private long today_coin;
        private long yesterday_coin;
        private long last_week_coin;

        public long getTotal_coin() {
            return total_coin;
        }

        public void setTotal_coin(long total_coin) {
            this.total_coin = total_coin;
        }

        public long getToday_coin() {
            return today_coin;
        }

        public void setToday_coin(long today_coin) {
            this.today_coin = today_coin;
        }

        public long getYesterday_coin() {
            return yesterday_coin;
        }

        public void setYesterday_coin(long yesterday_coin) {
            this.yesterday_coin = yesterday_coin;
        }

        public long getLast_week_coin() {
            return last_week_coin;
        }

        public void setLast_week_coin(long last_week_coin) {
            this.last_week_coin = last_week_coin;
        }
    }
}
