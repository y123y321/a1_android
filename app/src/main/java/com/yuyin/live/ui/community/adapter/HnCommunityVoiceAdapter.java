package com.yuyin.live.ui.community.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.NinePatchDrawable;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.config.HnConstants;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.glide.GlideUtil;
import com.hn.library.utils.DataTimeUtils;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.spantext.QMUISpanTouchFixTextView;
import com.hn.library.view.spantext.QMUITouchableSpan;
import com.rance.chatui.util.ChatUiUtils;
import com.rance.chatui.util.MediaManager;
import com.reslibrarytwo.model.HnCommunityListModel;
import com.videolibrary.jzvd.Jzvd;
import com.yuyin.live.R;
import com.yuyin.live.ui.community.activity.HnCommunityVoiceTipActivity;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


/**
 *
 */

public class HnCommunityVoiceAdapter extends BaseQuickAdapter<HnCommunityListModel.DBean.ItemsBean, BaseViewHolder> implements LoadMoreModule {

    private ImageView mIvVoiceTint, mIvVoicePlay;
    private boolean mVoicePlaying = false;
    private String mPlayVoiceCommunityId;
    private Pattern mPattern;
    private String regex = "#(\\w+?)#";
//     private   String regex = "#[^#]+?#";

    public HnCommunityVoiceAdapter(@Nullable List<HnCommunityListModel.DBean.ItemsBean> data) {
        super(R.layout.adapter_community_voice, data);
        mPattern = Pattern.compile(regex);
        addChildClickViewIds(R.id.mTvZanNum,R.id.mTvReport);
    }


