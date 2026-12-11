package com.hn.library.view.text;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;

public class LinearGradientFontSpan extends ReplacementSpan {
    private int mSize;
    private int mode;

    private String color0, color1;

    public LinearGradientFontSpan(int mode) {
        this.mode = mode;
    }

    public LinearGradientFontSpan(int mode,String color0,String color1) {
        this.mode = mode;
        this.color0 = color0;
        this.color1 = color1;
    }

    @Override
    public int getSize(Paint paint, CharSequence text, int start, int end, Paint.FontMetricsInt fm) {
        mSize = Math.round(paint.measureText(text, start, end));
        //这段不可以去掉，字体高度没设置，可能出现draw（）方法没有被调用，如果你调用SpannableStringBuilder后append一个字符串，效果也是会出来，下面这段就不需要了
        // 原因详见https://stackoverflow.com/questions/20069537/replacementspans-draw-method-isnt-called
        Paint.FontMetricsInt metrics = paint.getFontMetricsInt();
        if (fm != null) {
            fm.top = metrics.top;
            fm.ascent = metrics.ascent;
            fm.descent = metrics.descent;
            fm.bottom = metrics.bottom;
        }
        return mSize;
    }

    @Override
    public void draw(Canvas canvas, CharSequence text, int start, int end, float x, int top, int y, int bottom, Paint paint) {
        try {
            float rrr = paint.descent() - paint.ascent();
            LinearGradient lg = null;
            if(mode == 0){//上下渐变
                if (!TextUtils.isEmpty(color0) && !TextUtils.isEmpty(color1)){
                    lg = new LinearGradient(0, 0, 0, paint.descent() - paint.ascent(),
                            Color.parseColor(color0),
                            Color.parseColor(color1),
                            Shader.TileMode.REPEAT); //从上到下渐变
                }else {
                    lg = new LinearGradient(0, 0, 0, paint.descent() - paint.ascent(),
                            Color.parseColor("#FFC7F5"),
                            Color.parseColor("#FFEAFE"),
                            Shader.TileMode.REPEAT); //从上到下渐变
                }
            }else{//左右渐变

//            lg = new LinearGradient(0, 0, mSize, 0,
//                    new int[] { 0xffff0000, 0xffffffff, 0xff00ff00 },
//                    new float[] { 0,0.5f, 0.8f},
//                    Shader.TileMode.REPEAT); //从左到右渐变

                //lg = new LinearGradient(paint.descent() - paint.ascent(),0,0,0,new int[]{Color.RED,Color.BLACK,Color.YELLOW},new float[]{0,0.5f,1}, Shader.TileMode.REPEAT);

                lg = new LinearGradient(mSize,0,0,0,new int[]{Color.RED,Color.BLACK,Color.YELLOW},new float[]{0,0.5f,1}, Shader.TileMode.REPEAT);
            }
            paint.setShader(lg);
            canvas.drawText(text, start, end, x, y, paint);//绘制文字
        }catch (Exception e){

        }
    }
}