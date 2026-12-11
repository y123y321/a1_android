package com.yuyin.live.room.game.alchemical.model;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.annotations.SerializedName;
import com.reslibrarytwo.model.BaseResponseModel;

public class HnRoomAlchemicalResultModel extends BaseResponseModel {

    /**
     * d : {"result":"loss","giftInfo":{"gift_id":"51","gift_name":"清凉一夏","gift_coin":"1000","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184393986540.png","gift_source":"https://tiantong-1259630769.image.myqcloud.com/file/20190805/1564979008815712.zip"}}
     * r : 49.072027206421ms
     */
    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean implements Parcelable {
        /**
         * result : loss
         * giftInfo : {"gift_id":"51","gift_name":"清凉一夏","gift_coin":"1000","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184393986540.png","gift_source":"https://tiantong-1259630769.image.myqcloud.com/file/20190805/1564979008815712.zip"}
         */
        @SerializedName("result")
        private String resultX;
        private GiftInfoBean giftInfo;

        protected DBean(Parcel in) {
            resultX = in.readString();
            giftInfo = in.readParcelable(GiftInfoBean.class.getClassLoader());
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(resultX);
            dest.writeParcelable(giftInfo, flags);
        }

        @Override
        public int describeContents() {
            return 0;
        }

        public static final Creator<DBean> CREATOR = new Creator<DBean>() {
            @Override
            public DBean createFromParcel(Parcel in) {
                return new DBean(in);
            }

            @Override
            public DBean[] newArray(int size) {
                return new DBean[size];
            }
        };

        public String getResultX() {
            return resultX;
        }

        public void setResultX(String resultX) {
            this.resultX = resultX;
        }

        public GiftInfoBean getGiftInfo() {
            return giftInfo;
        }

        public void setGiftInfo(GiftInfoBean giftInfo) {
            this.giftInfo = giftInfo;
        }

        public static class GiftInfoBean implements Parcelable {
            /**
             * gift_id : 51
             * gift_name : 清凉一夏
             * gift_coin : 1000
             * gift_logo : https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184393986540.png
             * gift_source : https://tiantong-1259630769.image.myqcloud.com/file/20190805/1564979008815712.zip
             */

            private String gift_id;
            private String gift_name;
            private String gift_coin;
            private String gift_logo;
            private String gift_source;
            private String count;

            protected GiftInfoBean(Parcel in) {
                gift_id = in.readString();
                gift_name = in.readString();
                gift_coin = in.readString();
                gift_logo = in.readString();
                gift_source = in.readString();
                count = in.readString();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(gift_id);
                dest.writeString(gift_name);
                dest.writeString(gift_coin);
                dest.writeString(gift_logo);
                dest.writeString(gift_source);
                dest.writeString(count);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<GiftInfoBean> CREATOR = new Creator<GiftInfoBean>() {
                @Override
                public GiftInfoBean createFromParcel(Parcel in) {
                    return new GiftInfoBean(in);
                }

                @Override
                public GiftInfoBean[] newArray(int size) {
                    return new GiftInfoBean[size];
                }
            };

            public String getGift_count() {
                return count;
            }

            public void setGift_count(String gift_count) {
                this.count = gift_count;
            }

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

            public String getGift_source() {
                return gift_source;
            }

            public void setGift_source(String gift_source) {
                this.gift_source = gift_source;
            }
        }
    }
}
