package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.text.TextUtils;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 */

public class HnSkillUserListModel extends BaseResponseModel {

    /**
     * d : {"list":[{"technician_id":"1","user_id":"14","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2019/11/04/1572833364542.png","user_nickname":"啦啦啦啦啊啊啊阿里啦","skill_name":"游戏","technician_voice_intro":"","technician_voice_duration":"0","technician_coin":"0"}]}
     * r : 16.133069992065ms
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
        private SkillInfoBean skill_info;
        private String next_page;

        public String getNext_page() {
            return next_page;
        }

        public void setNext_page(String next_page) {
            this.next_page = next_page;
        }

        public SkillInfoBean getSkill_info() {
            return skill_info;
        }

        public void setSkill_info(SkillInfoBean skill_info) {
            this.skill_info = skill_info;
        }

        public List<ListBean> getList() {
            if (list == null) {
                list = new ArrayList<>();
            }
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean implements Serializable {
            /**
             * technician_id : 1
             * user_id : 14
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/2019/11/04/1572833364542.png
             * user_nickname : 啦啦啦啦啊啊啊阿里啦
             * skill_name : 游戏
             * technician_voice_intro :
             * technician_voice_duration : 0
             * technician_coin : 0
             */

            private String technician_id;
            private String room_hot_reward_number;
            private String user_id;
            private String user_avatar;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_gender;
            private String skill_name;
            private String skill_icon;
            private String technician_voice_intro;
            private String technician_voice_duration;
            private String technician_coin;
            private String min_price;
            private String technician_title;
            private String technician_score;
            private String technician_cover;
            private String skill_icon_v3;
            private String technician_intro;
            private String user_image;
            private String technician_order_number;
            private String skill_single_unit;
            private String room_category;
            private String user_birth;
            private String show_flg;//technician room live
            private String technician_level;
            private String room_id;
            private String room_name;
            private String room_cover;
            private String user_intro;
            private String user_online_flg;
            private String technician_skill_tags ;//技能标签
            private String light_show_name ;//技能标签
            private String technician_user_five_response;//陪陪5分钟响应开关状态
            private String praise  ;//好平率
            private String skill_detail_img  ;//好平率
            private String user_sound_type  ;//音色
            private List<String> mTagData;
            private String skill_text_color  ;
            private String skill_detail_bg_color  ;
            private String user_enter_room_id  ;
            private String user_enter_room_show_flg  ;
            public boolean userInRoom() {
                return "Y".equals(user_enter_room_show_flg)
                        &&!TextUtils.isEmpty(user_enter_room_id)
                        &&!"0".equals(user_enter_room_id);
            }
            public String getUser_enter_room_id() {
                return user_enter_room_id;
            }

            public void setUser_enter_room_id(String user_enter_room_id) {
                this.user_enter_room_id = user_enter_room_id;
            }

            public String getUser_enter_room_show_flg() {
                return user_enter_room_show_flg;
            }

            public void setUser_enter_room_show_flg(String user_enter_room_show_flg) {
                this.user_enter_room_show_flg = user_enter_room_show_flg;
            }

            public String getSkill_text_color() {
                return skill_text_color;
            }

            public void setSkill_text_color(String skill_text_color) {
                this.skill_text_color = skill_text_color;
            }

            public String getSkill_detail_bg_color() {
                return skill_detail_bg_color;
            }

            public void setSkill_detail_bg_color(String skill_detail_bg_color) {
                this.skill_detail_bg_color = skill_detail_bg_color;
            }

            public String getUser_sound_type() {
                return user_sound_type;
            }

            public void setUser_sound_type(String user_sound_type) {
                this.user_sound_type = user_sound_type;
            }

            public String getMin_price() {
                return min_price;
            }

            public void setMin_price(String min_price) {
                this.min_price = min_price;
            }

            public String getSkill_detail_img() {
                return skill_detail_img;
            }

            public void setSkill_detail_img(String skill_detail_img) {
                this.skill_detail_img = skill_detail_img;
            }

            public String getUser_intro() {
                if (TextUtils.isEmpty(user_intro)){
                    return "这个人很懒，什么都没有留下~";
                }
                return user_intro;
            }

            public String getSkill_icon_v3() {
                return skill_icon_v3;
            }

            public void setSkill_icon_v3(String skill_icon_v3) {
                this.skill_icon_v3 = skill_icon_v3;
            }

            public String getRoom_id() {
                return room_id;
            }

            public void setRoom_id(String room_id) {
                this.room_id = room_id;
            }

