package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.ArrayList;
import java.util.List;

public class HnFansGroupRankModel extends BaseResponseModel {


    /**
     * d : {"fans_group_show":"","my_show":"","list":[{"user_id":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_nickname":"432","fans_value":"200"}],"my_exists_flg":"Y","my_rank":"1","my_value":"200"}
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
         * fans_group_show :
         * my_show :
         * list : [{"user_id":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_nickname":"432","fans_value":"200"}]
         * my_exists_flg : Y
         * my_rank : 1
         * my_value : 200
         */

        private String fans_group_show;
        private String my_show;
        private String my_exists_flg;
        private String my_rank;
        private String my_value;
        private List<ListBean> list;
        private String group_name;
        private String my_level;


        public String getGroup_name() {
            return group_name;
        }

        public void setGroup_name(String group_name) {
            this.group_name = group_name;
        }

        public String getMy_level() {
            return my_level;
        }

        public void setMy_level(String my_level) {
            this.my_level = my_level;
        }

        public String getFans_group_show() {
            return fans_group_show;
        }

        public void setFans_group_show(String fans_group_show) {
            this.fans_group_show = fans_group_show;
        }

        public String getMy_show() {
            return my_show;
        }

        public void setMy_show(String my_show) {
            this.my_show = my_show;
        }

        public String getMy_exists_flg() {
            return my_exists_flg;
        }

        public void setMy_exists_flg(String my_exists_flg) {
            this.my_exists_flg = my_exists_flg;
        }

        public String getMy_rank() {
            return my_rank;
        }

        public void setMy_rank(String my_rank) {
            this.my_rank = my_rank;
        }

        public String getMy_value() {
            return my_value;
        }

        public void setMy_value(String my_value) {
            this.my_value = my_value;
        }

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
             * user_id : 432
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png
             * user_nickname : 432
             * fans_value : 200
             */

            private String user_id;
            private String user_avatar;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String fans_value;
            private String group_name;
            private int user_group_level;

            public String getGroup_name() {
                return group_name;
            }

            public void setGroup_name(String group_name) {
                this.group_name = group_name;
            }

            public int getUser_group_level() {
                return user_group_level;
            }

            public void setUser_group_level(int user_group_level) {
                this.user_group_level = user_group_level;
            }

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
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

            public String getFans_value() {
                return fans_value;
            }

            public void setFans_value(String fans_value) {
                this.fans_value = fans_value;
            }
        }
    }
}
