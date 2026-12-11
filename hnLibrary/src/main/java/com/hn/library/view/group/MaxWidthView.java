package com.hn.library.view.group;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.WindowManager;
import android.widget.FrameLayout;

import com.hn.library.R;

/**
 */

public class MaxWidthView extends FrameLayout {

    private static final float DEFAULT_MAX_RATIO_WITHOUT_ARGU = 0.6f;
    private static final float DEFAULT_MAX_RATIO = 0f;
    private static final float DEFAULT_MAX_DIMEN = 0f;

    private float mMaxRatio = DEFAULT_MAX_RATIO;
    private float mMaxDimen = DEFAULT_MAX_DIMEN;
    private float mMaxWidth = 0;

    public MaxWidthView(Context context) {
        super(context);
        init();
    }

    public MaxWidthView(Context context, AttributeSet attrs) {
        super(context, attrs);
        initAttrs(context, attrs);
        init();
    }

    public MaxWidthView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        initAttrs(context, attrs);
        init();
    }

    private void initAttrs(Context context, AttributeSet attrs) {
        TypedArray a = context.obtainStyledAttributes(attrs,
                R.styleable.MaxHeightView);

        final int count = a.getIndexCount();
        for (int i = 0; i < count; ++i) {
            int attr = a.getIndex(i);
            if(attr == R.styleable.MaxHeightView_mhv_HeightRatio){
                mMaxRatio = a.getFloat(attr, DEFAULT_MAX_RATIO);
            }else if(attr == R.styleable.MaxHeightView_mhv_HeightDimen){
                mMaxDimen = a.getDimension(attr, DEFAULT_MAX_DIMEN);
            }
        }
        a.recycle();
    }

    private void init(){
        if(mMaxDimen <= 0 && mMaxRatio <= 0){
            mMaxWidth = DEFAULT_MAX_RATIO_WITHOUT_ARGU * (float) getScreenWidth(getContext());
        } else if (mMaxDimen <= 0 && mMaxRatio > 0) {
            mMaxWidth = mMaxRatio * (float) getScreenWidth(getContext());
        } else if(mMaxDimen > 0 && mMaxRatio <= 0) {
            mMaxWidth = mMaxDimen;
        } else{
            mMaxWidth = Math.min(mMaxDimen, mMaxRatio * (float) getScreenWidth(getContext()));
        }
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {

        int widthMode = MeasureSpec.getMode(widthMeasureSpec);
        int widthSize = MeasureSpec.getSize(widthMeasureSpec);

        if (widthMode == MeasureSpec.EXACTLY) {
            widthSize = widthSize <= mMaxWidth ? widthSize
                    : (int) mMaxWidth;
        }

        if (widthMode == MeasureSpec.UNSPECIFIED) {
            widthSize = widthSize <= mMaxWidth ? widthSize
                    : (int) mMaxWidth;
        }
        if (widthMode == MeasureSpec.AT_MOST) {
            widthSize = widthSize <= mMaxWidth ? widthSize
                    : (int) mMaxWidth;
        }
        int maxWidthMeasureSpec = MeasureSpec.makeMeasureSpec(widthSize,
                widthMode);
        super.onMeasure(maxWidthMeasureSpec, heightMeasureSpec);
    }

    private int getScreenWidth(Context context) {
        WindowManager wm = (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
        return wm.getDefaultDisplay().getWidth();
    }

}
