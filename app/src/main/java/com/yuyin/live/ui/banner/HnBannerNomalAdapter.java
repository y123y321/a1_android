package com.yuyin.live.ui.banner;

import android.view.View;

import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.hn.library.banner.convenientbanner.holder.Holder;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.reslibrarytwo.model.HnBannerModel;
import com.reslibrarytwo.model.HnHomeSkillFunModel;
import com.yuyin.live.R;

/**
 */

public class HnBannerNomalAdapter extends Holder<HnBannerModel.DBean.CarouselBean> {
    private FrescoImageView mIvImg;

    public HnBannerNomalAdapter(View itemView) {
        super(itemView);
    }

    @Override
    protected void initView(View itemView) {
        mIvImg = itemView.findViewById(R.id.mIvBannerImg);
    }

    @Override
    public void updateUI(HnBannerModel.DBean.CarouselBean data) {
        try {
            if (mIvImg != null) {
                PipelineDraweeControllerBuilder controller = Fresco.newDraweeControllerBuilder();
                controller.setUri(data.getCarousel_url());
                controller.setOldController(mIvImg.getController());
                com.hn.library.fresco.FrescoExtKt.setSizedController(mIvImg, controller);
            }
        } catch (Error | Exception e) {
        }
    }
}