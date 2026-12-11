package com.yuyin.live.ui.mall.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.animation.AnimationUtils;
import android.view.animation.ScaleAnimation;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoExtKt;
import com.reslibrarytwo.model.HnGiftListModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.gift.dialog.HnGiftDialog;

import java.util.List;

public class HnMallTreasureAdapter extends BaseQuickAdapter<HnGiftListModel.DBean.GiftBean.ItemsBean, BaseViewHolder> {
    private ScaleAnimation animation;

    public HnMallTreasureAdapter(@Nullable List<HnGiftListModel.DBean.GiftBean.ItemsBean> data) {
        super(R.layout.adapter_mall_treasure, data);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, HnGiftListModel.DBean.GiftBean.ItemsBean itemsBean) {
        boolean blindBoxV2 = HnGiftDialog.GIFT_BlindBoxV2.equals(itemsBean.getGoods_category())
                || "Y".equals(itemsBean.getBlind_box_v2_flg());
        String logo = blindBoxV2 && !TextUtils.isEmpty(itemsBean.getBlind_box_v2_logo())
                ? itemsBean.getBlind_box_v2_logo() : itemsBean.getGift_logo();
        String name = blindBoxV2 && !TextUtils.isEmpty(itemsBean.getBlind_box_v2_name())
                ? itemsBean.getBlind_box_v2_name() : itemsBean.getGift_name();
        String coin = blindBoxV2 && !TextUtils.isEmpty(itemsBean.getBlind_box_v2_draw_cost())
                ? itemsBean.getBlind_box_v2_draw_cost() : itemsBean.getGift_coin();
        FrescoExtKt.setControllerOriginal(holder.getView(R.id.mIvGift), logo);
        holder.setText(R.id.mTvGiftName, name);


        ((TextView) holder.getView(R.id.mTvGiftCoin)).setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_coin_36, 0, 0, 0);
        holder.setText(R.id.mTvGiftCoin, coin);


        if (itemsBean.isCheck()) {
            if (animation == null) initAnimation(getContext());
            holder.getView(R.id.mIvGift).startAnimation(animation);
            holder.getView(R.id.mLlClick).setBackgroundResource(R.drawable.shape_mall_item_bg_select);
        } else {
            holder.getView(R.id.mIvGift).clearAnimation();
            holder.getView(R.id.mLlClick).setBackgroundResource( R.drawable.shape_mall_item_bg);
        }
    }

    private void initAnimation(Context context) {
        animation = (ScaleAnimation) AnimationUtils.loadAnimation(context, R.anim.gift_anim);
    }

    @Override
    public int getDefItemCount() {
        return super.getDefItemCount();
    }

    /**
     * 清除列表选择状态
     */
    public void clearSelected(String id) {
        int i = -1;
        for (HnGiftListModel.DBean.GiftBean.ItemsBean bean : getData()) {
            if (id.equals(bean.getGift_id())) {
                bean.setCheck(false);
                i = getData().indexOf(bean);
                break;
            }
        }
        //刷新UI
        if (i >= 0 && i < getDefItemCount()) {
            notifyItemChanged(i);
        }
    }

    /**
     * 更新选中
     */
    public void updateSelected(String id) {
        int i = -1;
        for (HnGiftListModel.DBean.GiftBean.ItemsBean bean : getData()) {
            if (id.equals(bean.getGift_id())) {
                bean.setCheck(true);
                i = getData().indexOf(bean);
                break;
            }
        }
        //刷新UI
        if (i >= 0 && i < getDefItemCount()) {
            notifyItemChanged(i);
        }
    }
}
