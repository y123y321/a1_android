package com.hn.library.view.group;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import android.util.AttributeSet;
import android.widget.RelativeLayout;

import com.hn.library.R;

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
public class HnRelativeHeightLayout extends RelativeLayout {
    private float layoutpec = 1;

    public HnRelativeHeightLayout(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        TypedArray typedArray = context.obtainStyledAttributes(attrs, R.styleable.RelativeLayoutHeight);
        layoutpec = typedArray.getFloat(R.styleable.RelativeLayoutHeight_layoutheight, 1);
        typedArray.recycle();
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public HnRelativeHeightLayout(Context context, @Nullable AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        TypedArray typedArray = context.obtainStyledAttributes(attrs, R.styleable.RelativeLayoutHeight);
        layoutpec = typedArray.getFloat(R.styleable.RelativeLayoutHeight_layoutheight, 1);
        typedArray.recycle();
    }


    public HnRelativeHeightLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        TypedArray typedArray = context.obtainStyledAttributes(attrs, R.styleable.RelativeLayoutHeight);
        layoutpec = typedArray.getFloat(R.styleable.RelativeLayoutHeight_layoutheight, 1);
        typedArray.recycle();
    }

    public HnRelativeHeightLayout(Context context) {
        super(context);
    }

    @SuppressWarnings("unused")
    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        setMeasuredDimension(getDefaultSize(0, widthMeasureSpec), getDefaultSize(0, heightMeasureSpec));
        int childWidthSize = getMeasuredWidth();
        int childHeightSize = getMeasuredHeight();

        heightMeasureSpec = MeasureSpec.makeMeasureSpec(childHeightSize, MeasureSpec.EXACTLY);
        widthMeasureSpec = MeasureSpec.makeMeasureSpec((int) (childHeightSize * layoutpec), MeasureSpec.EXACTLY);
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }
}