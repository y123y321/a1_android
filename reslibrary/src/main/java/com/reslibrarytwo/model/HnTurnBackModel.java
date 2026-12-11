package com.reslibrarytwo.model;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.ArrayList;
import java.util.List;

public class HnTurnBackModel {


    /**
     * type : go_home_reward
     * msg : 回归奖励通知
     * data : {"title":"你离开平台0天， 终于回来啦，这是为你准备的回归礼物~","reward":[{"name":"冰雪王冠","icon":"https://tiantong-1259630769.image.myqcloud.com/image/20210916/1631776527473669.png","effective":"7天"},{"name":"小鹿","icon":"https://tiantong-1259630769.image.myqcloud.com/image/20210926/1632641216485737.jpg","effective":"7天"}],"tips":"奖励已自动发放到装饰商城-我的装扮中，请前往查看"}
     * time : 1636702084
     */

    private String type;
    private String msg;
    private DataBean data;
    private int time;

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

    public int getTime() {
        return time;
    }

    public void setTime(int time) {
        this.time = time;
    }

    public static class DataBean {
        /**
         * title : 你离开平台0天， 终于回来啦，这是为你准备的回归礼物~
         * reward : [{"name":"冰雪王冠","icon":"https://tiantong-1259630769.image.myqcloud.com/image/20210916/1631776527473669.png","effective":"7天"},{"name":"小鹿","icon":"https://tiantong-1259630769.image.myqcloud.com/image/20210926/1632641216485737.jpg","effective":"7天"}]
         * tips : 奖励已自动发放到装饰商城-我的装扮中，请前往查看
         */

        private String title;
        private String tips;
        private ArrayList<RewardBean> reward;

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getTips() {
            return tips;
        }

        public void setTips(String tips) {
            this.tips = tips;
        }

        public ArrayList<RewardBean> getReward() {
            if (reward == null) {
                reward = new ArrayList<>();
            }
            return reward;
        }

        public void setReward(ArrayList<RewardBean> reward) {
            this.reward = reward;
        }

        public static class RewardBean implements Parcelable {
            /**
             * name : 冰雪王冠
             * icon : https://tiantong-1259630769.image.myqcloud.com/image/20210916/1631776527473669.png
             * effective : 7天
             */

            private String name;
            private String icon;
            private String effective;

            public RewardBean() {
            }

            protected RewardBean(Parcel in) {
                name = in.readString();
                icon = in.readString();
                effective = in.readString();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(name);
                dest.writeString(icon);
                dest.writeString(effective);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<RewardBean> CREATOR = new Creator<RewardBean>() {
                @Override
                public RewardBean createFromParcel(Parcel in) {
                    return new RewardBean(in);
                }

                @Override
                public RewardBean[] newArray(int size) {
                    return new RewardBean[size];
                }
            };

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getIcon() {
                return icon;
            }

            public void setIcon(String icon) {
                this.icon = icon;
            }

            public String getEffective() {
                return effective;
            }

            public void setEffective(String effective) {
                this.effective = effective;
            }
        }
    }
}
