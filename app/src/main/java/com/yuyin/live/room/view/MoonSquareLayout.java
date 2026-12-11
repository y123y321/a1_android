package com.yuyin.live.room.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/** Keeps a GridView item square while preserving FrameLayout gravity for its children. */
public class MoonSquareLayout extends FrameLayout {
    public MoonSquareLayout(Context context) {
        super(context);
    }

    public MoonSquareLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public MoonSquareLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int width = MeasureSpec.getSize(widthMeasureSpec);
        if (width <= 0) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            return;
        }
        int squareSpec = MeasureSpec.makeMeasureSpec(width, MeasureSpec.EXACTLY);
        super.onMeasure(squareSpec, squareSpec);
        setMeasuredDimension(width, width);
    }
}
