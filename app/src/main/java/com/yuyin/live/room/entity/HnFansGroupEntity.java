package com.yuyin.live.room.entity;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import com.reslibrarytwo.model.HnFansGroupJoinModel;

public class HnFansGroupEntity {

    private String user_id;
    private String room_owner_user_id;
    private String user_nickname;
    private HnColorfulNicknameBean user_colorful_nickname;
    private String user_avatar;
    private String fans_num;
    private String current_level;
    private String msg_type;
    private String svga_path;
    private String nameplate_level;
    private HnFansGroupJoinModel.DBean joinModel;

    public HnFansGroupEntity() { }

    public HnFansGroupEntity(HnFansGroupJoinModel.DBean joinModel,String room_owner_user_id,String msg_type) {
        this.joinModel = joinModel;
        this.msg_type = msg_type;
        this.room_owner_user_id = room_owner_user_id;
    }

    public String getNameplate_level() {
        return nameplate_level;
    }

    public void setNameplate_level(String nameplate_level) {
        this.nameplate_level = nameplate_level;
    }

    public String getSvga_path() {
        return svga_path;
    }

    public void setSvga_path(String svga_path) {
        this.svga_path = svga_path;
    }

    public String getRoom_owner_user_id() {
        return room_owner_user_id;
    }

    public void setRoom_owner_user_id(String room_owner_user_id) {
        this.room_owner_user_id = room_owner_user_id;
    }

    public String getMsg_type() {
        return msg_type;
    }

    public void setMsg_type(String msg_type) {
        this.msg_type = msg_type;
    }

    public HnFansGroupJoinModel.DBean getJoinModel() {
        return joinModel;
    }

    public void setJoinModel(HnFansGroupJoinModel.DBean joinModel) {
        this.joinModel = joinModel;
    }

    public String getCurrent_level() {
        return current_level;
    }

    public void setCurrent_level(String current_level) {
        this.current_level = current_level;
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

    public String getFans_num() {
        return fans_num;
    }

    public void setFans_num(String fans_num) {
        this.fans_num = fans_num;
    }
}
