package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import com.reslibrarytwo.bean.HnUserBubbleBean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 */

public class HnUserMessageDetailModel extends BaseResponseModel implements Serializable {
    //hall 厅房，music_team 音乐组队房，music_game 音乐游戏房
    public static final String ROOM_TYPE_Hall = "hall";
    public static final String ROOM_TYPE_Music_Team = "music_team";
    public static final String ROOM_TYPE_Music_Game = "music_game";
    public static final String ROOM_TYPE_Live = "live"; //直播间

    /**
     * d : {"user_id":"12","user_number":"66703999","user_nickname":"阿拉尔的小曹","user_avatar":"","user_avatar_frame":"0","user_birth":"","user_gender":"unset","user_rich_level":"1","user_charm_level":"1","user_follow_total":"0","user_fans_total":"0","user_intro":"","user_voice_intro":"","user_voice_intro_duration":"0","user_constellation":"","user_profession":"","user_city":"","user_enter_room":{"room_id":"1","room_number":"1","room_name":"我的小房间","room_cover":"https://cskj-1257854899.image.myqcloud.com/image/2019/05/01/1556685174488.png","room_auth_flg":"Y","room_live_model":"auth","room_open_flg":"Y","room_online_count":"2","room_category":"normal","room_user_id":"13"},"gift_list":[{"gift_log_gift_logo":"https://lebolive-1255651273.image.myqcloud.com/image/20180608/1528435435745937.png","gift_log_gift_name":"四叶草","total_number":"1"},{"gift_log_gift_logo":"https://lebolive-1255651273.image.myqcloud.com/image/20180608/1528435464651520.png","gift_log_gift_name":"泡泡糖","total_number":"3"}],"user_follow_flg":"N","user_black_flg":"N"}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean implements Serializable {
        /**
         * user_id : 12
         * user_number : 66703999
         * user_nickname : 阿拉尔的小曹
         * user_avatar :
         * user_avatar_frame : 0
         * user_birth :
         * user_gender : unset
         * user_rich_level : 1
         * user_charm_level : 1
         * user_follow_total : 0
         * user_fans_total : 0
         * user_intro :
         * user_voice_intro :
         * user_voice_intro_duration : 0
         * user_constellation :
         * user_profession :
         * user_city :
         * user_enter_room : {"room_id":"1","room_number":"1","room_name":"我的小房间","room_cover":"https://cskj-1257854899.image.myqcloud.com/image/2019/05/01/1556685174488.png","room_auth_flg":"Y","room_live_model":"auth","room_open_flg":"Y","room_online_count":"2","room_category":"normal","room_user_id":"13"}
         * gift_list : [{"gift_log_gift_logo":"https://lebolive-1255651273.image.myqcloud.com/image/20180608/1528435435745937.png","gift_log_gift_name":"四叶草","total_number":"1"},{"gift_log_gift_logo":"https://lebolive-1255651273.image.myqcloud.com/image/20180608/1528435464651520.png","gift_log_gift_name":"泡泡糖","total_number":"3"}]
         * user_follow_flg : N
         * user_black_flg : N
         */
        private boolean allow_patted_relation;
        private String user_id;
        private String user_number;
        private String user_nickname;
        private HnColorfulNicknameBean user_colorful_nickname;
        private String user_avatar;
        private String user_avatar_frame;
        private String user_birth;
        private String user_gender;
        private String user_rich_level;
        private String user_charm_level;
        private String user_follow_total;
        private String user_fans_total;
        private String user_posts_total;
        private String user_posts_voice_total;
        private String user_intro;
        private String user_voice_intro;
        private String user_voice_intro_duration;
        private String user_constellation;
        private String user_profession;
        private String user_city;
        private String user_online_flg;
        private UserEnterRoomBean user_enter_room;

        private String user_follow_flg;
        private String user_black_flg;
        private List<GiftListBean> gift_list;
        private ShareBean share;
        private List<UserImageBean> user_image;

