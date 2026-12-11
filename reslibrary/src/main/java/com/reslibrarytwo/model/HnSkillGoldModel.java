package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

public class HnSkillGoldModel extends BaseResponseModel {


    /**
     * d : {"list":[{"user_id":"157","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566195381431619.png","user_nickname":"157","user_gender":"male","user_birth":"","user_rich_level":"1","user_charm_level":"7","user_online_flg":"Y","user_nobility_source":""},{"user_id":"582","user_avatar":"https://thirdwx.qlogo.cn/mmopen/vi_32/Q0j4TwGTfTK4LGkyqal1icq2h1ibX374RZxhF3Pqg606pLZHdcXxx0UeuU8XJ7pEF0cQ3MSpaXvBWVdQFzth47aQ/132","user_nickname":"JChan","user_gender":"male","user_birth":"1997-05-15","user_rich_level":"5","user_charm_level":"1","user_online_flg":"Y","user_nobility_source":""},{"user_id":"645","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_nickname":"唐山的小殳","user_gender":"male","user_birth":"1997-05-15","user_rich_level":"1","user_charm_level":"1","user_online_flg":"Y","user_nobility_source":""},{"user_id":"627","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_nickname":"昆明的老荣","user_gender":"male","user_birth":"1997-05-15","user_rich_level":"1","user_charm_level":"1","user_online_flg":"N","user_nobility_source":""},{"user_id":"551","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex2.png","user_nickname":"38$","user_gender":"female","user_birth":"1997-05-15","user_rich_level":"1","user_charm_level":"1","user_online_flg":"N","user_nobility_source":""},{"user_id":"547","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_nickname":"25-","user_gender":"male","user_birth":"1997-05-15","user_rich_level":"1","user_charm_level":"1","user_online_flg":"N","user_nobility_source":""},{"user_id":"155","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566195356721248.png","user_nickname":"155","user_gender":"male","user_birth":"","user_rich_level":"1","user_charm_level":"57","user_online_flg":"N","user_nobility_source":""},{"user_id":"12","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/07/17/0f2b68172c.jpg","user_nickname":"12","user_gender":"female","user_birth":"1999-07-16","user_rich_level":"1","user_charm_level":"15","user_online_flg":"N","user_nobility_source":""},{"user_id":"553","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex2.png","user_nickname":"41+","user_gender":"female","user_birth":"1997-05-15","user_rich_level":"1","user_charm_level":"1","user_online_flg":"N","user_nobility_source":""},{"user_id":"150","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566195078679447.png","user_nickname":"150","user_gender":"male","user_birth":"","user_rich_level":"1","user_charm_level":"55","user_online_flg":"N","user_nobility_source":""},{"user_id":"554","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_nickname":"42@","user_gender":"male","user_birth":"1997-05-15","user_rich_level":"1","user_charm_level":"1","user_online_flg":"N","user_nobility_source":""},{"user_id":"552","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex2.png","user_nickname":"39%","user_gender":"female","user_birth":"1997-05-15","user_rich_level":"1","user_charm_level":"1","user_online_flg":"N","user_nobility_source":""},{"user_id":"154","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566195337908530.png","user_nickname":"154","user_gender":"male","user_birth":"","user_rich_level":"1","user_charm_level":"19","user_online_flg":"N","user_nobility_source":""},{"user_id":"546","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_nickname":"24$","user_gender":"male","user_birth":"1997-05-15","user_rich_level":"1","user_charm_level":"1","user_online_flg":"N","user_nobility_source":""},{"user_id":"636","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_nickname":"南京的阿蓬","user_gender":"male","user_birth":"1997-05-15","user_rich_level":"1","user_charm_level":"1","user_online_flg":"N","user_nobility_source":""},{"user_id":"152","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566195124825613.png","user_nickname":"152","user_gender":"male","user_birth":"","user_rich_level":"1","user_charm_level":"31","user_online_flg":"N","user_nobility_source":""},{"user_id":"545","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex2.png","user_nickname":"23-","user_gender":"female","user_birth":"1997-05-15","user_rich_level":"1","user_charm_level":"1","user_online_flg":"N","user_nobility_source":""},{"user_id":"487","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/03/24/1616551005008.jpeg","user_nickname":"啦啦啦啦能见你你","user_gender":"female","user_birth":"2021-01-24","user_rich_level":"23","user_charm_level":"6","user_online_flg":"N","user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200816/1597544337550381.png"},{"user_id":"550","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_nickname":"37$","user_gender":"male","user_birth":"1997-05-15","user_rich_level":"1","user_charm_level":"1","user_online_flg":"N","user_nobility_source":""},{"user_id":"695","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_nickname":"三明的老汪","user_gender":"male","user_birth":"1997-05-15","user_rich_level":"4","user_charm_level":"1","user_online_flg":"N","user_nobility_source":""}]}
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
             * user_id : 157
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566195381431619.png
             * user_nickname : 157
             * user_gender : male
             * user_birth :
             * user_rich_level : 1
             * user_charm_level : 7
             * user_online_flg : Y
             * user_nobility_source :
             */

