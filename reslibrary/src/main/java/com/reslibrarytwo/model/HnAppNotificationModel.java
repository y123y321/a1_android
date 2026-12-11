package com.reslibrarytwo.model;

public class HnAppNotificationModel {

    /**
     * type : app_notification
     * msg : APP通知
     * data : {"log_id":"123","content":"12321321312321312"}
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
         * log_id : 123
         * content : 12321321312321312
         */

        private String log_id;
        private String content;

        public String getLog_id() {
            return log_id;
        }

        public void setLog_id(String log_id) {
            this.log_id = log_id;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }
    }
}
