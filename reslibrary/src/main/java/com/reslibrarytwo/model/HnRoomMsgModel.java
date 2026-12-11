package com.reslibrarytwo.model;

import android.text.TextUtils;

import java.util.List;

public class HnRoomMsgModel {


    /**
     * type : room_system_notify
     * msg : 房间的系统通知
     * data : {"room_id":"","content":[{"text":"系统通知：","color":"#ccc"},{"text":"46484631648","color":"#ccc"}],"room_type":0}
     * time : 1630998387
     */

    private String type;
    private String msg;
    private DataBean data;
    private int time;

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

    public int getTime() {
        return time;
    }

    public void setTime(int time) {
        this.time = time;
    }

    public static class DataBean {
        /**
         * room_id :
         * content : [{"text":"系统通知：","color":"#ccc"},{"text":"46484631648","color":"#ccc"}]
         * room_type : 0
         */

        private String room_id;
        private String room_type;
        private List<ContentBean> content_array;

        public String getRoom_id() {
            return room_id;
        }

        public void setRoom_id(String room_id) {
            this.room_id = room_id;
        }

        public String getRoom_type() {
            return room_type;
        }

        public void setRoom_type(String room_type) {
            this.room_type = room_type;
        }

        public List<ContentBean> getContent() {
            return content_array;
        }

        public void setContent(List<ContentBean> content_array) {
            this.content_array = content_array;
        }

        public static class ContentBean {
            /**
             * text : 系统通知：
             * color : #ccc
             */

            private String text;
            private String color;

            public String getText() {
                if (TextUtils.isEmpty(text)){
                    text = "";
                }
                return text;
            }

            public void setText(String text) {
                this.text = text;
            }

            public String getColor() {
                if (TextUtils.isEmpty(color)){
                    color = "#000";
                }
                return color;
            }

            public void setColor(String color) {
                this.color = color;
            }
        }
    }
}
