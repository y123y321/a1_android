package com.reslibrarytwo.event;

public class ForestBossNotice {
    private String action;
    private DataBean data;

    public ForestBossNotice() {
    }

    public ForestBossNotice(String action, DataBean data) {
        this.action = action;
        this.data = data;
    }

    public DataBean getData() {
        return data;
    }

    public void setData(DataBean data) {
        this.data = data;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }


    public static class DataBean {
        private String msg;

        public DataBean() {
        }

        public DataBean(String msg) {
            this.msg = msg;
        }

        public String getMsg() {
            return msg;
        }

        public void setMsg(String msg) {
            this.msg = msg;
        }
    }
}
