package com.yuyin.live.live.bean;

import android.os.Parcel;
import android.os.Parcelable;

import com.reslibrarytwo.model.BaseResponseModel;

public class HnLiveRoomEndModel extends BaseResponseModel implements Parcelable  {


    /**
     * d : {"live_duration":105,"live_room_total_dot":"0.00","live_room_total_enter_user_number":"0","live_room_new_fans_number":"0"}
     */

    private DBean d;

    protected HnLiveRoomEndModel(Parcel in) {
        d = in.readParcelable(DBean.class.getClassLoader());
    }

    public static final Creator<HnLiveRoomEndModel> CREATOR = new Creator<HnLiveRoomEndModel>() {
        @Override
        public HnLiveRoomEndModel createFromParcel(Parcel in) {
            return new HnLiveRoomEndModel(in);
        }

        @Override
        public HnLiveRoomEndModel[] newArray(int size) {
            return new HnLiveRoomEndModel[size];
        }
    };

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(d, flags);
    }

    public static class DBean implements Parcelable {
        /**
         * live_duration : 105
         * live_room_total_dot : 0.00
         * live_room_total_enter_user_number : 0
         * live_room_new_fans_number : 0
         */

        private int live_duration;
        private String live_room_total_dot;
        private String live_room_total_coin;
        private String live_room_total_enter_user_number;
        private String live_room_new_fans_number;
        private String fans_group_num;

        protected DBean(Parcel in) {
            live_duration = in.readInt();
            live_room_total_dot = in.readString();
            live_room_total_coin = in.readString();
            live_room_total_enter_user_number = in.readString();
            live_room_new_fans_number = in.readString();
            fans_group_num = in.readString();
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(live_duration);
            dest.writeString(live_room_total_dot);
            dest.writeString(live_room_total_coin);
            dest.writeString(live_room_total_enter_user_number);
            dest.writeString(live_room_new_fans_number);
            dest.writeString(fans_group_num);
        }

        @Override
        public int describeContents() {
            return 0;
        }

        public static final Creator<DBean> CREATOR = new Creator<DBean>() {
            @Override
            public DBean createFromParcel(Parcel in) {
                return new DBean(in);
            }

            @Override
            public DBean[] newArray(int size) {
                return new DBean[size];
            }
        };

        public String getFans_group_num() {
            return fans_group_num;
        }

        public void setFans_group_num(String fans_group_num) {
            this.fans_group_num = fans_group_num;
        }

        public int getLive_duration() {
            return live_duration;
        }

        public void setLive_duration(int live_duration) {
            this.live_duration = live_duration;
        }

        public String getLive_room_total_dot() {
            return live_room_total_dot;
        }

        public void setLive_room_total_dot(String live_room_total_dot) {
            this.live_room_total_dot = live_room_total_dot;
        }

        public String getLive_room_total_coin() {
            return live_room_total_coin;
        }

        public void setLive_room_total_coin(String live_room_total_coin) {
            this.live_room_total_coin = live_room_total_coin;
        }

        public String getLive_room_total_enter_user_number() {
            return live_room_total_enter_user_number;
        }

        public void setLive_room_total_enter_user_number(String live_room_total_enter_user_number) {
            this.live_room_total_enter_user_number = live_room_total_enter_user_number;
        }

        public String getLive_room_new_fans_number() {
            return live_room_new_fans_number;
        }

        public void setLive_room_new_fans_number(String live_room_new_fans_number) {
            this.live_room_new_fans_number = live_room_new_fans_number;
        }
    }
}
