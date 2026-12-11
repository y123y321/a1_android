package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.text.TextUtils;

import java.util.ArrayList;
import java.util.List;

public class HnHomeFollowModel extends BaseResponseModel {


    /**
     * d : {"live_follow_user_room":[{"user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","room_name":"432的房间","room_id":"141","score":"118","category_name":"音乐","live_room_category_bg_image":"","room_category":""}],"follow_room":[{"room_cover":"","room_name":"六盘水的正明斋糕点的房间","room_welcome_word":"欢迎来到房间","room_id":"108","category_name":"男友","room_category":"","room_cover_gif":"","room_cover_layer":""}],"guess_you_like":[{"room_cover":"","room_name":"六盘水的正明斋糕点的房间","category_name":"男友","user_nickname":"432","score":"13","type":"party","room_id":"108","live_room_category_bg_image":"","room_category":"","room_cover_gif":"","room_cover_layer":""}],"has_follow_user":"Y"}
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
         * live_follow_user_room : [{"user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","room_name":"432的房间","room_id":"141","score":"118","category_name":"音乐","live_room_category_bg_image":"","room_category":""}]
         * follow_room : [{"room_cover":"","room_name":"六盘水的正明斋糕点的房间","room_welcome_word":"欢迎来到房间","room_id":"108","category_name":"男友","room_category":"","room_cover_gif":"","room_cover_layer":""}]
         * guess_you_like : [{"room_cover":"","room_name":"六盘水的正明斋糕点的房间","category_name":"男友","user_nickname":"432","score":"13","type":"party","room_id":"108","live_room_category_bg_image":"","room_category":"","room_cover_gif":"","room_cover_layer":""}]
         * has_follow_user : Y
         */

        private String has_follow_user;
        private List<LiveFollowUserRoomBean> live_follow_user_room;
        private List<FollowRoomBean> follow_room;
        private List<GuessYouLikeBean> guess_you_like;

        public boolean isUserHaveFollow(){
            if (TextUtils.isEmpty(has_follow_user) || "N".equals(has_follow_user)){
                return false;
            }
            return true;
        }

        public String getHas_follow_user() {
            return has_follow_user;
        }

        public void setHas_follow_user(String has_follow_user) {
            this.has_follow_user = has_follow_user;
        }

        public List<LiveFollowUserRoomBean> getLive_follow_user_room() {
            return live_follow_user_room;
        }

        public void setLive_follow_user_room(List<LiveFollowUserRoomBean> live_follow_user_room) {
            this.live_follow_user_room = live_follow_user_room;
        }

        public List<FollowRoomBean> getFollow_room() {
            return follow_room;
        }

        public void setFollow_room(List<FollowRoomBean> follow_room) {
            this.follow_room = follow_room;
        }

        public List<GuessYouLikeBean> getGuess_you_like() {
            return guess_you_like;
        }

        public void setGuess_you_like(List<GuessYouLikeBean> guess_you_like) {
            this.guess_you_like = guess_you_like;
        }

        public static class LiveFollowUserRoomBean {
            /**
             * user_nickname : 432
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/static/sex1.png
             * room_name : 432的房间
             * room_id : 141
             * score : 118
             * category_name : 音乐
             * live_room_category_bg_image :
             * room_category :
             */

            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_gender;
            private String room_name;
            private String room_id;
            private String room_cover;
            private String room_cover_gif;
            private String score;
            private String category_name;
            private String live_room_category_bg_image;
            private String live_room_title;
            private String room_category;
            private String in_pk_flg;

            public String getUser_gender() {
                return user_gender;
            }

            public void setUser_gender(String user_gender) {
                this.user_gender = user_gender;
            }

            public String getRoom_cover() {
                return room_cover;
            }

            public void setRoom_cover(String room_cover) {
                this.room_cover = room_cover;
            }

            public String getRoom_cover_gif() {
                return room_cover_gif;
            }

            public void setRoom_cover_gif(String room_cover_gif) {
                this.room_cover_gif = room_cover_gif;
            }

            public String getLive_room_title() {
                return live_room_title;
            }

            public void setLive_room_title(String live_room_title) {
                this.live_room_title = live_room_title;
            }

            public String getIn_pk_flg() {
                return in_pk_flg;
            }

