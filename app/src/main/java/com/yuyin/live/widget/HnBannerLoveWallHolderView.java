package com.yuyin.live.widget;

import android.app.Activity;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.hn.library.banner.convenientbanner.holder.Holder;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.utils.DataTimeUtils;
import com.hn.library.utils.HnColorfulNicknameUtil;
import com.hn.library.view.spantext.QMUITouchableSpan;
import com.reslibrarytwo.model.HnWallModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.wall.activity.HnConfessionWallDetailActivity;
import com.hn.library.ext.ExtKt;

/**
 */

public class HnBannerLoveWallHolderView extends Holder<HnWallModel.DBean.ListBean> {
    private TextView mTvTime;
    private TextView tvContent;
    private FrescoImageView mIvGiftImg;
    private FrescoImageView mIvSendHead;
    private FrescoImageView mIvSendHeadWear;
    private FrescoImageView mIvToHead;
    private FrescoImageView mIvToHeadWear;
    private ImageView ivLike;
    private RelativeLayout rlRoot;

    public HnBannerLoveWallHolderView(View itemView) {
        super(itemView);
    }

    @Override
    protected void initView(View itemView) {
        mIvGiftImg = itemView.findViewById(R.id.mIvGiftImg);
        mIvSendHead = itemView.findViewById(R.id.mIvSendHead);
        mIvSendHeadWear = itemView.findViewById(R.id.mIvSendHeadWear);
        mIvToHead = itemView.findViewById(R.id.mIvToHead);
        mIvToHeadWear = itemView.findViewById(R.id.mIvToHeadWear);
        mTvTime = itemView.findViewById(R.id.mTvTime);
        tvContent = itemView.findViewById(R.id.tvContent);
        ivLike = itemView.findViewById(R.id.ivLike);
        rlRoot = itemView.findViewById(R.id.rlRoot);
    }

    @Override
    public void updateUI(HnWallModel.DBean.ListBean data) {
        try {
            if ("-996".equals(data.getLove_wall_id())) {
                ivLike.setVisibility(View.INVISIBLE);
                tvContent.setText("快去赠送礼物上榜吧~");
            } else {
                ivLike.setVisibility(View.VISIBLE);

                if (!TextUtils.isEmpty(data.getLove_wall_create_time())) {
                    mTvTime.setText(DataTimeUtils.timecha(data.getLove_wall_create_time()));
                } else {
                    mTvTime.setText(DataTimeUtils.timecha((System.currentTimeMillis() / 1000) + ""));
                }
                FrescoExtKt.setControllerOriginal(mIvGiftImg, data.getLove_wall_gift_logo());
                FrescoExtKt.setControllerDefUrlNoPlace(mIvSendHead, data.getUser_avatar());
                if (!TextUtils.isEmpty(data.getUser_frame_source())) {
                    mIvSendHeadWear.setVisibility(View.VISIBLE);
                    FrescoExtKt.setControllerHeadWear(mIvSendHeadWear, data.getUser_frame_source());
                } else {
                    mIvSendHeadWear.setVisibility(View.INVISIBLE);
                }
                FrescoExtKt.setControllerDefUrlNoPlace(mIvToHead, data.getGet_user_avatar());
                if (!TextUtils.isEmpty(data.getGet_user_frame_source())) {
                    mIvToHeadWear.setVisibility(View.VISIBLE);
                    FrescoExtKt.setControllerHeadWear(mIvToHeadWear, data.getGet_user_frame_source());
                } else {
                    mIvToHeadWear.setVisibility(View.GONE);
                }

                CharSequence content = generateSp(
                        data.getUser_nickname() + "对" + data.getGet_user_nickname() + "表白：" + data.getLove_wall_content(),
                        "对", "表白："
                );
                int nicknameLength = TextUtils.isEmpty(data.getUser_nickname()) ? 0 : data.getUser_nickname().length();
                tvContent.setText(HnColorfulNicknameUtil.applyNickname(
                        content, 0, nicknameLength, data.getUser_colorful_nickname()));

                ivLike.setImageResource("Y".equals(data.getMy_like_flg()) ? R.drawable.icon_love_wall_love_select : R.drawable.icon_love_wall_love_unselect);
            }

            ExtKt.onClick(mIvSendHead, 1000, frescoImageView -> {
                if (!"-996".equals(data.getLove_wall_id())) {
                    HnUserHomeActivity.luncher(mIvSendHead.getContext(), data.getUser_id());
                }
                return null;
            });
            ExtKt.onClick(mIvToHead, 1000, frescoImageView -> {
                if (!"-996".equals(data.getLove_wall_id())) {
                    HnUserHomeActivity.luncher(mIvToHead.getContext(), data.getGet_user_id());
                }
                return null;
            });

            ExtKt.onClick(rlRoot, 1000, relativeLayout -> {
                if (!"-996".equals(data.getLove_wall_id())) {
                    HnConfessionWallDetailActivity.luncher((Activity) rlRoot.getContext(), data, data.getLove_wall_id());
                }
                return null;
            });
        } catch (Error | Exception e) {
        }
    }

    private SpannableString generateSp(String text, String t1, String t2) {
        SpannableString spannableString = new SpannableString(text);
        spannableString.setSpan(new QMUITouchableSpan(Color.parseColor("#FF71B4"),
                Color.parseColor("#FF71B4"),
                0x00000000, 0x00000000) {
            @Override
            public void onSpanClick(View widget) {
            }
        }, text.indexOf(t1), text.indexOf(t1) + t1.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
        spannableString.setSpan(new QMUITouchableSpan(Color.parseColor("#FF71B4"),
                Color.parseColor("#FF71B4"),
                0x00000000, 0x00000000) {
            @Override
            public void onSpanClick(View widget) {
            }
        }, text.indexOf(t2), text.indexOf(t2) + t2.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
        return spannableString;
    }
}
