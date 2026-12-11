package com.reslibrarytwo.bean;

import android.os.Parcel;
import android.os.Parcelable;

public class HnRoomWelcomeUserBean implements Parcelable {


    /**
     * user_id : 12
     * user_nickname : 小助手
     * user_avatar : https://lebolive-1255651273.image.myqcloud.com/image/2019/07/17/0f2b68172c.jpg
     * user_title_source :
     * user_gender : female
     * user_rich_level : 1
     * user_role_flg : N
     * user_show_new : N
     * user_radio_guard_top_flg :
     * user_number : 66703999
     * user_charm_level : 13
     * user_nobility_source :
     */

    private String user_id;
    private String user_nickname;
    private HnColorfulNicknameBean user_colorful_nickname;
    private String user_avatar;
    private String user_title_source;
    private String user_gender;
    private String user_rich_level;
    private String user_role_flg;
    private String user_show_new;
    private String user_agent_category;//渠道 1 2 3
    private String user_radio_guard_top_flg;
    private String user_number;
    private String user_charm_level;
    private String user_nobility_source;

    public String getUser_agent_category() {
        return user_agent_category;
    }

    public void setUser_agent_category(String user_agent_category) {
        this.user_agent_category = user_agent_category;
    }

    public String getUser_id() {
        return user_id;
    }

    public void setUser_id(String user_id) {
        this.user_id = user_id;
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

    public String getUser_title_source() {
        return user_title_source;
    }

    public void setUser_title_source(String user_title_source) {
        this.user_title_source = user_title_source;
    }

    public String getUser_gender() {
        return user_gender;
    }

    public void setUser_gender(String user_gender) {
        this.user_gender = user_gender;
    }

    public String getUser_rich_level() {
        return user_rich_level;
    }

    public void setUser_rich_level(String user_rich_level) {
        this.user_rich_level = user_rich_level;
    }

    public String getUser_role_flg() {
        return user_role_flg;
    }
    public boolean getUserShowNew() {
        if ("Y".equals(user_show_new))
            return true;
        return false;
    }
    public void setUser_role_flg(String user_role_flg) {
        this.user_role_flg = user_role_flg;
    }

    public String getUser_show_new() {
        return user_show_new;
    }

    public void setUser_show_new(String user_show_new) {
        this.user_show_new = user_show_new;
    }

    public String getUser_radio_guard_top_flg() {
        return user_radio_guard_top_flg;
    }

    public void setUser_radio_guard_top_flg(String user_radio_guard_top_flg) {
        this.user_radio_guard_top_flg = user_radio_guard_top_flg;
    }

    public String getUser_number() {
        return user_number;
    }

    public void setUser_number(String user_number) {
        this.user_number = user_number;
    }

    public String getUser_charm_level() {
        return user_charm_level;
    }

    public void setUser_charm_level(String user_charm_level) {
        this.user_charm_level = user_charm_level;
    }

    public String getUser_nobility_source() {
        return user_nobility_source;
    }

    public void setUser_nobility_source(String user_nobility_source) {
        this.user_nobility_source = user_nobility_source;
    }


    private String user_bubble_source;

    public String getUser_bubble_source() {
        return user_bubble_source;
    }

    public void setUser_bubble_source(String user_bubble_source) {
        this.user_bubble_source = user_bubble_source;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.user_id);
        dest.writeString(this.user_nickname);
        dest.writeSerializable(user_colorful_nickname);
        dest.writeString(this.user_avatar);
        dest.writeString(this.user_title_source);
        dest.writeString(this.user_gender);
        dest.writeString(this.user_rich_level);
        dest.writeString(this.user_role_flg);
        dest.writeString(this.user_show_new);
        dest.writeString(this.user_radio_guard_top_flg);
        dest.writeString(this.user_number);
        dest.writeString(this.user_charm_level);
        dest.writeString(this.user_nobility_source);
        dest.writeString(this.user_bubble_source);
    }

    public HnRoomWelcomeUserBean() {
    }

    protected HnRoomWelcomeUserBean(Parcel in) {
        this.user_id = in.readString();
        this.user_nickname = in.readString();
        user_colorful_nickname = (HnColorfulNicknameBean) in.readSerializable();
        this.user_avatar = in.readString();
        this.user_title_source = in.readString();
        this.user_gender = in.readString();
        this.user_rich_level = in.readString();
        this.user_role_flg = in.readString();
        this.user_show_new = in.readString();
        this.user_radio_guard_top_flg = in.readString();
        this.user_number = in.readString();
        this.user_charm_level = in.readString();
        this.user_nobility_source = in.readString();
        this.user_bubble_source = in.readString();
    }

    public static final Creator<HnRoomWelcomeUserBean> CREATOR = new Creator<HnRoomWelcomeUserBean>() {
        @Override
        public HnRoomWelcomeUserBean createFromParcel(Parcel source) {
            return new HnRoomWelcomeUserBean(source);
        }

        @Override
        public HnRoomWelcomeUserBean[] newArray(int size) {
            return new HnRoomWelcomeUserBean[size];
        }
    };
}
