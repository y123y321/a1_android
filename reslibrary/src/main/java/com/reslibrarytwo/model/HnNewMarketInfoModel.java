package com.reslibrarytwo.model;

import java.util.List;

public class HnNewMarketInfoModel extends BaseResponseModel {


    /**
     * d : {"new_market_user_desc":"哈哈哈哈哈哈","new_market_user_voice_url":"","new_market_user_duration":0,"new_market_user_status":"open","rule_url":"","list":[{"skill_id":"26","skill_name":"虚拟恋人","skill_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20210521/1621568144135078.png","skill_icon_v2":"https://tiantong-1259630769.image.myqcloud.com/image/20210407/1617800736407973.png","skill_icon_v3":"https://tiantong-1259630769.image.myqcloud.com/image/20210407/1617800740144841.png","skill_market_accompany":"连麦","skill_market_unit":"1小时","skill_market_coin":"1","selected":"Y"}]}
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
         * new_market_user_desc : 哈哈哈哈哈哈
         * new_market_user_voice_url :
         * new_market_user_duration : 0
         * new_market_user_status : open
         * rule_url :
         * list : [{"skill_id":"26","skill_name":"虚拟恋人","skill_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20210521/1621568144135078.png","skill_icon_v2":"https://tiantong-1259630769.image.myqcloud.com/image/20210407/1617800736407973.png","skill_icon_v3":"https://tiantong-1259630769.image.myqcloud.com/image/20210407/1617800740144841.png","skill_market_accompany":"连麦","skill_market_unit":"1小时","skill_market_coin":"1","selected":"Y"}]
         */

        private String market_user_desc;
        private String market_user_voice_url;
        private String market_user_duration;
        private String market_user_status;
        private String rule_url;
        private List<ListBean> list;

        public String getNew_market_user_desc() {
            return market_user_desc;
        }

        public void setNew_market_user_desc(String market_user_desc) {
            this.market_user_desc = market_user_desc;
        }

        public String getNew_market_user_voice_url() {
            return market_user_voice_url;
        }

        public void setNew_market_user_voice_url(String market_user_voice_url) {
            this.market_user_voice_url = market_user_voice_url;
        }

        public String getNew_market_user_duration() {
            return market_user_duration;
        }

        public void setNew_market_user_duration(String market_user_duration) {
            this.market_user_duration = market_user_duration;
        }

        public String getNew_market_user_status() {
            return market_user_status;
        }

        public void setNew_market_user_status(String new_market_user_status) {
            this.market_user_status = new_market_user_status;
        }

        public String getRule_url() {
            return rule_url;
        }

        public void setRule_url(String rule_url) {
            this.rule_url = rule_url;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * skill_id : 26
             * skill_name : 虚拟恋人
             * skill_icon : https://tiantong-1259630769.image.myqcloud.com/image/20210521/1621568144135078.png
             * skill_icon_v2 : https://tiantong-1259630769.image.myqcloud.com/image/20210407/1617800736407973.png
             * skill_icon_v3 : https://tiantong-1259630769.image.myqcloud.com/image/20210407/1617800740144841.png
             * skill_market_accompany : 连麦
             * skill_market_unit : 1小时
             * skill_market_coin : 1
             * selected : Y
             */

            private String skill_id;
            private String skill_name;
            private String skill_icon;
            private String skill_icon_v2;
            private String skill_icon_v3;
            private String skill_market_accompany;
            private String skill_market_unit;
            private String skill_market_coin;
            private String selected;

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

            public String getSkill_icon_v2() {
                return skill_icon_v2;
            }

            public void setSkill_icon_v2(String skill_icon_v2) {
                this.skill_icon_v2 = skill_icon_v2;
            }

            public String getSkill_icon_v3() {
                return skill_icon_v3;
            }

            public void setSkill_icon_v3(String skill_icon_v3) {
                this.skill_icon_v3 = skill_icon_v3;
            }

            public String getSkill_market_accompany() {
                return skill_market_accompany;
            }

            public void setSkill_market_accompany(String skill_market_accompany) {
                this.skill_market_accompany = skill_market_accompany;
            }

            public String getSkill_market_unit() {
                return skill_market_unit;
            }

            public void setSkill_market_unit(String skill_market_unit) {
                this.skill_market_unit = skill_market_unit;
            }

            public String getSkill_market_coin() {
                return skill_market_coin;
            }

            public void setSkill_market_coin(String skill_market_coin) {
                this.skill_market_coin = skill_market_coin;
            }

            public String getSelected() {
                return selected;
            }

            public void setSelected(String selected) {
                this.selected = selected;
            }
        }
    }
}