            private String user_id;
            private String user_avatar;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_gender;
            private String user_birth;
            private String user_rich_level;
            private String user_charm_level;
            private String user_online_flg;
            private String user_nobility_source;
            private String say_hi_can_flg;
            private boolean isShowAnim = false;//打过招呼是否显示动画效果
            private String user_intro;
            private String total_order_times;
            private String total_technician_coin;
            private String user_logout_time;

            public String getUser_logout_time() {
                return user_logout_time;
            }

            public void setUser_logout_time(String user_logout_time) {
                this.user_logout_time = user_logout_time;
            }

            public String getTotal_technician_coin() {
                return total_technician_coin;
            }

            public void setTotal_technician_coin(String total_technician_coin) {
                this.total_technician_coin = total_technician_coin;
            }

            public String getTotal_order_times() {
                return total_order_times;
            }

            public void setTotal_order_times(String total_order_times) {
                this.total_order_times = total_order_times;
            }

            public boolean isShowAnim() {
                return isShowAnim;
            }

            public void setShowAnim(boolean showAnim) {
                isShowAnim = showAnim;
            }

            public String getUser_intro() {
                return user_intro;
            }

            public void setUser_intro(String user_intro) {
                this.user_intro = user_intro;
            }

            public String getSay_hi_can_flg() {
                return say_hi_can_flg;
            }

            public void setSay_hi_can_flg(String say_hi_can_flg) {
                this.say_hi_can_flg = say_hi_can_flg;
            }

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getUser_avatar() {
                return user_avatar;
            }

            public void setUser_avatar(String user_avatar) {
                this.user_avatar = user_avatar;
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

            public String getUser_gender() {
                return user_gender;
            }

            public void setUser_gender(String user_gender) {
                this.user_gender = user_gender;
            }

            public String getUser_birth() {
                return user_birth;
            }

            public void setUser_birth(String user_birth) {
                this.user_birth = user_birth;
            }

            public String getUser_rich_level() {
                return user_rich_level;
            }

            public void setUser_rich_level(String user_rich_level) {
                this.user_rich_level = user_rich_level;
            }

            public String getUser_charm_level() {
                return user_charm_level;
            }

            public void setUser_charm_level(String user_charm_level) {
                this.user_charm_level = user_charm_level;
            }

            public String getUser_online_flg() {
                return user_online_flg;
            }

            public void setUser_online_flg(String user_online_flg) {
                this.user_online_flg = user_online_flg;
            }

            public String getUser_nobility_source() {
                return user_nobility_source;
            }

            public void setUser_nobility_source(String user_nobility_source) {
                this.user_nobility_source = user_nobility_source;
            }
        }
    }
}
