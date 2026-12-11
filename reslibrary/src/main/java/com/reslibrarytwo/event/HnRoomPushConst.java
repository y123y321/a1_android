package com.reslibrarytwo.event;

public class HnRoomPushConst {
    public static final String ROOM_RESET_HEART = "ROOM_RESET_HEART";//重置甜心值
    public static final String ROOM_ON_SEAT = "ROOM_ON_SEAT";//房间上麦
    public static final String ROOM_EGG_BREAK = "ROOM_EGG_BREAK";//金蛋
    public static final String ROOM_CLEAR_PUBLIC = "ROOM_CLEAR_PUBLIC";//

    private String type;
    private Object data;

    public HnRoomPushConst(String type, Object data) {
        this.type = type;
        this.data = data;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }
}
