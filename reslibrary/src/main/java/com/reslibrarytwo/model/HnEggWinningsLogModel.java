package com.reslibrarytwo.model;

import java.util.List;

/**
 */

public class HnEggWinningsLogModel extends BaseResponseModel {


    /**
     * d : {"list":[{"number":"100","create_time":"1566463622","gift_list":[{"gift_id":"64","gift_coin":"1","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190806/1565058483630303.png","gift_name":"幸运福袋","gift_number":22}]}]}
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
             * number : 100
             * create_time : 1566463622
             * gift_list : [{"gift_id":"64","gift_coin":"1","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190806/1565058483630303.png","gift_name":"幸运福袋","gift_number":22}]
             */

            private String number;
            private String create_time;
            private List<GiftListBean> gift_list;

            public String getNumber() {
                return number;
            }

            public void setNumber(String number) {
                this.number = number;
            }

            public String getCreate_time() {
                return create_time;
            }

            public void setCreate_time(String create_time) {
                this.create_time = create_time;
            }

            public List<GiftListBean> getGift_list() {
                return gift_list;
            }

            public void setGift_list(List<GiftListBean> gift_list) {
                this.gift_list = gift_list;
            }

            public static class GiftListBean {
                /**
                 * gift_id : 64
                 * gift_coin : 1
                 * gift_logo : https://tiantong-1259630769.image.myqcloud.com/image/20190806/1565058483630303.png
                 * gift_name : 幸运福袋
                 * gift_number : 22
                 */

                private String gift_id;
                private String gift_coin;
                private String gift_logo;
                private String gift_name;
                private int gift_number;

                public String getGift_id() {
                    return gift_id;
                }

                public void setGift_id(String gift_id) {
                    this.gift_id = gift_id;
                }

                public String getGift_coin() {
                    return gift_coin;
                }

                public void setGift_coin(String gift_coin) {
                    this.gift_coin = gift_coin;
                }

                public String getGift_logo() {
                    return gift_logo;
                }

                public void setGift_logo(String gift_logo) {
                    this.gift_logo = gift_logo;
                }

                public String getGift_name() {
                    return gift_name;
                }

                public void setGift_name(String gift_name) {
                    this.gift_name = gift_name;
                }

                public int getGift_number() {
                    return gift_number;
                }

                public void setGift_number(int gift_number) {
                    this.gift_number = gift_number;
                }
            }
        }
    }
}
