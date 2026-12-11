package com.yuyin.live.ui.gift.anim;

import com.hn.library.utils.RoomPerformanceTrace;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.hn.library.R;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;


/**
 */

public class GiftFrameLayout extends FrameLayout {
    private LayoutInflater mInflater;
    LinearLayout anim_rl;
    FrescoImageView anim_gift;
    FrescoImageView mIvHead;

    TextView anim_nickname, anim_sign, anim_num;
    /**
     * 礼物数量的起始值
     */
    private int startNum = 1, repeatCount = 1, mBaseNum = 1;
    private boolean isShowing = false;
    private AnimatorSet animatorSet;
    private AnimatorSet animatorSetStart;
    private ObjectAnimator mScaleGiftNum;
    private String mSendUserId, mGiftId, mOtherId;
    private SpannableString spannableString;
    private GiftModel model;

    public GiftFrameLayout(Context context) {
        this(context, null);
    }

    public GiftFrameLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        mInflater = LayoutInflater.from(context);
        initView();
    }

    private void initView() {
        View view = mInflater.inflate(R.layout.live_layout_gift_frame, this, false);
        anim_rl = view.findViewById(R.id.animation_person_rl);
        anim_gift = view.findViewById(R.id.animation_gift);
        anim_num = view.findViewById(R.id.animation_num);
        mIvHead = view.findViewById(R.id.mIvHead);
        anim_nickname = view.findViewById(R.id.gift_usernickname_tv);
        anim_sign = view.findViewById(R.id.gift_usersign_tv);
        anim_num.setTypeface(Typeface.createFromAsset(getContext().getAssets(), "fonts/DIN_Alternate_Bold.ttf"));
        this.addView(view);
    }

    public void hideView() {
        anim_gift.setVisibility(INVISIBLE);
        anim_num.setVisibility(INVISIBLE);
    }

    public void setModel(GiftModel model) {
        long started = RoomPerformanceTrace.begin("room.gift.banner");
        try {
            bindModel(model);
        } finally {
            RoomPerformanceTrace.end("room.gift.banner", started, this);
        }
    }

    private void bindModel(GiftModel model) {
        if (getContext() == null) return;
        this.model = model;
        repeatCount = model.getGiftCuont();
        mBaseNum = model.getGiftBaseNum();
        mSendUserId = model.getSendUserId();
        mOtherId = model.getOtherId();
        mGiftId = model.getGiftId();
        setBg();
        FrescoExtKt.setControllerRoomGiftNoPlace(mIvHead, model.getSendUserPic());
        FrescoExtKt.setControllerRoomGiftOriginal(anim_gift, model.getGiftPic());
        anim_nickname.setText(model.getSendUserName());
        spannableString = new SpannableString("送给" + model.getOtherNameLength() + model.getGiftName());
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FFFFFF00")), 2, 2 + model.getOtherNameLength().length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        anim_sign.setText(spannableString);

    }

    public GiftModel getModel() {
        return model;
    }

    private void setBg() {
        if (anim_rl == null) return;
        if (repeatCount >= 1314) {
            anim_rl.setBackgroundResource(R.drawable.icon_gift_frame_bg1314);
        } else if (repeatCount >= 520) {
            anim_rl.setBackgroundResource(R.drawable.icon_gift_frame_bg520);
        } else if (repeatCount >= 66) {
            anim_rl.setBackgroundResource(R.drawable.icon_gift_frame_bg66);
        } else {
            anim_rl.setBackgroundResource(R.drawable.icon_gift_frame_bg1);
        }
    }

    @Override
    protected void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(visibility);
    }

    public boolean isShowing() {
        return isShowing;
    }

    public void setShowing() {
        isShowing = true;
    }


    public AnimatorSet startAnimation2() {
        startNum = mBaseNum;
        hideView();
        endAnim();
        //布局飞入
        ObjectAnimator flyFromLtoR = GiftAnimationUtil.createFlyFromLtoR(anim_rl, -getWidth(), 0, 400, new OvershootInterpolator());
        flyFromLtoR.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationStart(Animator animation) {
                super.onAnimationStart(animation);
                GiftFrameLayout.this.setVisibility(View.VISIBLE);
                GiftFrameLayout.this.setAlpha(1f);
                isShowing = true;
                anim_num.setText("x " + startNum);
            }
        });
        //礼物飞入
        ObjectAnimator flyFromLtoR2 = GiftAnimationUtil.createFlyFromLtoR(anim_gift, -getWidth(), 0, 400, new DecelerateInterpolator());
        flyFromLtoR2.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationStart(Animator animation) {
                anim_gift.setVisibility(View.VISIBLE);
            }

            @Override
            public void onAnimationEnd(Animator animation) {
                anim_num.setVisibility(View.VISIBLE);
            }
        });

        initNumAnim();

        animatorSetStart = new AnimatorSet();
        animatorSetStart.playSequentially(flyFromLtoR, flyFromLtoR2);
        animatorSetStart.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                if (mScaleGiftNum == null) {
                    initNumAnim();
                }
                mScaleGiftNum.start();

            }
        });
        animatorSetStart.start();

        return animatorSet;
    }

    private void initNumAnim() {
        //数量增加
        mScaleGiftNum = GiftAnimationUtil.scaleGiftNum(anim_num, repeatCount);
        mScaleGiftNum.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                if (startNum >= repeatCount) {
                    postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            if (getContext() == null) return;
                            if (startNum >= repeatCount) {
                                if (animatorSet == null) endAnim();
                                animatorSet.start();
                            } else {
                                startNum = (startNum + mBaseNum) > repeatCount ? repeatCount : (startNum + mBaseNum);
                                anim_num.setText("x " + startNum);
                                mScaleGiftNum.start();
                            }
                        }
                    }, 1800);
                } else {
                    startNum = (startNum + mBaseNum) > repeatCount ? repeatCount : (startNum + mBaseNum);
                    anim_num.setText("x " + startNum);
                    post(() -> mScaleGiftNum.start());
                }
            }
        });
    }

    public void setNumRepeatCount(int repeatCount) {
        this.repeatCount = this.repeatCount + repeatCount;
        model.setGiftCuont(this.repeatCount);
        setBg();
    }

    public boolean isThisAddGift(GiftModel data) {
        if (data.getGiftId().equals(mGiftId) && data.getSendUserId().equals(mSendUserId)
                && data.getOtherId().equals(mOtherId) && data.getGiftBaseNum() == mBaseNum
                && data.isHaveAnim() && model.isHaveAnim()
                && !data.isBox() && !model.isBox()
                && animatorSet != null && !animatorSet.isStarted()) {
            return true;
        }
        return false;
    }

    private void endAnim() {
        //向上渐变消失
        ObjectAnimator fadeAnimator = GiftAnimationUtil.createFadeAnimator(GiftFrameLayout.this, 0, -100, 500, 0);
        fadeAnimator.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                GiftFrameLayout.this.setVisibility(View.INVISIBLE);
            }
        });
        // 复原
        ObjectAnimator fadeAnimator2 = GiftAnimationUtil.createFadeAnimator(GiftFrameLayout.this, 100, 0, 20, 0);
        animatorSet = GiftAnimationUtil.startAnimation(fadeAnimator, fadeAnimator2);
        animatorSet.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                mSendUserId = "";
                mGiftId = "";
                startNum = 1;
                mBaseNum = 1;
                repeatCount = 1;
                isShowing = false;
            }
        });
    }

    public void clear() {
        mIvHead.setController(null);
        anim_gift.setController(null);
        if (animatorSetStart != null && animatorSetStart.isRunning()) {
            animatorSetStart.cancel();
        }
        if (animatorSet != null && animatorSet.isRunning()) animatorSet.cancel();
        if (mScaleGiftNum != null && mScaleGiftNum.isRunning()) mScaleGiftNum.cancel();
    }


}
