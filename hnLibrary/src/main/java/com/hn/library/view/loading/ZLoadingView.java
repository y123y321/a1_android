package com.hn.library.view.loading;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import androidx.annotation.NonNull;
import android.util.AttributeSet;
import android.view.View;

import com.hn.library.R;
import com.hn.library.utils.HnLogUtils;

/**
 * Contact me at 305161066@qq.com or zyao89@gmail.com
 * For more projects: https://github.com/zyao89
 * My Blog: http://zyao89.me
 */
public class ZLoadingView extends androidx.appcompat.widget.AppCompatImageView {
    private ZLoadingDrawable mZLoadingDrawable;
    protected ZLoadingBuilder mZLoadingBuilder;
    private boolean mZStopAnim = false;

    public ZLoadingView(Context context) {
        this(context, null);
    }

    public ZLoadingView(Context context, AttributeSet attrs) {
        this(context, attrs, -1);
    }

    public ZLoadingView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context, attrs);
    }

    private void init(Context context, AttributeSet attrs) {
        try {
            TypedArray ta = context.obtainStyledAttributes(attrs, R.styleable.ZLoadingView);
            int typeId = ta.getInt(R.styleable.ZLoadingView_z_type, 0);
            int color = ta.getColor(R.styleable.ZLoadingView_z_color, Color.BLACK);
            float durationTimePercent = ta.getFloat(R.styleable.ZLoadingView_z_duration_percent, 1.0f);
            mZStopAnim = ta.getBoolean(R.styleable.ZLoadingView_z_stop_anim, false);
            ta.recycle();
            setLoadingBuilder(Z_TYPE.values()[typeId], durationTimePercent);
            setColorFilter(color);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setLoadingBuilder(@NonNull Z_TYPE builder) {
        mZLoadingBuilder = builder.newInstance();
        initZLoadingDrawable();
    }

    public void setLoadingBuilder(@NonNull Z_TYPE builder, double durationPercent) {
        this.setLoadingBuilder(builder);
        initDurationTimePercent(durationPercent);
    }

    private void initZLoadingDrawable() {
        if (mZLoadingBuilder == null) {
            throw new RuntimeException("mZLoadingBuilder is null.");
        }
        mZLoadingDrawable = new ZLoadingDrawable(mZLoadingBuilder);
        mZLoadingDrawable.initParams(getContext());
        setImageDrawable(mZLoadingDrawable);
    }

    private void initDurationTimePercent(double durationPercent) {
        if (mZLoadingBuilder == null) {
            throw new RuntimeException("mZLoadingBuilder is null.");
        }
        mZLoadingBuilder.setDurationTimePercent(durationPercent);
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        startAnimation();
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopAnimation();
    }

    @Override
    protected void onVisibilityChanged(@NonNull View changedView, int visibility) {
        super.onVisibilityChanged(changedView, visibility);
        boolean visible = visibility == VISIBLE && getVisibility() == VISIBLE;
        if (visible) {
            startAnimation();

        } else {
            stopAnimation();
        }
    }

    private void startAnimation() {
        if (getVisibility() == VISIBLE && !mZStopAnim) {
            if (mZLoadingDrawable != null) {
                mZLoadingDrawable.start();
            }
//            HnLogUtils.e("ZLoadingView","startAnimation");
        }

    }

    private void stopAnimation() {
        if (mZLoadingDrawable != null) {
            mZLoadingDrawable.stop();
        }
//        HnLogUtils.e("ZLoadingView","stopAnimation");
    }

    public void setmZStopAnim() {
        mZStopAnim = true;
        stopAnimation();
    }

    public void setColor(){

    }
}