            public void setIn_pk_flg(String in_pk_flg) {
                this.in_pk_flg = in_pk_flg;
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

            public String getRoom_name() {
                return room_name;
            }

            public void setRoom_name(String room_name) {
                this.room_name = room_name;
            }

            public String getRoom_id() {
                return room_id;
            }

            public void setRoom_id(String room_id) {
                this.room_id = room_id;
            }

            public String getScore() {
                return score;
            }

            public void setScore(String score) {
                this.score = score;
            }

            public String getCategory_name() {
                return category_name;
            }

            public void setCategory_name(String category_name) {
                this.category_name = category_name;
            }

            public String getLive_room_category_bg_image() {
                return live_room_category_bg_image;
            }

            public void setLive_room_category_bg_image(String live_room_category_bg_image) {
                this.live_room_category_bg_image = live_room_category_bg_image;
            }

            public String getRoom_category() {
                return room_category;
            }

            public void setRoom_category(String room_category) {
                this.room_category = room_category;
            }
        }

        public static class FollowRoomBean {

            /**
             * room_cover : https://tiantong-1259630769.image.myqcloud.com/image/20210301/1614574851955071.png
             * room_cover_gif :
             * room_cover_layer :
             * room_name : 437的房间
             * room_welcome_word :
             * room_id : 124
             * room_category : friend
             * category_name : 女友
             * category_bg_image :
             * room_open_flg : Y
             * room_auth_flg : N
             * user_nickname : 437
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/2020/11/16/1605519706295.png
             * user_gender : male
             */

            private String room_cover;
            private String room_cover_gif;
            private String room_cover_layer;
            private String room_name;
            private String room_welcome_word;
            private String room_id;
            private String room_category;
            private String category_name;
            private String category_bg_image;
            private String room_open_flg;
            private String room_auth_flg;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_gender;
            private String room_hot_reward_number;
            private String pk_title;
            private String in_pk_flg;
            private String score;
            private String room_online_count;
            private List<String> room_seat_list;
            private String room_hot_value;

            private String room_party_category_id;
            private String room_show_tag;

            public String getRoom_show_tag() {
                return room_show_tag;
            }

            public void setRoom_show_tag(String room_show_tag) {
                this.room_show_tag = room_show_tag;
            }

            public String getRoom_party_category_id() {
                return room_party_category_id;
            }

