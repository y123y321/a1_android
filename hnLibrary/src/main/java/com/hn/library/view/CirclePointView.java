package com.hn.library.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

import com.hn.library.R;
import com.hn.library.utils.HnUtils;

import static android.graphics.Paint.ANTI_ALIAS_FLAG;

public class CirclePointView extends View {

    private Paint circlePaint;
    private Paint borderPaint;
    private float borderWidth = 0;

    public CirclePointView(Context context) {
        this(context,null);
    }

    public CirclePointView(Context context, @Nullable AttributeSet attrs) {
        this(context,attrs,-1);
    }

    public CirclePointView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context,attrs);
    }

    private void init(Context context, AttributeSet attrs){
        TypedArray ta = context.obtainStyledAttributes(attrs, R.styleable.CirclePointView);
        int circleColor = ta.getColor(R.styleable.CirclePointView_cp_circleColor, Color.GREEN);
        int borderColor = ta.getColor(R.styleable.CirclePointView_cp_borderColor,Color.WHITE);
        borderWidth = ta.getFloat(R.styleable.CirclePointView_cp_borderWidth, HnUtils.dip2px(context, 1.0f));
        ta.recycle();

        circlePaint = new Paint(ANTI_ALIAS_FLAG);
        circlePaint.setColor(circleColor);
        circlePaint.setAntiAlias(true);
        circlePaint.setDither(true);
        circlePaint.setStyle(Paint.Style.FILL);

        borderPaint = new Paint(ANTI_ALIAS_FLAG);
        borderPaint.setColor(borderColor);
        borderPaint.setAntiAlias(true);
        borderPaint.setDither(true);
        borderPaint.setStyle(Paint.Style.FILL);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle((float) getWidth() / 2,(float) getHeight() / 2,(float) getWidth() / 2, borderPaint);
        canvas.drawCircle((float) getWidth() / 2,(float) getHeight() / 2, (getWidth() - borderWidth) / 2, circlePaint);
    }
}
