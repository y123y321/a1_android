package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

public class HnUserHomeGiftWallModel extends BaseResponseModel {


    /**
     * d : {"list":[{"gift_log_gift_name":"私人飞机","gift_log_gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184286828620.png","total_number":"12","gift_id":"54","type":"get","tag":"全服"},{"gift_log_gift_name":"兰博基尼","gift_log_gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20191107/1573130798656570.png","total_number":"16","gift_id":"173","type":"get","tag":"爵位"},{"gift_log_gift_name":"缤纷海螺","gift_log_gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20200312/1584000263962590.png","total_number":"15","gift_id":"291","type":"get","tag":"表白"},{"gift_log_gift_name":"云际之船","gift_log_gift_logo":"https://cskj-1257854899.image.myqcloud.com/image/20190916/1568616164677178.png","total_number":"2","gift_id":"217","type":"get","tag":"活动"},{"gift_log_gift_name":"爱心超跑","gift_log_gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184300761832.png","total_number":"4658","gift_id":"58","type":"get","tag":"稀有"},{"gift_log_gift_name":"水晶宫殿","gift_log_gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20200312/1584001272636090.png","total_number":"6","gift_id":"298","type":"get","tag":"全服"},{"gift_log_gift_name":"怦然心动","gift_log_gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184337950209.png","total_number":"110","gift_id":"146","type":"get","tag":"全服"},{"gift_log_gift_name":"甜蜜奔赴C","gift_log_gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20210511/1620700763671860.png","total_number":"7","gift_id":"667","type":"get","tag":""},{"gift_log_gift_name":"魔法手杖","gift_log_gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20200312/1584001448996427.png","total_number":"41","gift_id":"279","type":"get","tag":"全服"},{"gift_log_gift_name":"好声音","gift_log_gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20191107/1573130821903740.png","total_number":"1","gift_id":"183","type":"get","tag":""},{"gift_log_gift_name":"豪华游艇","gift_log_gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184426816783.png","total_number":"8254","gift_id":"53","type":"get","tag":"全服"},{"gift_log_gift_name":"公主玩柚","gift_log_gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20200311/1583893030397741.png","total_number":"2","gift_id":"256","type":"get","tag":"全服"},{"gift_log_gift_name":"相濡以沫","gift_log_gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20200103/1578042829733050.png","total_number":"309","gift_id":"302","type":"get","tag":""},{"gift_log_gift_name":"粽情2","gift_log_gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20210609/1623230900657650.png","total_number":"114","gift_id":"697","type":"get","tag":"全服"},{"gift_log_gift_name":"舞狮子","gift_log_gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20200124/1579877978459865.png","total_number":"2","gift_id":"248","type":"get","tag":"全服"},{"gift_log_gift_name":"浪漫樱花","gift_log_gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20191107/1573130924914781.png","total_number":"67","gift_id":"175","type":"get","tag":""},{"gift_log_gift_name":"海洋宝箱","gift_log_gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20200310/1583809915870468.png","total_number":"11","gift_id":"292","type":"get","tag":"全服"},{"gift_log_gift_name":"绮丽城堡","gift_log_gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20200716/1594871073691444.png","total_number":"43","gift_id":"393","type":"get","tag":"全服"},{"gift_log_gift_name":"梦幻水晶鞋","gift_log_gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20200806/1596686920685762.png","total_number":"7","gift_id":"434","type":"get","tag":"全服"},{"gift_log_gift_name":"1212121212","gift_log_gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20210201/1612161150281845.png","total_number":"1","gift_id":"598","type":"get","tag":"全服"}]}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private List<ListBean> list;

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * gift_log_gift_name : 私人飞机
             * gift_log_gift_logo : https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184286828620.png
             * total_number : 12
             * gift_id : 54
             * type : get
             * tag : 全服
             */

            private String gift_log_gift_name;
            private String gift_log_gift_logo;
            private String total_number;
            private String gift_id;
            private String type;
            private String tag;
            private Protect protector;

            public Protect getProtector() {
                return protector;
            }

            public void setProtector(Protect protector) {
                this.protector = protector;
            }

            public String getGift_log_gift_name() {
                return gift_log_gift_name;
            }

            public void setGift_log_gift_name(String gift_log_gift_name) {
                this.gift_log_gift_name = gift_log_gift_name;
            }

            public String getGift_log_gift_logo() {
                return gift_log_gift_logo;
            }

            public void setGift_log_gift_logo(String gift_log_gift_logo) {
                this.gift_log_gift_logo = gift_log_gift_logo;
            }

            public String getTotal_number() {
                return total_number;
            }

            public void setTotal_number(String total_number) {
                this.total_number = total_number;
            }

            public String getGift_id() {
                return gift_id;
            }

            public void setGift_id(String gift_id) {
                this.gift_id = gift_id;
            }

            public String getType() {
                return type;
            }

            public void setType(String type) {
                this.type = type;
            }

            public String getTag() {
                return tag;
            }

            public void setTag(String tag) {
                this.tag = tag;
            }


            public class Protect {

                private String user_id;
                private String user_nickname;
                private HnColorfulNicknameBean user_colorful_nickname;
                private String user_avatar;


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
            }
        }
    }
}
