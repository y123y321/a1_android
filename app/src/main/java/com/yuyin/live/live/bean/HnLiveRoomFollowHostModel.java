package com.yuyin.live.live.bean;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

/**
 * 关注主播推送
 */
public class HnLiveRoomFollowHostModel {


    /**
     * type : follow_anchor
     * msg : 关注主播通知
     * data : {"user_id":"485","user_number":"66766554","user_nickname":"485"}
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
         * user_id : 485
         * user_number : 66766554
         * user_nickname : 485
         */

        private String user_id;
        private String user_number;
        private String user_nickname;
        private HnColorfulNicknameBean user_colorful_nickname;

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
    }
}
