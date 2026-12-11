package com.yuyin.live.room.model;

import com.yuyin.live.room.entity.HnRoomPublicChatBean;

public class RoomMsgSendModel {

    private HnRoomPublicChatBean bean;

    public RoomMsgSendModel(HnRoomPublicChatBean bean) {
        this.bean = bean;
    }

    public HnRoomPublicChatBean getBean() {
        return bean;
    }

    public void setBean(HnRoomPublicChatBean bean) {
        this.bean = bean;
    }
}
