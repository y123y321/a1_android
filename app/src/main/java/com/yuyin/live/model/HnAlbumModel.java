package com.yuyin.live.model;

public class HnAlbumModel {

    private String cover;
    private boolean visibleNum = false;
    private int num;

    public HnAlbumModel() {
    }

    public HnAlbumModel(String cover, boolean visibleNum, int num) {
        this.cover = cover;
        this.visibleNum = visibleNum;
        this.num = num;
    }

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public String getCover() {
        return cover;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public boolean isVisibleNum() {
        return visibleNum;
    }

    public void setCoverVisible(boolean visibleNum) {
        this.visibleNum = visibleNum;
    }
}
