package com.yuyin.live.ui.gift.adapter;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.animation.ScaleAnimation;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.HnUiUtils;
import com.reslibrarytwo.event.HnGiftEvent;
import com.reslibrarytwo.model.HnGiftBackpackModel;
import com.reslibrarytwo.model.HnMallListModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.gift.dialog.HnGiftDialog;
import com.yuyin.live.ui.gift.HnGiftWallEvent;

import org.greenrobot.eventbus.EventBus;

import java.util.List;


/**
 *
 */
public class HnGiftBackpackAdapter extends BaseQuickAdapter<HnGiftBackpackModel.DBean.ListBean, BaseViewHolder> {


    public HnGiftBackpackAdapter(@Nullable List<HnGiftBackpackModel.DBean.ListBean> data) {
        super(R.layout.adapter_item_gift, data);
    }

    @Override
    public int getDefItemCount() {
        return super.getDefItemCount();
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, HnGiftBackpackModel.DBean.ListBean item) {
        holder.getView(R.id.mLlClick).setOnClickListener(v -> {
            if (System.currentTimeMillis() - mClickTime < 300) {
                return;
            }
            mClickTime = System.currentTimeMillis();

            EventBus.getDefault().post(new HnGiftEvent(
                    item.getGift_id(),
                    item.getGift_name(),
                    item.getGift_coin(),
                    item.getGift_logo(),
                    item.getGift_source(),
                    item.getKnapsack_item_id(),
                    item.getGift_number(),
                    true,
                    "get".equals(item.getGift_buy_category()),
                    item.getGoods_category(),
                    item.getKnapsack_category(),
                    !HnGiftDialog.GIFT_Treasure.equals(item.getGoods_category())
            ));
            if (HnGiftDialog.GIFT_Treasure.equals(item.getGoods_category())) {
                EventBus.getDefault().post(new HnGiftWallEvent(HnGiftDialog.GIFT_Treasure, item.getTitle_show(),
                        true,item.getTitle_rule_url(),item.getTitle_gift_logo()));

            } else if ("Y".equals(item.getUser_title_flg())) {
                EventBus.getDefault().post(new HnGiftWallEvent(HnGiftDialog.GIFT_Title,
                        item.getTitle_show(), true, null,
                        item.getTitle_gift_logo()));
            } else {
                EventBus.getDefault().post(new HnGiftWallEvent(
                        null, "0", false, null,
                        null));
            }

        });
        FrescoExtKt.setControllerOriginal(holder.getView(R.id.mIvGift), item.getGift_logo());
        if (View.VISIBLE != holder.getView(R.id.mTvNum).getVisibility())
            holder.setVisible(R.id.mTvNum, true);
        holder.setText(R.id.mTvNum, "x"+String.valueOf(item.getGift_number()));
        if (HnMallListModel.BuyTypeScore.equals(item.getGift_buy_category())) {
            holder.setText(R.id.mTvGiftCoin, item.getGift_score() + HnUiUtils.getString(R.string.integral));
            ((TextView) holder.getView(R.id.mTvGiftCoin)).setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_tt_integral_gray, 0, 0, 0);
        } else {
            ((TextView) holder.getView(R.id.mTvGiftCoin)).setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_coin_36, 0, 0, 0);
            holder.setText(R.id.mTvGiftCoin, item.getGift_coin());
        }
        holder.setText(R.id.mTvGiftName, item.getGift_name());

        if (item.isCheck()) {
            if (animation == null) initAnimation(getContext());
            holder.getView(R.id.mIvGift).startAnimation(animation);
            holder.getView(R.id.mTvGiftName).setSelected(true);
            holder.setBackgroundResource(R.id.mLlClick, R.drawable.shape_bg_gift_select);
        } else {
            holder.getView(R.id.mIvGift).clearAnimation();
            holder.getView(R.id.mTvGiftName).setSelected(false);
            holder.setBackgroundResource(R.id.mLlClick, 0);
        }
    }

    private ScaleAnimation animation;
    private long mClickTime = 0;


    private void initAnimation(Context context) {
        animation = (ScaleAnimation) AnimationUtils.loadAnimation(context, R.anim.gift_anim);
    }

    /**
     * 清除列表选择状态
     */
    public void clearSelected(String id) {
        int i = -1;
        for (HnGiftBackpackModel.DBean.ListBean bean : getData()) {
            if (bean != null && id.equals(bean.getGift_id())) {
                bean.setCheck(false);
                i = getData().indexOf(bean);
                break;
            }
        }
        if (i >= 0 && i < getDefItemCount()) {
            notifyItemChanged(i);
        } else {
            notifyDataSetChanged();
        }

    }

    /**
     * 更新选中
     */
    public void updateSelected(String id) {
        int i = -1;
        for (HnGiftBackpackModel.DBean.ListBean bean : getData()) {
            if (bean != null && id.equals(bean.getGift_id())) {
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

    /**
     * 更新选中
     */
    public void updateSelected(String id, String num) {
        int i = -1;
        for (HnGiftBackpackModel.DBean.ListBean bean : getData()) {
            if (bean != null && id.equals(bean.getGift_id())) {
                bean.setGift_number(num);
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