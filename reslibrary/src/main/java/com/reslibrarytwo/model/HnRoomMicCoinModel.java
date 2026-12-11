package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

/**
 */

public class HnRoomMicCoinModel extends BaseResponseModel {

    /**
     * d : {"reset_flg":"Y","reset_notice_content":"重置了甜心值","list":[{"room_seat_number":"0","user_id":"63","user_nickname":"hhhhh","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132","user_gender":"male","user_avatar_frame":"8","room_seat_heart_value":"10","room_seat_heart_stat_start":"1566905286","user_heart_value":"10"},{"room_seat_number":"1","user_id":"0","user_nickname":"","user_avatar":"","user_gender":"unset","user_avatar_frame":"0","room_seat_heart_value":"10","room_seat_heart_stat_start":"1566905286","user_heart_value":"0"},{"room_seat_number":"2","user_id":"0","user_nickname":"","user_avatar":"","user_gender":"unset","user_avatar_frame":"0","room_seat_heart_value":"0","room_seat_heart_stat_start":"1566905286","user_heart_value":"0"}]}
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
         * reset_flg : Y
         * reset_notice_content : 重置了甜心值
         * list : [{"room_seat_number":"0","user_id":"63","user_nickname":"hhhhh","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132","user_gender":"male","user_avatar_frame":"8","room_seat_heart_value":"10","room_seat_heart_stat_start":"1566905286","user_heart_value":"10"},{"room_seat_number":"1","user_id":"0","user_nickname":"","user_avatar":"","user_gender":"unset","user_avatar_frame":"0","room_seat_heart_value":"10","room_seat_heart_stat_start":"1566905286","user_heart_value":"0"},{"room_seat_number":"2","user_id":"0","user_nickname":"","user_avatar":"","user_gender":"unset","user_avatar_frame":"0","room_seat_heart_value":"0","room_seat_heart_stat_start":"1566905286","user_heart_value":"0"}]
         */

        private String reset_flg;
        private String reset_notice_content;
        private List<ListBean> list;

        public String getReset_flg() {
            return reset_flg;
        }

        public void setReset_flg(String reset_flg) {
            this.reset_flg = reset_flg;
        }

        public String getReset_notice_content() {
            return reset_notice_content;
        }

        public void setReset_notice_content(String reset_notice_content) {
            this.reset_notice_content = reset_notice_content;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * room_seat_number : 0
             * user_id : 63
             * user_nickname : hhhhh
             * user_avatar : http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132
             * user_gender : male
             * user_avatar_frame : 8
             * room_seat_heart_value : 10
             * room_seat_heart_stat_start : 1566905286
             * user_heart_value : 10
             */

            private String room_seat_number;
            private String user_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_gender;
            private String user_avatar_frame;
            private String room_seat_heart_value;
            private String room_seat_heart_stat_start;
            private String user_heart_value;

            public String getRoom_seat_number() {
                return room_seat_number;
            }

            public void setRoom_seat_number(String room_seat_number) {
                this.room_seat_number = room_seat_number;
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

            public String getUser_avatar_frame() {
                return user_avatar_frame;
            }

            public void setUser_avatar_frame(String user_avatar_frame) {
                this.user_avatar_frame = user_avatar_frame;
            }

            public String getRoom_seat_heart_value() {
                return room_seat_heart_value;
            }

            public void setRoom_seat_heart_value(String room_seat_heart_value) {
                this.room_seat_heart_value = room_seat_heart_value;
            }

            public String getRoom_seat_heart_stat_start() {
                return room_seat_heart_stat_start;
            }

            public void setRoom_seat_heart_stat_start(String room_seat_heart_stat_start) {
                this.room_seat_heart_stat_start = room_seat_heart_stat_start;
            }

            public String getUser_heart_value() {
                return user_heart_value;
            }

            public void setUser_heart_value(String user_heart_value) {
                this.user_heart_value = user_heart_value;
            }
        }
    }
}
