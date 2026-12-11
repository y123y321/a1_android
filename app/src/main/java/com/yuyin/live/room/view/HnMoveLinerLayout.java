package com.yuyin.live.room.view;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;

import com.yuyin.live.floatingview.utils.SystemUtils;

public class HnMoveLinerLayout extends LinearLayout {
    private float mOriginalRawX;
    private float mOriginalRawY;
    private float mOriginalX;
    private float mOriginalY;
    private long mLastTouchDownTime;
//    protected MoveAnimator mMoveAnimator;
    protected int mScreenWidth;
    private int mScreenHeight;
    private int mStatusBarHeight;
    private static final int TOUCH_TIME_THRESHOLD = 150;
    public static final int MARGIN_EDGE = 13;
    protected OnClickListener mOnFloatClickListener;
    public HnMoveLinerLayout(Context context) {
        super(context);
    }

    public HnMoveLinerLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public HnMoveLinerLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
//        mMoveAnimator = new MoveAnimator();
        mStatusBarHeight = SystemUtils.getStatusBarHeight(getContext());
        setClickable(true);
        updateSize();
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (event == null) {
            return false;
        }
        switch (event.getAction()) {
            case MotionEvent.ACTION_DOWN:
                mOriginalX = getX();
                mOriginalY = getY();
                mOriginalRawX = event.getRawX();
                mOriginalRawY = event.getRawY();
                mLastTouchDownTime = System.currentTimeMillis();

                updateSize();
//                mMoveAnimator.stop();
                break;
            case MotionEvent.ACTION_MOVE:
                float desX=mOriginalX + event.getRawX() - mOriginalRawX;
                if (desX <32) desX = 32;
                if (desX > mScreenWidth -32) {
                    desX = mScreenWidth -32;
                }
                setX(desX);
                // 限制不可超出屏幕高度
                float desY = mOriginalY + event.getRawY() - mOriginalRawY;
                if (desY < mStatusBarHeight+60) desY = mStatusBarHeight+60;
                if (desY > mScreenHeight - getHeight() - mStatusBarHeight - 36) {
                    desY = mScreenHeight - getHeight() - mStatusBarHeight - 36;
                }
                setY(desY);
                break;
            case MotionEvent.ACTION_UP:
//                moveToEdge();
                if (isOnClickEvent()) {
                    dealClickEvent();
                }
                break;
        }
        return true;
    }

    public interface OnClickListener {
        void onClick();
    }
    protected void dealClickEvent() {
        if (mOnFloatClickListener != null) {
            mOnFloatClickListener.onClick();
        }
    }

    public void setOnFloatClickListener(OnClickListener mOnFloatClickListener) {
        this.mOnFloatClickListener = mOnFloatClickListener;
    }

    public void removeOnFloatClickListener() {
        this.mOnFloatClickListener = null;
    }
    protected boolean isOnClickEvent() {
        return System.currentTimeMillis() - mLastTouchDownTime < TOUCH_TIME_THRESHOLD;
    }
    protected void updateSize() {
        mScreenWidth = (SystemUtils.getScreenWidth(getContext()) - this.getWidth());
        mScreenHeight = SystemUtils.getScreenHeight(getContext());
    }
    protected boolean isNearestLeft() {
        int middle = mScreenWidth / 2;
        return getX() < middle;
    }
    public void moveToEdge() {
//        float moveDistance = isNearestLeft() ? MARGIN_EDGE : mScreenWidth - MARGIN_EDGE;
//        mMoveAnimator.start(moveDistance, getY());
    }

    protected class MoveAnimator implements Runnable {

        private Handler handler = new Handler(Looper.getMainLooper());
        private float destinationX;
        private float destinationY;
        private long startingTime;

        void start(float x, float y) {
            this.destinationX = x;
            this.destinationY = y;
            startingTime = System.currentTimeMillis();
            handler.post(this);
        }

        @Override
        public void run() {
            if (getRootView() == null || getRootView().getParent() == null) {
                return;
            }
            float progress = Math.min(1, (System.currentTimeMillis() - startingTime) / 400f);
            float deltaX = (destinationX - getX()) * progress;
            float deltaY = (destinationY - getY()) * progress;
            move(deltaX, deltaY);
            if (progress < 1) {
                handler.post(this);
            }
        }

        private void stop() {
            handler.removeCallbacks(this);
        }
    }

    private void move(float deltaX, float deltaY) {

        setX(getX() + deltaX);
        setY(getY() + deltaY);

    }

}
