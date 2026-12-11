package com.yuyin.live.room.manager;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;

import com.hn.library.config.HnConstants;
import com.hn.library.utils.HnLogUtils;
import com.orhanobut.hawk.Hawk;
import com.hn.library.ext.SVGALoadUtilKt;
import com.yuyin.live.ui.gift.biganim.HnBigGiftBean;
import com.opensource.svgaplayer.SVGACallback;
import com.opensource.svgaplayer.SVGADrawable;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAParser;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.yuyin.live.R;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/**
 */

public class TtRoomMountManager {
    private static final int MAX_PENDING_MOUNT_COUNT = 4;
    private static final int MAX_SVGA_FRAME_WIDTH = 540;
    private static final int MAX_SVGA_FRAME_HEIGHT = 960;
    private Context mContext;
    private FrameLayout mFrameMount;
    public List<HnBigGiftBean> mEnterData;
    private boolean onDestory = false;
    private String mDecrypt;
    private String mCurrentMountKey;
    private SVGAImageView mCurrentSvgaImage;
    private SVGAParser mMountParser;
    private boolean mHostStopped;

    public TtRoomMountManager() {
    }


    public TtRoomMountManager(FrameLayout mFrameMount, Context mContext) {
        this.mContext = mContext;
        this.mFrameMount = mFrameMount;
        this.mMountParser = new SVGAParser(mContext.getApplicationContext());
        onDestory = false;


    }

    private void nextAnim() {
        if (onDestory) return;
        if (mContext == null || mFrameMount == null) return;
        clearCurrentAnimView(false);
        if (mFrameMount.getVisibility() == View.INVISIBLE || mFrameMount.getVisibility() == View.GONE) {
            if (mEnterData != null && mEnterData.size() > 0) {
                HnBigGiftBean chatBean = mEnterData.get(0);
                mEnterData.remove(0);
                setEnterAnim(chatBean);
            }
        }
    }

