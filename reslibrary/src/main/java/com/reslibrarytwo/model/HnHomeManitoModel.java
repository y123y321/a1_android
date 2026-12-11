package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

public class HnHomeManitoModel extends BaseResponseModel {


    /**
     * d : {"list":[{"user_id":"14","user_nickname":"啦啦啦啦啊啊啊阿里啦","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2020/03/24/1585041703463.png","user_gender":"female","user_enter_room_id":"0","user_enter_room_show_flg":"Y","technician_skill_id":"4","technician_voice_intro":"http://tiantong-1259630769.cos.ap-guangzhou.myqcloud.com/voice/2020/03/09/1583722480156.amr","technician_voice_duration":"7","technician_intro":"123123","technician_id":"3","skill_name":"唱歌"}]}
     * r : 18.651008605957ms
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
        private String technician_recommend_room_id;

        public String getTechnician_recommend_room_id() {
            return technician_recommend_room_id;
        }

        public void setTechnician_recommend_room_id(String technician_recommend_room_id) {
            this.technician_recommend_room_id = technician_recommend_room_id;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * user_id : 14
             * user_nickname : 啦啦啦啦啊啊啊阿里啦
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/2020/03/24/1585041703463.png
             * user_gender : female
             * user_enter_room_id : 0
             * user_enter_room_show_flg : Y
             * technician_skill_id : 4
             * technician_voice_intro : http://tiantong-1259630769.cos.ap-guangzhou.myqcloud.com/voice/2020/03/09/1583722480156.amr
             * technician_voice_duration : 7
             * technician_intro : 123123
             * technician_id : 3
             * skill_name : 唱歌
             */

            private String user_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_gender;
            private String user_enter_room_id;
            private String user_enter_room_show_flg;
            private String technician_skill_id;
            private String technician_voice_intro;
            private String technician_voice_duration;
            private String technician_intro;
            private String technician_id;
            private String technician_coin;
            private String technician_cover;
            private String skill_name;
            private String skill_single_unit="";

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

            public String getTechnician_coin() {
                return technician_coin;
            }

            public void setTechnician_coin(String technician_coin) {
                this.technician_coin = technician_coin;
            }

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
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

            public String getTechnician_skill_id() {
                return technician_skill_id;
            }

            public void setTechnician_skill_id(String technician_skill_id) {
                this.technician_skill_id = technician_skill_id;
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

            public String getTechnician_intro() {
                return technician_intro;
            }

            public void setTechnician_intro(String technician_intro) {
                this.technician_intro = technician_intro;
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
        }
    }
}
