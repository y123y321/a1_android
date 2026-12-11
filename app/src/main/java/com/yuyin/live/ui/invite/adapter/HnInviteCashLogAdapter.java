package com.yuyin.live.ui.invite.adapter;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.utils.HnDateUtils;
import com.reslibrarytwo.model.HnDotEaringLogModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnInviteCashLogAdapter extends BaseQuickAdapter<HnDotEaringLogModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    public HnInviteCashLogAdapter(@Nullable List<HnDotEaringLogModel.DBean.ListBean> data) {
        super(R.layout.adapter_gift_dot_log, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnDotEaringLogModel.DBean.ListBean item) {
        //'1(提现)', '2(邀请注册)', '3(邀请充值)', '4(兑换金币)', '5(提现退回)'
        if ("1".equals(item.getCategory_id())) {
            helper.setImageResource(R.id.mIvType, R.drawable.icon_gift_earning_withdraw);
        } else if ("2".equals(item.getCategory_id())) {
            helper.setImageResource(R.id.mIvType, R.drawable.icon_invite_earning_invite);
        } else if ("3".equals(item.getCategory_id())) {
            helper.setImageResource(R.id.mIvType, R.drawable.icon_invite_earning_recharge);
        } else if ("4".equals(item.getCategory_id())) {
            helper.setImageResource(R.id.mIvType, R.drawable.icon_invite_earning_excharge);
        } else if ("5".equals(item.getCategory_id())) {
            helper.setImageResource(R.id.mIvType, R.drawable.icon_gift_earning_withdraw_fail);
        } else {
            helper.setImageResource(R.id.mIvType, R.drawable.icon_invite_earning_recharge);
        }
        helper.setText(R.id.mTvName, item.getRemark());
        helper.setText(R.id.mTvDot, item.getCash());
        helper.setText(R.id.mTvTime, HnDateUtils.dateFormat(item.getCreate_time(), "yyyy-MM-dd HH:mm:ss"));
    }
}
