package com.yuyin.live.ui.gift.biganim;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.hn.library.config.NetConstant;
import com.hn.library.ext.SVGALoadUtilKt;
import com.hn.library.svga.SvgaSecretLoadCallback;
import com.hn.library.svga.SvgaTerminalReason;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnSystemUtils;
import com.opensource.svgaplayer.SVGACallback;
import com.opensource.svgaplayer.SVGADrawable;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.yuyin.live.R;
import com.yuyin.live.ui.gift.biganim.scrawl.GraffitiDisplayView;
import com.yuyin.live.utils.CommonUtil;
import com.yuyin.live.utils.HnBitmapUtil;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.concurrent.atomic.AtomicLong;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

public class BigGiftChannel extends RelativeLayout {
    private final AtomicLong generationSource = new AtomicLong();
    private Context context;
    public boolean isRunning;
    /** Compatibility mirror only. Async callbacks must use their session snapshot. */
    public HnBigGiftBean mEntity;
    private BigGiftActionInter danAction;
    private RelativeLayout mRlBigGift;
    private BigGiftPlaySession currentSession;
    private String mRoomId;

    public BigGiftChannel(Context context) {
        this(context, null);
    }

    public BigGiftChannel(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public BigGiftChannel(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.context = context;
        init();
    }

    @TargetApi(Build.VERSION_CODES.LOLLIPOP)
    public BigGiftChannel(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.context = context;
        init();
    }

    private void init() {
        View view = View.inflate(getContext(), R.layout.live_layout_big_gift, null);
        mRlBigGift = view.findViewById(R.id.mRlBigGife);
        addView(view);
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!EventBus.getDefault().isRegistered(this)) EventBus.getDefault().register(this);
    }

    @Override
    protected void onDetachedFromWindow() {
        cancelCurrentSession();
        unregisterEventBus();
        super.onDetachedFromWindow();
    }

    public void setIsRunning(boolean running) {
        isRunning = running;
    }

    public boolean getIsRunning() {
        return isRunning;
    }

    public BigGiftActionInter getDanAction() {
        return danAction;
    }

    public void setDanAction(BigGiftActionInter danAction) {
        this.danAction = danAction;
    }

    public long startBigGiftAnimation2(final HnBigGiftBean entity, BigGiftPlayListener listener) {
        cancelCurrentSession();
        BigGiftPlaySession session = new BigGiftPlaySession(
                generationSource.incrementAndGet(), entity, mRoomId, listener);
        currentSession = session;
        isRunning = true;
        mEntity = entity;
        try {
            if (entity == null) {
                finishPlay(session, SvgaTerminalReason.INVALID_INPUT);
                return session.getGeneration();
            }
            if (CommonUtil.isMp4Url(entity.getBigGiftUrlMp4())) {
                notifyPlayBegin(session);
                EventBus.getDefault().post(new HnBigGiftVideoBeanWrapper(entity,
                        HnBigGiftVideoBeanWrapper.STATUS.START, session.getRoomId(),
                        session.getGeneration()));
                return session.getGeneration();
            }
            if (entity.isScrawl()) {
                playGraffiti(session);
            } else if (isSvga(entity.getBigGiftUrl()) || isSvga(entity.getBigGiftAddress())) {
                notifyPlayBegin(session);
                playSVGAGift(session);
            } else {
                finishPlay(session, SvgaTerminalReason.INVALID_INPUT);
            }
        } catch (Throwable error) {
            HnLogUtils.e("BigGiftChannel", "start failed: " + error.getMessage());
            finishPlay(session, SvgaTerminalReason.FAILED);
        }
        return session.getGeneration();
    }

