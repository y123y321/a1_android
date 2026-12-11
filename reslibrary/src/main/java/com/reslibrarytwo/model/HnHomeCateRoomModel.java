package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import com.chad.library.adapter.base.entity.MultiItemEntity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 */

public class HnHomeCateRoomModel extends BaseResponseModel {
    public static final int ROOM_NORMAL = 1;
    public static final int ROOM_MORE = 2;
    public static final int ROOM_Banner = 3;


    /**
     * d : {"list":[{"room_id":"1","room_number":"22011581","room_name":"我的小房间","room_cover":"https://cskj-1257854899.image.myqcloud.com/image/2019/05/01/1556685174488.png","room_auth_flg":"Y","room_live_model":"auth","room_open_flg":"Y","room_online_count":"0"},{"room_id":"2","room_number":"22002981","room_name":"小二的训练营","room_cover":"https://cskj-1257854899.image.myqcloud.com/image/2019/04/27/1556348689477.png","room_auth_flg":"Y","room_live_model":"free","room_open_flg":"Y","room_online_count":"0"}]}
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
        private List<ListBean> recommend_list;

        public List<ListBean> getRecommend_list() {
            return recommend_list;
        }

        public void setRecommend_list(List<ListBean> recommend_list) {
            this.recommend_list = recommend_list;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean implements MultiItemEntity, Serializable {
            public ListBean(String room_id) {
                this.room_id = room_id;
            }

            public ListBean() {

            }
            /**
             * room_id : 1
             * room_number : 22011581
             * room_name : 我的小房间
             * room_cover : https://cskj-1257854899.image.myqcloud.com/image/2019/05/01/1556685174488.png
             * room_auth_flg : Y
             * room_live_model : auth
             * room_open_flg : Y
             * room_online_count : 0
             */

            private String room_number_pretty_flg;
            private String room_party_category_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String room_id;
            private String room_number;
            private String room_name;
            private String room_cover;
            private String room_cover_layer;
            private String room_auth_flg;
            private String room_live_model;
            private String room_open_flg;
            private String room_category;
            private String room_online_count;
            private String room_hot_reward_number;
            private String room_selection_flg;
            private String room_user_id;//房主用户ID
            private String user_role_flg;//'normal(普通用户)', 'owner(房主)', 'admin(管理员)'
            private String in_pk_flg;
            private String score;
            private String party_tag_bg;
            private String room_tag_icon;
            private String room_hot_value;
            private String pk_title;//first_place=冠军 second_place=亚军 third_place=季军 ""=没有头衔
            private String room_show_tag;//first_sort=热度第一、second_sort=热度第二、third_sort=热度第三；PK冠军：first_place=冠军、second_place=亚军、third_place=季军，新厅：new_room，没有标签=空字符串
            private List<String> room_seat_list;//房间内麦上用户

            private String boss_avatar;
            public String getRoom_tag_icon() {
                return room_tag_icon;
            }

            public void setRoom_tag_icon(String room_tag_icon) {
                this.room_tag_icon = room_tag_icon;
            }

            public String getRoom_number_pretty_flg() {
                return room_number_pretty_flg;
            }

            public void setRoom_number_pretty_flg(String room_number_pretty_flg) {
                this.room_number_pretty_flg = room_number_pretty_flg;
            }

            private List<HnBannerModel.DBean.CarouselBean> carousel;
            private boolean haveBanner=false;

            public ListBean(List<HnBannerModel.DBean.CarouselBean> carousel, boolean haveBanner) {
                this.carousel = carousel;
                this.haveBanner = haveBanner;
            }

            public String getBoss_avatar() {
                return boss_avatar;
            }

            public void setBoss_avatar(String boss_avatar) {
                this.boss_avatar = boss_avatar;
            }

            public String getParty_tag_bg() {
                return party_tag_bg;
            }

            public void setParty_tag_bg(String party_tag_bg) {
                this.party_tag_bg = party_tag_bg;
            }


            public List<HnBannerModel.DBean.CarouselBean> getCarousel() {
                return carousel;
            }

