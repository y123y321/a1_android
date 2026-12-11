package com.yuyin.live.ui.gift.adapter;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.HnUiUtils;
import com.reslibrarytwo.model.HnGiftBackpackModel;
import com.reslibrarytwo.model.HnMallListModel;
import com.yuyin.live.R;

import java.util.List;


/**
 *
 */
public class HnGiftBackpackOneKeyAdapter extends BaseQuickAdapter<HnGiftBackpackModel.DBean.ListBean, BaseViewHolder> {


    public HnGiftBackpackOneKeyAdapter(@Nullable List<HnGiftBackpackModel.DBean.ListBean> data) {
        super(R.layout.adapter_item_gift, data);
    }

    @Override
    public int getDefItemCount() {
        return super.getDefItemCount();
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, HnGiftBackpackModel.DBean.ListBean item) {

        FrescoExtKt.setControllerOriginal(holder.getView(R.id.mIvGift), item.getGift_logo());
        if (View.VISIBLE != holder.getView(R.id.mTvNum).getVisibility())
            holder.setVisible(R.id.mTvNum, true);
        holder.setText(R.id.mTvNum, String.valueOf(item.getGift_number()));
        if (HnMallListModel.BuyTypeScore.equals(item.getGift_buy_category())) {
            holder.setText(R.id.mTvGiftCoin, item.getGift_score() + HnUiUtils.getString(R.string.integral));
            ((TextView) holder.getView(R.id.mTvGiftCoin)).setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_tt_integral_gray, 0, 0, 0);
        } else {
            ((TextView) holder.getView(R.id.mTvGiftCoin)).setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_coin_36, 0, 0, 0);
            holder.setText(R.id.mTvGiftCoin, item.getGift_coin());
        }
        holder.setText(R.id.mTvGiftName, item.getGift_name());

        if (item.isCheck()) {
            holder.getView(R.id.mTvGiftName).setSelected(true);
            holder.setVisible(R.id.mIvSelect,true);
            holder.setBackgroundResource(R.id.mLlClick, R.drawable.shape_bg_gift_select);
        } else {
            holder.setVisible(R.id.mIvSelect,false);
            holder.getView(R.id.mTvGiftName).setSelected(false);
            holder.setBackgroundResource(R.id.mLlClick, 0);
        }
    }


    /**
     * 更新选中
     */
    public void updateSelected(String id) {
        for (HnGiftBackpackModel.DBean.ListBean bean : getData()) {
            if (bean != null && id.equals(bean.getGift_id())) {
                remove(bean);
                break;
            }
        }

    }


}