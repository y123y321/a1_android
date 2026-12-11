package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.text.TextUtils;

import com.chad.library.adapter.base.entity.MultiItemEntity;

import java.util.List;

public class HnHomeUserModel extends BaseResponseModel {


    /**
     * d : {"list":[{"user_id":"248","user_number":"66769808","user_nickname":"匠心","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/6YnGXtjdwjt4piao6Uxpe34IJWb7yXDSlq8MYkkpfQrDQNFmHxZsiaGv9PEVGU9IUsCvWrH3uSgUoIibgNJT2ibr1Q/132","user_birth":"1997-05-15","user_gender":"male","user_enter_room_id":"0","light_show_name":"英雄联盟","show_title":"🤩🤩🤩111111111哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦","show_flg":"technician"}],"count":20}
     * r : 18.460988998413ms
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        /**
         * list : [{"user_id":"248","user_number":"66769808","user_nickname":"匠心","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/6YnGXtjdwjt4piao6Uxpe34IJWb7yXDSlq8MYkkpfQrDQNFmHxZsiaGv9PEVGU9IUsCvWrH3uSgUoIibgNJT2ibr1Q/132","user_birth":"1997-05-15","user_gender":"male","user_enter_room_id":"0","light_show_name":"英雄联盟","show_title":"🤩🤩🤩111111111哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦","show_flg":"technician"}]
         * count : 20
         */

        private int count;
        private List<ListBean> list;

        public int getCount() {
            return count;
        }

        public void setCount(int count) {
            this.count = count;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean implements MultiItemEntity {
            public ListBean(String user_id) {
                this.user_id = user_id;
            }
            public ListBean() {
            }
            /**
             * user_id : 248
             * user_number : 66769808
             * user_nickname : 匠心
             * user_avatar : http://thirdwx.qlogo.cn/mmopen/vi_32/6YnGXtjdwjt4piao6Uxpe34IJWb7yXDSlq8MYkkpfQrDQNFmHxZsiaGv9PEVGU9IUsCvWrH3uSgUoIibgNJT2ibr1Q/132
             * user_birth : 1997-05-15
             * user_gender : male
             * user_enter_room_id : 0
             * light_show_name : 英雄联盟
             * show_title : 🤩🤩🤩111111111哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦哦
             * show_flg : technician
             */



            private String user_id;
            private String user_number;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_birth;
            private String user_gender;
            private String user_enter_room_id;
            private String light_show_name;
            private String show_title;
            private String show_flg;
            private String user_show_new;
            private String user_agent_category;//渠道 1 2 3

            public String getUser_agent_category() {
                return user_agent_category;
            }

            public void setUser_agent_category(String user_agent_category) {
                this.user_agent_category = user_agent_category;
            }

            public String getUser_show_new() {
                return user_show_new;
            }

            public void setUser_show_new(String user_show_new) {
                this.user_show_new = user_show_new;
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

            public String getUser_birth() {
                return user_birth;
            }

            public void setUser_birth(String user_birth) {
                this.user_birth = user_birth;
            }

            public String getUser_gender() {
                return user_gender;
            }

            public void setUser_gender(String user_gender) {
                this.user_gender = user_gender;
            }

            public String getUser_enter_room_id() {
                return user_enter_room_id;
            }
            public boolean haveRoomId(){
                if(TextUtils.isEmpty(user_enter_room_id)||"0".equals(user_enter_room_id)){
                    return false;
                }
                return true;
            }
            public void setUser_enter_room_id(String user_enter_room_id) {
                this.user_enter_room_id = user_enter_room_id;
            }

            public String getLight_show_name() {
                return light_show_name;
            }

            public void setLight_show_name(String light_show_name) {
                this.light_show_name = light_show_name;
            }

            public String getShow_title() {
                return show_title;
            }

            public void setShow_title(String show_title) {
                this.show_title = show_title;
            }

            public String getShow_flg() {
                return show_flg;
            }

            public void setShow_flg(String show_flg) {
                this.show_flg = show_flg;
            }

            @Override
            public int getItemType() {
                return "-1".equals(getUser_id()) ? HnHomeCateRoomModel.ROOM_MORE : HnHomeCateRoomModel.ROOM_NORMAL;
            }
        }
    }
}