        private String user_show_new = "N";
        private String exists_technician_flg = "N";//  Y 对方有技能  N 对方没有技能
        private int technician_count = 0;
        private String user_frame_source;
        private String user_avatar_frame_svga;
        private String user_written_off_flg = "N";
        private String user_login_forbid_flg = "N";
        private HnUserBubbleBean user_bubble_info;
        private String user_nobility_source;
        private String user_title_source;
        private String user_rank_avatar;
        private String organization_name;
        private String user_group_flg;
        private String user_profile_effects_source;
        private int room_count;

        private String room_type;//hall 厅房，music_team 音乐组队房，music_game 音乐游戏房
        private String room_id;
        private String text;

        private String user_to_follow_flg;//互相关注
        private long say_hi_stay_duration;
        private ArrayList<HnSkillUserListModel.DBean.ListBean> technician_list;
        private String user_agent_category;
        private String profile_svga;
        private String is_last_month_super_user;
        private String organization_level_icon;

        //用户星星数量
        private int user_stars;

        public boolean isAllow_patted_relation() {
            return allow_patted_relation;
        }

        public void setAllow_patted_relation(boolean allow_patted_relation) {
            this.allow_patted_relation = allow_patted_relation;
        }

        public String getUser_group_flg() {
            return user_group_flg;
        }

        public void setUser_group_flg(String user_group_flg) {
            this.user_group_flg = user_group_flg;
        }

        public String getUser_avatar_frame_svga() {
            return user_avatar_frame_svga;
        }

        public void setUser_avatar_frame_svga(String user_avatar_frame_svga) {
            this.user_avatar_frame_svga = user_avatar_frame_svga;
        }

        public int getUser_stars() {
            return user_stars;
        }

        public void setUser_stars(int user_stars) {
            this.user_stars = user_stars;
        }

        public String getOrganization_level_icon() {
            return organization_level_icon;
        }

        public void setOrganization_level_icon(String organization_level_icon) {
            this.organization_level_icon = organization_level_icon;
        }

        public String getIs_last_month_super_user() {
            return is_last_month_super_user;
        }

        public void setIs_last_month_super_user(String is_last_month_super_user) {
            this.is_last_month_super_user = is_last_month_super_user;
        }

        public String getProfile_svga() {
            return profile_svga;
        }

        public void setProfile_svga(String profile_svga) {
            this.profile_svga = profile_svga;
        }

        public String getUser_agent_category() {
            return user_agent_category;
        }

        public void setUser_agent_category(String user_agent_category) {
            this.user_agent_category = user_agent_category;
        }

        public ArrayList<HnSkillUserListModel.DBean.ListBean> getTechnician_list() {
            if (technician_list == null) {
                technician_list = new ArrayList<>();
            }
            return technician_list;
        }

        public void setTechnician_list(ArrayList<HnSkillUserListModel.DBean.ListBean> technician_list) {
            this.technician_list = technician_list;
        }

        public long getSay_hi_stay_duration() {
            return say_hi_stay_duration;
        }

        public void setSay_hi_stay_duration(long say_hi_stay_duration) {
            this.say_hi_stay_duration = say_hi_stay_duration;
        }

        public String getUser_to_follow_flg() {
            return user_to_follow_flg;
        }

        public void setUser_to_follow_flg(String user_to_follow_flg) {
            this.user_to_follow_flg = user_to_follow_flg;
        }

        public int getRoom_count() {
            return room_count;
        }

        public void setRoom_count(int room_count) {
            this.room_count = room_count;
        }

        public String getRoom_type() {
            return room_type;
        }

        public void setRoom_type(String room_type) {
            this.room_type = room_type;
        }

        public String getRoom_id() {
            return room_id;
        }

        public void setRoom_id(String room_id) {
            this.room_id = room_id;
        }

        public String getText() {
            return text;
        }

        public void setText(String text) {
            this.text = text;
        }

        public String getUser_profile_effects_source() {
            return user_profile_effects_source;
        }

        public void setUser_profile_effects_source(String user_profile_effects_source) {
            this.user_profile_effects_source = user_profile_effects_source;
        }

        public String getUser_title_source() {
            return user_title_source;
        }

        public void setUser_title_source(String user_title_source) {
            this.user_title_source = user_title_source;
        }

        public String getUser_posts_voice_total() {
            return user_posts_voice_total;
        }

