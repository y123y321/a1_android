package com.reslibrarytwo.model;

/**
 */

public class HnWithdrawServiceChargeModel extends BaseResponseModel {

    /**
     * d : {"notice":"提现少于1000元收取手续费2元，超过1000部分,加收超过部分0.015%","service_charge":"2.01"}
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
         * notice : 提现少于1000元收取手续费2元，超过1000部分,加收超过部分0.015%
         * service_charge : 2.01
         */

        private String notice;
        private String service_charge;

        /**
         * 提现返回
         */
        private String user_coin;
        private String user_dot;//礼物等收益
        private String user_cash;//推广收益
        private String user_technician_coin;

        private String month_limit_notice;//提现限额提示
        private String withdraw_cash;//本次提现金额

        public String getMonth_limit_notice() {
            return month_limit_notice;
        }

        public void setMonth_limit_notice(String month_limit_notice) {
            this.month_limit_notice = month_limit_notice;
        }

        public String getWithdraw_cash() {
            return withdraw_cash;
        }

        public void setWithdraw_cash(String withdraw_cash) {
            this.withdraw_cash = withdraw_cash;
        }

        public String getUser_technician_coin() {
            return user_technician_coin;
        }

        public void setUser_technician_coin(String user_technician_coin) {
            this.user_technician_coin = user_technician_coin;
        }

        private String check_flg;//绑定手机返回

        public String getCheck_flg() {
            return check_flg;
        }

        public void setCheck_flg(String check_flg) {
            this.check_flg = check_flg;
        }

        public String getUser_coin() {
            return user_coin;
        }

        public void setUser_coin(String user_coin) {
            this.user_coin = user_coin;
        }

        public String getUser_dot() {
            return user_dot;
        }

        public void setUser_dot(String user_dot) {
            this.user_dot = user_dot;
        }

        public String getUser_cash() {
            return user_cash;
        }

        public void setUser_cash(String user_cash) {
            this.user_cash = user_cash;
        }

        public String getNotice() {
            return notice;
        }

        public void setNotice(String notice) {
            this.notice = notice;
        }

        public String getService_charge() {
            return service_charge;
        }

        public void setService_charge(String service_charge) {
            this.service_charge = service_charge;
        }
    }
}
