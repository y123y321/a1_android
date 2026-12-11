package com.hn.library.userguide.hightlight.position;

import android.graphics.RectF;

import com.hn.library.userguide.hightlight.HighLight;


/**
 */
public class OnLeftPosCallback extends OnBaseCallback {
    private int top;

    public OnLeftPosCallback() {
    }

    public OnLeftPosCallback(int top) {
        this.top = top;
    }

    public OnLeftPosCallback(float offset) {
        super(offset);
    }

    public OnLeftPosCallback(float offset, int top) {
        super(offset);
        this.top = top;
    }

    @Override
    public void getPosition(float rightMargin, float bottomMargin, RectF rectF, HighLight.MarginInfo marginInfo) {
        marginInfo.rightMargin = rightMargin + rectF.width() + offset;
//        marginInfo.topMargin =80 ;
//                marginInfo.topMargin = rectF.top + ( rectF.width()*top);
//        marginInfo.topMargin =offset ;
    }
}
