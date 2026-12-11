package com.yuyin.live.room.adapter;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.view.edit.HnSkinTextView;
import com.reslibrarytwo.model.HnRoomFreeGiftRankModel;
import com.yuyin.live.R;

import java.util.List;

public class HnRoomFreeGiftRankAdapter extends BaseQuickAdapter<HnRoomFreeGiftRankModel.DBean.ListBean, BaseViewHolder> {
    private boolean mNowRank;
    private String mRoomId;

    public HnRoomFreeGiftRankAdapter(@Nullable List<HnRoomFreeGiftRankModel.DBean.ListBean> data, String mRoomId) {
        super(R.layout.adapter_room_free_gift_rank,data);
        this.mRoomId=mRoomId;
    }
    public void setNowRank(boolean now){
        mNowRank=now;
    }

    @Override
    protected void convert(BaseViewHolder helper, HnRoomFreeGiftRankModel.DBean.ListBean item) {
        helper.setText(R.id.mTvRank, getData().indexOf(item) + 2 + "");
        helper.setText(R.id.mTvRoomName, item.getRoomNameMaxLength());
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvImg), item.getRoom_cover(),FrescoExtKt.Width_Size_Max);
        if (mNowRank) {
            helper.setText(R.id.mTvRoomHot, "实时人数：" +item.getRoom_online_count()
                    + "    当前热度："+item.getRoom_hot_rank_total_value());
            HnSkinTextView mTvRankState = helper.getView(R.id.mTvRankState);
            helper.getView(R.id.mTvUserName).setVisibility(View.GONE);
            helper.getView(R.id.mTvRankState).setVisibility(View.VISIBLE);
            if(item.getChange_number()>0){
                mTvRankState.setTextColor(0xFFFF6B64);
                mTvRankState.setRightDrawable(R.drawable.icon_free_gift_rank_up);
            }else if(item.getChange_number()==0){
                mTvRankState.setTextColor(ContextCompat.getColor(getContext(),R.color.comm_text_color_black_s));
                mTvRankState.setRightDrawable(R.drawable.icon_free_gift_rank_balance);
            }else if(item.getChange_number()<0){
                mTvRankState.setTextColor(0xFF29EB80);
                mTvRankState.setRightDrawable(R.drawable.icon_free_gift_rank_down);
            }
        } else {
            helper.setText(R.id.mTvRoomHot, "热度："+item.getRoom_hot_rank_total_value());
            helper.setText(R.id.mTvUserName, "热度贡献榜首 "+item.getUserNameMaxLength());
            helper.getView(R.id.mTvUserName).setVisibility(View.VISIBLE);
            helper.getView(R.id.mTvRankState).setVisibility(View.GONE);
        }
        TextView mTvRank =  helper.getView(R.id.mTvRank);
        RelativeLayout mRlP =  helper.getView(R.id.mRlP);
        if(!TextUtils.isEmpty(mRoomId)&&mRoomId.equals(item.getRoom_id())){
            mTvRank.setBackground(ContextCompat.getDrawable(getContext(),R.drawable.shape_gradient_free_gift_rank_in));
            mRlP.setBackground(ContextCompat.getDrawable(getContext(),R.drawable.icon_room_free_gift_rank_bgin));
            helper.setTextColor(R.id.mTvRank,ContextCompat.getColor(getContext(),R.color.comm_text_color_white));
        }else {
            helper.setTextColor(R.id.mTvRank,ContextCompat.getColor(getContext(),R.color.comm_text_color_black));
            mTvRank.setBackground(null);
            mRlP.setBackground(null);
        }
    }
}
