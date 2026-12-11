package com.yuyin.live.floatingview;

/**
 */
public interface MagnetViewListener {

    void onRemove();

    void onAdd(String roomId);

    void onClickCloseFloat(String roomId);

    void onClickFloat(String roomId);

    void onClickOpenMute(boolean open);

    void onLeavelRoomChanle(String roomId);
}
