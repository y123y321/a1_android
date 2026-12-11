package com.yuyin.live.room.view;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;

import com.hn.library.svga.SVGAUtilKt;
import com.yuyin.live.ui.gift.biganim.BigGiftActionInter;
import com.yuyin.live.ui.gift.biganim.BigGiftPlayListener;
import com.opensource.svgaplayer.SVGACallback;
import com.opensource.svgaplayer.SVGADrawable;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.yuyin.live.R;
import com.yuyin.live.room.entity.HnBlindAnimBean;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;


/**
 * 类描述：相亲房匹配动画
 */
public class RoomBlindAnimLayout extends RelativeLayout {


    private Context context;
    public boolean isRunning = false, mFistAnimFinish = false;
    public HnBlindAnimBean mEntity;
    private BigGiftActionInter danAction;
    private SVGAImageView mSVGAImage;
    private RelativeLayout mRlParent;
    private RoomBlindHeartAnimLayout mRoomBlindSmallAnim;
    private BigGiftPlayListener listener;
    private String playAnimName;


    public void setIsRunning(boolean isRunning) {
        this.isRunning = isRunning;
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

    public RoomBlindAnimLayout(Context context) {
        this(context, null);

    }


    public RoomBlindAnimLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
        init();
    }

    public RoomBlindAnimLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.context = context;
        init();

    }

    @TargetApi(Build.VERSION_CODES.LOLLIPOP)
    public RoomBlindAnimLayout(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.context = context;
        init();
    }

    private void init() {
        View view = View.inflate(getContext(), R.layout.layout_room_blind_anim, null);
        mRlParent = view.findViewById(R.id.mRlParent);
        mRoomBlindSmallAnim = view.findViewById(R.id.mRoomBlindSmallAnim);

        mSVGAImage = view.findViewById(R.id.mSVGAImage);
        mSVGAImage.setCallback(new SVGACallback() {
            @Override
            public void onPause() {

            }

            @Override
            public void onFinished() {
                if ("blind_success.svga".equals(mEntity.getSvgaName())) {
                    if (TextUtils.isEmpty(mEntity.getSuccessBean().getAnimation_flg()) || "0".equals(mEntity.getSuccessBean().getAnimation_flg())) {
                        playAnimFinish();
                    } else {
                        playSuccessAnim(false);
                    }
                } else {
                    playAnimFinish();
                }


            }

            @Override
            public void onRepeat() {

            }

            @Override
            public void onStep(int i, double v) {
            }
        });
        mRoomBlindSmallAnim.setOnAnimationListener(new RoomBlindHeartAnimLayout.OnAnimationListener() {
            @Override
            public void onAnimationEnd() {
                if (mRoomBlindSmallAnim != null) mRoomBlindSmallAnim.setVisibility(GONE);
                if (mSVGAImage == null || mEntity == null) return;
                if (mFistAnimFinish) return;
                mFistAnimFinish = true;
                if (mSVGAImage.isAnimating() || !TextUtils.isEmpty(playAnimName)) return;
                playSuccessAnim(true);

            }

            @Override
            public void onAnimationStart() {
            }
        });
        this.addView(view);
    }


    public void setDanmakuEntity(HnBlindAnimBean entity) {
        mEntity = entity;
    }


    /**
     * 开始大动画
     *
     * @param entity
     * @param mListener
     */
    public void startBigGiftAnimation(HnBlindAnimBean entity, BigGiftPlayListener mListener) {
        isRunning = true;
        setDanmakuEntity(entity);
        if (this.listener == null) this.listener = mListener;
        if (listener != null) listener.onPlayBegin();
        if (mRlParent != null) mRlParent.setVisibility(VISIBLE);
        if (mRoomBlindSmallAnim != null) mRoomBlindSmallAnim.setVisibility(VISIBLE);

        playAnimName = null;
        mFistAnimFinish = false;

        mRoomBlindSmallAnim.addHeart(entity.getSendLoc().getX(), entity.getSendLoc().getY(),
                entity.getToLoc().getX(), entity.getToLoc().getY());
        mRoomBlindSmallAnim.addHeart(mEntity.getToLoc().getX(), mEntity.getToLoc().getY(),
                mEntity.getSendLoc().getX(), mEntity.getSendLoc().getY());
    }

    private synchronized void playSuccessAnim(boolean isFirst) {
        try {
            //从文件读取 file resources
            if (mSVGAImage.getVisibility() != View.VISIBLE) {
                mSVGAImage.setVisibility(VISIBLE);
            }
            if (isFirst) {
                mEntity.setSvgaName("blind_success.svga");
            } else if ("2".equals(mEntity.getSuccessBean().getAnimation_flg())) {
                mEntity.setSvgaName("blind_two.svga");
            } else if ("3".equals(mEntity.getSuccessBean().getAnimation_flg())) {
                mEntity.setSvgaName("blind_three.svga");
            } else {
                mEntity.setSvgaName("blind_one.svga");
            }
            playAnimName = mEntity.getSvgaName();
            SVGAUtilKt.loadSVGAFromAssets(mSVGAImage, mEntity.getSvgaName(), new Function1<SVGAVideoEntity, Unit>() {
                @Override
                public Unit invoke(SVGAVideoEntity videoItem) {
                    if ("blind_success.svga".equals(mEntity.getSvgaName())) {
                        SVGADynamicEntity dynamicEntity = new SVGADynamicEntity();
                        dynamicEntity.setDynamicImage(mEntity.getSuccessBean().getFirst_user_avatar(), "hong-tou-xiang"); // Here is the KEY implementation.
                        dynamicEntity.setDynamicImage(mEntity.getSuccessBean().getSecond_user_avatar(), "lan-tou-xiang"); // Here is the KEY implementation.

                        TextPaint textPaint = new TextPaint();
                        textPaint.setColor(Color.WHITE);
                        textPaint.setTextSize(24);

                        textPaint.setShadowLayer(3, 2, 2, 0xff000000);
                        dynamicEntity.setDynamicText(mEntity.getSuccessBean().getFirst_user_nickname(), textPaint, "xiao-wen-zi");
                        dynamicEntity.setDynamicText(mEntity.getSuccessBean().getSecond_user_nickname(), textPaint, "xiao-li-zi");

                        SVGADrawable drawable = new SVGADrawable(videoItem, dynamicEntity);
                        mSVGAImage.setImageDrawable(drawable);
                    } else {
                        mSVGAImage.setVideoItem(videoItem);
                    }
                    mSVGAImage.stepToFrame(0, true);
                    return null;
                }
            }, () -> {
                playAnimFinish();
                return null;
            });
        } catch (Exception e) {
            playAnimFinish();
        }
    }

    private void playAnimFinish() {
        if (mRlParent != null) mRlParent.setVisibility(GONE);
        if (listener != null) listener.onPlayFInish();
        if (mSVGAImage != null) {
            mSVGAImage.stopAnimation(true);
            mSVGAImage.clearAnimation();
            mSVGAImage.clear();
        }
    }

    /**
     * 播放完之后清除出子视图
     */

    public void clearChildView() {
        if (mRlParent != null) {
            mRlParent.setVisibility(GONE);
        }
        if (mSVGAImage != null) {
            mSVGAImage.stopAnimation(true);
            mSVGAImage.clearAnimation();
            mSVGAImage.clear();
        }
    }


}
