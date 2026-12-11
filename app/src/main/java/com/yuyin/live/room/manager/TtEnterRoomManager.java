package com.yuyin.live.room.manager;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Build;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.hn.library.config.HnConstants;
import com.hn.library.config.NetConstant;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.glide.GlideUtil;
import com.hn.library.svga.SVGAUtilKt;
import com.hn.library.utils.HnLevelUtil;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnSystemUtils;
import com.hn.library.utils.HnUiUtils;
import com.opensource.svgaplayer.SVGACallback;
import com.opensource.svgaplayer.SVGADrawable;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAParser;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.bean.FuserBean;
import com.yuyin.live.R;
import com.hn.library.ext.SVGALoadUtilKt;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.utils.HnBitmapUtil;

import org.jetbrains.annotations.NotNull;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/**
 * 进房飘屏
 */
public class TtEnterRoomManager {
    public static final String SVGA_HEAD = "psd_37";
    public static final String SVGA_LV = "psd_43";
    public static final String SVGA_NAME = "psd_45";

    private Context mContext;

    private FrameLayout mFlEnter;
    private Bitmap mBitmap;

    /**
     * 进场动画
     */

    private Animation hideAnima;
    private Animation showAnima;
    private List<FuserBean> mEnterData;
    private boolean onDestory = false, mLoop = false;
    private String mDecrypt;

    public static boolean shouldShowEnterAnim(String richLevelLimit, FuserBean fuserBean, String guardType) {
        if (fuserBean == null) {
            return false;
        }
        return parseInt(richLevelLimit, Integer.MAX_VALUE) <= parseInt(fuserBean.getUser_rich_level(), 0)
                || !TextUtils.isEmpty(guardType)
                || !TextUtils.isEmpty(fuserBean.getUser_mount_source())
                || !TextUtils.isEmpty(fuserBean.getUser_entrance_effects_source());
    }

    private static int parseInt(String value, int defaultValue) {
        try {
            return Integer.parseInt(value);
        } catch (Exception e) {
            return defaultValue;
        }
    }

    public TtEnterRoomManager() {
    }

    public void setLoop() {
        mLoop = true;
    }

    public TtEnterRoomManager(FrameLayout mFlEnter, Context mContext) {

        this.mContext = mContext;
        this.mFlEnter = mFlEnter;
        onDestory = false;

        /**进场动画*/
        showAnima = new TranslateAnimation(HnSystemUtils.getScreenDpWidth(mContext) * 3, 0, 0, 0);
        showAnima.setDuration(400);
//        showAnima = AnimationUtils.loadAnimation(mContext, R.anim.tx_anim_enter_to_right);
        showAnima.setFillAfter(true);
        showAnima.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {

            }

            @Override
            public void onAnimationEnd(Animation animation) {
                if (mContext == null) return;
                if (onDestory) return;
                if (mFlEnter != null) {
                    mFlEnter.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            if (mContext == null) return;
                            if (onDestory) return;
                            if (mFlEnter != null)
                                mFlEnter.startAnimation(hideAnima);
                        }
                    }, 1500);
                }
            }

            @Override
            public void onAnimationRepeat(Animation animation) {

            }
        });

        hideAnima = new TranslateAnimation(0, -HnSystemUtils.getScreenDpWidth(mContext) * 5, 0, 0);
        hideAnima.setDuration(400);
