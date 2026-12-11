package com.reslibrarytwo.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

import java.io.Serializable;

public class TtRoomWaitNumBean implements Parcelable {
    private int ordinary=0;
    private int boss=0;

    public int getOrdinary() {
        return ordinary;
    }
    public String getNormalWaitNum() {
        try {
            if (ordinary<= 0) {
                return "0";
            } else if (ordinary >99) {
                return "99+";
            }else {
                return ordinary+"";
            }
        } catch (Exception e) {
            return "0";
        }
    }

    public void setOrdinary(int ordinary) {
        this.ordinary = ordinary;
    }

    public int getBoss() {
        return boss;
    }
    public String getBossWaitNum() {
        try {
            if (boss<= 0) {
                return "0";
            } else if (boss >99) {
                return "99+";
            }else {
                return boss+"";
            }
        } catch (Exception e) {
            return "0";
        }
    }
    public void setBoss(int boss) {
        this.boss = boss;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.ordinary);
        dest.writeInt(this.boss);
    }

    public TtRoomWaitNumBean() {
    }

    protected TtRoomWaitNumBean(Parcel in) {
        this.ordinary = in.readInt();
        this.boss = in.readInt();
    }

    public static final Creator<TtRoomWaitNumBean> CREATOR = new Creator<TtRoomWaitNumBean>() {
        @Override
        public TtRoomWaitNumBean createFromParcel(Parcel source) {
            return new TtRoomWaitNumBean(source);
        }

        @Override
        public TtRoomWaitNumBean[] newArray(int size) {
            return new TtRoomWaitNumBean[size];
        }
    };
}
