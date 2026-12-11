package com.yuyin.live.room.model.pk;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.ArrayList;
import java.util.List;

public class HnRoomPkRewardModel {


    /**
     * type : send_pk_reward_notify
     * msg : PK场次奖励通知
     * data : {"gift_list":[{"gift_name":"爱心翡翠","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20210205/1612508313661890.png","gift_coin":"5200"},{"gift_name":"孔明灯","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190904/1567581850664298.png","gift_coin":"520"},{"gift_name":"幸运福袋","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190806/1565058483630303.png","gift_coin":"1"},{"gift_name":"四叶草","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190807/1565160041730358.png","gift_coin":"1"},{"gift_name":"旋转木马","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190809/1565317499144196.png","gift_coin":"1"},{"gift_name":"吊坠","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190904/1567590260200267.png","gift_coin":"1"}]}
     */

    private String type;
    private String msg;
    private DataBean data;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public DataBean getData() {
        return data;
    }

    public void setData(DataBean data) {
        this.data = data;
    }

    public static class DataBean {
        private List<GiftListBean> gift_list;

        public List<GiftListBean> getGift_list() {
            if (gift_list == null){
                gift_list = new ArrayList<>();
            }
            return gift_list;
        }

        public void setGift_list(List<GiftListBean> gift_list) {
            this.gift_list = gift_list;
        }

        public static class GiftListBean implements Parcelable {
            /**
             * gift_name : 爱心翡翠
             * gift_logo : https://tiantong-1259630769.image.myqcloud.com/image/20210205/1612508313661890.png
             * gift_coin : 5200
             */

            private String gift_name;
            private String gift_logo;
            private String gift_coin;

            public GiftListBean() {
            }

            protected GiftListBean(Parcel in) {
                gift_name = in.readString();
                gift_logo = in.readString();
                gift_coin = in.readString();
            }

            public static final Creator<GiftListBean> CREATOR = new Creator<GiftListBean>() {
                @Override
                public GiftListBean createFromParcel(Parcel in) {
                    return new GiftListBean(in);
                }

                @Override
                public GiftListBean[] newArray(int size) {
                    return new GiftListBean[size];
                }
            };

            public String getGift_name() {
                return gift_name;
            }

            public void setGift_name(String gift_name) {
                this.gift_name = gift_name;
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

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(gift_name);
                dest.writeString(gift_logo);
                dest.writeString(gift_coin);
            }
        }
    }
}
