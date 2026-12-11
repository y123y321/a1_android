package com.hn.library.view.edit;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

import androidx.annotation.DrawableRes;
import androidx.appcompat.widget.AppCompatTextView;

import android.util.AttributeSet;

/**
 */

public class HnSkinCenterTextView extends AppCompatTextView {


    public HnSkinCenterTextView(Context context) {
        this(context, null);
    }

    public HnSkinCenterTextView(Context context, AttributeSet attrs) {
        this(context, attrs, android.R.attr.textViewStyle);
    }

    public HnSkinCenterTextView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);

    }

    @Override
    protected void onDraw(Canvas canvas) {
        // 获取TextView的Drawable对象，返回的数组长度应该是4，对应左上右下
        Drawable[] drawables = getCompoundDrawables();
        if (drawables != null) {
            if (drawables[0] != null) {
                Drawable drawable = drawables[0];
                // 当左边Drawable的不为空时，测量要绘制文本的宽度
                float textWidth = getPaint().measureText(getText().toString());
                int drawablePadding = getCompoundDrawablePadding();
                int drawableWidth = drawable.getIntrinsicWidth();
                // 计算总宽度（文本宽度 + drawablePadding + drawableWidth）
                float bodyWidth = textWidth + drawablePadding + drawableWidth;
                // 移动画布开始绘制的X轴
                canvas.translate((getWidth() - bodyWidth) / 2, 0);
            } else if ((drawables[1]) != null) {
                Drawable drawable = drawables[1];
                // 否则如果上边的Drawable不为空时，获取文本的高度
                Rect rect = new Rect();
                getPaint().getTextBounds(getText().toString(), 0, getText().toString().length(), rect);
                float textHeight = rect.height();
                int drawablePadding = getCompoundDrawablePadding();
                int drawableHeight = drawable.getIntrinsicHeight();
                // 计算总高度（文本高度 + drawablePadding + drawableHeight）
                float bodyHeight = textHeight + drawablePadding + drawableHeight;
                // 移动画布开始绘制的Y轴
                canvas.translate(0, (getHeight() - bodyHeight) / 2);
            }
        }
        super.onDraw(canvas);
    }

    public void setLeftDrawable(@DrawableRes int leftRes) {
        setCompoundDrawablesWithIntrinsicBounds(leftRes, 0, 0, 0);
    }

    public void setTopDrawable(@DrawableRes int leftRes) {
        setCompoundDrawablesWithIntrinsicBounds(0, leftRes, 0, 0);
    }

    public void setRightDrawable(@DrawableRes int leftRes) {
        setCompoundDrawablesWithIntrinsicBounds(0, 0, leftRes, 0);
    }
}
