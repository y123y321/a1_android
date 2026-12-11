package com.yuyin.live.ui.eggfrenzy.model;

import com.reslibrarytwo.model.BaseResponseModel;
import com.yuyin.live.room.entity.HnRoomImMsgEntity;

import java.io.Serializable;
import java.util.List;

/**
 */

public class HnEggHammerModel extends BaseResponseModel {

    /**
     * d : {"hammer_number":100,"gift":[{"gift_id":"110","gift_name":"小玩柚","gift_coin":"10","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190807/1565160120551740.png","gift_number":7},{"gift_id":"119","gift_name":"打call","gift_coin":"88","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190807/1565159998335412.png","gift_number":2},{"gift_id":"121","gift_name":"喜欢你","gift_coin":"50","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190807/1565160135510338.png","gift_number":1}]}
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
         * hammer_number : 100
         * gift : [{"gift_id":"110","gift_name":"小玩柚","gift_coin":"10","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190807/1565160120551740.png","gift_number":7},{"gift_id":"119","gift_name":"打call","gift_coin":"88","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190807/1565159998335412.png","gift_number":2},{"gift_id":"121","gift_name":"喜欢你","gift_coin":"50","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190807/1565160135510338.png","gift_number":1}]
         */
        private HnRoomImMsgEntity msg_push_data;
        private int hammer_number;
        private List<GiftBean> gift;

        public HnRoomImMsgEntity getMsg_push_data() {
            return msg_push_data;
        }

        public void setMsg_push_data(HnRoomImMsgEntity msg_push_data) {
            this.msg_push_data = msg_push_data;
        }

        public int getHammer_number() {
            return hammer_number;
        }

        public void setHammer_number(int hammer_number) {
            this.hammer_number = hammer_number;
        }

        public List<GiftBean> getGift() {
            return gift;
        }

        public void setGift(List<GiftBean> gift) {
            this.gift = gift;
        }

        public static class GiftBean implements Serializable{
            /**
             * gift_id : 110
             * gift_name : 小玩柚
             * gift_coin : 10
             * gift_logo : https://tiantong-1259630769.image.myqcloud.com/image/20190807/1565160120551740.png
             * gift_number : 7
             */

            private String gift_id;
            private String gift_name;
            private String gift_coin;
            private String gift_logo;
            private int gift_number;

            public String getGift_id() {
                return gift_id;
            }

            public void setGift_id(String gift_id) {
                this.gift_id = gift_id;
            }

            public String getGift_name() {
                return gift_name;
            }

            public void setGift_name(String gift_name) {
                this.gift_name = gift_name;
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

            public int getGift_number() {
                return gift_number;
            }

            public void setGift_number(int gift_number) {
                this.gift_number = gift_number;
            }
        }
    }
}
