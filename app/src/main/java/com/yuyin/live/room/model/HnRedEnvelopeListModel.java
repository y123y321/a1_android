package com.yuyin.live.room.model;

import android.os.Parcel;
import android.os.Parcelable;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.List;

public class HnRedEnvelopeListModel extends BaseResponseModel {

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        ///红包数量
        private Integer  red_number;

        public Integer getRed_number() {
            return red_number;
        }

        public void setRed_number(Integer red_number) {
            this.red_number = red_number;
        }

        private List<HnRedEnvelopeListModel.DBean.ListBean> list;

        public List<HnRedEnvelopeListModel.DBean.ListBean> getList() {
            return list;
        }

        public void setList(List<HnRedEnvelopeListModel.DBean.ListBean> list) {
            this.list = list;
        }

        public static class ListBean implements Parcelable {

            ///房间ID
            private String room_id;
            ///房间封面图
            private String room_cover;
            ///房间名
            private String room_name;
            ///红包数量
            private String red_number;
            ///描述
            private String red_des;

            protected ListBean(Parcel in) {
                room_id = in.readString();
                room_cover = in.readString();
                room_name = in.readString();
                red_number = in.readString();
                red_des = in.readString();
            }

            public static final Creator<HnRedEnvelopeListModel.DBean.ListBean> CREATOR = new Creator<HnRedEnvelopeListModel.DBean.ListBean>() {
                @Override
                public HnRedEnvelopeListModel.DBean.ListBean createFromParcel(Parcel in) {
                    return new HnRedEnvelopeListModel.DBean.ListBean(in);
                }

                @Override
                public HnRedEnvelopeListModel.DBean.ListBean[] newArray(int size) {
                    return new HnRedEnvelopeListModel.DBean.ListBean[size];
                }
            };

            public String getRoom_id() {
                return room_id;
            }

            public void setRoom_id(String room_id) {
                this.room_id = room_id;
            }

            public String getRoom_cover() {
                return room_cover;
            }

            public void setRoom_cover(String room_cover) {
                this.room_cover = room_cover;
            }

            public String getRoom_name() {
                return room_name;
            }

            public void setRoom_name(String room_name) {
                this.room_name = room_name;
            }

            public String getRed_number() {
                return red_number;
            }

            public void setRed_number(String red_number) {
                this.red_number = red_number;
            }

            public String getRed_des() {
                return red_des;
            }

            public void setRed_des(String red_des) {
                this.red_des = red_des;
            }

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(room_id);
                dest.writeString(room_cover);
                dest.writeString(room_name);
                dest.writeString(red_number);
                dest.writeString(red_des);
            }
        }
    }
}
