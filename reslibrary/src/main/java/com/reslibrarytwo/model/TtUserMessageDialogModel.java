package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;


import com.reslibrarytwo.bean.HnUserBubbleBean;

import java.io.Serializable;
import java.util.List;

/**
 * 房间用户弹窗信息
 */

public class TtUserMessageDialogModel extends BaseResponseModel {


    /**
     * d : {"owner_house_flg":"Y","owner_admin_flg":"N","user_id":"11","user_number":"66692068","user_nickname":"咸阳的阿阚","user_avatar":"","user_avatar_frame":"0","user_birth":"","user_gender":"unset","user_rich_level":"1","user_charm_level":"1","user_follow_flg":"N","room_admin_flg":"N","room_black_flg":"N","room_seat_flg":"N","room_seat_voice_flg":"N"}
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
         * owner_house_flg : Y
         * owner_admin_flg : N
         * user_id : 11
         * user_number : 66692068
         * user_nickname : 咸阳的阿阚
         * user_avatar :
         * user_avatar_frame : 0
         * user_birth :
         * user_gender : unset
         * user_rich_level : 1
         * user_charm_level : 1
         * user_follow_flg : N
         * room_admin_flg : N
         * room_black_flg : N
         * room_seat_flg : N
         * room_seat_voice_flg : N
         */

        private String owner_role_flg;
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
        private String user_nobility_source;
        private String user_title_source;
        private String user_follow_flg;
        private String user_role_flg;
        private String room_black_flg;
        private String room_seat_flg;
        private String room_chat_forbidden_flg;
        private String room_seat_number;
        private String room_seat_voice_flg;
        private String room_category;
        private String room_host_user_id;
        private String owner_host_flg;
        private int room_seat_count_down_duration;
        private String room_heart_stat_open_flg;

        private String user_show_new = "N";

        private String user_frame_source;
        private String user_avatar_frame_svga;
        private List<UserTechnicianBean> user_technician;
        private String user_agent_category;
        private String profile_svga;
        private String is_last_month_super_user;


        private int user_stars;//用户星星数量
        //private String organization_id;//公会ID
        private String organization_name;//公会名称
        private String organization_level_icon;//公会等级图标

        public String getUser_avatar_frame_svga() {
            return user_avatar_frame_svga;
        }

        public void setUser_avatar_frame_svga(String user_avatar_frame_svga) {
            this.user_avatar_frame_svga = user_avatar_frame_svga;
        }

        public String getOrganization_name() {
            return organization_name;
        }

        public void setOrganization_name(String organization_name) {
            this.organization_name = organization_name;
        }

        public String getOrganization_level_icon() {
            return organization_level_icon;
        }

        public void setOrganization_level_icon(String organization_level_icon) {
            this.organization_level_icon = organization_level_icon;
        }

        public int getUser_stars() {
            return user_stars;
        }

