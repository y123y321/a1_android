package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.os.Parcel;
import android.os.Parcelable;

public class HnBroadCastModel implements Parcelable {

    /**
     * user_id : 429
     * user_number : 66666666
     * user_nickname : 别偷我头像
     * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif
     * user_gender : male
     * room_id : 109
     * content : 这是一条全服广播
     * send_time : 1624330239
     * remove_time : 1624330239
     * duration : 600
     * protection_duration : 10
     */

    private String id;
    private String user_id;
    private String user_number;
    private String user_nickname;
    private HnColorfulNicknameBean user_colorful_nickname;
    private String user_avatar;
    private String user_gender;
    private String room_id;
    private String content;
    private String send_time;
    private String remove_time;
    private String duration;
    private String protection_duration;
    private String coin;
    private String is_last_month_super_user;

    protected HnBroadCastModel(Parcel in) {
        id = in.readString();
        user_id = in.readString();
        user_number = in.readString();
        user_nickname = in.readString();
        user_colorful_nickname = (HnColorfulNicknameBean) in.readSerializable();
        user_avatar = in.readString();
        user_gender = in.readString();
        room_id = in.readString();
        content = in.readString();
        send_time = in.readString();
        remove_time = in.readString();
        duration = in.readString();
        protection_duration = in.readString();
        coin = in.readString();
        is_last_month_super_user = in.readString();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(id);
        dest.writeString(user_id);
        dest.writeString(user_number);
        dest.writeString(user_nickname);
        dest.writeSerializable(user_colorful_nickname);
        dest.writeString(user_avatar);
        dest.writeString(user_gender);
        dest.writeString(room_id);
        dest.writeString(content);
        dest.writeString(send_time);
        dest.writeString(remove_time);
        dest.writeString(duration);
        dest.writeString(protection_duration);
        dest.writeString(coin);
        dest.writeString(is_last_month_super_user);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<HnBroadCastModel> CREATOR = new Creator<HnBroadCastModel>() {
        @Override
        public HnBroadCastModel createFromParcel(Parcel in) {
            return new HnBroadCastModel(in);
        }

        @Override
        public HnBroadCastModel[] newArray(int size) {
            return new HnBroadCastModel[size];
        }
    };

    public String getIs_last_month_super_user() {
        return is_last_month_super_user;
    }

    public void setIs_last_month_super_user(String is_last_month_super_user) {
        this.is_last_month_super_user = is_last_month_super_user;
    }

    public String getCoin() {
        return coin;
    }

    public void setCoin(String coin) {
        this.coin = coin;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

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

    public String getUser_gender() {
        return user_gender;
    }

    public void setUser_gender(String user_gender) {
        this.user_gender = user_gender;
    }

    public String getRoom_id() {
        return room_id;
    }

    public void setRoom_id(String room_id) {
        this.room_id = room_id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getSend_time() {
        return send_time;
    }

    public void setSend_time(String send_time) {
        this.send_time = send_time;
    }

    public String getRemove_time() {
        return remove_time;
    }

    public void setRemove_time(String remove_time) {
        this.remove_time = remove_time;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getProtection_duration() {
        return protection_duration;
    }

    public void setProtection_duration(String protection_duration) {
        this.protection_duration = protection_duration;
    }

}
