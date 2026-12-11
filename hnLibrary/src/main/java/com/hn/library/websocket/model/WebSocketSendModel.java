package com.hn.library.websocket.model;

public class WebSocketSendModel {
    //{"r":"room_heartbeat","p":{"room_id":138,"public_app_os":"android"}}
    private String r;
    private PBean p;

    public WebSocketSendModel() {
    }

    public WebSocketSendModel(String r) {
        this.r = r;
    }

    public WebSocketSendModel(String r, PBean p) {
        this.r = r;
        this.p = p;
    }

    public static class PBean {
        private String room_id;
        private String public_app_os;

        public PBean() {

        }

        public PBean(String room_id) {
            this.room_id = room_id;
            this.public_app_os = "android";
        }

        public String getRoom_id() {
            return room_id;
        }

        public void setRoom_id(String room_id) {
            this.room_id = room_id;
        }

        public String getPublic_app_os() {
            return public_app_os;
        }

        public void setPublic_app_os(String public_app_os) {
            this.public_app_os = public_app_os;
        }
    }

    public String getR() {
        return r;
    }

    public void setR(String r) {
        this.r = r;
    }

    public PBean getP() {
        return p;
    }

    public void setP(PBean p) {
        this.p = p;
    }
}
