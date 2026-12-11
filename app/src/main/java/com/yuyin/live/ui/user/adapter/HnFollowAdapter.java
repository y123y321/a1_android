package com.yuyin.live.ui.user.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.graphics.Color;
import android.widget.ImageView;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.view.edit.HnSkinTextView;
import com.hn.library.utils.HnLevelUtil;
import com.reslibrarytwo.model.HnUserListModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnFollowAdapter extends BaseQuickAdapter<HnUserListModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    public HnFollowAdapter( @Nullable List<HnUserListModel.DBean.ListBean> data) {
        super(R.layout.adapter_search_user, data);
        addChildClickViewIds(R.id.mIvHead,R.id.mTvFollow);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnUserListModel.DBean.ListBean item) {
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvHead), item.getUser_avatar());
        helper.setText(R.id.mTvId, "ID: " + item.getUser_number());
        HnSkinTextView mTvName = helper.getView(R.id.mTvName);
        mTvName.setTextColor(Color.BLACK);
        if (HnConstants.BOY.equals(item.getUser_gender())) {//男
            mTvName.setRightDrawable(R.drawable.icon_boy_single_community);
        } else {
            mTvName.setRightDrawable(R.drawable.icon_gril_single_cummunity);
        }
        mTvName.setText( HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));

        if (HnUserControl.getInstance().isGoodUserNumber(item.getUser_number(), "")) {
            ((HnSkinTextView) helper.getView(R.id.mTvId)).setLeftDrawable(R.drawable.icon_goodnumber_type);
        } else {
            ((HnSkinTextView) helper.getView(R.id.mTvId)).setLeftDrawable(0);
        }

        if ("Y".equals(item.getUser_follow_flg())){
            ((ImageView)helper.getView(R.id.mTvFollow)).setImageDrawable(ContextCompat.getDrawable(getContext(),R.drawable.icon_userhome_follow_white));
        }else {
            ((ImageView)helper.getView(R.id.mTvFollow)).setImageDrawable(ContextCompat.getDrawable(getContext(),R.drawable.icon_userhome_unfollow_white));
        }
        helper.setVisible(R.id.mTvFollow,true);
        HnLevelUtil.setUserLevel(helper.getView(R.id.mIvCharmLv),item.getUser_charm_level(),helper.getView(R.id.mIvRichLv), item.getUser_rich_level());
    }
}
