package com.reslibrarytwo.event;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.ArrayList;
import java.util.List;

public class HnFirstRechargeEvent {


    /**
     * type : get_first_recharge_reward
     * msg : 房间PK邀请
     * data : {"reward_list":[{"icon":"https://tiantong-1259630769.file.myqcloud.com/static/score.png","name":"积分7888"},{"icon":"https://tiantong-1259630769.file.myqcloud.com/static/score.png","name":"积分7888"},{"icon":"https://tiantong-1259630769.file.myqcloud.com/static/score.png","name":"积分7888"}]}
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

    public static class DataBean implements Parcelable {
        private ArrayList<RewardListBean> reward_list;

        public ArrayList<RewardListBean> getReward_list() {
            return reward_list;
        }

        public void setReward_list(ArrayList<RewardListBean> reward_list) {
            this.reward_list = reward_list;
        }

        public static class RewardListBean implements Parcelable{
            /**
             * icon : https://tiantong-1259630769.file.myqcloud.com/static/score.png
             * name : 积分7888
             */

            private String icon;
            private String name;

            public String getIcon() {
                return icon;
            }

            public void setIcon(String icon) {
                this.icon = icon;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.icon);
                dest.writeString(this.name);
            }

            public RewardListBean() {
            }

            protected RewardListBean(Parcel in) {
                this.icon = in.readString();
                this.name = in.readString();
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

        @Override
        public int describeContents() {
            return 0;
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeTypedList(this.reward_list);
        }

        public DataBean() {
        }

        protected DataBean(Parcel in) {
            this.reward_list = in.createTypedArrayList(RewardListBean.CREATOR);
        }

        public static final Creator<DataBean> CREATOR = new Creator<DataBean>() {
            @Override
            public DataBean createFromParcel(Parcel source) {
                return new DataBean(source);
            }

            @Override
            public DataBean[] newArray(int size) {
                return new DataBean[size];
            }
        };
    }
}
