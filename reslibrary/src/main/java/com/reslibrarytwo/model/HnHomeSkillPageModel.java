package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

public class HnHomeSkillPageModel extends BaseResponseModel {

    /**
     * d : {"list":[{"user_id":"26","accompany_type":"连麦","skill_unit":"1小时","skill_coin":"1","technician_id":"123","user_nickname":"什么26卡拉什么","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/01/15/1610678225252.png","user_gender":"male","user_birth":"1996-01-1","user_sound_type":"萝莉音","user_online_flg":"Y"},{"user_id":"429","accompany_type":"连麦","skill_unit":"1小时","skill_coin":"1","technician_id":"46","user_nickname":"别偷我头像111","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","user_gender":"male","user_birth":"2002-01-1","user_sound_type":"","user_online_flg":"Y"}],"type":"new_market_user"}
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
         * list : [{"user_id":"26","accompany_type":"连麦","skill_unit":"1小时","skill_coin":"1","technician_id":"123","user_nickname":"什么26卡拉什么","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/01/15/1610678225252.png","user_gender":"male","user_birth":"1996-01-1","user_sound_type":"萝莉音","user_online_flg":"Y"},{"user_id":"429","accompany_type":"连麦","skill_unit":"1小时","skill_coin":"1","technician_id":"46","user_nickname":"别偷我头像111","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","user_gender":"male","user_birth":"2002-01-1","user_sound_type":"","user_online_flg":"Y"}]
         * type : new_market_user
         */

        private String type;
        private List<ListBean> list;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * user_id : 26
             * accompany_type : 连麦
             * skill_unit : 1小时
             * skill_coin : 1
             * technician_id : 123
             * user_nickname : 什么26卡拉什么
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/2021/01/15/1610678225252.png
             * user_gender : male
             * user_birth : 1996-01-1
             * user_sound_type : 萝莉音
             * user_online_flg : Y
             */

            private String user_id;
            private String accompany_type;
            private String skill_unit;
            private String skill_coin;
            private String technician_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_gender;
            private String user_birth;
            private String user_sound_type;
            private String user_online_flg;
            private String skill_name;

            public String getSkill_name() {
                return skill_name;
            }

            public void setSkill_name(String skill_name) {
                this.skill_name = skill_name;
            }

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getAccompany_type() {
                return accompany_type;
            }

            public void setAccompany_type(String accompany_type) {
                this.accompany_type = accompany_type;
            }

            public String getSkill_unit() {
                return skill_unit;
            }

            public void setSkill_unit(String skill_unit) {
                this.skill_unit = skill_unit;
            }

            public String getSkill_coin() {
                return skill_coin;
            }

            public void setSkill_coin(String skill_coin) {
                this.skill_coin = skill_coin;
            }

            public String getTechnician_id() {
                return technician_id;
            }

            public void setTechnician_id(String technician_id) {
                this.technician_id = technician_id;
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

            public String getUser_birth() {
                return user_birth;
            }

            public void setUser_birth(String user_birth) {
                this.user_birth = user_birth;
            }

            public String getUser_sound_type() {
                return user_sound_type;
            }

            public void setUser_sound_type(String user_sound_type) {
                this.user_sound_type = user_sound_type;
            }

            public String getUser_online_flg() {
                return user_online_flg;
            }

            public void setUser_online_flg(String user_online_flg) {
                this.user_online_flg = user_online_flg;
            }
        }
    }
}
