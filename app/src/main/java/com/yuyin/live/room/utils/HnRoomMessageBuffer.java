package com.yuyin.live.room.utils;

import com.hn.library.utils.HnLogUtils;
import com.yuyin.live.room.entity.HnRoomPublicChatBean;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.LinkedHashSet;
import java.util.List;

/**
 * 房间消息缓冲区
 * https://blog.csdn.net/qq_38293564/article/details/80798310
 */
public class HnRoomMessageBuffer {

    public static final int ROOM_MESSAGE_BUFFER_TIME = 400;

    private static final String TAG = HnRoomMessageBuffer.class.getSimpleName() + "：";
    private final Object LOCK = HnRoomMessageBuffer.this;

    private OnBufferMessagePollListener listener;
    private int delay_time;
    private LinkedList<MessageBundle> queue;
    // Includes polled bundles until their posted UI callback consumes them.
    private final LinkedHashSet<MessageBundle> pendingPublicUi = new LinkedHashSet<>();
    private MyRunnable mRunnable = new MyRunnable();
    private Thread mThread;
    private boolean isQueueing = false;//队列是否运行中
    private boolean isBak = false;//是否后台运行
    private volatile boolean released = false;

    //添加消息到队列
    public void addDataToBuffer(HnRoomPublicChatBean bean) {
        addDataToBuffer(bean, false);
    }

    public void addDataToBuffer(HnRoomPublicChatBean bean, boolean publicUiQueued) {
        try {
            synchronized (LOCK) {
                if (released || queue == null) {
                    return;
                }
                MessageBundle bundle = new MessageBundle(bean);
                bundle.publicUiQueued = publicUiQueued;
                queue.offer(bundle);
                if (!publicUiQueued) pendingPublicUi.add(bundle);
//            if (isBak) return;
                if (!isQueueing){
                    LOCK.notifyAll();
                }
            }
        }catch (Exception e){}
    }

    //添加消息到队列
    public void addDataToBuffer(List<HnRoomPublicChatBean> list) {
        try {
            synchronized (LOCK) {
                if (released || queue == null) {
                    return;
                }
                MessageBundle bundle = new MessageBundle(list);
                queue.offer(bundle);
                pendingPublicUi.add(bundle);
//            if (isBak) return;
                if (!isQueueing){
                    LOCK.notifyAll();
                }
            }
        }catch (Exception e){}
    }

    public synchronized void setBak(boolean isBak){
        this.isBak = isBak;
    }

    public void publicUiDelivered(MessageBundle bundle) {
        synchronized (LOCK) {
            pendingPublicUi.remove(bundle);
        }
    }

    public List<HnRoomPublicChatBean> snapshotPendingPublicMessages() {
        synchronized (LOCK) {
            List<HnRoomPublicChatBean> messages = new ArrayList<>();
            for (MessageBundle bundle : pendingPublicUi) {
                if (bundle.bean != null) messages.add(bundle.bean);
                else if (bundle.list != null) messages.addAll(bundle.list);
            }
            return messages;
        }
    }

    public void release() {
        Thread thread;
        synchronized (LOCK) {
            if (released) {
                return;
            }
            released = true;
            listener = null;
            isQueueing = false;
            pendingPublicUi.clear();
            if (queue != null) {
                queue.clear();
                queue = null;
            }
            thread = mThread;
            mThread = null;
            LOCK.notifyAll();
        }
        if (thread != null) {
            thread.interrupt();
        }
    }

    private class MyRunnable implements Runnable {
        @Override
        public void run() {
            while (!Thread.currentThread().isInterrupted()) {
                MessageBundle messageBundle = null;
                OnBufferMessagePollListener pollListener = null;
                try {
                    synchronized (LOCK) {
                        while (!released && (queue == null || queue.isEmpty())) {
                            isQueueing = false;
                            LOCK.wait();
                            HnLogUtils.e("", TAG + "LOCK.wait()");
                        }
                        if (released || queue == null) {
                            break;
                        }
                        isQueueing = true;
                        if (delay_time > 0) {
                            LOCK.wait(delay_time);
                        }
                        if (released || queue == null) {
                            break;
                        }
                        messageBundle = queue.poll();
                        pollListener = listener;
                        isQueueing = queue != null && !queue.isEmpty();
                    }
                    if (!released && messageBundle != null && pollListener != null) {
                        pollListener.onPoll(messageBundle);
                        HnLogUtils.e("", TAG + "running------");
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                } catch (Exception e) {
                    HnLogUtils.e("", TAG + e.getMessage());
                }
            }
        }
    }

    public static class Builder {

        private OnBufferMessagePollListener listener;
        private int delay_time;

        public Builder bindListener(OnBufferMessagePollListener listener) {
            this.listener = listener;
            return this;
        }

        public Builder setDelayTime(int delay_time) {
            this.delay_time = delay_time;
            return this;
        }

        public HnRoomMessageBuffer build() {
            return new HnRoomMessageBuffer(this);
        }
    }

    private HnRoomMessageBuffer(Builder builder) {
        this.listener = builder.listener;
        this.delay_time = builder.delay_time;
        queue = new LinkedList<>();
        mThread = new Thread(mRunnable);
        mThread.start();
    }

    public static class MessageBundle {
        public boolean publicUiQueued;
        public HnRoomPublicChatBean bean;
        public List<HnRoomPublicChatBean> list;

        MessageBundle(HnRoomPublicChatBean bean) {
            this.bean = bean;
        }

        MessageBundle(List<HnRoomPublicChatBean> list) {
            if (this.list == null) {
                this.list = new ArrayList<>();
            }
            this.list.clear();
            this.list.addAll(list);
        }
    }

}
