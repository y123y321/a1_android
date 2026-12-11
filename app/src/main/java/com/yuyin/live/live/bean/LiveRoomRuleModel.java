package com.yuyin.live.live.bean;

import android.os.Parcel;
import android.os.Parcelable;

public class LiveRoomRuleModel implements Parcelable {

    private String charmLevel;
    private int micNum;

    public LiveRoomRuleModel(String charmLevel, int micNum) {
        this.charmLevel = charmLevel;
        this.micNum = micNum;
    }

    protected LiveRoomRuleModel(Parcel in) {
        charmLevel = in.readString();
        micNum = in.readInt();
    }

    public static final Creator<LiveRoomRuleModel> CREATOR = new Creator<LiveRoomRuleModel>() {
        @Override
        public LiveRoomRuleModel createFromParcel(Parcel in) {
            return new LiveRoomRuleModel(in);
        }

        @Override
        public LiveRoomRuleModel[] newArray(int size) {
            return new LiveRoomRuleModel[size];
        }
    };

    public String getCharmLevel() {
        return charmLevel;
    }

    public void setCharmLevel(String charmLevel) {
        this.charmLevel = charmLevel;
    }

    public int getMicNum() {
        return micNum;
    }

    public void setMicNum(int micNum) {
        this.micNum = micNum;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(charmLevel);
        dest.writeInt(micNum);
    }
}
