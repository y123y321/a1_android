package com.yuyin.live.room.entity;

/**
 */

public class TtSmallRoomGiftBean {

    private String url;
    private int sendX;
    private int sendY;
    private int toX;
    private int toY;

    public TtSmallRoomGiftBean(int sendX, int sendY) {
        this.sendX = sendX;
        this.sendY = sendY;
    }

    public TtSmallRoomGiftBean(String url,  int toX, int toY,int sendX, int sendY) {
        this.url = url;
        this.sendX = sendX;
        this.sendY = sendY;
        this.toX = toX;
        this.toY = toY;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public int getSendX() {
        return sendX;
    }

    public void setSendX(int sendX) {
        this.sendX = sendX;
    }

    public int getSendY() {
        return sendY;
    }

    public void setSendY(int sendY) {
        this.sendY = sendY;
    }

    public int getToX() {
        return toX;
    }

    public void setToX(int toX) {
        this.toX = toX;
    }

    public int getToY() {
        return toY;
    }

    public void setToY(int toY) {
        this.toY = toY;
    }

    @Override
    public String toString() {
        return "TtSmallRoomGiftBean{" +
                "url='" + url + '\'' +
                ", sendX=" + sendX +
                ", sendY=" + sendY +
                ", toX=" + toX +
                ", toY=" + toY +
                '}';
    }
}
