package com.reslibrarytwo.model;

import java.util.ArrayList;
import java.util.List;

public class HnChatSkillModel extends BaseResponseModel {


    /**
     * d : {"list":{"order_id":"","skill_name":"","skill_icon":"","skill_single_unit":"","order_single_coin":"","order_status":"","order_user_id":"","order_technician_user_id":"","technician_id":"","technician_coin":""},"skill_list":[{"skill_name":"","skill_icon":"","technician_coin":"","technician_id":"","skill_id":"","technician_price_level":"","skill_detail_img":"","order_id":"","order_status":""}],"to_user_info":{"user_constellation":"","user_profession":"","user_city":"北京市"},"visit_stat":[{"desc":"查看了对话7次","time":"1619083506"},{"desc":"偷看了你的主页20次","time":"1619084568"},{"desc":"偷听了你的语音17次","time":"1619083960"}]}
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
         * list : {"order_id":"","skill_name":"","skill_icon":"","skill_single_unit":"","order_single_coin":"","order_status":"","order_user_id":"","order_technician_user_id":"","technician_id":"","technician_coin":""}
         * skill_list : [{"skill_name":"","skill_icon":"","technician_coin":"","technician_id":"","skill_id":"","technician_price_level":"","skill_detail_img":"","order_id":"","order_status":""}]
         * to_user_info : {"user_constellation":"","user_profession":"","user_city":"北京市"}
         * visit_stat : [{"desc":"查看了对话7次","time":"1619083506"},{"desc":"偷看了你的主页20次","time":"1619084568"},{"desc":"偷听了你的语音17次","time":"1619083960"}]
         */

        private ListBean list;
        private ToUserInfoBean to_user_info;
        private List<SkillListBean> skill_list;
        private List<VisitStatBean> visit_stat;

        public ListBean getList() {
            return list;
        }

        public void setList(ListBean list) {
            this.list = list;
        }

        public ToUserInfoBean getTo_user_info() {
            return to_user_info;
        }

        public void setTo_user_info(ToUserInfoBean to_user_info) {
            this.to_user_info = to_user_info;
        }

        public List<SkillListBean> getSkill_list() {
            return skill_list;
        }

        public void setSkill_list(List<SkillListBean> skill_list) {
            this.skill_list = skill_list;
        }

        public List<VisitStatBean> getVisit_stat() {
            if (visit_stat == null){
                visit_stat = new ArrayList<>();
            }
            return visit_stat;
        }

        public void setVisit_stat(List<VisitStatBean> visit_stat) {
            this.visit_stat = visit_stat;
        }

        public static class ListBean {
            /**
             * order_id :
             * skill_name :
             * skill_icon :
             * skill_single_unit :
             * order_single_coin :
             * order_status :
             * order_user_id :
             * order_technician_user_id :
             * technician_id :
             * technician_coin :
             */

            private String order_id;
            private String skill_name;
            private String skill_icon;
            private String skill_single_unit;
            private String order_single_coin;
            private String order_status;
            private String order_user_id;
            private String order_technician_user_id;
            private String technician_id;
            private String technician_coin;

            public String getOrder_id() {
                return order_id;
            }

            public void setOrder_id(String order_id) {
                this.order_id = order_id;
            }

            public String getSkill_name() {
                return skill_name;
            }

            public void setSkill_name(String skill_name) {
                this.skill_name = skill_name;
            }

            public String getSkill_icon() {
                return skill_icon;
            }

            public void setSkill_icon(String skill_icon) {
                this.skill_icon = skill_icon;
            }

            public String getSkill_single_unit() {
                return skill_single_unit;
            }

            public void setSkill_single_unit(String skill_single_unit) {
                this.skill_single_unit = skill_single_unit;
            }

            public String getOrder_single_coin() {
                return order_single_coin;
            }

            public void setOrder_single_coin(String order_single_coin) {
                this.order_single_coin = order_single_coin;
            }

            public String getOrder_status() {
                return order_status;
            }

