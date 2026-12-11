package com.reslibrarytwo.model;

import java.util.List;

public class HnSkillLevelModel extends BaseResponseModel {


    /**
     * d : {"list":[{"technician_level_level":"1","technician_level_name":"新人","technician_level_exp":"0","technician_level_radio":"50","technician_level_continue_radio":"50"},{"technician_level_level":"2","technician_level_name":"优质","technician_level_exp":"200","technician_level_radio":"60","technician_level_continue_radio":"60"},{"technician_level_level":"3","technician_level_name":"AAAA","technician_level_exp":"1000","technician_level_radio":"50","technician_level_continue_radio":"50"},{"technician_level_level":"4","technician_level_name":"2222","technician_level_exp":"2000","technician_level_radio":"50","technician_level_continue_radio":"50"},{"technician_level_level":"5","technician_level_name":"王炸","technician_level_exp":"5000","technician_level_radio":"50","technician_level_continue_radio":"50"}],"user_level":{"technician_user_level":"1","technician_user_exp":"0","technician_level_name":"新人","technician_level_exp":200}}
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
         * list : [{"technician_level_level":"1","technician_level_name":"新人","technician_level_exp":"0","technician_level_radio":"50","technician_level_continue_radio":"50"},{"technician_level_level":"2","technician_level_name":"优质","technician_level_exp":"200","technician_level_radio":"60","technician_level_continue_radio":"60"},{"technician_level_level":"3","technician_level_name":"AAAA","technician_level_exp":"1000","technician_level_radio":"50","technician_level_continue_radio":"50"},{"technician_level_level":"4","technician_level_name":"2222","technician_level_exp":"2000","technician_level_radio":"50","technician_level_continue_radio":"50"},{"technician_level_level":"5","technician_level_name":"王炸","technician_level_exp":"5000","technician_level_radio":"50","technician_level_continue_radio":"50"}]
         * user_level : {"technician_user_level":"1","technician_user_exp":"0","technician_level_name":"新人","technician_level_exp":200}
         */

        private UserLevelBean user_level;
        private List<ListBean> list;

        public UserLevelBean getUser_level() {
            return user_level;
        }

        public void setUser_level(UserLevelBean user_level) {
            this.user_level = user_level;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class UserLevelBean {
            /**
             * technician_user_level : 1
             * technician_user_exp : 0
             * technician_level_name : 新人
             * technician_level_exp : 200
             */

            private String technician_user_level;
            private String technician_user_exp;
            private String technician_level_name;
            private String technician_level_exp;

            public String getTechnician_user_level() {
                return technician_user_level;
            }

            public void setTechnician_user_level(String technician_user_level) {
                this.technician_user_level = technician_user_level;
            }

            public String getTechnician_user_exp() {
                return technician_user_exp;
            }

            public void setTechnician_user_exp(String technician_user_exp) {
                this.technician_user_exp = technician_user_exp;
            }

            public String getTechnician_level_name() {
                return technician_level_name;
            }

            public void setTechnician_level_name(String technician_level_name) {
                this.technician_level_name = technician_level_name;
            }

            public String getTechnician_level_exp() {
                return technician_level_exp;
            }

            public void setTechnician_level_exp(String technician_level_exp) {
                this.technician_level_exp = technician_level_exp;
            }
        }

        public static class ListBean {
            /**
             * technician_level_level : 1
             * technician_level_name : 新人
             * technician_level_exp : 0
             * technician_level_radio : 50
             * technician_level_continue_radio : 50
             */

            private String technician_level_level;
            private String technician_level_name;
            private String technician_level_exp;
            private String technician_level_radio;
            private String technician_level_continue_radio;

            public String getTechnician_level_level() {
                return technician_level_level;
            }

            public void setTechnician_level_level(String technician_level_level) {
                this.technician_level_level = technician_level_level;
            }

            public String getTechnician_level_name() {
                return technician_level_name;
            }

            public void setTechnician_level_name(String technician_level_name) {
                this.technician_level_name = technician_level_name;
            }

            public String getTechnician_level_exp() {
                return technician_level_exp;
            }

            public void setTechnician_level_exp(String technician_level_exp) {
                this.technician_level_exp = technician_level_exp;
            }

            public String getTechnician_level_radio() {
                return technician_level_radio;
            }

            public void setTechnician_level_radio(String technician_level_radio) {
                this.technician_level_radio = technician_level_radio;
            }

            public String getTechnician_level_continue_radio() {
                return technician_level_continue_radio;
            }

            public void setTechnician_level_continue_radio(String technician_level_continue_radio) {
                this.technician_level_continue_radio = technician_level_continue_radio;
            }
        }
    }
}
