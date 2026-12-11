package com.hn.library.anim.danmaku;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.HorizontalScrollView;

/**
 */

public class CustomHorizontalScrollView extends HorizontalScrollView
{
    public CustomHorizontalScrollView(Context context)
    {
        super(context);
    }

    public CustomHorizontalScrollView(Context context, AttributeSet attrs)
    {
        super(context, attrs);
    }

    public CustomHorizontalScrollView(Context context, AttributeSet attrs, int defStyleAttr)
    {
        super(context, attrs, defStyleAttr);
    }

    @Override
    public boolean onTouchEvent(MotionEvent ev)
    {
        super.onTouchEvent(ev);
        return false;
    }
}
