package com.yuyin.live.ui.banner;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;

import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.hn.library.banner.mzbanner.holder.MZViewHolder;
import com.hn.library.config.NetConstant;
import com.hn.library.fresco.FrescoImageView;
import com.reslibrarytwo.model.HnBannerModel;
import com.yuyin.live.R;

/**
 */

public class HnBannerMzAdapter implements MZViewHolder<HnBannerModel.DBean.CarouselBean> {
    private FrescoImageView mIvBannerImg;

    @Override
    public View createView(Context context) {
        // 返回页面布局文件
        View view = LayoutInflater.from(context).inflate(R.layout.layout_banner_server, null);
        mIvBannerImg = view.findViewById(R.id.mIvBannerImg);
        return view;
    }

    @Override
    public void onBind(Context context, int position, HnBannerModel.DBean.CarouselBean data) {
        try {
            if (mIvBannerImg != null) {
                PipelineDraweeControllerBuilder controller = Fresco.newDraweeControllerBuilder();
                controller.setUri(NetConstant.setImageUrl(data.getCarousel_url()));
                controller.setOldController(mIvBannerImg.getController());
                com.hn.library.fresco.FrescoExtKt.setSizedController(mIvBannerImg, controller);
            }
        } catch (Error e) {
        }

    }

}
