package com.yuyin.live.ui.chat.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import androidx.annotation.Nullable;
import android.text.TextUtils;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.DataTimeUtils;
import com.hn.library.fresco.FrescoConfig;
import com.reslibrarytwo.model.HnFollowMsgModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnFollowMsgAdapter extends BaseQuickAdapter<HnFollowMsgModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    public HnFollowMsgAdapter(@Nullable List<HnFollowMsgModel.DBean.ListBean> data) {
        super(R.layout.adapter_follow_msg, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnFollowMsgModel.DBean.ListBean item) {
     FrescoExtKt.setControllerDefUrl( helper.getView(R.id.mIvHead),item.getUser_avatar());
        helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));

        //时间
        if (!TextUtils.isEmpty(item.getUpdate_time())) {
            helper.setText(R.id.mTvTime, DataTimeUtils.timecha(item.getUpdate_time()));
        } else {
            helper.setText(R.id.mTvTime, DataTimeUtils.timecha(System.currentTimeMillis() / 1000 + ""));
        }
    }
}
