package com.reslibrarytwo.model;

import java.util.List;

public class HnTreasureModel extends BaseResponseModel{


    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private List<HnGiftListModel.DBean.GiftBean.ItemsBean> gift;
        private String time;
        private String user_coin;
        private String user_score;

        public List<HnGiftListModel.DBean.GiftBean.ItemsBean> getGift() {
            return gift;
        }

        public void setGift(List<HnGiftListModel.DBean.GiftBean.ItemsBean> gift) {
            this.gift = gift;
        }

        public String getTime() {
            return time;
        }

        public void setTime(String time) {
            this.time = time;
        }

        public String getUser_coin() {
            return user_coin;
        }

        public void setUser_coin(String user_coin) {
            this.user_coin = user_coin;
        }

        public String getUser_score() {
            return user_score;
        }

        public void setUser_score(String user_score) {
            this.user_score = user_score;
        }
    }
}
