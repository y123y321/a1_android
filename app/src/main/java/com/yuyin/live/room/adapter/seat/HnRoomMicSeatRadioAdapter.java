package com.yuyin.live.room.adapter.seat;

import com.hn.library.utils.HnColorfulNicknameUtil;


import android.content.Context;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Message;

import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.hn.library.config.HnConstants;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoGifListener;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.glide.GlideCircleTransform;
import com.hn.library.svga.SVGAUtilKt;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.HnHeadWearContainerView;
import com.hn.library.view.image.HnImageView;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.bean.HnEmojiDownBean;
import com.yuyin.live.R;
import com.hn.library.ext.SVGALoadUtilKt;
import com.yuyin.live.room.entity.HnMicSeatVacancy;
import com.yuyin.live.utils.CommonUtil;

import java.io.File;
import java.util.Iterator;
import java.util.List;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import pl.droidsonroids.gif.GifDrawable;
import com.hn.library.fresco.SizedGifDrawable;
import com.opensource.svgaplayer.utils.AnimationTargetSize;
import pl.droidsonroids.gif.GifImageView;

/**
 * 房间麦序
 */

public class HnRoomMicSeatRadioAdapter extends RecyclerView.Adapter<HnRoomMicSeatRadioAdapter.ViewHolder> {
    public List<HnMicSeatVacancy> mMicData;
    private SparseArray<CountDownTimer> mCountDownMap;
    public Context mContext;
    private String mShowHeart = "N";

    public HnRoomMicSeatRadioAdapter(List<HnMicSeatVacancy> mMicData, Context context) {
        this.mMicData = mMicData;
        this.mContext = context;
        mCountDownMap = new SparseArray<>();
    }

    public ViewHolder onCreateViewHolder(ViewGroup paramViewGroup, int paramInt) {
        return new ViewHolder(LayoutInflater.from(mContext).inflate(R.layout.adapter_room_mic_seat_radio, paramViewGroup, false));
    }

