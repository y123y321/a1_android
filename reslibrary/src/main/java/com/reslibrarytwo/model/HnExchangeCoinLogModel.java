package com.reslibrarytwo.model;

import java.util.List;

/**
 */

public class HnExchangeCoinLogModel extends BaseResponseModel {

    /**
     * d : {"list":[{"coin":"100","consume":"10.00","category":"cash","create_time":"1539750178"},{"coin":"300","consume":"30.00","category":"cash","create_time":"1539750178"},{"coin":"1000","consume":"100.00","category":"cash","create_time":"1539750178"}]}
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
             * coin : 100
             * consume : 10.00
             * category : cash
             * create_time : 1539750178
             */

            private String coin;
            private String consume;
            private String category;
            private String create_time;

            public String getCoin() {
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

            public String getCreate_time() {
                return create_time;
            }

            public void setCreate_time(String create_time) {
                this.create_time = create_time;
            }
        }
    }
}
