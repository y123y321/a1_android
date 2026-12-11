package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

/**
 */

public class HnInvitePeopleModel extends BaseResponseModel {

    /**
     * d : {"list":[{"user_id":"15","user_number":"66693396","user_avatar":"1255651273.image.myqcloud.com/static/images/head/sex1.png","user_nickname":"佳木斯的煎酿三宝","register_time":"1558347536","affect_flg":"N"},{"user_id":"14","user_number":"66700035","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/05/20/1558355015792.png","user_nickname":"可了了了了了","register_time":"1558347460","affect_flg":"Y"}],"user_invite_total":"2","user_invite_affect_total":"1"}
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
         * list : [{"user_id":"15","user_number":"66693396","user_avatar":"1255651273.image.myqcloud.com/static/images/head/sex1.png","user_nickname":"佳木斯的煎酿三宝","register_time":"1558347536","affect_flg":"N"},{"user_id":"14","user_number":"66700035","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/05/20/1558355015792.png","user_nickname":"可了了了了了","register_time":"1558347460","affect_flg":"Y"}]
         * user_invite_total : 2
         * user_invite_affect_total : 1
         */

        private String user_invite_total;
        private String user_invite_affect_total;
        private List<ListBean> list;

        public String getUser_invite_total() {
            return user_invite_total;
        }

        public void setUser_invite_total(String user_invite_total) {
            this.user_invite_total = user_invite_total;
        }

        public String getUser_invite_affect_total() {
            return user_invite_affect_total;
        }

        public void setUser_invite_affect_total(String user_invite_affect_total) {
            this.user_invite_affect_total = user_invite_affect_total;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * user_id : 15
             * user_number : 66693396
             * user_avatar : 1255651273.image.myqcloud.com/static/images/head/sex1.png
             * user_nickname : 佳木斯的煎酿三宝
             * register_time : 1558347536
             * affect_flg : N
             */

            private String user_id;
            private String user_number;
            private String user_avatar;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String register_time;
            private String affect_flg;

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

            public String getUser_avatar() {
                return user_avatar;
            }

            public void setUser_avatar(String user_avatar) {
                this.user_avatar = user_avatar;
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

            public String getRegister_time() {
                return register_time;
            }

            public void setRegister_time(String register_time) {
                this.register_time = register_time;
            }

            public String getAffect_flg() {
                return affect_flg;
            }

            public void setAffect_flg(String affect_flg) {
                this.affect_flg = affect_flg;
            }
        }
    }
}