    @Override
    public void onBindViewHolder(ViewHolder mHolder, int position) {
        if (position >= mMicData.size()) return;
        HnMicSeatVacancy mVacancy = mMicData.get(position);
        mVacancy.initAnimator(this.mContext, mHolder.mSVGASpeak);

        switch (position) {
            case 0:
                mHolder.mIvGuardLv.setImageResource(R.drawable.icon_radio_guard_head_3);
                break;
            case 1:
                mHolder.mIvGuardLv.setImageResource(R.drawable.icon_radio_guard_head_2);
                break;
            case 2:
            case 3:
            default:
                mHolder.mIvGuardLv.setImageResource(R.drawable.icon_radio_guard_head_1);
                break;
        }

        if ("Y".equals(mShowHeart)) {
            mHolder.mTvHeart.setVisibility(View.VISIBLE);
            mHolder.mTvHeart.setText(HnUtils.setRoomMicHeart(mVacancy.getSeat().getRoom_seat_heart_value() + ""));
            if (HnConstants.BOY.equals(mVacancy.getSeat().getUser_gender())) {
                mHolder.mTvHeart.setBackground(ContextCompat.getDrawable(mContext,R.drawable.shape_bg_blind_boy));
            } else {
                mHolder.mTvHeart.setBackground(ContextCompat.getDrawable(mContext,R.drawable.shape_bg_blind_girl));
            }
        } else {
            mHolder.mTvHeart.setVisibility(View.GONE);
        }

        mHolder.mIvMicEmoji.setTag(position);
        mHolder.mIvMagical.setTag(R.id.tag_room_magical,position);
        if (mVacancy.getSeat() == null || TextUtils.isEmpty(mVacancy.getSeat().getUser_id()) || "0".equals(mVacancy.getSeat().getUser_id())) {
            switch (position) {
                case 0:
                    mHolder.mTvMicName.setText(R.string.radio_guard_lv_3);
                    break;
                case 1:
                    mHolder.mTvMicName.setText(R.string.radio_guard_lv_2);
                    break;
                case 2:
                case 3:
                default:
                    mHolder.mTvMicName.setText(R.string.radio_guard_lv_1);
                    break;
            }
            mHolder.mTvMicName.setTextColor(ContextCompat.getColor(mContext, R.color.comm_text_color_white));
            if (mVacancy.getSeat() != null && !"N".equals(mVacancy.getSeat().getRoom_seat_open_flg())) {
                FrescoExtKt.setControllerDefRes(mHolder.mIvHead,R.drawable.icon_room_mic_user);
            } else {
                FrescoExtKt.setControllerDefRes(mHolder.mIvHead,R.drawable.icon_room_no_open_mic);
            }
            if (mVacancy.getSeat() != null) {
                mVacancy.getSeat().getEmojiEmojiIds().clear();
                mVacancy.getSeat().getMagicalUrls().clear();
            }
            mHolder.mSVGASpeak.setVisibility(View.GONE);
            mHolder. mSVGASpeak.stopAnimation(true);
            mHolder. mSVGASpeak.clearAnimation();
            mHolder.mIvCloseMic.setVisibility(View.GONE);
            mHolder.mIvMagical.setVisibility(View.GONE);
            mHolder.mIvMicEmoji.setVisibility(View.GONE);
            mHolder.mIvHeadWear.setVisibility(View.GONE);
            mHolder.mSVGASpeak.clear();
            mHolder.mIvHeadWear.unbind();
        } else {
            FrescoExtKt.setControllerDefUrl(mHolder.mIvHead,mVacancy.getSeat().getUser_avatar());

            mHolder.mTvMicName.setVisibility(View.VISIBLE);
            mHolder.mTvMicName.setText( HnColorfulNicknameUtil.buildNickname(mVacancy.getSeat().getUser_nickname(), mVacancy.getUserColorfulNickname()));
            if ("Y".equals(mVacancy.getSeat().getIs_last_month_super_user())) {
                mHolder.mTvMicName.setTextColor(ContextCompat.getColor(mContext, R.color.super_rich_in_room));
            } else {
                mHolder.mTvMicName.setTextColor(ContextCompat.getColor(mContext, R.color.comm_text_color_white));
            }
            if (/*HnPrefUtils.getBoolean(HnConstants.Setting.ROOM_ANIM_OPEN, true)
                    &&*/ (!TextUtils.isEmpty(mVacancy.getSeat().getUser_frame_source())
                    || !TextUtils.isEmpty(mVacancy.getSeat().getUser_avatar_frame_svga()))
            ) {
                mHolder.mIvHeadWear.setVisibility(View.VISIBLE);
                mHolder.mIvHeadWear.loadUrl( mVacancy.getSeat().getUser_frame_source(), CommonUtil.getCompleteUserAvatarFrameSvga(mVacancy.getSeat().getUser_avatar_frame_svga()));
            } else {
                mHolder.mIvHeadWear.setVisibility(View.GONE);
                mHolder.mIvHeadWear.unbind();
            }

            mHolder.mSVGASpeak.setVisibility(View.GONE);
            setSvgaSpeakHalo(mHolder.mSVGASpeak, mVacancy.getSeat().getUser_sound_wave_source(), true);
            if ("Y".equals(mVacancy.getSeatState())) {
                if (!HnPrefUtils.getBoolean(HnConstants.Setting.ROOM_SAVE_NOW_MIC_OPEN, false) && HnUserControl.getInstance().isMe(mVacancy.getSeat().getUser_id())) {
                    mHolder.mIvCloseMic.setVisibility(View.VISIBLE);
                } else {
                    mHolder.mIvCloseMic.setVisibility(View.GONE);
                }
            } else {
                mHolder.mIvCloseMic.setVisibility(View.VISIBLE);
            }
            if (mVacancy.getSeat().getEmojiEmojiIds() != null
                    && mVacancy.getSeat().getEmojiEmojiIds().size() > 0
                    && mHolder.mIvMicEmoji.getVisibility() != View.VISIBLE) {
                loadMicSeatEmoji(mHolder.mIvMicEmoji, position);
            } else {
                mHolder.mIvMicEmoji.setVisibility(View.GONE);
            }
            if (mVacancy.getSeat().getMagicalUrls() != null
                    && mVacancy.getSeat().getMagicalUrls().size() > 0
                    && mHolder.mIvMagical.getVisibility() != View.VISIBLE) {
                showMagicalGif(mHolder.mIvMagical, position);
            } else {
                mHolder.mIvMagical.setVisibility(View.GONE);
            }
        }

        //将前一个缓存清除
        if (mHolder.mCountDownTimer != null) {
            mHolder.mCountDownTimer.cancel();
//            if (mHandler != null) mHandler.sendEmptyMessage(mHolder.mTvTimeCount.hashCode());
        }
        if (mVacancy != null && mVacancy.getSeat() != null && mVacancy.getSeat().getRoom_seat_count_down_duration() > 0) {
            mHolder.mTvTimeCount.setVisibility(View.VISIBLE);
            mHolder.mCountDownTimer = new CountDownTimer(
                    mVacancy.getSeat().getRoom_seat_count_down_duration() * 1000,
                    1000) {
                public void onTick(long millisUntilFinished) {
                    if (mHolder != null && mHolder.mTvTimeCount != null) {
                        if (mVacancy.getSeat().getRoom_seat_count_down_duration() > 0) {
                            mVacancy.getSeat().setRoom_seat_count_down_duration((int) (millisUntilFinished / 1000));
                            mHolder.mTvTimeCount.setText(millisUntilFinished / 1000 + "s");
                        } else {
                            if (mHandler != null)
                                mHandler.sendEmptyMessage(mHolder.mTvTimeCount.hashCode());
                            mVacancy.getSeat().setRoom_seat_count_down_duration(0);
                            if (mHolder != null && mHolder.mTvTimeCount != null)
                                mHolder.mTvTimeCount.setVisibility(View.GONE);
                        }
                    }
                }

                public void onFinish() {
                    mVacancy.getSeat().setRoom_seat_count_down_duration(0);
                    if (mHolder != null && mHolder.mTvTimeCount != null)
                        mHolder.mTvTimeCount.setVisibility(View.GONE);
                }

            }.start();

            mCountDownMap.put(mHolder.mTvTimeCount.hashCode(), mHolder.mCountDownTimer);
        } else {
            mVacancy.getSeat().setRoom_seat_count_down_duration(0);
            mHolder.mTvTimeCount.setVisibility(View.GONE);
        }


        mHolder.mRlHead.setOnClickListener(view -> {
            if (onItemClickListener != null) {
                onItemClickListener.onItemClick(position, mVacancy);
            }
        });

    }

