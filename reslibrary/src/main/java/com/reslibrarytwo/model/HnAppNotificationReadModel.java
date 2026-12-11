package com.reslibrarytwo.model;

public class HnAppNotificationReadModel {
    private String r = "read_app_notification";
    private P p;


    public String getR() {
        return r;
    }

    public void setR(String r) {
        this.r = r;
    }

    public P getP() {
        return p;
    }

    public void setP(P p) {
        this.p = p;
    }

    public static class P {
        private String log_id;

        public String getLog_id() {
            return log_id;
        }

        public void setLog_id(String log_id) {
            this.log_id = log_id;
        }
    }
}
