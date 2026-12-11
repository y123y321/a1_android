package com.yuyin.live.ui.account.adapter;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.utils.HnDateUtils;
import com.reslibrarytwo.model.HnWithDrawLogModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnAccountBiz;

import java.util.List;

/**
 */

public class HnWithdrawLogAdapter extends BaseQuickAdapter<HnWithDrawLogModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    public HnWithdrawLogAdapter(@Nullable List<HnWithDrawLogModel.DBean.ListBean> data) {
        super(R.layout.adapter_with_draw_log, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnWithDrawLogModel.DBean.ListBean item) {
        helper.setText(R.id.mTvMoney, "¥" + item.getMoney());
        helper.setText(R.id.mTvService, "¥" + item.getService_charge());
        helper.setText(R.id.mTvTime, HnDateUtils.dateFormat(item.getCreate_time(), "yyyy-MM-dd HH:mm:ss"));

        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(item.getAccount_category_name());
        stringBuilder.append("  (");
        if ("bank".equals(item.getAccount_category())) {
            stringBuilder.append(item.getCardNo());
        } else {
            stringBuilder.append(item.getUser_realname());
        }
        stringBuilder.append(")");

        helper.setText(R.id.mTvAccount, stringBuilder.toString());
        //'dot(收益)', 'cash(推广收益)'
        if (HnAccountBiz.ACCOUNT_DOT.equals(item.getCategory())) {
            helper.setText(R.id.mTvType, "礼物收益提现");
        } else {
            helper.setText(R.id.mTvType, "推广收益提现");
        }
        // 允许值: 'C(审核中)', 'Y(通过)', 'N(失败)'
        helper.setText(R.id.mTvState, item.getDetail());
        if ("Y".equals(item.getStatus())) {
            helper.setGone(R.id.mLlReason, true);
            helper.setGone(R.id.mLlUpdataTime, false);
        } else if ("N".equals(item.getStatus())) {
            helper.setGone(R.id.mLlUpdataTime, false);
            helper.setGone(R.id.mLlReason, false);
            helper.setText(R.id.mTvReason, item.getRemark());
        } else {
            helper.setGone(R.id.mLlReason, true);
            helper.setGone(R.id.mLlUpdataTime, true);
        }
        helper.setText(R.id.mTvUpdataTime, HnDateUtils.dateFormat(item.getCheck_time(), "yyyy-MM-dd HH:mm:ss"));

    }
}
