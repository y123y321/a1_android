package com.yuyin.live.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;

import com.hn.library.view.viewpager.SafeViewPager;

/**
 * 可禁止滑动的ViewPager
 */
public class NoScrollViewPager extends SafeViewPager {

    private boolean noScroll = false;

    public void setNoScroll(boolean noScroll){
        this.noScroll = noScroll;
    }

    public NoScrollViewPager(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override
    public boolean onTouchEvent(MotionEvent ev) {
        if (noScroll){
            return false;
        }else{
            try {
                return super.onTouchEvent(ev);
            } catch (IllegalArgumentException e) {
                return false;
            }
        }
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent event) {
        if (noScroll){
            return false;
        }else{
            try {
                return super.onInterceptTouchEvent(event);
            } catch (IllegalArgumentException e) {
                return false;
            }
        }
    }

}
