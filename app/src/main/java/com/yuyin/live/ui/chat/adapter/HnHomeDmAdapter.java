package com.yuyin.live.ui.chat.adapter;

import android.graphics.drawable.Drawable;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.config.NetConstant;
import com.opensource.svgaplayer.utils.AnimationTargetSize;
import com.hn.library.view.image.CircleImageView;
import com.yuyin.live.R;
import com.yuyin.live.ui.chat.model.HnPublicChatHistoryModel;

import java.util.Random;

/**
 */

public class HnHomeDmAdapter extends BaseQuickAdapter<HnPublicChatHistoryModel.DBean.ListBean, BaseViewHolder> {
    private static Integer[] mColors = {0xffcc96ff,0xff3ec6ff,0xffffb440,0xff999999,0xffff71b4};
    private static Random mRandoma;
    public HnHomeDmAdapter(/*@Nullable List<HnPublicChatHistoryModel.DBean.ListBean> data*/) {
        super(R.layout.home_public_chat_barrage);
        if (mRandoma == null) mRandoma = new Random();
    }

    @Override
    protected void convert(BaseViewHolder helper, HnPublicChatHistoryModel.DBean.ListBean item) {
        item.setColor(mColors[mRandoma.nextInt(mColors.length)]);
        AnimationTargetSize.cancel(helper.getView(R.id.mIvImg));
        AnimationTargetSize.withSize(helper.getView(R.id.mIvImg), (targetWidth, targetHeight) -> Glide.with(getContext())
                .load(NetConstant.setImageUriMin(item.getUser_avatar()))
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .centerCrop()
                .override(targetWidth, targetHeight)
                .into(new SimpleTarget<Drawable>() {
                    @Override
                    public void onResourceReady(@NonNull Drawable resource, @Nullable Transition<? super Drawable> transition) {
                        if (getContext() == null || helper.getView(R.id.mIvImg) == null) return;
                        ((CircleImageView) helper.getView(R.id.mIvImg)).setImageDrawable(resource);
                    }
                }));
        helper.setTextColor(R.id.mTvItemUserName,item.getColor());
        helper.setText(R.id.mTvItemUserName, item.getUserNameMaxLength()+" : "+item.getPublic_chat_content());
        if (mListener != null) mListener.onScorll(getData().indexOf(item));
    }

    private OnScorllListener mListener;

    public void setOnScorllListener(OnScorllListener listener) {
        mListener = listener;
    }

    public interface OnScorllListener {
        void onScorll(int pos);
    }
}
