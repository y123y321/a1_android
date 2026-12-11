package com.yuyin.live.ui.userrank.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.view.edit.HnSkinTextView;
import com.reslibrarytwo.model.HnRankModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnRoomPartyRankAdapter extends BaseQuickAdapter<HnRankModel.DBean.RankBean, BaseViewHolder> {
    private boolean isRich = false, isRoom = false;
    private String mRankType;
    private long threeCoin;

    public HnRoomPartyRankAdapter(boolean isRich, @Nullable List<HnRankModel.DBean.RankBean> data, String mRankType, boolean isRoom) {
        super(R.layout.adapter_roomparty_rank, data);
        this.isRich = isRich;
        this.isRoom = isRoom;
        this.mRankType = mRankType;
    }

    @Override
    protected void convert(BaseViewHolder helper, HnRankModel.DBean.RankBean item) {

            helper.setText(R.id.mTvNumber, getData().indexOf(item) + 4 + "");
            FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvOther), item.getUser_avatar());
            helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
            HnSkinTextView mTvPay = helper.getView(R.id.mTvPay);
            mTvPay.setVisibility(View.VISIBLE);
            String result = item.getRank_score()+"";

            TextView tvCoins = helper.getView(R.id.mTvCoins);
            helper.setText(R.id.mTvCoins, result);
            if(!isRich){
                tvCoins.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_home_hot_value_gif_red,0,0,0);
            }else{
                tvCoins.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_coin_36,0,0,0);
            }

//             if (isRoom) {
                mTvPay.setText(item.getRank_score() + "");
                helper.setGone(R.id.lnTvHint, false);
//                helper.setText(R.id.mTvHint," " + item.getRank_score());

                if (0 == getData().indexOf(item)) {
                    helper.setText(R.id.mTvHint," " + (threeCoin - item.getRank_score()));
                } else {
                    helper.setText(R.id.mTvHint," " + (getData().get(getData().indexOf(item) - 1).getRank_score() - item.getRank_score()));
                }

//            } else if (0 == getData().indexOf(item)) {
//                mTvPay.setText(threeCoin - item.getRank_score() + "");
//                helper.setGone(R.id.mTvHint, true);
//            } else {
//                helper.setGone(R.id.mTvHint, true);
//                mTvPay.setText(getData().get(getData().indexOf(item) - 1).getRank_score() - item.getRank_score() + "");
//            }

        if (isRich) {
            mTvPay.setLeftDrawable(R.drawable.icon_coin_36);
        } else {
            mTvPay.setLeftDrawable(R.drawable.icon_home_hot_value_gif_red);
        }
//        if(!isRoom){
//            mTvPay.setVisibility(View.GONE);
//        }else {
//            mTvPay.setVisibility(View.VISIBLE);
//        }
        mTvPay.setVisibility(View.GONE);

    }

    public void setThreeCoin(long threeCoin) {
        this.threeCoin = threeCoin;
    }
}
