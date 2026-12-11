package com.reslibrarytwo.model;

import java.util.List;

/**
 */

public class HnSkillTabModel extends BaseResponseModel {


    /**
     * d : {"list":[{"skill_id":"2","skill_name":"王者荣耀","skill_icon":"http://yingyanlive-1256015004.image.myqcloud.com/image/20180418/1524019933186572.png"}]}
     * r : 14.059066772461ms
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
        private String recommend_room_id;
        private String fast_order_room_id;
        private String technician_show_avatar;

        public String getTechnician_show_avatar() {
            return technician_show_avatar;
        }

        public void setTechnician_show_avatar(String technician_show_avatar) {
            this.technician_show_avatar = technician_show_avatar;
        }

        public String getFast_order_room_id() {
            return fast_order_room_id;
        }

        public void setFast_order_room_id(String fast_order_room_id) {
            this.fast_order_room_id = fast_order_room_id;
        }

        public String getRecommend_room_id() {
            return recommend_room_id;
        }

        public void setRecommend_room_id(String recommend_room_id) {
            this.recommend_room_id = recommend_room_id;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * skill_id : 2
             * skill_name : 王者荣耀
             * skill_icon : http://yingyanlive-1256015004.image.myqcloud.com/image/20180418/1524019933186572.png
             */

            private String skill_id;
            private String skill_name;
            private String skill_icon;

            public String getSkill_id() {
                return skill_id;
            }

            public void setSkill_id(String skill_id) {
                this.skill_id = skill_id;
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
        }
    }
}