        public void setUser_posts_voice_total(String user_posts_voice_total) {
            this.user_posts_voice_total = user_posts_voice_total;
        }

        public String getOrganization_name() {
            return organization_name;
        }

        public void setOrganization_name(String organization_name) {
            this.organization_name = organization_name;
        }

        public String getUser_rank_avatar() {
            return user_rank_avatar;
        }

        public void setUser_rank_avatar(String user_rank_avatar) {
            this.user_rank_avatar = user_rank_avatar;
        }

        public String getUser_nobility_source() {
            return user_nobility_source;
        }

        public void setUser_nobility_source(String user_nobility_source) {
            this.user_nobility_source = user_nobility_source;
        }

        public int getTechnician_count() {
            return technician_count;
        }

        public void setTechnician_count(int technician_count) {
            this.technician_count = technician_count;
        }

        public String getExists_technician_flg() {
            return exists_technician_flg;
        }

        public void setExists_technician_flg(String exists_technician_flg) {
            this.exists_technician_flg = exists_technician_flg;
        }

        public String getUser_login_forbid_flg() {
            return user_login_forbid_flg;
        }

        public void setUser_login_forbid_flg(String user_login_forbid_flg) {
            this.user_login_forbid_flg = user_login_forbid_flg;
        }

        public String getUser_written_off_flg() {
            return user_written_off_flg;
        }

        public void setUser_written_off_flg(String user_written_off_flg) {
            this.user_written_off_flg = user_written_off_flg;
        }

        public String getUser_online_flg() {
            return user_online_flg;
        }

        public void setUser_online_flg(String user_online_flg) {
            this.user_online_flg = user_online_flg;
        }

        public HnUserBubbleBean getUser_bubble_info() {
            return user_bubble_info;
        }

        public void setUser_bubble_info(HnUserBubbleBean user_bubble_info) {
            this.user_bubble_info = user_bubble_info;
        }

        public String getUser_frame_source() {
            return user_frame_source;
        }

        public void setUser_frame_source(String user_frame_source) {
            this.user_frame_source = user_frame_source;
        }

        public String getUser_show_new() {

            return user_show_new;
        }

        public boolean getUserShowNew() {
            if ("Y".equals(user_show_new))
                return true;
            return false;
        }

        public void setUser_show_new(String user_show_new) {
            this.user_show_new = user_show_new;
        }

        public List<UserImageBean> getUser_image() {
            return user_image;
        }

        public void setUser_image(List<UserImageBean> user_image) {
            this.user_image = user_image;
        }

        public ShareBean getShare() {
            return share;
        }

        public void setShare(ShareBean share) {
            this.share = share;
        }

        public String getUser_posts_total() {
            return user_posts_total;
        }

        public void setUser_posts_total(String user_posts_total) {
            this.user_posts_total = user_posts_total;
        }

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

        public String getUser_avatar_frame() {
            return user_avatar_frame;
        }

        public void setUser_avatar_frame(String user_avatar_frame) {
            this.user_avatar_frame = user_avatar_frame;
        }

        public String getUser_birth() {
            return user_birth;
        }

        public void setUser_birth(String user_birth) {
            this.user_birth = user_birth;
        }

        public String getUser_gender() {
            return user_gender;
        }

