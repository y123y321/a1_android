package com.reslibrarytwo.model;

import java.util.List;

public class HnSearchModel extends BaseResponseModel {


    /**
     * d : {"user":[{"user_id":"11","user_number":"66692068","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex1.png","user_nickname":"咸阳的阿阚","user_gender":"unset","user_birth":"","user_charm_level":"1","user_nobility_level":"1"},{"user_id":"12","user_number":"66703999","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/07/17/0f2b68172c.jpg","user_nickname":"小助手","user_gender":"female","user_birth":"1999-07-16","user_charm_level":"13","user_nobility_level":"1"},{"user_id":"13","user_number":"66694249","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex1.png","user_nickname":"啦啦啦","user_gender":"unset","user_birth":"","user_charm_level":"1","user_nobility_level":"1"}],"technician":[{"user_id":"14","user_avatar":"https://c-ssl.duitang.com/uploads/item/201912/19/20191219191743_hvyyu.gif","user_nickname":"卡劵里看看了","skill_name":"英雄联盟","skill_single_unit":"局","technician_id":"39","technician_coin":"20","technician_voice_intro":"https://tiantong-1259630769.file.myqcloud.com/voice/2020/05/29/1590743488912.amr","technician_voice_duration":"8"},{"user_id":"17","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2019/08/29/02529e926c.jpg","user_nickname":"你慈禧慈禧的秘密","skill_name":"英雄联盟","skill_single_unit":"局","technician_id":"38","technician_coin":"20","technician_voice_intro":"1","technician_voice_duration":"111"},{"user_id":"243","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2020/07/09/img_0313.jpg","user_nickname":"哦，民工你","skill_name":"叫醒","skill_single_unit":"半小时","technician_id":"35","technician_coin":"30","technician_voice_intro":"https://tiantong-1259630769.image.myqcloud.com/voice/2020/04/20/czh_voice_609074577.amr","technician_voice_duration":"7"}],"room":[{"room_id":"20","room_number":"22048636","room_auth_flg":"N","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex2.png","user_nickname":"锦州的小颜"},{"room_id":"36","room_number":"22059902","room_auth_flg":"N","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex2.png","user_nickname":"一只小喵喵"},{"room_id":"55","room_number":"22049726","room_auth_flg":"N","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2019/08/06/1565056670525.png","user_nickname":"韶关的沙福罗鸡"}],"posts":[{"short_posts_tag_id":"9","short_posts_tag_text":"添加标签111","short_posts_tag_img":"https://tiantong-1259630769.image.myqcloud.com/image/20200730/1596096525624751.jpg","posts_count":"8","short_posts_word":"发布动态1"},{"short_posts_tag_id":"8","short_posts_tag_text":"添加标签","short_posts_tag_img":"https://tiantong-1259630769.image.myqcloud.com/image/20200730/1596096525624751.jpg","posts_count":"8","short_posts_word":"发布动态1"},{"short_posts_tag_id":"7","short_posts_tag_text":"标签","short_posts_tag_img":"https://tiantong-1259630769.image.myqcloud.com/image/20200730/1596096525624751.jpg","posts_count":"8","short_posts_word":"发布动态1"}]}
     * r : 16.481876373291ms
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }


    public static class DBean {
        private List<HnUserListModel.DBean.ListBean> user;
        private List<HnSkillUserListModel.DBean.ListBean> technician;
        private List<HnHomeCateRoomModel.DBean.ListBean> room;
        private List<PostsBean> posts;
        private List<TagBean> tag;

        public List<TagBean> getTag() {
            return tag;
        }

        public void setTag(List<TagBean> tag) {
            this.tag = tag;
        }

        public List<HnUserListModel.DBean.ListBean> getUser() {
            return user;
        }

        public void setUser(List<HnUserListModel.DBean.ListBean> user) {
            this.user = user;
        }

        public List<HnSkillUserListModel.DBean.ListBean> getTechnician() {
            return technician;
        }

        public void setTechnician(List<HnSkillUserListModel.DBean.ListBean> technician) {
            this.technician = technician;
        }

        public List<HnHomeCateRoomModel.DBean.ListBean> getRoom() {
            return room;
        }

        public void setRoom(List<HnHomeCateRoomModel.DBean.ListBean> room) {
            this.room = room;
        }

        public List<PostsBean> getPosts() {
            return posts;
        }

        public void setPosts(List<PostsBean> posts) {
            this.posts = posts;
        }




        public static class PostsBean {
            /**
             * short_posts_tag_id : 9
             * short_posts_tag_text : 添加标签111
             * short_posts_tag_img : https://tiantong-1259630769.image.myqcloud.com/image/20200730/1596096525624751.jpg
             * posts_count : 8
             * short_posts_word : 发布动态1
             */

            private String short_posts_tag_id;
            private String short_posts_tag_text;
            private String short_posts_tag_img;
            private String posts_count;
            private String short_posts_word;

            public String getShort_posts_tag_id() {
                return short_posts_tag_id;
            }

            public void setShort_posts_tag_id(String short_posts_tag_id) {
                this.short_posts_tag_id = short_posts_tag_id;
            }

            public String getShort_posts_tag_text() {
                return short_posts_tag_text;
            }

            public void setShort_posts_tag_text(String short_posts_tag_text) {
                this.short_posts_tag_text = short_posts_tag_text;
            }

            public String getShort_posts_tag_img() {
                return short_posts_tag_img;
            }

            public void setShort_posts_tag_img(String short_posts_tag_img) {
                this.short_posts_tag_img = short_posts_tag_img;
            }

            public String getPosts_count() {
                return posts_count;
            }

            public void setPosts_count(String posts_count) {
                this.posts_count = posts_count;
            }

            public String getShort_posts_word() {
                return short_posts_word;
            }

            public void setShort_posts_word(String short_posts_word) {
                this.short_posts_word = short_posts_word;
            }
        }

        public static class TagBean{
            private String hot_recommend_type;
            private String hot_recommend_content;
            private String hot_recommend_info;

            public String getHot_recommend_type() {
                return hot_recommend_type;
            }

            public void setHot_recommend_type(String hot_recommend_type) {
                this.hot_recommend_type = hot_recommend_type;
            }

            public String getHot_recommend_content() {
                return hot_recommend_content;
            }

            public void setHot_recommend_content(String hot_recommend_content) {
                this.hot_recommend_content = hot_recommend_content;
            }

            public String getHot_recommend_info() {
                return hot_recommend_info;
            }

            public void setHot_recommend_info(String hot_recommend_info) {
                this.hot_recommend_info = hot_recommend_info;
            }
        }
    }
}
