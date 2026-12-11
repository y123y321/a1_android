package com.yuyin.live.ui.account.adapter;

import android.text.TextUtils;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.utils.HnDateUtils;
import com.hn.library.utils.HnUtils;
import com.reslibrarytwo.model.HnBonusLogModel;
import com.yuyin.live.R;

import java.util.List;

public class HnBonusLogAdapter extends BaseQuickAdapter<HnBonusLogModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {

    public HnBonusLogAdapter(@Nullable List<HnBonusLogModel.DBean.ListBean> data) {
        super(R.layout.adapter_bonus_log, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnBonusLogModel.DBean.ListBean item) {
        helper.setText(R.id.mTvUserName, item.getShowUserName()+" (所属公会:"+item.getOrganization_name()+")");
        helper.setText(R.id.mTvUserId, item.getShowUserId());
        helper.setText(R.id.mTvNumber, HnUtils.setNoPointAndUnit(item.getShowNumber()) + HnAppConfigUtil.getDotName());
        helper.setText(R.id.mTvType, item.getShowCategoryName());
        helper.setText(R.id.mTvTime, HnDateUtils.dateFormat(item.getShowTime(), "yyyy-MM-dd HH:mm:ss"));

        String status = item.getShowStatus();
        helper.setGone(R.id.mTvStatus, TextUtils.isEmpty(status));
        helper.setText(R.id.mTvStatus, status);

        String remark = item.getRemark();
        helper.setGone(R.id.mTvRemark, TextUtils.isEmpty(remark));
        helper.setText(R.id.mTvRemark, "备注：" + remark);
    }

    @Override
    public int getDefItemCount() {
        return super.getDefItemCount();
    }
}
