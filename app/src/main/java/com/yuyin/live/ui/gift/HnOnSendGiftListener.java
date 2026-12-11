package com.yuyin.live.ui.gift;

import com.reslibrarytwo.bean.HnGiftSendSucceccBean;
import com.reslibrarytwo.event.HnGiftEvent;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;

import java.util.ArrayList;

public interface HnOnSendGiftListener {
    void onSuccess(HnGiftSendSucceccBean bean);
    void  onWall(String mRoomOrPostId, String mUserId, String mUserName, String mUserAvater,
                 ArrayList<TtEnterRoomMessageModel.DBean.RoomSeatBean> mMicData, String mSendType,
                 boolean mPublicChat, boolean mInRoom, HnGiftEvent mSelectGift);
}
