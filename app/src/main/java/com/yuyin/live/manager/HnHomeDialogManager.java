package com.yuyin.live.manager;

import com.yuyin.live.model.HnHomeDialogModel;

import java.util.LinkedList;

public final class HnHomeDialogManager {

    public static final HnHomeDialogManager INSTANCE;

    static {
        INSTANCE = new HnHomeDialogManager();
    }

    private LinkedList<HnHomeDialogModel> mQueue;
    boolean isShow;

    private HnHomeDialogManager() {
        mQueue = new LinkedList<>();
        isShow = false;
    }

    public void enqueue(HnHomeDialogModel model) {
        if (mQueue != null) {
            mQueue.offer(model);
        }
    }

    public HnHomeDialogModel handle() {
        if (mQueue != null && !mQueue.isEmpty()) {
            return mQueue.poll();
        }
        return null;
    }

}
