package com.yuyin.live.room.entity;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

public class HnRoomTurntableRewardBean {


    /**
     * type : turntable_reward
     * msg : 转盘奖励
     * data : {"user_nickname":432,"gift_name":"魔法手杖","gift_number":5,"gift_logo":""}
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
         * user_nickname : 432
         * gift_name : 魔法手杖
         * gift_number : 5
         * gift_logo :
         */

        private String user_nickname;
        private HnColorfulNicknameBean user_colorful_nickname;
        private String gift_name;
        private int gift_number;
        private String gift_logo;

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

        public String getGift_name() {
            return gift_name;
        }

        public void setGift_name(String gift_name) {
            this.gift_name = gift_name;
        }

        public int getGift_number() {
            return gift_number;
        }

        public void setGift_number(int gift_number) {
            this.gift_number = gift_number;
        }

        public String getGift_logo() {
            return gift_logo;
        }

        public void setGift_logo(String gift_logo) {
            this.gift_logo = gift_logo;
        }
    }
}
