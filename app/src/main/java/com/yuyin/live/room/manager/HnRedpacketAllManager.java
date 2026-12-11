package com.yuyin.live.room.manager;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.OvershootInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.yuyin.live.R;
import com.yuyin.live.room.entity.HnRoomImMsgEntity;

import java.util.ArrayList;
import java.util.List;

/**
 */

public class HnRedpacketAllManager {
    private Context mContext;

    private HorizontalScrollView mHScrollRedpacket;
    private LinearLayout mLlRedpacket;
    private ImageView mIvRedPacket;
    private ImageView mIvStar;
    private SpannableString mSpannableString;
    /**
     * 进场动画
     */
    private Animation highLevelExitAnima;
    private Animation highLevelEntenerAnima;
    private Animation highLevelEntenerAnima2;
    private List<HnRoomImMsgEntity.DataBean> mEnterData;
    private boolean onDestory = false;

    public HnRedpacketAllManager() {
    }

    public HnRedpacketAllManager(HorizontalScrollView mHScrollRedpacket, Context mContext) {
        this.mContext = mContext;
        this.mHScrollRedpacket = mHScrollRedpacket;
        mLlRedpacket = mHScrollRedpacket.findViewById(R.id.mLlRedpacketComing);
        mIvRedPacket =  mHScrollRedpacket.findViewById(R.id.mIvRedPacket);
        mIvStar =  mHScrollRedpacket.findViewById(R.id.mIvStar);

//        startShakeAnimation(mIvRedPacket);
//        startStarAnimation(mIvStar);
        onDestory = false;
        /**进场动画*/
        highLevelEntenerAnima = AnimationUtils.loadAnimation(mContext, R.anim.enter_to_right);
        highLevelEntenerAnima.setFillAfter(true);
        highLevelEntenerAnima.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {

            }

            @Override
            public void onAnimationEnd(Animation animation) {
                if (mContext == null) return;
                if (onDestory) return;
                if (mLlRedpacket != null) mLlRedpacket.startAnimation(highLevelEntenerAnima2);
            }

            @Override
            public void onAnimationRepeat(Animation animation) {

            }
        });
        highLevelEntenerAnima2 = AnimationUtils.loadAnimation(mContext, R.anim.enter_to_right2);
        highLevelEntenerAnima2.setFillAfter(true);
        highLevelEntenerAnima2.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {
                startShakeAnimation(mIvRedPacket);
                startStarAnimation(mIvStar);
            }

            @Override
            public void onAnimationEnd(Animation animation) {
                if (mContext == null) return;
                if (onDestory) return;
                if (mLlRedpacket != null) mLlRedpacket.startAnimation(highLevelExitAnima);
            }

            @Override
            public void onAnimationRepeat(Animation animation) {

            }
        });


        highLevelExitAnima = AnimationUtils.loadAnimation(mContext, R.anim.hide_to_left);
        highLevelExitAnima.setFillAfter(true);
        highLevelExitAnima.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {
            }

            @Override
            public void onAnimationEnd(Animation animation) {
                next();
            }

            @Override
            public void onAnimationRepeat(Animation animation) {
            }
        });


    }

    private void next() {
        if (onDestory) return;
        if (mContext == null || mLlRedpacket == null) return;
        mLlRedpacket.setVisibility(View.GONE);
        mHScrollRedpacket.setVisibility(View.GONE);
        if (mHScrollRedpacket.getVisibility() != View.VISIBLE) {
            if (mEnterData != null && mEnterData.size() > 0) {
                HnRoomImMsgEntity.DataBean chatBean = mEnterData.get(0);
                mEnterData.remove(0);
                setAnim(chatBean);
            }
        }
    }


    /**
     * 进场动画
     *
     * @param jionBean
     */
    private void setAnim(HnRoomImMsgEntity.DataBean jionBean) {
        if (mLlRedpacket == null || mContext == null) return;
        try {
            mSpannableString = new SpannableString(jionBean.getFuser().getUser_nicknameLength()
                    + " 在【" + jionBean.getRoomNameLength() + "】发了一个红包");
            mSpannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FFFF00")), 0, jionBean.getFuser().getUser_nicknameLength().length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            ((TextView) this.mLlRedpacket.findViewById(R.id.mTvAllRedpacketName)).setText(mSpannableString);
            mHScrollRedpacket.setVisibility(View.VISIBLE);
            mLlRedpacket.setVisibility(View.VISIBLE);
        } catch (Exception e) {
        }
        mLlRedpacket.startAnimation(highLevelEntenerAnima);
    }

    public synchronized void addData(HnRoomImMsgEntity.DataBean bean) {
        if (mEnterData == null) mEnterData = new ArrayList<>();
        if (mHScrollRedpacket.getVisibility() != View.VISIBLE) {
            setAnim(bean);
        } else {
            mEnterData.add(bean);
        }
    }

    public void clearAllData() {
        onDestory = true;
        if (highLevelEntenerAnima != null) highLevelEntenerAnima.cancel();
        if (highLevelEntenerAnima2 != null) highLevelEntenerAnima2.cancel();
        if (highLevelExitAnima != null) highLevelExitAnima.cancel();
        highLevelEntenerAnima = null;
        highLevelEntenerAnima2 = null;
        highLevelExitAnima = null;
        if (mLlRedpacket != null) mLlRedpacket.clearAnimation();
        if (mEnterData != null) mEnterData.clear();
    }


    private void startShakeAnimation(View view) {
        // 创建一个属性动画，控制 "rotation" 属性
        ObjectAnimator shakeAnimator = ObjectAnimator.ofFloat(view, "rotation", 0f, 18f, -18f, 0f);

        // 设置动画时长
        shakeAnimator.setDuration(600);

        // 设置重复次数
        shakeAnimator.setRepeatCount(0); // 不重复

        // 开始动画
        shakeAnimator.start();
    }

    private void startStarAnimation(View view) {
        // 创建一个属性动画，控制 "scaleX" 和 "scaleY" 属性
        ObjectAnimator scaleXAnimator = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 1.8f, 0.8f, 1.0f);
        ObjectAnimator scaleYAnimator = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 1.8f, 0.8f, 1.0f);

        // 设置动画时长
        scaleXAnimator.setDuration(600);
        scaleYAnimator.setDuration(600);

        // 同时播放两个动画
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(scaleXAnimator, scaleYAnimator);

        // 开始动画
        animatorSet.start();
    }
}
