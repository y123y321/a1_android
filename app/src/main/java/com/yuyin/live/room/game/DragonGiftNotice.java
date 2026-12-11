package com.yuyin.live.room.game;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

public class DragonGiftNotice {
    private String type;
    private DataBean data;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public DataBean getData() {
        return data;
    }

    public void setData(DataBean data) {
        this.data = data;
    }

    public class DataBean {
        private String game_name;
        private String user_nickname;
        private HnColorfulNicknameBean user_colorful_nickname;
        private String user_avatar;
       private Gift_Info gift_info;

        public String getGame_name() {
            return game_name;
        }

        public void setGame_name(String game_name) {
            this.game_name = game_name;
        }

        public String getUser_nickname() {
            return user_nickname;
        }

        public void setUser_nickname(String user_nickname) {
            this.user_nickname = user_nickname;
        }

        public HnColorfulNicknameBean getUser_colorful_nickname() {
            return user_colorful_nickname;
        }

        public void setUser_colorful_nickname(HnColorfulNicknameBean user_colorful_nickname) {
            this.user_colorful_nickname = user_colorful_nickname;
        }

        public String getUser_avatar() {
            return user_avatar;
        }

        public void setUser_avatar(String user_avatar) {
            this.user_avatar = user_avatar;
        }

        public Gift_Info getGift_info() {
            return gift_info;
        }

        public void setGift_info(Gift_Info gift_info) {
            this.gift_info = gift_info;
        }
    }

    public class Gift_Info {
        public List<GiftBean> gifts;
        public String bonus;

        public List<GiftBean> getGifts() {
            return gifts;
        }

        public void setGifts(List<GiftBean> gifts) {
            this.gifts = gifts;
        }

        public String getBonus() {
            return bonus;
        }

        public void setBonus(String bonus) {
            this.bonus = bonus;
        }
    }



    public class GiftBean {
        private String gift_id;
        private String gift_name;
        private String gift_coin;
        private String gift_logo;
        private String gift_num;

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

        public String getGift_num() {
            return gift_num;
        }

        public void setGift_num(String gift_num) {
            this.gift_num = gift_num;
        }
    }
}