    @Override
    public void onBindViewHolder(@androidx.annotation.NonNull ViewHolder holder, int position,
                                 @androidx.annotation.NonNull List<Object> payloads) {
        if (payloads.size() == 1 && payloads.contains(HnRoomMicSeatNormalAdapter.HEART_PAYLOAD)
                && position < mMicData.size() && mMicData.get(position).getSeat() != null) {
            holder.mTvHeart.setText(HnUtils.setRoomMicHeart(
                    mMicData.get(position).getSeat().getRoom_seat_heart_value()));
            return;
        }
        super.onBindViewHolder(holder, position, payloads);
    }

    private void setSvgaSpeakHalo(SVGAImageView mSVGASpeak, String path, boolean haveUser) {
        try {
            if (mSVGASpeak != null) {
                mSVGASpeak.stopAnimation(true);
                mSVGASpeak.clearAnimation();
            }
            if (TextUtils.isEmpty(path) || !haveUser) {
                HnWriteLogSDCard.writeLog("玩柚房缓存","svga文件：麦位默认光波");
                SVGAUtilKt.loadSVGAFromAssets(mSVGASpeak, "def_speak_halo.svga", new Function1<SVGAVideoEntity, Unit>() {
                    @Override
                    public Unit invoke(SVGAVideoEntity videoItem) {
                        if (mSVGASpeak != null) {
                            mSVGASpeak.setVideoItem(videoItem);
                        }
                        return null;
                    }
                }, () -> null);
            } else {
                SVGALoadUtilKt.loadSVGAWithCache(mSVGASpeak, path, new Function1<SVGAVideoEntity, Unit>() {
                    @Override
                    public Unit invoke(SVGAVideoEntity videoItem) {
                        if (mSVGASpeak != null) {
                            mSVGASpeak.setVideoItem(videoItem);
                        }
                        return null;
                    }
                }, () -> null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } catch (OutOfMemoryError ignored) {

        }
    }

    private Handler mHandler = new Handler() {
        @Override
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            try {
                CountDownTimer cdt = mCountDownMap.get(msg.what);
                if (cdt != null) {
                    cdt.cancel();
                }
            } catch (Exception e) {
                HnLogUtils.e("");
            }

        }
    };

    @Override
    public int getItemCount() {
        return 4;
    }


    public void forceStopAllAnimations() {
        Iterator localIterator = this.mMicData.iterator();
        while (true) {
            if (!localIterator.hasNext())
                return;
            if (((HnMicSeatVacancy) localIterator.next()).getAnimator() != null) {
                ((HnMicSeatVacancy) localIterator.next()).getAnimator().forceStop();
            }
        }
    }

    public void setShowHeart(String state) {
        this.mShowHeart = state;
    }

    /**
     * 清空定时器
     */
    public void cancelAllTimers() {
        if (mCountDownMap == null) {
            return;
        }
        for (int i = 0, length = mCountDownMap.size(); i < length; i++) {
            CountDownTimer cdt = mCountDownMap.get(mCountDownMap.keyAt(i));
            if (cdt != null) {
                cdt.cancel();
            }
        }
    }


    public static class ViewHolder extends RecyclerView.ViewHolder {
        public SVGAImageView mSVGASpeak;
        public GifImageView mIvMicEmoji;
        public FrescoImageView mIvHead;
        public ImageView mIvCloseMic;
        public RelativeLayout mRlHead;
        public TextView mTvMicName;
        public HnHeadWearContainerView mIvHeadWear;
        public FrescoImageView mIvMagical;
        public TextView mTvTimeCount;

        public CountDownTimer mCountDownTimer;
        public TextView mTvHeart;

        public HnImageView mIvGuardLv;

        ViewHolder(View view) {
            super(view);
            mSVGASpeak = view.findViewById(R.id.mSVGASpeak);
            mIvMicEmoji = view.findViewById(R.id.mIvMicEmoji);
            mIvHead = view.findViewById(R.id.mIvHead);
            mIvCloseMic = view.findViewById(R.id.mIvCloseMic);
            mRlHead = view.findViewById(R.id.mRlHead);
            mTvMicName = view.findViewById(R.id.mTvMicName);
            mIvHeadWear = view.findViewById(R.id.mIvHeadWear);
            mTvTimeCount = view.findViewById(R.id.mTvTimeCount);
            mTvHeart = view.findViewById(R.id.mTvHeart);
            mIvGuardLv = view.findViewById(R.id.mIvGuardLv);
            mIvMagical = view.findViewById(R.id.mIvMagical);
        }
    }

    public interface OnItemClickListener {
        void onItemClick(int position, HnMicSeatVacancy vacancy);
    }

    public OnItemClickListener onItemClickListener;

    public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
        this.onItemClickListener = onItemClickListener;
    }


