package com.reslibrarytwo.model;

import java.util.List;

public class HnSelectSelectPriceModel extends BaseResponseModel {

    /**
     * d : {"list":[{"technician_level_level":"1","technician_level_name":"新人","is_selected":"Y","can_use":"Y","price_list":[{"accompany_type":"文字+语音条","skill_price":"20","skill_unit_name":"一小时"},{"accompany_type":"文字+语音条","skill_price":"40","skill_unit_name":"一天"},{"accompany_type":"文字+语音条","skill_price":"10","skill_unit_name":"一周"},{"accompany_type":"文字+语音条","skill_price":"10","skill_unit_name":"两周"},{"accompany_type":"连麦","skill_price":"10","skill_unit_name":"一小时"},{"accompany_type":"连麦","skill_price":"10","skill_unit_name":"一天"},{"accompany_type":"连麦","skill_price":"10","skill_unit_name":"一周"},{"accompany_type":"连麦","skill_price":"10","skill_unit_name":"两周"}]},{"technician_level_level":"2","technician_level_name":"优质","is_selected":"N","can_use":"N","price_list":[{"accompany_type":"文字+语音条","skill_price":"20","skill_unit_name":"一小时"},{"accompany_type":"文字+语音条","skill_price":"40","skill_unit_name":"一天"},{"accompany_type":"文字+语音条","skill_price":"10","skill_unit_name":"一周"},{"accompany_type":"文字+语音条","skill_price":"10","skill_unit_name":"两周"},{"accompany_type":"连麦","skill_price":"10","skill_unit_name":"一小时"},{"accompany_type":"连麦","skill_price":"10","skill_unit_name":"一天"},{"accompany_type":"连麦","skill_price":"10","skill_unit_name":"一周"},{"accompany_type":"连麦","skill_price":"10","skill_unit_name":"两周"}]}]}
     * r : 528.37300300598ms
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
             * technician_level_level : 1
             * technician_level_name : 新人
             * is_selected : Y
             * can_use : Y
             * price_list : [{"accompany_type":"文字+语音条","skill_price":"20","skill_unit_name":"一小时"},{"accompany_type":"文字+语音条","skill_price":"40","skill_unit_name":"一天"},{"accompany_type":"文字+语音条","skill_price":"10","skill_unit_name":"一周"},{"accompany_type":"文字+语音条","skill_price":"10","skill_unit_name":"两周"},{"accompany_type":"连麦","skill_price":"10","skill_unit_name":"一小时"},{"accompany_type":"连麦","skill_price":"10","skill_unit_name":"一天"},{"accompany_type":"连麦","skill_price":"10","skill_unit_name":"一周"},{"accompany_type":"连麦","skill_price":"10","skill_unit_name":"两周"}]
             */

            private String technician_level_level;
            private String technician_level_name;
            private String is_selected;
            private String can_use;
            private List<PriceListBean> price_list;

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

            public String getIs_selected() {
                return is_selected;
            }

            public void setIs_selected(String is_selected) {
                this.is_selected = is_selected;
            }

            public String getCan_use() {
                return can_use;
            }

            public void setCan_use(String can_use) {
                this.can_use = can_use;
            }

            public List<PriceListBean> getPrice_list() {
                return price_list;
            }

            public void setPrice_list(List<PriceListBean> price_list) {
                this.price_list = price_list;
            }

            public static class PriceListBean {
                /**
                 * accompany_type : 文字+语音条
                 * skill_price : 20
                 * skill_unit_name : 一小时
                 */

                private String accompany_type;
                private String skill_price;
                private String skill_unit_name;

                public String getAccompany_type() {
                    return accompany_type;
                }

                public void setAccompany_type(String accompany_type) {
                    this.accompany_type = accompany_type;
                }

                public String getSkill_price() {
                    return skill_price;
                }

                public void setSkill_price(String skill_price) {
                    this.skill_price = skill_price;
                }

                public String getSkill_unit_name() {
                    return skill_unit_name;
                }

                public void setSkill_unit_name(String skill_unit_name) {
                    this.skill_unit_name = skill_unit_name;
                }
            }
        }
    }
}
