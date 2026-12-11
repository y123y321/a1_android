package com.yuyin.live.ui.chat.model;

public class HnMessageListModel {

    private int refresh = 0;

    public HnMessageListModel() {
    }

    public HnMessageListModel(int refresh) {
        this.refresh = refresh;
    }

    public int getRefresh() {
        return refresh;
    }

    public void setRefresh(int refresh) {
        this.refresh = refresh;
    }
}