            public void setOrder_status(String order_status) {
                this.order_status = order_status;
            }

            public String getOrder_user_id() {
                return order_user_id;
            }

            public void setOrder_user_id(String order_user_id) {
                this.order_user_id = order_user_id;
            }

            public String getOrder_technician_user_id() {
                return order_technician_user_id;
            }

            public void setOrder_technician_user_id(String order_technician_user_id) {
                this.order_technician_user_id = order_technician_user_id;
            }

            public String getTechnician_id() {
                return technician_id;
            }

            public void setTechnician_id(String technician_id) {
                this.technician_id = technician_id;
            }

            public String getTechnician_coin() {
                return technician_coin;
            }

            public void setTechnician_coin(String technician_coin) {
                this.technician_coin = technician_coin;
            }
        }

        public static class ToUserInfoBean {
            /**
             * user_constellation :
             * user_profession :
             * user_city : 北京市
             */

            private String user_constellation;
            private String user_profession;
            private String user_city;
            private String user_avatar;
            private String user_gender;
            private String user_birth;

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

            public String getUser_birth() {
                return user_birth;
            }

            public void setUser_birth(String user_birth) {
                this.user_birth = user_birth;
            }

            public String getUser_constellation() {
                return user_constellation;
            }

            public void setUser_constellation(String user_constellation) {
                this.user_constellation = user_constellation;
            }

            public String getUser_profession() {
                return user_profession;
            }

            public void setUser_profession(String user_profession) {
                this.user_profession = user_profession;
            }

            public String getUser_city() {
                return user_city;
            }

            public void setUser_city(String user_city) {
                this.user_city = user_city;
            }
        }

        public static class SkillListBean {
            /**
             * skill_name :
             * skill_icon :
             * technician_coin :
             * technician_id :
             * skill_id :
             * technician_price_level :
             * skill_detail_img :
             * order_id :
             * order_status :
             */

            private String skill_name;
            private String skill_icon;
            private String technician_coin;
            private String technician_id;
            private String skill_id;
            private String technician_price_level;
            private String skill_detail_img;
            private String order_id;
            private String order_status;

            public String getSkill_name() {
                return skill_name;
            }

            public void setSkill_name(String skill_name) {
                this.skill_name = skill_name;
            }

            public String getSkill_icon() {
                return skill_icon;
            }

            public void setSkill_icon(String skill_icon) {
                this.skill_icon = skill_icon;
            }

            public String getTechnician_coin() {
                return technician_coin;
            }

            public void setTechnician_coin(String technician_coin) {
                this.technician_coin = technician_coin;
            }

            public String getTechnician_id() {
                return technician_id;
            }

            public void setTechnician_id(String technician_id) {
                this.technician_id = technician_id;
            }

            public String getSkill_id() {
                return skill_id;
            }

            public void setSkill_id(String skill_id) {
                this.skill_id = skill_id;
            }

            public String getTechnician_price_level() {
                return technician_price_level;
            }

            public void setTechnician_price_level(String technician_price_level) {
                this.technician_price_level = technician_price_level;
            }

            public String getSkill_detail_img() {
                return skill_detail_img;
            }

            public void setSkill_detail_img(String skill_detail_img) {
                this.skill_detail_img = skill_detail_img;
            }

            public String getOrder_id() {
                return order_id;
            }

            public void setOrder_id(String order_id) {
                this.order_id = order_id;
            }

            public String getOrder_status() {
                return order_status;
            }

            public void setOrder_status(String order_status) {
                this.order_status = order_status;
            }
        }

        public static class VisitStatBean {
            /**
             * desc : 查看了对话7次
             * time : 1619083506
             */

            private String desc;
            private String time;

            public String getDesc() {
                return desc;
            }

            public void setDesc(String desc) {
                this.desc = desc;
            }

            public String getTime() {
                return time;
            }

            public void setTime(String time) {
                this.time = time;
            }
        }
    }
}
