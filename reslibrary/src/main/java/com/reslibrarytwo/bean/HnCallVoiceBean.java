package com.reslibrarytwo.bean;

import android.os.Parcel;
import android.os.Parcelable;

public class HnCallVoiceBean implements Parcelable {

    public static final String CALL_WAIT = "wait";//等待接听
    public static final String CALL_ING = "call";//通话中
    public static final String CALL_STOP = "stop";//挂断

    /**
     * call_id : 2
     * sender_match_user : {"user_id":"18","user_name":"18","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/05/21/1558404577974.png","user_gender":"female"}
     * recipient_match_user : {"user_id":"14","user_name":"14","user_avatar":"https://c-ssl.duitang.com/uploads/item/201912/19/20191219191743_hvyyu.gif","user_gender":"female"}
     * remind : 为了维护良好的绿色交友平台，严禁挑逗、性暗示
     */

    private String call_id;
    private UserBean sender_match_user;
    private UserBean recipient_match_user;
    private String remind;
    private long duration;
    private String call;

    private String status;//状态，call：通话中，wait：等待接听

    public HnCallVoiceBean() {
    }

    protected HnCallVoiceBean(Parcel in) {
        call_id = in.readString();
        sender_match_user = in.readParcelable(UserBean.class.getClassLoader());
        recipient_match_user = in.readParcelable(UserBean.class.getClassLoader());
        remind = in.readString();
        duration = in.readLong();
        call = in.readString();
        status = in.readString();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(call_id);
        dest.writeParcelable(sender_match_user, flags);
        dest.writeParcelable(recipient_match_user, flags);
        dest.writeString(remind);
        dest.writeLong(duration);
        dest.writeString(call);
        dest.writeString(status);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<HnCallVoiceBean> CREATOR = new Creator<HnCallVoiceBean>() {
        @Override
        public HnCallVoiceBean createFromParcel(Parcel in) {
            return new HnCallVoiceBean(in);
        }

        @Override
        public HnCallVoiceBean[] newArray(int size) {
            return new HnCallVoiceBean[size];
        }
    };

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public long getDuration() {
        return duration;
    }

    public void setDuration(long duration) {
        this.duration = duration;
    }

    public String getCall() {
        return call;
    }

    public void setCall(String call) {
        this.call = call;
    }

    public String getCall_id() {
        return call_id;
    }

    public void setCall_id(String call_id) {
        this.call_id = call_id;
    }

    public UserBean getSender_match_user() {
        return sender_match_user;
    }

    public void setSender_match_user(UserBean sender_match_user) {
        this.sender_match_user = sender_match_user;
    }

    public UserBean getRecipient_match_user() {
        return recipient_match_user;
    }

    public void setRecipient_match_user(UserBean recipient_match_user) {
        this.recipient_match_user = recipient_match_user;
    }

    public String getRemind() {
        return remind;
    }

    public void setRemind(String remind) {
        this.remind = remind;
    }

    public static class UserBean implements Parcelable{
        /**
         * user_id : 18
         * user_name : 18
         * user_avatar : https://lebolive-1255651273.image.myqcloud.com/image/2019/05/21/1558404577974.png
         * user_gender : female
         */

        private String user_id;
        private String user_name;
        private String user_avatar;
        private String user_gender;

        public String getUser_id() {
            return user_id;
        }

        public void setUser_id(String user_id) {
            this.user_id = user_id;
        }

        public String getUser_name() {
            return user_name;
        }

        public void setUser_name(String user_name) {
            this.user_name = user_name;
        }

        public String getUser_avatar() {
            return user_avatar;
        }

        public void setUser_avatar(String user_avatar) {
            this.user_avatar = user_avatar;
        }

        public String getUser_gender() {
            return user_gender;
        }

        public void setUser_gender(String user_gender) {
            this.user_gender = user_gender;
        }

        @Override
        public int describeContents() {
            return 0;
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.user_id);
            dest.writeString(this.user_name);
            dest.writeString(this.user_avatar);
            dest.writeString(this.user_gender);
        }

        public UserBean() {
        }

        protected UserBean(Parcel in) {
            this.user_id = in.readString();
            this.user_name = in.readString();
            this.user_avatar = in.readString();
            this.user_gender = in.readString();
        }

        public static final Creator<UserBean> CREATOR = new Creator<UserBean>() {
            @Override
            public UserBean createFromParcel(Parcel source) {
                return new UserBean(source);
            }

            @Override
            public UserBean[] newArray(int size) {
                return new UserBean[size];
            }
        };
    }


}
