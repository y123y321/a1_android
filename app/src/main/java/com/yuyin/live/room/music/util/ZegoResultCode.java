package com.yuyin.live.room.music.util;

/**
 */

public final class ZegoResultCode {
    public static final ZegoResultCode RESULT_CODE_SUCCESS = new ZegoResultCode(0, "success");
    private int mCode;
    private String mMsg;

    public ZegoResultCode(int code, String msg) {
        this.mCode = code;
        this.mMsg = msg;
    }

    public boolean isSuccess() {
        return this.mCode == 0;
    }

    public int getCode() {
        return this.mCode;
    }

    public String getMsg() {
        return this.mMsg;
    }

    public String toString() {
        return "ZegoResultCode{mCode=" + this.mCode + ", mMsg='" + this.mMsg + '\'' + '}';
    }
}