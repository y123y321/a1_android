package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.ArrayList;
import java.util.List;

public class HnSkillMyBossModel extends BaseResponseModel {
    /**
     * d : {"list":[{"user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_gender":"female","user_id":"432","order_user_id":"432","total_coin":"360","order_num":"40"},{"user_nickname":"278","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210408/1617865841831982.jpg","user_gender":"male","user_id":"278","order_user_id":"278","total_coin":"40","order_num":"6"}]}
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
            if (list == null){
                list = new ArrayList<>();
            }
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * user_nickname : 432
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png
             * user_gender : female
             * user_id : 432
             * order_user_id : 432
             * total_coin : 360
             * order_num : 40
             */

            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_gender;
            private String user_id;
            private String order_user_id;
            private String total_coin;
            private String order_num;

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

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getOrder_user_id() {
                return order_user_id;
            }

            public void setOrder_user_id(String order_user_id) {
                this.order_user_id = order_user_id;
            }

            public String getTotal_coin() {
                return total_coin;
            }

            public void setTotal_coin(String total_coin) {
                this.total_coin = total_coin;
            }

            public String getOrder_num() {
                return order_num;
            }

            public void setOrder_num(String order_num) {
                this.order_num = order_num;
            }
        }
    }
}
