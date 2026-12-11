package com.yuyin.live.widget;

import android.view.View;

import com.hn.library.banner.convenientbanner.ConvenientBanner;
import com.hn.library.banner.convenientbanner.holder.Holder;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.reslibrarytwo.model.HnRoomActivityBannerModel;
import com.yuyin.live.R;

/**
 */

public class HnBannerRoomHolderView extends Holder<HnRoomActivityBannerModel.DBean.ListBean> {
    private FrescoImageView ivPost;

    public HnBannerRoomHolderView(View itemView) {
        super(itemView);
    }

    @Override
    protected void initView(View itemView) {
        ivPost = itemView.findViewById(R.id.mIvBannerImg);
    }

    @Override
    public void updateUI(HnRoomActivityBannerModel.DBean.ListBean data) {
        try {
            if (ivPost != null) {
                if (ConvenientBanner.NO_IMAGE.equals(data)) {
                    FrescoExtKt.setControllerDefRes(ivPost, R.drawable.icon_def_place_one);
                } else {
                    FrescoExtKt.setControllerOriginal(ivPost, data.getActivity_icon());
                }
            }
        } catch (Error e) {
        } catch (Exception e) {
        }
    }
}