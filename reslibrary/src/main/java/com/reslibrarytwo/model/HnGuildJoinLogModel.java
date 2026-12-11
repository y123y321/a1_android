package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

public class HnGuildJoinLogModel extends BaseResponseModel {


    /**
     * d : {"list":[{"user_id":"1281","user_number":"66755391","user_nickname":"大兴安岭的老桓","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210527/1622097673132548.png","user_gender":"male","status":"checking"},{"user_id":"1281","user_number":"66755391","user_nickname":"大兴安岭的老桓","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210527/1622097673132548.png","user_gender":"male","status":"pass"},{"user_id":"1281","user_number":"66755391","user_nickname":"大兴安岭的老桓","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210527/1622097673132548.png","user_gender":"male","status":"invalid"}]}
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
             * user_id : 1281
             * user_number : 66755391
             * user_nickname : 大兴安岭的老桓
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/20210527/1622097673132548.png
             * user_gender : male
             * status : checking
             */

            private String log_id;
            private String user_id;
            private String user_number;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_gender;
            private String status;
            private String exit_organization_log_create_time;

            public String getLog_id() {
                return log_id;
            }

            public void setLog_id(String log_id) {
                this.log_id = log_id;
            }

            public String getExit_organization_log_create_time() {
                return exit_organization_log_create_time;
            }

            public void setExit_organization_log_create_time(String exit_organization_log_create_time) {
                this.exit_organization_log_create_time = exit_organization_log_create_time;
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

            public String getStatus() {
                return status;
            }

            public void setStatus(String status) {
                this.status = status;
            }
        }
    }
}
