package com.reslibrarytwo.model;

import java.util.List;

/**
 * 创建日期：2022/4/20 11:31 上午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明：
 */
public class HnLuckyBagConfigModel extends BaseResponseModel {

    private Config d;

    public Config getD() {
        return d;
    }

    public void setD(Config d) {
        this.d = d;
    }

    public static class Config {
        //规则链接
        private String rule_url;
        //丛林之心数量
        private int jungle_star_num;
        private String total_star_num = "";
        //福袋单价
        private String bag_price;

        private List<ExchangeConfig> exchange_conf;
        private List<PoolConfig> pool_conf;

        public String getTotal_star_num() {
            return total_star_num;
        }

        public void setTotal_star_num(String total_star_num) {
            this.total_star_num = total_star_num;
        }

        public String getRule_url() {
            return rule_url;
        }

        public void setRule_url(String rule_url) {
            this.rule_url = rule_url;
        }

        public int getJungle_star_num() {
            return jungle_star_num;
        }

        public void setJungle_star_num(int jungle_star_num) {
            this.jungle_star_num = jungle_star_num;
        }

        public String getBag_price() {
            return bag_price;
        }

        public void setBag_price(String bag_price) {
            this.bag_price = bag_price;
        }

        public List<ExchangeConfig> getExchange_conf() {
            return exchange_conf;
        }

        public void setExchange_conf(List<ExchangeConfig> exchange_conf) {
            this.exchange_conf = exchange_conf;
        }

        public List<PoolConfig> getPool_conf() {
            return pool_conf;
        }

        public void setPool_conf(List<PoolConfig> pool_conf) {
            this.pool_conf = pool_conf;
        }
    }

    public static class ExchangeConfig {
        /*
            "star_num": 6,
            "gift_id": 313,
            "gift_name": "蝶光镜",
            "gift_coin": 1800,
            "gift_logo": ""
         */
        private String star_num;
        private String gift_id;
        private String gift_name;
        private String gift_coin;
        private String gift_logo;

        public String getStar_num() {
            return star_num;
        }

        public void setStar_num(String star_num) {
            this.star_num = star_num;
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
    }

    public static class PoolConfig {
        /*
               "gift_id": "798",
               "gift_number": 100,
               "gift_name": "丛林之星",
               "gift_coin": "5200",
               "gift_logo": "https://tiantong-1259630769.image.myqcloud.com/image/20220303/1646311290843819.png",
               "rate": "0.10"
         */

        private String gift_id;
        private String gift_number;
        private String gift_name;
        private String gift_coin;
        private String gift_logo;
        private String rate;

        public String getGift_id() {
            return gift_id;
        }

        public void setGift_id(String gift_id) {
            this.gift_id = gift_id;
        }

        public String getGift_number() {
            return gift_number;
        }

        public void setGift_number(String gift_number) {
            this.gift_number = gift_number;
        }

        public String getGift_name() {
            return gift_name;
        }

        public void setGift_name(String gift_name) {
            this.gift_name = gift_name;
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

        public String getRate() {
            return rate;
        }

        public void setRate(String rate) {
            this.rate = rate;
        }
    }
}
