package com.yuyin.live.ui.fansgroup.manager;

import android.graphics.Color;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;

import com.hn.library.base.BaseActivity;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnUserControl;
import com.hn.library.svga.SVGAUtilKt;
import com.opensource.svgaplayer.SVGACallback;
import com.opensource.svgaplayer.SVGADrawable;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.yuyin.live.R;
import com.yuyin.live.ui.fansgroup.dialog.HnFansGroupSignDialog;
import com.yuyin.live.room.entity.HnFansGroupEntity;

import java.util.ArrayList;
import java.util.List;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/**
 */

public class TtFansGroupMountManager {
    private BaseActivity mContext;
    private FrameLayout mFrameMount;
    public List<HnFansGroupEntity> mEnterData;
    private boolean onDestory = false;
    private boolean isOnLive = false;
    private boolean msIsHost = false;
    private String desUrl;
    private String hostName;
    private boolean meIsHost;

    public void setOnLive(boolean isOnLive){
        this.isOnLive = isOnLive;
    }

    public void setDesUrl(String desUrl) {
        this.desUrl = desUrl;
    }

    public void setMeIsHost(boolean meIsHost) {
        this.meIsHost = meIsHost;
    }

    public void setHostName(String hostName) {
        this.hostName = hostName;
    }

    public TtFansGroupMountManager() {
    }


    public TtFansGroupMountManager(boolean msIsHost,FrameLayout mFrameMount, BaseActivity mContext) {
        this.msIsHost = msIsHost;
        this.mContext = mContext;
        this.mFrameMount = mFrameMount;
        onDestory = false;


    }

    private void nextAnim() {
        if (onDestory) return;
        if (mContext == null || mFrameMount == null) return;
        mFrameMount.clearAnimation();
        mFrameMount.setVisibility(View.GONE);
        mFrameMount.removeAllViews();
        if (mFrameMount.getVisibility() == View.INVISIBLE || mFrameMount.getVisibility() == View.GONE) {
            if (mEnterData != null && mEnterData.size() > 0) {
                HnFansGroupEntity chatBean = mEnterData.get(0);
                mEnterData.remove(0);
                setEnterAnim(chatBean);
            }
        }
    }

