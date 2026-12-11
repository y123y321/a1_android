package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import com.reslibrarytwo.bean.HnUserBubbleBean;

import java.util.List;

/**
 */

public class HnHomeVoiceRecommendModel extends BaseResponseModel {

    /**
     * d : {"list":[{"short_posts_id":"63","user_id":"63","user_nickname":"hhhhh","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132","user_birth":"1997-05-15","user_city":"","user_profession":"","user_constellation":"","short_posts_word":"想认识一下你#处CP#","short_posts_voice_url":"https://tiantong-1259630769.image.myqcloud.com/voice/2019/08/05/czh_voice_586671345.amr","short_posts_media_duration":"5"}]}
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
             * short_posts_id : 63
             * user_id : 63
             * user_nickname : hhhhh
             * user_avatar : http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132
             * user_birth : 1997-05-15
             * user_city :
             * user_profession :
             * user_constellation :
             * short_posts_word : 想认识一下你#处CP#
             * short_posts_voice_url : https://tiantong-1259630769.image.myqcloud.com/voice/2019/08/05/czh_voice_586671345.amr
             * short_posts_media_duration : 5
             */

            private String short_posts_id;
            private String user_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_birth;
            private String user_city;
            private String user_gender;
            private String user_profession;
            private String user_constellation;
            private String short_posts_word;
            private String short_posts_voice_url;
            private String short_posts_media_duration;
            private String user_online_flg;

            private String user_enter_room_id;
            private String user_frame_source;
            private HnUserBubbleBean user_bubble_info;

            public String getUser_enter_room_id() {
                return user_enter_room_id;
            }

            public void setUser_enter_room_id(String user_enter_room_id) {
                this.user_enter_room_id = user_enter_room_id;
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

            public String getUser_online_flg() {
                return user_online_flg;
            }

            public void setUser_online_flg(String user_online_flg) {
                this.user_online_flg = user_online_flg;
            }

            public String getUser_gender() {
                return user_gender;
            }

            public void setUser_gender(String user_gender) {
                this.user_gender = user_gender;
            }

            public String getShort_posts_id() {
                return short_posts_id;
            }

            public void setShort_posts_id(String short_posts_id) {
                this.short_posts_id = short_posts_id;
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

            public String getUser_birth() {
                return user_birth;
            }

            public void setUser_birth(String user_birth) {
                this.user_birth = user_birth;
            }

            public String getUser_city() {
                return user_city;
            }

            public void setUser_city(String user_city) {
                this.user_city = user_city;
            }

            public String getUser_profession() {
                return user_profession;
            }

            public void setUser_profession(String user_profession) {
                this.user_profession = user_profession;
            }

            public String getUser_constellation() {
                return user_constellation;
            }

            public void setUser_constellation(String user_constellation) {
                this.user_constellation = user_constellation;
            }

            public String getShort_posts_word() {
                return short_posts_word;
            }

            public void setShort_posts_word(String short_posts_word) {
                this.short_posts_word = short_posts_word;
            }

            public String getShort_posts_voice_url() {
                return short_posts_voice_url;
            }

            public void setShort_posts_voice_url(String short_posts_voice_url) {
                this.short_posts_voice_url = short_posts_voice_url;
            }

            public String getShort_posts_media_duration() {
                return short_posts_media_duration;
            }

            public void setShort_posts_media_duration(String short_posts_media_duration) {
                this.short_posts_media_duration = short_posts_media_duration;
            }
        }
    }
}
