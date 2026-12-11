package com.hn.library.userguide.hightlight.position;

import android.graphics.RectF;

import com.hn.library.userguide.hightlight.HighLight;


/**
 */
public class OnRightPosCallback extends OnBaseCallback {
    private float top;
    public OnRightPosCallback() {
    }

    public OnRightPosCallback(float offset) {
        super(offset);
    }
    public OnRightPosCallback(float offset,float top) {
        super(offset);
        this.top=top;
    }

    @Override
    public void getPosition(float rightMargin, float bottomMargin, RectF rectF, HighLight.MarginInfo marginInfo) {
        marginInfo.leftMargin = rectF.right + offset;
        marginInfo.topMargin = rectF.top+top;
    }
}
