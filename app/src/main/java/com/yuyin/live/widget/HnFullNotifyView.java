package com.yuyin.live.widget;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.hn.library.config.NetConstant;
import com.hn.library.manager.HnAppManager;
import com.hn.library.svga.SVGAUtilKt;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.opensource.svgaplayer.SVGADrawable;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.reslibrarytwo.model.HnFullNotifyModel;
import com.yuyin.live.R;
import com.hn.library.ext.SVGALoadUtilKt;
import com.yuyin.live.manager.HnSuperRichConfig;
import com.yuyin.live.utils.HnBitmapUtil;

import java.io.File;
import java.util.LinkedList;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public class HnFullNotifyView {

    private final String TAG = "HnFullNotifyView";

    private static volatile HnFullNotifyView mInstance;
    private View childView;
    private Bitmap mLeftBitmap;
    private LinkedList<HnFullNotifyModel.DataBean> mQueue = new LinkedList<>();

    public static HnFullNotifyView get() {
        if (mInstance == null) {
            synchronized (HnFullNotifyView.class) {
                if (mInstance == null) {
                    mInstance = new HnFullNotifyView();
                }
            }
        }
        return mInstance;
    }

    private FrameLayout getActivityRoot() {
        if (HnAppManager.getInstance().currentActivity() == null) {
            return null;
        }
        try {
            return (FrameLayout) HnAppManager.getInstance().currentActivity().getWindow().getDecorView().findViewById(android.R.id.content);
        } catch (Exception e) {
        }
        return null;
    }

    public void addQueue(HnFullNotifyModel.DataBean data) {
        if (data == null) {
            return;
        }
        mQueue.offer(data);
        if (childView == null) {
            attachToActivity();
        }
    }


    private void attachToActivity() {
        try {
//            if (mQueue.isEmpty() || TextUtils.isEmpty(HnSuperRichConfig.getInstance().getOnlineSvga())) {
            if (mQueue.isEmpty()) {
                return;
            }
            AppCompatActivity act = HnAppManager.getInstance().currentActivity();
            if (act == null || act.isFinishing()) {
                return;
            }
            FrameLayout parentView = getActivityRoot();
            if (parentView == null) {
                return;
            }
            HnLogUtils.e(TAG, "attachToActivity mQueue：" + mQueue.size());
            HnFullNotifyModel.DataBean bean = mQueue.poll();
            if (bean == null || TextUtils.isEmpty(bean.getText())) {
                return;
            }
            childView = LayoutInflater.from(act).inflate(R.layout.view_full_notify, null);
            if (childView == null) {
                return;
            }
            FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(HnUtils.dip2px(act, 360), HnUtils.dip2px(act, 144));
            params.gravity = Gravity.TOP | Gravity.CLIP_HORIZONTAL;
            params.setMargins(0, HnUtils.dip2px(act, 30.0f), 0, 0);
            childView.setLayoutParams(params);
            SVGAImageView mSVGAFull = (SVGAImageView) childView;
            mSVGAFull.setClickable(false);
            mSVGAFull.setClearsAfterStop(true);
            mSVGAFull.setClearsAfterDetached(true);
            mSVGAFull.setLoops(1);
            SVGALoadUtilKt.setSVGAFinishCallBack(mSVGAFull, new Function0<Unit>() {
                @Override
                public Unit invoke() {
                    try {
                        if (mSVGAFull != null) {
                            mSVGAFull.stopAnimation(true);
                            mSVGAFull.clearAnimation();
                            mSVGAFull.clear();
                        }
                        if (mLeftBitmap != null && !mLeftBitmap.isRecycled()) {
                            mLeftBitmap.recycle();
                        }
                        if (act.isFinishing()) {
                            return null;
                        }
                        detachToActivity();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    return null;
                }
            });
//            String url = HnSuperRichConfig.getInstance().getOnlineSvga();
//            if (TextUtils.isEmpty(url)) {
//                detachToActivity();
//                return;
//            }
            Glide.with(HnUiUtils.getContext())
                    .asBitmap()
                    .load(NetConstant.setImageUriMin(bean.getUser_avatar()))
                    .diskCacheStrategy(DiskCacheStrategy.ALL)
                    .skipMemoryCache(true)
                    .centerCrop()
                    .override(120, 120)
                    .into(new SimpleTarget<Bitmap>() {
                        @Override
                        public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                            if (resource!=null&& !resource.isRecycled() ) {
                                mLeftBitmap = HnBitmapUtil.getCirleBitmap(resource);
                            }

//                            SVGAUtilKt.loadSVGAFromUrl(url, new Function1<SVGAVideoEntity, Unit>() {
                            SVGAUtilKt.loadSVGAFromAssets(mSVGAFull, "super_rich_online.svga", new Function1<SVGAVideoEntity, Unit>() {
                                @RequiresApi(api = Build.VERSION_CODES.P)
                                @Override
                                public Unit invoke(SVGAVideoEntity videoItem) {
                                    SVGADynamicEntity entity = new SVGADynamicEntity();
                                    TextPaint textPaint = new TextPaint();
                                    textPaint.setColor(Color.WHITE);
                                    textPaint.setTextSize(22);
                                    textPaint.setFakeBoldText(true);
                                    if (mLeftBitmap != null && !mLeftBitmap.isRecycled()) {
                                        entity.setDynamicImage(mLeftBitmap, "touxiang");
                                    }else {
                                        entity.setDynamicImage(bean.getUser_avatar(), "touxiang");
                                    }

//                    entity.setDynamicText(bean.getText(),textPaint,"psd_2");
                                    entity.setDynamicText(new StaticLayout(
                                            bean.getText(),
                                            0,
                                            bean.getText().length(),
                                            textPaint,
                                            0,
                                            Layout.Alignment.ALIGN_NORMAL,
                                            1.0f,
                                            0.0f,
                                            false
                                    ), "text");

                                    if (mSVGAFull != null && parentView != null && childView != null) {
                                        parentView.addView(childView);
                                        mSVGAFull.setImageDrawable(new SVGADrawable(videoItem, entity));
                                        mSVGAFull.stepToFrame(0, true);
                                    }
                                    return null;
                                }
                            }, () -> {
                                detachToActivity();
                                return null;
                            });
                        }
                    });


        } catch (Exception e) {
            detachToActivity();
        }
    }

    private void detachToActivity() {
        try {
            if (mLeftBitmap != null && !mLeftBitmap.isRecycled()) {
                mLeftBitmap.recycle();
            }
            if (HnAppManager.getInstance().currentActivity() == null || HnAppManager.getInstance().currentActivity().isFinishing() || childView == null) {
                return;
            }

            FrameLayout parentView = getActivityRoot();
            if (parentView == null || childView == null) {
                return;
            }
            if (ViewCompat.isAttachedToWindow(childView)) {
                HnLogUtils.e(TAG, "detachToActivity");
                parentView.removeView(childView);
                childView = null;
                attachToActivity();
            }
        } catch (Exception e) {
            attachToActivity();
        }
    }
}
