package com.yuyin.live.room.entity;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.List;

public class HnRoomRecommendDailyBean implements Parcelable {

    /**
     * d : {"list":[{"room_id":"195","room_name":"鹤岗的卡咪龟的房间","room_cover":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_nickname":"鹤岗的卡咪龟","user_gender":"male"},{"room_id":"20","room_name":"锦州的小颜的房间","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20201118/1605680199752705.png","user_nickname":"40","user_gender":"female"},{"room_id":"120","room_name":"🍓🍓的房间","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/2020/10/21/1603265843508.png","user_nickname":"487","user_gender":"female"}]}
     */

    private DBean d;

    protected HnRoomRecommendDailyBean(Parcel in) {
        d = in.readParcelable(DBean.class.getClassLoader());
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(d, flags);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<HnRoomRecommendDailyBean> CREATOR = new Creator<HnRoomRecommendDailyBean>() {
        @Override
        public HnRoomRecommendDailyBean createFromParcel(Parcel in) {
            return new HnRoomRecommendDailyBean(in);
        }

        @Override
        public HnRoomRecommendDailyBean[] newArray(int size) {
            return new HnRoomRecommendDailyBean[size];
        }
    };

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean implements Parcelable {
        private List<ListBean> list;

        protected DBean(Parcel in) {
            list = in.createTypedArrayList(ListBean.CREATOR);
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeTypedList(list);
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

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean implements Parcelable {
            /**
             * room_id : 195
             * room_name : 鹤岗的卡咪龟的房间
             * room_cover : https://tiantong-1259630769.image.myqcloud.com/static/sex1.png
             * user_nickname : 鹤岗的卡咪龟
             * user_gender : male
             */

            private String room_id;
            private String room_name;
            private String room_cover;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_gender;

            protected ListBean(Parcel in) {
                room_id = in.readString();
                room_name = in.readString();
                room_cover = in.readString();
                user_nickname = in.readString();
                user_colorful_nickname = (HnColorfulNicknameBean) in.readSerializable();
                user_gender = in.readString();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(room_id);
                dest.writeString(room_name);
                dest.writeString(room_cover);
                dest.writeString(user_nickname);
                dest.writeSerializable(user_colorful_nickname);
                dest.writeString(user_gender);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<ListBean> CREATOR = new Creator<ListBean>() {
                @Override
                public ListBean createFromParcel(Parcel in) {
                    return new ListBean(in);
                }

                @Override
                public ListBean[] newArray(int size) {
                    return new ListBean[size];
                }
            };

            public String getRoom_id() {
                return room_id;
            }

            public void setRoom_id(String room_id) {
                this.room_id = room_id;
            }

            public String getRoom_name() {
                return room_name;
            }

            public void setRoom_name(String room_name) {
                this.room_name = room_name;
            }

            public String getRoom_cover() {
                return room_cover;
            }

            public void setRoom_cover(String room_cover) {
                this.room_cover = room_cover;
            }

            public String getUser_nickname() {
                return user_nickname;
            }

            public void setUser_nickname(String user_nickname) {
                this.user_nickname = user_nickname;
            }

            public HnColorfulNicknameBean getUser_colorful_nickname() {
                return user_colorful_nickname;
            }

            public void setUser_colorful_nickname(HnColorfulNicknameBean user_colorful_nickname) {
                this.user_colorful_nickname = user_colorful_nickname;
            }

            public String getUser_gender() {
                return user_gender;
            }

            public void setUser_gender(String user_gender) {
                this.user_gender = user_gender;
            }
        }
    }
}
