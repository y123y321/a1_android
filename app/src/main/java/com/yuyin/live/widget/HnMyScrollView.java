package com.yuyin.live.widget;

import android.content.Context;
import android.util.AttributeSet;

import androidx.core.widget.NestedScrollView;

public class HnMyScrollView extends NestedScrollView {
    private OnScrollChanged mOnScrollChanged;
    public HnMyScrollView(Context context) {
        this(context, null);
    }
    public HnMyScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
    public HnMyScrollView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }
    @Override
    protected void onScrollChanged(int l, int t, int oldl, int oldt) {
        super.onScrollChanged(l, t, oldl, oldt);
        if (mOnScrollChanged != null) {
            mOnScrollChanged.onScroll(l, t, oldl, oldt);
        }
    }
    public void setOnScrollChanged(OnScrollChanged onScrollChanged) {
        this.mOnScrollChanged = onScrollChanged;
    }
    public interface OnScrollChanged {
        void onScroll(int l, int t, int oldl, int oldt);
    }
}
