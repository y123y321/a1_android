package com.yuyin.live.ui.userrank.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.graphics.Color;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.HnLevelUtil;
import com.hn.library.utils.HnUtils;
import com.reslibrarytwo.model.HnRoomRankGuardModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnRoomRankGuardAdapter extends BaseQuickAdapter<HnRoomRankGuardModel.DBean.RowsBean, BaseViewHolder>  {

    public HnRoomRankGuardAdapter(@Nullable List<HnRoomRankGuardModel.DBean.RowsBean> data) {
        super(R.layout.adapter_room_rank_guard, data);
        addChildClickViewIds(R.id.mIvHeadLeft,R.id.mIvHeadRight);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnRoomRankGuardModel.DBean.RowsBean item) {

        switch (helper.getLayoutPosition()){
//            case 0:
//                helper.setVisible(R.id.mIvNum,true);
//                helper.setVisible(R.id.mTvNum,false);
//                helper.setImageResource(R.id.mIvNum,R.drawable.tx_icon_rank_guard_1);
//                helper.setTextColor(R.id.mTvHint, Color.parseColor("#FAFF6E"));
//                break;
            case 0:
                helper.setVisible(R.id.mIvNum,true);
                helper.setVisible(R.id.mTvNum,false);
                helper.setImageResource(R.id.mIvNum,R.drawable.tx_icon_rank_guard_2);
                helper.setTextColor(R.id.mTvHint, Color.parseColor("#5B56FF"));
                break;
            case 1:
                helper.setVisible(R.id.mIvNum,true);
                helper.setVisible(R.id.mTvNum,false);
                helper.setImageResource(R.id.mIvNum,R.drawable.tx_icon_rank_guard_3);
                helper.setTextColor(R.id.mTvHint, Color.parseColor("#D1701F"));
                break;
            default:
                helper.setVisible(R.id.mIvNum,false);
                helper.setVisible(R.id.mTvNum,true);
                helper.setText(R.id.mTvNum,String.valueOf(helper.getLayoutPosition()+1));
                helper.setTextColor(R.id.mTvHint, Color.parseColor("#333333"));
                break;
        }
        HnLevelUtil.setUserLevel(helper.getView(R.id.mIvCharmLv), null,
                helper.getView(R.id.mIvRichLv), item.getUser().getUser_rich_level(),
                helper.getView(R.id.mIvMedal)     ,item.getUser().getUser_nobility_source(),
                helper.getView(R.id.mIvHeadTitle), "");

        FrescoExtKt.setControllerDefUrlNoPlace(helper.getView(R.id.mIvHeadLeft), item.getUser().getUser_avatar());
        FrescoExtKt.setControllerDefUrlNoPlace(helper.getView(R.id.mIvHeadRight), item.getGet_user().getUser_avatar());
        helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUser().getUser_nickname(), item.getUser().getUser_colorful_nickname()));
        helper.setText(R.id.mTvOtherName, HnColorfulNicknameUtil.buildNickname(item.getGet_user().getUser_nickname(), item.getGet_user().getUser_colorful_nickname()));
        helper.setText(R.id.mTvHint, HnUtils.setRoomMicHeart(item.getRank_score(),false));
    }

    @Override
    public int getDefItemCount() {
        return super.getDefItemCount();
    }
}
