package com.yuyin.live.ui.user.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.app.Activity;
import android.media.MediaPlayer;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.base.BaseActivity;
import com.hn.library.config.HnConstants;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.progressbar.progress.MagicProgressCircle;
import com.hn.library.svga.SVGAUtilKt;
import com.hn.library.utils.DateUtils;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.view.spantext.QMUISpanTouchFixTextView;
import com.hn.library.view.spantext.QMUITouchableSpan;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.rance.chatui.util.HnOnPreparedListener;
import com.rance.chatui.util.MediaManager;
import com.reslibrarytwo.model.HnHomeVoiceRecommendModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.community.activity.HnCommunityVoiceTipActivity;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.room.activity.HnRoomReportActivity;

import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/**
 */

public class HnMatchAdapter extends BaseQuickAdapter<HnHomeVoiceRecommendModel.DBean.ListBean, BaseViewHolder> {
    private Pattern mPattern;
    private String regex = "#(\\w+?)#";
    //     private   String regex = "#[^#]+?#";
    private ImageView mIvVoicePlay;
    private boolean mVoicePlaying = false;
    private String mPlayVoiceUserId;
    private long clickTime = 0;

    private Disposable mChatObservable;
    private MagicProgressCircle mProgress;
    private SVGAImageView mSVGAImage;

