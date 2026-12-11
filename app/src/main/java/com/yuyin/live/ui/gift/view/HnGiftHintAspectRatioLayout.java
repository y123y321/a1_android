package com.yuyin.live.ui.gift.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;

/** 按设计稿比例测量盲盒提示容器。 */
public class HnGiftHintAspectRatioLayout extends RelativeLayout {
    private static final float WIDTH_HEIGHT_RATIO = 3.93f;

    public HnGiftHintAspectRatioLayout(Context context) {
        super(context);
    }

    public HnGiftHintAspectRatioLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public HnGiftHintAspectRatioLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int width = MeasureSpec.getSize(widthMeasureSpec);
        if (width <= 0) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            return;
        }
        int height = Math.round(width / WIDTH_HEIGHT_RATIO);
        int exactWidth = MeasureSpec.makeMeasureSpec(width, MeasureSpec.EXACTLY);
        int exactHeight = MeasureSpec.makeMeasureSpec(height, MeasureSpec.EXACTLY);
        super.onMeasure(exactWidth, exactHeight);
    }
}
