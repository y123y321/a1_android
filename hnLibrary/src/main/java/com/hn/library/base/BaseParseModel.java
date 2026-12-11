package com.hn.library.base;

/**
 * 错误码统一处理
 */
public class BaseParseModel {

    public static final int TYPE_REAL_NAME = 0x11;
    public static final int TYPE_FINISH_ORDER_MESSAGE = 0x12;
    public static final int TYPE_STOP_MUSIC = 0x13;
    public static final int TYPE_REAL_NAME_DIRECT = 0x14;
    public static final int TYPE_SHOW_ONE_BTN_DIALOG = 0x15;
    public static final int TYPE_REFRESH_HOME = 0x16;//刷新首页


    private int type = 0;
    private String message;

    public BaseParseModel(int type, String message) {
        this.type = type;
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }
}
