package com.yuyin.live.ui.user.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.config.HnConstants;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.view.edit.HnSkinTextView;
import com.hn.library.utils.HnLevelUtil;
import com.reslibrarytwo.model.HnUserListModel;
import com.yuyin.live.R;

import java.util.List;

/**
 * 语聊用户
 */

public class HnBlackListAdapter extends BaseQuickAdapter<HnUserListModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    public HnBlackListAdapter(@Nullable List<HnUserListModel.DBean.ListBean> data) {
        super(R.layout.adapter_black_list, data);
        addChildClickViewIds(R.id.mIvImg,R.id.mTvRemove);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnUserListModel.DBean.ListBean item) {
        FrescoExtKt.setControllerDefUrl( helper.getView(R.id.mIvImg),item.getUser_avatar());
        helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
        HnSkinTextView mTvName = helper.getView(R.id.mTvName);
        if (HnConstants.BOY.equals( item.getUser_gender())) {//男
            mTvName.setRightDrawable(R.drawable.icon_boy_single);
        } else {
            mTvName.setRightDrawable(R.drawable.icon_gril_single);
        }
        HnLevelUtil.setRichLevel(helper.getView(R.id.mIvRichLv), item.getUser_rich_level());
        HnLevelUtil.setCharmLevel(helper.getView(R.id.mIvCharmLv), item.getUser_charm_level());

    }
}
