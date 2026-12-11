package com.yuyin.live.room.utils;

public interface OnBufferMessagePollListener {

    void onPoll(HnRoomMessageBuffer.MessageBundle messageBundle);
}
