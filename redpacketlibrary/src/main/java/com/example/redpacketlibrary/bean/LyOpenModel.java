package com.example.redpacketlibrary.bean;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.text.TextUtils;

import com.reslibrarytwo.model.BaseResponseModel;

public class LyOpenModel extends BaseResponseModel {

    /**
     * d : {"res":0,"state":"over","money":0,"next_red_envelope":{"t_id":"6","user_id":"307","content":"1","room_id":"33","get_type":"all","list_count":"4","create_time":"1","duraiont_time":"-1592383826","state":"normal"}}
     * r : 1054.5809268951ms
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
         * res : 0
         * state : over
         * money : 0
         * next_red_envelope : {"t_id":"6","user_id":"307","content":"1","room_id":"33","get_type":"all","list_count":"4","create_time":"1","duraiont_time":"-1592383826","state":"normal"}
         */

        private String state;
        private int money;
        ///当前用户还有多少个红包可以领
        private int dataCount;
        private NextRedEnvelopeBean next_red_envelope;
        private String fall_msg;

        public String getFall_msg() {
            return fall_msg;
        }

        public void setFall_msg(String fall_msg) {
            this.fall_msg = fall_msg;
        }


        public String getState() {
            return state;
        }


        public void setState(String state) {
            this.state = state;
        }

        public int getMoney() {
            return money;
        }

        public void setMoney(int money) {
            this.money = money;
        }

        public NextRedEnvelopeBean getNext_red_envelope() {
            return next_red_envelope;
        }

        public void setNext_red_envelope(NextRedEnvelopeBean next_red_envelope) {
            this.next_red_envelope = next_red_envelope;
        }

        public int getDataCount() {
            return dataCount;
        }

        public void setDataCount(int dataCount) {
            this.dataCount = dataCount;
        }

        public static class NextRedEnvelopeBean {
            /**
             * t_id : 6
             * user_id : 307
             * content : 1
             * room_id : 33
             * get_type : all
             * list_count : 4
             * create_time : 1
             * duraiont_time : -1592383826
             * state : normal
             */

            private String t_id;
            private String user_id;
            private String user_avatar;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String content;
            private String room_id;
            private String get_type;
            private String list_count;
            private String create_time;
            private String duraiont_time;
            private String state;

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

            public boolean havaRedpacket(){
                if(TextUtils.isEmpty(t_id)||"0".equals(t_id)){
                    return false;
                }return true;
            }
            public String getT_id() {
                return t_id;
            }

            public void setT_id(String t_id) {
                this.t_id = t_id;
            }

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getContent() {
                return content;
            }

            public void setContent(String content) {
                this.content = content;
            }

            public String getRoom_id() {
                return room_id;
            }

            public void setRoom_id(String room_id) {
                this.room_id = room_id;
            }

            public String getGet_type() {
                return get_type;
            }

            public void setGet_type(String get_type) {
                this.get_type = get_type;
            }

            public String getList_count() {
                return list_count;
            }

            public void setList_count(String list_count) {
                this.list_count = list_count;
            }

            public String getCreate_time() {
                return create_time;
            }

            public void setCreate_time(String create_time) {
                this.create_time = create_time;
            }

            public String getDuraiont_time() {
                return duraiont_time;
            }

            public void setDuraiont_time(String duraiont_time) {
                this.duraiont_time = duraiont_time;
            }

            public String getState() {
                return state;
            }

            public void setState(String state) {
                this.state = state;
            }
        }
    }
}
