package com.hn.library;

public class TrackBean {

    private String page_id;
    private String action_category;

    private HeaderBean headerBean;
    private BodyBean bodyBean;

    public String getPage_id() {
        return page_id;
    }

    public void setPage_id(String page_id) {
        this.page_id = page_id;
    }

    public String getAction_category() {
        return action_category;
    }

    public void setAction_category(String action_category) {
        this.action_category = action_category;
    }

    public HeaderBean getHeaderBean() {
        return headerBean;
    }

    public void setHeaderBean(HeaderBean headerBean) {
        this.headerBean = headerBean;
    }

    public BodyBean getBodyBean() {
        return bodyBean;
    }

    public void setBodyBean(BodyBean bodyBean) {
        this.bodyBean = bodyBean;
    }

    public static class HeaderBean{
        private String public_app_id;
        private String sign_timestamp;
        private String sign_value;

        public HeaderBean(String public_app_id, String sign_timestamp, String sign_value) {
            this.public_app_id = public_app_id;
            this.sign_timestamp = sign_timestamp;
            this.sign_value = sign_value;
        }

        public String getPublic_app_id() {
            return public_app_id;
        }

        public void setPublic_app_id(String public_app_id) {
            this.public_app_id = public_app_id;
        }

        public String getSign_timestamp() {
            return sign_timestamp;
        }

        public void setSign_timestamp(String sign_timestamp) {
            this.sign_timestamp = sign_timestamp;
        }

        public String getSign_value() {
            return sign_value;
        }

        public void setSign_value(String sign_value) {
            this.sign_value = sign_value;
        }
    }

    public static class BodyBean{
        private String page_id;
        private String action_category;
        private String user_id;
        private String rand;
        private String user_create_time;

        public BodyBean(String page_id, String action_category, String user_id, String rand, String user_create_time) {
            this.page_id = page_id;
            this.action_category = action_category;
            this.user_id = user_id;
            this.rand = rand;
            this.user_create_time = user_create_time;
        }

        public String getPage_id() {
            return page_id;
        }

        public void setPage_id(String page_id) {
            this.page_id = page_id;
        }

        public String getAction_category() {
            return action_category;
        }

        public void setAction_category(String action_category) {
            this.action_category = action_category;
        }

        public String getUser_id() {
            return user_id;
        }

        public void setUser_id(String user_id) {
            this.user_id = user_id;
        }

        public String getRand() {
            return rand;
        }

        public void setRand(String rand) {
            this.rand = rand;
        }

        public String getUser_create_time() {
            return user_create_time;
        }

        public void setUser_create_time(String user_create_time) {
            this.user_create_time = user_create_time;
        }
    }
}
