package com.hn.library.anim.danmaku;

import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.hn.library.R;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.glide.GlideCircleTransform;
import com.hn.library.config.NetConstant;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.utils.HnLevelUtil;

import static android.view.View.MeasureSpec.UNSPECIFIED;


public class LivePopMsgView extends LinearLayout {

    private static final long DURATION_TRANSLATION = 8 * 1000;
    /**
     * view在屏幕外的偏移量，为了让平移看上去更顺滑
     */

    private FrescoImageView mIvGuardUser;
    private TextView mTvName;
    private ImageView mIvLevel;
    private LinearLayout mLlContent;

    private SDAnim mAnimator;
    private boolean mIsPlaying;
    private HnDanmakuSocketBean mBean;

    public LivePopMsgView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        init();
    }

    public LivePopMsgView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public LivePopMsgView(Context context) {
        super(context);
        init();
    }

    private void init() {
        LayoutInflater.from(getContext()).inflate(R.layout.live_item_live_danmu, this, true);
        SDViewUtil.setInvisible(this);
        mIvGuardUser = findViewById(R.id.mIvGuardUser);
        mTvName = findViewById(R.id.mTvName);
        mIvLevel = findViewById(R.id.mIvLevel);
        mLlContent = findViewById(R.id.mLlContent);
    }


    public boolean canPlay() {
        return !mIsPlaying;
    }

    private void setMsg(HnDanmakuSocketBean msg) {
        this.mBean = msg;
    }

    public void playMsg(HnDanmakuSocketBean newMsg, int time) {
        if (newMsg != null) {
            if (canPlay()) {
                mIsPlaying = true;
                setMsg(newMsg);
                bindData();
                mPlayInRunnable.runDelay(0 == time ? 500 : (1 == time ? 860 : 1100));
            }
        }
    }

    private void bindData() {
        if (mBean == null || mBean.getData() == null
                || mIvGuardUser == null || mLlContent == null) return;
        if (mBean.getData().getInfo() != null) {
            FrescoExtKt.setControllerDefUrlNoPlace(mIvGuardUser,mBean.getData().getInfo().getUser_avatar());

            mTvName.setText(mBean.getData().getInfo().getTitle());
            HnLevelUtil.setRichLevel(mIvLevel, "1");
        }
    }

    private SDDelayRunnable mPlayInRunnable = new SDDelayRunnable() {
        @Override
        public void run() {
            playIn();
        }
    };

    public int getWidth(View view) {
        int width = view.getWidth();
        if (width <= 0 && view.getLayoutParams() != null) {
            width = view.getLayoutParams().width;
        }
        if (width <= 0) {
            measureView(view);
            width = view.getMeasuredWidth();
        }

        return width;
    }

    public static void measureView(View v) {
        int w = MeasureSpec.makeMeasureSpec(0, UNSPECIFIED);
        int h = MeasureSpec.makeMeasureSpec(0, UNSPECIFIED);
        v.measure(w, h);
    }

    private void playIn() {
        int x1 = HnDimenUtil.getScreenWidth(HnUiUtils.getContext()) + HnDimenUtil.dp2px(HnUiUtils.getContext(), 30);
        int x2 = -getWidth(this) - HnDimenUtil.dp2px(HnUiUtils.getContext(), 30);

        mAnimator = SDAnim.from(this)
                .moveToX(x1, x2).setDuration(DURATION_TRANSLATION).setLinear()
                .addListener(new SDAnimatorListener() {
                    @Override
                    public void onAnimationEnd(Animator animation) {
                        super.onAnimationEnd(animation);
                        LivePopMsgView.this.clearAnimation();
                        animation.cancel();
                        reset();
                    }
                });
        mAnimator.start();
    }

    private void reset() {
        SDViewUtil.setInvisible(this);
        SDViewUtil.resetView(this);
        mIsPlaying = false;
    }

    @Override
    protected void onDetachedFromWindow() {
        if (mPlayInRunnable != null) mPlayInRunnable.removeDelay();
        stopAnimator();
        super.onDetachedFromWindow();
    }

    public void stopAnimator() {
        if (mAnimator != null) {
            mAnimator.cancel();
        }
    }

}
