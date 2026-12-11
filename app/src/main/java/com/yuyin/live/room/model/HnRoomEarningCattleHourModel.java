package com.yuyin.live.room.model;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.List;

public class HnRoomEarningCattleHourModel extends BaseResponseModel {


    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private String sum_cattle_coin;

        public String getSum_cattle_coin() {
            return sum_cattle_coin;
        }

        public void setSum_cattle_coin(String sum_cattle_coin) {
            this.sum_cattle_coin = sum_cattle_coin;
        }
    }
}
