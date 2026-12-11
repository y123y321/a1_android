package com.reslibrarytwo.model;

import android.os.Parcel;
import android.os.Parcelable;

public class HnOrderStatusModel implements Parcelable {

    private String title;
    private String text;
    private String tips;
    private String status_flg;

    protected HnOrderStatusModel(Parcel in) {
        title = in.readString();
        text = in.readString();
        tips = in.readString();
        status_flg = in.readString();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(title);
        dest.writeString(text);
        dest.writeString(tips);
        dest.writeString(status_flg);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<HnOrderStatusModel> CREATOR = new Creator<HnOrderStatusModel>() {
        @Override
        public HnOrderStatusModel createFromParcel(Parcel in) {
            return new HnOrderStatusModel(in);
        }

        @Override
        public HnOrderStatusModel[] newArray(int size) {
            return new HnOrderStatusModel[size];
        }
    };

    public String getStatus_flg() {
        return status_flg;
    }

    public void setStatus_flg(String status_flg) {
        this.status_flg = status_flg;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getTips() {
        return tips;
    }

    public void setTips(String tips) {
        this.tips = tips;
    }
}
