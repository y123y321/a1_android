package com.reslibrarytwo.model;

import android.text.TextUtils;

import java.util.List;

/**
 */

public class HnRoomGiftListModel extends BaseResponseModel {

    /**
     * d : {"list":[{"gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190807/1565160120551740.png","gift_name":"小玩柚","gift_number":"1","send_user_id":"63","send_user_nickname":"hhhhh","get_user_id":"101","get_user_nickname":"啦啦啦v啦啦啦","create_time":"1565580603"},{"gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190807/1565160120551740.png","gift_name":"小玩柚","gift_number":"1","send_user_id":"63","send_user_nickname":"hhhhh","get_user_id":"101","get_user_nickname":"啦啦啦v啦啦啦","create_time":"1565580567"}]}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private List<ListBean> list;

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * gift_logo : https://tiantong-1259630769.image.myqcloud.com/image/20190807/1565160120551740.png
             * gift_name : 小玩柚
             * gift_number : 1
             * send_user_id : 63
             * send_user_nickname : hhhhh
             * get_user_id : 101
             * get_user_nickname : 啦啦啦v啦啦啦
             * create_time : 1565580603
             */

            private String gift_logo;
            private String gift_name;
            private String gift_number;
            private String send_user_id;
            private String send_user_nickname;
            private String get_user_id;
            private String get_user_nickname;
            private String create_time;
            private String gift_total_coin;

            public String getGift_total_coin() {
                return gift_total_coin;
            }

            public void setGift_total_coin(String gift_total_coin) {
                this.gift_total_coin = gift_total_coin;
            }

            public String getGift_logo() {
                return gift_logo;
            }

            public void setGift_logo(String gift_logo) {
                this.gift_logo = gift_logo;
            }

            public String getGift_name() {
                return gift_name;
            }

            public void setGift_name(String gift_name) {
                this.gift_name = gift_name;
            }

            public String getGift_number() {
                return gift_number;
            }

            public void setGift_number(String gift_number) {
                this.gift_number = gift_number;
            }

            public String getSend_user_id() {
                return send_user_id;
            }

            public void setSend_user_id(String send_user_id) {
                this.send_user_id = send_user_id;
            }

            public String getSend_user_nickname() {

                return send_user_nickname;
            }

            public void setSend_user_nickname(String send_user_nickname) {
                this.send_user_nickname = send_user_nickname;
            }

            public String getGet_user_id() {
                return get_user_id;
            }

            public void setGet_user_id(String get_user_id) {
                this.get_user_id = get_user_id;
            }

            public String getGet_user_nickname() {

                return get_user_nickname;
            }

            public void setGet_user_nickname(String get_user_nickname) {
                this.get_user_nickname = get_user_nickname;
            }

            public String getCreate_time() {
                return create_time;
            }

            public void setCreate_time(String create_time) {
                this.create_time = create_time;
            }
        }
    }
}
