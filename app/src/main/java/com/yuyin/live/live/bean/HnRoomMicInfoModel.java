package com.yuyin.live.live.bean;

/**
 * 房间里面麦位的坐标宽高信息
 */
public class HnRoomMicInfoModel {

    private int[] location;
    private int height;
    private int width;

    public HnRoomMicInfoModel(int[] location, int height, int width) {
        this.location = location;
        this.height = height;
        this.width = width;
    }

    public int[] getLocation() {
        return location;
    }

    public void setLocation(int[] location) {
        this.location = location;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }
}
