package com.yuyin.live.room.manager;


import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;

import com.hn.library.config.HnConstants;
import com.orhanobut.hawk.Hawk;
import com.yuyin.live.ui.gift.biganim.BigGiftActionInter;
import com.yuyin.live.ui.gift.biganim.BigGiftPlayListener;
import com.yuyin.live.room.entity.HnBlindAnimBean;
import com.yuyin.live.room.view.RoomBlindAnimLayout;

import java.util.LinkedList;
import java.util.Queue;

/**
 * 类描述：大礼物 -- 管理
 * 修改备注：
 * Version:  1.0.0
 */
public class TtRoomBlindAnimManager implements BigGiftActionInter {

    public RoomBlindAnimLayout channels;

    public Queue<HnBlindAnimBean> danEntities = new LinkedList<>();

    @Override
    public void addDanmu(Object dan) {
        if(Hawk.get(HnConstants.Setting.APP_In_Background,false)){
            return;
        }
        danEntities.add((HnBlindAnimBean) dan);
        looperDan();
    }

    @Override
    public void pollDanmu() {
        looperDan();
    }

    public void addChannel(RoomBlindAnimLayout channel) {
        this.channels = channel;
    }

    public TtRoomBlindAnimManager() {

    }

    private int POLL_GIFT = 1;
    private int FINISH_GIFT = 2;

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

            if (msg.what == POLL_GIFT) {
                if (!channels.getIsRunning() && danEntities.size() > 0) {
                    channels.startBigGiftAnimation( danEntities.poll(), new BigGiftPlayListener() {
                        @Override
                        public void onPlayBegin() {
//                            HnLogUtils.i(TAG, "大动画播放开始:" + danEntities.size());
                        }

                        @Override
                        public void onPlayFInish() {
                            handler.sendEmptyMessage(FINISH_GIFT);
                        }
                    });
                }
            } else if (FINISH_GIFT == msg.what) {
                //播放完之后清除视图
                channels.isRunning = false;
                channels.clearChildView();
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
        handler.removeMessages(POLL_GIFT);
        handler.removeMessages(FINISH_GIFT);
        if (channels != null) {
            channels.isRunning = false;
            channels.clearChildView();
        }
        if (danEntities != null) {
            danEntities.clear();
        }
    }
}
