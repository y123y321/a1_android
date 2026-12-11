package com.yuyin.live.ui.wall.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.app.Activity;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import android.text.TextUtils;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.DataTimeUtils;
import com.hn.library.utils.HnLevelUtil;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.edit.HnSkinCenterTextView;
import com.reslibrarytwo.model.HnWallModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.wall.activity.HnConfessionWallDetailActivity;

import java.util.List;

public class HnConfessionWallAdapter extends BaseQuickAdapter<HnWallModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    public HnConfessionWallAdapter(@Nullable List<HnWallModel.DBean.ListBean> data) {
        super(R.layout.adapter_confession_wall,data);
        addChildClickViewIds(R.id.mTvLike);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnWallModel.DBean.ListBean item) {
        if (!TextUtils.isEmpty(item.getLove_wall_create_time())) {
            helper.setText(R.id.mTvTime, DataTimeUtils.timecha(item.getLove_wall_create_time()));
        } else {
            helper.setText(R.id.mTvTime, DataTimeUtils.timecha(System.currentTimeMillis() / 1000 + ""));
        }
        FrescoExtKt.setControllerOriginal(helper.getView(R.id.mIvGiftImg),item.getLove_wall_gift_logo());
        FrescoExtKt.setControllerDefUrlNoPlace(helper.getView(R.id.mIvSendHead), item.getUser_avatar());
        if (!TextUtils.isEmpty(item.getUser_frame_source())) {
            helper.setVisible(R.id.mIvSendHeadWear, true);
            FrescoExtKt.setControllerHeadWear(helper.getView(R.id.mIvSendHeadWear), item.getUser_frame_source());
        } else {
            helper.setVisible(R.id.mIvSendHeadWear, false);
        }
        helper.setText(R.id.mTvSendName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
        HnLevelUtil.setUserLevel(helper.getView(R.id.mIvSendCharmLv),item.getUser_charm_level(),
                helper.getView(R.id.mIvSendRichLv),item.getUser_rich_level(),
                helper.getView(R.id.mIvSendMedal),item.getUser_nobility_source());


        FrescoExtKt.setControllerDefUrlNoPlace(helper.getView(R.id.mIvToHead), item.getGet_user_avatar());
        if (!TextUtils.isEmpty(item.getGet_user_frame_source())) {
            helper.setVisible(R.id.mIvToHeadWear, true);
            FrescoExtKt.setControllerHeadWear(helper.getView(R.id.mIvToHeadWear), item.getGet_user_frame_source());
        } else {
            helper.setVisible(R.id.mIvToHeadWear, false);
        }
        helper.setText(R.id.mTvToName, HnColorfulNicknameUtil.buildNickname(item.getGet_user_nickname(), null));
        HnLevelUtil.setUserLevel(helper.getView(R.id.mIvToCharmLv),item.getGet_user_charm_level(),
                helper.getView(R.id.mIvToRichLv),item.getGet_user_rich_level(),
                helper.getView(R.id.mIvToMedal),item.getGet_user_nobility_source());

        helper.setText(R.id.mTvContent,item.getLove_wall_content());
        helper.setText(R.id.mTvComment,"0".equals(item.getLove_wall_comment_number())? HnUiUtils.getString(R.string.comment):item.getLove_wall_comment_number());
        HnSkinCenterTextView mTvLike=helper.getView(R.id.mTvLike);
        mTvLike.setText(item.getLove_wall_like_number());
        if("Y".equals(item.getMy_like_flg())){
            mTvLike.setLeftDrawable(R.drawable.icon_wall_fabulous_select);
            mTvLike.setTextColor(0xffFF6B64);
        }else {
            mTvLike.setLeftDrawable(R.drawable.icon_wall_fabulous_unchecked);
            mTvLike.setTextColor(ContextCompat.getColor(getContext(),R.color.comm_text_color_black_s));
        }


        helper.getView(R.id.mIvSendHead).setOnClickListener(v -> HnUserHomeActivity.luncher((Activity) getContext(),item.getUser_id()));
        helper.getView(R.id.mIvToHead).setOnClickListener(v -> HnUserHomeActivity.luncher((Activity) getContext(),item.getGet_user_id()));
        helper.getView(R.id.mLlClick).setOnClickListener(v -> HnConfessionWallDetailActivity.luncher((Activity) getContext(),item,item.getLove_wall_id()));
    }
}
