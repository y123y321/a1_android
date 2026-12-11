package com.reslibrarytwo.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

import java.util.List;

/**
 * 创建日期：2022/3/30 5:07 下午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明：
 */
public class HnHeartbeatConfigModel extends BaseResponseModel {


    private Config d;

    public Config getD() {
        return d;
    }

    public void setD(Config d) {
        this.d = d;
    }


    public static class Config implements Parcelable {
        //规则H5地址
        private String rule_url;
        //价格配置
        private List<Price> price;

        //通话群聊前缀
        private String group_prefix;
        //单次通话倒计时时长
        private int call_countdown;
        //即将结束通话提醒倒计时
        private int end_remind_countdown;
        //匹配时长
        private int match_countdown1;
        //换一个匹配时长
        private int match_countdown2;
        //通话结束自动结束服务时长
        private int auto_end_countdown1;
        //换一个通话结束自动结束服务时长
        private int auto_end_countdown2;
        //用户银石余额
        private String user_technician_coin;
        //人民币兑换银石比例
        private String money_to_coin;

        public String getRule_url() {
            return rule_url;
        }

        public void setRule_url(String rule_url) {
            this.rule_url = rule_url;
        }

        public List<Price> getPrice() {
            return price;
        }

        public void setPrice(List<Price> price) {
            this.price = price;
        }

        public String getGroup_prefix() {
            return group_prefix;
        }

        public void setGroup_prefix(String group_prefix) {
            this.group_prefix = group_prefix;
        }

        public int getCall_countdown() {
            return call_countdown;
        }

        public void setCall_countdown(int call_countdown) {
            this.call_countdown = call_countdown;
        }

        public int getEnd_remind_countdown() {
            return end_remind_countdown;
        }

        public void setEnd_remind_countdown(int end_remind_countdown) {
            this.end_remind_countdown = end_remind_countdown;
        }

        public int getMatch_countdown1() {
            return match_countdown1;
        }

        public void setMatch_countdown1(int match_countdown1) {
            this.match_countdown1 = match_countdown1;
        }

        public int getMatch_countdown2() {
            return match_countdown2;
        }

        public void setMatch_countdown2(int match_countdown2) {
            this.match_countdown2 = match_countdown2;
        }

        public int getAuto_end_countdown1() {
            return auto_end_countdown1;
        }

        public void setAuto_end_countdown1(int auto_end_countdown1) {
            this.auto_end_countdown1 = auto_end_countdown1;
        }

        public int getAuto_end_countdown2() {
            return auto_end_countdown2;
        }

        public void setAuto_end_countdown2(int auto_end_countdown2) {
            this.auto_end_countdown2 = auto_end_countdown2;
        }

        public String getUser_technician_coin() {
            return user_technician_coin;
        }

        public void setUser_technician_coin(String user_technician_coin) {
            this.user_technician_coin = user_technician_coin;
        }

        public String getMoney_to_coin() {
            return money_to_coin;
        }

        public void setMoney_to_coin(String money_to_coin) {
            this.money_to_coin = money_to_coin;
        }


        @Override
        public int describeContents() {
            return 0;
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.rule_url);
            dest.writeTypedList(this.price);
            dest.writeString(this.group_prefix);
            dest.writeInt(this.call_countdown);
            dest.writeInt(this.end_remind_countdown);
            dest.writeInt(this.match_countdown1);
            dest.writeInt(this.match_countdown2);
            dest.writeInt(this.auto_end_countdown1);
            dest.writeInt(this.auto_end_countdown2);
            dest.writeString(this.user_technician_coin);
            dest.writeString(this.money_to_coin);
        }

        public void readFromParcel(Parcel source) {
            this.rule_url = source.readString();
            this.price = source.createTypedArrayList(Price.CREATOR);
            this.group_prefix = source.readString();
            this.call_countdown = source.readInt();
            this.end_remind_countdown = source.readInt();
            this.match_countdown1 = source.readInt();
            this.match_countdown2 = source.readInt();
            this.auto_end_countdown1 = source.readInt();
            this.auto_end_countdown2 = source.readInt();
            this.user_technician_coin = source.readString();
            this.money_to_coin = source.readString();
        }

        public Config() {
        }

        protected Config(Parcel in) {
            this.rule_url = in.readString();
            this.price = in.createTypedArrayList(Price.CREATOR);
            this.group_prefix = in.readString();
            this.call_countdown = in.readInt();
            this.end_remind_countdown = in.readInt();
            this.match_countdown1 = in.readInt();
            this.match_countdown2 = in.readInt();
            this.auto_end_countdown1 = in.readInt();
            this.auto_end_countdown2 = in.readInt();
            this.user_technician_coin = in.readString();
            this.money_to_coin = in.readString();
        }

        public static final Creator<Config> CREATOR = new Creator<Config>() {
            @Override
            public Config createFromParcel(Parcel source) {
                return new Config(source);
            }

            @Override
            public Config[] newArray(int size) {
                return new Config[size];
            }
        };
    }

    public static class Price implements Parcelable {
        //单价
        public String price;
        //优惠价格
        public String discounts_price;
        //优惠日期（如果为int数据类型则展示为倒计时）
        public String discounts_date;

        /**
         * 是否有抵扣活动
         *
         * @return
         */
        public boolean isDiscountActivity() {
            if (TextUtils.isEmpty(discounts_date) || "0".equals(discounts_date)) {
                return false;
            }
            return true;
        }

        /**
         * 是否有折扣活动倒计时
         *
         * @return
         */
        public boolean isDiscountActivityCountdown() {
            try {
                Long.valueOf(discounts_date);
                return true;
            } catch (Exception e) {
                return false;
            }
        }

        public String getPrice() {
            return price;
        }

        public void setPrice(String price) {
            this.price = price;
        }

        public String getDiscounts_price() {
            return discounts_price;
        }

        public void setDiscounts_price(String discounts_price) {
            this.discounts_price = discounts_price;
        }

        public String getDiscounts_date() {
            return discounts_date;
        }

        public void setDiscounts_date(String discounts_date) {
            this.discounts_date = discounts_date;
        }


        @Override
        public int describeContents() {
            return 0;
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.price);
            dest.writeString(this.discounts_price);
            dest.writeString(this.discounts_date);
        }

        public void readFromParcel(Parcel source) {
            this.price = source.readString();
            this.discounts_price = source.readString();
            this.discounts_date = source.readString();
        }

        public Price() {
        }

        protected Price(Parcel in) {
            this.price = in.readString();
            this.discounts_price = in.readString();
            this.discounts_date = in.readString();
        }

        public static final Creator<Price> CREATOR = new Creator<Price>() {
            @Override
            public Price createFromParcel(Parcel source) {
                return new Price(source);
            }

            @Override
            public Price[] newArray(int size) {
                return new Price[size];
            }
        };
    }
}
