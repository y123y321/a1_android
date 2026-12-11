package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

public class HnRankPartyOrLiveModel extends BaseResponseModel {

    /**
     * d : {"list":[{"live_price":11000,"user_id":"17","user_nickname":"17","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2019/08/29/02529e926c.jpg","user_live_flg":"N","room_id":"1"},{"live_price":11001,"user_id":"18","user_nickname":"18","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/05/21/1558404577974.png","user_live_flg":"N","room_id":"1"}]}
     * r : 795.66693305969ms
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
        private long end_time;

        public long getEnd_time() {
            return end_time;
        }

        public void setEnd_time(long end_time) {
            this.end_time = end_time;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * live_price : 11000
             * user_id : 17
             * user_nickname : 17
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/2019/08/29/02529e926c.jpg
             * user_live_flg : N
             * room_id : 1
             */

            private String live_price;
            private String user_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_live_flg;
            private String room_id;
            private String room_name;
            private String room_cover;
            private String party_price;
            private String live_status;

            public String getLive_status() {
                return live_status;
            }

            public void setLive_status(String live_status) {
                this.live_status = live_status;
            }

            public String getRoom_name() {
                return room_name;
            }

            public void setRoom_name(String room_name) {
                this.room_name = room_name;
            }

            public String getRoom_cover() {
                return room_cover;
            }

            public void setRoom_cover(String room_cover) {
                this.room_cover = room_cover;
            }

            public String getParty_price() {
                return party_price;
            }

            public void setParty_price(String party_price) {
                this.party_price = party_price;
            }

            public String getLive_price() {
                return live_price;
            }

            public void setLive_price(String live_price) {
                this.live_price = live_price;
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

            public String getUser_live_flg() {
                return user_live_flg;
            }

            public void setUser_live_flg(String user_live_flg) {
                this.user_live_flg = user_live_flg;
            }

            public String getRoom_id() {
                return room_id;
            }

            public void setRoom_id(String room_id) {
                this.room_id = room_id;
            }
        }
    }
}
