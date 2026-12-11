package com.reslibrarytwo.model;

import android.text.TextUtils;

import java.util.List;

public class HnMineSkillModel extends BaseResponseModel{


    /**
     * d : {"list":[{"technician_id":"7","skill_icon":"http://yingyanlive-1256015004.image.myqcloud.com/image/20180418/1524019933186572.png","skill_name":"唱歌","technician_coin":"40","skill_single_unit":"半小时","technician_open_flg":"Y","technician_check_status":"Y","technician_user_top_flg":"Y"},{"technician_id":"5","skill_icon":"http://yingyanlive-1256015004.image.myqcloud.com/image/20180418/1524019933186572.png","skill_name":"王者荣耀","technician_coin":"30","skill_single_unit":"半小时","technician_open_flg":"Y","technician_check_status":"Y","technician_user_top_flg":"N"}]}
     * r : 14.514923095703ms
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
        private String top_technician_id;
        private String user_receive_order_demand_notice_flg;
        private String technician_user_five_response;//陪陪5分钟响应开关状态
        private String market_status;//是否有萌新集市板块

        public String getNew_market_status() {
            return market_status;
        }

        public void setNew_market_status(String new_market_status) {
            this.market_status = new_market_status;
        }

        public String getTechnician_user_five_response() {
            return technician_user_five_response;
        }

        public void setTechnician_user_five_response(String technician_user_five_response) {
            this.technician_user_five_response = technician_user_five_response;
        }

        public String getUser_receive_order_demand_notice_flg() {
            return user_receive_order_demand_notice_flg;
        }

        public void setUser_receive_order_demand_notice_flg(String user_receive_order_demand_notice_flg) {
            this.user_receive_order_demand_notice_flg = user_receive_order_demand_notice_flg;
        }

        public String getTop_technician_id() {
            return top_technician_id;
        }

        public void setTop_technician_id(String top_technician_id) {
            this.top_technician_id = top_technician_id;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * technician_id : 7
             * skill_icon : http://yingyanlive-1256015004.image.myqcloud.com/image/20180418/1524019933186572.png
             * skill_name : 唱歌
             * technician_coin : 40
             * skill_single_unit : 半小时
             * technician_open_flg : Y
             * technician_check_status : Y
             * technician_user_top_flg : Y
             */

            private String technician_id;
            private String skill_icon;
            private String skill_name;
            private String technician_coin;
            private String skill_single_unit;
            private String technician_open_flg;
            private String technician_check_status;
            private String technician_user_top_flg;
            private String technician_receive_flg;
            private String technician_skill_tags;
            private String skill_slogan;
            private String skill_text_color;
            private String skill_icon_v3;
            private String skill_icon_v2;
            private String certification_flg;
            private String skill_intro;
            private String is_heartbeat_skill;

            public String getIs_heartbeat_skill() {
                return is_heartbeat_skill;
            }

            public void setIs_heartbeat_skill(String is_heartbeat_skill) {
                this.is_heartbeat_skill = is_heartbeat_skill;
            }

            public String getSkill_intro() {
                return skill_intro;
            }

            public void setSkill_intro(String skill_intro) {
                this.skill_intro = skill_intro;
            }

            public String getCertification_flg() {
                return certification_flg;
            }

            public void setCertification_flg(String certification_flg) {
                this.certification_flg = certification_flg;
            }

            public String getSkill_slogan() {
                if (!TextUtils.isEmpty(skill_slogan)){
                    if (skill_slogan.contains("**")){
                        skill_slogan = skill_slogan.replace("**","\n");
                    }
                }
                return skill_slogan;
            }

            public void setSkill_slogan(String skill_slogan) {
                this.skill_slogan = skill_slogan;
            }

            public String getSkill_text_color() {
                return skill_text_color;
            }

            public void setSkill_text_color(String skill_text_color) {
                this.skill_text_color = skill_text_color;
            }

            public String getSkill_icon_v3() {
                return skill_icon_v3;
            }

            public void setSkill_icon_v3(String skill_icon_v3) {
                this.skill_icon_v3 = skill_icon_v3;
            }

            public String getSkill_icon_v2() {
                return skill_icon_v2;
            }

            public void setSkill_icon_v2(String skill_icon_v2) {
                this.skill_icon_v2 = skill_icon_v2;
            }

            public String getTechnician_skill_tags() {
                return technician_skill_tags;
            }

            public void setTechnician_skill_tags(String technician_skill_tags) {
                this.technician_skill_tags = technician_skill_tags;
            }

            public String getTechnician_receive_flg() {
                return technician_receive_flg;
            }

            public void setTechnician_receive_flg(String technician_receive_flg) {
                this.technician_receive_flg = technician_receive_flg;
            }

            public String getTechnician_id() {
                return technician_id;
            }

            public void setTechnician_id(String technician_id) {
                this.technician_id = technician_id;
            }

            public String getSkill_icon() {
                return skill_icon;
            }

            public void setSkill_icon(String skill_icon) {
                this.skill_icon = skill_icon;
            }

            public String getSkill_name() {
                return skill_name;
            }

            public void setSkill_name(String skill_name) {
                this.skill_name = skill_name;
            }

            public String getTechnician_coin() {
                return technician_coin;
            }

            public void setTechnician_coin(String technician_coin) {
                this.technician_coin = technician_coin;
            }

            public String getSkill_single_unit() {
                return skill_single_unit;
            }

            public void setSkill_single_unit(String skill_single_unit) {
                this.skill_single_unit = skill_single_unit;
            }

            public String getTechnician_open_flg() {
                return technician_open_flg;
            }

            public void setTechnician_open_flg(String technician_open_flg) {
                this.technician_open_flg = technician_open_flg;
            }

            public String getTechnician_check_status() {
                return technician_check_status;
            }

            public void setTechnician_check_status(String technician_check_status) {
                this.technician_check_status = technician_check_status;
            }

            public String getTechnician_user_top_flg() {
                return technician_user_top_flg;
            }

            public void setTechnician_user_top_flg(String technician_user_top_flg) {
                this.technician_user_top_flg = technician_user_top_flg;
            }
        }
    }
}
