package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

public class HnFansGroupUserJoinModel extends BaseResponseModel {


    /**
     * d : {"list":[{"user_id":"680","user_avatar":"http://thirdqq.qlogo.cn/g?b=oidb&k=K3vacCLEBnFTcAPut39kSw&s=100&t=1614437014","user_nickname":"还热衷吗","group_name":"","user_group_level":1}]}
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
             * user_id : 680
             * user_avatar : http://thirdqq.qlogo.cn/g?b=oidb&k=K3vacCLEBnFTcAPut39kSw&s=100&t=1614437014
             * user_nickname : 还热衷吗
             * group_name :
             * user_group_level : 1
             */

            private String user_id;
            private String user_avatar;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String group_name;
            private int user_group_level;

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
        }
    }
}
