package com.yuyin.live.room.game.nugget.model;

import com.reslibrarytwo.model.BaseResponseModel;

public class HnNuggetBuyModel extends BaseResponseModel {

    /**
     * d : {"user_coin":166944808,"shovel_number":9419}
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
         * user_coin : 166944808
         * shovel_number : 9419
         */

        private int user_coin;
        private int shovel_number;

        public int getUser_coin() {
            return user_coin;
        }

        public void setUser_coin(int user_coin) {
            this.user_coin = user_coin;
        }

        public int getShovel_number() {
            return shovel_number;
        }

        public void setShovel_number(int shovel_number) {
            this.shovel_number = shovel_number;
        }
    }
}
