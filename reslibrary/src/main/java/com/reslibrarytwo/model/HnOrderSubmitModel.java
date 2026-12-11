package com.reslibrarytwo.model;

import android.os.Parcel;
import android.os.Parcelable;

public class HnOrderSubmitModel extends BaseResponseModel {


    /**
     * d : {"order_id":"588","order_status":0}
     * r : 1625.9100437164ms
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }


    public static class DBean implements Parcelable {
        /**
         * order_id : 588
         * order_status : 0
         */

        private String order_id;

        private String order_status;
        private String money_to_coin;
        private String diff_coin;
        private String money;
        private String user_coin;
        private String pay_order_id;
        //   "money_to_coin": "100",
        //    "diff_coin": "10",
        //    "money": "0.1"

        public String getPay_order_id() {
            return pay_order_id;
        }

        public void setPay_order_id(String pay_order_id) {
            this.pay_order_id = pay_order_id;
        }

        public String getUser_coin() {
            return user_coin;
        }

        public void setUser_coin(String user_coin) {
            this.user_coin = user_coin;
        }

        public String getMoney_to_coin() {
            return money_to_coin;
        }

        public void setMoney_to_coin(String money_to_coin) {
            this.money_to_coin = money_to_coin;
        }

        public String getDiff_coin() {
            return diff_coin;
        }

        public void setDiff_coin(String diff_coin) {
            this.diff_coin = diff_coin;
        }

        public String getMoney() {
            return money;
        }

        public void setMoney(String money) {
            this.money = money;
        }

        public String getOrder_id() {
            return order_id;
        }

        public void setOrder_id(String order_id) {
            this.order_id = order_id;
        }

        public String getOrder_status() {
            return order_status;
        }

        public void setOrder_status(String order_status) {
            this.order_status = order_status;
        }

        @Override
        public int describeContents() {
            return 0;
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.order_id);
            dest.writeString(this.order_status);
            dest.writeString(this.money_to_coin);
            dest.writeString(this.diff_coin);
            dest.writeString(this.money);
            dest.writeString(this.user_coin);
            dest.writeString(this.pay_order_id);
        }

        public DBean() {
        }

        protected DBean(Parcel in) {
            this.order_id = in.readString();
            this.order_status = in.readString();
            this.money_to_coin = in.readString();
            this.diff_coin = in.readString();
            this.money = in.readString();
            this.user_coin = in.readString();
            this.pay_order_id = in.readString();
        }

        public static final Creator<DBean> CREATOR = new Creator<DBean>() {
            @Override
            public DBean createFromParcel(Parcel source) {
                return new DBean(source);
            }

            @Override
            public DBean[] newArray(int size) {
                return new DBean[size];
            }
        };
    }
}
