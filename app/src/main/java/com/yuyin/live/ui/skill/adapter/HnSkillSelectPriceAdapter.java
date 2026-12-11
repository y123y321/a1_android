package com.yuyin.live.ui.skill.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnLevelUtil;
import com.reslibrarytwo.model.HnSelectSelectPriceModel;
import com.yuyin.live.R;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

public class HnSkillSelectPriceAdapter extends BaseQuickAdapter<HnSelectSelectPriceModel.DBean.ListBean, BaseViewHolder> {
    public HnSkillSelectPriceAdapter(@Nullable List<HnSelectSelectPriceModel.DBean.ListBean> data) {
        super(R.layout.adapter_skill_select_price, data);
        addChildClickViewIds(R.id.mIvSelect);
    }

    @Override
    protected void convert(@NotNull BaseViewHolder helper, HnSelectSelectPriceModel.DBean.ListBean item) {
        HnLevelUtil.setSkillLevel(helper.getView(R.id.mIvLv), HnUserControl.getInstance().getUserGender(),item.getTechnician_level_level());
        if ("Y".equals(item.getIs_selected())){
            ((ImageView) helper.getView(R.id.mIvSelect)).setImageDrawable(ContextCompat.getDrawable(getContext(),R.drawable.icon_report_check));
        }else {
            ((ImageView) helper.getView(R.id.mIvSelect)).setImageDrawable(ContextCompat.getDrawable(getContext(),R.drawable.icon_report_uncheck));
        }

        HnMeaRecyclerView mRecycler=helper.getView(R.id.mRecycler);
        if(item.getPrice_list()==null||item.getPrice_list().size()==0){
            mRecycler.setVisibility(View.GONE);
        }else {
            mRecycler.setVisibility(View.VISIBLE);
            mRecycler.setLayoutManager(new HnLinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL,false));
            mRecycler.setHasFixedSize(true);
            mRecycler.setAdapter(new CommRecyclerAdapter() {
                @Override
                protected void onBindView(com.hn.library.base.adapter.BaseViewHolder holder, int position) {
                    if(position>=item.getPrice_list().size())return;
                    ((TextView) holder.getView(R.id.mTvDescribe)).setText(item.getPrice_list().get(position).getAccompany_type());
                    ((TextView) holder.getView(R.id.mTvPrice)).setText(String.format("%1s%2s/%3s",item.getPrice_list().get(position).getSkill_price(),
                            HnAppConfigUtil.getDiamondName(),item.getPrice_list().get(position).getSkill_unit_name()));
                }

                @Override
                protected int getLayoutID(int position) {
                    return R.layout.adapter_skill_select_price_item;
                }

                @Override
                public int getItemCount() {
                    return item.getPrice_list().size();
                }
            });
        }

    }
}