        public void setUser_stars(int user_stars) {
            this.user_stars = user_stars;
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

        public String getUser_title_source() {
            return user_title_source;
        }

        public void setUser_title_source(String user_title_source) {
            this.user_title_source = user_title_source;
        }

        public List<UserTechnicianBean> getUser_technician() {
            return user_technician;
        }

        public void setUser_technician(List<UserTechnicianBean> user_technician) {
            this.user_technician = user_technician;
        }

        public String getUser_nobility_source() {
            return user_nobility_source;
        }

        public void setUser_nobility_source(String user_nobility_source) {
            this.user_nobility_source = user_nobility_source;
        }

        public String getRoom_category() {
            return room_category;
        }

        public void setRoom_category(String room_category) {
            this.room_category = room_category;
        }

        public String getRoom_host_user_id() {
            return room_host_user_id;
        }

        public void setRoom_host_user_id(String room_host_user_id) {
            this.room_host_user_id = room_host_user_id;
        }

        public String getUser_frame_source() {
            return user_frame_source;
        }

        public void setUser_frame_source(String user_frame_source) {
            this.user_frame_source = user_frame_source;
        }

        public HnUserBubbleBean getUser_bubble_info() {
            return user_bubble_info;
        }

        public void setUser_bubble_info(HnUserBubbleBean user_bubble_info) {
            this.user_bubble_info = user_bubble_info;
        }

        private HnUserBubbleBean user_bubble_info;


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

        public String getRoom_heart_stat_open_flg() {
            return room_heart_stat_open_flg;
        }

        public void setRoom_heart_stat_open_flg(String room_heart_stat_open_flg) {
            this.room_heart_stat_open_flg = room_heart_stat_open_flg;
        }

        public int getRoom_seat_count_down_duration() {
            return room_seat_count_down_duration;
        }

        public void setRoom_seat_count_down_duration(int room_seat_count_down_duration) {
            this.room_seat_count_down_duration = room_seat_count_down_duration;
        }

        public String getOwner_host_flg() {
            return owner_host_flg;
        }

        public void setOwner_host_flg(String owner_host_flg) {
            this.owner_host_flg = owner_host_flg;
        }

        public String getOwner_role_flg() {
            return owner_role_flg;
        }

        public void setOwner_role_flg(String owner_role_flg) {
            this.owner_role_flg = owner_role_flg;
        }

        public String getUser_role_flg() {
            return user_role_flg;
        }

        public void setUser_role_flg(String user_role_flg) {
            this.user_role_flg = user_role_flg;
        }

        public String getRoom_seat_number() {
            return room_seat_number;
        }

        public void setRoom_seat_number(String room_seat_number) {
            this.room_seat_number = room_seat_number;
        }

        public String getRoom_chat_forbidden_flg() {
            return room_chat_forbidden_flg;
        }

        public void setRoom_chat_forbidden_flg(String room_chat_forbidden_flg) {
            this.room_chat_forbidden_flg = room_chat_forbidden_flg;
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

        public String getUser_follow_flg() {
            return user_follow_flg;
        }

        public void setUser_follow_flg(String user_follow_flg) {
            this.user_follow_flg = user_follow_flg;
        }


        public String getRoom_black_flg() {
            return room_black_flg;
        }

        public void setRoom_black_flg(String room_black_flg) {
            this.room_black_flg = room_black_flg;
        }

        public String getRoom_seat_flg() {
            return room_seat_flg;
        }

        public void setRoom_seat_flg(String room_seat_flg) {
            this.room_seat_flg = room_seat_flg;
        }

        public String getRoom_seat_voice_flg() {
            return room_seat_voice_flg;
        }

        public void setRoom_seat_voice_flg(String room_seat_voice_flg) {
            this.room_seat_voice_flg = room_seat_voice_flg;
        }


        public static class UserTechnicianBean implements Serializable {
            private String technician_id;
            private String skill_name;
            private String skill_single_unit;
            private String technician_cover;
            private String technician_voice_intro;
            private String technician_voice_duration;
            private String technician_coin;
            private String technician_title;
            private String technician_intro;
            private String skill_id;
            private String current_order_demand_flg;
            private String technician_screenshot;

            public String getTechnician_screenshot() {
                return technician_screenshot;
            }

            public void setTechnician_screenshot(String technician_screenshot) {
                this.technician_screenshot = technician_screenshot;
            }

            public String getCurrent_order_demand_flg() {
                return current_order_demand_flg;
            }

            public void setCurrent_order_demand_flg(String current_order_demand_flg) {
                this.current_order_demand_flg = current_order_demand_flg;
            }

            public String getTechnician_id() {
                return technician_id;
            }

            public void setTechnician_id(String technician_id) {
                this.technician_id = technician_id;
            }

            public String getSkill_name() {
                return skill_name;
            }

            public void setSkill_name(String skill_name) {
                this.skill_name = skill_name;
            }

            public String getSkill_single_unit() {
                return skill_single_unit;
            }

            public void setSkill_single_unit(String skill_single_unit) {
                this.skill_single_unit = skill_single_unit;
            }

            public String getTechnician_cover() {
                return technician_cover;
            }

            public void setTechnician_cover(String technician_cover) {
                this.technician_cover = technician_cover;
            }

            public String getTechnician_voice_intro() {
                return technician_voice_intro;
            }

            public void setTechnician_voice_intro(String technician_voice_intro) {
                this.technician_voice_intro = technician_voice_intro;
            }

            public String getTechnician_voice_duration() {
                return technician_voice_duration;
            }

            public void setTechnician_voice_duration(String technician_voice_duration) {
                this.technician_voice_duration = technician_voice_duration;
            }

            public String getTechnician_coin() {
                return technician_coin;
            }

            public void setTechnician_coin(String technician_coin) {
                this.technician_coin = technician_coin;
            }

            public String getTechnician_title() {
                return technician_title;
            }

            public void setTechnician_title(String technician_title) {
                this.technician_title = technician_title;
            }

            public String getTechnician_intro() {
                return technician_intro;
            }

            public void setTechnician_intro(String technician_intro) {
                this.technician_intro = technician_intro;
            }

            public String getSkill_id() {
                return skill_id;
            }

            public void setSkill_id(String skill_id) {
                this.skill_id = skill_id;
            }
        }
    }
}
