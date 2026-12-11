package com.yuyin.live.room.entity;

import android.os.Parcel;
import android.os.Parcelable;

import com.yuyin.live.room.model.BidingSet;

import java.util.List;

public class BidingMsgBean {
    private String type;
    private DataBean data;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public DataBean getData() {
        return data;
    }

    public void setData(DataBean data) {
        this.data = data;
    }

    public static class DataBean {
        private String room_id;
        private String room_step;
        private BidingSet biding_set;
        private String duration;
        private BindInfo bind_info;

        public String getRoom_id() {
            return room_id;
        }

        public void setRoom_id(String room_id) {
            this.room_id = room_id;
        }

        public String getRoom_step() {
            return room_step;
        }

        public void setRoom_step(String room_step) {
            this.room_step = room_step;
        }

        public BidingSet getBiding_set() {
            return biding_set;
        }

        public void setBiding_set(BidingSet biding_set) {
            this.biding_set = biding_set;
        }

        public String getDuration() {
            return duration;
        }

        public void setDuration(String duration) {
            this.duration = duration;
        }

        public BindInfo getBind_info() {
            return bind_info;
        }

        public void setBind_info(BindInfo bind_info) {
            this.bind_info = bind_info;
        }
    }

    public static class BindInfo implements Parcelable {
        private List<User> users;
        private RelationInfo relationship_info;

        protected BindInfo(Parcel in) {
            users = in.createTypedArrayList(User.CREATOR);
            relationship_info = in.readParcelable(RelationInfo.class.getClassLoader());
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeTypedList(users);
            dest.writeParcelable(relationship_info, flags);
        }

        @Override
        public int describeContents() {
            return 0;
        }

        public static final Creator<BindInfo> CREATOR = new Creator<BindInfo>() {
            @Override
            public BindInfo createFromParcel(Parcel in) {
                return new BindInfo(in);
            }

            @Override
            public BindInfo[] newArray(int size) {
                return new BindInfo[size];
            }
        };

        public List<User> getUsers() {
            return users;
        }

        public void setUsers(List<User> users) {
            this.users = users;
        }

        public RelationInfo getRelationship_info() {
            return relationship_info;
        }

        public void setRelationship_info(RelationInfo relationship_info) {
            this.relationship_info = relationship_info;
        }
    }

    public static class User implements Parcelable {
        private String user_id;
        private String avatar;
        private String nickname;

        protected User(Parcel in) {
            user_id = in.readString();
            avatar = in.readString();
            nickname = in.readString();
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(user_id);
            dest.writeString(avatar);
            dest.writeString(nickname);
        }

        @Override
        public int describeContents() {
            return 0;
        }

        public static final Creator<User> CREATOR = new Creator<User>() {
            @Override
            public User createFromParcel(Parcel in) {
                return new User(in);
            }

            @Override
            public User[] newArray(int size) {
                return new User[size];
            }
        };

        public String getUser_id() {
            return user_id;
        }

        public void setUser_id(String user_id) {
            this.user_id = user_id;
        }

        public String getAvatar() {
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

    public static class RelationInfo implements Parcelable {
        private String intimate_value;
        private String relation_name;
        private String add_days;

        protected RelationInfo(Parcel in) {
            intimate_value = in.readString();
            relation_name = in.readString();
            add_days = in.readString();
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(intimate_value);
            dest.writeString(relation_name);
            dest.writeString(add_days);
        }

        @Override
        public int describeContents() {
            return 0;
        }

        public static final Creator<RelationInfo> CREATOR = new Creator<RelationInfo>() {
            @Override
            public RelationInfo createFromParcel(Parcel in) {
                return new RelationInfo(in);
            }

            @Override
            public RelationInfo[] newArray(int size) {
                return new RelationInfo[size];
            }
        };

        public String getAdd_days() {
            return add_days;
        }

        public void setAdd_days(String add_days) {
            this.add_days = add_days;
        }

        public String getRelation_name() {
            return relation_name;
        }

        public void setRelation_name(String relation_name) {
            this.relation_name = relation_name;
        }

        public String getIntimate_value() {
            return intimate_value;
        }

        public void setIntimate_value(String intimate_value) {
            this.intimate_value = intimate_value;
        }
    }
}
