package com.yuyin.live.room.view;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

import com.hn.library.utils.HnDimenUtil;
import com.yuyin.live.floatingview.utils.SystemUtils;

public class HnMoveLFrameLayout extends FrameLayout {
    private float mOriginalRawX;
    private float mOriginalRawY;
    private float mOriginalX;
    private float mOriginalY;
    //    private long mLastTouchDownTime;
    protected int mScreenWidth;
    private int mScreenHeight;
    private int mStatusBarHeight;

    //    private static final int TOUCH_TIME_THRESHOLD = 150;
//    protected OnClickListener mOnFloatClickListener;
    public HnMoveLFrameLayout(Context context) {
        super(context);
    }

    public HnMoveLFrameLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public HnMoveLFrameLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        mStatusBarHeight = SystemUtils.getStatusBarHeight(getContext());
        mScreenHeight = SystemUtils.getScreenHeight(getContext());
        mScreenWidth = (SystemUtils.getScreenWidth(getContext()));
//        setClickable(true);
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
//                mLastTouchDownTime = System.currentTimeMillis();
                break;
            case MotionEvent.ACTION_MOVE:
                float desX = mOriginalX + event.getRawX() - mOriginalRawX;
                if (desX < 32) desX = 32;
                if (desX > mScreenWidth - getWidth() - 32) {
                    desX = mScreenWidth - getWidth() - 32;
                }
                setX(desX);
                // 限制不可超出屏幕高度
                float desY = mOriginalY + event.getRawY() - mOriginalRawY;
                if (desY < 30) desY = 30;
                if (desY > mScreenHeight - getHeight() - mStatusBarHeight - 160) {
                    desY = mScreenHeight - getHeight() - mStatusBarHeight - 160;
                }
                setY(desY);
                break;
            case MotionEvent.ACTION_UP:
                /*if (isOnClickEvent()) {
                    dealClickEvent();
                }*/
                break;
        }
        return true;
    }

    public void setInitPosition(){
        RelativeLayout.LayoutParams params= (RelativeLayout.LayoutParams) getLayoutParams();
        params.topMargin=mScreenHeight -HnDimenUtil.dp2px(getContext(),400) - mStatusBarHeight ;
        params.leftMargin=mScreenWidth - HnDimenUtil.dp2px(getContext(),206) - 32;
    }
/*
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
*/


}
