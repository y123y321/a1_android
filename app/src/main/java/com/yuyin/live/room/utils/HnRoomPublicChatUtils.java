package com.yuyin.live.room.utils;

import com.yuyin.live.room.entity.HnRoomPublicChatBean;

import java.util.ArrayList;
import java.util.List;

public class HnRoomPublicChatUtils {
    private List<HnRoomPublicChatBean> mPublicData;
    private static volatile HnRoomPublicChatUtils mPublicUtil;
    private String mRoomId;
    private int mShowType = 1;

    public static HnRoomPublicChatUtils getInstance() {
        if (mPublicUtil == null) {
            synchronized (HnRoomPublicChatUtils.class) {
                if (mPublicUtil == null) {
                    mPublicUtil = new HnRoomPublicChatUtils();
                }
            }
        }
        return mPublicUtil;
    }

    public synchronized void setPublicData(List<HnRoomPublicChatBean> data) {
        mPublicData = new ArrayList<>(data);
//        for (int i = mPublicData.size() - 1; i >= 0; i--) {
//            if (HnRoomPublicChatBean.MSG_SYSTEM == mPublicData.get(i).getItemType()
//                    || HnRoomPublicChatBean.MSG_WELCOME_WORD == mPublicData.get(i).getItemType()
//                    || HnRoomPublicChatBean.MSG_NOTICE == mPublicData.get(i).getItemType()) {
//                mPublicData.remove(i);
//            }
//        }

    }

    public synchronized void saveRoomSnapshot(String roomId, List<HnRoomPublicChatBean> data, int showType) {
        setPublicData(data);
        mRoomId = roomId;
        mShowType = showType >= 0 && showType <= 2 ? showType : 1;
    }

    public synchronized List<HnRoomPublicChatBean> getPublicData(String roomId) {
        return roomId != null && roomId.equals(mRoomId) ? getPublicData() : new ArrayList<>();
    }

    public synchronized int getShowType(String roomId) {
        return roomId != null && roomId.equals(mRoomId) ? mShowType : 1;
    }

    public synchronized List<HnRoomPublicChatBean> getPublicData() {
        if (mPublicData == null) mPublicData = new ArrayList<>();
        return new ArrayList<>(mPublicData);
    }

    public synchronized void clearPublicData() {
        if (mPublicData != null) mPublicData.clear();
        mRoomId = null;
        mShowType = 1;
    }

    public synchronized void addPublicData(HnRoomPublicChatBean bean) {
        if (mPublicData == null) mPublicData = new ArrayList<>();
        mPublicData.add(bean);
        if (mPublicData.size() > 180) {
            mPublicData.remove(0);
        }
    }
}
