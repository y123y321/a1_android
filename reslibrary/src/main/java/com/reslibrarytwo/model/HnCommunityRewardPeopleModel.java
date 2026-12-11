package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

/**
 */

public class HnCommunityRewardPeopleModel extends BaseResponseModel {


    /**
     * d : {"list":[{"user_id":"14","user_nickname":"卡劵里看看了","user_avatar":"https://c-ssl.duitang.com/uploads/item/201912/19/20191219191743_hvyyu.gif","coin":"5082","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190809/1565317366976735.png","rank":1},{"user_id":"17","user_nickname":"你慈禧慈禧的秘密","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2019/08/29/02529e926c.jpg","coin":"680","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20191107/1573129321450391.png","rank":2},{"user_id":"19","user_nickname":"澎湖快乐","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/07/02/3471a97307.jpg","coin":"30","gift_logo":null,"rank":3},{"user_id":"244","user_nickname":"双鸭山的阿韦","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2020/05/09/c6514d6bf5.jpg","coin":"1","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20200512/1589277140975251.png","rank":4}],"my":{"user_id":"19","user_nickname":"澎湖快乐","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/07/02/3471a97307.jpg","rank":3,"coin":"30"},"total_coin":"5793","total_user_num":4}
     * r : 22.489786148071ms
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
         * list : [{"user_id":"14","user_nickname":"卡劵里看看了","user_avatar":"https://c-ssl.duitang.com/uploads/item/201912/19/20191219191743_hvyyu.gif","coin":"5082","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190809/1565317366976735.png","rank":1},{"user_id":"17","user_nickname":"你慈禧慈禧的秘密","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2019/08/29/02529e926c.jpg","coin":"680","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20191107/1573129321450391.png","rank":2},{"user_id":"19","user_nickname":"澎湖快乐","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/07/02/3471a97307.jpg","coin":"30","gift_logo":null,"rank":3},{"user_id":"244","user_nickname":"双鸭山的阿韦","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2020/05/09/c6514d6bf5.jpg","coin":"1","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20200512/1589277140975251.png","rank":4}]
         * my : {"user_id":"19","user_nickname":"澎湖快乐","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/07/02/3471a97307.jpg","rank":3,"coin":"30"}
         * total_coin : 5793
         * total_user_num : 4
         */

        private MyBean my;
        private String total_coin;
        private int total_user_num;
        private List<ListBean> list;

        public MyBean getMy() {
            return my;
        }

        public void setMy(MyBean my) {
            this.my = my;
        }

        public String getTotal_coin() {
            return total_coin;
        }

        public void setTotal_coin(String total_coin) {
            this.total_coin = total_coin;
        }

        public int getTotal_user_num() {
            return total_user_num;
        }

        public void setTotal_user_num(int total_user_num) {
            this.total_user_num = total_user_num;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class MyBean {
            /**
             * user_id : 19
             * user_nickname : 澎湖快乐
             * user_avatar : https://lebolive-1255651273.image.myqcloud.com/image/2019/07/02/3471a97307.jpg
             * rank : 3
             * coin : 30
             */

            private String user_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String rank;
            private String coin;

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

            public String getRank() {
                return rank;
            }

            public void setRank(String rank) {
                this.rank = rank;
            }

            public String getCoin() {
                return coin;
            }

            public void setCoin(String coin) {
                this.coin = coin;
            }
        }

        public static class ListBean {
            public ListBean() {

            }
            public ListBean(String user_id) {
                this.user_id = user_id;
            }

            /**
             * user_id : 14
             * user_nickname : 卡劵里看看了
             * user_avatar : https://c-ssl.duitang.com/uploads/item/201912/19/20191219191743_hvyyu.gif
             * coin : 5082
             * gift_logo : https://tiantong-1259630769.image.myqcloud.com/image/20190809/1565317366976735.png
             * rank : 1
             */

            private String user_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String coin;
            private String gift_logo;
            private String rank;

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

            public String getCoin() {
                return coin;
            }

            public void setCoin(String coin) {
                this.coin = coin;
            }

            public String getGift_logo() {
                return gift_logo;
            }

            public void setGift_logo(String gift_logo) {
                this.gift_logo = gift_logo;
            }

            public String getRank() {
                return rank;
            }

            public void setRank(String rank) {
                this.rank = rank;
            }
        }
    }
}
