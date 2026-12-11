package com.yuyin.live.widget;

import android.view.View;

import com.hn.library.banner.convenientbanner.ConvenientBanner;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.yuyin.live.R;

import com.hn.library.banner.convenientbanner.holder.Holder;

/**
 */

public class HnBannerImageHolderView extends Holder<String> {
    private FrescoImageView ivPost;

    public HnBannerImageHolderView(View itemView) {
        super(itemView);
    }

    @Override
    protected void initView(View itemView) {
        ivPost = itemView.findViewById(R.id.mIvBannerImg);
    }

    @Override
    public void updateUI(String data) {
        try {
            if (ivPost != null) {
                if (ConvenientBanner.NO_IMAGE.equals(data)) {
                    FrescoExtKt.setControllerDefRes(ivPost, R.drawable.icon_userhomme_bg1);
                } else {
                    FrescoExtKt.setControllerMax(ivPost, data);
                }
            }
        } catch (Error e) {
        } catch (Exception e) {
        }
    }
}