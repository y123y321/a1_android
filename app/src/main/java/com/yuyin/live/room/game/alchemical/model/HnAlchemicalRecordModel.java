package com.yuyin.live.room.game.alchemical.model;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.ArrayList;
import java.util.List;

public class HnAlchemicalRecordModel extends BaseResponseModel {

    /**
     * d : {"record":[{"alchemy_gift_synthesis_record_gift_id":"53","alchemy_alchemy_gift_synthesis_record_gift_number":"1","alchemy_gift_synthesis_record_operate_type":"2","alchemy_gift_synthesis_record_createtime":"1628479310","gift_info":{"gift_id":"53","gift_name":"豪华游艇","gift_source":"https://tiantong-1259630769.image.myqcloud.com/file/20190805/1564979405242306.zip","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184426816783.png","gift_coin":"33440"}},{"alchemy_gift_synthesis_record_gift_id":"53","alchemy_alchemy_gift_synthesis_record_gift_number":"1","alchemy_gift_synthesis_record_operate_type":"2","alchemy_gift_synthesis_record_createtime":"1628479327","gift_info":{"gift_id":"53","gift_name":"豪华游艇","gift_source":"https://tiantong-1259630769.image.myqcloud.com/file/20190805/1564979405242306.zip","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184426816783.png","gift_coin":"33440"}},{"alchemy_gift_synthesis_record_gift_id":"53","alchemy_alchemy_gift_synthesis_record_gift_number":"1","alchemy_gift_synthesis_record_operate_type":"2","alchemy_gift_synthesis_record_createtime":"1628505136","gift_info":{"gift_id":"53","gift_name":"豪华游艇","gift_source":"https://tiantong-1259630769.image.myqcloud.com/file/20190805/1564979405242306.zip","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184426816783.png","gift_coin":"33440"}}]}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private List<RecordBean> record;

        public List<RecordBean> getRecord() {
            if (record == null){
                record = new ArrayList<>();
            }
            return record;
        }

        public void setRecord(List<RecordBean> record) {
            this.record = record;
        }

        public static class RecordBean {
            /**
             * alchemy_gift_synthesis_record_gift_id : 53
             * alchemy_alchemy_gift_synthesis_record_gift_number : 1
             * alchemy_gift_synthesis_record_operate_type : 2
             * alchemy_gift_synthesis_record_createtime : 1628479310
             * gift_info : {"gift_id":"53","gift_name":"豪华游艇","gift_source":"https://tiantong-1259630769.image.myqcloud.com/file/20190805/1564979405242306.zip","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184426816783.png","gift_coin":"33440"}
             */

            private String alchemy_gift_synthesis_record_gift_id;
            private String alchemy_alchemy_gift_synthesis_record_gift_number;
            private String alchemy_gift_synthesis_record_operate_type;
            private String alchemy_gift_synthesis_record_createtime;
            private GiftInfoBean gift_info;
            private String alchemy_gift_synthesis_record_type;

            public String getAlchemy_gift_synthesis_record_type() {
                return alchemy_gift_synthesis_record_type;
            }

            public void setAlchemy_gift_synthesis_record_type(String alchemy_gift_synthesis_record_type) {
                this.alchemy_gift_synthesis_record_type = alchemy_gift_synthesis_record_type;
            }

            public String getAlchemy_gift_synthesis_record_gift_id() {
                return alchemy_gift_synthesis_record_gift_id;
            }

            public void setAlchemy_gift_synthesis_record_gift_id(String alchemy_gift_synthesis_record_gift_id) {
                this.alchemy_gift_synthesis_record_gift_id = alchemy_gift_synthesis_record_gift_id;
            }

            public String getAlchemy_alchemy_gift_synthesis_record_gift_number() {
                return alchemy_alchemy_gift_synthesis_record_gift_number;
            }

            public void setAlchemy_alchemy_gift_synthesis_record_gift_number(String alchemy_alchemy_gift_synthesis_record_gift_number) {
                this.alchemy_alchemy_gift_synthesis_record_gift_number = alchemy_alchemy_gift_synthesis_record_gift_number;
            }

            public String getAlchemy_gift_synthesis_record_operate_type() {
                return alchemy_gift_synthesis_record_operate_type;
            }

            public void setAlchemy_gift_synthesis_record_operate_type(String alchemy_gift_synthesis_record_operate_type) {
                this.alchemy_gift_synthesis_record_operate_type = alchemy_gift_synthesis_record_operate_type;
            }

            public String getAlchemy_gift_synthesis_record_createtime() {
                return alchemy_gift_synthesis_record_createtime;
            }

            public void setAlchemy_gift_synthesis_record_createtime(String alchemy_gift_synthesis_record_createtime) {
                this.alchemy_gift_synthesis_record_createtime = alchemy_gift_synthesis_record_createtime;
            }

            public GiftInfoBean getGift_info() {
                return gift_info;
            }

            public void setGift_info(GiftInfoBean gift_info) {
                this.gift_info = gift_info;
            }

            public static class GiftInfoBean {
                /**
                 * gift_id : 53
                 * gift_name : 豪华游艇
                 * gift_source : https://tiantong-1259630769.image.myqcloud.com/file/20190805/1564979405242306.zip
                 * gift_logo : https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184426816783.png
                 * gift_coin : 33440
                 */

                private String gift_id;
                private String gift_name;
                private String gift_source;
                private String gift_logo;
                private String gift_coin;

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

                public String getGift_source() {
                    return gift_source;
                }

                public void setGift_source(String gift_source) {
                    this.gift_source = gift_source;
                }

                public String getGift_logo() {
                    return gift_logo;
                }

                public void setGift_logo(String gift_logo) {
                    this.gift_logo = gift_logo;
                }

                public String getGift_coin() {
                    return gift_coin;
                }

                public void setGift_coin(String gift_coin) {
                    this.gift_coin = gift_coin;
                }
            }
        }
    }
}
