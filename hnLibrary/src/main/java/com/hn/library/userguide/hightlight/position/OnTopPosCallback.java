package com.hn.library.userguide.hightlight.position;

import android.graphics.RectF;

import com.hn.library.userguide.hightlight.HighLight;


/**
 */
public class OnTopPosCallback extends OnBaseCallback {
    private float left = 1;

    public OnTopPosCallback() {
    }

    public OnTopPosCallback(float left) {
        this.left = left;
    }


    public OnTopPosCallback(int offset) {
        super(offset);
    }

    public OnTopPosCallback(int offset, float left) {
        super(offset);
        this.left = left;
    }

    @Override
    public void getPosition(float rightMargin, float bottomMargin, RectF rectF, HighLight.MarginInfo marginInfo) {
        marginInfo.leftMargin = (float) (rectF.left + (rectF.width() * left));
        marginInfo.bottomMargin = bottomMargin + rectF.height() + offset;
    }
}
