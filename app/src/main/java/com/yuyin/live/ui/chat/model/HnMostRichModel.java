package com.yuyin.live.ui.chat.model;

import android.text.TextUtils;

import java.util.List;

public class HnMostRichModel {


    /**
     * c : 0
     * m : 请求成功
     * d : {"list":[{"send_user_id":"432","send_user_number":"66766971","send_user_nickname":"432","send_user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","get_user_id":"429","get_user_number":"66759937","get_user_nickname":"429","get_user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","gift_id":"298","gift_name":"水晶宫殿","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20200312/1584001272636090.png","gift_coin":"68888","gift_number":"2","gift_total_coin":"137776","room_id":"109","gift_top_msg_create_time":"1608106962","send_gift_text":"至死不渝"}]}
     * t : 1608107403
     * r : 218.57213973999ms
     */

    private int c;
    private String m;
    private DBean d;
    private String t;
    private String r;

    public int getC() {
        return c;
    }

    public void setC(int c) {
        this.c = c;
    }

    public String getM() {
        return m;
    }

    public void setM(String m) {
        this.m = m;
    }

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public String getT() {
        return t;
    }

    public void setT(String t) {
        this.t = t;
    }

    public String getR() {
        return r;
    }

    public void setR(String r) {
        this.r = r;
    }

    public static class DBean {
        private List<ListBean> list;
        private List<RuleBean> rules;

        public List<RuleBean> getRule() {
            return rules;
        }

        public void setRule(List<RuleBean> rule) {
            this.rules = rule;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * send_user_id : 432
             * send_user_number : 66766971
             * send_user_nickname : 432
             * send_user_avatar : https://tiantong-1259630769.image.myqcloud.com/static/sex1.png
             * get_user_id : 429
             * get_user_number : 66759937
             * get_user_nickname : 429
             * get_user_avatar : https://tiantong-1259630769.image.myqcloud.com/static/sex1.png
             * gift_id : 298
             * gift_name : 水晶宫殿
             * gift_logo : https://tiantong-1259630769.image.myqcloud.com/image/20200312/1584001272636090.png
             * gift_coin : 68888
             * gift_number : 2
             * gift_total_coin : 137776
             * room_id : 109
             * gift_top_msg_create_time : 1608106962
             * send_gift_text : 至死不渝
             */

            private String send_user_id;
            private String send_user_number;
            private String send_user_nickname;
            private String send_user_avatar;
            private String get_user_id;
            private String get_user_number;
            private String get_user_nickname;
            private String get_user_avatar;
            private String gift_id;
            private String gift_name;
            private String gift_logo;
            private String gift_coin;
            private String gift_number;
            private String gift_total_coin;
            private String room_id;
            private String gift_top_msg_create_time;
            private String send_gift_text;
            private String gift_top_msg_id;

            public String getGift_top_msg_id() {
                return gift_top_msg_id;
            }

            public void setGift_top_msg_id(String gift_top_msg_id) {
                this.gift_top_msg_id = gift_top_msg_id;
            }

            public String getSend_user_id() {
                return send_user_id;
            }

            public void setSend_user_id(String send_user_id) {
                this.send_user_id = send_user_id;
            }

            public String getSend_user_number() {
                return send_user_number;
            }

            public void setSend_user_number(String send_user_number) {
                this.send_user_number = send_user_number;
            }

            public String getSend_user_nickname() {
                return send_user_nickname;
            }

            public String getSend_user_nickname_end() {
                if (!TextUtils.isEmpty(send_user_nickname) && send_user_nickname.length() > 5){
                    send_user_nickname = send_user_nickname.substring(0,4) + "..";
                }
                return send_user_nickname;
            }

            public void setSend_user_nickname(String send_user_nickname) {
                this.send_user_nickname = send_user_nickname;
            }

            public String getSend_user_avatar() {
                return send_user_avatar;
            }

            public void setSend_user_avatar(String send_user_avatar) {
                this.send_user_avatar = send_user_avatar;
            }

            public String getGet_user_id() {
                return get_user_id;
            }

            public void setGet_user_id(String get_user_id) {
                this.get_user_id = get_user_id;
            }

            public String getGet_user_number() {
                return get_user_number;
            }

            public void setGet_user_number(String get_user_number) {
                this.get_user_number = get_user_number;
            }

            public String getGet_user_nickname() {
                return get_user_nickname;
            }

            public String getGet_user_nickname_end() {
                if (!TextUtils.isEmpty(get_user_nickname) && get_user_nickname.length() > 5){
                    get_user_nickname = get_user_nickname.substring(0,4) + "..";
                }
                return get_user_nickname;
            }

            public void setGet_user_nickname(String get_user_nickname) {
                this.get_user_nickname = get_user_nickname;
            }

            public String getGet_user_avatar() {
                return get_user_avatar;
            }

            public void setGet_user_avatar(String get_user_avatar) {
                this.get_user_avatar = get_user_avatar;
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

            public String getRoom_id() {
                return room_id;
            }

            public void setRoom_id(String room_id) {
                this.room_id = room_id;
            }

            public String getGift_top_msg_create_time() {
                return gift_top_msg_create_time;
            }

            public void setGift_top_msg_create_time(String gift_top_msg_create_time) {
                this.gift_top_msg_create_time = gift_top_msg_create_time;
            }

            public String getSend_gift_text() {
                return send_gift_text;
            }

            public void setSend_gift_text(String send_gift_text) {
                this.send_gift_text = send_gift_text;
            }
        }



        public static class RuleBean{
            private String title;
            private String content;

            public String getTitle() {
                return title;
            }

            public void setTitle(String title) {
                this.title = title;
            }

            public String getContent() {
                return content;
            }

            public void setContent(String content) {
                this.content = content;
            }
        }
    }
}
