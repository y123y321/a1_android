package com.hn.library.banner.mzbanner.transformer;

import androidx.viewpager.widget.ViewPager;
import android.view.View;

/**
 * 重叠效果
 */
public class PageTransformerOverlap implements ViewPager.PageTransformer  {
    private float mMaxScale = 0.75f;

    public PageTransformerOverlap() {
    }
    public PageTransformerOverlap(float maxRotation) {
        setMaxAlpha(maxRotation);
    }

    public void touch2Left(View view, float position) {



    }
    @Override
    public void transformPage(View view, float position) {
        if (position < -1 || position >=1) {
            other(view, position);
        } else if (position < 1) {
            if (position > -1 && position < 0.0f) {
                // [-1,0]
                touch2Left(view, position);
            } else if (position >= 0.0f && position < 1.0f) {
                // (0,1]
                touch2Right(view, position);
            }
        }
    }
    public void touch2Right(View view, float position) {
        float scaleFactor = mMaxScale+ (1 - mMaxScale) * (1 - Math.abs(position));
        view.setScaleX(scaleFactor);
        view.setScaleY(scaleFactor);
        view.setAlpha(1-position);
        view.setTranslationX(view.getMeasuredWidth() * -position);

    }

    public void other(View view, float position) {
        //view.setScaleX(mMaxScale);
       // view.setScaleY(mMaxScale);
    }

    public void setMaxAlpha(float mMaxScale) {
        if (mMaxScale >= 0.0f && mMaxScale <= 1.0f) {
            this.mMaxScale = mMaxScale;
        }
    }

}