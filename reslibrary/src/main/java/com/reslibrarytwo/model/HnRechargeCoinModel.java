package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.text.TextUtils;

import java.util.List;

/**
 */

public class HnRechargeCoinModel extends BaseResponseModel {

    /**
     * d : {"connect_wechat":"TTbaby02","connect_phone":"13125174361","user":{"user_id":"172","user_avatar":"http://lebolive-1255651273.file.myqcloud.com/avatar.jpg","user_nickname":"18823369189","user_coin":10,"user_is_first_recharge":"Y"},"recharge_combo":[{"recharge_combo_id":"23","apple_id":"","recharge_combo_fee":"6.00","recharge_combo_coin":"60","recharge_combo_give_coin":"0","first_reward_vip_day":"0"}]}
     * t : 1537330776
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
         * connect_wechat : TTbaby02
         * connect_phone : 13125174361
         * user : {"user_id":"172","user_avatar":"http://lebolive-1255651273.file.myqcloud.com/avatar.jpg","user_nickname":"18823369189","user_coin":10,"user_is_first_recharge":"Y"}
         * recharge_combo : [{"recharge_combo_id":"23","apple_id":"","recharge_combo_fee":"6.00","recharge_combo_coin":"60","recharge_combo_give_coin":"0","first_reward_vip_day":"0"}]
         */

        private String connect_wechat;
        private String connect_phone;
        private String tb_recharge_discount;
        private String tb_recharge_open;
        private String tb_recharge_url;
        private UserBean user;
        private List<PayWay> pay_way_list;


        public List<PayWay> getPay_way_list() {
            return pay_way_list;
        }

        public void setPay_way_list(List<PayWay> pay_way_list) {
            this.pay_way_list = pay_way_list;
        }

        public String getTb_recharge_discount() {
            return tb_recharge_discount;
        }

        public void setTb_recharge_discount(String tb_recharge_discount) {
            this.tb_recharge_discount = tb_recharge_discount;
        }

        public String getTb_recharge_open() {
            if(TextUtils.isEmpty(tb_recharge_url))tb_recharge_open="N";
            return tb_recharge_open;
        }

        public void setTb_recharge_open(String tb_recharge_open) {
            this.tb_recharge_open = tb_recharge_open;
        }

//        public String getTb_recharge_url() {
//            return tb_recharge_url;
//        }

        public void setTb_recharge_url(String tb_recharge_url) {
            this.tb_recharge_url = tb_recharge_url;
        }

        public String getConnect_wechat() {
            return connect_wechat;
        }

        public void setConnect_wechat(String connect_wechat) {
            this.connect_wechat = connect_wechat;
        }

        public String getConnect_phone() {
            return connect_phone;
        }

        public void setConnect_phone(String connect_phone) {
            this.connect_phone = connect_phone;
        }

        public UserBean getUser() {
            return user;
        }

        public void setUser(UserBean user) {
            this.user = user;
        }



        public static class UserBean {
            /**
             * user_id : 172
             * user_avatar : http://lebolive-1255651273.file.myqcloud.com/avatar.jpg
             * user_nickname : 18823369189
             * user_coin : 10
             * user_is_first_recharge : Y
             */

            private String user_id;
            private String user_avatar;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_coin;
            private String user_technician_coin;
            private String user_is_first_recharge;
            private String device_first_recharge_url;//设备首充抽奖活动地址，空字符串时抽奖次数不需要显示

            public String getDevice_first_recharge_url() {
                return device_first_recharge_url;
            }

            public void setDevice_first_recharge_url(String device_first_recharge_url) {
                this.device_first_recharge_url = device_first_recharge_url;
            }

            public String getUser_technician_coin() {
                return user_technician_coin;
            }

            public void setUser_technician_coin(String user_technician_coin) {
                this.user_technician_coin = user_technician_coin;
            }

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getUser_avatar() {
                return user_avatar;
            }

            public void setUser_avatar(String user_avatar) {
                this.user_avatar = user_avatar;
            }

            public String getUser_nickname() {
                return user_nickname;
            }

            public void setUser_nickname(String user_nickname) {
                this.user_nickname = user_nickname;
            }

            public HnColorfulNicknameBean getUser_colorful_nickname() {
                return user_colorful_nickname;
            }

            public void setUser_colorful_nickname(HnColorfulNicknameBean user_colorful_nickname) {
                this.user_colorful_nickname = user_colorful_nickname;
            }

            public String getUser_coin() {
                return user_coin;
            }

            public void setUser_coin(String user_coin) {
                this.user_coin = user_coin;
            }

            public String getUser_is_first_recharge() {
                return user_is_first_recharge;
            }

            public void setUser_is_first_recharge(String user_is_first_recharge) {
                this.user_is_first_recharge = user_is_first_recharge;
            }
        }

        public static class Goods {

            private String id;
            private String diamond;
            private String fee;
            private String currency_symbol;
            private String discountFee;


            public String getId() {
                return id;
            }

            public void setId(String id) {
                this.id = id;
            }

            public String getDiamond() {
                return diamond;
            }

            public void setDiamond(String diamond) {
                this.diamond = diamond;
            }

            public String getFee() {
                return fee;
            }

            public void setFee(String fee) {
                this.fee = fee;
            }

            public String getCurrency_symbol() {
                return currency_symbol;
            }

            public void setCurrency_symbol(String currency_symbol) {
                this.currency_symbol = currency_symbol;
            }

            public String getDiscountFee() {
                return discountFee;
            }

            public void setDiscountFee(String discountFee) {
                this.discountFee = discountFee;
            }
        }

        public static class PayWay {
            private String way_id;
            private String currency_symbol;
            private String icon;
            private String way_name;
            private String rate;
            private String isDefault;
            private List<Goods> goods_list;

            public String getWay_id() {
                return way_id;
            }

            public void setWay_id(String way_id) {
                this.way_id = way_id;
            }

            public String getCurrency_symbol() {
                return currency_symbol;
            }

            public void setCurrency_symbol(String currency_symbol) {
                this.currency_symbol = currency_symbol;
            }

            public String getIcon() {
                return icon;
            }

            public void setIcon(String icon) {
                this.icon = icon;
            }

            public String getWay_name() {
                return way_name;
            }

            public void setWay_name(String way_name) {
                this.way_name = way_name;
            }

            public String getRate() {
                return rate;
            }

            public void setRate(String rate) {
                this.rate = rate;
            }

            public String getIsDefault() {
                return isDefault;
            }

            public void setIsDefault(String isDefault) {
                this.isDefault = isDefault;
            }

            public List<Goods> getGoods_list() {
                return goods_list;
            }

            public void setGoods_list(List<Goods> goods_list) {
                this.goods_list = goods_list;
            }
        }
    }
}
