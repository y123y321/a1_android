package com.yuyin.live.room.music.util;

/**
 */

public final class ZegoMusicPlayErrorHelper {
    private static final int PLAY_ERROR_FILE = -1;
    private static final int PLAY_ERROR_PATH = -2;
    private static final int PLAY_ERROR_CODEC = -3;
    private static final int PLAY_ERROR_NO_SUPPORT_STREAM = -4;
    private static final int PLAY_ERROR_DEMUX = -5;

    public ZegoMusicPlayErrorHelper() {
    }

    static ZegoResultCode createResultCodeByMediaPlayerReason(int mediaPlayerReason) {
        String msg;
        switch(mediaPlayerReason) {
            case -5:
                msg = "文件解析过程中出现错误";
                break;
            case -4:
                msg = "文件中没有可播放的音视频流";
                break;
            case -3:
                msg = "文件无法解码";
                break;
            case -2:
                msg = "路径不存在";
                break;
            case -1:
                msg = "文件格式不支持";
                break;
            case 0:
                msg = "播放成功";
                break;
            default:
                msg = "undefined error";
        }

        return new ZegoResultCode(mediaPlayerReason, msg);
    }
}