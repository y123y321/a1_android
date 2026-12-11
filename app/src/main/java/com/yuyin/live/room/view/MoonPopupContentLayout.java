package com.yuyin.live.room.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.LinearLayout;

import com.yuyin.live.R;

/** Draws the activity panel background without letting bitmap intrinsic size affect measurement. */
public class MoonPopupContentLayout extends LinearLayout {
    private final Drawable panelBackground;

    public MoonPopupContentLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        panelBackground = context.getResources().getDrawable(R.drawable.moon_popup_bg);
        setWillNotDraw(false);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        panelBackground.setBounds(0, 0, getWidth(), getHeight());
        panelBackground.draw(canvas);
        super.onDraw(canvas);
    }
}
