package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.text.TextUtils;

public class HnRoomIntimacyRelationModel {

    private String seat_source;
    private String to_user_nickname;
    private String to_user_avatar;
    private String user_nickname;
    private HnColorfulNicknameBean user_colorful_nickname;
    private String user_avatar;
    private String text;
    private String intimacy_category_id;
    private String relation_name;
    private String svga_url;

    public String getSvga_url() {
        return svga_url;
    }

    public void setSvga_url(String svga_url) {
        this.svga_url = svga_url;
    }

    public String getIntimacy_category_id() {
        return intimacy_category_id;
    }

    public void setIntimacy_category_id(String intimacy_category_id) {
        this.intimacy_category_id = intimacy_category_id;
    }

    public String getRelation_name() {
        return relation_name;
    }

    public void setRelation_name(String relation_name) {
        this.relation_name = relation_name;
    }

    public String getSeat_source() {
        return seat_source;
    }

    public void setSeat_source(String seat_source) {
        this.seat_source = seat_source;
    }

    public String getTo_user_nickname() {
        if (!TextUtils.isEmpty(to_user_nickname) && to_user_nickname.length() > 6) {
            to_user_nickname = to_user_nickname.substring(0, 6) + "..";
        }
        return to_user_nickname;
    }

    public void setTo_user_nickname(String to_user_nickname) {
        this.to_user_nickname = to_user_nickname;
    }

    public String getTo_user_avatar() {
        return to_user_avatar;
    }

    public void setTo_user_avatar(String to_user_avatar) {
        this.to_user_avatar = to_user_avatar;
    }

    public String getUser_nickname() {
        if (!TextUtils.isEmpty(user_nickname) && user_nickname.length() > 6) {
            user_nickname = user_nickname.substring(0, 6) + "..";
        }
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

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
