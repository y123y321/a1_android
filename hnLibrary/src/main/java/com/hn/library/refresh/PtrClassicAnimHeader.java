package com.hn.library.refresh;

import android.content.Context;

import androidx.core.content.ContextCompat;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.hn.library.R;
import com.hn.library.fresco.SizedGifDrawable;
import com.opensource.svgaplayer.utils.AnimationTargetSize;
import com.hn.library.refresh.indicator.PtrIndicator;

import pl.droidsonroids.gif.GifDrawable;
import pl.droidsonroids.gif.GifImageView;

/**
 */

public class PtrClassicAnimHeader extends LinearLayout implements PtrUIHandler {
    private static final String TAG = PtrClassicAnimHeader.class.getSimpleName();
    GifImageView ivThird;
    TextView tvMsg, mTvText;
    LinearLayout mLlPer;
    private GifDrawable gifFromResource;

    public PtrClassicAnimHeader(Context context) {
        this(context, null);
    }

    public PtrClassicAnimHeader(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public PtrClassicAnimHeader(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        View headerView = LayoutInflater.from(context).inflate(R.layout.header_meituan, this);
        init(headerView);

    }

    private void init(View headerView) {
        ivThird = headerView.findViewById(R.id.ivThird);
        tvMsg = headerView.findViewById(R.id.tvMsg);
        mTvText = headerView.findViewById(R.id.mTvText);
        mLlPer = headerView.findViewById(R.id.mLlPer);

    }

    private void initGifDrawable() {
        AnimationTargetSize.cancel(ivThird);
        AnimationTargetSize.withSize(ivThird, this::initGifDrawable);
    }

    private void initGifDrawable(int targetWidth, int targetHeight) {
        try {
            gifFromResource = SizedGifDrawable.fromResource(getResources(), R.drawable.icon_def_refresh,
                    targetWidth, targetHeight);
            ivThird.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            ivThird.setImageDrawable(gifFromResource);
        } catch (Exception e) {
        }
    }

    public void hideLogo(){
        if (ivThird != null){
            ivThird.setVisibility(View.GONE);
        }
    }

    public void setRefreshHeadColor(int backgroundColor, boolean textColorWhite) {
        if (getContext() == null) return;
        if (textColorWhite) {
            if (mTvText != null) {
                mTvText.setTextColor(ContextCompat.getColor(getContext(), R.color.comm_text_color_white));
            }
            if (tvMsg != null) {
                tvMsg.setTextColor(ContextCompat.getColor(getContext(), R.color.comm_text_color_white));
            }
        }
        if (mLlPer != null) {
            mLlPer.setBackgroundResource(backgroundColor);
        }

    }

    @Override
    public void onUIReset(PtrFrameLayout frame) {
        resetView();
    }

    @Override
    public void onUIRefreshPrepare(PtrFrameLayout frame) {
        pullStep0(0.0f);
    }

    @Override
    public void onUIRefreshBegin(PtrFrameLayout frame) {
        pullStep2();
    }

    @Override
    public void onUIRefreshComplete(PtrFrameLayout frame, boolean isHeader) {
        pullStep3();
    }

    @Override
    public void onUIPositionChange(PtrFrameLayout frame, boolean isUnderTouch, byte status, PtrIndicator ptrIndicator) {
        final int mOffsetToRefresh = frame.getOffsetToRefresh();
        final int currentPos = ptrIndicator.getCurrentPosY();
        final int lastPos = ptrIndicator.getLastPosY();
        if (lastPos < mOffsetToRefresh) {
            if (isUnderTouch && status == PtrFrameLayout.PTR_STATUS_PREPARE) {
                float scale = lastPos / Float.valueOf(mOffsetToRefresh);
                pullStep0(scale);
            }
        }
        Log.i(TAG, "mOffsetToRefresh =" + mOffsetToRefresh + ",currentPos =" + currentPos + ",lastPos =" + lastPos);
        if (currentPos < mOffsetToRefresh && lastPos >= mOffsetToRefresh) {
            if (isUnderTouch && status == PtrFrameLayout.PTR_STATUS_PREPARE) {
                pullStep4();
            }
        } else if (currentPos > mOffsetToRefresh && lastPos <= mOffsetToRefresh) {
            if (isUnderTouch && status == PtrFrameLayout.PTR_STATUS_PREPARE) {
                pullStep1(frame);
            }
        }
    }

    private void pullStep0(float scale) {

        if (gifFromResource == null) {
            initGifDrawable();
        }
        if (gifFromResource != null) gifFromResource.start();
        tvMsg.setText(getResources().getString(R.string.cube_ptr_pull_down_to_refresh));
    }

    private void pullStep1(PtrFrameLayout frame) {
        if (!frame.isPullToRefresh()) {
            tvMsg.setText(getResources().getString(R.string.cube_ptr_release_to_refresh));
        }
    }

    private void pullStep2() {
        tvMsg.setText(R.string.cube_ptr_refreshing);
    }

    private void pullStep3() {
        cancelAnimationThird();
        tvMsg.setText(getResources().getString(R.string.cube_ptr_refresh_complete));
    }

    /**
     * 可刷新到不可刷新
     */
    private void pullStep4() {
        ivThird.setVisibility(View.VISIBLE);
        tvMsg.setText(getResources().getString(R.string.cube_ptr_pull_down_to_refresh));
    }


    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        resetView();
    }

    private void resetView() {
        cancelAnimationThird();
    }

    private void cancelAnimationThird() {
        AnimationTargetSize.cancel(ivThird);
        if (gifFromResource != null) {
            gifFromResource.stop();
            gifFromResource = null;
        }
    }
}
