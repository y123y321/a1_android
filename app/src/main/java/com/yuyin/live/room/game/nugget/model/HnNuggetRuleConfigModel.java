package com.yuyin.live.room.game.nugget.model;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.List;

public class HnNuggetRuleConfigModel extends BaseResponseModel {


    /**
     * d : {"mining_rule_content":"","mining_lucky_rate":[{"key":"150","value":"50%","gift_name":"冰淇淋","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20210531/1622442137195645.png","gift_id":"150"},{"key":"114","value":"30%","gift_name":"桃花","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20191107/1573129321450391.png","gift_id":"114"},{"key":"50","value":"0.1%","gift_name":"环游世界","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20200312/1583985321948276.png","gift_id":"50"},{"key":"146","value":"0.01%","gift_name":"怦然心动","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184337950209.png","gift_id":"146"},{"key":"54","value":"0.001%","gift_name":"私人飞机","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184286828620.png","gift_id":"54"}],"mining_dream_rate":[{"key":"150","value":"50%","gift_name":"冰淇淋","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20210531/1622442137195645.png","gift_id":"150"},{"key":"114","value":"30%","gift_name":"桃花","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20191107/1573129321450391.png","gift_id":"114"},{"key":"50","value":"0.1%","gift_name":"环游世界","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20200312/1583985321948276.png","gift_id":"50"},{"key":"146","value":"0.01%","gift_name":"怦然心动","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184337950209.png","gift_id":"146"},{"key":"54","value":"0.001%","gift_name":"私人飞机","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184286828620.png","gift_id":"54"}]}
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
         * mining_rule_content :
         * mining_lucky_rate : [{"key":"150","value":"50%","gift_name":"冰淇淋","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20210531/1622442137195645.png","gift_id":"150"},{"key":"114","value":"30%","gift_name":"桃花","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20191107/1573129321450391.png","gift_id":"114"},{"key":"50","value":"0.1%","gift_name":"环游世界","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20200312/1583985321948276.png","gift_id":"50"},{"key":"146","value":"0.01%","gift_name":"怦然心动","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184337950209.png","gift_id":"146"},{"key":"54","value":"0.001%","gift_name":"私人飞机","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184286828620.png","gift_id":"54"}]
         * mining_dream_rate : [{"key":"150","value":"50%","gift_name":"冰淇淋","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20210531/1622442137195645.png","gift_id":"150"},{"key":"114","value":"30%","gift_name":"桃花","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20191107/1573129321450391.png","gift_id":"114"},{"key":"50","value":"0.1%","gift_name":"环游世界","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20200312/1583985321948276.png","gift_id":"50"},{"key":"146","value":"0.01%","gift_name":"怦然心动","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184337950209.png","gift_id":"146"},{"key":"54","value":"0.001%","gift_name":"私人飞机","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184286828620.png","gift_id":"54"}]
         */

        private String mining_rule_content;
        private List<MiningLuckyRateBean> mining_lucky_rate;
        private List<MiningLuckyRateBean> mining_dream_rate;

        public List<MiningLuckyRateBean> getMining_dream_rate() {
            return mining_dream_rate;
        }

        public void setMining_dream_rate(List<MiningLuckyRateBean> mining_dream_rate) {
            this.mining_dream_rate = mining_dream_rate;
        }

        public String getMining_rule_content() {
            return mining_rule_content;
        }

        public void setMining_rule_content(String mining_rule_content) {
            this.mining_rule_content = mining_rule_content;
        }

        public List<MiningLuckyRateBean> getMining_lucky_rate() {
            return mining_lucky_rate;
        }

        public void setMining_lucky_rate(List<MiningLuckyRateBean> mining_lucky_rate) {
            this.mining_lucky_rate = mining_lucky_rate;
        }

        public static class MiningLuckyRateBean {
            /**
             * key : 150
             * value : 50%
             * gift_name : 冰淇淋
             * gift_logo : https://tiantong-1259630769.image.myqcloud.com/image/20210531/1622442137195645.png
             * gift_id : 150
             */

            private String key;
            private String value;
            private String gift_name;
            private String gift_logo;
            private String gift_id;
            private String gift_coin;

            public String getGift_coin() {
                return gift_coin;
            }

            public void setGift_coin(String gift_coin) {
                this.gift_coin = gift_coin;
            }

            public String getKey() {
                return key;
            }

            public void setKey(String key) {
                this.key = key;
            }

            public String getValue() {
                return value;
            }

            public void setValue(String value) {
                this.value = value;
            }

            public String getGift_name() {
                return gift_name;
            }

            public void setGift_name(String gift_name) {
                this.gift_name = gift_name;
            }

            public String getGift_logo() {
                return gift_logo;
            }

            public void setGift_logo(String gift_logo) {
                this.gift_logo = gift_logo;
            }

            public String getGift_id() {
                return gift_id;
            }

            public void setGift_id(String gift_id) {
                this.gift_id = gift_id;
            }
        }
    }
}
