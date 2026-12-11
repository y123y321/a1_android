package com.yuyin.live.room.manager;

import android.content.Context;

import com.hn.library.config.HnConstants;
import com.hn.library.control.HnUserControl;
import com.orhanobut.hawk.Hawk;
import com.yuyin.live.room.entity.TtSmallRoomGiftBean;
import com.yuyin.live.room.view.RoomGiftLayout;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

/**
 * 礼物曲线动画
 */

public class TtRoomGiftManager {
    private Context mContext;
    private RoomGiftLayout mRoomGiftLayout;
    private boolean IS_RUNIMG = false;
    /**
     * 进场动画
     */
    private final Deque<List<TtSmallRoomGiftBean>> mGiftData = new ArrayDeque<>();
    private boolean onDestory = false;
    private boolean isAddHeight = true;

    public TtRoomGiftManager() {
    }

    public TtRoomGiftManager(RoomGiftLayout roomGiftLayout, Context mContext,boolean isAddHeight,boolean isLiveRoom) {
        this.mContext = mContext;
        this.isAddHeight = isAddHeight;
        onDestory = false;
        this.mRoomGiftLayout = roomGiftLayout;
        this.mRoomGiftLayout.setLiveRoom(isLiveRoom);
        mRoomGiftLayout.setOnAnimationListener(new RoomGiftLayout.OnAnimationListener() {
            @Override
            public void onAnimationEnd() {
                synchronized (TtRoomGiftManager.this) {
                    IS_RUNIMG = false;
                    List<TtSmallRoomGiftBean> nextGift = mGiftData.pollFirst();
                    if (nextGift != null) {
                        setAnim(nextGift);
                    }
                }
            }

            @Override
            public void onAnimationStart() {

            }
        });
    }


    /**
     * @param data
     */
    private synchronized void setAnim(List<TtSmallRoomGiftBean> data) {
        if (mRoomGiftLayout == null || mContext == null || onDestory || data.size() == 0) {
            IS_RUNIMG = false;
            return;
        }
        IS_RUNIMG = true;
        for (TtSmallRoomGiftBean bean : data) {
            if (bean.getSendX() > 0) {
                mRoomGiftLayout.addHeart(bean.getUrl(), bean.getToX(), bean.getToY(), bean.getSendX(), bean.getSendY(),isAddHeight);
            } else {
                mRoomGiftLayout.addHeart(bean.getUrl(), bean.getToX(), bean.getToY(),isAddHeight);
            }
        }
        data.clear();
    }

    public synchronized void addGiftMsg(List<TtSmallRoomGiftBean> bean, String userId) {
        if (bean == null || bean.isEmpty() || onDestory) return;
        if(Hawk.get(HnConstants.Setting.APP_In_Background,false)){
            return;
        }
        if (!IS_RUNIMG) {
            setAnim(bean);
        } else if (HnUserControl.getInstance().isMe(userId)) {
            mGiftData.addFirst(bean);
        } else {
            mGiftData.addLast(bean);
        }


    }

    public synchronized void clear() {
        mGiftData.clear();
        if (mRoomGiftLayout != null) mRoomGiftLayout.clearAnimation();
    }

    public synchronized void clearAllData() {
        onDestory = true;
        mGiftData.clear();
        if (mRoomGiftLayout != null) mRoomGiftLayout.clearAnimation();

    }

}
