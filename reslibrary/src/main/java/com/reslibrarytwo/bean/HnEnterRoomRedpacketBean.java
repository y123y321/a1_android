package com.reslibrarytwo.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

import java.io.Serializable;

public class HnEnterRoomRedpacketBean implements Parcelable {


    /**
     * data : {"t_id":"6","user_id":"307","content":"1","room_id":"33","get_type":"all","list_count":"4","create_time":"1","duraiont_time":"-1592383826","state":"normal"}
     * dataCount : 2
     */

    private DataBean data;
    private int dataCount=0;

    public DataBean getData() {
        return data;
    }

    public void setData(DataBean data) {
        this.data = data;
    }

    public int getDataCount() {
        if(dataCount<0)dataCount=0;
        return dataCount;
    }
    public String getRecpacketCount() {
        if(dataCount<0)return "0";
        if(dataCount>10)return "10+";
            return dataCount+"";
    }

    public void setDataCount(int dataCount) {
        if(dataCount<0)dataCount=0;
        this.dataCount = dataCount;
    }

    public static class DataBean implements Parcelable{
        /**
         * t_id : 6
         * user_id : 307
         * content : 1
         * room_id : 33
         * get_type : all
         * list_count : 4
         * create_time : 1
         * duraiont_time : -1592383826
         * state : normal
         */

        private String t_id;
        private String user_id;
        private String user_nickname;
        private HnColorfulNicknameBean user_colorful_nickname;
        private String user_avatar;
        private String content;
        private String room_id;
        private String get_type;
        private String redpacketType;
        private String redpacketMsg;
        private String list_count;
        private String create_time;
        private String duraiont_time="0";
        private int residueTime=0;
        private String state;

        public int getResidueTime() {
            return residueTime;
        }

        public void setResidueTime(int residueTime) {
            this.residueTime = residueTime;
        }

        public String getRedpacketMsg() {
            return redpacketMsg;
        }

        public void setRedpacketMsg(String redpacketMsg) {
            this.redpacketMsg = redpacketMsg;
        }

        public String getRedpacketType() {
            return redpacketType;
        }

        public void setRedpacketType(String redpacketType) {
            this.redpacketType = redpacketType;
        }

        public boolean havaRedpacket(){
            if(TextUtils.isEmpty(t_id)||"0".equals(t_id)){
                return false;
            }return true;
        }
        public  String getUserNameMaxLength() {
            if ( !TextUtils.isEmpty(user_nickname)) {
                if (user_nickname.length() > 6) {
                    return user_nickname.substring(0, 5) + "...";
                }
                return user_nickname;
            } else {
                return "";
            }
        }
        public String getUser_nickname() {
            if(TextUtils.isEmpty(user_nickname))return "";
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
            if(TextUtils.isEmpty(user_avatar))return "";
            return user_avatar;
        }

        public void setUser_avatar(String user_avatar) {
            this.user_avatar = user_avatar;
        }

        public String getT_id() {
            return t_id;
        }

        public void setT_id(String t_id) {
            this.t_id = t_id;
        }

        public String getUser_id() {
            return user_id;
        }

        public void setUser_id(String user_id) {
            this.user_id = user_id;
        }

        public String getContent() {
            if(TextUtils.isEmpty(content))return "";
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public String getRoom_id() {
            return room_id;
        }

        public void setRoom_id(String room_id) {
            this.room_id = room_id;
        }

        public String getGet_type() {
            return get_type;
        }

        public void setGet_type(String get_type) {
            this.get_type = get_type;
        }

        public String getList_count() {
            return list_count;
        }

        public void setList_count(String list_count) {
            this.list_count = list_count;
        }

        public String getCreate_time() {
            return create_time;
        }

        public void setCreate_time(String create_time) {
            this.create_time = create_time;
        }

        public String getDuraiont_time() {
            return duraiont_time;
        }

        public void setDuraiont_time(String duraiont_time) {
            this.duraiont_time = duraiont_time;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        @Override
        public int describeContents() {
            return 0;
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.t_id);
            dest.writeString(this.user_id);
            dest.writeString(this.user_nickname);
            dest.writeSerializable(user_colorful_nickname);
            dest.writeString(this.user_avatar);
            dest.writeString(this.content);
            dest.writeString(this.room_id);
            dest.writeString(this.get_type);
            dest.writeString(this.redpacketType);
            dest.writeString(this.redpacketMsg);
            dest.writeString(this.list_count);
            dest.writeString(this.create_time);
            dest.writeString(this.duraiont_time);
            dest.writeInt(this.residueTime);
            dest.writeString(this.state);
        }

        public DataBean() {
        }

        protected DataBean(Parcel in) {
            this.t_id = in.readString();
            this.user_id = in.readString();
            this.user_nickname = in.readString();
            user_colorful_nickname = (HnColorfulNicknameBean) in.readSerializable();
            this.user_avatar = in.readString();
            this.content = in.readString();
            this.room_id = in.readString();
            this.get_type = in.readString();
            this.redpacketType = in.readString();
            this.redpacketMsg = in.readString();
            this.list_count = in.readString();
            this.create_time = in.readString();
            this.duraiont_time = in.readString();
            this.residueTime = in.readInt();
            this.state = in.readString();
        }

        public static final Creator<DataBean> CREATOR = new Creator<DataBean>() {
            @Override
            public DataBean createFromParcel(Parcel source) {
                return new DataBean(source);
            }

            @Override
            public DataBean[] newArray(int size) {
                return new DataBean[size];
            }
        };
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.data, flags);
        dest.writeInt(this.dataCount);
    }

    public HnEnterRoomRedpacketBean() {
    }

    protected HnEnterRoomRedpacketBean(Parcel in) {
        this.data = in.readParcelable(DataBean.class.getClassLoader());
        this.dataCount = in.readInt();
    }

    public static final Creator<HnEnterRoomRedpacketBean> CREATOR = new Creator<HnEnterRoomRedpacketBean>() {
        @Override
        public HnEnterRoomRedpacketBean createFromParcel(Parcel source) {
            return new HnEnterRoomRedpacketBean(source);
        }

        @Override
        public HnEnterRoomRedpacketBean[] newArray(int size) {
            return new HnEnterRoomRedpacketBean[size];
        }
    };
}