    @Override
    protected void convert(final BaseViewHolder helper, final HnCommunityListModel.DBean.ItemsBean item) {
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvImag), item.getUser_avatar());
        if (!TextUtils.isEmpty(item.getUser_frame_source())) {
            helper.setVisible(R.id.mIvHeadWear, true);
            FrescoExtKt.setControllerHeadWear(helper.getView(R.id.mIvHeadWear), item.getUser_frame_source());
        } else {
            helper.setVisible(R.id.mIvHeadWear, false);
        }
        if (TextUtils.isEmpty(item.getPosts_like_id()) || "0".equals(item.getPosts_like_id())) {
            helper.getView(R.id.mTvZanNum).setSelected(false);
            helper.setTextColor(R.id.mTvZanNum, ContextCompat.getColor(getContext(), R.color.comm_text_color_black_s));
        } else {
            helper.getView(R.id.mTvZanNum).setSelected(true);
            helper.setTextColor(R.id.mTvZanNum, ContextCompat.getColor(getContext(), R.color.community_zan_select_color));
        }
        helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
        helper.setText(R.id.mTvZanNum, HnUtils.setNoPoint(item.getShort_posts_like_num() + ""));
        helper.setText(R.id.mTvVoiceLong, item.getShort_posts_media_duration() + "″");
        if ("Y".equals(item.getUser_is_superadmin())) {
            helper.setGone(R.id.mTvAdmin, false);
            helper.setGone(R.id.mIvVip, true);
        } else {
            helper.setGone(R.id.mTvAdmin, true);
        }
        //时间
        if (!TextUtils.isEmpty(item.getCreate_time())) {
            helper.setText(R.id.mTvTime, DataTimeUtils.timecha(item.getCreate_time()));
        } else {
            helper.setText(R.id.mTvTime, DataTimeUtils.timecha(System.currentTimeMillis() / 1000 + ""));
        }
        final QMUISpanTouchFixTextView mTvContent = helper.getView(R.id.mTvContent);
        mTvContent.setMovementMethodDefault();
        mTvContent.setNeedForceEventToParent(true);
        mTvContent.setText(generateSp(item.getShort_posts_word()));

        if (item.getUser_bubble_info() != null) {
            if (!TextUtils.isEmpty(item.getUser_bubble_info().getUser_bubble_9patch())) {
                Glide.with(getContext())
                        .asBitmap()
                        .load(item.getUser_bubble_info().getUser_bubble_9patch())//签到整体 背景
                        .diskCacheStrategy(DiskCacheStrategy.RESOURCE)
                        .into(new SimpleTarget<Bitmap>() {
                            @Override
                            public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                                if (NinePatch.isNinePatchChunk(resource.getNinePatchChunk())) {
                                    NinePatchDrawable drawable = new NinePatchDrawable(resource, resource.getNinePatchChunk(), new Rect(), null);
                                    helper.getView(R.id.mRlVoiceClick).setBackground(drawable);    //设置背景
                                }else {
                                    NinePatchDrawable drawable = new NinePatchDrawable(resource, GlideUtil.createNinePic(resource.getWidth(),resource.getHeight()), new Rect(), null);
                                    helper.getView(R.id.mRlVoiceClick).setBackground(drawable);    //设置背景
                                }
                            }        //设置宽高
                });

            } else {
                helper.getView(R.id.mRlVoiceClick).setBackgroundResource(R.drawable.bbs_shape_voice_bg);
            }
            ChatUiUtils.setBubbleGif(item.getUser_bubble_info().getUser_bubble_gif_list(),
                    helper.getView(R.id.mIvLeftTop),
                    helper.getView(R.id.mIvLeftBottom),
                    helper.getView(R.id.mIvRightTop),
                    helper.getView(R.id.mIvRightBottom),
                    helper.getView(R.id.mIvBigLeftBottom),
                    helper.getView(R.id.mIvBigRightBottom));
        } else {
            helper.getView(R.id.mRlVoiceClick).setBackgroundResource(R.drawable.bbs_shape_voice_bg);
            ChatUiUtils.setBubbleGif(null,
                    helper.getView(R.id.mIvLeftTop),
                    helper.getView(R.id.mIvLeftBottom),
                    helper.getView(R.id.mIvRightTop),
                    helper.getView(R.id.mIvRightBottom),
                    helper.getView(R.id.mIvBigLeftBottom),
                    helper.getView(R.id.mIvBigRightBottom));
        }


        if (!TextUtils.isEmpty(mPlayVoiceCommunityId)
                && mPlayVoiceCommunityId.equals(item.getShort_posts_id())
                && mVoicePlaying) {
            if (mIvVoiceTint != null) {
                mIvVoiceTint.setImageResource(R.drawable.pinkbf_00000);
                mIvVoiceTint = null;
            }
            if (mIvVoicePlay != null) {
                mIvVoicePlay.setImageResource(R.drawable.icon_user_home_voice_play);
                mIvVoicePlay = null;
            }
            mIvVoicePlay = helper.getView(R.id.mIvVoicePlay);
            mIvVoicePlay.setImageResource(R.drawable.icon_user_home_voice_stop);

            mIvVoiceTint = helper.getView(R.id.mIvVoiceAnim);
            mIvVoiceTint.setImageResource(R.drawable.anim_voice_sound_red);
            ((AnimationDrawable) mIvVoiceTint.getDrawable()).start();
        }

        helper.getView(R.id.mIvVoicePlay).setOnClickListener(view -> {
            if (HnPrefUtils.getBoolean(HnConstants.Setting.IS_IN_CALL_VOICE, false)) {
                HnToastUtils.showCenterToast("当前正在通话中，结束通话再来吧");
                return;
            }

            Jzvd.releaseAllVideos();

            if (!TextUtils.isEmpty(mPlayVoiceCommunityId)
                    && mPlayVoiceCommunityId.equals(item.getShort_posts_id())
                    && mVoicePlaying) {
                mVoicePlaying = !mVoicePlaying;
                MediaManager.pause();
                HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
                MediaManager.release();
                if (mIvVoiceTint != null) {
                    mIvVoiceTint.setImageResource(R.drawable.pinkbf_00000);
                    mIvVoiceTint = null;
                }
                if (mIvVoicePlay != null) {
                    mIvVoicePlay.setImageResource(R.drawable.icon_user_home_voice_play);
                    mIvVoicePlay = null;
                }
            } else {
                if (TextUtils.isEmpty(item.getShort_posts_voice_url())) return;
                mVoicePlaying = !mVoicePlaying;
                MediaManager.pause();
                HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
                MediaManager.release();
                mPlayVoiceCommunityId = item.getShort_posts_id();

                if (mIvVoiceTint != null) {
                    mIvVoiceTint.setImageResource(R.drawable.pinkbf_00000);
                    mIvVoiceTint = null;
                }
                if (mIvVoicePlay != null) {
                    mIvVoicePlay.setImageResource(R.drawable.icon_user_home_voice_play);
                    mIvVoicePlay = null;
                }
                mIvVoicePlay = helper.getView(R.id.mIvVoicePlay);
                mIvVoicePlay.setImageResource(R.drawable.icon_user_home_voice_stop);

                mIvVoiceTint = helper.getView(R.id.mIvVoiceAnim);
                mIvVoiceTint.setImageResource(R.drawable.anim_voice_sound_red);
                ((AnimationDrawable) mIvVoiceTint.getDrawable()).start();


                MediaManager.playSound(item.getShort_posts_voice_url(), mp -> {
                    if (mIvVoiceTint != null) {
                        mIvVoiceTint.setImageResource(R.drawable.pinkbf_00000);
                    }
                    if (mIvVoicePlay != null) {
                        mIvVoicePlay.setImageResource(R.drawable.icon_user_home_voice_play);
                    }
                });
            }

        });


    }

    private SpannableString generateSp(String text) {
        SpannableString sp = new SpannableString(text);
        Matcher m = mPattern.matcher(text);
        while (m.find()) {
            final String tempText = m.group();
            sp.setSpan(new QMUITouchableSpan(ContextCompat.getColor(getContext(), R.color.voice_tip_color),
                    ContextCompat.getColor(getContext(), R.color.voice_tip_color),
                    0x00000000, 0x00000000) {
                @Override
                public void onSpanClick(View widget) {
                    if (getContext() == null) return;
                    HnCommunityVoiceTipActivity.luncher((Activity) getContext(), tempText);
                }
            }, m.start(), m.end(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);

        }
        return sp;
    }
    public void setPlayingStop() {
        mVoicePlaying = false;
        if (mIvVoiceTint != null) {
            mIvVoiceTint.setImageResource(R.drawable.pinkbf_00000);
            mIvVoiceTint = null;
        }
        if (mIvVoicePlay != null) {
            mIvVoicePlay.setImageResource(R.drawable.icon_user_home_voice_play);
            mIvVoicePlay = null;
        }
    }
}
