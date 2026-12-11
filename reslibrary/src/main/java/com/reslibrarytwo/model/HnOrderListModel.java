package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

public class HnOrderListModel extends BaseResponseModel {


    /**
     * d : {"list":[{"user_nickname":"啦啦啦啦啊啊啊阿里啦","order_id":"1","order_status":"1","skill_name":"唱歌","skill_icon":"http://yingyanlive-1256015004.image.myqcloud.com/image/20180418/1524019933186572.png","skill_single_unit":"半小时","order_coin":"120","order_count":"3","order_single_coin":"40","order_appointment_time":"1585566300"}]}
     * r : 24.815082550049ms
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
             * user_nickname : 啦啦啦啦啊啊啊阿里啦
             * order_id : 1
             * order_status : 1
             * skill_name : 唱歌
             * skill_icon : http://yingyanlive-1256015004.image.myqcloud.com/image/20180418/1524019933186572.png
             * skill_single_unit : 半小时
             * order_coin : 120
             * order_count : 3
             * order_single_coin : 40
             * order_appointment_time : 1585566300
             */

            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_id;
            private String order_id;
            private String order_status;
            private String skill_name;
            private String order_skill_id;
            private String skill_icon;
            private String skill_single_unit;
            private String order_coin;
            private String order_count;
            private String order_single_coin;
            private String order_appointment_time;
            private String order_create_time;
            private String user_avatar;
            private String order_accompany_type ;
            private String order_skill_unit ;
            private String order_technician_id;

            public String getOrder_skill_id() {
                return order_skill_id;
            }

            public void setOrder_skill_id(String order_skill_id) {
                this.order_skill_id = order_skill_id;
            }

            public String getOrder_create_time() {
                return order_create_time;
            }

            public void setOrder_create_time(String order_create_time) {
                this.order_create_time = order_create_time;
            }

            public String getOrder_technician_id() {
                return order_technician_id;
            }

            public void setOrder_technician_id(String order_technician_id) {
                this.order_technician_id = order_technician_id;
            }

            public String getUser_avatar() {
                return user_avatar;
            }

            public void setUser_avatar(String user_avatar) {
                this.user_avatar = user_avatar;
            }

            public String getOrder_accompany_type() {
                return order_accompany_type;
            }

            public void setOrder_accompany_type(String order_accompany_type) {
                this.order_accompany_type = order_accompany_type;
            }

            public String getOrder_skill_unit() {
                return order_skill_unit;
            }

            public void setOrder_skill_unit(String order_skill_unit) {
                this.order_skill_unit = order_skill_unit;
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

            public String getOrder_coin() {
                return order_coin;
            }

            public void setOrder_coin(String order_coin) {
                this.order_coin = order_coin;
            }

            public String getOrder_count() {
                return order_count;
            }

            public void setOrder_count(String order_count) {
                this.order_count = order_count;
            }

            public String getOrder_single_coin() {
                return order_single_coin;
            }

            public void setOrder_single_coin(String order_single_coin) {
                this.order_single_coin = order_single_coin;
            }

            public String getOrder_appointment_time() {
                return order_appointment_time;
            }

            public void setOrder_appointment_time(String order_appointment_time) {
                this.order_appointment_time = order_appointment_time;
            }
        }
    }
}
