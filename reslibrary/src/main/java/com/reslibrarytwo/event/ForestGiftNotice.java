package com.reslibrarytwo.event;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

public class ForestGiftNotice {
    private String action;
    private DataBean data;

    public ForestGiftNotice() {
    }

    public ForestGiftNotice(String action, DataBean data) {
        this.action = action;
        this.data = data;
    }

    public DataBean getData() {
        return data;
    }

    public void setData(DataBean data) {
        this.data = data;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public static class DataBean {
        private String user_nickname;
        private HnColorfulNicknameBean user_colorful_nickname;
        private String room_id;
        private String gift_id;
        private String gift_name;
        private String gift_logo;
        private String gift_number;

        public DataBean() {
        }

        public DataBean(String user_nickname, String room_id, String gift_id, String gift_name, String gift_logo, String gift_number) {
            this.user_nickname = user_nickname;
            this.room_id = room_id;
            this.gift_id = gift_id;
            this.gift_name = gift_name;
            this.gift_logo = gift_logo;
            this.gift_number = gift_number;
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

        public String getRoom_id() {
            return room_id;
        }

        public void setRoom_id(String room_id) {
            this.room_id = room_id;
        }

        public String getGift_id() {
            return gift_id;
        }

        public void setGift_id(String gift_id) {
            this.gift_id = gift_id;
        }

        public String getGift_name() {
            return gift_name;
        }

        public void setGift_name(String gift_name) {
            this.gift_name = gift_name;
        }

        public String getGift_logo() {
            return gift_logo;
        }

        public void setGift_logo(String gift_logo) {
            this.gift_logo = gift_logo;
        }

        public String getGift_number() {
            return gift_number;
        }

        public void setGift_number(String gift_number) {
            this.gift_number = gift_number;
        }
    }
}
