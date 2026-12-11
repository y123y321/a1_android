package com.yuyin.live.room.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;

/** Root layout that draws the refresh state without affecting dialog measurement. */
public class MoonDialogLayout extends RelativeLayout {
    private final Paint overlayPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint loadingPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable loadingTicker = new Runnable() {
        @Override
        public void run() {
            if (!refreshing) return;
            loadingAngle = (loadingAngle + 18f) % 360f;
            invalidate();
            handler.postDelayed(this, 16L);
        }
    };
    private boolean refreshing;
    private float loadingAngle;

    public MoonDialogLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        overlayPaint.setColor(Color.argb(153, 0, 0, 0));
        loadingPaint.setColor(Color.rgb(255, 179, 77));
        loadingPaint.setStyle(Paint.Style.STROKE);
        loadingPaint.setStrokeCap(Paint.Cap.ROUND);
        loadingPaint.setStrokeWidth(dp(4f));
    }

    public void setRefreshing(boolean refreshing) {
        if (this.refreshing == refreshing) return;
        this.refreshing = refreshing;
        handler.removeCallbacks(loadingTicker);
        if (refreshing) {
            loadingAngle = 0f;
            handler.post(loadingTicker);
        }
        invalidate();
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent event) {
        if (refreshing) return true;
        return super.dispatchTouchEvent(event);
    }

    @Override
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (!refreshing) return;

        canvas.drawRect(0f, 0f, getWidth(), getHeight(), overlayPaint);
        float centerX = getWidth() / 2f;
        float centerY = getHeight() / 2f;
        float radius = dp(18f);
        RectF bounds = new RectF(centerX - radius, centerY - radius,
                centerX + radius, centerY + radius);
        canvas.save();
        canvas.rotate(loadingAngle, centerX, centerY);
        canvas.drawArc(bounds, -65f, 265f, false, loadingPaint);
        canvas.restore();
    }

    @Override
    protected void onDetachedFromWindow() {
        handler.removeCallbacks(loadingTicker);
        super.onDetachedFromWindow();
    }

    private float dp(float value) {
        return value * getResources().getDisplayMetrics().density;
    }
}
