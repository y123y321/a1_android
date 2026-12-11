package com.reslibrarytwo.bean;

/**
 * 创建日期：2022/3/31 6:14 下午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明： 接受订单通知
 */
public class HnAcceptVoiceCallBean {

    private String type;
    private String msg;
    private User data;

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

    public User getData() {
        return data;
    }

    public void setData(User data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "HnAcceptVoiceCallBean{" +
                "type='" + type + '\'' +
                ", msg='" + msg + '\'' +
                ", data=" + data +
                '}';
    }

    public static class User {
        private String order_id;
        private String user_id;
        private String user_number;
        private String user_nickname;
        private HnColorfulNicknameBean user_colorful_nickname;
        private String user_avatar;
        private String user_gender;

        public void setUser_gender(String user_gender) {
            this.user_gender = user_gender;
        }

        public String getUser_gender() {
            return user_gender;
        }

        public String getOrder_id() {
            return order_id;
        }

        public void setOrder_id(String order_id) {
            this.order_id = order_id;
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

        @Override
        public String toString() {
            return "User{" +
                    "order_id='" + order_id + '\'' +
                    ", user_id='" + user_id + '\'' +
                    ", user_number='" + user_number + '\'' +
                    ", user_nickname='" + user_nickname + '\'' +
                    ", user_avatar='" + user_avatar + '\'' +
                    '}';
        }
    }
}