//        hideAnima = AnimationUtils.loadAnimation(mContext, R.anim.tx_anim_hide_to_left);
        hideAnima.setFillAfter(true);
        hideAnima.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {
            }

            @Override
            public void onAnimationEnd(Animation animation) {
                nextAnim();
            }

            @Override
            public void onAnimationRepeat(Animation animation) {
            }
        });

    }


    private void nextAnim() {
        if (onDestory) return;
        if (mContext == null || mFlEnter == null) return;
        if (mBitmap != null && !mBitmap.isRecycled()) {
            mBitmap.recycle();
        }
        mFlEnter.clearAnimation();
        mFlEnter.setVisibility(View.INVISIBLE);
        mFlEnter.removeAllViews();

        if (mFlEnter.getVisibility() == View.INVISIBLE || mFlEnter.getVisibility() == View.GONE) {
            if (mEnterData != null && mEnterData.size() > 0) {
                if (mLoop) {
                    setEnterAnim(mEnterData.get(0));
                    return;
                }
                FuserBean chatBean = mEnterData.get(0);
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
    private synchronized void setEnterAnim(FuserBean jionBean) {
        if (mFlEnter == null || mContext == null) return;
        try {
            if (mFlEnter.getChildCount() != 0) mFlEnter.removeAllViews();
            if (!TextUtils.isEmpty(jionBean.getUser_entrance_effects_source())
                    && jionBean.getUser_entrance_effects_source().endsWith(".png")) {
                if (mFlEnter.getChildCount() != 0) mFlEnter.removeAllViews();
                View mBoxView = LayoutInflater.from(mContext).inflate(R.layout.layout_room_enter_anim, null);
                HnLevelUtil.setUserLevel(mBoxView.findViewById(R.id.mIvCharmLv), jionBean.getUser_charm_level(),
                        mBoxView.findViewById(R.id.mIvRichLv), jionBean.getUser_rich_level(),
                        mBoxView.findViewById(R.id.mIvMedal), jionBean.getUser_nobility_source(),
                        mBoxView.findViewById(R.id.mIvHeadTitle), jionBean.getUser_title_source());
                ((TextView) mBoxView.findViewById(R.id.mTvName)).setText(jionBean.getUser_nickname12() + mContext.getString(R.string.user_enter_room));
                FrescoExtKt.setControllerDefUrl(mBoxView.findViewById(R.id.mIvHead), jionBean.getUser_avatar());
                LinearLayout mLlBg = mBoxView.findViewById(R.id.mLlBg);
                mFlEnter.addView(mBoxView);
                mFlEnter.setVisibility(View.VISIBLE);
                Glide.with(mContext)
                        .asBitmap()
                        .load(jionBean.getUser_entrance_effects_source())//签到整体 背景
                        .apply(new RequestOptions().diskCacheStrategy(DiskCacheStrategy.RESOURCE))
                        .into(new SimpleTarget<Bitmap>() {
                            @Override
                            public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                                if(mContext==null)return;
                                NinePatchDrawable drawable = new NinePatchDrawable(mContext.getResources(),resource, GlideUtil.createEnterNinePic(resource.getWidth(), resource.getHeight()), new Rect(), null);
                                if (mLlBg != null) {
                                    mLlBg.setBackground(drawable);
                                    mLlBg.setVisibility(View.VISIBLE);
                                }
                                if (mFlEnter != null) mFlEnter.startAnimation(showAnima);
                            }        //设置宽高
                        });


            } else {
                View view = LayoutInflater.from(mContext).inflate(R.layout.layout_room_knighthood_upgrad_anim, null);
                mFlEnter.addView(view);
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
                            mSVGAImage.clear();
                        }
                        try {
                            if (!TextUtils.isEmpty(mDecrypt)) {
                                File file = new File(mDecrypt);
                                if (file.exists()) {
                                    file.delete();
                                    HnLogUtils.e("svga文件删除");
                                }
                            }
                        } catch (Exception e) {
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

                mFlEnter.setVisibility(View.VISIBLE);
                startAnim(jionBean, mSVGAImage);
            }


        } catch (Exception e) {
            nextAnim();
        }

    }

    private void startAnim(FuserBean jionBean, SVGAImageView mSVGAImage) {
        try {
            Glide.with(mContext)
                    .asBitmap()
                    .load(NetConstant.setImageUriMin(jionBean.getUser_avatar()))
                    .diskCacheStrategy(DiskCacheStrategy.ALL)
                    .centerCrop()
                    .override(40, 40)
                    .into(new SimpleTarget<Bitmap>() {
                        @Override
                        public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                            if (mContext == null || mSVGAImage == null) return;
                            try {
                                if (TextUtils.isEmpty(jionBean.getUser_entrance_effects_source())) {
                                    String defSvga = "def_enter_room.svga";
                                    if (TtRoomConstans.GUARD_GOLD.equals(jionBean.getGuardType())) {
                                        defSvga = "guard_gold.svga";
                                    } else if (TtRoomConstans.GUARD_SILVER.equals(jionBean.getGuardType())) {
                                        defSvga = "guard_silver.svga";
                                    } else if (TtRoomConstans.GUARD_BRONZE.equals(jionBean.getGuardType())) {
                                        defSvga = "guard_bronze.svga";
                                    }

                                    SVGAUtilKt.loadSVGAFromAssets(mSVGAImage, defSvga, new Function1<SVGAVideoEntity, Unit>() {
                                        @RequiresApi(api = Build.VERSION_CODES.P)
                                        @Override
                                        public Unit invoke(SVGAVideoEntity videoItem) {
                                            setAnimEntity(jionBean, resource, videoItem, mSVGAImage);
                                            return null;
                                        }
                                    }, () -> {
                                        nextAnim();
                                        return null;
                                    });
                                } else {
                                    //入场飘屏缓存
                                    mDecrypt = SVGALoadUtilKt.loadSVGAWithSecret(mSVGAImage, jionBean.getUser_entrance_effects_source(), new Function1<SVGAVideoEntity, Unit>() {
                                        @RequiresApi(api = Build.VERSION_CODES.P)
                                        @Override
                                        public Unit invoke(SVGAVideoEntity videoItem) {
                                            setAnimEntity(jionBean, resource, videoItem, mSVGAImage);
                                            return null;
                                        }
                                    }, () -> {
                                        nextAnim();
                                        return null;
                                    });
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
    private void setAnimEntity(FuserBean jionBean, Bitmap resource, SVGAVideoEntity videoItem, SVGAImageView mSVGAImage) {
        if (mContext == null || mSVGAImage == null || resource.isRecycled()) {
            nextAnim();
            return;
        }
        SVGADynamicEntity dynamicEntity = new SVGADynamicEntity();
        mBitmap = HnBitmapUtil.getCirleBitmap(resource);
        dynamicEntity.setDynamicImage(mBitmap, SVGA_HEAD); // Here is the KEY implementation.
        dynamicEntity.setDynamicImage(BitmapFactory.decodeResource(mContext.getResources(),
                HnLevelUtil.setRichLevel(jionBean.getUser_rich_level())), SVGA_LV); // Here is the KEY implementation.

       /* if (!TextUtils.isEmpty(jionBean.getUser_mount()) && !"0".equals(jionBean.getUser_mount())) {
            spannableStringBuilder = new StringBuilder(jionBean.getUser_nicknameLength()
                    + " 乘着 " + jionBean.getUser_mount_name() + " 来了");
        } else {*/
        StringBuilder spannableStringBuilder;
        if (TextUtils.isEmpty(jionBean.getEnter_room_notify())) {
            spannableStringBuilder = new StringBuilder(jionBean.getUser_nickname8() + HnUiUtils.getString(R.string.user_enter_room));
        } else {
            spannableStringBuilder = new StringBuilder(jionBean.getEnter_room_notify());
        }

//        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.YELLOW), 0, 4, Spannable.SPAN_INCLUSIVE_INCLUSIVE);
        TextPaint textPaint = new TextPaint();
        textPaint.setColor(Color.WHITE);
        textPaint.setTextSize(24);
//        textPaint.setShadowLayer(3, 2, 2, 0xff000000);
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

    public synchronized void addEnterUser(FuserBean bean) {
        if (Hawk.get(HnConstants.Setting.APP_In_Background, false)) {
            return;
        }
        if (mEnterData == null) mEnterData = new ArrayList<>();
        if (mFlEnter.getVisibility() != View.VISIBLE) {
            setEnterAnim(bean);
            if (mLoop) {
                mEnterData.add(bean);
            }
        } else {
            mEnterData.add(bean);
        }
    }

    public synchronized void clearAllData() {
        onDestory = true;
        if (mEnterData != null) mEnterData.clear();
        if (mFlEnter != null) {
            mFlEnter.removeAllViews();
            mFlEnter.setVisibility(View.GONE);
        }

        if (mBitmap != null && !mBitmap.isRecycled()) {
            mBitmap.recycle();
        }
    }


}
