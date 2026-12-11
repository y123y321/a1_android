package com.yuyin.live.floatingview;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;

import com.hn.library.utils.HnToastUtils;
import com.yalantis.ucrop.util.DensityUtil;
import com.yuyin.live.floatingview.utils.SystemUtils;


/**
 * @ClassName FloatingMagnetView
 * @Description 磁力吸附悬浮窗
 * @Author Yunpeng Li
 * @Creation 2018/3/15 下午5:02
 * @Mender Yunpeng Li
 * @Modification 2018/3/15 下午5:02
 */
public class FloatingMagnetView extends FrameLayout {

    protected String mRoomId;
    public static final int MARGIN_EDGE = 13;
    private float mOriginalRawX;
    private float mOriginalRawY;
    private float mOriginalX;
    private float mOriginalY;
    protected OnFloatClickListener mOnFloatClickListener;
    private static final int TOUCH_TIME_THRESHOLD = 500;
    private static final int TOUCH_MOVE_THRESHOLD_DP = 10;
    private long mLastTouchDownTime;
    protected MoveAnimator mMoveAnimator;
    protected int mScreenWidth;
    private int mScreenHeight;
    private int mStatusBarHeight;
    private int bottomTabHeight;

    protected OnFloatCallClickListener onFloatCallClickListener;

    public void setOnFloatCallClickListener(OnFloatCallClickListener onFloatCallClickListener) {
        this.onFloatCallClickListener = onFloatCallClickListener;
    }

    public void setOnFloatClickListener(OnFloatClickListener mOnFloatClickListener) {
        this.mOnFloatClickListener = mOnFloatClickListener;
    }

    public void removeOnFloatClickListener() {
        this.mOnFloatClickListener = null;
    }

    public FloatingMagnetView(Context context) {
        this(context, null);
    }

    public FloatingMagnetView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public FloatingMagnetView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        mMoveAnimator = new MoveAnimator();
        mStatusBarHeight = SystemUtils.getStatusBarHeight(getContext());
        bottomTabHeight = DensityUtil.dip2px(getContext(), 52);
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
                mMoveAnimator.stop();
                break;
            case MotionEvent.ACTION_MOVE:
                setX(mOriginalX + event.getRawX() - mOriginalRawX);
                // 限制不可超出屏幕高度
                float desY = mOriginalY + event.getRawY() - mOriginalRawY;
                if (desY < mStatusBarHeight) desY = mStatusBarHeight;
                if (desY > mScreenHeight + mStatusBarHeight - getHeight() - bottomTabHeight) {
                    desY = mScreenHeight + mStatusBarHeight - getHeight() - bottomTabHeight;
                }
                setY(desY);
                break;
            case MotionEvent.ACTION_UP:
                moveToEdge();
                if (isOnClickEvent(event)) {
                    performClick();
                }
                break;
        }
        return true;
    }

    @Override
    public boolean performClick() {
        super.performClick();
        dealClickEvent();
        return true;
    }

    protected void dealClickEvent() {
        if (mOnFloatClickListener != null) {
            mOnFloatClickListener.onClickFloat(mRoomId);
        }
        if (onFloatCallClickListener != null) {
            onFloatCallClickListener.onCallClick();
        }
    }

    protected boolean isOnClickEvent(MotionEvent event) {
        if (event == null) {
            return false;
        }
        int touchMoveThreshold = DensityUtil.dip2px(getContext(), TOUCH_MOVE_THRESHOLD_DP);
        return System.currentTimeMillis() - mLastTouchDownTime < TOUCH_TIME_THRESHOLD
                && Math.abs(event.getRawX() - mOriginalRawX) < touchMoveThreshold
                && Math.abs(event.getRawY() - mOriginalRawY) < touchMoveThreshold;
    }


    protected void updateSize() {
        mScreenWidth = (SystemUtils.getScreenWidth(getContext()) - this.getWidth());
        mScreenHeight = SystemUtils.getScreenHeight(getContext());
    }

    public void moveToEdge() {
        float moveDistance = isNearestLeft() ? MARGIN_EDGE : mScreenWidth - MARGIN_EDGE;
        mMoveAnimator.start(moveDistance, getY());
    }

    protected boolean isNearestLeft() {
        int middle = mScreenWidth / 2;
        return getX() < middle;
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
