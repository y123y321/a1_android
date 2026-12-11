package com.yuyin.live.room.manager;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Build;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.hn.library.config.HnConstants;
import com.hn.library.config.NetConstant;
import com.hn.library.svga.SVGAUtilKt;
import com.opensource.svgaplayer.SVGACallback;
import com.opensource.svgaplayer.SVGADrawable;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.bean.HnImKnighthoodAllBean;
import com.yuyin.live.R;
import com.yuyin.live.utils.HnBitmapUtil;

import java.util.ArrayList;
import java.util.List;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/**
 * 爵位
 */

public class TtKnighthoodUpgradManager {

    public static final String SVGA_HEAD = "psd_31";
    public static final String SVGA_NAME = "psd_27";
    private Context mContext;
    private FrameLayout mFlKnighthood;
    private Bitmap mBitmap;
    /**
     * 进场动画
     */
    private List<HnImKnighthoodAllBean.DataBean> mEnterData ;
    private boolean onDestory = false;

    public TtKnighthoodUpgradManager() {
    }

    public TtKnighthoodUpgradManager(FrameLayout mFlKnighthood, Context mContext) {
        this.mContext = mContext;
        this.mFlKnighthood = mFlKnighthood;
        onDestory = false;

    }

    private void nextAnim() {


        if (onDestory) return;
        if (mContext == null || mFlKnighthood == null) return;
        if (mBitmap != null && !mBitmap.isRecycled()) {
            mBitmap.recycle();
        }
        mFlKnighthood.clearAnimation();
        mFlKnighthood.setVisibility(View.GONE);
        mFlKnighthood.removeAllViews();
        if (mFlKnighthood.getVisibility() == View.INVISIBLE || mFlKnighthood.getVisibility() == View.GONE) {
            if (mEnterData != null && mEnterData.size() > 0) {
                HnImKnighthoodAllBean.DataBean chatBean = mEnterData.get(0);
                mEnterData.remove(0);
                setEnterAnim(chatBean);
            }
        }
    }

    /**
     * 进场动画
     *
     * @param jionBean
     */
    private void setEnterAnim(HnImKnighthoodAllBean.DataBean jionBean) {
        if (mFlKnighthood == null || mContext == null) return;
        try {
            if (mFlKnighthood.getChildCount() != 0) mFlKnighthood.removeAllViews();
            View view = LayoutInflater.from(mContext).inflate(R.layout.layout_room_knighthood_upgrad_anim, null);
            mFlKnighthood.addView(view);
            SVGAImageView mSVGAImage = view.findViewById(R.id.mSVGAEnterRoom);
            mSVGAImage.setClearsAfterStop(true);
            mSVGAImage.setClearsAfterDetached(true);
            mSVGAImage.setCallback(new SVGACallback() {
                @Override
                public void onPause() {
                }

                @Override
                public void onFinished() {
                    if (mSVGAImage != null) {
                        mSVGAImage.stopAnimation(true);
                        mSVGAImage.clearAnimation();
                    }
                    nextAnim();
                }

                @Override
                public void onRepeat() {
                }

                @Override
                public void onStep(int i, double v) {
                }
            });

            mFlKnighthood.setVisibility(View.VISIBLE);
            startAnim(jionBean, mSVGAImage);
        } catch (Exception e) {
            nextAnim();
        }


    }
    private void startAnim(HnImKnighthoodAllBean.DataBean jionBean, SVGAImageView mSVGAImage){
        try {
            Glide.with(mContext)
                    .asBitmap()
                    .load(NetConstant.setImageUriMin(jionBean.getUser_avatar()))
                    .diskCacheStrategy(DiskCacheStrategy.ALL)
                    .centerCrop()
                    .override(50, 50)
                    .into(new SimpleTarget<Bitmap>() {
                        @Override
                        public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                            if (mContext == null||mSVGAImage==null) {
                                nextAnim();
                                return;
                            }
                            try {
                                if (!TextUtils.isEmpty(jionBean.getNobility_level_up_notify_source())) {
                                    SVGAUtilKt.loadSVGAFromUrl(mSVGAImage, jionBean.getNobility_level_up_notify_source(), new Function1<SVGAVideoEntity, Unit>() {
                                        @Override
                                        @RequiresApi(api = Build.VERSION_CODES.P)
                                        public Unit invoke(SVGAVideoEntity videoItem) {
                                            setAnimEntity(jionBean, resource, videoItem, mSVGAImage);
                                            return null;
                                        }
                                    }, () -> {
                                        nextAnim();
                                        return null;
                                    });
                                } else {
                                    nextAnim();
                                }
                            } catch (Exception e) {
                                nextAnim();
                            }
                        }
                    });
        } catch (Exception e) {
            nextAnim();
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.P)
    private void setAnimEntity(HnImKnighthoodAllBean.DataBean jionBean, Bitmap resource, SVGAVideoEntity videoItem, SVGAImageView mSVGAImage) {
        if(mSVGAImage==null||mContext==null||resource.isRecycled()){
            nextAnim();
            return;
        }
        SVGADynamicEntity dynamicEntity = new SVGADynamicEntity();
        mBitmap = HnBitmapUtil.getCirleBitmap(resource);
        dynamicEntity.setDynamicImage(mBitmap, SVGA_HEAD); // Here is the KEY implementation.

        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("恭喜" + jionBean.getUser_nicknameLength()
                + "升级为【" + jionBean.getNobility_name() + "爵位】");

        spannableStringBuilder.setSpan(new ForegroundColorSpan(0xfff6ff00), 2, jionBean.getUser_nicknameLength().length() + 2, Spannable.SPAN_INCLUSIVE_INCLUSIVE);
        TextPaint textPaint = new TextPaint();
        textPaint.setColor(Color.WHITE);
        textPaint.setTextSize(28);
        textPaint.setShadowLayer(3, 2, 2, 0x7f000000);
        dynamicEntity.setDynamicText(new StaticLayout(
                spannableStringBuilder,
                0,
                spannableStringBuilder.length(),
                textPaint,
                0,
                Layout.Alignment.ALIGN_NORMAL,
                1.0f,
                0.0f,
                false
        ), SVGA_NAME);
        SVGADrawable drawable = new SVGADrawable(videoItem, dynamicEntity);
        mSVGAImage.setImageDrawable(drawable);
        mSVGAImage.stepToFrame(0, true);
    }


    public synchronized void addUpgradUser(HnImKnighthoodAllBean.DataBean bean) {
        if(Hawk.get(HnConstants.Setting.APP_In_Background,false)){
            return;
        }
        if(mEnterData==null)mEnterData=new ArrayList<>();
        if (mFlKnighthood.getVisibility() != View.VISIBLE) {
            setEnterAnim(bean);
        } else {
            mEnterData.add(bean);
        }
    }

    public void clearAllData() {
        onDestory = true;
        if (mEnterData != null) mEnterData.clear();
        if (mFlKnighthood != null) {
            mFlKnighthood.removeAllViews();
            mFlKnighthood.setVisibility(View.GONE);
        }

        if (mBitmap != null && !mBitmap.isRecycled()) {
            mBitmap.recycle();
        }
    }

}
