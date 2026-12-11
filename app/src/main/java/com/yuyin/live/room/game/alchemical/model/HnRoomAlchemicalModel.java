package com.yuyin.live.room.game.alchemical.model;

import android.os.Parcel;
import android.os.Parcelable;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.ArrayList;
import java.util.List;

public class HnRoomAlchemicalModel extends BaseResponseModel {


    /**
     * d : {"alchemyItems":[{"alchemy_gift_setting_id":"1","alchemy_gift_setting_gift":{"gift_id":"53","gift_name":"豪华游艇","gift_source":"https://tiantong-1259630769.image.myqcloud.com/file/20190805/1564979405242306.zip","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184426816783.png","gift_coin":"33440"},"alchemy_gift_setting_content":[{"gift_id":"22","gift_name":"招财小猪","gift_source":"https://lebolive-1255651273.image.myqcloud.com/file/20180327/1522129287565331.zip","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190806/1565058312921572.png","gift_coin":"1","need_numbers":"1","own_material":"157"},{"gift_id":"49","gift_name":"爱你哟","gift_source":"https://tiantong-1259630769.image.myqcloud.com/file/20190802/1564743055400995.zip","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184365464101.png","gift_coin":"520","need_numbers":"1","own_material":"245"},{"gift_id":"51","gift_name":"清凉一夏","gift_source":"https://tiantong-1259630769.image.myqcloud.com/file/20190805/1564979008815712.zip","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184393986540.png","gift_coin":"1000","need_numbers":"1","own_material":"203"}],"alchemy_gift_setting_consumables_numbers":"0","have_qualification":true}],"alchemyGiftConsumables":{"gift_id":"114","gift_name":"桃花","gift_source":"","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20191107/1573129321450391.png","gift_coin":"100","own_material":"773"}}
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
         * alchemyItems : [{"alchemy_gift_setting_id":"1","alchemy_gift_setting_gift":{"gift_id":"53","gift_name":"豪华游艇","gift_source":"https://tiantong-1259630769.image.myqcloud.com/file/20190805/1564979405242306.zip","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184426816783.png","gift_coin":"33440"},"alchemy_gift_setting_content":[{"gift_id":"22","gift_name":"招财小猪","gift_source":"https://lebolive-1255651273.image.myqcloud.com/file/20180327/1522129287565331.zip","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190806/1565058312921572.png","gift_coin":"1","need_numbers":"1","own_material":"157"},{"gift_id":"49","gift_name":"爱你哟","gift_source":"https://tiantong-1259630769.image.myqcloud.com/file/20190802/1564743055400995.zip","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184365464101.png","gift_coin":"520","need_numbers":"1","own_material":"245"},{"gift_id":"51","gift_name":"清凉一夏","gift_source":"https://tiantong-1259630769.image.myqcloud.com/file/20190805/1564979008815712.zip","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184393986540.png","gift_coin":"1000","need_numbers":"1","own_material":"203"}],"alchemy_gift_setting_consumables_numbers":"0","have_qualification":true}]
         * alchemyGiftConsumables : {"gift_id":"114","gift_name":"桃花","gift_source":"","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20191107/1573129321450391.png","gift_coin":"100","own_material":"773"}
         */

        private AlchemyGiftConsumablesBean alchemyGiftConsumables;
        private List<AlchemyItemsBean> alchemyItems;
        private String rule;

        public String getRule() {
            return rule;
        }

        public void setRule(String rule) {
            this.rule = rule;
        }

        public AlchemyGiftConsumablesBean getAlchemyGiftConsumables() {
            return alchemyGiftConsumables;
        }

        public void setAlchemyGiftConsumables(AlchemyGiftConsumablesBean alchemyGiftConsumables) {
            this.alchemyGiftConsumables = alchemyGiftConsumables;
        }

        public List<AlchemyItemsBean> getAlchemyItems() {
            if (alchemyItems == null){
                alchemyItems = new ArrayList<>();
            }
            return alchemyItems;
        }

        public void setAlchemyItems(List<AlchemyItemsBean> alchemyItems) {
            this.alchemyItems = alchemyItems;
        }

        public static class AlchemyGiftConsumablesBean {
            /**
             * gift_id : 114
             * gift_name : 桃花
             * gift_source :
             * gift_logo : https://tiantong-1259630769.image.myqcloud.com/image/20191107/1573129321450391.png
             * gift_coin : 100
             * own_material : 773
             */

