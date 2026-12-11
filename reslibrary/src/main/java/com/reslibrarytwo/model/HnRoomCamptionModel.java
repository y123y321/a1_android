package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.List;

//房间冠名信息
public class HnRoomCamptionModel extends BaseResponseModel implements Parcelable {


    /**
     * d : {"row":[{"user_id":"485","user_number":"66766554","user_nickname":"485","user_avatar":"http://thirdqq.qlogo.cn/g?b=oidb&amp;k=K3vacCLEBnFTcAPut39kSw&amp;s=100&amp;t=1596598495","rank_score":"14832","naming_status":"N"}]}
     */

    private DBean d;

    protected HnRoomCamptionModel(Parcel in) {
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

    public static final Creator<HnRoomCamptionModel> CREATOR = new Creator<HnRoomCamptionModel>() {
        @Override
        public HnRoomCamptionModel createFromParcel(Parcel in) {
            return new HnRoomCamptionModel(in);
        }

        @Override
        public HnRoomCamptionModel[] newArray(int size) {
            return new HnRoomCamptionModel[size];
        }
    };

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean implements Parcelable {
        private List<RowBean> row;

        protected DBean(Parcel in) {
            row = in.createTypedArrayList(RowBean.CREATOR);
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

        public List<RowBean> getRow() {
            return row;
        }

        public void setRow(List<RowBean> row) {
            this.row = row;
        }

        @Override
        public int describeContents() {
            return 0;
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeTypedList(row);
        }

        public static class RowBean implements Parcelable{
            /**
             * user_id : 485
             * user_number : 66766554
             * user_nickname : 485
             * user_avatar : http://thirdqq.qlogo.cn/g?b=oidb&amp;k=K3vacCLEBnFTcAPut39kSw&amp;s=100&amp;t=1596598495
             * rank_score : 14832
             * naming_status : N
             */

            private String user_id;
            private String user_number;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String rank_score;
            private String naming_status;

            protected RowBean(Parcel in) {
                user_id = in.readString();
                user_number = in.readString();
                user_nickname = in.readString();
                user_colorful_nickname = (HnColorfulNicknameBean) in.readSerializable();
                user_avatar = in.readString();
                rank_score = in.readString();
                naming_status = in.readString();
            }

            public static final Creator<RowBean> CREATOR = new Creator<RowBean>() {
                @Override
                public RowBean createFromParcel(Parcel in) {
                    return new RowBean(in);
                }

                @Override
                public RowBean[] newArray(int size) {
                    return new RowBean[size];
                }
            };

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getUser_number() {
                return user_number;
            }

            public void setUser_number(String user_number) {
                this.user_number = user_number;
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

            public String getUser_avatar() {
                return user_avatar;
            }

            public void setUser_avatar(String user_avatar) {
                this.user_avatar = user_avatar;
            }

            public String getRank_score() {
                return rank_score;
            }

            public void setRank_score(String rank_score) {
                this.rank_score = rank_score;
            }

            public String getNaming_status() {
                return naming_status;
            }

            public void setNaming_status(String naming_status) {
                this.naming_status = naming_status;
            }

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(user_id);
                dest.writeString(user_number);
                dest.writeString(user_nickname);
                dest.writeSerializable(user_colorful_nickname);
                dest.writeString(user_avatar);
                dest.writeString(rank_score);
                dest.writeString(naming_status);
            }
        }
    }
}
