package com.yuyin.live.live.bean;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.ArrayList;
import java.util.List;

public class HnLiveRoomSetModel extends BaseResponseModel {


    /**
     * d : {"owner_role_flg":"owner","room_id":"","room_number":"","room_name":"63的房间","room_cover":"http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132","room_background":1,"room_auth_flg":"N","room_live_model":"auth","room_heart_stat_open_flg":"","room_open_flg":"Y","room_category":"live","room_cover_check_status":"Y","room_cover_check_image":"","live_category":[{"category_id":"1","category_name":"聊天","category_title_list":["尬聊","谆谆教诲","土嗨"]},{"category_id":"2","category_name":"音乐","category_title_list":["尬聊","谆谆教诲","土嗨"]},{"category_id":"3","category_name":"情感","category_title_list":["尬聊","谆谆教诲","土嗨"]}]}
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
         * owner_role_flg : owner
         * room_id :
         * room_number :
         * room_name : 63的房间
         * room_cover : http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132
         * room_background : 1
         * room_auth_flg : N
         * room_live_model : auth
         * room_heart_stat_open_flg :
         * room_open_flg : Y
         * room_category : live
         * room_cover_check_status : Y
         * room_cover_check_image :
         * live_category : [{"category_id":"1","category_name":"聊天","category_title_list":["尬聊","谆谆教诲","土嗨"]},{"category_id":"2","category_name":"音乐","category_title_list":["尬聊","谆谆教诲","土嗨"]},{"category_id":"3","category_name":"情感","category_title_list":["尬聊","谆谆教诲","土嗨"]}]
         */

        private String owner_role_flg;
        private String room_id;
        private String room_number;
        private String room_name;
        private String room_cover;
        private int room_background;
        private String room_auth_flg;
        private String room_live_model;
        private String room_heart_stat_open_flg;
        private String room_open_flg;
        private String room_category;
        private String room_cover_check_status;
        private String room_cover_check_image;
        private List<LiveCategoryBean> live_category;
        private List<RoomBackgroundListBean> room_background_list;

        private String room_notice_word;//房间公告

        public List<RoomBackgroundListBean> getRoom_background_list() {
            if (room_background_list == null){
                room_background_list = new ArrayList<>();
            }
            return room_background_list;
        }

        public void setRoom_background_list(List<RoomBackgroundListBean> room_background_list) {
            this.room_background_list = room_background_list;
        }

        public String getRoom_notice_word() {
            return room_notice_word;
        }

        public void setRoom_notice_word(String room_notice_word) {
            this.room_notice_word = room_notice_word;
        }

        public String getOwner_role_flg() {
            return owner_role_flg;
        }

        public void setOwner_role_flg(String owner_role_flg) {
            this.owner_role_flg = owner_role_flg;
        }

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

        public int getRoom_background() {
            return room_background;
        }

        public void setRoom_background(int room_background) {
            this.room_background = room_background;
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

        public String getRoom_heart_stat_open_flg() {
            return room_heart_stat_open_flg;
        }

        public void setRoom_heart_stat_open_flg(String room_heart_stat_open_flg) {
            this.room_heart_stat_open_flg = room_heart_stat_open_flg;
        }

        public String getRoom_open_flg() {
            return room_open_flg;
        }

        public void setRoom_open_flg(String room_open_flg) {
            this.room_open_flg = room_open_flg;
        }

        public String getRoom_category() {
            return room_category;
        }

        public void setRoom_category(String room_category) {
            this.room_category = room_category;
        }

        public String getRoom_cover_check_status() {
            return room_cover_check_status;
        }

        public void setRoom_cover_check_status(String room_cover_check_status) {
            this.room_cover_check_status = room_cover_check_status;
        }

        public String getRoom_cover_check_image() {
            return room_cover_check_image;
        }

        public void setRoom_cover_check_image(String room_cover_check_image) {
            this.room_cover_check_image = room_cover_check_image;
        }

        public List<LiveCategoryBean> getLive_category() {
            return live_category;
        }

        public void setLive_category(List<LiveCategoryBean> live_category) {
            this.live_category = live_category;
        }

        public static class LiveCategoryBean {
            /**
             * category_id : 1
             * category_name : 聊天
             * category_title_list : ["尬聊","谆谆教诲","土嗨"]
             */

            private String category_id;
            private String category_name;
            private List<String> category_title_list;

            private boolean isCheck = false;

            public boolean isCheck() {
                return isCheck;
            }

            public void setCheck(boolean check) {
                isCheck = check;
            }

            public String getCategory_id() {
                return category_id;
            }

            public void setCategory_id(String category_id) {
                this.category_id = category_id;
            }

            public String getCategory_name() {
                return category_name;
            }

            public void setCategory_name(String category_name) {
                this.category_name = category_name;
            }

            public List<String> getCategory_title_list() {
                return category_title_list;
            }

            public void setCategory_title_list(List<String> category_title_list) {
                this.category_title_list = category_title_list;
            }
        }

        public static class RoomBackgroundListBean{
            private String room_background_id;
            private String room_background_url;
            private String room_background_source;
            private String selected;
            private String room_background_name;

            public String getRoom_background_name() {
                return room_background_name;
            }

            public void setRoom_background_name(String room_background_name) {
                this.room_background_name = room_background_name;
            }

            public String getRoom_background_id() {
                return room_background_id;
            }

            public void setRoom_background_id(String room_background_id) {
                this.room_background_id = room_background_id;
            }

            public String getRoom_background_url() {
                return room_background_url;
            }

            public void setRoom_background_url(String room_background_url) {
                this.room_background_url = room_background_url;
            }

            public String getRoom_background_source() {
                return room_background_source;
            }

            public void setRoom_background_source(String room_background_source) {
                this.room_background_source = room_background_source;
            }

            public String getSelected() {
                return selected;
            }

            public void setSelected(String selected) {
                this.selected = selected;
            }
        }
    }
}
