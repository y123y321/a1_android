package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.text.TextUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 */

public class HnSkillCommentListModel extends BaseResponseModel {

    /**
     * d : {"list":[{"user_id":"63","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132","user_nickname":"hhhhh","technician_evaluate_create_time":"1581302507","technician_evaluate_score":"4","technician_evaluate_content":"哈哈哈","technician_evaluate_title":"技能过硬,声音甜美","technician_evaluate_images":"","technician_evaluate_anonymous_flg":"N"}]}
     * r : 15.645027160645ms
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
             * user_avatar : http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132
             * user_nickname : hhhhh
             * technician_evaluate_create_time : 1581302507
             * technician_evaluate_score : 4
             * technician_evaluate_content : 哈哈哈
             * technician_evaluate_title : 技能过硬,声音甜美
             * technician_evaluate_images :
             * technician_evaluate_anonymous_flg : N
             */

            private String user_id;
            private String user_avatar;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String technician_evaluate_create_time;
            private String technician_evaluate_score;
            private String technician_evaluate_content;
            private String technician_evaluate_title;
            private String technician_evaluate_images;
            private String technician_evaluate_anonymous_flg;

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

            public String getTechnician_evaluate_create_time() {
                return technician_evaluate_create_time;
            }

            public void setTechnician_evaluate_create_time(String technician_evaluate_create_time) {
                this.technician_evaluate_create_time = technician_evaluate_create_time;
            }

            public String getTechnician_evaluate_score() {
                return technician_evaluate_score;
            }

            public void setTechnician_evaluate_score(String technician_evaluate_score) {
                this.technician_evaluate_score = technician_evaluate_score;
            }

            public String getTechnician_evaluate_content() {
                return technician_evaluate_content;
            }

            public void setTechnician_evaluate_content(String technician_evaluate_content) {
                this.technician_evaluate_content = technician_evaluate_content;
            }

            public String getTechnician_evaluate_title() {
                return technician_evaluate_title;
            }

            public List<String> getTechnicianTip() {
                if(TextUtils.isEmpty(getTechnician_evaluate_title()))return null;
                String[] split = getTechnician_evaluate_title().split(",");
                if (split == null || split.length < 1) {
                    split = null;
                    return null;
                }
                return Arrays.asList(split);
            }

            public void setTechnician_evaluate_title(String technician_evaluate_title) {
                this.technician_evaluate_title = technician_evaluate_title;
            }

            public String getTechnician_evaluate_images() {
                return technician_evaluate_images;
            }

            public void setTechnician_evaluate_images(String technician_evaluate_images) {
                this.technician_evaluate_images = technician_evaluate_images;
            }

            public String getTechnician_evaluate_anonymous_flg() {
                return technician_evaluate_anonymous_flg;
            }

            public void setTechnician_evaluate_anonymous_flg(String technician_evaluate_anonymous_flg) {
                this.technician_evaluate_anonymous_flg = technician_evaluate_anonymous_flg;
            }
        }
    }
}
