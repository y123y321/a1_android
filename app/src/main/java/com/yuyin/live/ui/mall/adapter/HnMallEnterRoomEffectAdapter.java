package com.yuyin.live.ui.mall.adapter;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.view.edit.HnSkinTextView;
import com.hn.library.view.group.HnRelativeLayout;
import com.reslibrarytwo.model.HnMallListModel;
import com.yuyin.live.R;

import java.util.List;

public class HnMallEnterRoomEffectAdapter extends BaseQuickAdapter<HnMallListModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {

    private String mSelectItemId ="-1";
    private boolean isMine = false;
    public HnMallEnterRoomEffectAdapter(@Nullable List<HnMallListModel.DBean.ListBean> data, boolean isMine) {
        super(R.layout.adapter_mall_enter_room_effect,data);
        this.isMine = isMine;
    }

    @Override
    protected void convert(BaseViewHolder helper, HnMallListModel.DBean.ListBean item) {
        HnRelativeLayout mLlSelect = helper.getView(R.id.mLlSelect);
        if (mSelectItemId .equals(item.getOrnament_id())) {
            helper.setGone(R.id.mIvSelect, false);
            mLlSelect.setBackground(ContextCompat.getDrawable(getContext(),R.drawable.shape_mall_img_bg_top));
        } else {
            helper.setGone(R.id.mIvSelect, true);
            mLlSelect.setBackground(ContextCompat.getDrawable(getContext(),R.drawable.shape_mall_img_bg_f5_top));
        }


        FrescoExtKt.setControllerOriginal(helper.getView(R.id.mIvImage), item.getOrnament_static_img());
        helper.setText(R.id.mTvDay, "-1".equals(item.getOrnament_effective_day()) ? "永久" : (item.getOrnament_effective_day() + "天"));

        helper.setText(R.id.mTvName, item.getOrnament_name());
        HnSkinTextView mTvPrice = helper.getView(R.id.mTvPrice);
        if (isMine) {
            mTvPrice.setText(item.getShow_time());
            mTvPrice.setLeftDrawable(0);
            if ("Y".equals(item.getExpire_flg())) {
                mTvPrice.setTextColor(ContextCompat.getColor(getContext(), R.color.comm_text_color_black_s));
            } else {
                mTvPrice.setTextColor(ContextCompat.getColor(getContext(), R.color.comm_text_color_main));
            }
        } else if (HnMallListModel.BuyTypeScore.equals(item.getOrnament_buy_category())) {
            mTvPrice.setText(item.getOrnament_sale_score());
            mTvPrice.setLeftDrawable(R.drawable.icon_integral_small);
            mTvPrice.setTextColor(ContextCompat.getColor(getContext(), R.color.comm_text_color_black_hs));
        } else if (HnMallListModel.BuyTypeCoin.equals(item.getOrnament_buy_category())) {
            mTvPrice.setText(item.getOrnament_sale_coin());
            mTvPrice.setLeftDrawable(R.drawable.icon_coin_48);
            mTvPrice.setTextColor(ContextCompat.getColor(getContext(), R.color.comm_text_color_black_hs));
        }else {
            mTvPrice.setText(item.getOrnament_subtitle());
            mTvPrice.setLeftDrawable(0);
            mTvPrice.setTextColor(ContextCompat.getColor(getContext(), R.color.comm_text_color_black_hs));
        }
        helper.setGone(R.id.mIvPlay, false);

    }
    public void setSelectItem(String pos) {
        mSelectItemId = pos;
        notifyDataSetChanged();
    }
    public void setSelectItemNoNotify(String id) {
        mSelectItemId = id;
    }
}
