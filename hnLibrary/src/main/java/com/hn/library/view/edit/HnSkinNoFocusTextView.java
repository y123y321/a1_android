package com.hn.library.view.edit;

import android.content.Context;
import androidx.annotation.DrawableRes;
import android.util.AttributeSet;
import android.widget.TextView;

/**
 * 创建时间：2017/9/29 13:30
 * 修改人：Kevin
 * 修改时间：2017/9/29 13:30
 * 修改备注：
 * Version:  1.0.0
 */
public class HnSkinNoFocusTextView extends TextView {
    public HnSkinNoFocusTextView(Context context) {
        super(context);
    }

    public HnSkinNoFocusTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public HnSkinNoFocusTextView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public void setLeftDrawable(@DrawableRes int leftRes) {
        setCompoundDrawablesWithIntrinsicBounds(leftRes, 0, 0, 0);
    }

    public void setRightDrawable(@DrawableRes int rightRes) {
        setCompoundDrawablesWithIntrinsicBounds(0, 0, rightRes, 0);
    }

    public void setTopDrawable(@DrawableRes int topRes) {
        setCompoundDrawablesWithIntrinsicBounds(0, topRes, 0, 0);
    }

    public void setBottomDrawable(@DrawableRes int bottomRes) {
        setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, bottomRes);
    }

    public void changeState(@DrawableRes int bottomRes, int color) {
        setCompoundDrawablesWithIntrinsicBounds(0, bottomRes, 0, 0);
        setTextColor(color);
    }
}