    public HnMatchAdapter(@Nullable List<HnHomeVoiceRecommendModel.DBean.ListBean> data) {
        super(R.layout.adapter_match, data);
        mPattern = Pattern.compile(regex);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnHomeVoiceRecommendModel.DBean.ListBean item) {
        FrescoExtKt.setControllerDefUrlNoPlace( helper.getView(R.id.mIvImg),item.getUser_avatar());

        if (TextUtils.isEmpty(item.getUser_enter_room_id()) || "0".equals(item.getUser_enter_room_id())) {
            helper.setGone(R.id.mTvInRoom, true);
        } else {
            helper.setGone(R.id.mTvInRoom, false);
        }

        QMUISpanTouchFixTextView mTvTitleAndTopic = helper.getView(R.id.mTvTitleAndTopic);
        mTvTitleAndTopic.setMovementMethodDefault();
        mTvTitleAndTopic.setNeedForceEventToParent(false);
        mTvTitleAndTopic.setText(generateSp(item.getShort_posts_word()));
        helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));

        helper.setGone(R.id.mIvOnline, !"Y".equals(item.getUser_online_flg()));
        RelativeLayout mRlHead = helper.getView(R.id.mRlHead);
        if (HnConstants.BOY.equals(item.getUser_gender())) {
            mRlHead.setBackground(ContextCompat.getDrawable(getContext(),R.drawable.shape_boyblue_gradient_round));
        } else {
            mRlHead.setBackground(ContextCompat.getDrawable(getContext(),R.drawable.shape_girlred_gradient_round));
        }
        if (TextUtils.isEmpty(item.getUser_city()) && !"保密".equals(item.getUser_city())) {
            helper.setText(R.id.mTvCity, "保密");
        } else {
            helper.setText(R.id.mTvCity, item.getUser_city());
        }
        if (TextUtils.isEmpty(item.getUser_birth())) {
            helper.setText(R.id.mTvAge, "保密");
        } else {
            helper.setText(R.id.mTvAge, DateUtils.getAge(item.getUser_birth() + "") + "岁");
        }

        if (TextUtils.isEmpty(item.getUser_constellation())) {
            if (TextUtils.isEmpty(item.getUser_birth())) {
                helper.setText(R.id.mTvStar, "保密");
            } else {
                helper.setText(R.id.mTvStar, DateUtils.getUserStar(item.getUser_birth()));
            }
        } else {
            helper.setText(R.id.mTvStar, item.getUser_constellation());
        }

        helper.setImageResource(R.id.mIvPlay, R.drawable.icon_match_play);

        if (getData().indexOf(item) == 0) {
            mVoicePlaying = true;
            MediaManager.pause();
            HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
            MediaManager.release();
            mPlayVoiceUserId = item.getShort_posts_id();

            if (mIvVoicePlay != null) {
                mIvVoicePlay.setImageResource(R.drawable.icon_match_play);
                mIvVoicePlay = null;
            }
            mIvVoicePlay = helper.getView(R.id.mIvPlay);
            mIvVoicePlay.setImageResource(R.drawable.icon_match_stop);


            MediaManager.playSound(item.getShort_posts_voice_url(), new MediaPlayer.OnCompletionListener() {
                @Override
                public void onCompletion(MediaPlayer mediaPlayer) {
                    mVoicePlaying = false;
                    if (mIvVoicePlay != null) {
                        mIvVoicePlay.setImageResource(R.drawable.icon_match_play);
                    }
                    startAnim(helper.getView(R.id.mSVGAImage), false);
                    closeObservable();
                }
            }, new HnOnPreparedListener() {
                @Override
                public void onPreparedListener() {
                    startAnim(helper.getView(R.id.mSVGAImage), true);
                    if (mProgress != null) {
                        mProgress.setPercent(0);
                        mProgress = null;
                    }
                    mProgress = helper.getView(R.id.mProgressCircle);
                    startObservable();
                }
            });
        }

        helper.getView(R.id.mIvPlay).setOnClickListener(view -> {
            if (TextUtils.isEmpty(item.getShort_posts_voice_url())) return;
            if (!TextUtils.isEmpty(mPlayVoiceUserId)
                    && mPlayVoiceUserId.equals(item.getShort_posts_id())
                    && mVoicePlaying) {
                mVoicePlaying = false;
                MediaManager.pause();
                HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
                MediaManager.release();
                if (mIvVoicePlay != null) {
                    mIvVoicePlay.setImageResource(R.drawable.icon_match_play);
                    mIvVoicePlay = null;
                }
                startAnim(helper.getView(R.id.mSVGAImage), false);
                closeObservable();
            } else {
                if (TextUtils.isEmpty(item.getShort_posts_voice_url())) return;
                mVoicePlaying = true;
                MediaManager.pause();
                HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
                MediaManager.release();
                mPlayVoiceUserId = item.getShort_posts_id();

                if (mIvVoicePlay != null) {
                    mIvVoicePlay.setImageResource(R.drawable.icon_match_play);
                    mIvVoicePlay = null;
                }
                mIvVoicePlay = helper.getView(R.id.mIvPlay);
                mIvVoicePlay.setImageResource(R.drawable.icon_match_stop);


                MediaManager.playSound(item.getShort_posts_voice_url(), new MediaPlayer.OnCompletionListener() {
                    @Override
                    public void onCompletion(MediaPlayer mediaPlayer) {
                        mVoicePlaying = false;
                        if (mIvVoicePlay != null) {
                            mIvVoicePlay.setImageResource(R.drawable.icon_match_play);
                        }
                        startAnim(helper.getView(R.id.mSVGAImage), false);
                        closeObservable();
                    }
                }, new HnOnPreparedListener() {
                    @Override
                    public void onPreparedListener() {
                        startAnim(helper.getView(R.id.mSVGAImage), true);

                        if (mProgress != null) {
                            mProgress.setPercent(0);
                            mProgress = null;
                        }
                        mProgress = helper.getView(R.id.mProgressCircle);
                        startObservable();
                    }
                });

            }
        });

        helper.getView(R.id.mIvReport).setOnClickListener(view -> HnRoomReportActivity.luncher((Activity) getContext(), item.getUser_id(), item.getUser_nickname(), false));
        helper.getView(R.id.mIvImg).setOnClickListener(view -> HnUserHomeActivity.luncher((Activity) getContext(), item.getUser_id()));
        helper.getView(R.id.mTvInRoom).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (TextUtils.isEmpty(item.getUser_enter_room_id()) || "0".equals(item.getUser_enter_room_id()))
                    return;
                HnRoomEnterActivity.luncher((BaseActivity) getContext(), item.getUser_enter_room_id(), false, "",item.getUser_id());
            }
        });
    }


    public void setPlayingStop() {
        mVoicePlaying = false;
        if (mIvVoicePlay != null) {
            mIvVoicePlay.setImageResource(R.drawable.icon_match_play);
            mIvVoicePlay = null;
        }
        closeObservable();
        if (this.mSVGAImage != null) {
            mSVGAImage.setVisibility(View.GONE);
            if (mSVGAImage.isAnimating()) {
                mSVGAImage.stopAnimation();
            }
        }
    }

    private SpannableString generateSp(String text) {
        SpannableString sp = new SpannableString(text);
        Matcher m = mPattern.matcher(text);
        while (m.find()) {
            final String tempText = m.group();
            sp.setSpan(new QMUITouchableSpan(ContextCompat.getColor(getContext(),R.color.voice_tip_color),
                    ContextCompat.getColor(getContext(),R.color.voice_tip_color),
                    0x00000000, 0x00000000) {
                @Override
                public void onSpanClick(View widget) {
                    if (getContext() == null) return;
                    if (System.currentTimeMillis() - clickTime < 1000) return;
                    clickTime = System.currentTimeMillis();
                    HnCommunityVoiceTipActivity.luncher((Activity) getContext(), tempText);
                }
            }, m.start(), m.end(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);

        }
        return sp;
    }


    private void startAnim(SVGAImageView mSVGAImage, boolean play) {
        if (mSVGAImage == null) return;
        if (this.mSVGAImage != null) {
            this.mSVGAImage = null;
        }
        this.mSVGAImage = mSVGAImage;
        if (play) {
            try {
                mSVGAImage.setVisibility(View.VISIBLE);
                SVGAUtilKt.loadSVGAFromAssets(mSVGAImage, "match_music_anim.svga", new Function1<SVGAVideoEntity, Unit>() {
                    @Override
                    public Unit invoke(SVGAVideoEntity videoItem) {
                        if (mSVGAImage != null) {
                            mSVGAImage.setVideoItem(videoItem);
                            mSVGAImage.stepToFrame(0, true);
                        }
                        return null;
                    }
                }, () -> null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (mSVGAImage.isAnimating()) {
            mSVGAImage.stopAnimation();
            mSVGAImage.setVisibility(View.GONE);
        }


    }

    private void startObservable() {
        if (mChatObservable != null) mChatObservable.dispose();
        mChatObservable = Observable.interval(1, 100, TimeUnit.MILLISECONDS)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(aLong -> {
                    if (mProgress != null) {
                        if (MediaManager.getMaxDuration() < 0 || MediaManager.getCurrentPosition() < 0) {
                            mProgress.setPercent(0);
                        } else {
                            mProgress.setPercent((float) MediaManager.getCurrentPosition() / (float) MediaManager.getMaxDuration());
                        }

                    }
                });
    }

    public void closeObservable() {
        if (mChatObservable != null) {
            mChatObservable.dispose();
        }
        if (mProgress != null) {
            mProgress.setPercent(0);
            mProgress = null;
        }

    }
}