package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

public class HnSearchResultUserModel extends BaseResponseModel {


    /**
     * d : {"list":[{"user_id":"429","user_number":"66666666","user_nickname":"别偷我头像【429：66666666】","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","user_gender":"male"}]}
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
             * user_id : 429
             * user_number : 66666666
             * user_nickname : 别偷我头像【429：66666666】
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif
             * user_gender : male
             */

            private String user_id;
            private String user_number;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_gender;
            private String user_online_flg;
            private String user_follow_flg;


            public String getUser_online_flg() {
                return user_online_flg;
            }

            public void setUser_online_flg(String user_online_flg) {
                this.user_online_flg = user_online_flg;
            }

            public String getUser_follow_flg() {
                return user_follow_flg;
            }

            public void setUser_follow_flg(String user_follow_flg) {
                this.user_follow_flg = user_follow_flg;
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

            public String getUser_gender() {
                return user_gender;
            }

            public void setUser_gender(String user_gender) {
                this.user_gender = user_gender;
            }
        }
    }
}