    /**
     * 进场动画
     */
    private void setEnterAnim(HnFansGroupEntity bean) {
        if (mFrameMount == null || mContext == null) return;
        try {
            if (mFrameMount.getChildCount() != 0) mFrameMount.removeAllViews();
            View view = LayoutInflater.from(mContext).inflate(R.layout.room_fans_group_mount_layout, null);
            mFrameMount.addView(view);
            SVGAImageView mSVGAImage = view.findViewById(R.id.mSVGAImage);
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
                    if (HnConstants.RoomImMsg.FANS_GROUP_JOIN.equals(bean.getMsg_type())){
                        if (bean.getJoinModel() != null && HnUserControl.getInstance().isMe(bean.getJoinModel().getUser_id())){
                            //自己加入成功
                            if (mContext != null){
                                HnFansGroupSignDialog
                                        .newInstance(bean.getRoom_owner_user_id(),desUrl,hostName,meIsHost)
                                        .show(mContext.getSupportFragmentManager(),"");
                            }
                        }
                    }else if (HnConstants.RoomImMsg.FANS_GROUP_LEVEL_UP.equals(bean.getMsg_type())){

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
            mFrameMount.setVisibility(View.VISIBLE);
            startSvgaAnimation(bean, mSVGAImage);
        } catch (Exception e) {
            nextAnim();
        }
    }



    public void startSvgaAnimation(final HnFansGroupEntity d, SVGAImageView mSVGAImage) {
        try {
            if (d != null && !TextUtils.isEmpty(d.getSvga_path())) {
                SVGAUtilKt.loadSVGAFromAssets(mSVGAImage, d.getSvga_path(), new Function1<SVGAVideoEntity, Unit>() {
                    @Override
                    public Unit invoke(SVGAVideoEntity videoItem) {
                        if (mSVGAImage == null || mContext == null || onDestory) {
                            return null;
                        }
                        SVGADynamicEntity dynamicEntity = new SVGADynamicEntity();
                        if (HnConstants.RoomImMsg.FANS_GROUP_JOIN.equals(d.getMsg_type())) {
                            if (!TextUtils.isEmpty(d.getUser_avatar())) {
                                dynamicEntity.setDynamicImage(d.getUser_avatar(), "psd_61");
                            }
                            TextPaint textPaint = new TextPaint();
                            textPaint.setColor(Color.parseColor("#F7E8BF"));
                            textPaint.setTextSize(28);
                            if (msIsHost) {
                                dynamicEntity.setDynamicText("", textPaint, "psd_57");
                            } else {
                                if (d.getJoinModel() != null) {
                                    if (HnUserControl.getInstance().isMe(d.getJoinModel().getUser_id())) {
                                        if (!TextUtils.isEmpty(d.getJoinModel().getFans_number())) {
                                            dynamicEntity.setDynamicText("你是第" + d.getJoinModel().getFans_number() + "位粉丝团成员", textPaint, "psd_57");
                                        } else {
                                            dynamicEntity.setDynamicText("恭喜成功加入粉丝团", textPaint, "psd_57");
                                        }
                                    } else {
                                        dynamicEntity.setDynamicText("", textPaint, "psd_57");
                                    }
                                }

                            }
                        } else if (HnConstants.RoomImMsg.FANS_GROUP_LEVEL_UP.equals(d.getMsg_type())) {
                            if (!TextUtils.isEmpty(d.getUser_avatar())) {
                                dynamicEntity.setDynamicImage(d.getUser_avatar(), "psd_27");
                            }
                            TextPaint textPaint = new TextPaint();
                            textPaint.setShadowLayer(3, 2, 2, 0xff000000);
                            textPaint.setColor(Color.WHITE);
                            textPaint.setTextSize(40);
                            dynamicEntity.setDynamicText(d.getUser_nickname(), textPaint, "psd_33");
                            TextPaint textLevel = new TextPaint();
                            textLevel.setColor(Color.parseColor("#F7E8BF"));
                            textLevel.setTextSize(28);
                            dynamicEntity.setDynamicText("粉丝团当前等级" + d.getCurrent_level() + "级", textLevel, "psd_25");
                        }
                        SVGADrawable drawable = new SVGADrawable(videoItem, dynamicEntity);
                        if (mSVGAImage != null) {
                            mSVGAImage.setImageDrawable(drawable);
                            mSVGAImage.stepToFrame(0, true);
                        }
                        return null;
                    }
                }, () -> {
                    if (mSVGAImage != null) {
                        mSVGAImage.stopAnimation(true);
                        mSVGAImage.clearAnimation();
                    }
                    nextAnim();
                    return null;
                });
            } else {
                if (mSVGAImage != null) {
                    mSVGAImage.stopAnimation(true);
                    mSVGAImage.clearAnimation();
                }
                nextAnim();
            }
        } catch (Exception e) {
            if (mSVGAImage != null) {
                mSVGAImage.stopAnimation(true);
                mSVGAImage.clearAnimation();
            }
            nextAnim();
        }
    }

    public synchronized void addMount(HnFansGroupEntity d) {
        if (mEnterData == null) {
            mEnterData = new ArrayList<>();
        }
        if (d == null) return;
        switch (d.getMsg_type()){
            case HnConstants.RoomImMsg.FANS_GROUP_JOIN://加入粉丝团
                d.setSvga_path("fans_group_user_join_success.svga");
                break;
            case HnConstants.RoomImMsg.FANS_GROUP_LEVEL_UP://粉丝团升级
                if (!TextUtils.isEmpty(d.getNameplate_level())){
                    if ("1".equals(d.getNameplate_level())){
                        d.setSvga_path("fans_group_user_level_up_1.svga");
                    }else if ("2".equals(d.getNameplate_level())){
                        d.setSvga_path("fans_group_user_level_up_2.svga");
                    }else if ("3".equals(d.getNameplate_level())){
                        d.setSvga_path("fans_group_user_level_up_3.svga");
                    }else if ("4".equals(d.getNameplate_level())){
                        d.setSvga_path("fans_group_user_level_up_4.svga");
                    }else if ("5".equals(d.getNameplate_level())){
                        d.setSvga_path("fans_group_user_level_up_5.svga");
                    }else if ("6".equals(d.getNameplate_level())){
                        d.setSvga_path("fans_group_user_level_up_6.svga");
                    }else {
                        d.setSvga_path("fans_group_user_level_up_1.svga");
                    }
                }
                break;
        }
        if (mFrameMount.getVisibility() != View.VISIBLE) {
            setEnterAnim(d);
        } else {
            mEnterData.add(d);
        }
    }
    public void clear() {
        if (mEnterData != null) mEnterData.clear();
        if (mFrameMount != null) {
            mFrameMount.removeAllViews();
            mFrameMount.setVisibility(View.GONE);
        }

    }
    public void clearAllData() {
        onDestory = true;
        if (mEnterData != null) mEnterData.clear();
        if (mFrameMount != null) {
            mFrameMount.removeAllViews();
            mFrameMount.setVisibility(View.GONE);
        }

    }

}
