package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.text.TextUtils;

import com.chad.library.adapter.base.entity.MultiItemEntity;

import java.util.List;

/**
 * 首页直播间列表
 */
public class HnLiveRoomModel extends BaseResponseModel {

    /**
     * d : {"list":[{"room_id":"141","room_cover":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","live_room_category_name":"情感","live_room_category_bg_image":"","live_room_title":"432的房间","user_nickname":"432","room_online_count":"2","room_hot_sort":"2"},{"room_id":"151","room_cover":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","live_room_category_name":"聊天","live_room_category_bg_image":"","live_room_title":"摇滚歌曲\r直播间","user_nickname":"429","room_online_count":"1","room_hot_sort":"2"},{"room_id":"152","room_cover":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex2.png","live_room_category_name":"音乐","live_room_category_bg_image":"","live_room_title":"原创歌曲直播间","user_nickname":"82","room_online_count":"1","room_hot_sort":"2"}]}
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

        public static class ListBean implements MultiItemEntity {
            /**
             * room_id : 141
             * room_cover : https://tiantong-1259630769.image.myqcloud.com/static/sex1.png
             * live_room_category_name : 情感
             * live_room_category_bg_image :
             * live_room_title : 432的房间
             * user_nickname : 432
             * room_online_count : 2
             * room_hot_sort : 2
             */

            private String room_organization_cove;
            private String room_id;
            private String room_cover;
            private String room_cover_gif;
            private String live_room_category_name;
            private String live_room_category_bg_image;
            private String live_room_title;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String room_online_count;
            private String room_hot_sort;
            private String user_gender;
            private String in_pk_flg;
            private String room_hot_rank;
            private String room_hot_value;
            private String authenticate_user;
            private String room_show_tag;
            private String party_tag_bg;
            private String room_hot_reward_number;


            public String getRoom_organization_cove() {
                return room_organization_cove;
            }

            public void setRoom_organization_cove(String room_organization_cove) {
                this.room_organization_cove = room_organization_cove;
            }

            public String getRoom_hot_reward_number() {
                return room_hot_reward_number;
            }

            public void setRoom_hot_reward_number(String room_hot_reward_number) {
                this.room_hot_reward_number = room_hot_reward_number;
            }

            private List<HnBannerModel.DBean.CarouselBean> carousel;
            private boolean haveBanner=false;
            public ListBean() {
            }
            public ListBean(List<HnBannerModel.DBean.CarouselBean> carousel, boolean haveBanner) {
                this.carousel = carousel;
                this.haveBanner = haveBanner;
            }

            public String getParty_tag_bg() {
                return party_tag_bg;
            }

            public void setParty_tag_bg(String party_tag_bg) {
                this.party_tag_bg = party_tag_bg;
            }

            public String getRoom_show_tag() {
                return room_show_tag;
            }

            public void setRoom_show_tag(String room_show_tag) {
                this.room_show_tag = room_show_tag;
            }

            public boolean isHaveBanner() {
                return haveBanner;
            }

            public void setHaveBanner(boolean haveBanner) {
                this.haveBanner = haveBanner;
            }

            public List<HnBannerModel.DBean.CarouselBean> getCarousel() {
                return carousel;
            }

            public void setCarousel(List<HnBannerModel.DBean.CarouselBean> carousel) {
                this.carousel = carousel;
            }

            public String getAuthenticate_user() {
                return authenticate_user;
            }

            public void setAuthenticate_user(String authenticate_user) {
                this.authenticate_user = authenticate_user;
            }

            public String getRoom_hot_rank() {
                return room_hot_rank;
            }

            public void setRoom_hot_rank(String room_hot_rank) {
                this.room_hot_rank = room_hot_rank;
            }

            public String getRoom_hot_value() {
                return room_hot_value;
            }

            public void setRoom_hot_value(String room_hot_value) {
                this.room_hot_value = room_hot_value;
            }

            public String getIn_pk_flg() {
                return in_pk_flg;
            }

            public void setIn_pk_flg(String in_pk_flg) {
                this.in_pk_flg = in_pk_flg;
            }

            public String getUser_gender() {
                return user_gender;
            }

            public void setUser_gender(String user_gender) {
                this.user_gender = user_gender;
            }

            public String getRoom_cover_gif() {
                return room_cover_gif;
            }

            public void setRoom_cover_gif(String room_cover_gif) {
                this.room_cover_gif = room_cover_gif;
            }

            public String getRoom_id() {
                return room_id;
            }

            public void setRoom_id(String room_id) {
                this.room_id = room_id;
            }

            public String getRoom_cover() {
                return room_cover;
            }

            public void setRoom_cover(String room_cover) {
                this.room_cover = room_cover;
            }

            public String getLive_room_category_name() {
                return live_room_category_name;
            }

            public void setLive_room_category_name(String live_room_category_name) {
                this.live_room_category_name = live_room_category_name;
            }

            public String getLive_room_category_bg_image() {
                return live_room_category_bg_image;
            }

            public void setLive_room_category_bg_image(String live_room_category_bg_image) {
                this.live_room_category_bg_image = live_room_category_bg_image;
            }

            public String getLive_room_title() {
                return live_room_title;
            }

            public void setLive_room_title(String live_room_title) {
                this.live_room_title = live_room_title;
            }

            public String getUser_nickname() {
                return user_nickname;
            }

            public String getUserNickNameInLength8(){
                if (TextUtils.isEmpty(user_nickname)){
                    return "";
                }
                if (user_nickname.length() > 8){
                    user_nickname = user_nickname.substring(0,8) + "..";
                }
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

            public String getRoom_online_count() {
                return room_online_count;
            }

            public void setRoom_online_count(String room_online_count) {
                this.room_online_count = room_online_count;
            }

            public String getRoom_hot_sort() {
                return room_hot_sort;
            }

            public void setRoom_hot_sort(String room_hot_sort) {
                this.room_hot_sort = room_hot_sort;
            }

            @Override
            public int getItemType() {
                if(haveBanner)return HnHomeCateRoomModel.ROOM_Banner;
                return HnHomeCateRoomModel. ROOM_NORMAL;
            }
        }
    }
}
