package com.hn.library.anim.danmaku;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;

import org.xutils.x;

import java.util.LinkedList;

/**
 */
public abstract class RoomLooperView<T> extends FrameLayout {
    public RoomLooperView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.baseInit();
    }

    public RoomLooperView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.baseInit();
    }

    public RoomLooperView(Context context) {
        super(context);
        this.baseInit();
    }

    private void baseInit() {
        int layoutId = this.onCreateContentView();
        if (layoutId != 0) {
            this.setContentView(layoutId);
        }

        this.onBaseInit();
    }

    protected int onCreateContentView() {
        return 0;
    }

    protected void onBaseInit() {
    }

    public void setContentView(int layoutId) {
        this.removeAllViews();
        LayoutInflater.from(this.getContext()).inflate(layoutId, this, true);
        x.view().inject(this, this);
    }

    public void setContentView(View contentView) {
        this.removeAllViews();
        this.addView(contentView);
        x.view().inject(this, this);
    }

    public void setContentView(View contentView, LayoutParams params) {
        this.removeAllViews();
        this.addView(contentView, params);
        x.view().inject(this, this);
    }

    /**
     * @deprecated
     */
    @Deprecated
    public <V extends View> V find(int id) {
        View view = this.findViewById(id);
        return (V) view;
    }

    /**
     * 默认循环间隔
     */
    private static final long DEFAULT_PERIOD = 1500;

    private ISDLooper mLooper;
    private LinkedList<T> mQueue = new LinkedList<T>();

    protected abstract ISDLooper createLooper();

    /**
     * 返回循环任务触发间隔
     *
     * @return
     */
    protected long getLooperPeriod() {
        return DEFAULT_PERIOD;
    }

    private ISDLooper getLooper() {
        if (mLooper == null) {
            mLooper = createLooper();
        }
        return mLooper;
    }

    /**
     * 获得队列
     *
     * @return
     */
    public final LinkedList<T> getQueue() {
        return mQueue;
    }

    /**
     * 加入队列
     *
     * @param model
     */
    protected final void offerModel(T model) {
        if (model != null) {
            mQueue.offer(model);
        }

        if (!mQueue.isEmpty()) {
            startLooper(getLooperPeriod());
        }
    }

    /**
     * 加入队列
     *
     * @param model
     */
    protected final void addModel(T model) {
        if (model != null) {
            mQueue.offer(model);
        }
    }

    /**
     * 循环任务触发方法
     *
     * @param queue
     */
    protected abstract void onLooperWork(LinkedList<T> queue);

    protected void onAfterLooperWork() {
        if (mQueue.isEmpty()) {
            stopLooper();
        }
    }

    /**
     * 开始循环任务
     *
     * @param period
     */
    protected final void startLooper(long period) {
        if (mQueue.isEmpty()) return;
        if (!getLooper().isRunning()) {
            getLooper().start(period, new Runnable() {

                @Override
                public void run() {
                    onLooperWork(mQueue);
                    onAfterLooperWork();
                }
            });
        }
    }

    /**
     * 停止循环任务
     */
    protected final void stopLooper() {
        getLooper().stop();
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopLooper();
    }
}
