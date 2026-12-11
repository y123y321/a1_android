package com.yuyin.live.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

/**
 * 通知粉丝推送
 */
public class HnLiveRoomNotifyUserModel {


    /**
     * type : notify_fans
     * msg : 【437】开播了，进去直播间看看吧
     * data : {"room_id":"127","user_nickname":"437"}
     */

    private String type;
    private String msg;
    private DataBean data;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public DataBean getData() {
        return data;
    }

    public void setData(DataBean data) {
        this.data = data;
    }

    public static class DataBean {
        /**
         * room_id : 127
         * user_nickname : 437
         */

        private String room_id;
        private String user_nickname;
        private HnColorfulNicknameBean user_colorful_nickname;
        private String user_id;
        private long send_time;

        public long getSend_time() {
            return send_time;
        }

        public void setSend_time(long send_time) {
            this.send_time = send_time;
        }

        public String getUser_id() {
            return user_id;
        }

        public void setUser_id(String user_id) {
            this.user_id = user_id;
        }

        public String getRoom_id() {
            return room_id;
        }

        public void setRoom_id(String room_id) {
            this.room_id = room_id;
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
    }
}
