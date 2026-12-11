package com.reslibrarytwo.model;

import java.util.List;

/**
 */

public class HnGoodNumberModel extends BaseResponseModel {


    /**
     * d : {"list":[{"special_number_id":"1","special_number":"12345","special_number_name":"顺子","special_number_coin":"100000"},{"special_number_id":"2","special_number":"22222","special_number_name":"二货","special_number_coin":"222222"}]}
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
             * special_number_id : 1
             * special_number : 12345
             * special_number_name : 顺子
             * special_number_coin : 100000
             */

            private String special_number_id;
            private String special_number;
            private String special_number_name;
            private String special_number_coin;

            public String getSpecial_number_id() {
                return special_number_id;
            }

            public void setSpecial_number_id(String special_number_id) {
                this.special_number_id = special_number_id;
            }

            public String getSpecial_number() {
                return special_number;
            }

            public void setSpecial_number(String special_number) {
                this.special_number = special_number;
            }

            public String getSpecial_number_name() {
                return special_number_name;
            }

            public void setSpecial_number_name(String special_number_name) {
                this.special_number_name = special_number_name;
            }

            public String getSpecial_number_coin() {
                return special_number_coin;
            }

            public void setSpecial_number_coin(String special_number_coin) {
                this.special_number_coin = special_number_coin;
            }
        }
    }
}
