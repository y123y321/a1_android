package com.yuyin.live.widget;

import android.view.View;
import android.widget.TextView;

import com.hn.library.banner.convenientbanner.holder.Holder;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.reslibrarytwo.model.HnHomeModel;
import com.yuyin.live.R;

/**
 */

public class HnBannerHomeWallHolderView extends Holder<HnHomeModel.DBean.LoveWallListBean> {
    private FrescoImageView mIvHead;
    private TextView mTvName,mTvContent;

    public HnBannerHomeWallHolderView(View itemView) {
        super(itemView);
    }

    @Override
    protected void initView(View itemView) {
        mIvHead = itemView.findViewById(R.id.mIvWallUserImg);
        mTvName = itemView.findViewById(R.id.mTvWallName);
        mTvContent = itemView.findViewById(R.id.mTvWallContent);
    }

    @Override
    public void updateUI(HnHomeModel.DBean.LoveWallListBean data) {
        try {
            FrescoExtKt.setControllerDefUrl(mIvHead,data.getUser_avatar(),FrescoExtKt.Width_Size_Min);
            mTvName.setText(data.getUserNameMaxLength());
            mTvContent.setText(data.getLove_wall_content());
        } catch (Error e) {
        } catch (Exception e) {
        }
    }
}