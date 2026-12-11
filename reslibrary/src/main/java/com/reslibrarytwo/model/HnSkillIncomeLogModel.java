package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

public class HnSkillIncomeLogModel extends BaseResponseModel {


    /**
     * d : {"list":[{"user_id":"63","user_number":"111111","user_nickname":"hhhhh","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132","skill_name":"王者荣耀","order_single_coin":"20","finish_count":"2","order_get_dot":"2.0000","order_finish_time":"1585797952"}]}
     * r : 16.878128051758ms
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

        public static class ListBean {
            /**
             * user_id : 63
             * user_number : 111111
             * user_nickname : hhhhh
             * user_avatar : http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132
             * skill_name : 王者荣耀
             * order_single_coin : 20
             * finish_count : 2
             * order_get_dot : 2.0000
             * order_finish_time : 1585797952
             */

            private String user_id;
            private String user_number;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String skill_name;
            private String order_single_coin;
            private String finish_count;
            private String order_get_dot;
            private String order_finish_time;
            private String skill_single_unit;
            private String subtitle;
            private String order_accompany_type;
            private String order_skill_unit;

            public String getOrder_skill_unit() {
                return order_skill_unit;
            }

            public void setOrder_skill_unit(String order_skill_unit) {
                this.order_skill_unit = order_skill_unit;
            }

            public String getOrder_accompany_type() {
                return order_accompany_type;
            }

            public void setOrder_accompany_type(String order_accompany_type) {
                this.order_accompany_type = order_accompany_type;
            }



            public String getSubtitle() {
                return subtitle;
            }

            public void setSubtitle(String subtitle) {
                this.subtitle = subtitle;
            }

            public String getSkill_single_unit() {
                return skill_single_unit;
            }

            public void setSkill_single_unit(String skill_single_unit) {
                this.skill_single_unit = skill_single_unit;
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

            public String getSkill_name() {
                return skill_name;
            }

            public void setSkill_name(String skill_name) {
                this.skill_name = skill_name;
            }

            public String getOrder_single_coin() {
                return order_single_coin;
            }

            public void setOrder_single_coin(String order_single_coin) {
                this.order_single_coin = order_single_coin;
            }

            public String getFinish_count() {
                return finish_count;
            }

            public void setFinish_count(String finish_count) {
                this.finish_count = finish_count;
            }

            public String getOrder_get_dot() {
                return order_get_dot;
            }

            public void setOrder_get_dot(String order_get_dot) {
                this.order_get_dot = order_get_dot;
            }

            public String getOrder_finish_time() {
                return order_finish_time;
            }

            public void setOrder_finish_time(String order_finish_time) {
                this.order_finish_time = order_finish_time;
            }
        }
    }
}
