package com.yuyin.live.ui.account.adapter;

import android.app.Activity;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import android.text.TextUtils;
import android.view.View;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.config.HnSkillConstans;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnDateUtils;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.reslibrarytwo.model.HnBillModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.skill.activity.HnOrderRefundDetailActivity;
import com.yuyin.live.ui.skill.activity.HnSkillOrderDownDetailActivity;
import com.yuyin.live.room.activity.HnRoomEnterActivity;

import java.util.List;

/**
 */

public class HnCoinBillAdapter extends BaseQuickAdapter<HnBillModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    private boolean isCoin = true;

    public HnCoinBillAdapter(@Nullable List<HnBillModel.DBean.ListBean> data, boolean isCoin) {
        super(R.layout.adapter_coin_bill_log, data);
        this.isCoin = isCoin;
        addChildClickViewIds(R.id.mIvState);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnBillModel.DBean.ListBean item) {
        helper.setText(R.id.mTvPrice, item.getCoin() + (isCoin ? HnAppConfigUtil.getCoinName() : HnAppConfigUtil.getDiamondName()));
        helper.setText(R.id.mTvContent, item.getCategory_name());
        helper.setText(R.id.mTvTime, HnDateUtils.dateFormat(item.getCreate_time(), "yyyy-MM-dd HH:mm:ss"));
        if (!"Y".equals(item.getShow_detail_flg())) {
            helper.setVisible(R.id.mIvState, false);
        } else {
            helper.setVisible(R.id.mIvState, true);
            if (item.isExpand() && item.getmDetail() != null && item.getmDetail().size() > 0) {
                helper.setImageResource(R.id.mIvState, R.drawable.icon_water_log_off);
                helper.setGone(R.id.mLlDetail, false);
                HnMeaRecyclerView mRecycler = helper.getView(R.id.mRecycler);
                mRecycler.setLayoutManager(new HnLinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));
                mRecycler.setHasFixedSize(true);
                mRecycler.setAdapter(new CommRecyclerAdapter() {
                    @Override
                    protected void onBindView(com.hn.library.base.adapter.BaseViewHolder holder, int position) {
                        if (position >= item.getmDetail().size()) return;
                        holder.setTextViewText(R.id.mTvLeft, item.getmDetail().get(position).getTitle());
                        if (TextUtils.isEmpty(item.getmDetail().get(position).getTarget_type())
                                || TextUtils.isEmpty(item.getmDetail().get(position).getTarget_param())) {
                            holder.getView(R.id.mTvLook).setVisibility(View.INVISIBLE);
                        } else {
                            holder.getView(R.id.mTvLook).setVisibility(View.VISIBLE);
                            holder.getView(R.id.mTvLook).setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    //'room(房间)', 'profile(个人信息)', 'technician_order(陪玩订单)'
                                    switch (item.getmDetail().get(position).getTarget_type()) {
                                        case "room":
                                            HnRoomEnterActivity.luncher(getContext(), item.getmDetail().get(position).getTarget_param(), false, "0", null);
                                            break;
                                        case "profile":
                                            HnUserHomeActivity.luncher(getContext(), item.getmDetail().get(position).getTarget_param());
                                            break;
                                        case "technician_order":
                                            if (HnSkillConstans.isRefund(item.getmDetail().get(position).getOrder_status())) {
                                                HnOrderRefundDetailActivity.luncher((Activity) getContext(),
                                                        item.getmDetail().get(position).getTarget_param(), true);
                                            } else {
                                                HnSkillOrderDownDetailActivity.luncher((Activity) getContext(),
                                                        item.getmDetail().get(position).getTarget_param(), "");
                                            }
                                            break;
                                    }
                                }
                            });
                        }

                    }

                    @Override
                    protected int getLayoutID(int position) {
                        return R.layout.adapter_coin_bill_log_detail;
                    }

                    @Override
                    public int getItemCount() {
                        return item.getmDetail().size();
                    }
                });
            } else {
                helper.setImageResource(R.id.mIvState, R.drawable.icon_water_log_on);
                helper.setGone(R.id.mLlDetail, true);
            }
        }

    }
}
