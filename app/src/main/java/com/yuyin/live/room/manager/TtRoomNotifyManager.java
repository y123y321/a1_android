package com.yuyin.live.room.manager;

import android.annotation.SuppressLint;
import android.content.Context;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.text.HtmlCompat;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PixelFormat;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.google.gson.Gson;
import com.hn.library.config.HnConstants;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.svga.SVGAUtilKt;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnSystemUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.spantext.QMUISpanTouchFixTextView;
import com.hn.library.view.spantext.QMUITouchableSpan;
import com.opensource.svgaplayer.SVGACallback;
import com.opensource.svgaplayer.SVGADrawable;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAParser;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.orhanobut.hawk.Hawk;
import com.yeyinglove.cheng.extra.base.NotifyParamModel;
import com.yuyin.live.R;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.room.entity.HnRoomImGiftMsgEntity;
import com.yuyin.live.room.entity.HnRoomNotifyBean;
import com.yuyin.live.ui.setting.activity.HnAboutUsActivity;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/**
 * 飘屏
 */

public class TtRoomNotifyManager {

    private String noticeTitle = "官方公告：";

    private Context mContext;
    private FrameLayout mFrameNotify;
    /**
     * 进场动画
     */
    private Animation hideAnima;
    private Animation showAnima;
    private List<HnRoomNotifyBean> mEnterData;
    private boolean onDestory = false;
    private Html.ImageGetter imageGetter;

    public TtRoomNotifyManager() {
    }


    public TtRoomNotifyManager(FrameLayout mFrameNotify, Context mContext) {
        this.mContext = mContext;
        this.mFrameNotify = mFrameNotify;
        onDestory = false;

        /**进场动画*/
        showAnima = new TranslateAnimation(HnSystemUtils.getScreenDpWidth(mContext) * 3, 0, 0, 0);
        showAnima.setDuration(400);
//        showAnima = AnimationUtils.loadAnimation(mContext, R.anim.alpha_show);
        showAnima.setFillAfter(true);
        showAnima.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {

            }

            @Override
            public void onAnimationEnd(Animation animation) {
                if (mContext == null) return;
                if (onDestory) return;
                if (mFrameNotify != null) {
                    mFrameNotify.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            if (mContext == null) return;
                            if (onDestory) return;
                            if (mFrameNotify != null)
                                mFrameNotify.startAnimation(hideAnima);
                        }
                    }, 1100);
                }
            }

            @Override
            public void onAnimationRepeat(Animation animation) {

            }
        });

        hideAnima = new TranslateAnimation(0, -HnSystemUtils.getScreenDpWidth(mContext) * 5, 0, 0);
        hideAnima.setDuration(200);
