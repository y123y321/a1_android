package com.reslibrarytwo.model;

import android.text.TextUtils;

import java.util.List;

/**
 */

public class HnExchangeListModel extends BaseResponseModel {


    /**
     * d : {"list":[{"coin":"100","consume":"10.00","category":"cash"},{"coin":"300","consume":"30.00","category":"cash"},{"coin":"1000","consume":"100.00","category":"cash"}]}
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
        private ListBean custom_exchange_combo;
        private boolean allow_send_dot;

        private List<ListBounsBean> bounsList;

        private String organization_role;
        private String organization_role_name;
        private List<ListBounsBean> bonus_category;


        public String getOrganization_role() {
            return TextUtils.isEmpty(organization_role) ? organization_role_name : organization_role;
        }

        public void setOrganization_role(String organization_role) {
            this.organization_role = organization_role;
        }

        public String getOrganization_role_name() {
            return organization_role_name;
        }

        public void setOrganization_role_name(String organization_role_name) {
            this.organization_role_name = organization_role_name;
        }

        public boolean isAllow_send_dot() {
            return allow_send_dot;
        }

        public void setAllow_send_dot(boolean allow_send_dot) {
            this.allow_send_dot = allow_send_dot;
        }

        public List<ListBounsBean> getBonus_category() {
            return bonus_category == null ? bounsList : bonus_category;
        }

        public void setBonus_category(List<ListBounsBean> bonus_category) {
            this.bonus_category = bonus_category;
        }

        public List<ListBounsBean> getBounsList() {
            return bonus_category == null ? bounsList : bonus_category;
        }

        public void setBounsList(List<ListBounsBean> bounsList) {
            this.bounsList = bounsList;
        }

        public ListBean getCustom_exchange_combo() {
            return custom_exchange_combo;
        }

        public void setCustom_exchange_combo(ListBean custom_exchange_combo) {
            this.custom_exchange_combo = custom_exchange_combo;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * coin : 100
             * consume : 10.00
             * category : cash
             */

            private String coin;
            private String consume;
            private String combo_id;
            private String category;

            public String getCombo_id() {
                return combo_id;
            }

            public void setCombo_id(String combo_id) {
                this.combo_id = combo_id;
            }

            public String getCoin() {
                if(TextUtils.isEmpty(coin))coin="0";
                return coin;
            }

            public void setCoin(String coin) {
                this.coin = coin;
            }

            public String getConsume() {
                return consume;
            }

            public void setConsume(String consume) {
                this.consume = consume;
            }

            public String getCategory() {
                return category;
            }

            public void setCategory(String category) {
                this.category = category;
            }
        }

        public static class ListBounsBean {
            private String user_bonus_category_id;
            private String user_bonus_category_name;

            public String getUser_bonus_category_id() {
                return user_bonus_category_id;
            }

            public void setUser_bonus_category_id(String user_bonus_category_id) {
                this.user_bonus_category_id = user_bonus_category_id;
            }

            public String getUser_bonus_category_name() {
                return user_bonus_category_name;
            }

            public void setUser_bonus_category_name(String user_bonus_category_name) {
                this.user_bonus_category_name = user_bonus_category_name;
            }
        }
    }
}
