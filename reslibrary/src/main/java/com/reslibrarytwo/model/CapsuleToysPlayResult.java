package com.reslibrarytwo.model;

import java.util.List;

public class CapsuleToysPlayResult extends BaseResponseModel {
    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private List<RewardBean> reward;
        private int user_coin;
        private int playCount;
        private String type;

        public List<RewardBean> getReward() {
            return reward;
        }

        public void setReward(List<RewardBean> reward) {
            this.reward = reward;
        }

        public int getUser_coin() {
            return user_coin;
        }

        public void setUser_coin(int user_coin) {
            this.user_coin = user_coin;
        }

        public int getPlayCount() {
            return playCount;
        }

        public void setPlayCount(int playCount) {
            this.playCount = playCount;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }
    }

    public static class RewardBean {
        private String user_capsule_toys_extra_name;
        private String user_capsule_toys_extra_number;
        private String user_capsule_toys_extra_icon;

        public String getUser_capsule_toys_extra_name() {
            return user_capsule_toys_extra_name;
        }

        public void setUser_capsule_toys_extra_name(String user_capsule_toys_extra_name) {
            this.user_capsule_toys_extra_name = user_capsule_toys_extra_name;
        }

        public String getUser_capsule_toys_extra_number() {
            return user_capsule_toys_extra_number;
        }

        public void setUser_capsule_toys_extra_number(String user_capsule_toys_extra_number) {
            this.user_capsule_toys_extra_number = user_capsule_toys_extra_number;
        }

        public String getUser_capsule_toys_extra_icon() {
            return user_capsule_toys_extra_icon;
        }

        public void setUser_capsule_toys_extra_icon(String user_capsule_toys_extra_icon) {
            this.user_capsule_toys_extra_icon = user_capsule_toys_extra_icon;
        }
    }
}