            private String gift_id;
            private String gift_name;
            private String gift_source;
            private String gift_logo;
            private String gift_coin;
            private String own_material;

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

            public String getOwn_material() {
                return own_material;
            }

            public void setOwn_material(String own_material) {
                this.own_material = own_material;
            }
        }

        public static class AlchemyItemsBean implements Parcelable {

            public AlchemyItemsBean(String alchemy_gift_setting_id) {
                this.alchemy_gift_setting_id = alchemy_gift_setting_id;
            }
            public AlchemyItemsBean() {

            }

            /**
             * alchemy_gift_setting_id : 1
             * alchemy_gift_setting_gift : {"gift_id":"53","gift_name":"豪华游艇","gift_source":"https://tiantong-1259630769.image.myqcloud.com/file/20190805/1564979405242306.zip","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184426816783.png","gift_coin":"33440"}
             * alchemy_gift_setting_content : [{"gift_id":"22","gift_name":"招财小猪","gift_source":"https://lebolive-1255651273.image.myqcloud.com/file/20180327/1522129287565331.zip","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190806/1565058312921572.png","gift_coin":"1","need_numbers":"1","own_material":"157"},{"gift_id":"49","gift_name":"爱你哟","gift_source":"https://tiantong-1259630769.image.myqcloud.com/file/20190802/1564743055400995.zip","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184365464101.png","gift_coin":"520","need_numbers":"1","own_material":"245"},{"gift_id":"51","gift_name":"清凉一夏","gift_source":"https://tiantong-1259630769.image.myqcloud.com/file/20190805/1564979008815712.zip","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184393986540.png","gift_coin":"1000","need_numbers":"1","own_material":"203"}]
             * alchemy_gift_setting_consumables_numbers : 0
             * have_qualification : true
             */

            private String alchemy_gift_setting_id;
            private AlchemyGiftSettingGiftBean alchemy_gift_setting_gift;
            private String alchemy_gift_setting_consumables_numbers;
            private boolean have_qualification;
            private List<AlchemyGiftSettingContentBean> alchemy_gift_setting_content;
            private String success_rate;

            protected AlchemyItemsBean(Parcel in) {
                alchemy_gift_setting_id = in.readString();
                alchemy_gift_setting_gift = in.readParcelable(AlchemyGiftSettingGiftBean.class.getClassLoader());
                alchemy_gift_setting_consumables_numbers = in.readString();
                have_qualification = in.readByte() != 0;
                alchemy_gift_setting_content = in.createTypedArrayList(AlchemyGiftSettingContentBean.CREATOR);
                success_rate = in.readString();
            }

            public static final Creator<AlchemyItemsBean> CREATOR = new Creator<AlchemyItemsBean>() {
                @Override
                public AlchemyItemsBean createFromParcel(Parcel in) {
                    return new AlchemyItemsBean(in);
                }

                @Override
                public AlchemyItemsBean[] newArray(int size) {
                    return new AlchemyItemsBean[size];
                }
            };

            public String getSuccess_rate() {
                return success_rate;
            }

            public void setSuccess_rate(String success_rate) {
                this.success_rate = success_rate;
            }

            public String getAlchemy_gift_setting_id() {
                return alchemy_gift_setting_id;
            }

            public void setAlchemy_gift_setting_id(String alchemy_gift_setting_id) {
                this.alchemy_gift_setting_id = alchemy_gift_setting_id;
            }

            public AlchemyGiftSettingGiftBean getAlchemy_gift_setting_gift() {
                return alchemy_gift_setting_gift;
            }

            public void setAlchemy_gift_setting_gift(AlchemyGiftSettingGiftBean alchemy_gift_setting_gift) {
                this.alchemy_gift_setting_gift = alchemy_gift_setting_gift;
            }

            public String getAlchemy_gift_setting_consumables_numbers() {
                return alchemy_gift_setting_consumables_numbers;
            }

            public void setAlchemy_gift_setting_consumables_numbers(String alchemy_gift_setting_consumables_numbers) {
                this.alchemy_gift_setting_consumables_numbers = alchemy_gift_setting_consumables_numbers;
            }

            public boolean isHave_qualification() {
                return have_qualification;
            }

