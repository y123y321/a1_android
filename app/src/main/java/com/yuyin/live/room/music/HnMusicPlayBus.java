package com.yuyin.live.room.music;

import com.reslibrarytwo.bean.HnMediaFileInfo;

/**
 */

public class HnMusicPlayBus {
    private HnMediaFileInfo info;
    private boolean isPlay;

    public HnMusicPlayBus() {
    }

    public HnMusicPlayBus(HnMediaFileInfo info, boolean isPlay) {
        this.info = info;
        this.isPlay = isPlay;
    }

    public HnMediaFileInfo getInfo() {
        return info;
    }

    public void setInfo(HnMediaFileInfo info) {
        this.info = info;
    }

    public boolean isPlay() {
        return isPlay;
    }

    public void setPlay(boolean play) {
        isPlay = play;
    }
}
