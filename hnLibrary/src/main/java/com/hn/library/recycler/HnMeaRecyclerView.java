package com.hn.library.recycler;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;

/**
 */

public class HnMeaRecyclerView extends RecyclerView {
    public HnMeaRecyclerView(Context context) {
        super(context);
    }

    public HnMeaRecyclerView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public HnMeaRecyclerView(Context context, @Nullable AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    @Override
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int expandSpec = MeasureSpec.makeMeasureSpec(
                Integer.MAX_VALUE >> 2, MeasureSpec.AT_MOST);
        super.onMeasure(widthMeasureSpec, expandSpec);
    }

    @Override
    public void onDraw(Canvas c) {
        super.onDraw(c);
    }

    @Override
    protected void onDetachedFromWindow() {
        // Do not keep an independent hardware layer after a room window is gone.
        setLayerType(View.LAYER_TYPE_NONE, null);
        super.onDetachedFromWindow();
    }


}
