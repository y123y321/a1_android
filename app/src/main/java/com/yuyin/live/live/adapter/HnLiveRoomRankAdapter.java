package com.yuyin.live.live.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;
import android.view.View;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.view.edit.HnSkinTextView;
import com.reslibrarytwo.model.HnRankModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnLiveRoomRankAdapter extends BaseQuickAdapter<HnRankModel.DBean.RankBean, BaseViewHolder> {

    public HnLiveRoomRankAdapter(@Nullable List<HnRankModel.DBean.RankBean> data) {
        super(R.layout.adapter_live_room_rank, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnRankModel.DBean.RankBean item) {
        helper.setGone(R.id.mTvNumber,false);
        helper.setGone(R.id.mIvOther,false);
        helper.setGone(R.id.mTvName,false);
        helper.setGone(R.id.llEnd,false);
        helper.setGone(R.id.mLoading,true);
//        helper.setGone(R.id.ivCp,!item.isCp());

        TextView textView = helper.getView(R.id.mTvNumber);
        switch (helper.getAdapterPosition()){
            case 0:
                textView.setText("");
                Drawable nav_up1 = getContext().getResources().getDrawable(R.drawable.icon_compain_1);
                nav_up1.setBounds(0, 0, nav_up1.getMinimumWidth(), nav_up1.getMinimumHeight());
                textView.setCompoundDrawables(nav_up1, null, null, null);
                break;
            case 1:
                textView.setText("");
                Drawable nav_up2 = getContext().getResources().getDrawable(R.drawable.icon_compain_2);
                nav_up2.setBounds(0, 0, nav_up2.getMinimumWidth(), nav_up2.getMinimumHeight());
                textView.setCompoundDrawables(nav_up2, null, null, null);
                break;
            case 2:
                textView.setText("");
                Drawable nav_up3 = getContext().getResources().getDrawable(R.drawable.icon_compain_3);
                nav_up3.setBounds(0, 0, nav_up3.getMinimumWidth(), nav_up3.getMinimumHeight());
                textView.setCompoundDrawables(nav_up3, null, null, null);
                break;
            default:
                helper.setText(R.id.mTvNumber, getData().indexOf(item) + 1 + "");
                textView.setCompoundDrawables(null, null, null, null);
                break;
        }
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvOther), item.getUser_avatar());
        helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
        HnSkinTextView mTvPay = helper.getView(R.id.mTvPay);
        mTvPay.setVisibility(View.VISIBLE);
        mTvPay.setText(item.getRank_score() + "");
        helper.setGone(R.id.mTvHint, true);
        mTvPay.setLeftDrawable(R.drawable.icon_coin_36);
    }

}
