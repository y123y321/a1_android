package com.hn.library.userguide.hightlight.position;

import android.graphics.RectF;

import com.hn.library.userguide.hightlight.HighLight;


/**
 */
public class OnBottomPosCallback extends OnBaseCallback {
    private float left = 0;

    public OnBottomPosCallback() {
    }

    public OnBottomPosCallback(float offset) {
        super(offset);
    }

    public OnBottomPosCallback(float offset, float left) {
        super(offset);
        this.left = left;
    }

    @Override
    public void getPosition(float rightMargin, float bottomMargin, RectF rectF, HighLight.MarginInfo marginInfo) {
        marginInfo.rightMargin =rectF.width() * left;
        marginInfo.topMargin = rectF.top + rectF.height() + offset;
    }

}
