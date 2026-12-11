package com.reslibrarytwo.model;

import java.util.List;

public class HnGiftScrawlModel extends BaseResponseModel {

    /**
     * d : {"list":[{"gift_id":"308","gift_name":"炸弹","gift_detail":"0","gift_coin":"2","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20200430/1588228591533627.png","gift_source":"https://tiantong-1259630769.image.myqcloud.com/file/20200430/1588228597111693.svga","gift_category_id":"1","single_duration":"80","gift_score":"0","gift_buy_category":"coin","gift_draw_flg":"Y"}],"time":"1589351550","user_coin":"845852333","user_score":"89428"}
     * r : 1035.4990959167ms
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
         * list : [{"gift_id":"308","gift_name":"炸弹","gift_detail":"0","gift_coin":"2","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20200430/1588228591533627.png","gift_source":"https://tiantong-1259630769.image.myqcloud.com/file/20200430/1588228597111693.svga","gift_category_id":"1","single_duration":"80","gift_score":"0","gift_buy_category":"coin","gift_draw_flg":"Y"}]
         * time : 1589351550
         * user_coin : 845852333
         * user_score : 89428
         */

        private String time;
        private String user_coin;
        private String user_score;
        private List<HnGiftListModel.DBean.GiftBean.ItemsBean> list;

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

        public List<HnGiftListModel.DBean.GiftBean.ItemsBean> getList() {
            return list;
        }

        public void setList(List<HnGiftListModel.DBean.GiftBean.ItemsBean> list) {
            this.list = list;
        }

    }
}
