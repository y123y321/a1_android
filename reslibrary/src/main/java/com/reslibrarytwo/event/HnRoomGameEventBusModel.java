package com.reslibrarytwo.event;

public class HnRoomGameEventBusModel {
    public static final int TYPE_METHOD_LIST_REFRESH = 0;//玩法列表弹窗刷新
    public static final int TYPE_GAME_LIST_REFRESH = 1;//房间游戏列表刷新
    public static final int TYPE_GAME_LIST_UPDATE = 2;//后端推送过来的新的玩法列表
    public static final int TYPE_GAME_LIST_DISMISS_DIALOG = 3;//点击我要玩结束弹窗

    private int type;
    private String data;

    public HnRoomGameEventBusModel(int type) {
        this.type = type;
    }

    public HnRoomGameEventBusModel(int type, String data) {
        this.type = type;
        this.data = data;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }


}
