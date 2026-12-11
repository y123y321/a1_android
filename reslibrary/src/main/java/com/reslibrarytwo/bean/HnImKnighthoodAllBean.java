package com.reslibrarytwo.bean;

import android.text.TextUtils;

public class HnImKnighthoodAllBean {

    /**
     * type : nobility_level_up
     * msg :
     * data : {"nobility_name":"男爵","nobility_show_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191225/1577244414126792.jpg","user_id":"63","user_nickname":"hhhhh","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20191225/1577244414126792.jpg"}
     */

    private String type;
    private String msg;
    private DataBean data;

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

    public static class DataBean {
        /**
         * nobility_name : 男爵
         * nobility_show_img : https://tiantong-1259630769.image.myqcloud.com/image/20191225/1577244414126792.jpg
         * user_id : 63
         * user_nickname : hhhhh
         * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/20191225/1577244414126792.jpg
         */

        private String nobility_name;
        private String nobility_show_img;
        private String nobility_level_up_notify_source;
        private String user_id;
        private String user_nickname;
        private HnColorfulNicknameBean user_colorful_nickname;
        private String user_avatar;

        public String getNobility_level_up_notify_source() {
            return nobility_level_up_notify_source;
        }

        public void setNobility_level_up_notify_source(String nobility_level_up_notify_source) {
            this.nobility_level_up_notify_source = nobility_level_up_notify_source;
        }

        public String getUser_nicknameLength() {
            if (!TextUtils.isEmpty(user_nickname) && user_nickname.length() > 6) {
                user_nickname = user_nickname.substring(0, 5) + "...";
            }
            return user_nickname;
        }
        public String getNobility_name() {
            return nobility_name;
        }

        public void setNobility_name(String nobility_name) {
            this.nobility_name = nobility_name;
        }

        public String getNobility_show_img() {
            return nobility_show_img;
        }

        public void setNobility_show_img(String nobility_show_img) {
            this.nobility_show_img = nobility_show_img;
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
    }
}
