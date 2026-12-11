package com.reslibrarytwo.model;

import java.util.List;

/**
 */

public class HnRoomEarningsSearchModel extends BaseResponseModel {

    /**
     * d : {"stat_coin":1028389,"list":[{"gift_name":"招财小猪","total_coin":"1314","create_time":"1565150425"},{"gift_name":"爱你哟","total_coin":"11","create_time":"1565150330"}]}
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
         * stat_coin : 1028389
         * list : [{"gift_name":"招财小猪","total_coin":"1314","create_time":"1565150425"},{"gift_name":"爱你哟","total_coin":"11","create_time":"1565150330"}]
         */

        private int stat_coin;
        private List<ListBean> list;

        public int getStat_coin() {
            return stat_coin;
        }

        public void setStat_coin(int stat_coin) {
            this.stat_coin = stat_coin;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * gift_name : 招财小猪
             * total_coin : 1314
             * create_time : 1565150425
             */

            private String gift_name;
            private String total_coin;
            private String create_time;

            public String getGift_name() {
                return gift_name;
            }

            public void setGift_name(String gift_name) {
                this.gift_name = gift_name;
            }

            public String getTotal_coin() {
                return total_coin;
            }

            public void setTotal_coin(String total_coin) {
                this.total_coin = total_coin;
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
