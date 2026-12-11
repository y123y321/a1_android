package com.hn.library.location;

import android.os.Parcel;
import android.os.Parcelable;

/**
 * Copyright (C) 2016,  All rights reserved.
 * 类描述：定位信息
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnLocationEntity  implements Parcelable{

    private  String lat;//经度
    private String lng;//纬度
    private String city;
    private String province;
    private String address;

    public HnLocationEntity(String mLat, String mLng, String mCity,String mProvince,String address) {
        this.lat = mLat;
        this.lng = mLng;
        this.city = mCity;
        this.province = mProvince;
        this.address = address;
    }

    public String getLat() {
        return lat;
    }

    public void setLat(String lat) {
        this.lat = lat;
    }

    public String getLng() {
        return lng;
    }

    public void setLng(String lng) {
        this.lng = lng;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.lat);
        dest.writeString(this.lng);
        dest.writeString(this.city);
        dest.writeString(this.province);
        dest.writeString(this.address);
    }

    protected HnLocationEntity(Parcel in) {
        this.lat = in.readString();
        this.lng = in.readString();
        this.city = in.readString();
        this.province = in.readString();
        this.address = in.readString();
    }

    public static final Creator<HnLocationEntity> CREATOR = new Creator<HnLocationEntity>() {
        @Override
        public HnLocationEntity createFromParcel(Parcel source) {
            return new HnLocationEntity(source);
        }

        @Override
        public HnLocationEntity[] newArray(int size) {
            return new HnLocationEntity[size];
        }
    };
}
