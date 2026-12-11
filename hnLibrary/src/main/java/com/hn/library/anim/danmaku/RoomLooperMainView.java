package com.hn.library.anim.danmaku;

import android.content.Context;
import android.util.AttributeSet;


/**
 */
public abstract class RoomLooperMainView<T> extends RoomLooperView<T>
{
    public RoomLooperMainView(Context context, AttributeSet attrs)
    {
        super(context, attrs);
    }

    public RoomLooperMainView(Context context)
    {
        super(context);
    }

    @Override
    protected final ISDLooper createLooper()
    {
        return new SDSimpleLooper();
    }
}