            public void setCarousel(List<HnBannerModel.DBean.CarouselBean> carousel) {
                this.carousel = carousel;
            }

            public String getRoom_party_category_id() {
                return room_party_category_id;
            }

            public void setRoom_party_category_id(String room_party_category_id) {
                this.room_party_category_id = room_party_category_id;
            }

            public String getRoom_show_tag() {
                return room_show_tag;
            }

            public void setRoom_show_tag(String room_show_tag) {
                this.room_show_tag = room_show_tag;
            }

            public String getRoom_hot_value() {
                return room_hot_value;
            }

            public void setRoom_hot_value(String room_hot_value) {
                this.room_hot_value = room_hot_value;
            }

            public String getScore() {
                return score;
            }

            public void setScore(String score) {
                this.score = score;
            }

            public String getPk_title() {
                return pk_title;
            }

            public void setPk_title(String pk_title) {
                this.pk_title = pk_title;
            }

            public String getIn_pk_flg() {
                return in_pk_flg;
            }

            public void setIn_pk_flg(String in_pk_flg) {
                this.in_pk_flg = in_pk_flg;
            }

            public String getRoom_cover_layer() {
                return room_cover_layer;
            }

            public void setRoom_cover_layer(String room_cover_layer) {
                this.room_cover_layer = room_cover_layer;
            }

            public String getRoom_cover_gif() {
                return room_cover_layer;
            }



            public List<String> getRoom_seat_list() {
                if(room_seat_list==null){
                    room_seat_list=new ArrayList<>();
                }
                return room_seat_list;
            }

            public void setRoom_seat_list(List<String> room_seat_list) {
                this.room_seat_list = room_seat_list;
            }

            public String getRoom_hot_reward_number() {
                return room_hot_reward_number;
            }

            public void setRoom_hot_reward_number(String room_hot_reward_number) {
                this.room_hot_reward_number = room_hot_reward_number;
            }

            public String getRoom_selection_flg() {
                return room_selection_flg;
            }

            public void setRoom_selection_flg(String room_selection_flg) {
                this.room_selection_flg = room_selection_flg;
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

            public String getUser_role_flg() {
                return user_role_flg;
            }

            public void setUser_role_flg(String user_role_flg) {
                this.user_role_flg = user_role_flg;
            }

            public String getRoom_user_id() {
                return room_user_id;
            }

            public void setRoom_user_id(String room_user_id) {
                this.room_user_id = room_user_id;
            }

            public String getRoom_category() {
                return room_category;
            }

            public void setRoom_category(String room_category) {
                this.room_category = room_category;
            }

            public String getRoom_id() {
                return room_id;
            }

            public void setRoom_id(String room_id) {
                this.room_id = room_id;
            }

            public String getRoom_number() {
                return room_number;
            }

            public void setRoom_number(String room_number) {
                this.room_number = room_number;
            }

            public String getRoom_name() {
                return room_name;
            }

            public void setRoom_name(String room_name) {
                this.room_name = room_name;
            }

            public String getRoom_cover() {
                return room_cover;
            }

            public void setRoom_cover(String room_cover) {
                this.room_cover = room_cover;
            }

            public String getRoom_auth_flg() {
                return room_auth_flg;
            }

            public void setRoom_auth_flg(String room_auth_flg) {
                this.room_auth_flg = room_auth_flg;
            }

            public String getRoom_live_model() {
                return room_live_model;
            }

            public void setRoom_live_model(String room_live_model) {
                this.room_live_model = room_live_model;
            }

            public String getRoom_open_flg() {
                return room_open_flg;
            }

            public void setRoom_open_flg(String room_open_flg) {
                this.room_open_flg = room_open_flg;
            }

            public String getRoom_online_count() {
                return room_online_count;
            }

            public void setRoom_online_count(String room_online_count) {
                this.room_online_count = room_online_count;
            }

            @Override
            public int getItemType() {
                if(haveBanner)return ROOM_Banner;
                return "-1".equals(getRoom_id()) ? ROOM_MORE : ROOM_NORMAL;
            }
        }
    }
}
