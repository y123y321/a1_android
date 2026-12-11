package com.yuyin.live.room.entity;

public class HnRoomGameRewardBean {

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


        private String floatUrl;
        private String floatText;
        private String conversationText;
        private String showParam;


        public String getShowParam() {
            return showParam;
        }

        public void setShowParam(String showParam) {
            this.showParam = showParam;
        }

        public String getFloatUrl() {
            return floatUrl;
        }

        public void setFloatUrl(String floatUrl) {
            this.floatUrl = floatUrl;
        }

        public String getFloatText() {
            return floatText;
        }

        public void setFloatText(String floatText) {
            this.floatText = floatText;
        }

        public String getConversationText() {
            return conversationText;
        }

        public void setConversationText(String conversationText) {
            this.conversationText = conversationText;
        }
    }
}
