package com.reslibrarytwo.model;

import android.text.TextUtils;

import java.util.List;

/**
 */

public class HnExchangeSendDotModel extends BaseResponseModel {


    /**
     * d : {"list":[{"coin":"100","consume":"10.00","category":"cash"},{"coin":"300","consume":"30.00","category":"cash"},{"coin":"1000","consume":"100.00","category":"cash"}]}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {

        private String user_cash;
        private String user_dot;

        private String user_coin;
        private String user_technician_coin;


        public String getUser_cash() {
            return user_cash;
        }

        public void setUser_cash(String user_cash) {
            this.user_cash = user_cash;
        }

        public String getUser_dot() {
            return user_dot;
        }

        public void setUser_dot(String user_dot) {
            this.user_dot = user_dot;
        }

        public String getUser_coin() {
            return user_coin;
        }

        public void setUser_coin(String user_coin) {
            this.user_coin = user_coin;
        }

        public String getUser_technician_coin() {
            return user_technician_coin;
        }

        public void setUser_technician_coin(String user_technician_coin) {
            this.user_technician_coin = user_technician_coin;
        }
    }
}
