package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

public class HnMusicGameOnlineModel extends BaseResponseModel {


    /**
     * d : [{"user_id":"32","user_number":"66735837","user_nickname":"马鞍山的阿宣","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex1.png","user_avatar_frame_source":"","user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200816/1597544340198837.png","user_rich_level":"26","user_charm_level":"48","user_gender":"male"},{"user_id":"33","user_number":"66741405","user_nickname":"连江的老谭","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex1.png","user_avatar_frame_source":"","user_nobility_source":"","user_rich_level":"1","user_charm_level":"11","user_gender":"male"},{"user_id":"30","user_number":"66746515","user_nickname":"产品呵呵红红火火","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2019/08/16/a5700f859d.png","user_avatar_frame_source":"","user_nobility_source":"","user_rich_level":"1","user_charm_level":"54","user_gender":"female"},{"user_id":"31","user_number":"6666666","user_nickname":"啊啦啦啦啦啦啦啦啦","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2020/04/14/1586855070746.png","user_avatar_frame_source":"","user_nobility_source":"","user_rich_level":"17","user_charm_level":"46","user_gender":"male"}]
     * r : 22.634029388428ms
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
             * user_id : 32
             * user_number : 66735837
             * user_nickname : 马鞍山的阿宣
             * user_avatar : https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex1.png
             * user_avatar_frame_source :
             * user_nobility_source : https://tiantong-1259630769.image.myqcloud.com/image/20200816/1597544340198837.png
             * user_rich_level : 26
             * user_charm_level : 48
             * user_gender : male
             */

            private String user_id;
            private String user_number;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_avatar_frame_source;
            private String user_nobility_source;
            private String user_rich_level;
            private String user_charm_level;
            private String user_gender;

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getUser_number() {
                return user_number;
            }

            public void setUser_number(String user_number) {
                this.user_number = user_number;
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

            public String getUser_avatar_frame_source() {
                return user_avatar_frame_source;
            }

            public void setUser_avatar_frame_source(String user_avatar_frame_source) {
                this.user_avatar_frame_source = user_avatar_frame_source;
            }

            public String getUser_nobility_source() {
                return user_nobility_source;
            }

            public void setUser_nobility_source(String user_nobility_source) {
                this.user_nobility_source = user_nobility_source;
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

            public String getUser_gender() {
                return user_gender;
            }

            public void setUser_gender(String user_gender) {
                this.user_gender = user_gender;
            }
        }
    }


}