    /**
     * 加载GIF动画
     *
     * @param imageView
     * @param position
     */
    private synchronized void loadMicSeatEmoji(GifImageView imageView, int position) {
        AnimationTargetSize.cancel(imageView);
        AnimationTargetSize.withSize(imageView, (targetWidth, targetHeight) ->
                loadMicSeatEmoji(imageView, position, targetWidth, targetHeight));
    }

    private synchronized void loadMicSeatEmoji(GifImageView imageView, int position,
                                              int targetWidth, int targetHeight) {
        if (mMicData.get(position).getSeat() == null)
            return;
        try {

            HnEmojiDownBean downBean = Hawk.get(HnEmojiDownBean.EMOJI_ID + mMicData.get(position).getSeat().getEmojiEmojiIds().get(0));
            if (mMicData.get(position).getSeat().getEmojiEmojiIds().size() > 0) {
                mMicData.get(position).getSeat().getEmojiEmojiIds().remove(0);
            }
            if (position != (int) imageView.getTag()) {
                return;
            }
            if (downBean == null) return;
            imageView.setVisibility(View.VISIBLE);
            File file = new File(downBean.getEmojiSourcePath());
            if (file == null || !file.exists()) {
                gifPlayComplete(imageView, position);
                imageView.setVisibility(View.GONE);
                return;
            }
            GifDrawable gifFromResource = SizedGifDrawable.fromFile(downBean.getEmojiSourcePath(), targetWidth, targetHeight);
            imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            imageView.setImageDrawable(gifFromResource);
            imageView.postDelayed(new Runnable() {
                @Override
                public void run() {
                    if (gifFromResource != null) gifFromResource.stop();
                    if (gifFromResource != null && gifFromResource.isRecycled()) {
                        gifFromResource.recycle();
                    }
                    gifPlayComplete(imageView, position);
                }
            }, 3 * 1000);

        } catch (Exception e) {
            HnWriteLogSDCard.writeLog("loadGifEmoji_mic", e.toString(), null);
        }
    }

    private synchronized void gifPlayComplete(GifImageView imageView, int position) {
        if (mMicData.get(position).getSeat() == null)
            return;
//        notifyItemChanged(position);
        if (imageView != null)
            imageView.setVisibility(View.GONE);
        if (mMicData.get(position).getSeat().getEmojiEmojiIds() != null && mMicData.get(position).getSeat().getEmojiEmojiIds().size() > 0) {
            loadMicSeatEmoji(imageView, position);
        }
    }

    private synchronized void showMagicalGif(FrescoImageView mIvMagical, int position) {

        String url = mMicData.get(position).getSeat().getMagicalUrls().get(0);
        if (mMicData.get(position).getSeat().getMagicalUrls().size() > 0) {
            mMicData.get(position).getSeat().getMagicalUrls().remove(0);
        }
        if (position != (int) mIvMagical.getTag(R.id.tag_room_magical) || mContext == null || TextUtils.isEmpty(url)) {
            return;
        }
        if (mIvMagical != null) mIvMagical.setVisibility(View.VISIBLE);
        FrescoConfig.showGifOnce(mIvMagical, url, new FrescoGifListener() {
            @Override
            public void onStart() {

            }

            @Override
            public void onStop() {
                if (mIvMagical != null) mIvMagical.setVisibility(View.GONE);
                if (mContext == null || mMicData.get(position).getSeat() == null) return;
                if (mMicData.get(position).getSeat().getMagicalUrls() != null && mMicData.get(position).getSeat().getMagicalUrls().size() > 0) {
                    showMagicalGif(mIvMagical, position);
                }
            }
        });
    }
}
