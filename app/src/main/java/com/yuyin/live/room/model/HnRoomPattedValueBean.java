package com.yuyin.live.room.model;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.List;

public class HnRoomPattedValueBean implements Parcelable {


    private List<IntimacyInfoBean> intimacy_info;

    public List<IntimacyInfoBean> getIntimacy_info() {
        return intimacy_info;
    }

    public void setIntimacy_info(List<IntimacyInfoBean> intimacy_info) {
        this.intimacy_info = intimacy_info;
    }

    public static class IntimacyInfoBean  implements Parcelable{
        /**
         * user_id : 24
         * intimacy : 550
         */

        private String user_id;
        private String intimacy;

        @Override
        public int describeContents() {
            return 0;
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.user_id);
            dest.writeString(this.intimacy);
        }

        public IntimacyInfoBean() {
        }

        protected IntimacyInfoBean(Parcel in) {
            this.user_id = in.readString();
            this.intimacy = in.readString();
        }

        public static final Creator<IntimacyInfoBean> CREATOR = new Creator<IntimacyInfoBean>() {
            @Override
            public IntimacyInfoBean createFromParcel(Parcel source) {
                return new IntimacyInfoBean(source);
            }

            @Override
            public IntimacyInfoBean[] newArray(int size) {
                return new IntimacyInfoBean[size];
            }
        };

        public String getUser_id() {
            return user_id;
        }

        public void setUser_id(String user_id) {
            this.user_id = user_id;
        }

        public String getIntimacy() {
            return intimacy;
        }

        public void setIntimacy(String intimacy) {
            this.intimacy = intimacy;
        }

    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.intimacy_info);
    }

    public HnRoomPattedValueBean() {
    }

    protected HnRoomPattedValueBean(Parcel in) {
        this.intimacy_info = in.createTypedArrayList(IntimacyInfoBean.CREATOR);
    }

    public static final Creator<HnRoomPattedValueBean> CREATOR = new Creator<HnRoomPattedValueBean>() {
        @Override
        public HnRoomPattedValueBean createFromParcel(Parcel source) {
            return new HnRoomPattedValueBean(source);
        }

        @Override
        public HnRoomPattedValueBean[] newArray(int size) {
            return new HnRoomPattedValueBean[size];
        }
    };
}
