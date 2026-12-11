package com.hn.library.view.image;

import android.content.Context;
import android.graphics.Canvas;
import androidx.annotation.Nullable;
import android.util.AttributeSet;

/**
 */

public class HnImageView extends androidx.appcompat.widget.AppCompatImageView {
    public HnImageView(Context context) {
        super(context);
    }

    public HnImageView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public HnImageView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }
    @Override
    protected void onDraw(Canvas canvas) {
        try {
            super.onDraw(canvas);
        } catch (Exception e) {
        }
    }
}
