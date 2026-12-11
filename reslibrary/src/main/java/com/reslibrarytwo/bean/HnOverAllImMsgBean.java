package com.reslibrarytwo.bean;

/**
 */

public class HnOverAllImMsgBean  {
    /**
     * data : {"device_id":""}
     * msg :
     * type : user_kill_online
     */

    private DataBean data;
    private String msg;
    private String type;

    public DataBean getData() {
        return data;
    }

    public void setData(DataBean data) {
        this.data = data;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public static class DataBean {
        /**
         * device_id :
         */

        private String device_id;
        private String  content;

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public String getDevice_id() {
            return device_id;
        }

        public void setDevice_id(String device_id) {
            this.device_id = device_id;
        }
    }
}
