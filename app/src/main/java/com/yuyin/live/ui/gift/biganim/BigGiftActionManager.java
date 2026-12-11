package com.yuyin.live.ui.gift.biganim;


import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;

import com.hn.library.config.HnConstants;
import com.hn.library.control.HnUserControl;
import com.orhanobut.hawk.Hawk;


import java.util.concurrent.CopyOnWriteArrayList;

/**
 * 类描述：大礼物 -- 管理
 * 修改备注：
 * Version:  1.0.0
 */
public class BigGiftActionManager implements BigGiftActionInter {

    public BigGiftChannel channels;

    public CopyOnWriteArrayList<HnBigGiftBean> danEntities = new CopyOnWriteArrayList<>();
    private String TAG = "SynchActionManager";

    @Override
    public void addDanmu(Object dan) {
        if (Hawk.get(HnConstants.Setting.APP_In_Background, false)) {
            return;
        }
        if (HnUserControl.getInstance().isMe(((HnBigGiftBean) dan).getSendUserId())) {
            danEntities.add(0, (HnBigGiftBean) dan);
        } else {
            danEntities.add((HnBigGiftBean) dan);
        }
        looperDan();
    }

    @Override
    public void pollDanmu() {
        looperDan();
    }

    public void addChannel(BigGiftChannel channel) {
        this.channels = channel;
    }

    public BigGiftActionManager() {
    }

    private int POLL_GIFT = 1;
    private int FINISH_GIFT = 2;
    private long playingGeneration;

    public void looperDan() {
        if (channels != null) {
            Message receive = handler.obtainMessage();
            receive.what = POLL_GIFT;
            handler.sendMessage(receive);
        }
    }

    @SuppressLint("HandlerLeak")
    Handler handler = new Handler() {
        @Override
        public void handleMessage(Message msg) {
            if (channels != null)
                if (msg.what == POLL_GIFT) {
                    if (!channels.getIsRunning() && danEntities.size() > 0) {
                        HnBigGiftBean next = danEntities.remove(0);
                        playingGeneration = channels.startBigGiftAnimation2(next, new BigGiftPlayListener() {
                            @Override
                            public void onPlayBegin() {
                            }

                            @Override
                            public void onPlayFInish() {
                            }

                            @Override
                            public void onPlayFinish(long generation) {
                                Message finish = handler.obtainMessage(FINISH_GIFT, Long.valueOf(generation));
                                handler.sendMessage(finish);
                            }
                        });
                    }
                } else if (FINISH_GIFT == msg.what) {
                    long finishedGeneration = msg.obj instanceof Long ? (Long) msg.obj : 0L;
                    if (finishedGeneration != playingGeneration) return;
                    playingGeneration = 0L;
                    channels.isRunning = false;
                    //查看队列中是否还有大礼物未播放
                    if (danEntities != null && danEntities.size() > 0) {
                        Message receive = handler.obtainMessage();
                        receive.what = POLL_GIFT;
                        handler.sendMessage(receive);
                    }
                }

            super.handleMessage(msg);
        }
    };


    /**
     * 清除大礼物动画以及数据
     */
    public void clearAll() {
        clearAll(false);
    }

    /**
     * 清除大礼物动画以及数据
     *
     * @param isUnregisterEventBus 是否注销事件监听
     */
    public void clearAll(boolean isUnregisterEventBus) {
        handler.removeMessages(POLL_GIFT);
        handler.removeMessages(FINISH_GIFT);
        if (channels != null) {
            channels.cancelCurrentSession();
            if (isUnregisterEventBus) {
                channels.unregisterEventBus();
            }
        }
        if (danEntities != null) {
            danEntities.clear();
        }
        playingGeneration = 0L;
    }
}
