package com.hn.library.view.swipecards;


import com.hn.library.view.swipecards.utils.ReItemTouchHelper;

import retrofit2.http.PUT;

/**
 * mail: linchen@sogou-inc.com
 */

public class CardSetting {
    public static final int DEFAULT_SHOW_ITEM = 3;

    public static final float DEFAULT_SCALE = 0.1f;

    public static final int DEFAULT_TRANSLATE = 14;

    public static final float DEFAULT_ROTATE_DEGREE = 15f;

    private boolean isCanSwipe = true;
    private OnSwipeCardListener mListener;
    private boolean isLoopScroll = false;//是否循环
    private int bothDistance = 0;//item之间叠加的距离 分母

    public CardSetting(){ }

    public CardSetting(boolean isLoopScroll){
        this.isLoopScroll = isLoopScroll;
    }

    public int getShowCount() {
        return DEFAULT_SHOW_ITEM;
    }

    public float getCardScale() {
        return DEFAULT_SCALE;
    }

    public void setBothDistance(int bothDistance) {
        this.bothDistance = bothDistance;
    }

    public int getCardTranslateDistance() {
        if (bothDistance <= 0){
            return DEFAULT_TRANSLATE;
        }else {
            return bothDistance;
        }
    }

    public float getCardRotateDegree() {
        return DEFAULT_ROTATE_DEGREE;
    }

    public int getSwipeDirection() {
        return ReItemTouchHelper.LEFT | ReItemTouchHelper.RIGHT
                | ReItemTouchHelper.UP | ReItemTouchHelper.DOWN;
    }

    public int couldSwipeOutDirection() {
        if (isCanSwipe) {
            return ReItemTouchHelper.LEFT | ReItemTouchHelper.RIGHT
              /* | ReItemTouchHelper.UP | ReItemTouchHelper.DOWN*/;
        } else {
            return 0;
        }

    }

    public void setIsCanSwipeOutDirection(boolean isCan) {
        this.isCanSwipe = isCan;
    }

    public float getSwipeThreshold() {
        return 0.3f;
    }

    public boolean enableHardWare() {
        return true;
    }

    public boolean isLoopCard() {
        return isLoopScroll;
    }

    public void setLoopScroll(boolean loopScroll) {
        isLoopScroll = loopScroll;
    }

    public int getSwipeOutAnimDuration() {
        return 400;
    }

    public int getStackDirection() {
        return ReItemTouchHelper.UP;
    }

    public void setSwipeListener(OnSwipeCardListener listener) {
        mListener = listener;
    }

    public OnSwipeCardListener getListener() {
        return mListener;
    }
}
