package com.hn.library.view.viewpager;

import android.content.Context;
import androidx.annotation.Nullable;

import android.util.AttributeSet;

/**
 */

public class HnMeaViewPager extends SafeViewPager {
    public HnMeaViewPager(Context context) {
        super(context);
    }

    public HnMeaViewPager(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }


    @Override
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int expandSpec = MeasureSpec.makeMeasureSpec(
                Integer.MAX_VALUE >> 2, MeasureSpec.AT_MOST);
        super.onMeasure(widthMeasureSpec, expandSpec);
    }


}
