package com.yuyin.live.widget;

import android.view.View;
import android.widget.TextView;

import com.hn.library.banner.convenientbanner.holder.Holder;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.reslibrarytwo.model.HnRecommendRoomModel;
import com.yuyin.live.R;

/**
 */

public class HnBannerRecomRoomHolderView extends Holder<HnRecommendRoomModel.DBean.ListBean> {
    private FrescoImageView mIvRoom;
    private TextView mTvRoomName;

    public HnBannerRecomRoomHolderView(View itemView) {
        super(itemView);
    }

    @Override
    protected void initView(View itemView) {
        mIvRoom = itemView.findViewById(R.id.mIvRoomImg);
        mTvRoomName = itemView.findViewById(R.id.mTvRoomName);
    }

    @Override
    public void updateUI(HnRecommendRoomModel.DBean.ListBean data) {
        try {
            if (mIvRoom != null) {
                FrescoExtKt.setControllerDefUrl(mIvRoom, data.getRoom_cover(),FrescoExtKt.Width_Size_Max);
                mTvRoomName.setText(data.getRoom_name());
            }
        } catch (Error e) {
        } catch (Exception e) {
        }
    }
}