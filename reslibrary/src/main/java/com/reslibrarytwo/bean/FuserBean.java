package com.reslibrarytwo.bean;

import android.text.TextUtils;

public class FuserBean {

    /**
     * user_id : 100
     * user_avatar :
     * user_avatar_frame : 1
     * user_charm_level : 1
     * user_rich_level : 1
     * user_nickname : 1111
     * user_is_member : N
     * user_gender : male
     * user_birth : 1997-05-21
     */

    private String user_id;
    private String user_number;
    private String user_avatar;
    private String user_avatar_frame;
    private String user_frame_source;
    private String user_sound_wave_source;
    private String user_avatar_frame_svga;
    private String user_charm_level;
    private String user_rich_level;
    private String user_nickname;
    private HnColorfulNicknameBean user_colorful_nickname;
    private String user_is_member;
    private String user_gender;
    private String user_birth;
    private String user_show_new = "N";
    private String guardType;

    private String user_mount;
    private String user_mount_source;
    private String user_mount_name;
    private String user_nobility_source;
    private String user_title_source;
    private String user_entrance_effects_source;

    private String user_cp_flg;//是否是cp
    private String fans_group_user_level;
    private String fans_group_name;

    private String user_agent_category;//渠道 1 2 3

    private String enter_room_notify;
    private String intimacy_relation;
    private String is_last_month_super_user; //是否是上月超豪用户；Y或N
    private String user_bubble_source;

    public String getUser_bubble_source() {
        return user_bubble_source;
    }

    public void setUser_bubble_source(String user_bubble_source) {
        this.user_bubble_source = user_bubble_source;
    }

    public String getUser_avatar_frame_svga() {
        return user_avatar_frame_svga;
    }

    public void setUser_avatar_frame_svga(String user_avatar_frame_svga) {
        this.user_avatar_frame_svga = user_avatar_frame_svga;
    }

    public String getIs_last_month_super_user() {
        return is_last_month_super_user;
    }

    public void setIs_last_month_super_user(String is_last_month_super_user) {
        this.is_last_month_super_user = is_last_month_super_user;
    }

    public String getIntimacy_relation() {
        return intimacy_relation;
    }

    public void setIntimacy_relation(String intimacy_relation) {
        this.intimacy_relation = intimacy_relation;
    }

    public String getEnter_room_notify() {
        return enter_room_notify;
    }

    public void setEnter_room_notify(String enter_room_notify) {
        this.enter_room_notify = enter_room_notify;
    }

    public String getUser_agent_category() {
        return user_agent_category;
    }

    public void setUser_agent_category(String user_agent_category) {
        this.user_agent_category = user_agent_category;
    }

    public String getFans_group_user_level() {
        return fans_group_user_level;
    }

    public void setFans_group_user_level(String fans_group_user_level) {
        this.fans_group_user_level = fans_group_user_level;
    }

    public String getFans_group_name() {
        return fans_group_name;
    }

    public void setFans_group_name(String fans_group_name) {
        this.fans_group_name = fans_group_name;
    }

    public String getUser_cp_flg() {
        return user_cp_flg;
    }

    public void setUser_cp_flg(String user_cp_flg) {
        this.user_cp_flg = user_cp_flg;
    }

    public boolean isCp(){
        if (TextUtils.isEmpty(user_cp_flg) || !"Y".equals(user_cp_flg)){
            return false;
        }
        return true;
    }

    public boolean getUserShowNew() {
        if ("Y".equals(user_show_new))
            return true;
        return false;
    }

    public String getUser_id() {
        return user_id;
    }

    public void setUser_id(String user_id) {
        this.user_id = user_id;
    }

    public boolean haveUserId(){
        if(TextUtils.isEmpty(user_id)||"0".equals(user_id))return false;
        return true;
    }
    public String getUser_number() {
        return user_number;
    }
    public String getUser_nicknameLength() {
        if (!TextUtils.isEmpty(user_nickname) && user_nickname.length() > 6) {
            return user_nickname.substring(0, 5) + "...";
        }
        return user_nickname;
    }

    public String getUser_nickname8() {
        if (!TextUtils.isEmpty(user_nickname) && user_nickname.length() > 8) {
            return user_nickname.substring(0, 7) + "...";
        }
        return user_nickname;
    }
    public String getUser_nickname12() {
        if (!TextUtils.isEmpty(user_nickname) && user_nickname.length() > 12) {
            return user_nickname.substring(0, 11) + "...";
        }
        return user_nickname;
    }
    public void setUser_number(String user_number) {
        this.user_number = user_number;
    }

    public String getUser_avatar() {
        return user_avatar;
    }

    public void setUser_avatar(String user_avatar) {
        this.user_avatar = user_avatar;
    }

    public String getUser_avatar_frame() {
        return user_avatar_frame;
    }

    public void setUser_avatar_frame(String user_avatar_frame) {
        this.user_avatar_frame = user_avatar_frame;
    }

    public String getUser_frame_source() {
        return user_frame_source;
    }

    public void setUser_frame_source(String user_frame_source) {
        this.user_frame_source = user_frame_source;
    }

    public String getUser_sound_wave_source() {
        return user_sound_wave_source;
    }

    public void setUser_sound_wave_source(String user_sound_wave_source) {
        this.user_sound_wave_source = user_sound_wave_source;
    }

    public String getUser_charm_level() {
        return user_charm_level;
    }

    public void setUser_charm_level(String user_charm_level) {
        this.user_charm_level = user_charm_level;
    }

    public String getUser_rich_level() {
        return user_rich_level;
    }

    public void setUser_rich_level(String user_rich_level) {
        this.user_rich_level = user_rich_level;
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

    public String getUser_is_member() {
        return user_is_member;
    }

    public void setUser_is_member(String user_is_member) {
        this.user_is_member = user_is_member;
    }

    public String getUser_gender() {
        return user_gender;
    }

    public void setUser_gender(String user_gender) {
        this.user_gender = user_gender;
    }

    public String getUser_birth() {
        return user_birth;
    }

    public void setUser_birth(String user_birth) {
        this.user_birth = user_birth;
    }

    public String getUser_show_new() {
        return user_show_new;
    }

    public void setUser_show_new(String user_show_new) {
        this.user_show_new = user_show_new;
    }

    public String getGuardType() {
        return guardType;
    }

    public void setGuardType(String guardType) {
        this.guardType = guardType;
    }

    public String getUser_mount() {
        return user_mount;
    }

    public void setUser_mount(String user_mount) {
        this.user_mount = user_mount;
    }

    public String getUser_mount_source() {
        return user_mount_source;
    }

    public void setUser_mount_source(String user_mount_source) {
        this.user_mount_source = user_mount_source;
    }

    public String getUser_mount_name() {
        return user_mount_name;
    }

    public void setUser_mount_name(String user_mount_name) {
        this.user_mount_name = user_mount_name;
    }

    public String getUser_nobility_source() {
        return user_nobility_source;
    }

    public void setUser_nobility_source(String user_nobility_source) {
        this.user_nobility_source = user_nobility_source;
    }

    public String getUser_title_source() {
        return user_title_source;
    }

    public void setUser_title_source(String user_title_source) {
        this.user_title_source = user_title_source;
    }

    public String getUser_entrance_effects_source() {
        return user_entrance_effects_source;
    }

    public void setUser_entrance_effects_source(String user_entrance_effects_source) {
        this.user_entrance_effects_source = user_entrance_effects_source;
    }
}
