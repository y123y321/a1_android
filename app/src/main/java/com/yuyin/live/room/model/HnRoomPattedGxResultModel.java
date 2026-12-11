package com.yuyin.live.room.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.List;

public class HnRoomPattedGxResultModel  extends BaseResponseModel {


    private Dbean d;

    public Dbean getD() {
        return d;
    }

    public void setD(Dbean d) {
        this.d = d;
    }

    public static class Dbean implements Parcelable {
        private List<UsersBean> users;
        private RelationshipInfoBean relationship_info;

        public List<UsersBean> getUsers() {
            return users;
        }

        public void setUsers(List<UsersBean> users) {
            this.users = users;
        }

        public RelationshipInfoBean getRelationship_info() {
            return relationship_info;
        }

        public void setRelationship_info(RelationshipInfoBean relationship_info) {
            this.relationship_info = relationship_info;
        }

        public static class RelationshipInfoBean implements Parcelable{
            private int intimate_value;
            private String relation_name;
            private String add_days;

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeInt(this.intimate_value);
                dest.writeString(this.relation_name);
                dest.writeString(this.add_days);
            }

            public RelationshipInfoBean() {
            }

            protected RelationshipInfoBean(Parcel in) {
                this.intimate_value = in.readInt();
                this.relation_name = in.readString();
                this.add_days = in.readString();
            }

            public static final Creator<RelationshipInfoBean> CREATOR = new Creator<RelationshipInfoBean>() {
                @Override
                public RelationshipInfoBean createFromParcel(Parcel source) {
                    return new RelationshipInfoBean(source);
                }

                @Override
                public RelationshipInfoBean[] newArray(int size) {
                    return new RelationshipInfoBean[size];
                }
            };

            public int getIntimate_value() {
                return intimate_value;
            }

            public void setIntimate_value(int intimate_value) {
                this.intimate_value = intimate_value;
            }

            public String getRelation_name() {
                return relation_name;
            }

            public void setRelation_name(String relation_name) {
                this.relation_name = relation_name;
            }

            public String getAdd_days() {
                return add_days;
            }

            public void setAdd_days(String add_days) {
                this.add_days = add_days;
            }
        }

        public static class UsersBean implements Parcelable{
            private String userId;
            private String avatar;
            private String nickname;

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.userId);
                dest.writeString(this.avatar);
                dest.writeString(this.nickname);
            }

            public UsersBean() {
            }

            protected UsersBean(Parcel in) {
                this.userId = in.readString();
                this.avatar = in.readString();
                this.nickname = in.readString();
            }

            public static final Creator<UsersBean> CREATOR = new Creator<UsersBean>() {
                @Override
                public UsersBean createFromParcel(Parcel source) {
                    return new UsersBean(source);
                }

                @Override
                public UsersBean[] newArray(int size) {
                    return new UsersBean[size];
                }
            };

            public String getUserId() {
                return userId;
            }

            public void setUserId(String userId) {
                this.userId = userId;
            }

            public String getAvatar() {
                if(TextUtils.isEmpty(avatar))avatar="https://voicefiles.yushangls.top/image/20240713/1720864459371171.png";
                return avatar;
            }

            public void setAvatar(String avatar) {
                this.avatar = avatar;
            }

            public String getNickname() {
                return nickname;
            }

            public void setNickname(String nickname) {
                this.nickname = nickname;
            }
        }

        @Override
        public int describeContents() {
            return 0;
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeTypedList(this.users);
            dest.writeParcelable(this.relationship_info, flags);
        }

        public Dbean() {
        }

        protected Dbean(Parcel in) {
            this.users = in.createTypedArrayList(UsersBean.CREATOR);
            this.relationship_info = in.readParcelable(RelationshipInfoBean.class.getClassLoader());
        }

        public static final Creator<Dbean> CREATOR = new Creator<Dbean>() {
            @Override
            public Dbean createFromParcel(Parcel source) {
                return new Dbean(source);
            }

            @Override
            public Dbean[] newArray(int size) {
                return new Dbean[size];
            }
        };
    }
}
