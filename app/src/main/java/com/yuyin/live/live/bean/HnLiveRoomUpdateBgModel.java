package com.yuyin.live.live.bean;

/**
 * 修改直播房间背景通知
 */
public class HnLiveRoomUpdateBgModel {


    /**
     * type : update_room_background
     * msg : 修改房间背景通知
     * data : {"room_id":"127","background":"5"}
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
         * background : 5
         */

        private String room_id;
        private String background;
        private String room_background_img;
        private String room_background_source;

        public String getRoom_background_img() {
            return room_background_img;
        }

        public void setRoom_background_img(String room_background_img) {
            this.room_background_img = room_background_img;
        }

        public String getRoom_background_source() {
            return room_background_source;
        }

        public void setRoom_background_source(String room_background_source) {
            this.room_background_source = room_background_source;
        }

        public String getRoom_id() {
            return room_id;
        }

        public void setRoom_id(String room_id) {
            this.room_id = room_id;
        }

        public String getBackground() {
            return background;
        }

        public void setBackground(String background) {
            this.background = background;
        }
    }
}
