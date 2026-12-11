package com.yuyin.live.room.model;

import android.os.Parcel;
import android.os.Parcelable;

public class BidingSet implements Parcelable {

    private String intimacy_category_id;//拍卖的关系id
    private String intimacy_category_name;//关系名称
    private String intimacy_days;//有效时间
    private String biding_price;//起拍价格
    private int intimacy_total;

    protected BidingSet(Parcel in) {
        intimacy_category_id = in.readString();
        intimacy_category_name = in.readString();
        intimacy_days = in.readString();
        biding_price = in.readString();
        intimacy_total = in.readInt();
    }

    public static final Creator<BidingSet> CREATOR = new Creator<BidingSet>() {
        @Override
        public BidingSet createFromParcel(Parcel in) {
            return new BidingSet(in);
        }

        @Override
        public BidingSet[] newArray(int size) {
            return new BidingSet[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(intimacy_category_id);
        parcel.writeString(intimacy_category_name);
        parcel.writeString(intimacy_days);
        parcel.writeString(biding_price);
        parcel.writeInt(intimacy_total);
    }

    public String getIntimacy_category_id() {
        return intimacy_category_id;
    }

    public void setIntimacy_category_id(String intimacy_category_id) {
        this.intimacy_category_id = intimacy_category_id;
    }

    public String getIntimacy_category_name() {
        return intimacy_category_name;
    }

    public void setIntimacy_category_name(String intimacy_category_name) {
        this.intimacy_category_name = intimacy_category_name;
    }

    public String getIntimacy_days() {
        return intimacy_days;
    }

    public void setIntimacy_days(String intimacy_days) {
        this.intimacy_days = intimacy_days;
    }

    public String getBiding_price() {
        return biding_price;
    }

    public void setBiding_price(String biding_price) {
        this.biding_price = biding_price;
    }

    public int getIntimacy_total() {
        return intimacy_total;
    }

    public void setIntimacy_total(int intimacy_total) {
        this.intimacy_total = intimacy_total;
    }
}
