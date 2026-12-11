package com.yuyin.live.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/**
 * 可禁止滑动的RecyclerView
 */
public class NoScrollRecyclerView extends RecyclerView {

    private boolean noScroll = false;

    public void setNoScroll(boolean noScroll){
        this.noScroll = noScroll;
    }

    public NoScrollRecyclerView(@NonNull Context context) {
        super(context);
    }

    public NoScrollRecyclerView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public NoScrollRecyclerView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    @Override
    public boolean onTouchEvent(MotionEvent ev) {
        if (noScroll){
            return false;
        }else{
            return super.onTouchEvent(ev);
        }
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent event) {
        if (noScroll){
            return false;
        }else{
            return super.onInterceptTouchEvent(event);
        }
    }

    @Override
    public boolean canScrollVertically(int direction) {
        if (noScroll){
            return false;
        }else{
            return super.canScrollVertically(direction);
        }
    }

    @Override
    public boolean canScrollHorizontally(int direction) {
        if (noScroll){
            return false;
        }else{
            return super.canScrollHorizontally(direction);
        }
    }
}
