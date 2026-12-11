package com.reslibrarytwo.model;

import java.util.List;

/**
 */

public class HnGiftBackpackModel extends BaseResponseModel {

    /**
     * d : {"list":[{"knapsack_item_id":"1","gift_id":"22","gift_name":"招财小猪","gift_detail":"招财小猪","gift_coin":"1314","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190806/1565058312921572.png","gift_source":"https://lebolive-1255651273.image.myqcloud.com/file/20180327/1522129287565331.zip","gift_category_id":"2","single_duration":"100","gift_number":"1"}]}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private List<ListBean> list;

        private String total_coin;

        public String getTotal_coin() {
            return total_coin;
        }

        public void setTotal_coin(String total_coin) {
            this.total_coin = total_coin;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * knapsack_item_id : 1
             * gift_id : 22
             * gift_name : 招财小猪
             * gift_detail : 招财小猪
             * gift_coin : 1314
             * gift_logo : https://tiantong-1259630769.image.myqcloud.com/image/20190806/1565058312921572.png
             * gift_source : https://lebolive-1255651273.image.myqcloud.com/file/20180327/1522129287565331.zip
             * gift_category_id : 2
             * single_duration : 100
             * gift_number : 1
             */

            private String knapsack_item_id;
            private String gift_id;
            private String gift_name;
            private String gift_detail;
            private String gift_coin;
            private String gift_logo;
            private String gift_source;
            private String gift_mp4_source;
            private String gift_category_id;
            private String gift_buy_category;
            private String single_duration;
            private String gift_number;
            private boolean check;
            private String title_show;//显示文案
            private String title_rule_url;//显示规则地址
            private String user_title_flg = "N";
            private String gift_score;
            private String title_gift_logo;
            private String goods_category;
            private String knapsack_category;

            public String getGoods_category() {
                return goods_category;
            }

            public void setGoods_category(String goods_category) {
                this.goods_category = goods_category;
            }

            public String getKnapsack_category() {
                return knapsack_category;
            }

            public void setKnapsack_category(String knapsack_category) {
                this.knapsack_category = knapsack_category;
            }

            public String getGift_mp4_source() {
                return gift_mp4_source;
            }

            public void setGift_mp4_source(String gift_mp4_source) {
                this.gift_mp4_source = gift_mp4_source;
            }

            public String getTitle_gift_logo() {
                return title_gift_logo;
            }

            public void setTitle_gift_logo(String title_gift_logo) {
                this.title_gift_logo = title_gift_logo;
            }

            public String getGift_score() {
                return gift_score;
            }

            public void setGift_score(String gift_score) {
                this.gift_score = gift_score;
            }

            public String getGift_buy_category() {
                return gift_buy_category;
            }

            public void setGift_buy_category(String gift_buy_category) {
                this.gift_buy_category = gift_buy_category;
            }

            public String getTitle_show() {
                return title_show;
            }

            public void setTitle_show(String title_show) {
                this.title_show = title_show;
            }

            public String getTitle_rule_url() {
                return title_rule_url;
            }

            public void setTitle_rule_url(String title_rule_url) {
                this.title_rule_url = title_rule_url;
            }

            public String getUser_title_flg() {
                return user_title_flg;
            }

            public void setUser_title_flg(String user_title_flg) {
                this.user_title_flg = user_title_flg;
            }

            public boolean isCheck() {
                return check;
            }

            public void setCheck(boolean check) {
                this.check = check;
            }

            public String getKnapsack_item_id() {
                return knapsack_item_id;
            }

            public void setKnapsack_item_id(String knapsack_item_id) {
                this.knapsack_item_id = knapsack_item_id;
            }

            public String getGift_id() {
                return gift_id;
            }

            public void setGift_id(String gift_id) {
                this.gift_id = gift_id;
            }

            public String getGift_name() {
                return gift_name;
            }

            public void setGift_name(String gift_name) {
                this.gift_name = gift_name;
            }

            public String getGift_detail() {
                return gift_detail;
            }

            public void setGift_detail(String gift_detail) {
                this.gift_detail = gift_detail;
            }

            public String getGift_coin() {
                return gift_coin;
            }

            public void setGift_coin(String gift_coin) {
                this.gift_coin = gift_coin;
            }

            public String getGift_logo() {
                return gift_logo;
            }

            public void setGift_logo(String gift_logo) {
                this.gift_logo = gift_logo;
            }

            public String getGift_source() {
                return gift_source;
            }

            public void setGift_source(String gift_source) {
                this.gift_source = gift_source;
            }

            public String getGift_category_id() {
                return gift_category_id;
            }

            public void setGift_category_id(String gift_category_id) {
                this.gift_category_id = gift_category_id;
            }

            public String getSingle_duration() {
                return single_duration;
            }

            public void setSingle_duration(String single_duration) {
                this.single_duration = single_duration;
            }

            public String getGift_number() {
                return gift_number;
            }

            public void setGift_number(String gift_number) {
                this.gift_number = gift_number;
            }
        }
    }
}
