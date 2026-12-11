package com.yuyin.live.ui.home.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.hn.library.banner.convenientbanner.ConvenientBanner;
import com.hn.library.banner.convenientbanner.holder.Holder;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.reslibrarytwo.model.HnHomeSkillFunModel;
import com.yuyin.live.R;

/**
 */

public class HnHomeBannerHolderView extends Holder<HnHomeSkillFunModel.DBean.ListBean.RoomListBean> {
    private FrescoImageView mIvImg;

    public HnHomeBannerHolderView(View itemView) {
        super(itemView);
    }

    @Override
    protected void initView(View itemView) {
        mIvImg = itemView.findViewById(R.id.mIvImg);
    }

    @Override
    public void updateUI(HnHomeSkillFunModel.DBean.ListBean.RoomListBean data) {
        try {
            if (mIvImg != null) {
                FrescoExtKt.setControllerDefStatic(mIvImg, data.getRoom_cover(),FrescoExtKt.Width_Size_Max);
            }
        } catch (Error | Exception e) {
        }
    }
}