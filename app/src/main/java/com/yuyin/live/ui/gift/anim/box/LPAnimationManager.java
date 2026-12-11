package com.yuyin.live.ui.gift.anim.box;

import static com.hn.library.HnBaseApplication.getContext;
import static com.hn.library.utils.HnUiUtils.getResources;
import static com.hn.library.utils.HnUtils.getPackageName;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ImageSpan;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;


import androidx.core.content.ContextCompat;

import com.google.gson.Gson;
import com.hn.library.config.HnConstants;
import com.hn.library.utils.HnPrefUtils;
import com.yuyin.live.R;
import com.yuyin.live.ui.gift.anim.GiftAnimationUtil;
import com.yuyin.live.ui.gift.anim.GiftFrameLayout;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.TreeSet;


public class LPAnimationManager {
    /**
     * 礼物飞出的动画
     */
    private static Animation mGiftLayoutOutAnim;

    private static Context mContext;

    /**
     * 礼物定时器  用于清除和从礼物队列中取礼物
     */
    private static Timer mGiftClearTimer;
    /**
     * 礼物队列
     */
    private static List<AnimMessage> mGiftList = new ArrayList<>();
    /**
     * 礼物容器 目前只是小礼物的容器
     */
    private static LinearLayout mAnimViewContainer;
    /**
     * 礼物定时器执行间隔
     */
    private static final int mGiftClearTimerInterval = 500;
    /**
     * 礼物无更新后的存在时间
     */
    private static int mGiftClearInterval = 2000;
    /**
     * 同时存在的最大礼物数目
     */
    private static final int mGiftMaxNumber = 2;

    public static void init(Context context) {
        mContext = context;
        mGiftLayoutOutAnim = AnimationUtils.loadAnimation(context, R.anim.lp_gift_out);
        mGiftClearInterval  =(int) (Float.valueOf(HnPrefUtils.getString(HnConstants.TREASURE_FLOAT_CREEN_TIME,"3"))*1000);
    }

    /**
     * 添加礼物
     */
    public static boolean addGiftContainer(LinearLayout container) {
        if (container == null || container.getOrientation() == LinearLayout.HORIZONTAL) {
            return false;
        }

        mAnimViewContainer = container;
        return true;
    }

    /**
     * 将动画信息添加到动画队列
     *
     * @param message
     */
    public static void addAnimalMessage(AnimMessage message) {
        if (message != null) {
            mGiftList.add(message);
//            Collections.sort(mGiftList, new Comparator<AnimMessage>() {
//                @Override
//                public int compare(AnimMessage o1, AnimMessage o2) {
//                    return Long.compare(o1.getCurrent_time(), o2.getCurrent_time());
//                }
//            });
            if (mGiftClearTimer == null && mAnimViewContainer != null && mContext != null) {
                startTimer();
            }
        }
    }

    /**
     * 添加动画view
     */
    private static View addAnimalView(AnimMessage message) {
        View view = new LPGiftView(mContext, message);
        return view;
    }

    private static void removeAnimalView(final int index,AnimMessage message) {
        if (index >= mAnimViewContainer.getChildCount()) {
            return;
        }
        final View removeView = mAnimViewContainer.getChildAt(index);
        ((Activity) mContext).runOnUiThread(new Runnable() {
            @Override
            public void run() {
                ObjectAnimator fadeAnimator = GiftAnimationUtil.createFadeAnimator(removeView, 0, -100, 280, 0);
                fadeAnimator.addListener(new AnimatorListenerAdapter() {
                    @Override
                    public void onAnimationEnd(Animator animation) {

                        if(onRemoveListener!=null){
                            onRemoveListener.onRemove(message);
                        }

                        new Handler().post(new Runnable() {
                            @Override
                            public void run() {
                                try {
                                    mAnimViewContainer.removeViewAt(index);
                                }catch (Exception e){
                                    e.printStackTrace();
                                }
                            }
                        });

                        if (mGiftList.size() == 0 && mAnimViewContainer.getChildCount() == 0 && mGiftClearTimer != null) {
                            mGiftClearTimer.cancel();
                            mGiftClearTimer = null;
                        }
                    }

                });
                fadeAnimator.start();
            }
        });
    }


