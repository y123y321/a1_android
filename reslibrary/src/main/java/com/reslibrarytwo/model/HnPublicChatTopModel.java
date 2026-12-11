package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

/**
 */

public class HnPublicChatTopModel extends BaseResponseModel {


    /**
     * d : {"room_id":"public001","top_msg_coin":1000,"top_msg":{"user_id":"0","user_nickname":"","user_rich_level":"","user_charm_level":"","user_avatar":"","user_avatar_frame":"","user_frame_source":""}}
     * r : 20.959854125977ms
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
         * room_id : public001
         * top_msg_coin : 1000
         * top_msg : {"user_id":"0","user_nickname":"","user_rich_level":"","user_charm_level":"","user_avatar":"","user_avatar_frame":"","user_frame_source":""}
         */

        private String room_id;
        private int top_msg_coin;
        private TopMsgBean top_msg;

        public String getRoom_id() {
            return room_id;
        }

        public void setRoom_id(String room_id) {
            this.room_id = room_id;
        }

        public int getTop_msg_coin() {
            return top_msg_coin;
        }

        public void setTop_msg_coin(int top_msg_coin) {
            this.top_msg_coin = top_msg_coin;
        }

        public TopMsgBean getTop_msg() {
            return top_msg;
        }

        public void setTop_msg(TopMsgBean top_msg) {
            this.top_msg = top_msg;
        }

        public static class TopMsgBean {
            /**
             * user_id : 0
             * user_nickname :
             * user_rich_level :
             * user_charm_level :
             * user_avatar :
             * user_avatar_frame :
             * user_frame_source :
             */

            private String user_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_rich_level;
            private String user_charm_level;
            private String user_avatar;
            private String user_avatar_frame;
            private String user_frame_source;
            private String msg_content;
            private long duration;

            public long getDuration() {
                return duration;
            }

            public void setDuration(long duration) {
                this.duration = duration;
            }

            public String getMsg_content() {
                return msg_content;
            }

            public void setMsg_content(String msg_content) {
                this.msg_content = msg_content;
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

            public String getUser_frame_source() {
                return user_frame_source;
            }

            public void setUser_frame_source(String user_frame_source) {
                this.user_frame_source = user_frame_source;
            }
        }
    }
}
