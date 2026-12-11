package com.yuyin.live.room.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.config.HnConstants;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.view.edit.HnSkinTextView;
import com.hn.library.utils.HnLevelUtil;
import com.reslibrarytwo.model.HnRoomFriendModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnRoomFriendAdapter extends BaseQuickAdapter<HnRoomFriendModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {

    public HnRoomFriendAdapter(@Nullable List<HnRoomFriendModel.DBean.ListBean> data) {
        super(R.layout.adapter_room_friend, data);
        addChildClickViewIds(R.id.mIvHead,R.id.mTvInvite);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnRoomFriendModel.DBean.ListBean item) {
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvHead), item.getUser_avatar());
        helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
        HnSkinTextView mTvName = helper.getView(R.id.mTvName);
        if (HnConstants.BOY.equals(item.getUser_gender())) {//男
            mTvName.setRightDrawable(R.drawable.icon_boy_single);
        } else {
            mTvName.setRightDrawable(R.drawable.icon_gril_single);
        }

        HnLevelUtil.setRichLevel(helper.getView(R.id.mIvRichLv), item.getUser_rich_level());
        HnLevelUtil.setCharmLevel(helper.getView(R.id.mIvCharmLv), item.getUser_charm_level());

        TextView mTvInvite = helper.getView(R.id.mTvInvite);
        if ("N".equals(item.getInvite_flg())){
            mTvInvite.setBackground(ContextCompat.getDrawable(getContext(),R.drawable.shape_ddd_30));
            helper.setText(R.id.mTvInvite, R.string.have_invite);
        } else {
            mTvInvite.setBackground(ContextCompat.getDrawable(getContext(),R.drawable.shape_main_max));
            helper.setText(R.id.mTvInvite, R.string.invite);
        }
//        if (item.getInvite_count_down() != 0) {
//            helper.setBackgroundRes(R.id.mTvInvite, R.drawable.shape_ddd_30);
//            helper.setText(R.id.mTvInvite, R.string.have_invite);
//        } else {
//            helper.setBackgroundRes(R.id.mTvInvite, R.drawable.shape_main_max);
//            helper.setText(R.id.mTvInvite, R.string.invite);
//        }

    }

}
