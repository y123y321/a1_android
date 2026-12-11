package com.reslibrarytwo.model;

import java.util.List;

public class BidingRuleModel extends BaseResponseModel {
    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private String caption;
        private List<ListBean> intimacy_categorys;

        public List<ListBean> getIntimacy_categorys() {
            return intimacy_categorys;
        }

        public void setIntimacy_categorys(List<ListBean> intimacy_categorys) {
            this.intimacy_categorys = intimacy_categorys;
        }

        public String getCaption() {
            return caption;
        }

        public void setCaption(String caption) {
            this.caption = caption;
        }
    }

    public static class ListBean {
        private String intimacy_category_id;
        private String intimacy_category_name;
        private String intimacy_category_icon_1;
        private String intimacy_category_declaration;

        public String getIntimacy_category_id() {
            return intimacy_category_id;
        }

        public void setIntimacy_category_id(String intimacy_category_id) {
            this.intimacy_category_id = intimacy_category_id;
        }

        public String getIntimacy_category_name() {
            return intimacy_category_name;
        }

        public void setIntimacy_category_name(String intimacy_category_name) {
            this.intimacy_category_name = intimacy_category_name;
        }

        public String getIntimacy_category_icon_1() {
            return intimacy_category_icon_1;
        }

        public void setIntimacy_category_icon_1(String intimacy_category_icon_1) {
            this.intimacy_category_icon_1 = intimacy_category_icon_1;
        }

        public String getIntimacy_category_declaration() {
            return intimacy_category_declaration;
        }

        public void setIntimacy_category_declaration(String intimacy_category_declaration) {
            this.intimacy_category_declaration = intimacy_category_declaration;
        }
    }
}
