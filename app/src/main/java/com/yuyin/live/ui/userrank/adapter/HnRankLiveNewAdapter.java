package com.yuyin.live.ui.userrank.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.graphics.Typeface;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.config.HnConstants;
import com.hn.library.fresco.FrescoExtKt;
import com.reslibrarytwo.model.HnLiveAnchorRankModel;
import com.yuyin.live.R;

import java.util.List;

public class HnRankLiveNewAdapter extends BaseQuickAdapter<HnLiveAnchorRankModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {

    public HnRankLiveNewAdapter(boolean mIsParty, @Nullable List<HnLiveAnchorRankModel.DBean.ListBean> data) {
        super(R.layout.adapter_rank_live_new, data);
        addChildClickViewIds(R.id.mIvImage);
    }


    @Override
    protected void convert(BaseViewHolder helper, HnLiveAnchorRankModel.DBean.ListBean item) {
        helper.setText(R.id.mTvRank,getData().indexOf(item)+4+"");
        ((TextView)helper.getView(R.id.mTvRank)).setTypeface(Typeface.createFromAsset(getContext().getAssets(), "fonts/DIN_Alternate_Bold.ttf"));

        helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
        TextView mTvName = helper.getView(R.id.mTvName);
        if (HnConstants.BOY.equals(item.getUser_gender())){
            mTvName.setCompoundDrawablesWithIntrinsicBounds(0,0,R.drawable.icon_boy_single_community,0);
        }else {
            mTvName.setCompoundDrawablesWithIntrinsicBounds(0,0,R.drawable.icon_gril_single_cummunity,0);
        }
        helper.setText(R.id.mTvNum,item.getTotal_score()+"");
//        FrescoExtKt.setControllerDefStatic( helper.getView(R.id.mIvImage),item.getUser_avatar());
        FrescoExtKt.setControllerDefUrl( helper.getView(R.id.mIvImage),item.getUser_avatar());
        if(!"0".equals(item.getRoom_id())){
            helper.setGone(R.id.tvLiving,false);
            helper.setGone(R.id.mIvGIF,false);
            FrescoExtKt.setControllerDefRes(helper.getView(R.id.mIvGIF),R.drawable.gif_icon_home_user_inroom,FrescoExtKt.Width_Size_Min);
        }else {
            helper.setGone(R.id.mIvGIF,true);
            helper.setGone(R.id.tvLiving,true);
        }

    }
}
