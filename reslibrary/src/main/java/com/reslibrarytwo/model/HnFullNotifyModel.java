package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.text.TextUtils;

public class HnFullNotifyModel {


    /**
     * type : last_month_super_user_online
     * msg : 上月超豪用户上线通知
     * data : {"user_id":"443","user_number":"66751557","user_avatar":"https://thirdwx.qlogo.cn/mmopen/vi_32/VQbYgY2h5iaCd0ATObJIDBEfibovhm1zGo0T0Uu5U9o8jicLH1vlYWatKd2DOibOuYzNvjoicia9LSttIGoScOKDnLxA/132","user_avatar_frame":"0","user_charm_level":"31","user_rich_level":"55","user_nickname":"443","user_gender":"female","user_birth":"1997-05-15","user_show_new":"N","user_agent_category":"3","user_mount":"0","user_mount_name":"","user_mount_source":"","user_bubble":"0","user_bubble_source":"","user_frame_source":"","user_sound_wave_source":"https://tiantong-1259630769.image.myqcloud.com/file/20211025/1635153826277972.svga","user_entrance_effects_source":"https://tiantong-1259630769.image.myqcloud.com/file/20201102/1604281624849536@2x.png","user_title_source":"","user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20211101/1635740114853284.png","user_nobility_level":"6"}
     * time : 1639447727
     */

    private String type;
    private String msg;
    private DataBean data;
    private int time;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public DataBean getData() {
        return data;
    }

    public void setData(DataBean data) {
        this.data = data;
    }

    public int getTime() {
        return time;
    }

    public void setTime(int time) {
        this.time = time;
    }

    public static class DataBean {
        /**
         * user_id : 443
         * user_number : 66751557
         * user_avatar : https://thirdwx.qlogo.cn/mmopen/vi_32/VQbYgY2h5iaCd0ATObJIDBEfibovhm1zGo0T0Uu5U9o8jicLH1vlYWatKd2DOibOuYzNvjoicia9LSttIGoScOKDnLxA/132
         * user_avatar_frame : 0
         * user_charm_level : 31
         * user_rich_level : 55
         * user_nickname : 443
         * user_gender : female
         * user_birth : 1997-05-15
         * user_show_new : N
         * user_agent_category : 3
         * user_mount : 0
         * user_mount_name :
         * user_mount_source :
         * user_bubble : 0
         * user_bubble_source :
         * user_frame_source :
         * user_sound_wave_source : https://tiantong-1259630769.image.myqcloud.com/file/20211025/1635153826277972.svga
         * user_entrance_effects_source : https://tiantong-1259630769.image.myqcloud.com/file/20201102/1604281624849536@2x.png
         * user_title_source :
         * user_nobility_source : https://tiantong-1259630769.image.myqcloud.com/image/20211101/1635740114853284.png
         * user_nobility_level : 6
         */

        private String user_id;
        private String user_number;
        private String user_avatar;
        private String user_avatar_frame;
        private String user_charm_level;
        private String user_rich_level;
        private String user_nickname;
        private HnColorfulNicknameBean user_colorful_nickname;
        private String user_gender;
        private String user_birth;
        private String user_show_new;
        private String user_agent_category;
        private String user_mount;
        private String user_mount_name;
        private String user_mount_source;
        private String user_bubble;
        private String user_bubble_source;
        private String user_frame_source;
        private String user_sound_wave_source;
        private String user_entrance_effects_source;
        private String user_title_source;
        private String user_nobility_source;
        private String user_nobility_level;
        private String text;

        public String getText() {
            if (TextUtils.isEmpty(text)) {
                text = "";
            }
            return text;
        }

        public void setText(String text) {
            this.text = text;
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

        public String getUser_agent_category() {
            return user_agent_category;
        }

        public void setUser_agent_category(String user_agent_category) {
            this.user_agent_category = user_agent_category;
        }

        public String getUser_mount() {
            return user_mount;
        }

        public void setUser_mount(String user_mount) {
            this.user_mount = user_mount;
        }

        public String getUser_mount_name() {
            return user_mount_name;
        }

        public void setUser_mount_name(String user_mount_name) {
            this.user_mount_name = user_mount_name;
        }

        public String getUser_mount_source() {
            return user_mount_source;
        }

        public void setUser_mount_source(String user_mount_source) {
            this.user_mount_source = user_mount_source;
        }

        public String getUser_bubble() {
            return user_bubble;
        }

        public void setUser_bubble(String user_bubble) {
            this.user_bubble = user_bubble;
        }

        public String getUser_bubble_source() {
            return user_bubble_source;
        }

        public void setUser_bubble_source(String user_bubble_source) {
            this.user_bubble_source = user_bubble_source;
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

        public String getUser_entrance_effects_source() {
            return user_entrance_effects_source;
        }

        public void setUser_entrance_effects_source(String user_entrance_effects_source) {
            this.user_entrance_effects_source = user_entrance_effects_source;
        }

        public String getUser_title_source() {
            return user_title_source;
        }

        public void setUser_title_source(String user_title_source) {
            this.user_title_source = user_title_source;
        }

        public String getUser_nobility_source() {
            return user_nobility_source;
        }

        public void setUser_nobility_source(String user_nobility_source) {
            this.user_nobility_source = user_nobility_source;
        }

        public String getUser_nobility_level() {
            return user_nobility_level;
        }

        public void setUser_nobility_level(String user_nobility_level) {
            this.user_nobility_level = user_nobility_level;
        }
    }
}
