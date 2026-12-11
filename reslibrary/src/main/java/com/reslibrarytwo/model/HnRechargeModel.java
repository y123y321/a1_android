package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.text.TextUtils;

import java.util.List;

/**
 */

public class HnRechargeModel extends BaseResponseModel {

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
        private List<RechargeComboBean> recharge_combo;
        private List<PayWay> pay_way;

        public List<PayWay> getPay_way() {
            return pay_way;
        }

        public void setPay_way(List<PayWay> pay_way) {
            this.pay_way = pay_way;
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

        public List<RechargeComboBean> getRecharge_combo() {
            return recharge_combo;
        }

        public void setRecharge_combo(List<RechargeComboBean> recharge_combo) {
            this.recharge_combo = recharge_combo;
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

        public static class RechargeComboBean {
            /**
             * recharge_combo_id : 23
             * apple_id :
             * recharge_combo_fee : 6.00
             * recharge_combo_coin : 60
             * recharge_combo_give_coin : 0
             * first_reward_vip_day : 0
             */
            private String recharge_combo_id;
            private String apple_id;
            private String recharge_combo_fee;
            private String recharge_combo_coin;
            private String recharge_combo_give_coin;
            private String first_reward_vip_day;
            private String user_recharge_tao_pay_url;
            private String user_recharge_combo_lottery_num;//设备首充获得抽奖次数
            private String user_recharge_is_first;//是否首充才有的套餐  允许值: 'Y', 'N'

            public String getUser_recharge_tao_pay_url() {
                return user_recharge_tao_pay_url;
            }
            public boolean haveTaoBaoRecharge(){
                return !TextUtils.isEmpty(user_recharge_tao_pay_url);
            }
            public void setUser_recharge_tao_pay_url(String user_recharge_tao_pay_url) {
                this.user_recharge_tao_pay_url = user_recharge_tao_pay_url;
            }

            public String getUser_recharge_combo_lottery_num() {
                return user_recharge_combo_lottery_num;
            }

            public void setUser_recharge_combo_lottery_num(String user_recharge_combo_lottery_num) {
                this.user_recharge_combo_lottery_num = user_recharge_combo_lottery_num;
            }

            public String getUser_recharge_is_first() {
                return user_recharge_is_first;
            }

            public void setUser_recharge_is_first(String user_recharge_is_first) {
                this.user_recharge_is_first = user_recharge_is_first;
            }

            public String getRecharge_combo_id() {
                return recharge_combo_id;
            }

            public void setRecharge_combo_id(String recharge_combo_id) {
                this.recharge_combo_id = recharge_combo_id;
            }

            public String getApple_id() {
                return apple_id;
            }

            public void setApple_id(String apple_id) {
                this.apple_id = apple_id;
            }

            public String getRecharge_combo_fee() {
                return recharge_combo_fee;
            }

            public void setRecharge_combo_fee(String recharge_combo_fee) {
                this.recharge_combo_fee = recharge_combo_fee;
            }

            public String getRecharge_combo_coin() {
                return recharge_combo_coin;
            }

            public void setRecharge_combo_coin(String recharge_combo_coin) {
                this.recharge_combo_coin = recharge_combo_coin;
            }

            public String getRecharge_combo_give_coin() {
                return recharge_combo_give_coin;
            }

            public void setRecharge_combo_give_coin(String recharge_combo_give_coin) {
                this.recharge_combo_give_coin = recharge_combo_give_coin;
            }

            public String getFirst_reward_vip_day() {
                return first_reward_vip_day;
            }

            public void setFirst_reward_vip_day(String first_reward_vip_day) {
                this.first_reward_vip_day = first_reward_vip_day;
            }
        }

        public static class PayWay {
            private String code;
            private String name;
            private String icon;
//            @SerializedName("default")
//            private String checked;

            public String getCode() {
                return code;
            }

            public void setCode(String code) {
                this.code = code;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getIcon() {
                return icon;
            }

            public void setIcon(String icon) {
                this.icon = icon;
            }
        }
    }
}
