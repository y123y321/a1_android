package com.yuyin.live.ui.chat.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

public class HnTopGiftModel {

    /**
     * type : gift_top_msg_change
     * msg : 礼物头条消息更新
     * data : {"room_id":"127","send_user":{"user_id":"437","user_number":"66754612","user_nickname":"437","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2020/11/16/1605519706295.png"},"get_user":{"user_id":"14","user_nickname":"437","user_number":"22222","user_avatar":"https://c-ssl.duitang.com/uploads/item/201912/19/20191219191743_hvyyu.gif"},"gift":{"gift_id":"54","gift_name":"私人飞机","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184286828620.png","gift_coin":"334420","gift_number":"1","gift_total_coin":"334420"},"send_gift_text":"至死不渝","create_time":"1608276555"}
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
         * room_id : 127
         * send_user : {"user_id":"437","user_number":"66754612","user_nickname":"437","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2020/11/16/1605519706295.png"}
         * get_user : {"user_id":"14","user_nickname":"437","user_number":"22222","user_avatar":"https://c-ssl.duitang.com/uploads/item/201912/19/20191219191743_hvyyu.gif"}
         * gift : {"gift_id":"54","gift_name":"私人飞机","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184286828620.png","gift_coin":"334420","gift_number":"1","gift_total_coin":"334420"}
         * send_gift_text : 至死不渝
         * create_time : 1608276555
         */

        private String room_id;
        private SendUserBean send_user;
        private GetUserBean get_user;
        private GiftBean gift;
        private String send_gift_text;
        private String create_time;
        private String gift_top_msg_id;

        public String getGift_top_msg_id() {
            return gift_top_msg_id;
        }

        public void setGift_top_msg_id(String gift_top_msg_id) {
            this.gift_top_msg_id = gift_top_msg_id;
        }

        public String getRoom_id() {
            return room_id;
        }

        public void setRoom_id(String room_id) {
            this.room_id = room_id;
        }

        public SendUserBean getSend_user() {
            return send_user;
        }

        public void setSend_user(SendUserBean send_user) {
            this.send_user = send_user;
        }

        public GetUserBean getGet_user() {
            return get_user;
        }

        public void setGet_user(GetUserBean get_user) {
            this.get_user = get_user;
        }

        public GiftBean getGift() {
            return gift;
        }

        public void setGift(GiftBean gift) {
            this.gift = gift;
        }

        public String getSend_gift_text() {
            return send_gift_text;
        }

        public void setSend_gift_text(String send_gift_text) {
            this.send_gift_text = send_gift_text;
        }

        public String getCreate_time() {
            return create_time;
        }

        public void setCreate_time(String create_time) {
            this.create_time = create_time;
        }

        public static class SendUserBean {
            /**
             * user_id : 437
             * user_number : 66754612
             * user_nickname : 437
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/2020/11/16/1605519706295.png
             */

            private String user_id;
            private String user_number;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;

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
        }

        public static class GetUserBean {
            /**
             * user_id : 14
             * user_nickname : 437
             * user_number : 22222
             * user_avatar : https://c-ssl.duitang.com/uploads/item/201912/19/20191219191743_hvyyu.gif
             */

            private String user_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_number;
            private String user_avatar;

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
        }

        public static class GiftBean {
            /**
             * gift_id : 54
             * gift_name : 私人飞机
             * gift_logo : https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184286828620.png
             * gift_coin : 334420
             * gift_number : 1
             * gift_total_coin : 334420
             */

            private String gift_id;
            private String gift_name;
            private String gift_logo;
            private String gift_coin;
            private String gift_number;
            private String gift_total_coin;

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

            public String getGift_coin() {
                return gift_coin;
            }

            public void setGift_coin(String gift_coin) {
                this.gift_coin = gift_coin;
            }

            public String getGift_number() {
                return gift_number;
            }

            public void setGift_number(String gift_number) {
                this.gift_number = gift_number;
            }

            public String getGift_total_coin() {
                return gift_total_coin;
            }

            public void setGift_total_coin(String gift_total_coin) {
                this.gift_total_coin = gift_total_coin;
            }
        }
    }
}