            public void setRoom_party_category_id(String room_party_category_id) {
                this.room_party_category_id = room_party_category_id;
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

            public String getRoom_hot_reward_number() {
                return room_hot_reward_number;
            }

            public void setRoom_hot_reward_number(String room_hot_reward_number) {
                this.room_hot_reward_number = room_hot_reward_number;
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

            public String getRoom_online_count() {
                return room_online_count;
            }

            public void setRoom_online_count(String room_online_count) {
                this.room_online_count = room_online_count;
            }

            public List<String> getRoom_seat_list() {
                if (room_seat_list == null){
                    room_seat_list = new ArrayList<>();
                }
                return room_seat_list;
            }

            public void setRoom_seat_list(List<String> room_seat_list) {
                this.room_seat_list = room_seat_list;
            }

            public String getRoom_cover() {
                return room_cover;
            }

            public void setRoom_cover(String room_cover) {
                this.room_cover = room_cover;
            }

            public String getRoom_cover_gif() {
                return room_cover_gif;
            }

            public void setRoom_cover_gif(String room_cover_gif) {
                this.room_cover_gif = room_cover_gif;
            }

            public String getRoom_cover_layer() {
                return room_cover_layer;
            }

            public void setRoom_cover_layer(String room_cover_layer) {
                this.room_cover_layer = room_cover_layer;
            }

            public String getRoom_name() {
                return room_name;
            }

            public void setRoom_name(String room_name) {
                this.room_name = room_name;
            }

            public String getRoom_welcome_word() {
                return room_welcome_word;
            }

            public void setRoom_welcome_word(String room_welcome_word) {
                this.room_welcome_word = room_welcome_word;
            }

            public String getRoom_id() {
                return room_id;
            }

            public void setRoom_id(String room_id) {
                this.room_id = room_id;
            }

            public String getRoom_category() {
                return room_category;
            }

            public void setRoom_category(String room_category) {
                this.room_category = room_category;
            }

            public String getCategory_name() {
                return category_name;
            }

            public void setCategory_name(String category_name) {
                this.category_name = category_name;
            }

            public String getCategory_bg_image() {
                return category_bg_image;
            }

            public void setCategory_bg_image(String category_bg_image) {
                this.category_bg_image = category_bg_image;
            }

            public String getRoom_open_flg() {
                return room_open_flg;
            }

            public void setRoom_open_flg(String room_open_flg) {
                this.room_open_flg = room_open_flg;
            }

            public String getRoom_auth_flg() {
                return room_auth_flg;
            }

            public void setRoom_auth_flg(String room_auth_flg) {
                this.room_auth_flg = room_auth_flg;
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

            public String getUser_gender() {
                return user_gender;
            }

            public void setUser_gender(String user_gender) {
                this.user_gender = user_gender;
            }
        }

        public static class GuessYouLikeBean {
            /**
             * room_cover :
             * room_name : 六盘水的正明斋糕点的房间
             * category_name : 男友
             * user_nickname : 432
             * score : 13
             * type : party
             * room_id : 108
             * live_room_category_bg_image :
             * room_category :
             * room_cover_gif :
             * room_cover_layer :
             */
            private String room_cover;
            private String room_cover_gif;
            private String room_cover_layer;
            private String room_name;
            private String room_welcome_word;
            private String room_id;
            private String room_category;
            private String category_name;
            private String category_bg_image;
            private String room_open_flg;
            private String room_auth_flg;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_gender;
            private String room_hot_reward_number;
            private String pk_title;
            private String in_pk_flg;
            private String room_online_count;
            private List<String> room_seat_list;
            private String score;
            private String type;
            private String live_room_category_bg_image;
            private String room_hot_value;

            private String room_party_category_id;
            private String room_show_tag;

            public String getRoom_show_tag() {
                return room_show_tag;
            }

            public void setRoom_show_tag(String room_show_tag) {
                this.room_show_tag = room_show_tag;
            }

            public String getRoom_party_category_id() {
                return room_party_category_id;
            }

            public void setRoom_party_category_id(String room_party_category_id) {
                this.room_party_category_id = room_party_category_id;
            }

            public String getRoom_hot_value() {
                return room_hot_value;
            }

            public void setRoom_hot_value(String room_hot_value) {
                this.room_hot_value = room_hot_value;
            }

            public String getRoom_welcome_word() {
                return room_welcome_word;
            }

            public void setRoom_welcome_word(String room_welcome_word) {
                this.room_welcome_word = room_welcome_word;
            }

            public String getCategory_bg_image() {
                return category_bg_image;
            }

            public void setCategory_bg_image(String category_bg_image) {
                this.category_bg_image = category_bg_image;
            }

            public String getRoom_open_flg() {
                return room_open_flg;
            }

            public void setRoom_open_flg(String room_open_flg) {
                this.room_open_flg = room_open_flg;
            }

            public String getRoom_auth_flg() {
                return room_auth_flg;
            }

            public void setRoom_auth_flg(String room_auth_flg) {
                this.room_auth_flg = room_auth_flg;
            }

            public String getUser_avatar() {
                return user_avatar;
            }

            public void setUser_avatar(String user_avatar) {
                this.user_avatar = user_avatar;
            }

            public String getUser_gender() {
                return user_gender;
            }

            public void setUser_gender(String user_gender) {
                this.user_gender = user_gender;
            }

            public String getRoom_hot_reward_number() {
                return room_hot_reward_number;
            }

            public void setRoom_hot_reward_number(String room_hot_reward_number) {
                this.room_hot_reward_number = room_hot_reward_number;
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

            public String getRoom_online_count() {
                return room_online_count;
            }

            public void setRoom_online_count(String room_online_count) {
                this.room_online_count = room_online_count;
            }

            public List<String> getRoom_seat_list() {
                if(room_seat_list == null){
                    room_seat_list = new ArrayList<>();
                }
                return room_seat_list;
            }

            public void setRoom_seat_list(List<String> room_seat_list) {
                this.room_seat_list = room_seat_list;
            }

            public String getRoom_cover() {
                return room_cover;
            }

            public void setRoom_cover(String room_cover) {
                this.room_cover = room_cover;
            }

            public String getRoom_name() {
                return room_name;
            }

            public void setRoom_name(String room_name) {
                this.room_name = room_name;
            }

            public String getCategory_name() {
                return category_name;
            }

            public void setCategory_name(String category_name) {
                this.category_name = category_name;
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

            public String getScore() {
                return score;
            }

            public void setScore(String score) {
                this.score = score;
            }

            public String getType() {
                return type;
            }

            public void setType(String type) {
                this.type = type;
            }

            public String getRoom_id() {
                return room_id;
            }

            public void setRoom_id(String room_id) {
                this.room_id = room_id;
            }

            public String getLive_room_category_bg_image() {
                return live_room_category_bg_image;
            }

            public void setLive_room_category_bg_image(String live_room_category_bg_image) {
                this.live_room_category_bg_image = live_room_category_bg_image;
            }

            public String getRoom_category() {
                return room_category;
            }

            public void setRoom_category(String room_category) {
                this.room_category = room_category;
            }

            public String getRoom_cover_gif() {
                return room_cover_gif;
            }

            public void setRoom_cover_gif(String room_cover_gif) {
                this.room_cover_gif = room_cover_gif;
            }

            public String getRoom_cover_layer() {
                return room_cover_layer;
            }

            public void setRoom_cover_layer(String room_cover_layer) {
                this.room_cover_layer = room_cover_layer;
            }
        }
    }
}
