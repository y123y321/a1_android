package com.yuyin.live.live.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.content.Context;
import android.os.Handler;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.coorchice.library.SuperTextView;
import com.hn.library.config.HnConstants;

import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoGifListener;

import com.hn.library.fresco.FrescoConfig;
import com.hn.library.svga.SVGAUtilKt;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.view.HnHeadWearContainerView;
import com.hn.library.view.roundbutton.RoundButton;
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
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import pl.droidsonroids.gif.GifDrawable;
import com.hn.library.fresco.SizedGifDrawable;
import com.opensource.svgaplayer.utils.AnimationTargetSize;
import pl.droidsonroids.gif.GifImageView;

/**
 * 麦位adapter
 */
public class LiveRoomMicSeatNormalAdapter extends RecyclerView.Adapter<LiveRoomMicSeatNormalAdapter.ViewHolder> {
    public List<HnMicSeatVacancy> mMicData;
    public Context mContext;
    private String mShowHeart = "N", roomCategory;
    private final Set<ViewHolder> boundHolders = new HashSet<>();
    private final java.util.ArrayList<String> lastSeatKeys = new java.util.ArrayList<>();
    private final java.util.ArrayList<String> lastSeatContents = new java.util.ArrayList<>();
    private final Handler tickerHandler = new Handler();
    private final Runnable ticker = new Runnable() {
        @Override
        public void run() {
            boolean hasCountdown = false;
            for (ViewHolder holder : boundHolders) {
                int position = holder.getBindingAdapterPosition();
                if (position < 0 || position >= mMicData.size()) continue;
                HnMicSeatVacancy vacancy = mMicData.get(position);
                if (vacancy == null || vacancy.getSeat() == null) continue;
                int seconds = vacancy.getSeat().getRoom_seat_count_down_duration();
                if (seconds > 0) {
                    hasCountdown = true;
                    holder.mTvTimeCount.setVisibility(View.VISIBLE);
                    holder.mTvTimeCount.setText(seconds + "s");
                    vacancy.getSeat().setRoom_seat_count_down_duration(seconds - 1);
                } else {
                    holder.mTvTimeCount.setVisibility(View.GONE);
                }
            }
            if (hasCountdown) tickerHandler.postDelayed(this, 1000L);
        }
    };

    public LiveRoomMicSeatNormalAdapter(List<HnMicSeatVacancy> mMicData, Context context, String room_category) {
        this.mMicData = mMicData;
        this.mContext = context;
        this.roomCategory = room_category;
        for (int i = 0; i < mMicData.size(); i++) {
            lastSeatKeys.add(seatKey(mMicData.get(i), i));
            lastSeatContents.add(seatContents(mMicData.get(i)));
        }
    }


    public LiveRoomMicSeatNormalAdapter.ViewHolder onCreateViewHolder(ViewGroup paramViewGroup, int paramInt) {
        return new ViewHolder(LayoutInflater.from(mContext).inflate(R.layout.adapter_live_room_mic_seat_normal, paramViewGroup, false));
    }

