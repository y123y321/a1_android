package com.hn.library.websocket;

public class WebSocketCodeAndType {
    private static WebSocketCodeAndType INST;

    public WebSocketCodeAndType() {
    }

    public static WebSocketCodeAndType getInstance() {
        if (INST == null) {
            synchronized (WebSocketCodeAndType.class) {
                if (INST == null) {
                    INST = new WebSocketCodeAndType();
                }
            }
        }
        return INST;
    }

    public final int CODE_ParamError = 1;//参数错误
    public final int CODE_Global_Heart = 10001;//全局心跳
    public final int CODE_Room_Heart = 10002;//房间心跳
    public final int CODE_Room_NotIn = 10003;//不在当前房间
    public final int CODE_Room_Squeeze = 10004;//挤掉房间


    public final String TYPE_Global_Heart = "global_heartbeat";//全局心跳
    public final String TYPE_Room_Heart = "room_heartbeat";//房间心跳
}