    /**
     * 进场动画
     */
    private void setEnterAnim(HnBigGiftBean bean) {
        if (mFrameMount == null || mContext == null) return;
        try {
            if (mFrameMount.getChildCount() != 0) {
                clearCurrentAnimView(false);
            }
            View view = LayoutInflater.from(mContext).inflate(R.layout.room_enter_mount_layout, null);
            mFrameMount.addView(view, new FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.MATCH_PARENT,
                    FrameLayout.LayoutParams.MATCH_PARENT));
            SVGAImageView mSVGAImage = view.findViewById(R.id.mSVGAImage);
            mCurrentSvgaImage = mSVGAImage;
            mCurrentMountKey = buildMountKey(bean);
            mSVGAImage.setClearsAfterStop(true);
            mSVGAImage.setClearsAfterDetached(true);
            mSVGAImage.setScaleType(ImageView.ScaleType.CENTER_CROP);
            mSVGAImage.setCallback(new SVGACallback() {
                @Override
                public void onPause() {
                }

                @Override
                public void onFinished() {
                    if (mSVGAImage != mCurrentSvgaImage) return;
                    clearCurrentAnimView(true);
                    nextAnim();
                }

                @Override
                public void onRepeat() {
                }

                @Override
                public void onStep(int i, double v) {
                }
            });

            mFrameMount.setVisibility(View.VISIBLE);
            startSvgaAnimation(bean, mSVGAImage);
        } catch (Exception e) {
            nextAnim();
        }
    }


    public void startSvgaAnimation(final HnBigGiftBean mEntity, SVGAImageView mSVGAImage) {
        try {
            if (mEntity != null && !TextUtils.isEmpty(mEntity.getBigGiftUrl())) {
                prepareMountSvgaDecode();
                mDecrypt = SVGALoadUtilKt.loadSVGAWithSecret(mEntity.getBigGiftUrl(), mMountParser, new Function1<SVGAVideoEntity, Unit>() {
                    @Override
                    public Unit invoke(SVGAVideoEntity videoItem) {
                        onResourceReadyEvent(mSVGAImage, mEntity, videoItem);
                        return null;
                    }
                }, () -> {
                    onParseError(mSVGAImage);
                    return null;
                });

            } else {
                clearSvgaImage(mSVGAImage);
                nextAnim();
            }
        } catch (Exception e) {
            clearSvgaImage(mSVGAImage);
            nextAnim();
        }
    }

    private void onParseError(SVGAImageView mSVGAImage){
        if (mSVGAImage != mCurrentSvgaImage || onDestory) {
            return;
        }
        clearCurrentAnimView(true);
        nextAnim();
    }

    private void prepareMountSvgaDecode() {
        int width = mFrameMount != null ? mFrameMount.getWidth() : 0;
        int height = mFrameMount != null ? mFrameMount.getHeight() : 0;
        if ((width <= 0 || height <= 0) && mContext != null) {
            width = mContext.getResources().getDisplayMetrics().widthPixels;
            height = mContext.getResources().getDisplayMetrics().heightPixels;
        }
        if (width > 0 && height > 0 && (width > MAX_SVGA_FRAME_WIDTH || height > MAX_SVGA_FRAME_HEIGHT)) {
            float scale = Math.min(MAX_SVGA_FRAME_WIDTH * 1f / width, MAX_SVGA_FRAME_HEIGHT * 1f / height);
            width = Math.max(1, Math.round(width * scale));
            height = Math.max(1, Math.round(height * scale));
        }
        if (width > 0 && height > 0 && mMountParser != null) {
            mMountParser.setFrameSize(width, height);
        }
    }

    private void onResourceReadyEvent(SVGAImageView mSVGAImage,HnBigGiftBean mEntity,SVGAVideoEntity videoItem){
        if (mSVGAImage == null || mSVGAImage != mCurrentSvgaImage || mContext == null
                || mHostStopped || onDestory) {
            videoItem.clear();
            return;
        }
        videoItem.setAntiAlias(false);
        if (!TextUtils.isEmpty(mEntity.getGiftName())) {
            if (mEntity.getGiftName().contains("骑士")) {
                SVGADynamicEntity dynamicEntity = new SVGADynamicEntity();
                dynamicEntity.setHidden(true, "psd_1248");
                SVGADrawable drawable = new SVGADrawable(videoItem, dynamicEntity);
                mSVGAImage.setImageDrawable(drawable);
            } else if (mEntity.getGiftName().contains("男爵")) {
                SVGADynamicEntity dynamicEntity = new SVGADynamicEntity();
                dynamicEntity.setHidden(true, "psd_17");
                SVGADrawable drawable = new SVGADrawable(videoItem, dynamicEntity);
                mSVGAImage.setImageDrawable(drawable);
            } else if (mEntity.getGiftName().contains("子爵")) {
                SVGADynamicEntity dynamicEntity = new SVGADynamicEntity();
                dynamicEntity.setHidden(true, "psd_1319");
                SVGADrawable drawable = new SVGADrawable(videoItem, dynamicEntity);
                mSVGAImage.setImageDrawable(drawable);
            } else if (mEntity.getGiftName().contains("伯爵")) {
                SVGADynamicEntity dynamicEntity = new SVGADynamicEntity();
                dynamicEntity.setHidden(true, "psd_1602");
                SVGADrawable drawable = new SVGADrawable(videoItem, dynamicEntity);
                mSVGAImage.setImageDrawable(drawable);
            } else if (mEntity.getGiftName().contains("侯爵")) {
                SVGADynamicEntity dynamicEntity = new SVGADynamicEntity();
                dynamicEntity.setHidden(true, "psd_1857");
                SVGADrawable drawable = new SVGADrawable(videoItem, dynamicEntity);
                mSVGAImage.setImageDrawable(drawable);
            } else if (mEntity.getGiftName().contains("公爵")) {
                SVGADynamicEntity dynamicEntity = new SVGADynamicEntity();
                dynamicEntity.setHidden(true, "psd_2003");
                SVGADrawable drawable = new SVGADrawable(videoItem, dynamicEntity);
                mSVGAImage.setImageDrawable(drawable);
            } else if (mEntity.getGiftName().contains("君王")) {
                SVGADynamicEntity dynamicEntity = new SVGADynamicEntity();
                dynamicEntity.setHidden(true, "psd_2277");
                SVGADrawable drawable = new SVGADrawable(videoItem, dynamicEntity);
                mSVGAImage.setImageDrawable(drawable);
            } else {
                if (mSVGAImage != null)
                    mSVGAImage.setVideoItem(videoItem);
            }
        } else {
            if (mSVGAImage != null)
                mSVGAImage.setVideoItem(videoItem);
        }
        if (mSVGAImage != null) {
            mSVGAImage.startAnimation();
        }
    }

    public synchronized void addMount(HnBigGiftBean bean) {
        if (bean == null || mFrameMount == null || mHostStopped || onDestory
                || TextUtils.isEmpty(bean.getBigGiftUrl())) {
            return;
        }
        if(Hawk.get(HnConstants.Setting.APP_In_Background,false)){
            return;
        }
        if (isDuplicateMount(bean)) {
            return;
        }
        if (mEnterData == null) mEnterData = new ArrayList<>();
        if (mFrameMount.getVisibility() != View.VISIBLE) {
            setEnterAnim(bean);
        } else {
            trimPendingQueueForNewMount();
            mEnterData.add(bean);
        }
    }
    public void clear() {
        if (mEnterData != null) mEnterData.clear();
        clearCurrentAnimView(true);
    }
    public void clearAllData() {
        onDestory = true;
        mHostStopped = true;
        if (mEnterData != null) mEnterData.clear();
        clearCurrentAnimView(true);
    }

    public synchronized void onHostStop() {
        mHostStopped = true;
        clear();
    }

    public synchronized void onHostResume() {
        if (!onDestory) {
            mHostStopped = false;
        }
    }

    private boolean isDuplicateMount(HnBigGiftBean bean) {
        String key = buildMountKey(bean);
        if (TextUtils.isEmpty(key)) {
            return false;
        }
        if (key.equals(mCurrentMountKey)) {
            return true;
        }
        if (mEnterData == null || mEnterData.isEmpty()) {
            return false;
        }
        for (HnBigGiftBean pendingBean : mEnterData) {
            if (key.equals(buildMountKey(pendingBean))) {
                return true;
            }
        }
        return false;
    }

    private String buildMountKey(HnBigGiftBean bean) {
        if (bean == null) {
            return "";
        }
        if (!TextUtils.isEmpty(bean.getBigGiftUrl())) {
            return bean.getBigGiftUrl();
        }
        return bean.getGiftid();
    }

    private void trimPendingQueueForNewMount() {
        if (mEnterData == null) {
            return;
        }
        while (mEnterData.size() >= MAX_PENDING_MOUNT_COUNT) {
            mEnterData.remove(0);
        }
    }

    private void clearCurrentAnimView(boolean releaseDecryptFile) {
        clearSvgaImage(mCurrentSvgaImage);
        mCurrentSvgaImage = null;
        mCurrentMountKey = null;
        if (releaseDecryptFile) {
            releaseDecryptFile();
        }
        if (mFrameMount != null) {
            mFrameMount.clearAnimation();
            mFrameMount.removeAllViews();
            mFrameMount.setVisibility(View.GONE);
        }
    }

    private void clearSvgaImage(SVGAImageView svgaImage) {
        if (svgaImage == null) {
            return;
        }
        try {
            svgaImage.setCallback(null);
            svgaImage.stopAnimation(true);
            svgaImage.clearAnimation();
            svgaImage.clear();
        } catch (Exception e) {
        }
    }

    private void releaseDecryptFile() {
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
        mDecrypt = null;
    }

}
