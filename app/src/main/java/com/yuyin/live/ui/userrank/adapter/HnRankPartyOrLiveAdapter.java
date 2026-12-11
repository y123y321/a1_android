package com.yuyin.live.ui.userrank.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.reslibrarytwo.model.HnRankPartyOrLiveModel;
import com.yuyin.live.R;

import java.util.List;

public class HnRankPartyOrLiveAdapter extends BaseQuickAdapter<HnRankPartyOrLiveModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    private boolean mIsParty;
    private long threeCoin;
    public HnRankPartyOrLiveAdapter(boolean mIsParty, @Nullable List<HnRankPartyOrLiveModel.DBean.ListBean> data) {
        super(R.layout.adapter_rank_party_or_live, data);
        this.mIsParty = mIsParty;
        addChildClickViewIds(R.id.mTvGo, R.id.mIvImage);
    }


    @Override
    protected void convert(BaseViewHolder helper, HnRankPartyOrLiveModel.DBean.ListBean item) {
        helper.setText(R.id.mTvRank, getData().indexOf(item) + 4 + "");
        if (mIsParty) {
            helper.setText(R.id.mTvGo, R.string.go_to_room);
            helper.setText(R.id.mTvName, item.getRoom_name());
            FrescoConfig.getGlideGifControllerMin(getContext(), helper.getView(R.id.mIvImage), item.getRoom_cover(), 6);
//            helper.setText(R.id.mTvNum, item.getParty_price() + "");

            if (0 == getData().indexOf(item)) {
                helper.setText(R.id.mTvNum,"距前1名" + (threeCoin - Long.parseLong(item.getParty_price())));
            } else {
                helper.setText(R.id.mTvNum,"距前1名" +( Long.parseLong(getData().get(getData().indexOf(item) - 1).getParty_price())-  Long.parseLong(item.getParty_price())));
            }
            if ("Y".equals(item.getLive_status())) {
                helper.setGone(R.id.mIvGIF, true);
                FrescoExtKt.setControllerDefRes(helper.getView(R.id.mIvGIF), R.drawable.gif_icon_home_user_inroom);
            } else {
                helper.setGone(R.id.mIvGIF, false);
            }

        } else {
            helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
            helper.setText(R.id.mTvNum, item.getLive_price() + "");
            FrescoConfig.getGlideGifControllerMin(getContext(), helper.getView(R.id.mIvImage), item.getUser_avatar(), 6);
            if ("Y".equals(item.getUser_live_flg())) {
                helper.setText(R.id.mTvGo, R.string.living_in_room);
                helper.setGone(R.id.mIvGIF, true);
                FrescoExtKt.setControllerDefRes(helper.getView(R.id.mIvGIF), R.drawable.gif_icon_home_user_inroom);
            } else {
                helper.setGone(R.id.mIvGIF, false);
                helper.setText(R.id.mTvGo, R.string.living_not_in_room);
            }
        }

    }
    public void setThreeCoin(long threeCoin) {
        this.threeCoin = threeCoin;
    }
}
