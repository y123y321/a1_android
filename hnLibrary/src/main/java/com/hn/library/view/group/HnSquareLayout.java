package com.hn.library.view.group;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;

/**
 * Copyright (C) 2016,  All rights reserved.
 * 项目名称：V_Times
 * 类描述： 自定义布局宽度和高度一样
 * 创建人：Kevin
 * 创建时间：2016/8/18 9:26
 * 修改人：Kevin
 * 修改时间：2016/8/18 9:26
 * 修改备注：
 * Version:  1.0.0
 */
public class HnSquareLayout extends RelativeLayout {
    public HnSquareLayout(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    public HnSquareLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public HnSquareLayout(Context context) {
        super(context);
    }

    @SuppressWarnings("unused")
    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        setMeasuredDimension(getDefaultSize(0, widthMeasureSpec), getDefaultSize(0, heightMeasureSpec));

        int childWidthSize = getMeasuredWidth();
        int childHeightSize = getMeasuredHeight();
        //高度和宽度一样
        heightMeasureSpec = widthMeasureSpec = MeasureSpec.makeMeasureSpec(childWidthSize, MeasureSpec.EXACTLY);
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }
}