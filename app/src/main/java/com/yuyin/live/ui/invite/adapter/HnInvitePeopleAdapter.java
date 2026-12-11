package com.yuyin.live.ui.invite.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.HnDateUtils;
import com.reslibrarytwo.model.HnInvitePeopleModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;

import java.util.List;

/**
 */

public class HnInvitePeopleAdapter extends BaseQuickAdapter<HnInvitePeopleModel.DBean.ListBean, BaseViewHolder>  implements LoadMoreModule {
    public HnInvitePeopleAdapter(@Nullable List<HnInvitePeopleModel.DBean.ListBean> data) {
        super(R.layout.adapter_invite_people, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnInvitePeopleModel.DBean.ListBean item) {
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvImg), item.getUser_avatar());
        helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
        helper.setText(R.id.mTvId, "ID:" + item.getUser_number());
        helper.setText(R.id.mTvTime, HnDateUtils.dateFormat(item.getRegister_time(), "MM-dd HH:mm"));
        helper.getView(R.id.mTvName).setSelected(!"Y".equals(item.getAffect_flg()));
        helper.getView(R.id.mIvImg).setOnClickListener(view -> HnUserHomeActivity.luncher(getContext(), item.getUser_id()));

    }
}
