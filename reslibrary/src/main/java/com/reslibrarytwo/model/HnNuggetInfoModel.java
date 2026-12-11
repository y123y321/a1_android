package com.reslibrarytwo.model;

import android.os.Parcel;
import android.os.Parcelable;

public class HnNuggetInfoModel extends BaseResponseModel {


    /**
     * d : {"user_coin":0,"mining_lucky":{"progress":0,"shovel_num":0,"shovel_unit_price":100},"mining_dream":{"progress":30,"shovel_num":0,"shovel_unit_price":200},"current_mining":"mining_lucky","notice_gift_flg":"Y","mining_rule_url":"https://h5.dev.tiantongkeji.cn/egg/"}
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
         * user_coin : 0
         * mining_lucky : {"progress":0,"shovel_num":0,"shovel_unit_price":100}
         * mining_dream : {"progress":30,"shovel_num":0,"shovel_unit_price":200}
         * current_mining : mining_lucky
         * notice_gift_flg : Y
         * mining_rule_url : https://h5.dev.tiantongkeji.cn/egg/
         */

        private int user_coin;
        private MiningLuckyBean mining_lucky;
        private MiningLuckyBean mining_dream;
        private String current_mining;
        private String notice_gift_flg;
        private String mining_rule_url;
        private String notify_group_id;

        protected DBean(Parcel in) {
            user_coin = in.readInt();
            mining_lucky = in.readParcelable(MiningLuckyBean.class.getClassLoader());
            mining_dream = in.readParcelable(MiningLuckyBean.class.getClassLoader());
            current_mining = in.readString();
            notice_gift_flg = in.readString();
            mining_rule_url = in.readString();
            notify_group_id = in.readString();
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

        public String getNotify_group_id() {
            return notify_group_id;
        }

        public void setNotify_group_id(String notify_group_id) {
            this.notify_group_id = notify_group_id;
        }

        public int getUser_coin() {
            return user_coin;
        }

        public void setUser_coin(int user_coin) {
            this.user_coin = user_coin;
        }

        public MiningLuckyBean getMining_lucky() {
            return mining_lucky;
        }

        public void setMining_lucky(MiningLuckyBean mining_lucky) {
            this.mining_lucky = mining_lucky;
        }

        public MiningLuckyBean getMining_dream() {
            return mining_dream;
        }

        public void setMining_dream(MiningLuckyBean mining_dream) {
            this.mining_dream = mining_dream;
        }

        public String getCurrent_mining() {
            return current_mining;
        }

        public void setCurrent_mining(String current_mining) {
            this.current_mining = current_mining;
        }

        public String getNotice_gift_flg() {
            return notice_gift_flg;
        }

        public void setNotice_gift_flg(String notice_gift_flg) {
            this.notice_gift_flg = notice_gift_flg;
        }

        public String getMining_rule_url() {
            return mining_rule_url;
        }

        public void setMining_rule_url(String mining_rule_url) {
            this.mining_rule_url = mining_rule_url;
        }

        @Override
        public int describeContents() {
            return 0;
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(user_coin);
            dest.writeParcelable(mining_lucky, flags);
            dest.writeParcelable(mining_dream, flags);
            dest.writeString(current_mining);
            dest.writeString(notice_gift_flg);
            dest.writeString(mining_rule_url);
            dest.writeString(notify_group_id);
        }

        public static class MiningLuckyBean implements Parcelable {
            /**
             * progress : 0
             * shovel_num : 0
             * shovel_unit_price : 100
             */

            private int progress;
            private int shovel_num;
            private int shovel_unit_price;
            private int mining_value_config;

            protected MiningLuckyBean(Parcel in) {
                progress = in.readInt();
                shovel_num = in.readInt();
                shovel_unit_price = in.readInt();
                mining_value_config = in.readInt();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeInt(progress);
                dest.writeInt(shovel_num);
                dest.writeInt(shovel_unit_price);
                dest.writeInt(mining_value_config);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<MiningLuckyBean> CREATOR = new Creator<MiningLuckyBean>() {
                @Override
                public MiningLuckyBean createFromParcel(Parcel in) {
                    return new MiningLuckyBean(in);
                }

                @Override
                public MiningLuckyBean[] newArray(int size) {
                    return new MiningLuckyBean[size];
                }
            };

            public int getMining_value_config() {
                return mining_value_config;
            }

            public void setMining_value_config(int mining_value_config) {
                this.mining_value_config = mining_value_config;
            }

            public int getProgress() {
                return progress;
            }

            public void setProgress(int progress) {
                this.progress = progress;
            }

            public int getShovel_num() {
                return shovel_num;
            }

            public void setShovel_num(int shovel_num) {
                this.shovel_num = shovel_num;
            }

            public int getShovel_unit_price() {
                return shovel_unit_price;
            }

            public void setShovel_unit_price(int shovel_unit_price) {
                this.shovel_unit_price = shovel_unit_price;
            }
        }
    }
}
