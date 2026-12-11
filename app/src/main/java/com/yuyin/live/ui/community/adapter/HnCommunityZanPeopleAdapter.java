package com.yuyin.live.ui.community.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.HnLevelUtil;
import com.yuyin.live.R;
import com.reslibrarytwo.model.HnCommunityZanPeopleModel;

import java.util.List;

/**
 */

public class HnCommunityZanPeopleAdapter extends BaseQuickAdapter<HnCommunityZanPeopleModel.DBean.ItemsBean, BaseViewHolder> implements LoadMoreModule {
    public HnCommunityZanPeopleAdapter(@Nullable List<HnCommunityZanPeopleModel.DBean.ItemsBean> data) {
        super(R.layout.bbs_adapter_community_zan_people, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnCommunityZanPeopleModel.DBean.ItemsBean item) {
       FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvImage),item.getUser_avatar());
        helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));

        HnLevelUtil.setUserLevel(helper.getView(R.id.mIvCharmLv),item.getUser_charm_level(),
                helper.getView(R.id.mIvRichLv),item.getUser_rich_level() ,
                helper.getView(R.id.mIvMedal),item.getUser_nobility_source());
    }
}