        public void setUser_gender(String user_gender) {
            this.user_gender = user_gender;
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

        public String getUser_follow_total() {
            return user_follow_total;
        }

        public void setUser_follow_total(String user_follow_total) {
            this.user_follow_total = user_follow_total;
        }

        public String getUser_fans_total() {
            return user_fans_total;
        }

        public void setUser_fans_total(String user_fans_total) {
            this.user_fans_total = user_fans_total;
        }

        public String getUser_intro() {
            return user_intro;
        }

        public void setUser_intro(String user_intro) {
            this.user_intro = user_intro;
        }

        public String getUser_voice_intro() {
            return user_voice_intro;
        }

        public void setUser_voice_intro(String user_voice_intro) {
            this.user_voice_intro = user_voice_intro;
        }

        public String getUser_voice_intro_duration() {
            return user_voice_intro_duration;
        }

        public void setUser_voice_intro_duration(String user_voice_intro_duration) {
            this.user_voice_intro_duration = user_voice_intro_duration;
        }

        public String getUser_constellation() {
            return user_constellation;
        }

        public void setUser_constellation(String user_constellation) {
            this.user_constellation = user_constellation;
        }

        public String getUser_profession() {
            return user_profession;
        }

        public void setUser_profession(String user_profession) {
            this.user_profession = user_profession;
        }

        public String getUser_city() {
            return user_city;
        }

        public void setUser_city(String user_city) {
            this.user_city = user_city;
        }

        public UserEnterRoomBean getUser_enter_room() {
            return user_enter_room;
        }

        public void setUser_enter_room(UserEnterRoomBean user_enter_room) {
            this.user_enter_room = user_enter_room;
        }

        public String getUser_follow_flg() {
            return user_follow_flg;
        }

        public void setUser_follow_flg(String user_follow_flg) {
            this.user_follow_flg = user_follow_flg;
        }

        public String getUser_black_flg() {
            return user_black_flg;
        }

        public void setUser_black_flg(String user_black_flg) {
            this.user_black_flg = user_black_flg;
        }

        public List<GiftListBean> getGift_list() {
            return gift_list;
        }

        public void setGift_list(List<GiftListBean> gift_list) {
            this.gift_list = gift_list;
        }

        public static class UserEnterRoomBean implements Serializable {
            /**
             * room_id : 1
             * room_number : 1
             * room_name : 我的小房间
             * room_cover : https://cskj-1257854899.image.myqcloud.com/image/2019/05/01/1556685174488.png
             * room_auth_flg : Y
             * room_live_model : auth
             * room_open_flg : Y
             * room_online_count : 2
             * room_category : normal
             * room_user_id : 13
             */

            private String room_id;
            private String room_number;
            private String room_name;
            private String room_cover;
            private String room_auth_flg;
            private String room_live_model;
            private String room_open_flg;
            private String room_online_count;
            private String room_category;
            private String room_user_id;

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

            public String getRoom_category() {
                return room_category;
            }

            public void setRoom_category(String room_category) {
                this.room_category = room_category;
            }

            public String getRoom_user_id() {
                return room_user_id;
            }

            public void setRoom_user_id(String room_user_id) {
                this.room_user_id = room_user_id;
            }
        }

        public static class GiftListBean implements Serializable {
            /**
             * gift_log_gift_logo : https://lebolive-1255651273.image.myqcloud.com/image/20180608/1528435435745937.png
             * gift_log_gift_name : 四叶草
             * total_number : 1
             */

            private String gift_log_gift_logo;
            private String gift_log_gift_name;
            private String total_number;

            public String getGift_log_gift_logo() {
                return gift_log_gift_logo;
            }

            public void setGift_log_gift_logo(String gift_log_gift_logo) {
                this.gift_log_gift_logo = gift_log_gift_logo;
            }

            public String getGift_log_gift_name() {
                return gift_log_gift_name;
            }

            public void setGift_log_gift_name(String gift_log_gift_name) {
                this.gift_log_gift_name = gift_log_gift_name;
            }

            public String getTotal_number() {
                return total_number;
            }

            public void setTotal_number(String total_number) {
                this.total_number = total_number;
            }
        }

        public static class ShareBean implements Serializable {
            /**
             * fast_chat_content : 绥化的阿施
             */

            private String title;
            private String content;
            private String image;
            private String url;

            public String getTitle() {
                return title;
            }

            public void setTitle(String title) {
                this.title = title;
            }

            public String getContent() {
                return content;
            }

            public void setContent(String content) {
                this.content = content;
            }

            public String getImage() {
                return image;
            }

            public void setImage(String image) {
                this.image = image;
            }

            public String getUrl() {
                return url;
            }

            public void setUrl(String url) {
                this.url = url;
            }
        }

        public static class UserImageBean implements Serializable {
            public UserImageBean() {
            }

            public UserImageBean(String user_image_url) {
                this.user_image_url = user_image_url;
            }

            /**
             * fast_chat_content : 绥化的阿施
             */

            private String user_image_url;

            public String getUser_image_url() {
                return user_image_url;
            }

            public void setUser_image_url(String user_image_url) {
                this.user_image_url = user_image_url;
            }
        }
    }
}