            public void setHave_qualification(boolean have_qualification) {
                this.have_qualification = have_qualification;
            }

            public List<AlchemyGiftSettingContentBean> getAlchemy_gift_setting_content() {
                if (alchemy_gift_setting_content == null){
                    alchemy_gift_setting_content = new ArrayList<>();
                }
                return alchemy_gift_setting_content;
            }

            public void setAlchemy_gift_setting_content(List<AlchemyGiftSettingContentBean> alchemy_gift_setting_content) {
                this.alchemy_gift_setting_content = alchemy_gift_setting_content;
            }

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(alchemy_gift_setting_id);
                dest.writeParcelable(alchemy_gift_setting_gift, flags);
                dest.writeString(alchemy_gift_setting_consumables_numbers);
                dest.writeByte((byte) (have_qualification ? 1 : 0));
                dest.writeTypedList(alchemy_gift_setting_content);
                dest.writeString(success_rate);
            }

            public static class AlchemyGiftSettingGiftBean implements Parcelable {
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

                protected AlchemyGiftSettingGiftBean(Parcel in) {
                    gift_id = in.readString();
                    gift_name = in.readString();
                    gift_source = in.readString();
                    gift_logo = in.readString();
                    gift_coin = in.readString();
                }

                public static final Creator<AlchemyGiftSettingGiftBean> CREATOR = new Creator<AlchemyGiftSettingGiftBean>() {
                    @Override
                    public AlchemyGiftSettingGiftBean createFromParcel(Parcel in) {
                        return new AlchemyGiftSettingGiftBean(in);
                    }

                    @Override
                    public AlchemyGiftSettingGiftBean[] newArray(int size) {
                        return new AlchemyGiftSettingGiftBean[size];
                    }
                };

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

                @Override
                public int describeContents() {
                    return 0;
                }

                @Override
                public void writeToParcel(Parcel dest, int flags) {
                    dest.writeString(gift_id);
                    dest.writeString(gift_name);
                    dest.writeString(gift_source);
                    dest.writeString(gift_logo);
                    dest.writeString(gift_coin);
                }
            }

            public static class AlchemyGiftSettingContentBean implements Parcelable {
                /**
                 * gift_id : 22
                 * gift_name : 招财小猪
                 * gift_source : https://lebolive-1255651273.image.myqcloud.com/file/20180327/1522129287565331.zip
                 * gift_logo : https://tiantong-1259630769.image.myqcloud.com/image/20190806/1565058312921572.png
                 * gift_coin : 1
                 * need_numbers : 1
                 * own_material : 157
                 */

                private String gift_id;
                private String gift_name;
                private String gift_source;
                private String gift_logo;
                private String gift_coin;
                private String need_numbers;
                private String own_material;

                public AlchemyGiftSettingContentBean(String gift_id) {
                    this.gift_id = gift_id;
                }

                protected AlchemyGiftSettingContentBean(Parcel in) {
                    gift_id = in.readString();
                    gift_name = in.readString();
                    gift_source = in.readString();
                    gift_logo = in.readString();
                    gift_coin = in.readString();
                    need_numbers = in.readString();
                    own_material = in.readString();
                }

                @Override
                public void writeToParcel(Parcel dest, int flags) {
                    dest.writeString(gift_id);
                    dest.writeString(gift_name);
                    dest.writeString(gift_source);
                    dest.writeString(gift_logo);
                    dest.writeString(gift_coin);
                    dest.writeString(need_numbers);
                    dest.writeString(own_material);
                }

                @Override
                public int describeContents() {
                    return 0;
                }

                public static final Creator<AlchemyGiftSettingContentBean> CREATOR = new Creator<AlchemyGiftSettingContentBean>() {
                    @Override
                    public AlchemyGiftSettingContentBean createFromParcel(Parcel in) {
                        return new AlchemyGiftSettingContentBean(in);
                    }

                    @Override
                    public AlchemyGiftSettingContentBean[] newArray(int size) {
                        return new AlchemyGiftSettingContentBean[size];
                    }
                };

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

                public String getNeed_numbers() {
                    return need_numbers;
                }

                public void setNeed_numbers(String need_numbers) {
                    this.need_numbers = need_numbers;
                }

                public String getOwn_material() {
                    return own_material;
                }

                public void setOwn_material(String own_material) {
                    this.own_material = own_material;
                }
            }
        }
    }
}
