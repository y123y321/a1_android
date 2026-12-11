package com.reslibrarytwo.model;

import com.chad.library.adapter.base.entity.MultiItemEntity;

import java.io.Serializable;
import java.util.List;

/**
 */

public class HnSignDetailModel extends BaseResponseModel {
    public static final int SIGN_DAYNOMAL = 1;
    public static final int SIGN_DAYEND = 2;

    /**
     * d : {"user_signin_serial_total":0,"today_is_signin":"N","signin_config":[{"user_signin_serial_total":1,"user_signin_score":1,"user_signin_special_flg":"N"},{"user_signin_serial_total":2,"user_signin_score":2,"user_signin_special_flg":"N"},{"user_signin_serial_total":3,"user_signin_score":3,"user_signin_special_flg":"N"},{"user_signin_serial_total":4,"user_signin_score":4,"user_signin_special_flg":"N"},{"user_signin_serial_total":5,"user_signin_score":5,"user_signin_special_flg":"N"},{"user_signin_serial_total":6,"user_signin_score":6,"user_signin_special_flg":"N"},{"user_signin_serial_total":7,"user_signin_score":7,"user_signin_special_flg":"Y"}],"today_score":1}
     * r : 16.055107116699ms
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean implements Serializable{
        /**
         * user_signin_serial_total : 0
         * today_is_signin : N
         * signin_config : [{"user_signin_serial_total":1,"user_signin_score":1,"user_signin_special_flg":"N"},{"user_signin_serial_total":2,"user_signin_score":2,"user_signin_special_flg":"N"},{"user_signin_serial_total":3,"user_signin_score":3,"user_signin_special_flg":"N"},{"user_signin_serial_total":4,"user_signin_score":4,"user_signin_special_flg":"N"},{"user_signin_serial_total":5,"user_signin_score":5,"user_signin_special_flg":"N"},{"user_signin_serial_total":6,"user_signin_score":6,"user_signin_special_flg":"N"},{"user_signin_serial_total":7,"user_signin_score":7,"user_signin_special_flg":"Y"}]
         * today_score : 1
         */

        private int user_signin_serial_total;
        private String today_is_signin;
        private int today_score;
        private List<SigninConfigBean> signin_config;

        public int getUser_signin_serial_total() {
            return user_signin_serial_total;
        }

        public void setUser_signin_serial_total(int user_signin_serial_total) {
            this.user_signin_serial_total = user_signin_serial_total;
        }

        public String getToday_is_signin() {
            return today_is_signin;
        }

        public void setToday_is_signin(String today_is_signin) {
            this.today_is_signin = today_is_signin;
        }

        public int getToday_score() {
            return today_score;
        }

        public void setToday_score(int today_score) {
            this.today_score = today_score;
        }

        public List<SigninConfigBean> getSignin_config() {
            return signin_config;
        }

        public void setSignin_config(List<SigninConfigBean> signin_config) {
            this.signin_config = signin_config;
        }

        public static class SigninConfigBean  implements MultiItemEntity, Serializable {
            /**
             * user_signin_serial_total : 1
             * user_signin_score : 1
             * user_signin_special_flg : N
             */

            private int user_signin_serial_total;
            private int user_signin_score;
            private String user_signin_special_flg;

            public int getUser_signin_serial_total() {
                return user_signin_serial_total;
            }

            public void setUser_signin_serial_total(int user_signin_serial_total) {
                this.user_signin_serial_total = user_signin_serial_total;
            }

            public int getUser_signin_score() {
                return user_signin_score;
            }

            public void setUser_signin_score(int user_signin_score) {
                this.user_signin_score = user_signin_score;
            }

            public String getUser_signin_special_flg() {
                return user_signin_special_flg;
            }

            public void setUser_signin_special_flg(String user_signin_special_flg) {
                this.user_signin_special_flg = user_signin_special_flg;
            }

            @Override
            public int getItemType() {
                if ("Y".equals(getUser_signin_special_flg())) {
                    return SIGN_DAYEND;
                } else {
                    return SIGN_DAYNOMAL;
                }
            }
        }
    }
}
