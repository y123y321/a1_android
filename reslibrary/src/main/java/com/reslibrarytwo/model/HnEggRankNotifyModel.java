package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

/**
 */

public class HnEggRankNotifyModel extends BaseResponseModel {

    /**
     * d : {"egg_gift_log":[{"user_id":"17","user_nickname":"哎哟不错👍👍","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2019/08/14/451081dd24.jpg","gift_name":"巧克力","gift_number":"1","gift_id":"112"}]}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private List<EggGiftLogBean> egg_gift_log;

        public List<EggGiftLogBean> getEgg_gift_log() {
            return egg_gift_log;
        }

        public void setEgg_gift_log(List<EggGiftLogBean> egg_gift_log) {
            this.egg_gift_log = egg_gift_log;
        }

        public static class EggGiftLogBean {
            /**
             * user_id : 17
             * user_nickname : 哎哟不错👍👍
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/2019/08/14/451081dd24.jpg
             * gift_name : 巧克力
             * gift_number : 1
             * gift_id : 112
             */

            private String user_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String gift_name;
            private String gift_number;
            private String gift_id;

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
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

            public String getGift_name() {
                return gift_name;
            }

            public void setGift_name(String gift_name) {
                this.gift_name = gift_name;
            }

            public String getGift_number() {
                return gift_number;
            }

            public void setGift_number(String gift_number) {
                this.gift_number = gift_number;
            }

            public String getGift_id() {
                return gift_id;
            }

            public void setGift_id(String gift_id) {
                this.gift_id = gift_id;
            }
        }
    }
}
