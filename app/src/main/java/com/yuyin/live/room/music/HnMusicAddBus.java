package com.yuyin.live.room.music;

import com.reslibrarytwo.bean.HnMediaFileInfo;

/**
 */

public class HnMusicAddBus {
    private HnMediaFileInfo info;
    private boolean add=true;


    public HnMusicAddBus() {
    }

    public HnMusicAddBus(HnMediaFileInfo info,boolean add) {
        this.info = info;
        this.add=add;

    }

    public boolean isAdd() {
        return add;
    }

    public void setAdd(boolean add) {
        this.add = add;
    }

    public HnMediaFileInfo getInfo() {
        return info;
    }

    public void setInfo(HnMediaFileInfo info) {
        this.info = info;
    }

}
