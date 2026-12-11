package com.yuyin.live.ui.gift;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

import com.reslibrarytwo.model.BaseResponseModel;
import com.yuyin.live.room.entity.HnRoomImGiftMsgEntity;

import java.util.ArrayList;
import java.util.List;

/**
 */

public class HnSendGiftModel extends BaseResponseModel {


    /**
     * d : {"gift_id":"1","gift_name":"气球钻戒","gift_logo":"https://lebolive-1255651273.image.myqcloud.com/image/20190529/1559114686570463.png","gift_number":"10","user_list":[{"user_id":"17","user_nickname":"呼伦贝尔的小卞","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/06/04/0eb5c42c9b.jpg"},{"user_id":"18","user_nickname":"咸宁的碰碰香","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/05/21/1558404577974.png"}],"user_coin":80}
     */

    private DBean d;

    public HnSendGiftModel(int code, String msg) {
        super(code,msg);
    }

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        /**
         * gift_id : 1
         * gift_name : 气球钻戒
         * gift_logo : https://lebolive-1255651273.image.myqcloud.com/image/20190529/1559114686570463.png
         * gift_number : 10
         * user_list : [{"user_id":"17","user_nickname":"呼伦贝尔的小卞","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/06/04/0eb5c42c9b.jpg"},{"user_id":"18","user_nickname":"咸宁的碰碰香","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/05/21/1558404577974.png"}]
         * user_coin : 80
         */

        private String gift_id;
        private String gift_name;
        private String gift_logo;
        private String gift_number;
        private String item_number;
        private String user_coin;
        private String user_score;
        private String rich_exp;
        private String charm_exp;
        private String gift_source;

        private ArrayList<RewardListBean> reward_list;
        private ArrayList<GiftListBean> gift_list;
        private String btn_href;
        private String title_img_url;
        private String btn_img_url;
        private List<HnRoomImGiftMsgEntity.DataBean> push_data;
        private List<HnRoomImGiftMsgEntity.DataBean> push_data_user;

        private HnRoomImGiftMsgEntity msg_push_data;

        public List<HnRoomImGiftMsgEntity.DataBean> getPush_data_user() {
            return push_data_user;
        }

        public void setPush_data_user(List<HnRoomImGiftMsgEntity.DataBean> push_data_user) {
            this.push_data_user = push_data_user;
        }

        public List<HnRoomImGiftMsgEntity.DataBean> getPush_data() {
            return push_data;
        }

        public void setPush_data(List<HnRoomImGiftMsgEntity.DataBean> push_data) {
            this.push_data = push_data;
        }

        public ArrayList<GiftListBean> getGift_list() {
            return gift_list;
        }

        public void setGift_list(ArrayList<GiftListBean> gift_list) {
            this.gift_list = gift_list;
        }

        public HnRoomImGiftMsgEntity getMsg_push_data() {
            return msg_push_data;
        }

        public void setMsg_push_data(HnRoomImGiftMsgEntity msg_push_data) {
            this.msg_push_data = msg_push_data;
        }

        public String getBtn_href() {
            return btn_href;
        }

        public void setBtn_href(String btn_href) {
            this.btn_href = btn_href;
        }

        public String getTitle_img_url() {
            return title_img_url;
        }

        public void setTitle_img_url(String title_img_url) {
            this.title_img_url = title_img_url;
        }

        public String getBtn_img_url() {
            return btn_img_url;
        }

        public void setBtn_img_url(String btn_img_url) {
            this.btn_img_url = btn_img_url;
        }

        public ArrayList<RewardListBean> getReward_list() {
            return reward_list;
        }

        public void setReward_list(ArrayList<RewardListBean> reward_list) {
            this.reward_list = reward_list;
        }

        public String getGift_source() {
            return gift_source;
        }

        public void setGift_source(String gift_source) {
            this.gift_source = gift_source;
        }

        public String getUser_score() {
            return user_score;
        }

        public void setUser_score(String user_score) {
            this.user_score = user_score;
        }

        public String getItem_number() {
            if(TextUtils.isEmpty(item_number))item_number="0";
            return item_number;
        }

        public String getRawItem_number() {
            return item_number;
        }

        public void setItem_number(String item_number) {
            this.item_number = item_number;
        }

        public String getRich_exp() {
            return rich_exp;
        }

        public void setRich_exp(String rich_exp) {
            this.rich_exp = rich_exp;
        }

        public String getCharm_exp() {
            return charm_exp;
        }

        public void setCharm_exp(String charm_exp) {
            this.charm_exp = charm_exp;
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

        public String getGift_logo() {
            return gift_logo;
        }

        public void setGift_logo(String gift_logo) {
            this.gift_logo = gift_logo;
        }

        public String getGift_number() {
            return gift_number;
        }

        public void setGift_number(String gift_number) {
            this.gift_number = gift_number;
        }

        public String getUser_coin() {
            return user_coin;
        }

        public void setUser_coin(String user_coin) {
            this.user_coin = user_coin;
        }


        public static class RewardListBean implements Parcelable {
            private String name;
            private String number;
            private String icon;

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getNumber() {
                if(TextUtils.isEmpty(number))return "0";
                return number;
            }

            public void setNumber(String number) {
                this.number = number;
            }

            public String getIcon() {
                return icon;
            }

            public void setIcon(String icon) {
                this.icon = icon;
            }

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.name);
                dest.writeString(this.number);
                dest.writeString(this.icon);
            }

            public RewardListBean() {
            }

            protected RewardListBean(Parcel in) {
                this.name = in.readString();
                this.number = in.readString();
                this.icon = in.readString();
            }

            public static final Creator<RewardListBean> CREATOR = new Creator<RewardListBean>() {
                @Override
                public RewardListBean createFromParcel(Parcel source) {
                    return new RewardListBean(source);
                }

                @Override
                public RewardListBean[] newArray(int size) {
                    return new RewardListBean[size];
                }
            };
        }
        public static class GiftListBean  implements Parcelable{
            private String gift_name;
            private String gift_id;
            private String gift_logo;
            private String gift_coin;
            private String gift_number;

            public String getGift_name() {
                return gift_name;
            }

            public void setGift_name(String gift_name) {
                this.gift_name = gift_name;
            }

            public String getGift_id() {
                return gift_id;
            }

            public void setGift_id(String gift_id) {
                this.gift_id = gift_id;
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

            public String getGift_number() {
                return gift_number;
            }

            public void setGift_number(String gift_number) {
                this.gift_number = gift_number;
            }

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.gift_name);
                dest.writeString(this.gift_id);
                dest.writeString(this.gift_logo);
                dest.writeString(this.gift_coin);
                dest.writeString(this.gift_number);
            }

            public void readFromParcel(Parcel source) {
                this.gift_name = source.readString();
                this.gift_id = source.readString();
                this.gift_logo = source.readString();
                this.gift_coin = source.readString();
                this.gift_number = source.readString();
            }

            public GiftListBean() {
            }

            protected GiftListBean(Parcel in) {
                this.gift_name = in.readString();
                this.gift_id = in.readString();
                this.gift_logo = in.readString();
                this.gift_coin = in.readString();
                this.gift_number = in.readString();
            }

            public static final Creator<GiftListBean> CREATOR = new Creator<GiftListBean>() {
                @Override
                public GiftListBean createFromParcel(Parcel source) {
                    return new GiftListBean(source);
                }

                @Override
                public GiftListBean[] newArray(int size) {
                    return new GiftListBean[size];
                }
            };
        }
    }
}
