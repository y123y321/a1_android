package com.yuyin.live.ui.gift.anim;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;


import com.hn.library.control.HnUserControl;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 */

public class GiftAnimationControl {

    private GiftFrameLayout giftFrameLayout1;
    private GiftFrameLayout giftFrameLayout2;
    /** 礼物队列，由同步方法保护。 */
    private final Deque<GiftModel> mGiftQueue;

    public GiftAnimationControl(GiftFrameLayout giftFrameLayout1, GiftFrameLayout giftFrameLayout2) {
        this.giftFrameLayout1 = giftFrameLayout1;
        this.giftFrameLayout2 = giftFrameLayout2;
        this.mGiftQueue = new ArrayDeque<>();
    }

    public synchronized void loadGift(GiftModel data) {
        if (giftFrameLayout1 != null && giftFrameLayout1.isThisAddGift(data)) {
            giftFrameLayout1.setNumRepeatCount(data.getGiftCuont());
        } else if (giftFrameLayout2 != null && giftFrameLayout2.isThisAddGift(data)) {
            giftFrameLayout2.setNumRepeatCount(data.getGiftCuont());
        } else if (giftFrameLayout1 != null && !giftFrameLayout1.isShowing()) {
            sendGiftAnimation(giftFrameLayout1, data);
        } else if (giftFrameLayout2 != null && !giftFrameLayout2.isShowing()) {
            sendGiftAnimation(giftFrameLayout2, data);
        } else {
            addGiftQueue(data);
        }

    }

    public synchronized void clearData() {
        mGiftQueue.clear();
        if (giftFrameLayout1 != null) {
            giftFrameLayout1.clear();
            giftFrameLayout1.clearAnimation();
            giftFrameLayout1.setVisibility(View.GONE);
        }
        if (giftFrameLayout2 != null) {
            giftFrameLayout2.clear();
            giftFrameLayout2.clearAnimation();
            giftFrameLayout2.setVisibility(View.GONE);
        }
    }

    private synchronized void addGiftQueue(GiftModel data) {
        GiftModel matchingGift = null;
        for (GiftModel gift : mGiftQueue) {
            if (gift.getGiftId().equals(data.getGiftId())
                    && gift.getSendUserId().equals(data.getSendUserId())
                    && gift.getOtherId().equals(data.getOtherId())
                    && gift.getGiftBaseNum() == data.getGiftBaseNum()
                    && gift.isHaveAnim() && data.isHaveAnim()
                    && !gift.isBox() && !data.isBox()) {
                matchingGift = gift;
                break;
            }
        }
        if (matchingGift != null) {
            matchingGift.setGiftCuont(matchingGift.getGiftCuont() + data.getGiftCuont());
        } else if (HnUserControl.getInstance().isMe(data.getSendUserId())) {
            mGiftQueue.addFirst(data);
        } else {
            mGiftQueue.addLast(data);
        }
    }


    private synchronized void sendGiftAnimation(final GiftFrameLayout view, GiftModel model) {
        view.setShowing();
        view.setModel(model);
        view.setVisibility(View.VISIBLE);
        final AnimatorSet animatorSet = view.startAnimation2();
        animatorSet.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                super.onAnimationEnd(animation);
                if (mListener != null) {
                    mListener.endAnimation(view.getModel());
                }
                animatorSet.removeListener(this);
                try {
                    view.clear();
                    view.clearAnimation();
                }catch (Exception e){}
                next(view);

            }
        });
    }

    private synchronized void next(GiftFrameLayout view) {
        if (view == null) return;
        view.setVisibility(View.INVISIBLE);
        GiftModel nextGift = mGiftQueue.pollFirst();
        if (nextGift != null) {
            sendGiftAnimation(view, nextGift);
        }
    }

    private GiftAnimationEndListener mListener;

    public void setGiftAnimationEndListener(GiftAnimationEndListener mListener) {
        this.mListener = mListener;
    }

    public interface GiftAnimationEndListener {
        void endAnimation(GiftModel model);
    }
}
