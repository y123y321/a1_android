package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

public class HnSkillContributionRankModel extends BaseResponseModel {

    /**
     * d : {"list":[{"user_id":"14","user_nickname":"啦啦啦啦啊啊啊阿里啦","user_gender":"female","user_rich_level":"29","user_charm_level":"20","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2020/03/24/1585041703463.png","item_total_coin":"1"}],"total_user_number":"1","total_coin":"1"}
     * r : 16.03889465332ms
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
         * list : [{"user_id":"14","user_nickname":"啦啦啦啦啊啊啊阿里啦","user_gender":"female","user_rich_level":"29","user_charm_level":"20","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2020/03/24/1585041703463.png","item_total_coin":"1"}]
         * total_user_number : 1
         * total_coin : 1
         */

        private String total_user_number;
        private String total_coin;
        private List<ListBean> list;

        public String getTotal_user_number() {
            return total_user_number;
        }

        public void setTotal_user_number(String total_user_number) {
            this.total_user_number = total_user_number;
        }

        public String getTotal_coin() {
            return total_coin;
        }

        public void setTotal_coin(String total_coin) {
            this.total_coin = total_coin;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * user_id : 14
             * user_nickname : 啦啦啦啦啊啊啊阿里啦
             * user_gender : female
             * user_rich_level : 29
             * user_charm_level : 20
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/2020/03/24/1585041703463.png
             * item_total_coin : 1
             */

            private String user_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_gender;
            private String user_rich_level;
            private String user_charm_level;
            private String  user_nobility_source;
            private String user_avatar;
            private String item_total_coin;
            private String finish_order_number;
            private String item_total_dot;

            public String getFinish_order_number() {
                return finish_order_number;
            }

            public void setFinish_order_number(String finish_order_number) {
                this.finish_order_number = finish_order_number;
            }

            public String getItem_total_dot() {
                return item_total_dot;
            }

            public void setItem_total_dot(String item_total_dot) {
                this.item_total_dot = item_total_dot;
            }

            public String getUser_nobility_source() {
                return user_nobility_source;
            }

            public void setUser_nobility_source(String user_nobility_source) {
                this.user_nobility_source = user_nobility_source;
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

            public String getUser_gender() {
                return user_gender;
            }

            public void setUser_gender(String user_gender) {
                this.user_gender = user_gender;
            }

            public String getUser_rich_level() {
                return user_rich_level;
            }

            public void setUser_rich_level(String user_rich_level) {
                this.user_rich_level = user_rich_level;
            }

            public String getUser_charm_level() {
                return user_charm_level;
            }

            public void setUser_charm_level(String user_charm_level) {
                this.user_charm_level = user_charm_level;
            }

            public String getUser_avatar() {
                return user_avatar;
            }

            public void setUser_avatar(String user_avatar) {
                this.user_avatar = user_avatar;
            }

            public String getItem_total_coin() {
                return item_total_coin;
            }

            public void setItem_total_coin(String item_total_coin) {
                this.item_total_coin = item_total_coin;
            }
        }
    }
}