            public void setUser_intro(String user_intro) {
                this.user_intro = user_intro;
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

            public String getLight_show_name() {
                return light_show_name;
            }

            public void setLight_show_name(String light_show_name) {
                this.light_show_name = light_show_name;
            }

            public String getTechnician_level() {
                return technician_level;
            }

            public void setTechnician_level(String technician_level) {
                this.technician_level = technician_level;
            }

            public String getShow_flg() {
                return show_flg;
            }

            public void setShow_flg(String show_flg) {
                this.show_flg = show_flg;
            }

            public List<String> getTagData(){
                if(mTagData == null){
                    mTagData=new ArrayList<>();
                }
                if(mTagData.size()>0) {
                    return mTagData;
                }
                if (TextUtils.isEmpty(show_flg)){
                    return mTagData;
                }
                switch (show_flg){
                    case "technician":
                        if(TextUtils.isEmpty(technician_skill_tags)){
                            return mTagData;
                        }else {
                            mTagData.clear();
                            mTagData.addAll(Arrays.asList(technician_skill_tags.split(",")));
                            return mTagData;
                        }
                    case "live":
                    case "room":
                        if(TextUtils.isEmpty(light_show_name)){
                            return mTagData;
                        }else {
                            mTagData.clear();
                            mTagData.addAll(Arrays.asList(light_show_name.split(",")));
                            return mTagData;
                        }
                    default:
                        return mTagData;
                }
            }

            public String getRoom_hot_reward_number() {
                return room_hot_reward_number;
            }

            public void setRoom_hot_reward_number(String room_hot_reward_number) {
                this.room_hot_reward_number = room_hot_reward_number;
            }

            public String getPraise() {
                return praise;
            }

            public void setPraise(String praise) {
                this.praise = praise;
            }

            public String getTechnician_skill_tags() {
                return technician_skill_tags;
            }

            public void setTechnician_skill_tags(String technician_skill_tags) {
                this.technician_skill_tags = technician_skill_tags;
            }

            public String getTechnician_five_response() {
                return technician_user_five_response;
            }

            public void setTechnician_five_response(String technician_user_five_response) {
                this.technician_user_five_response = technician_user_five_response;
            }

            public String getTechnician_intro() {
                if (TextUtils.isEmpty(technician_intro)){
                    return "这个人很懒，什么都没有留下~";
                }
                return technician_intro;
            }

            public void setTechnician_intro(String technician_intro) {
                this.technician_intro = technician_intro;
            }

            public String getUser_online_flg() {
                return user_online_flg;
            }

            public void setUser_online_flg(String user_online_flg) {
                this.user_online_flg = user_online_flg;
            }

            public String getUser_image() {
                return user_image;
            }

            public void setUser_image(String user_image) {
                this.user_image = user_image;
            }

            public String getUser_birth() {
                return user_birth;
            }

            public void setUser_birth(String user_birth) {
                this.user_birth = user_birth;
            }

            public String getRoom_category() {
                return room_category;
            }

            public void setRoom_category(String room_category) {
                this.room_category = room_category;
            }

            public String getTechnician_cover() {
                return technician_cover;
            }

            public void setTechnician_cover(String technician_cover) {
                this.technician_cover = technician_cover;
            }

            public String getSkill_single_unit() {
                return skill_single_unit;
            }

            public void setSkill_single_unit(String skill_single_unit) {
                this.skill_single_unit = skill_single_unit;
            }

            public String getUser_gender() {
                return user_gender;
            }

            public void setUser_gender(String user_gender) {
                this.user_gender = user_gender;
            }

            public String getSkill_icon() {
                return skill_icon;
            }

            public void setSkill_icon(String skill_icon) {
                this.skill_icon = skill_icon;
            }

            public String getTechnician_title() {
                return technician_title;
            }

            public void setTechnician_title(String technician_title) {
                this.technician_title = technician_title;
            }

            public String getTechnician_score() {
                return technician_score;
            }

            public void setTechnician_score(String technician_score) {
                this.technician_score = technician_score;
            }

            public String getTechnician_order_number() {
                return technician_order_number;
            }

            public void setTechnician_order_number(String technician_order_number) {
                this.technician_order_number = technician_order_number;
            }

            public String getTechnician_id() {
                return technician_id;
            }

            public void setTechnician_id(String technician_id) {
                this.technician_id = technician_id;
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

            public String getSkill_name() {
                return skill_name;
            }

            public void setSkill_name(String skill_name) {
                this.skill_name = skill_name;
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
        }
        public static class SkillInfoBean{
            private String skill_name;
            private String skill_text_detail;
            private String skill_text_color;
            private String skill_detail_bg_color;
            private String skill_detail_img;

            public String getSkill_name() {
                return skill_name;
            }

            public void setSkill_name(String skill_name) {
                this.skill_name = skill_name;
            }

            public String getSkill_text_detail() {
                return skill_text_detail;
            }

            public void setSkill_text_detail(String skill_text_detail) {
                this.skill_text_detail = skill_text_detail;
            }

            public String getSkill_text_color() {
                return skill_text_color;
            }

            public void setSkill_text_color(String skill_text_color) {
                this.skill_text_color = skill_text_color;
            }

            public String getSkill_detail_bg_color() {
                return skill_detail_bg_color;
            }

            public void setSkill_detail_bg_color(String skill_detail_bg_color) {
                this.skill_detail_bg_color = skill_detail_bg_color;
            }

            public String getSkill_detail_img() {
                return skill_detail_img;
            }

            public void setSkill_detail_img(String skill_detail_img) {
                this.skill_detail_img = skill_detail_img;
            }
        }
    }
}
