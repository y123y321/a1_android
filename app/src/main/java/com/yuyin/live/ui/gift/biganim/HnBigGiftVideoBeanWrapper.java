package com.yuyin.live.ui.gift.biganim;

/**
 */

public class HnBigGiftVideoBeanWrapper {
    private HnBigGiftBean bean;
    private STATUS status;
    private String roomId;
    private long generation;

    public HnBigGiftVideoBeanWrapper(HnBigGiftBean bean, STATUS status, String roomId) {
        this(bean, status, roomId, 0L);
    }

    public HnBigGiftVideoBeanWrapper(HnBigGiftBean bean, STATUS status, String roomId,
                                     long generation) {
        this.bean = bean;
        this.status = status;
        this.roomId = roomId;
        this.generation = generation;
    }

    public String getRoomId() {
        return roomId;
    }

    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }

    public void setBean(HnBigGiftBean bean) {
        this.bean = bean;
    }

    public HnBigGiftBean getBean() {
        return bean;
    }

    public STATUS getStatus() {
        return status;
    }

    public void setStatus(STATUS status) {
        this.status = status;
    }

    public long getGeneration() {
        return generation;
    }

    public enum STATUS {
        //开始播放
        START,
        //结束播放
        END,
        //播放出现错误
        ERROR
    }
}
