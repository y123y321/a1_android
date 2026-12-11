package com.reslibrarytwo.model;

import java.util.List;

public class HnSkillMyInfoModel extends BaseResponseModel {


    /**
     * d : {"total_user_number":"3","total_order_number":"5","user_technician_total_dot":55,"rule_href":"https://www.bejson.com/"}
     * r : 20.915985107422ms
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
         * total_user_number : 3
         * total_order_number : 5
         * user_technician_total_dot : 55
         * rule_href : https://www.bejson.com/
         */

        private String total_user_number;
        private String total_order_number;
        private String user_technician_total_dot;
        private String rule_href;
        private String today_dot;
        private String week_dot;
        private String last_week_dot;
        private TechnicianUserLevelBean technician_user_level;

        private String total_service;
        private String week_service;
        private String week_add;
        private List<RuleListBean> url_list;

        public String getTotal_service() {
            return total_service;
        }

        public void setTotal_service(String total_service) {
            this.total_service = total_service;
        }

        public String getWeek_service() {
            return week_service;
        }

        public void setWeek_service(String week_service) {
            this.week_service = week_service;
        }

        public String getWeek_add() {
            return week_add;
        }

        public void setWeek_add(String week_add) {
            this.week_add = week_add;
        }

        public List<RuleListBean> getUrl_list() {
            return url_list;
        }

        public void setUrl_list(List<RuleListBean> url_list) {
            this.url_list = url_list;
        }

        public String getToday_dot() {
            return today_dot;
        }

        public void setToday_dot(String today_dot) {
            this.today_dot = today_dot;
        }

        public String getWeek_dot() {
            return week_dot;
        }

        public void setWeek_dot(String week_dot) {
            this.week_dot = week_dot;
        }

        public String getLast_week_dot() {
            return last_week_dot;
        }

        public void setLast_week_dot(String last_week_dot) {
            this.last_week_dot = last_week_dot;
        }

        public TechnicianUserLevelBean getTechnician_user_level() {
            return technician_user_level;
        }

        public void setTechnician_user_level(TechnicianUserLevelBean technician_user_level) {
            this.technician_user_level = technician_user_level;
        }

        public String getTotal_user_number() {
            return total_user_number;
        }

        public void setTotal_user_number(String total_user_number) {
            this.total_user_number = total_user_number;
        }

        public String getTotal_order_number() {
            return total_order_number;
        }

        public void setTotal_order_number(String total_order_number) {
            this.total_order_number = total_order_number;
        }

        public String getUser_technician_total_dot() {
            return user_technician_total_dot;
        }

        public void setUser_technician_total_dot(String user_technician_total_dot) {
            this.user_technician_total_dot = user_technician_total_dot;
        }

        public String getRule_href() {
            return rule_href;
        }

        public void setRule_href(String rule_href) {
            this.rule_href = rule_href;
        }

        public static class  TechnicianUserLevelBean{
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

        public static class RuleListBean{

            private String title;
            private String url;

            public String getTitle() {
                return title;
            }

            public void setTitle(String title) {
                this.title = title;
            }

            public String getUrl() {
                return url;
            }

            public void setUrl(String url) {
                this.url = url;
            }
        }
    }
}