    /**
     * 定时清除礼物
     */
    private static void startTimer() {
        mGiftClearTimer = new Timer();
        mGiftClearTimer.schedule(
                new TimerTask() {
                    @Override
                    public void run() {
                        final int count = mAnimViewContainer.getChildCount();
                        // 清除礼物
                        for (int i = 0; i < count; i++) {
                            View view = mAnimViewContainer.getChildAt(i);
                            AnimMessage message = (AnimMessage) view.getTag();
                            long nowTime = System.currentTimeMillis()+ HnPrefUtils.getLong(HnConstants.CALIBRATIONTIME,0)*1000;
                            long upTime = message.getUpdateTime();
                            if ((nowTime - upTime) >= mGiftClearInterval) {
                                removeAnimalView(i, message);
                            }
                        }
                        // 添加礼物（有位置 队列有数据  ）
                        if (count < mGiftMaxNumber) {
                            if (mGiftList.size() > 0) {
                                ((Activity) mContext).runOnUiThread(new Runnable() {
                                    @Override
                                    public void run() {
                                        if (mGiftList.isEmpty())return;
                                        startGiftAnim(mGiftList.get(0));
                                        mGiftList.remove(0);
                                    }
                                });
                            }
                        }else {
                            ((Activity) mContext).runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    if(mGiftList.size()>0){
                                        if (mGiftList.isEmpty())return;
                                        Iterator<AnimMessage> iterator = mGiftList.iterator();
                                        while (iterator.hasNext()) {
                                            AnimMessage animMessage = iterator.next();
                                            View giftView = findViewByMessage(animMessage);
                                            if (giftView != null) {
                                                startGiftAnim(animMessage);
                                                iterator.remove();
                                                break;
                                            }
                                        }
                                    }
                                }
                            });
                        }
                    }
                }, 0, mGiftClearTimerInterval
        );
    }

    /**
     * 根据message寻找view
     *
     * @param message
     * @return
     */
    private static View findViewByMessage(AnimMessage message) {
        for (int i = 0; i < mAnimViewContainer.getChildCount(); i++) {
            AnimMessage giftMessage = (AnimMessage) mAnimViewContainer.getChildAt(i).getTag();
            if(giftMessage.getTreasure_combo_times()==0){
                if(mAnimViewContainer.getChildCount() == 1){
                    if (giftMessage.getUserName().equals(message.getUserName())  //赠送方
                            &&giftMessage.getUserId().equals(message.getUserId())
                            &&giftMessage.getGiftName().equals(message.getGiftName())//礼物信息
                            &&giftMessage.getGiftId().equals(message.getGiftId())
                            &&giftMessage.getToUserId().equals(message.getToUserId())//被赠方
                    ) {
                        return mAnimViewContainer.getChildAt(i);
                    }
                }else {
                    if(i==1){
                        if(giftMessage.getUserName().equals(message.getUserName())  //赠送方
                                &&giftMessage.getUserId().equals(message.getUserId())
                                &&giftMessage.getToUserName().equals(message.getToUserName())//礼物信息
                                &&giftMessage.getToUserId().equals(message.getToUserId())
                                &&giftMessage.getGiftId().equals(message.getGiftId())
                        ){
                            return mAnimViewContainer.getChildAt(i);
                        }
                        return null;
                    }
                }
            }else {
                if (giftMessage.getUserName().equals(message.getUserName())  //赠送方
                        &&giftMessage.getUserId().equals(message.getUserId())
                        &&giftMessage.getGiftName().equals(message.getGiftName())//礼物信息
                        &&giftMessage.getGiftId().equals(message.getGiftId())
                        &&giftMessage.getToUserId().equals(message.getToUserId())//被赠方
                        &&giftMessage.getGiftNum()+1==message.getTreasure_combo_times()
                        &&message.getCurrent_time()-giftMessage.getCurrent_time()<=(int) (Float.valueOf(HnPrefUtils.getString(HnConstants.TREASURE_FLOAT_CREEN_TIME,"3"))*1000)
                ) {
                    Log.e("-----mAni",giftMessage.getGiftNum()+" "+message.getTreasure_combo_times()+message.getGiftName()+(message.getCurrent_time()-giftMessage.getCurrent_time())+"");
                    return mAnimViewContainer.getChildAt(i);
                }
            }
        }
        return null;
    }

    /**
     * 显示礼物的方法
     */
    private static void startGiftAnim(final AnimMessage giftMessage) {
        View giftView = findViewByMessage(giftMessage);
        if (giftView == null) {//该用户不在礼物显示列表 或者又送了一个新的礼物

//            Log.e("LPAnimationManager", "正常新礼物-"+giftMessage.getGiftName()+" "+giftMessage.getUserId());
            giftView = addAnimalView(giftMessage);
            mAnimViewContainer.addView(giftView);/*将礼物的View添加到礼物的ViewGroup中*/
            mAnimViewContainer.invalidate();

        } else {
            //该用户在礼物显示列表  1. 连击动画还未结束，只更新message即可
            final AnimMessage message = (AnimMessage) giftView.getTag();// 原来的礼物view的信息
            if(giftMessage.getTreasure_combo_times()==0){
                message.setGiftNum(message.getGiftNum() + giftMessage.getGiftNum()); // 合并追送的礼物数量
            }else {
                message.setGiftNum(giftMessage.getTreasure_combo_times()); // 合并追送的礼物数量
                message.setCurrent_time(giftMessage.getCurrent_time());
            }
            giftView.setTag(message);
            if (message.isComboAnimationOver()) {
                // 2.连击动画已完成 此时view 未消失，除了1 的操作外，还需重新启动连击动画
                final TextView giftNum = (TextView) giftView.findViewById(R.id.giftNum);
                giftNum.setText(getSpannableString(giftNum.getTag()+ ""));
                ((LPGiftView) giftView).startComboAnim(giftNum);
            }
        }
    }
    private static SpannableString getSpannableString(String number){
        SpannableString spannableString = new SpannableString(number);
        for (int i = 0; i < number.length(); i++) {
            int digit = Character.getNumericValue(number.charAt(i));
            Drawable drawable = ContextCompat.getDrawable(getContext(), getResources().getIdentifier("commbo_" + digit, "drawable", getPackageName()));
            drawable.setBounds(0, 0, 42, 60);
            ImageSpan imageSpan = new ImageSpan(drawable, ImageSpan.ALIGN_BOTTOM);
            spannableString.setSpan(imageSpan, i, i + 1, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        }
        return spannableString;
    }


    public static OnRemoveListener onRemoveListener;

    public  static void setOnRemoveListener(OnRemoveListener onRemoveListener) {
        LPAnimationManager.onRemoveListener = onRemoveListener;
    }

    public interface OnRemoveListener {
        void onRemove(AnimMessage animMessage);
    }




    /**
     * 释放资源，必须调用。
     */
    public static void release() {
        if (mGiftClearTimer != null) {
            mGiftClearTimer.cancel();
            mGiftClearTimer = null;
        }
        mGiftList.clear();
        mAnimViewContainer.removeAllViews();
        mGiftLayoutOutAnim = null;
        mContext = null;
    }


}
