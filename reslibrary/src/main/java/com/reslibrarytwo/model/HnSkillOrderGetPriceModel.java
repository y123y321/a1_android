package com.reslibrarytwo.model;

public class HnSkillOrderGetPriceModel extends BaseResponseModel {


    /**
     * d : {"skill_price_id":"2","skill_id":"26","skill_price":"12","accompany_type":"1","skill_unit_id":"86","technician_level":"1"}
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
         * skill_price_id : 2
         * skill_id : 26
         * skill_price : 12
         * accompany_type : 1
         * skill_unit_id : 86
         * technician_level : 1
         */

        private String skill_price_id;
        private String skill_id;
        private String skill_price;
        private String accompany_type;
        private String skill_unit_id;
        private String technician_level;
        private String skill_name;

        public String getSkill_name() {
            return skill_name;
        }

        public void setSkill_name(String skill_name) {
            this.skill_name = skill_name;
        }

        public String getSkill_price_id() {
            return skill_price_id;
        }

        public void setSkill_price_id(String skill_price_id) {
            this.skill_price_id = skill_price_id;
        }

        public String getSkill_id() {
            return skill_id;
        }

        public void setSkill_id(String skill_id) {
            this.skill_id = skill_id;
        }

        public String getSkill_price() {
            return skill_price;
        }

        public void setSkill_price(String skill_price) {
            this.skill_price = skill_price;
        }

        public String getAccompany_type() {
            return accompany_type;
        }

        public void setAccompany_type(String accompany_type) {
            this.accompany_type = accompany_type;
        }

        public String getSkill_unit_id() {
            return skill_unit_id;
        }

        public void setSkill_unit_id(String skill_unit_id) {
            this.skill_unit_id = skill_unit_id;
        }

        public String getTechnician_level() {
            return technician_level;
        }

        public void setTechnician_level(String technician_level) {
            this.technician_level = technician_level;
        }
    }
}
