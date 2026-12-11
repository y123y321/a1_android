package com.hn.library.websocket.model;

import com.reslibrarytwo.model.HnRoomHeartBeatModel;

public class WebSocketArriveModel {
    private int code;
    private String msg;
    private HnRoomHeartBeatModel.DBean data;

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public HnRoomHeartBeatModel.DBean getData() {
        return data;
    }

    public void setData(HnRoomHeartBeatModel.DBean data) {
        this.data = data;
    }

}
