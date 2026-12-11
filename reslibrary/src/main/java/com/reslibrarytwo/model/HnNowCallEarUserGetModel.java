package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

/**
 * 陪玩抢单推送
 */
public class HnNowCallEarUserGetModel {

    /**
     * user_id : 429
     * user_number : 66666666
     * user_nickname : 别偷我头像
     * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif
     * user_gender : male
     * user_birth : 1997-05-15
     * user_constellation :
     * technician_voice_intro : https://tiantong-1259630769.file.myqcloud.com/voice/2021/04/27/1619511918942.amr
     * technician_voice_duration : 6
     */

    private String user_id;
    private String user_number;
    private String user_nickname;
    private HnColorfulNicknameBean user_colorful_nickname;
    private String user_avatar;
    private String user_gender;
    private String user_birth;
    private String user_constellation;
    private String technician_voice_intro;
    private String technician_voice_duration;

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

    public String getUser_birth() {
        return user_birth;
    }

    public void setUser_birth(String user_birth) {
        this.user_birth = user_birth;
    }

    public String getUser_constellation() {
        return user_constellation;
    }

    public void setUser_constellation(String user_constellation) {
        this.user_constellation = user_constellation;
    }

    public String getTechnician_voice_intro() {
        return technician_voice_intro;
    }

    public void setTechnician_voice_intro(String technician_voice_intro) {
        this.technician_voice_intro = technician_voice_intro;
    }

    public String getTechnician_voice_duration() {
        return technician_voice_duration;
    }

    public void setTechnician_voice_duration(String technician_voice_duration) {
        this.technician_voice_duration = technician_voice_duration;
    }
}