//        hideAnima = AnimationUtils.loadAnimation(mContext, R.anim.alpha_hide);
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
        if (mContext == null || mFrameNotify == null) return;
        mFrameNotify.clearAnimation();
        mFrameNotify.setVisibility(View.INVISIBLE);
        mFrameNotify.removeAllViews();
        if (mFrameNotify.getVisibility() != View.VISIBLE) {
            if (mEnterData != null && mEnterData.size() > 0) {
                HnRoomNotifyBean chatBean = mEnterData.get(0);
                mEnterData.remove(0);
                setEnterAnim(chatBean);
            }
        }
    }

    /**
     * 进场动画
     */
    @SuppressLint("SetTextI18n")
    private void setEnterAnim(HnRoomNotifyBean bean) {
        if (mFrameNotify == null || mContext == null) return;
        try {
            if (mFrameNotify.getChildCount() != 0) mFrameNotify.removeAllViews();
            if (mFrameNotify.getLayoutParams() != null) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) mFrameNotify.getLayoutParams();
                if (HnRoomNotifyBean.Notify_GiftAllRoom.equals(bean.getNotifyType())) {
                    layoutParams.topMargin = HnUtils.dip2px(mFrameNotify.getContext(), 20.0f);
                } else {
                    layoutParams.topMargin = HnUtils.dip2px(mFrameNotify.getContext(), 30.0f);
                }
                mFrameNotify.setLayoutParams(layoutParams);
            }
            switch (bean.getNotifyType()) {
                case HnRoomNotifyBean.Notify_BoxGiftRoom:
                    View mBoxView = LayoutInflater.from(mContext).inflate(R.layout.room_anim_box_open_gift, null);
                    mFrameNotify.addView(mBoxView);
                    mBoxView.setBackgroundResource(R.drawable.bg_gift_fly);
                    final Drawable localBackground = mBoxView.getBackground();
                    final float boxBackgroundAspectRatio = getDrawableAspectRatio(localBackground);
                    final int localBackgroundWidth = getDrawableDimension(localBackground, true);
                    final int localBackgroundHeight = getDrawableDimension(localBackground, false);
                    String boxFloatUrl = bean.getFloatUrl();
                    if (!TextUtils.isEmpty(boxFloatUrl)) {
                        Glide.with(mContext)
                                .load(boxFloatUrl)
                                .into(new CustomTarget<Drawable>() {
                                    @Override
                                    public void onResourceReady(@NonNull Drawable resource, @Nullable Transition<? super Drawable> transition) {
                                        mBoxView.setBackground(new AspectRatioDrawable(resource, boxBackgroundAspectRatio,
                                                localBackgroundWidth, localBackgroundHeight));
                                    }

                                    @Override
                                    public void onLoadFailed(@Nullable Drawable errorDrawable) {
                                        mBoxView.setBackgroundResource(R.drawable.bg_gift_fly);
                                    }

                                    @Override
                                    public void onLoadCleared(@Nullable Drawable placeholder) {
                                        mBoxView.setBackgroundResource(R.drawable.bg_gift_fly);
                                    }
                                });
                    }
                    FrescoExtKt.setControllerDefUrlNoPlace(mBoxView.findViewById(R.id.mIvUserHead), bean.getUserAvatar());
                    FrescoExtKt.setControllerOriginal(mBoxView.findViewById(R.id.mIvSendGiftLogo), bean.getGiftIcon());
                    FrescoExtKt.setControllerDefUrlNoPlace(mBoxView.findViewById(R.id.mIvBoxLogo), bean.getBoxIcon(), FrescoExtKt.Width_Size_Default);
                    ((TextView) mBoxView.findViewById(R.id.mTvSendGiftNum)).setText("x" + bean.getGiftNumber());
//                    ((TextView) mBoxView.findViewById(R.id.mTvBoxNumber)).setText("x" + bean.getBoxNumber());
                    ((TextView) mBoxView.findViewById(R.id.mTvBoxNumber)).setText("");


//                    ((TextView) mBoxView.findViewById(R.id.mTvUserName)).setText(bean.getUserName());
//                    ((TextView) mBoxView.findViewById(R.id.mTvOtherName)).setText(bean.getOtherUserName());


                    ((QMUISpanTouchFixTextView) mBoxView.findViewById(R.id.qtvSendInfo)).setText(
                            generateEggSp(bean.getUserName() + "送给" + bean.getOtherUserName() ,
                                     bean.getUserName(),bean.getOtherUserName())
                    );

                    mFrameNotify.setVisibility(View.VISIBLE);
                    mFrameNotify.startAnimation(showAnima);
                    break;
                case HnRoomNotifyBean.Notify_GiftAllRoom:
                    View mGiftView = LayoutInflater.from(mContext).inflate(R.layout.room_anim_gift_all_room, null);
                    mFrameNotify.addView(mGiftView);

                    FrescoExtKt.setControllerOriginal(mGiftView.findViewById(R.id.mIvSendGiftLogo), bean.getGiftIcon());
                    mGiftView.findViewById(R.id.qtvSendInfo).setSelected(true);
                    ((QMUISpanTouchFixTextView) mGiftView.findViewById(R.id.qtvSendInfo)).setText(
                            "       " + bean.getUserName() + "对" + bean.getOtherUserName() + bean.getSend_gift_text() + "，壕刷" +
                                    bean.getGiftName() + "x" + bean.getGiftNumber() + ""// 且在【礼物头条】展示
                    );
                    TextView mTvSendGiftNum = mGiftView.findViewById(R.id.mTvSendGiftNum);
                    mTvSendGiftNum.setText("x" + bean.getGiftNumber());
                    mTvSendGiftNum.setTypeface(Typeface.createFromAsset(mGiftView.getContext().getAssets(), "fonts/DIN_Alternate_Bold.ttf"));

                    mFrameNotify.setVisibility(View.VISIBLE);
                    mFrameNotify.startAnimation(showAnima);
//                        SVGAImageView svgaImageView = mGiftView.findViewById(R.id.mSVGAImage);
//                    svgaImageView.setClickable(false);
//                    svgaImageView.setClearsAfterStop(true);
//                    svgaImageView.setClearsAfterDetached(true);
//                    svgaImageView.setLoops(1);
//                    svgaImageView.setCallback(new SVGACallback() {
//                        @Override
//                        public void onPause() {
//                        }
//
//                        @Override
//                        public void onFinished() {
//                            HnLogUtils.e("全服飘屏", "onFinished");
//                            if (svgaImageView != null) {
//                                svgaImageView.stopAnimation(true);
//                                svgaImageView.clearAnimation();
//                                svgaImageView.clear();
//                            }
//                            nextAnim();
//                        }
//
//                        @Override
//                        public void onRepeat() {
//                        }
//
//                        @Override
//                        public void onStep(int i, double v) {
//                        }
//                    });
//
//                    SVGAUtilKt.loadSVGAFromAssets("room_gift_all_server.svga", new Function1<SVGAVideoEntity, Unit>() {
//                        @SuppressLint("SetTextI18n")
//                        @Override
//                        public Unit invoke(SVGAVideoEntity videoItem) {
//                            if (mFrameNotify != null) {
//
//                                FrescoExtKt.setControllerOriginal(mGiftView.findViewById(R.id.mIvSendGiftLogo), bean.getGiftIcon());
//                                mGiftView.findViewById(R.id.qtvSendInfo).setSelected(true);
//                                ((QMUISpanTouchFixTextView) mGiftView.findViewById(R.id.qtvSendInfo)).setText(
//                                        "       " + bean.getUserName() + "对" + bean.getOtherUserName() + bean.getSend_gift_text() + "，壕刷" +
//                                                bean.getGiftName() + "x" + bean.getGiftNumber() + ""// 且在【礼物头条】展示
//                                );
//                                TextView mTvSendGiftNum = mGiftView.findViewById(R.id.mTvSendGiftNum);
//                                mTvSendGiftNum.setText("x" + bean.getGiftNumber());
//                                mTvSendGiftNum.setTypeface(Typeface.createFromAsset(mGiftView.getContext().getAssets(), "fonts/DIN_Alternate_Bold.ttf"));
//
//                                mFrameNotify.addView(mGiftView);
//                                svgaImageView.setVideoItem(videoItem);
////                                svgaImageView.startAnimation();
//                                svgaImageView.stepToPercentage(0.6, true);
//                                if (rlText == null) return null;
//
//                                AlphaAnimation animation = new AlphaAnimation(0.0f, 1.0f);
//                                animation.setDuration(500);
//                                animation.setRepeatCount(0);
//                                animation.setFillAfter(true);
//                                rlText.setVisibility(View.VISIBLE);
//                                rlText.startAnimation(animation);
//                            }
//                            return null;
//                        }
//                    }, new Function0<Unit>() {
//                        @Override
//                        public Unit invoke() {
//                            if (svgaImageView != null) {
//                                svgaImageView.stopAnimation(true);
//                                svgaImageView.clearAnimation();
//                                svgaImageView.clear();
//                            }
//                            nextAnim();
//                            return null;
//                        }
//                    });

                    break;
                case HnRoomNotifyBean.Notify_EggAllRoom:
                case HnRoomNotifyBean.Notify_EggSingleRoom:
                    View mEggView = LayoutInflater.from(mContext).inflate(R.layout.room_anim_egg, null);
                    mFrameNotify.addView(mEggView);
                    mEggView.findViewById(R.id.qtvSendInfo).setSelected(true);
                    if (!TextUtils.isEmpty(bean.getMsg())) {
                        if (bean.getMsg().contains("%notify_title%")) {
                            bean.setMsg(bean.getMsg()
                                    .replace("%notify_title%", noticeTitle));
                        }
                        if (bean.getMsg().contains("%nickname%")) {
                            bean.setMsg(bean.getMsg()
                                    .replace("%nickname%", bean.getUserName()));
                        }
                        if (bean.getMsg().contains("%coin_value%")) {
                            bean.setMsg(bean.getMsg()
                                    .replace("%coin_value%", bean.getGiftCoin()));
                        }
                        if (bean.getMsg().contains("%coin_name%")) {
                            bean.setMsg(bean.getMsg()
                                    .replace("%coin_name%", HnAppConfigUtil.getCoinName()));
                        }
                        if (bean.getMsg().contains("%gift_name%")) {
                            bean.setMsg(bean.getMsg()
                                    .replace("%gift_name%", bean.getGiftName()));
                        }
//
//                        String msg = bean.getMsg()
//                                .replace("%notify_title%",noticeTitle)
//                                .replace("%nickname%",bean.getUserName())
//                                .replace("%coin_value%",bean.getGiftCoin())
//                                .replace("%coin_name%",HnAppConfigUtil.getCoinName())
//                                .replace("%gift_name%",bean.getGiftName());

                        ((QMUISpanTouchFixTextView) mEggView.findViewById(R.id.qtvSendInfo)).setText(
                                generateEggSp(
                                        bean.getMsg(),
                                        noticeTitle, bean.getUserName(), bean.getGiftCoin(), HnAppConfigUtil.getCoinName(), bean.getGiftName()
                                )
                        );
                    }
                    FrescoExtKt.setControllerDefUrl(mEggView.findViewById(R.id.mIvEggGiftLogo), bean.getGiftIcon());
                    ((TextView) mEggView.findViewById(R.id.mTvEggGiftNum)).setText("x" + bean.getGiftNumber());
                    mFrameNotify.setVisibility(View.VISIBLE);
                    mFrameNotify.startAnimation(showAnima);
                    break;
//                case HnRoomNotifyBean.Notify_TurntableReward:
//                    View mRewardView = LayoutInflater.from(mContext).inflate(R.layout.room_anim_turntable_reward, null);
//                    mFrameNotify.addView(mRewardView);
//                    mRewardView.findViewById(R.id.qtvSendInfo).setSelected(true);
//                    ((QMUISpanTouchFixTextView) mRewardView.findViewById(R.id.qtvSendInfo)).setText(
//                            generateEggSp(
//                                    "运气爆棚！“" + bean.getUserName() + "”在转盘游戏中获得[" + bean.getGiftName() + "x" + bean.getGiftNumber() + "]",
//                                    "“" + bean.getUserName() + "”"
//                            )
//                    );
//                    FrescoExtKt.setControllerDefUrl(mRewardView.findViewById(R.id.mIvEggGiftLogo), bean.getGiftIcon());
//                    ((TextView) mRewardView.findViewById(R.id.mTvEggGiftNum)).setText("x" + bean.getGiftNumber());
//                    mFrameNotify.setVisibility(View.VISIBLE);
//                    mFrameNotify.startAnimation(showAnima);
//                    break;
                case HnRoomNotifyBean.Notify_GameReward:
                    View mRewardView = LayoutInflater.from(mContext).inflate(R.layout.room_anim_turntable_reward, null);
                    mFrameNotify.addView(mRewardView);
                    mRewardView.findViewById(R.id.qtvSendInfo).setSelected(true);
                    ((QMUISpanTouchFixTextView) mRewardView.findViewById(R.id.qtvSendInfo)).setText(
                          HtmlCompat.fromHtml(bean.getFloatText(), HtmlCompat.FROM_HTML_MODE_LEGACY)
                    );

                    if(bean.getShowParam()!=null&&!bean.getShowParam().isEmpty()){
                        NotifyParamModel model = new Gson().fromJson(bean.getShowParam(), NotifyParamModel.class);

                        if(model.width!=null && !model.width.equals("0")){
                            ((QMUISpanTouchFixTextView) mRewardView.findViewById(R.id.qtvSendInfo)).setWidth(Integer.parseInt(model.width));
                        }
                        if(model.height!=null && !model.height.equals("0")){
                            ((QMUISpanTouchFixTextView) mRewardView.findViewById(R.id.qtvSendInfo)).setHeight(Integer.parseInt(model.height));
                        }
                        if(model.startx!=null && !model.startx.equals("0")){
                            mRewardView.findViewById(R.id.qtvSendInfo).setTranslationX(Integer.parseInt(model.startx));
                        }
                        if(model.starty!=null && !model.starty.equals("0")){
                            mRewardView.findViewById(R.id.qtvSendInfo).setTranslationY(Integer.parseInt(model.starty));
                        }
                    }

                    View rewardBackground = mRewardView.findViewById(R.id.mLlEggNotify);
                    com.opensource.svgaplayer.utils.AnimationTargetSize.withSize(
                            rewardBackground, (targetWidth, targetHeight) -> {
                                int backgroundWidth = targetWidth + rewardBackground.getPaddingLeft()
                                        + rewardBackground.getPaddingRight();
                                Glide.with(mContext)
                                        .load(bean.getFloatUrl())
                                        .override(backgroundWidth, backgroundWidth)
                                        .into(new CustomTarget<Drawable>() {
                                            @Override
                                            public void onResourceReady(@NonNull Drawable resource, @Nullable Transition<? super Drawable> transition) {
                                                int imageWidth = resource.getIntrinsicWidth();
                                                int imageHeight = resource.getIntrinsicHeight();
                                                if (imageWidth > 0 && imageHeight > 0) {
                                                    int viewWidth = rewardBackground.getWidth() > 0
                                                            ? rewardBackground.getWidth() : backgroundWidth;
                                                    int imageDisplayHeight = Math.round((float) viewWidth * imageHeight / imageWidth);
                                                    ViewGroup.LayoutParams params = rewardBackground.getLayoutParams();
                                                    params.height = Math.max(targetHeight, imageDisplayHeight);
                                                    rewardBackground.setLayoutParams(params);
                                                }
                                                rewardBackground.setBackground(resource);
                                            }

                                            @Override
                                            public void onLoadCleared(@androidx.annotation.Nullable Drawable placeholder) {
                                                rewardBackground.setBackground(placeholder);
                                            }
                                        });
                            });
                    mFrameNotify.setVisibility(View.VISIBLE);
                    mFrameNotify.startAnimation(showAnima);
                    break;
                case HnRoomNotifyBean.SCROLL_SHOW_NOTIFY:

                    View mReward = LayoutInflater.from(mContext).inflate(R.layout.room_anim_scroll_reward, null);
                    QMUISpanTouchFixTextView textView  =mReward.findViewById(R.id.qtvSendInfo);
                    //幸运儿变更
                    String rewardString = "恭喜林黛玉成功寻得<img src=\"https://voicefiles.hncrdkj.com/image/20250430/1746014115508343.jpg\"/>菜狗（<img src=\"https://voicefiles.hncrdkj.com/image/20250430/1746014115508343.jpg\"/>x88888),成为幸运儿。";
                    //获得大礼物
                    String rewardString1 = "<img src=\"https://voicefiles.hncrdkj.com/image/20250430/1746014115508343.jpg\"/>林黛玉苦苦探寻，跋涉千里，成功寻得<img src=\"https://voicefiles.hncrdkj.com/image/20250430/1746014115508343.jpg\"/>菜狗（<img src=\"https://voicefiles.hncrdkj.com/image/20250430/1746014115508343.jpg\"/>x88888)!!";
                    //获得宝藏礼物
                    String rewardString2 = "震动四方！<img src=\"https://voicefiles.hncrdkj.com/image/20250430/1746014115508343.jpg\"/>林黛玉毅力超凡，坚持不懈，终于成功夺得宝藏<img src=\"https://voicefiles.hncrdkj.com/image/20250430/1746014115508343.jpg\"/>菜狗（<img src=\"https://voicefiles.hncrdkj.com/image/20250430/1746014115508343.jpg\"/>x88888)!!";

// 创建一个ImageGetter
                    imageGetter = new Html.ImageGetter() {
                        @Override
                        public Drawable getDrawable(String source) {
                            Log.e("----getDrawable", source);

                            // 创建一个临时的透明Drawable
                            final Drawable[] drawable = new Drawable[1];
                            Drawable placeholder = mContext.getResources().getDrawable(R.drawable.icon_def_place_one);
                            placeholder.setBounds(0, 0, 50, 50);
                            drawable[0] = placeholder;

                            // 使用Glide加载图片
                            Glide.with(mContext)
                                    .load(source)
                                    .placeholder(placeholder)
                                    .error(placeholder)
                                    .override(50, 50)
                                    .into(new SimpleTarget<Drawable>() {
                                        @Override
                                        public void onResourceReady(@NonNull Drawable resource, @androidx.annotation.Nullable Transition<? super Drawable> transition) {
                                            resource.setBounds(0, 0, 50, 50);
                                            drawable[0] = resource;
                                            Log.e("----getDrawable111", source);

                                            // 使用Handler在主线程中更新UI
                                            new Handler(Looper.getMainLooper()).post(new Runnable() {
                                                @Override
                                                public void run() {
                                                    // 获取TextView的当前文本
                                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(textView.getText());

                                                    // 查找并更新对应的ImageSpan
                                                    ImageSpan[] imageSpans = spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ImageSpan.class);
                                                    for (ImageSpan imageSpan : imageSpans) {
                                                        if (imageSpan.getSource().equals(source)) {
                                                            int start = spannableStringBuilder.getSpanStart(imageSpan);
                                                            int end = spannableStringBuilder.getSpanEnd(imageSpan);
                                                            spannableStringBuilder.removeSpan(imageSpan);
                                                            spannableStringBuilder.setSpan(new ImageSpan(drawable[0]), start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                                                            break;
                                                        }
                                                    }

                                                    // 更新TextView
                                                    textView.setText(spannableStringBuilder);
                                                }
                                            });
                                        }
                                    });

                            return drawable[0];
                        }
                    };

// 初始设置TextView
                    textView.setText(Html.fromHtml(rewardString, imageGetter, null));
                    break;
//                case HnRoomNotifyBean.Notify_Forest:
//                {
//                    View forestView = LayoutInflater.from(mContext).inflate(R.layout.room_anim_turntable_reward, null);
//                    mFrameNotify.addView(forestView);
//                    forestView.findViewById(R.id.qtvSendInfo).setSelected(true);
//                    ((QMUISpanTouchFixTextView) forestView.findViewById(R.id.qtvSendInfo)).setText(
//                            generateEggSp(
//                                    "运气爆棚！“" + bean.getUserName() + "”在森林茶会中获得[" + bean.getGiftName() + "x" + bean.getGiftNumber() + "]",
//                                    "“" + bean.getUserName() + "”"
//                            )
//                    );
//                    FrescoExtKt.setControllerDefUrl(forestView.findViewById(R.id.mIvEggGiftLogo), bean.getGiftIcon());
//                    ((TextView) forestView.findViewById(R.id.mTvEggGiftNum)).setText("x" + bean.getGiftNumber());
//                    mFrameNotify.setVisibility(View.VISIBLE);
//                    mFrameNotify.startAnimation(showAnima);
//                }
//                    break;
//                case HnRoomNotifyBean.Notify_Capsule:
//                {
//                    View forestView = LayoutInflater.from(mContext).inflate(R.layout.room_anim_turntable_reward, null);
//                    mFrameNotify.addView(forestView);
//                    forestView.findViewById(R.id.qtvSendInfo).setSelected(true);
//                    ((QMUISpanTouchFixTextView) forestView.findViewById(R.id.qtvSendInfo)).setText(
//                            generateEggSp(
//                                    "运气爆棚！“" + bean.getUserName() + "”在摩天轮中获得[" + bean.getGiftName() + "x" + bean.getGiftNumber() + "]",
//                                    "“" + bean.getUserName() + "”"
//                            )
//                    );
//                    FrescoExtKt.setControllerDefUrl(forestView.findViewById(R.id.mIvEggGiftLogo), bean.getGiftIcon());
//                    ((TextView) forestView.findViewById(R.id.mTvEggGiftNum)).setText("x" + bean.getGiftNumber());
//                    mFrameNotify.setVisibility(View.VISIBLE);
//                    mFrameNotify.startAnimation(showAnima);
//                }
//                break;
//                case HnRoomNotifyBean.Notify_SpaceTravel:
//                {
//                    View forestView = LayoutInflater.from(mContext).inflate(R.layout.room_anim_turntable_reward, null);
//                    mFrameNotify.addView(forestView);
//                    forestView.findViewById(R.id.qtvSendInfo).setSelected(true);
//                    StringBuilder stringBuilder = new StringBuilder();
//                    stringBuilder.append("运气爆棚！“").append(bean.getUserName()).append("”在")
//                            .append(bean.getGameName()).append("中获得[");
//                    int size = bean.getGiftList().size();
//                    for (int i = 0; i < size; i++) {
//                        HnRoomImGiftMsgEntity.DataBean.GiftBean gift = bean.getGiftList().get(i);
//                        stringBuilder.append(gift.getGift_name()).append("x").append(gift.getGift_number());
//                        if (i != size - 1) {
//                            stringBuilder.append(", ");
//                        }
//                    }
//                    stringBuilder.append("]");
//
//                    ((QMUISpanTouchFixTextView) forestView.findViewById(R.id.qtvSendInfo)).setText(stringBuilder.toString());
//                    forestView.findViewById(R.id.mIvEggGiftLogo).setVisibility(View.INVISIBLE);
//                    forestView.findViewById(R.id.mTvEggGiftNum).setVisibility(View.INVISIBLE);
//                    LinearLayout rootView = forestView.findViewById(R.id.mLlEggNotify);
//                    switch (bean.getGameName()) {
//                        case "星空环游":
//                            rootView.setBackgroundResource(R.drawable.bg_gift_fly);
//                            break;
//                        case "丘比特之箭":
//                            rootView.setBackgroundResource(R.drawable.bg_gift_fly);
//                            break;
//                        case "秘境航海":
//                            rootView.setBackgroundResource(R.drawable.bg_gift_fly);
//                            break;
//                        case "星际狂飙":
//                            rootView.setBackgroundResource(R.drawable.bg_gift_fly_spacetravel_4);
//                            break;
//                        default:
//                            rootView.setBackgroundResource(R.drawable.bg_gift_fly_spacetravel_4);
//                            break;
//                    }
////                    FrescoExtKt.setControllerDefUrl(forestView.findViewById(R.id.mIvEggGiftLogo), bean.getGiftIcon());
////                    ((TextView) forestView.findViewById(R.id.mTvEggGiftNum)).setText("x" + bean.getGiftNumber());
//                    mFrameNotify.setVisibility(View.VISIBLE);
//                    mFrameNotify.startAnimation(showAnima);
//                }
//                    break;
//                case HnRoomNotifyBean.Notify_TreasureChest:
//                    View mChestView = LayoutInflater.from(mContext).inflate(R.layout.room_anim_treasure_chest, null);
//                    mFrameNotify.addView(mChestView);
//                    mChestView.findViewById(R.id.qtvSendInfo).setSelected(true);
//                    ((QMUISpanTouchFixTextView) mChestView.findViewById(R.id.qtvSendInfo)).setText(
//                            generateEggSp(
//                                    "“" + bean.getUserName() + "”送给" + "“" + bean.getOtherUserName() + "”"
////                                            + "[" + bean.getTreasureName() + "x" + bean.getTreasureNum() + "]，许愿成功 获得["
//                                            + "[" + bean.getTreasureName() + "]，许愿成功 获得["
//                                            + bean.getGiftName() + "X" + bean.getGiftNumber() + "]",
//                                    "“" + bean.getUserName() + "”",
//                                    "“" + bean.getOtherUserName() + "”"
//                            )
//                    );
//                    FrescoExtKt.setControllerDefUrl(mChestView.findViewById(R.id.mIvEggGiftLogo), bean.getGiftIcon());
//                    ((TextView) mChestView.findViewById(R.id.mTvEggGiftNum)).setText("x" + bean.getGiftNumber());
//                    mFrameNotify.setVisibility(View.VISIBLE);
//                    mFrameNotify.startAnimation(showAnima);
//                    break;
//                case HnRoomNotifyBean.Notify_Nugget:
//                    View mNuggetView = LayoutInflater.from(mContext).inflate(R.layout.room_anim_nugget, null);
//                    mFrameNotify.addView(mNuggetView);
//                    ImageView ivNuggetHint = mNuggetView.findViewById(R.id.ivNuggetHint);
//                    ivNuggetHint.setImageResource(bean.isLuck() ? R.drawable.icon_nugget_notify_luck : R.drawable.icon_nugget_notify_dream);
//                    LinearLayout mLlEggNotify = mNuggetView.findViewById(R.id.mLlEggNotify);
//                    mLlEggNotify.setBackgroundResource(bean.isLuck() ? R.drawable.shape_bg_notify_nugget_luck : R.drawable.shape_bg_notify_nugget_dream);
//                    QMUISpanTouchFixTextView qtvSendInfo = mNuggetView.findViewById(R.id.qtvSendInfo);
//                    qtvSendInfo.setSelected(true);
//                    qtvSendInfo.setText(generateNuggetSp(
//                            bean.getUserName() + " 在 " + (bean.isLuck() ? "许愿瓶" : "梦幻许愿瓶")
//                                    + " 许愿获得 " + bean.getGiftName() +
//                                    "(" + bean.getGiftCoin() + HnAppConfigUtil.getCoinName() + ")",
//                            bean.getGiftName()
//                    ));
//                    FrescoExtKt.setControllerDefUrl(mNuggetView.findViewById(R.id.mIvEggGiftLogo), bean.getGiftIcon());
//                    mFrameNotify.setVisibility(View.VISIBLE);
//                    mFrameNotify.startAnimation(showAnima);
//                    break;
//                case HnRoomNotifyBean.Notify_Alchemical:
//                    View mAlchemicalView = LayoutInflater.from(mContext).inflate(R.layout.room_anim_alchemical, null);
//                    mFrameNotify.addView(mAlchemicalView);
//                    mAlchemicalView.findViewById(R.id.qtvSendInfo).setSelected(true);
//                    ((QMUISpanTouchFixTextView) mAlchemicalView.findViewById(R.id.qtvSendInfo)).setText(
//                            generateEggSp(
//                                    bean.getMsg(),
//                                    noticeTitle, bean.getUserName(), bean.getGiftCoin(), HnAppConfigUtil.getCoinName(), bean.getGiftName()
//                            )
//                    );
//                    FrescoExtKt.setControllerDefUrl(mAlchemicalView.findViewById(R.id.mIvEggGiftLogo), bean.getGiftIcon());
//                    ((TextView) mAlchemicalView.findViewById(R.id.mTvEggGiftNum)).setText("x" + bean.getGiftNumber());
//                    mFrameNotify.setVisibility(View.VISIBLE);
//                    mFrameNotify.startAnimation(showAnima);
//                    break;
//
//                case HnRoomNotifyBean.Notify_Cattle: //捕牛飘屏
//                    View mCattledView = LayoutInflater.from(mContext).inflate(R.layout.room_anim_cattle_reward, null);
//                    mFrameNotify.addView(mCattledView);
//                    mCattledView.findViewById(R.id.qtvSendInfo).setSelected(true);
//                    QMUISpanTouchFixTextView qtvSendInfo1 = mCattledView.findViewById(R.id.qtvSendInfo);
//                    qtvSendInfo1.setText(generateSpCattle(
//                            "牛气！" + bean.getUserName() + " 在荒漠捕牛中成功捕获" + bean.getCattleName() + "(x" + bean.getCattleOdd() + "), 获得了" + bean.getGiftName() + "x" + bean.getGiftNumber(),
//                            bean.getCattleName() + "(x" + bean.getCattleOdd() + ")",
//                            bean.getGiftName() + "x" + bean.getGiftNumber()
//                    ));
////                    FrescoExtKt.setControllerDefUrl(mCattledView.findViewById(R.id.mIvEggGiftLogo), bean.getGiftIcon());
//                    mFrameNotify.setVisibility(View.VISIBLE);
//                    mFrameNotify.startAnimation(showAnima);
//                    break;
//                case HnRoomNotifyBean.Notify_Dragon:
//                {
//                    View forestView = LayoutInflater.from(mContext).inflate(R.layout.room_anim_dragon_reward, null);
//                    mFrameNotify.addView(forestView);
//                    forestView.findViewById(R.id.qtvSendInfo).setSelected(true);
//                    StringBuilder stringBuilder = new StringBuilder();
//                    stringBuilder.append("                    恭喜“").append(bean.getUserName()).append("”在")
//                            .append(bean.getGameName()).append("中获得");
//                    int size = bean.getGiftList().size();
//                    for (int i = 0; i < size; i++) {
//                        HnRoomImGiftMsgEntity.DataBean.GiftBean gift = bean.getGiftList().get(i);
//                        stringBuilder.append(gift.getGift_name()).append("x").append(gift.getGift_number());
//                        if (i != size - 1) {
//                            stringBuilder.append(", ");
//                        }
//                    }
////                    stringBuilder.append("]");
//
//                    ((QMUISpanTouchFixTextView) forestView.findViewById(R.id.qtvSendInfo)).setText(stringBuilder.toString());
//                    forestView.findViewById(R.id.mIvEggGiftLogo).setVisibility(View.INVISIBLE);
//                    forestView.findViewById(R.id.mTvEggGiftNum).setVisibility(View.INVISIBLE);
////                    FrescoExtKt.setControllerDefUrl(forestView.findViewById(R.id.mIvEggGiftLogo), bean.getGiftIcon());
////                    ((TextView) forestView.findViewById(R.id.mTvEggGiftNum)).setText("x" + bean.getGiftNumber());
//                    mFrameNotify.setVisibility(View.VISIBLE);
//                    mFrameNotify.startAnimation(showAnima);
//                }
//                break;
//                case HnRoomNotifyBean.Notify_DragonBouns:
//                {
//                    View forestView = LayoutInflater.from(mContext).inflate(R.layout.room_anim_dragon_reward, null);
//                    mFrameNotify.addView(forestView);
//                    forestView.findViewById(R.id.qtvSendInfo).setSelected(true);
//                    StringBuilder stringBuilder = new StringBuilder();
//                    stringBuilder.append("神龙降世，气运逆天！恭喜“").append(bean.getUserName()).append("”寻得")
//                            .append(bean.getGameName()).append("获得,").append(bean.getBouns()+HnAppConfigUtil.getCoinName());
////                    int size = bean.getGiftList().size();
////                    for (int i = 0; i < size; i++) {
////                        HnRoomImGiftMsgEntity.DataBean.GiftBean gift = bean.getGiftList().get(i);
////                        stringBuilder.append("x").append(gift.getGift_number()+HnAppConfigUtil.getCoinName());
////                        if (i != size - 1) {
////                            stringBuilder.append(", ");
////                        }
////                    }
////                    stringBuilder.append("]");
//
//                    ((QMUISpanTouchFixTextView) forestView.findViewById(R.id.qtvSendInfo)).setText(stringBuilder.toString());
//                    forestView.findViewById(R.id.mIvEggGiftLogo).setVisibility(View.INVISIBLE);
//                    forestView.findViewById(R.id.mTvEggGiftNum).setVisibility(View.INVISIBLE);
////                    FrescoExtKt.setControllerDefUrl(forestView.findViewById(R.id.mIvEggGiftLogo), bean.getGiftIcon());
////                    ((TextView) forestView.findViewById(R.id.mTvEggGiftNum)).setText("x" + bean.getGiftNumber());
//                    mFrameNotify.setVisibility(View.VISIBLE);
//                    mFrameNotify.startAnimation(showAnima);
//                }
//                break;

            }
        } catch (Exception e) {
            nextAnim();
        }
    }

    public synchronized void addRoomNotify(HnRoomNotifyBean bean) {
        if (Hawk.get(HnConstants.Setting.APP_In_Background, false)) {
            return;
        }
        if (!HnPrefUtils.getBoolean(HnConstants.Setting.ROOM_ANIM_OPEN, true)) {
            return;
        }
        if (mEnterData == null) mEnterData = new ArrayList<>();
        if (mFrameNotify.getVisibility() != View.VISIBLE) {
            setEnterAnim(bean);
        } else {
            mEnterData.add(bean);
        }
    }

    public void clearAllData() {
        onDestory = true;
        if (showAnima != null) showAnima.cancel();
        if (hideAnima != null) hideAnima.cancel();
        showAnima = null;
        hideAnima = null;
        if (mEnterData != null) mEnterData.clear();
        if (mFrameNotify != null) {
            mFrameNotify.clearAnimation();
            mFrameNotify.removeAllViews();
            mFrameNotify.setVisibility(View.INVISIBLE);
        }

    }

    private SpannableString generateAllRoomSp(String text, String fromUser, String toUser) {
        SpannableString sp = new SpannableString(text);
        sp.setSpan(new QMUITouchableSpan(ContextCompat.getColor(mContext, R.color.color_send_gift_fly),
                ContextCompat.getColor(mContext, R.color.color_send_gift_fly),
                0x00000000, 0x00000000) {
            @Override
            public void onSpanClick(View widget) {
            }
        }, text.indexOf(fromUser), text.indexOf(fromUser) + fromUser.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);

        sp.setSpan(new QMUITouchableSpan(ContextCompat.getColor(mContext, R.color.color_send_gift_fly),
                ContextCompat.getColor(mContext, R.color.color_send_gift_fly),
                0x00000000, 0x00000000) {
            @Override
            public void onSpanClick(View widget) {
            }
        }, text.indexOf(toUser), text.indexOf(toUser) + toUser.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
        return sp;
    }

    private SpannableString generateSpCattle(String text, String cattleName, String giftName) {
        SpannableString sp = new SpannableString(text);
        sp.setSpan(new QMUITouchableSpan(ContextCompat.getColor(mContext, R.color.room_text_color_green),
                ContextCompat.getColor(mContext, R.color.room_text_color_green),
                0x00000000, 0x00000000) {
            @Override
            public void onSpanClick(View widget) {
            }
        }, text.indexOf(cattleName), text.indexOf(cattleName) + cattleName.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
        sp.setSpan(new QMUITouchableSpan(ContextCompat.getColor(mContext, R.color.room_text_color_green),
                ContextCompat.getColor(mContext, R.color.room_text_color_green),
                0x00000000, 0x00000000) {
            @Override
            public void onSpanClick(View widget) {
            }
        }, text.indexOf(giftName), text.indexOf(giftName) + giftName.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
        return sp;
    }
    private SpannableString generateEggSp(String text, String user) {
        SpannableString sp = new SpannableString(text);
        sp.setSpan(new QMUITouchableSpan(ContextCompat.getColor(mContext, R.color.color_send_gift_fly),
                ContextCompat.getColor(mContext, R.color.color_send_gift_fly),
                0x00000000, 0x00000000) {
            @Override
            public void onSpanClick(View widget) {
            }
        }, text.indexOf(user), text.indexOf(user) + user.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
        return sp;
    }

    private SpannableString generateEggSp(String msg, String noticeTitle,
                                          String userName, String giftCoin,
                                          String coinName, String giftName) {
        SpannableString sp = new SpannableString(msg);

        if (msg.contains(noticeTitle)) {
            sp.setSpan(new QMUITouchableSpan(ContextCompat.getColor(mContext, R.color.color_send_gift_fly),
                    ContextCompat.getColor(mContext, R.color.color_send_gift_fly),
                    0x00000000, 0x00000000) {
                @Override
                public void onSpanClick(View widget) {
                }
            }, msg.indexOf(noticeTitle), msg.indexOf(noticeTitle) + noticeTitle.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
        }

        if (msg.contains(userName)) {
            sp.setSpan(new QMUITouchableSpan(ContextCompat.getColor(mContext, R.color.color_send_gift_fly),
                    ContextCompat.getColor(mContext, R.color.color_send_gift_fly),
                    0x00000000, 0x00000000) {
                @Override
                public void onSpanClick(View widget) {
                }
            }, msg.indexOf(userName), msg.indexOf(userName) + userName.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
        }

        if (msg.contains(giftCoin)) {
            sp.setSpan(new QMUITouchableSpan(ContextCompat.getColor(mContext, R.color.color_send_gift_fly),
                    ContextCompat.getColor(mContext, R.color.color_send_gift_fly),
                    0x00000000, 0x00000000) {
                @Override
                public void onSpanClick(View widget) {
                }
            }, msg.indexOf(giftCoin), msg.indexOf(giftCoin) + giftCoin.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
        }

        if (msg.contains(coinName)) {
            sp.setSpan(new QMUITouchableSpan(ContextCompat.getColor(mContext, R.color.color_send_gift_fly),
                    ContextCompat.getColor(mContext, R.color.color_send_gift_fly),
                    0x00000000, 0x00000000) {
                @Override
                public void onSpanClick(View widget) {
                }
            }, msg.indexOf(coinName), msg.indexOf(coinName) + coinName.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
        }

        if (msg.contains(giftName)) {
            sp.setSpan(new QMUITouchableSpan(ContextCompat.getColor(mContext, R.color.color_send_gift_fly),
                    ContextCompat.getColor(mContext, R.color.color_send_gift_fly),
                    0x00000000, 0x00000000) {
                @Override
                public void onSpanClick(View widget) {
                }
            }, msg.indexOf(giftName), msg.indexOf(giftName) + giftName.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
        }
        return sp;
    }

    private SpannableString generateEggSp(String text, String user1, String user2) {
        SpannableString sp = new SpannableString(text);
        sp.setSpan(new QMUITouchableSpan(ContextCompat.getColor(mContext, R.color.color_send_gift_fly),
                ContextCompat.getColor(mContext, R.color.color_send_gift_fly),
                0x00000000, 0x00000000) {
            @Override
            public void onSpanClick(View widget) {
            }
        }, text.indexOf(user1), text.indexOf(user1) + user1.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);

        sp.setSpan(new QMUITouchableSpan(ContextCompat.getColor(mContext, R.color.color_send_gift_fly),
                ContextCompat.getColor(mContext, R.color.color_send_gift_fly),
                0x00000000, 0x00000000) {
            @Override
            public void onSpanClick(View widget) {
            }
        }, text.indexOf(user2), text.indexOf(user2) + user2.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
        return sp;
    }

    private SpannableString generateNuggetSp(String text, String giftName) {
        SpannableString sp = new SpannableString(text);
        sp.setSpan(new QMUITouchableSpan(ContextCompat.getColor(mContext, R.color.color_send_gift_fly),
                ContextCompat.getColor(mContext, R.color.color_send_gift_fly),
                0x00000000, 0x00000000) {
            @Override
            public void onSpanClick(View widget) {
            }
        }, text.indexOf(giftName), text.indexOf(giftName) + giftName.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);

        return sp;
    }

    private static float getDrawableAspectRatio(Drawable drawable) {
        if (drawable == null || drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
            return 0f;
        }
        return (float) drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
    }

    private static int getDrawableDimension(Drawable drawable, boolean width) {
        if (drawable == null) {
            return -1;
        }
        return width ? drawable.getIntrinsicWidth() : drawable.getIntrinsicHeight();
    }

    /**
     * Draws a remote background using the same aspect ratio as the local fallback background.
     * The image is fitted inside that ratio so the remote image is never stretched or cropped.
     */
    private static final class AspectRatioDrawable extends Drawable {
        private final Drawable drawable;
        private final float targetAspectRatio;
        private final int targetIntrinsicWidth;
        private final int targetIntrinsicHeight;

        private AspectRatioDrawable(Drawable drawable, float targetAspectRatio,
                                    int targetIntrinsicWidth, int targetIntrinsicHeight) {
            this.drawable = drawable;
            this.targetAspectRatio = targetAspectRatio;
            this.targetIntrinsicWidth = targetIntrinsicWidth;
            this.targetIntrinsicHeight = targetIntrinsicHeight;
        }

        @Override
        public void draw(Canvas canvas) {
            Rect bounds = getBounds();
            int width = bounds.width();
            int height = bounds.height();
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (width <= 0 || height <= 0 || intrinsicWidth <= 0 || intrinsicHeight <= 0) {
                drawable.setBounds(bounds);
                drawable.draw(canvas);
                return;
            }

            int targetWidth = width;
            int targetHeight = height;
            if (targetAspectRatio > 0f) {
                if ((float) width / height > targetAspectRatio) {
                    targetWidth = Math.round(height * targetAspectRatio);
                } else {
                    targetHeight = Math.round(width / targetAspectRatio);
                }
            }
            float scale = Math.min((float) targetWidth / intrinsicWidth, (float) targetHeight / intrinsicHeight);
            int drawWidth = Math.round(intrinsicWidth * scale);
            int drawHeight = Math.round(intrinsicHeight * scale);
            int left = bounds.left + (width - drawWidth) / 2;
            int top = bounds.top + (height - drawHeight) / 2;
            drawable.setBounds(left, top, left + drawWidth, top + drawHeight);
            drawable.draw(canvas);
        }

        @Override
        public void setAlpha(int alpha) {
            drawable.setAlpha(alpha);
        }

        @Override
        public void setColorFilter(ColorFilter colorFilter) {
            drawable.setColorFilter(colorFilter);
        }

        @Override
        public int getOpacity() {
            return PixelFormat.TRANSLUCENT;
        }

        @Override
        public int getIntrinsicWidth() {
            return targetIntrinsicWidth > 0 ? targetIntrinsicWidth : drawable.getIntrinsicWidth();
        }

        @Override
        public int getIntrinsicHeight() {
            return targetIntrinsicHeight > 0 ? targetIntrinsicHeight : drawable.getIntrinsicHeight();
        }

        @Override
        public boolean isStateful() {
            return drawable.isStateful();
        }

        @Override
        protected boolean onStateChange(int[] state) {
            return drawable.setState(state);
        }

        @Override
        protected boolean onLevelChange(int level) {
            return drawable.setLevel(level);
        }
    }
}
