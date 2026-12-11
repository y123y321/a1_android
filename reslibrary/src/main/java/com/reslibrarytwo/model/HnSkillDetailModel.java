package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

/**
 */

public class HnSkillDetailModel extends BaseResponseModel{

    /**
     * d : {"user_id":"14","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2019/11/04/1572833364542.png","user_avatar_frame":"72","user_nickname":"啦啦啦啦啊啊啊阿里啦","user_online_flg":"N","user_follow_flg":"N","technician_screenshot":"","skill_name":"游戏","technician_title":"","technician_coin":"0","technician_score":"10.00","technician_voice_intro":"","technician_voice_duration":"0","technician_order_number":"0","evaluate_title_list":[{"technician_evaluate_title_name":"很好","title_number":"2"},{"technician_evaluate_title_name":"请问","title_number":"1"},{"technician_evaluate_title_name":"不好","title_number":"1"}]}
     * r : 20.004034042358ms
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
         * user_id : 14
         * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/2019/11/04/1572833364542.png
         * user_avatar_frame : 72
         * user_nickname : 啦啦啦啦啊啊啊阿里啦
         * user_online_flg : N
         * user_follow_flg : N
         * technician_screenshot :
         * skill_name : 游戏
         * technician_title :
         * technician_coin : 0
         * technician_score : 10.00
         * technician_voice_intro :
         * technician_voice_duration : 0
         * technician_order_number : 0
         * evaluate_title_list : [{"technician_evaluate_title_name":"很好","title_number":"2"},{"technician_evaluate_title_name":"请问","title_number":"1"},{"technician_evaluate_title_name":"不好","title_number":"1"}]
         */

        private String user_id;
        private String user_avatar;
        private String user_city;
        private String user_avatar_frame;
        private String user_nickname;
        private HnColorfulNicknameBean user_colorful_nickname;
        private String user_gender;
        private String user_online_flg;
        private String user_rich_level;
        private String user_charm_level;
        private String user_nobility_source;
        private String user_follow_flg;
        private String technician_screenshot;
        private String skill_name;
        private String technician_title;
        private String technician_coin;
        private String technician_score;
        private String technician_voice_intro;
        private String technician_voice_duration;
        private String technician_intro;
        private String technician_order_number;
        private String evaluate_count;
        private String skill_single_unit;
        private long say_hi_stay_duration;
        private List<EvaluateTitleListBean> evaluate_title_list;
        private String praise;
        private String user_birth;

        public String getUser_birth() {
            return user_birth;
        }

        public void setUser_birth(String user_birth) {
            this.user_birth = user_birth;
        }

        public String getPraise() {
            return praise;
        }

        public void setPraise(String praise) {
            this.praise = praise;
        }

        public long getSay_hi_stay_duration() {
            return say_hi_stay_duration;
        }

        public void setSay_hi_stay_duration(long say_hi_stay_duration) {
            this.say_hi_stay_duration = say_hi_stay_duration;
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

        public String getSkill_single_unit() {
            return skill_single_unit;
        }

        public void setSkill_single_unit(String skill_single_unit) {
            this.skill_single_unit = skill_single_unit;
        }

        public String getEvaluate_count() {
            return evaluate_count;
        }

        public void setEvaluate_count(String evaluate_count) {
            this.evaluate_count = evaluate_count;
        }

        public String getUser_city() {
            return user_city;
        }

        public void setUser_city(String user_city) {
            this.user_city = user_city;
        }

        public String getTechnician_intro() {
            return technician_intro;
        }

        public void setTechnician_intro(String technician_intro) {
            this.technician_intro = technician_intro;
        }

        public String getUser_gender() {
            return user_gender;
        }

        public void setUser_gender(String user_gender) {
            this.user_gender = user_gender;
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

        public String getUser_avatar_frame() {
            return user_avatar_frame;
        }

        public void setUser_avatar_frame(String user_avatar_frame) {
            this.user_avatar_frame = user_avatar_frame;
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

        public String getUser_online_flg() {
            return user_online_flg;
        }

        public void setUser_online_flg(String user_online_flg) {
            this.user_online_flg = user_online_flg;
        }

        public String getUser_follow_flg() {
            return user_follow_flg;
        }

        public void setUser_follow_flg(String user_follow_flg) {
            this.user_follow_flg = user_follow_flg;
        }

        public String getTechnician_screenshot() {
            return technician_screenshot;
        }

        public void setTechnician_screenshot(String technician_screenshot) {
            this.technician_screenshot = technician_screenshot;
        }

        public String getSkill_name() {
            return skill_name;
        }

        public void setSkill_name(String skill_name) {
            this.skill_name = skill_name;
        }

        public String getTechnician_title() {
            return technician_title;
        }

        public void setTechnician_title(String technician_title) {
            this.technician_title = technician_title;
        }

        public String getTechnician_coin() {
            return technician_coin;
        }

        public void setTechnician_coin(String technician_coin) {
            this.technician_coin = technician_coin;
        }

        public String getTechnician_score() {
            return technician_score;
        }

        public void setTechnician_score(String technician_score) {
            this.technician_score = technician_score;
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

        public String getTechnician_order_number() {
            return technician_order_number;
        }

        public void setTechnician_order_number(String technician_order_number) {
            this.technician_order_number = technician_order_number;
        }

        public List<EvaluateTitleListBean> getEvaluate_title_list() {
            return evaluate_title_list;
        }

        public void setEvaluate_title_list(List<EvaluateTitleListBean> evaluate_title_list) {
            this.evaluate_title_list = evaluate_title_list;
        }

        public static class EvaluateTitleListBean {
            public EvaluateTitleListBean() {
            }
            public EvaluateTitleListBean(String technician_evaluate_title_name, String title_number) {
                this.technician_evaluate_title_name = technician_evaluate_title_name;
                this.title_number = title_number;
            }

            /**
             * technician_evaluate_title_name : 很好
             * title_number : 2
             */

            private String technician_evaluate_title_name;
            private String title_number;

            public String getTechnician_evaluate_title_name() {
                return technician_evaluate_title_name;
            }

            public void setTechnician_evaluate_title_name(String technician_evaluate_title_name) {
                this.technician_evaluate_title_name = technician_evaluate_title_name;
            }

            public String getTitle_number() {
                return title_number;
            }

            public void setTitle_number(String title_number) {
                this.title_number = title_number;
            }
        }
    }
}
