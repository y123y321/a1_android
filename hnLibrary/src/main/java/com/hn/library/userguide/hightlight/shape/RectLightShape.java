package com.hn.library.userguide.hightlight.shape;

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

import com.hn.library.userguide.hightlight.HighLight;


/**
 * Edited by isanwenyu@163.com 16/10/26.
 */
public class RectLightShape extends BaseLightShape {

    private float rx = 6; //The x-radius of the oval used to round the corners
    private float ry = 6; //The y-radius of the oval used to round the corners

    public RectLightShape() {
        super();
    }

    /**
     * @param dx         水平方向偏移
     * @param dy         垂直方向偏移
     * @param blurRadius 模糊半径 默认15px 0不模糊
     * @param rx         The x-radius of the oval used to round the corners,default 6px.
     * @param ry         The y-radius of the oval used to round the corners,default 6px.
     */
    public RectLightShape(float dx, float dy, float blurRadius, float rx, float ry) {
        super(dx, dy, blurRadius);
        this.rx = rx;
        this.ry = ry;
    }

    public RectLightShape(float dx, float dy, float blurRadius) {
        super(dx, dy, blurRadius);
    }

    public RectLightShape(float dx, float dy) {
        super(dx, dy);
    }

    @Override
    protected void drawShape(Bitmap bitmap, HighLight.ViewPosInfo viewPosInfo) {
        Canvas canvas = new Canvas(bitmap);
        Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        paint.setDither(true);
        paint.setAntiAlias(true);
        if (blurRadius > 0) {
            paint.setMaskFilter(new BlurMaskFilter(blurRadius, BlurMaskFilter.Blur.SOLID));
        }
        canvas.drawRoundRect(viewPosInfo.rectF, rx, ry, paint);


      /*  Paint paint2 = new Paint();
        paint2.setColor(Color.WHITE);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(5);
        paint2.setPathEffect(new DashPathEffect(new float[]{10, 10}, 0));
        RectF rectF = viewPosInfo.rectF;
        rectF.bottom = rectF.bottom + 7;
        rectF.top = rectF.top - 7;
        rectF.left = rectF.left - 7;
        rectF.right = rectF.right + 7;
        canvas.drawRoundRect(rectF, rx, ry, paint2);*/
    }

    @Override
    protected void resetRectF4Shape(RectF viewPosInfoRectF, float dx, float dy) {
        viewPosInfoRectF.inset(dx, dy);
    }
}