    @Override
    public void onBindViewHolder(LiveRoomMicSeatNormalAdapter.ViewHolder mHolder, int position) {
        if (position >= mMicData.size()) return;
        HnMicSeatVacancy mVacancy = mMicData.get(position);
        mVacancy.initAnimator(this.mContext, mHolder.mSVGASpeak);
        if ("Y".equals(mShowHeart)) {
            mHolder.mTvHeart.setVisibility(View.VISIBLE);
            mHolder.mTvHeart.setText(HnUtils.setRoomMicHeart(mVacancy.getSeat().getRoom_seat_heart_value() + ""));
        } else {
            mHolder.mTvHeart.setVisibility(View.GONE);
        }
        mHolder.mTvMicNum.setText(position + 1 + "");
        mHolder.mIvMicEmoji.setTag(position);
        mHolder.mIvMagical.setTag(R.id.tag_room_magical,position);


//        mHolder.ivMicCp.setVisibility(mVacancy.getSeat().isCp() ? View.VISIBLE : View.GONE);

        if (mVacancy.getSeat() == null || TextUtils.isEmpty(mVacancy.getSeat().getUser_id()) || "0".equals(mVacancy.getSeat().getUser_id())) {
            if (mVacancy.getSeat() != null && !"N".equals(mVacancy.getSeat().getRoom_seat_open_flg())) {
                FrescoExtKt.setControllerDefRes(mHolder.mIvHead,R.drawable.icon_room_mic_user);
            } else {
                FrescoExtKt.setControllerDefRes(mHolder.mIvHead,R.drawable.icon_room_no_open_mic);
            }
            mHolder.mIvShine.setVisibility(View.GONE);
            FrescoExtKt.setControllerNull(mHolder.mIvShine);

            if (mVacancy.getSeat() != null) {
                mVacancy.getSeat().getEmojiEmojiIds().clear();
                mVacancy.getSeat().getMagicalUrls().clear();
            }
            mHolder.mTvMicNum.setVisibility(View.GONE);
            mHolder.mTvMicNum.setSolid(0x33000000);
            mHolder.mTvMicName.setText((position + 1) + "麦");
            mHolder.mTvMicName.setTextColor(ContextCompat.getColor(mContext, R.color.comm_text_color_white));
            mHolder.mSVGASpeak.setVisibility(View.GONE);
            mHolder.mSVGASpeak.stopAnimation(true);
            mHolder.mSVGASpeak.clearAnimation();
            mHolder.mIvCloseMic.setVisibility(View.GONE);
            mHolder.mIvMicEmoji.setVisibility(View.GONE);
            mHolder.mIvMagical.setVisibility(View.GONE);
            mHolder.mIvHeadWear.setVisibility(View.GONE);

            mHolder.mSVGASpeak.clear();
            mHolder.mIvHeadWear.unbind();
        } else {
            FrescoExtKt.setControllerNull(mHolder.mIvShine);
            mHolder.mIvShine.setVisibility(View.GONE);

            FrescoExtKt.setControllerRoomHead(mHolder.mIvHead,mVacancy.getSeat().getUser_avatar());

            mHolder.mTvMicName.setText( HnColorfulNicknameUtil.buildNickname(mVacancy.getSeat().getUser_nickname(), mVacancy.getSeat().getUser_colorful_nickname()));
            if ("Y".equals(mVacancy.getSeat().getIs_last_month_super_user())) {
                mHolder.mTvMicName.setTextColor(ContextCompat.getColor(mContext, R.color.super_rich_in_room));
            } else {
                mHolder.mTvMicName.setTextColor(ContextCompat.getColor(mContext, R.color.comm_text_color_white));
            }
            if (HnConstants.BOY.equals(mVacancy.getSeat().getUser_gender())) {
                mHolder.mTvMicNum.setSolid(ContextCompat.getColor(mContext, R.color.room_boy_color));
            } else {
                mHolder.mTvMicNum.setSolid(ContextCompat.getColor(mContext, R.color.room_girl_color));
            }
            if (!TextUtils.isEmpty(mVacancy.getSeat().getUser_frame_source())||
                    !TextUtils.isEmpty(mVacancy.getSeat().getUser_avatar_frame_svga())) {
                mHolder.mIvHeadWear.setVisibility(View.VISIBLE);
                mHolder.mIvHeadWear.loadUrl(mVacancy.getSeat().getUser_frame_source(), CommonUtil.getCompleteUserAvatarFrameSvga(mVacancy.getSeat().getUser_avatar_frame_svga()));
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

        int countdown = mVacancy != null && mVacancy.getSeat() != null
                ? mVacancy.getSeat().getRoom_seat_count_down_duration() : 0;
        mHolder.mTvTimeCount.setVisibility(countdown > 0 ? View.VISIBLE : View.GONE);
        if (countdown > 0) {
            mHolder.mTvTimeCount.setText(countdown + "s");
            ensureTicker();
        }


        mHolder.mRlHead.setOnClickListener(view -> {
            if (onItemClickListener != null) {
                onItemClickListener.onItemClick(position, mVacancy);
            }
        });

//        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) mHolder.itemView.getLayoutParams();
//        if (mVacancy.isShow()){
//            layoutParams.width = RecyclerView.LayoutParams.MATCH_PARENT;
//            layoutParams.height = RecyclerView.LayoutParams.WRAP_CONTENT;
//        }else {
//            layoutParams.width = HnUtils.dip2px(mContext,1);
//            layoutParams.height = HnUtils.dip2px(mContext,1);
//        }
//        mHolder.itemView.setLayoutParams(layoutParams);
    }

    private void ensureTicker() {
        tickerHandler.removeCallbacks(ticker);
        tickerHandler.postDelayed(ticker, 1000L);
    }

    private void setSvgaSpeakHalo(SVGAImageView mSVGASpeak, String path, boolean haveUser) {
        try {
            if (mSVGASpeak != null) {
                mSVGASpeak.stopAnimation(true);
                mSVGASpeak.clearAnimation();
            }
            if (TextUtils.isEmpty(path) || !haveUser) {
                HnWriteLogSDCard.writeLog("个播房缓存","svga文件：麦位默认光波");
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
        } catch (OutOfMemoryError e) {

        }
    }

    @Override
    public int getItemCount() {
        return mMicData.size();
    }


    public void forceStopAllAnimations() {
        Iterator localIterator = this.mMicData.iterator();
        while (localIterator.hasNext()){
            HnMicSeatVacancy vacancy = (HnMicSeatVacancy) localIterator.next();
            if (vacancy.getAnimator() != null) {
                vacancy.getAnimator().forceStop();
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
        tickerHandler.removeCallbacks(ticker);
    }

    public void submitMicData(List<HnMicSeatVacancy> newData) {
        if (newData == null) return;
        final List<HnMicSeatVacancy> oldData = new java.util.ArrayList<>(mMicData);
        final List<HnMicSeatVacancy> nextData = new java.util.ArrayList<>(newData);
        final List<String> oldKeys = new java.util.ArrayList<>(lastSeatKeys);
        final List<String> oldContents = new java.util.ArrayList<>(lastSeatContents);
        final List<String> nextKeys = new java.util.ArrayList<>();
        final List<String> nextContents = new java.util.ArrayList<>();
        for (int i = 0; i < nextData.size(); i++) {
            nextKeys.add(seatKey(nextData.get(i), i));
            nextContents.add(seatContents(nextData.get(i)));
        }
        DiffUtil.DiffResult diff = DiffUtil.calculateDiff(new DiffUtil.Callback() {
            @Override public int getOldListSize() { return oldData.size(); }
            @Override public int getNewListSize() { return nextData.size(); }
            @Override public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
                return oldKeys.get(oldItemPosition).equals(nextKeys.get(newItemPosition));
            }
            @Override public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
                return oldContents.get(oldItemPosition).equals(nextContents.get(newItemPosition));
            }
        });
        mMicData.clear();
        mMicData.addAll(nextData);
        lastSeatKeys.clear();
        lastSeatKeys.addAll(nextKeys);
        lastSeatContents.clear();
        lastSeatContents.addAll(nextContents);
        diff.dispatchUpdatesTo(this);
        ensureTicker();
    }

    private static String seatKey(HnMicSeatVacancy vacancy, int position) {
        if (vacancy != null && vacancy.getSeat() != null
                && !TextUtils.isEmpty(vacancy.getSeat().getRoom_seat_number())) {
            return vacancy.getSeat().getRoom_seat_number();
        }
        return "position:" + position;
    }

    private static String seatContents(HnMicSeatVacancy vacancy) {
        if (vacancy == null || vacancy.getSeat() == null) return "empty";
        return vacancy.getSeat().getUser_id() + "|" + vacancy.getSeat().getUser_avatar()
                + "|" + vacancy.getSeat().getUser_avatar_frame_svga() + "|"
                + vacancy.getSeat().getUser_frame_source() + "|"
                + vacancy.getSeat().getRoom_seat_voice_flg() + "|"
                + vacancy.getSeat().getRoom_seat_count_down_duration() + "|"
                + vacancy.getSeat().getRoom_seat_heart_value();
    }

    @Override
    public void onViewAttachedToWindow(ViewHolder holder) {
        super.onViewAttachedToWindow(holder);
        boundHolders.add(holder);
        ensureTicker();
    }

    @Override
    public void onViewDetachedFromWindow(ViewHolder holder) {
        boundHolders.remove(holder);
        super.onViewDetachedFromWindow(holder);
    }

    @Override
    public void onViewRecycled(ViewHolder holder) {
        boundHolders.remove(holder);
        holder.mSVGASpeak.stopAnimation(true);
        holder.mSVGASpeak.clearAnimation();
        holder.mIvHeadWear.unbind();
        FrescoExtKt.setControllerNull(holder.mIvHead);
        FrescoExtKt.setControllerNull(holder.mIvMagical);
        AnimationTargetSize.cancel(holder.mIvMicEmoji);
        Drawable emoji = holder.mIvMicEmoji.getDrawable();
        if (emoji instanceof GifDrawable) {
            ((GifDrawable) emoji).stop();
            if (!((GifDrawable) emoji).isRecycled()) ((GifDrawable) emoji).recycle();
        }
        holder.mIvMicEmoji.setImageDrawable(null);
        super.onViewRecycled(holder);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public SVGAImageView mSVGASpeak;
        public GifImageView mIvMicEmoji;
        public FrescoImageView mIvHead, mIvShine, mIvMagical;
        public ImageView mIvCloseMic;
        public RelativeLayout mRlHead;
        public SuperTextView mTvMicNum;
        public TextView mTvMicName;
        public HnHeadWearContainerView mIvHeadWear;
        public LinearLayout mLlName;
        public TextView mTvTimeCount;

        public RoundButton mTvHeart;

        public ImageView ivMicCp;

        ViewHolder(View view) {
            super(view);
            mSVGASpeak = view.findViewById(R.id.mSVGASpeak);
            mIvMicEmoji = view.findViewById(R.id.mIvMicEmoji);
            mIvShine = view.findViewById(R.id.mIvShine);
            mIvHead = view.findViewById(R.id.mIvHead);
            mIvCloseMic = view.findViewById(R.id.mIvCloseMic);
            mRlHead = view.findViewById(R.id.mRlHead);
            mTvMicNum = view.findViewById(R.id.mTvMicNum);
            mTvMicName = view.findViewById(R.id.mTvMicName);
            mLlName = view.findViewById(R.id.mLlName);
            mIvHeadWear = view.findViewById(R.id.mIvHeadWear);
            mTvTimeCount = view.findViewById(R.id.mTvTimeCount);
            mTvHeart = view.findViewById(R.id.mTvHeart);
            mIvMagical = view.findViewById(R.id.mIvMagical);
            ivMicCp = view.findViewById(R.id.ivMicCp);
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
        } catch (OutOfMemoryError error) {

        }
    }

    private synchronized void gifPlayComplete(GifImageView imageView, int position) {
        if (imageView == null || mContext == null || position>=mMicData.size()||mMicData.get(position).getSeat() == null)
            return;
        if (imageView != null)
            imageView.setVisibility(View.GONE);
        if (mMicData.get(position).getSeat().getEmojiEmojiIds() != null && mMicData.get(position).getSeat().getEmojiEmojiIds().size() > 0) {
            loadMicSeatEmoji(imageView, position);
        }
    }

    private synchronized void showMagicalGif(FrescoImageView mIvMagical, int position) {
        if( position>=mMicData.size())return;
        String url = mMicData.get(position).getSeat().getMagicalUrls().get(0);
        if (mMicData.get(position).getSeat().getMagicalUrls().size() > 0) {
            mMicData.get(position).getSeat().getMagicalUrls().remove(0);
        }
        if (position != (int) mIvMagical.getTag(R.id.tag_room_magical) || mContext == null || TextUtils.isEmpty(url)) {
            return;
        }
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
