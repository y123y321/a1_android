package com.reslibrarytwo.model;

/**
 */

public class HnPublicMsgTopRankModel extends BaseResponseModel {


    /**
     * d : {"expected_rank":0,"top_msg_coin":1000}
     * r : 16.318082809448ms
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
         * expected_rank : 0
         * top_msg_coin : 1000
         */

        private int expected_rank;
        private int top_msg_coin;

        public int getExpected_rank() {
            return expected_rank;
        }

        public void setExpected_rank(int expected_rank) {
            this.expected_rank = expected_rank;
        }

        public int getTop_msg_coin() {
            return top_msg_coin;
        }

        public void setTop_msg_coin(int top_msg_coin) {
            this.top_msg_coin = top_msg_coin;
        }
    }
}