    private void playGraffiti(BigGiftPlaySession session) {
        HnBigGiftBean entity = session.getEntity();
        GraffitiDisplayView graffiti = new GraffitiDisplayView(getContext());
        graffiti.setLayoutParams(new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));
        replaceGiftView(session, graffiti);
        notifyPlayBegin(session);
        graffiti.display(HnSystemUtils.getScreenW(context), 0, entity.getmPointData(),
                entity.getmBitmapData(), new Function0<Unit>() {
                    @Override
                    public Unit invoke() {
                        if (!isCurrent(session)) return Unit.INSTANCE;
                        graffiti.post(() -> {
                            if (!isCurrent(session)) return;
                            graffiti.startAnim(new Function0<Unit>() {
                                @Override
                                public Unit invoke() {
                                    finishPlay(session, SvgaTerminalReason.SUCCESS);
                                    return Unit.INSTANCE;
                                }
                            });
                        });
                        return Unit.INSTANCE;
                    }
                });
    }

    private void playSVGAGift(BigGiftPlaySession session) {
        HnBigGiftBean entity = session.getEntity();
        try {
            if (isChangeHead(entity.getGiftid()) && entity.getBean() != null
                    && entity.getBean().getUser_list() != null
                    && !entity.getBean().getUser_list().isEmpty()) {
                Glide.with(context).asBitmap()
                        .load(NetConstant.setImageUriMin(entity.getBean().getFuser().getUser_avatar()))
                        .diskCacheStrategy(DiskCacheStrategy.ALL).centerCrop().override(300, 300)
                        .into(new SimpleTarget<Bitmap>() {
                            @Override
                            public void onResourceReady(@NonNull Bitmap left,
                                                        @Nullable Transition<? super Bitmap> transition) {
                                if (!isCurrent(session)) return;
                                Glide.with(context).asBitmap()
                                        .load(NetConstant.setImageUriMin(entity.getBean().getUser_list()
                                                .get(0).getUser_avatar()))
                                        .diskCacheStrategy(DiskCacheStrategy.ALL).centerCrop()
                                        .override(300, 300).into(new SimpleTarget<Bitmap>() {
                                            @Override
                                            public void onResourceReady(@NonNull Bitmap right,
                                                                        @Nullable Transition<? super Bitmap> transition) {
                                                if (!isCurrent(session)) return;
                                                showSvga(session, true, left, right);
                                            }
                                        });
                            }
                        });
            } else {
                showSvga(session, false, null, null);
            }
        } catch (Throwable error) {
            finishPlay(session, SvgaTerminalReason.FAILED);
        }
    }

    private void showSvga(BigGiftPlaySession session, boolean loadHead,
                          Bitmap leftResource, Bitmap rightResource) {
        if (!isCurrent(session) || mRlBigGift == null) return;
        SVGAImageView image = new SVGAImageView(mRlBigGift.getContext());
        image.setLayoutParams(new RelativeLayout.LayoutParams(
                LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT));
        image.setClickable(false);
        image.setClearsAfterStop(true);
        image.setClearsAfterDetached(true);
        image.setLoops(1);
        image.setCallback(new SVGACallback() {
            @Override public void onPause() { }

            @Override
            public void onFinished() {
                clearSvgaView(image);
                finishPlay(session, SvgaTerminalReason.SUCCESS);
            }

            @Override public void onRepeat() { }
            @Override public void onStep(int frame, double percentage) { }
        });

        session.setLoadTask(SVGALoadUtilKt.loadSVGAWithSecretAsync(
                mRlBigGift, session.getEntity().getBigGiftUrl(), new SvgaSecretLoadCallback() {
                    @Override
                    public void onSuccess(@NonNull SVGAVideoEntity videoItem,
                                          @Nullable String temporaryFile) {
                        session.setTemporaryFile(temporaryFile);
                        if (!isCurrent(session)) {
                            videoItem.clear();
                            session.releaseOwnedResources(SvgaTerminalReason.CANCELED);
                            return;
                        }
                        onSvgaResourceReady(session, image, loadHead,
                                leftResource, rightResource, videoItem);
                    }

                    @Override
                    public void onFailure(@NonNull SvgaTerminalReason reason) {
                        finishPlay(session, reason);
                    }

                    @Override
                    public void onCanceled() {
                        // The owning session cleanup already invalidated this callback.
                    }
                }));
    }

    private void onSvgaResourceReady(BigGiftPlaySession session, SVGAImageView image,
                                     boolean loadHead, Bitmap leftResource,
                                     Bitmap rightResource, SVGAVideoEntity videoItem) {
        if (!replaceGiftView(session, image)) {
            videoItem.clear();
            return;
        }
        if (!loadHead) {
            image.setVideoItem(videoItem);
            image.startAnimation();
            return;
        }
        if (leftResource == null || rightResource == null
                || leftResource.isRecycled() || rightResource.isRecycled()) {
            videoItem.clear();
            finishPlay(session, SvgaTerminalReason.FAILED);
            return;
        }
        HnBigGiftBean entity = session.getEntity();
        SVGADynamicEntity dynamic = new SVGADynamicEntity();
        Bitmap left = HnBitmapUtil.getCirleBitmap(leftResource);
        Bitmap right = HnBitmapUtil.getCirleBitmap(rightResource);
        session.setBitmaps(left, right);
        if ("711".equals(entity.getGiftid())) {
            TextPaint paint = new TextPaint();
            paint.setColor(Color.parseColor("#FF5C00"));
            paint.setTextSize(16);
            dynamic.setDynamicText(entity.getSendUserName(), paint, "anchor_nickname");
            dynamic.setDynamicImage(left, "anchor_icon");
            try {
                dynamic.setDynamicText(entity.getBean().getUser_list().get(0)
                        .getUser_nickname(), paint, "user_nickname");
            } catch (Throwable ignored) {
            }
            dynamic.setDynamicImage(right, "user_icon");
        } else if ("780".equals(entity.getGiftid())) {
            dynamic.setDynamicImage(left, "lift_image");
            dynamic.setDynamicImage(right, "right_image");
        } else {
            dynamic.setDynamicImage(left, "hong-tou-xiang");
            dynamic.setDynamicImage(right, "lan-tou-xiang");
        }
        image.setImageDrawable(new SVGADrawable(videoItem, dynamic));
        image.stepToFrame(0, true);
    }

    private boolean replaceGiftView(BigGiftPlaySession session, View view) {
        if (!isCurrent(session) || mRlBigGift == null) return false;
        clearGiftViews();
        mRlBigGift.addView(view);
        return true;
    }

    private void notifyPlayBegin(BigGiftPlaySession session) {
        if (session.getListener() != null) session.getListener().onPlayBegin();
    }

    private void finishPlay(BigGiftPlaySession session, SvgaTerminalReason reason) {
        if (!isCurrent(session) || !session.finishOnce()) return;
        currentSession = null;
        isRunning = false;
        mEntity = null;
        clearGiftViews();
        HnBigGiftBean entity = session.getEntity();
        if (entity != null && entity.getBean() != null) EventBus.getDefault().post(entity.getBean());
        session.releaseOwnedResources(reason);
        if (session.getListener() != null) session.getListener().onPlayFinish(session.getGeneration());
        HnLogUtils.d("BigGiftChannel finish generation=" + session.getGeneration()
                + ", reason=" + reason);
    }

    public void cancelCurrentSession() {
        BigGiftPlaySession session = currentSession;
        if (session == null || !session.finishOnce()) {
            clearGiftViews();
            isRunning = false;
            mEntity = null;
            return;
        }
        currentSession = null;
        isRunning = false;
        mEntity = null;
        clearGiftViews();
        session.releaseOwnedResources(SvgaTerminalReason.CANCELED);
    }

    public void clearChildView() {
        cancelCurrentSession();
    }

    private void clearGiftViews() {
        if (mRlBigGift == null) return;
        for (int i = 0; i < mRlBigGift.getChildCount(); i++) {
            View child = mRlBigGift.getChildAt(i);
            if (child instanceof SVGAImageView) clearSvgaView((SVGAImageView) child);
        }
        mRlBigGift.removeAllViews();
    }

    private void clearSvgaView(SVGAImageView image) {
        image.stopAnimation(true);
        image.clearAnimation();
        image.clear();
    }

    private boolean isCurrent(BigGiftPlaySession session) {
        return session != null && currentSession == session && !session.isFinished();
    }

    public long getCurrentGeneration() {
        BigGiftPlaySession session = currentSession;
        return session == null ? 0L : session.getGeneration();
    }

    public void unregisterEventBus() {
        if (EventBus.getDefault().isRegistered(this)) EventBus.getDefault().unregister(this);
    }

    private boolean isSvga(String url) {
        return !TextUtils.isEmpty(url) && url.toLowerCase().contains(".svga");
    }

    private boolean isChangeHead(String giftId) {
        return false;
    }

    public void setCurrentRoomId(String roomId) {
        mRoomId = roomId;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onPlayRoomBigGiftVideoAnimStatusChange(HnBigGiftVideoBeanWrapper wrapper) {
        BigGiftPlaySession session = currentSession;
        if (wrapper == null || session == null || wrapper.getStatus() == HnBigGiftVideoBeanWrapper.STATUS.START) return;
        if (!TextUtils.equals(wrapper.getRoomId(), session.getRoomId())) return;
        if (wrapper.getGeneration() != session.getGeneration()) return;
        finishPlay(session, wrapper.getStatus() == HnBigGiftVideoBeanWrapper.STATUS.END
                ? SvgaTerminalReason.SUCCESS : SvgaTerminalReason.FAILED);
    }
}
