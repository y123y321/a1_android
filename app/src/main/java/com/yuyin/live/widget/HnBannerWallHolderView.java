package com.yuyin.live.widget;

import android.view.View;
import android.widget.ImageView;

import com.hn.library.banner.convenientbanner.holder.Holder;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.fresco.FrescoImageView;
import com.reslibrarytwo.model.HnConfessionWallRankModel;
import com.yuyin.live.R;

/**
 */

public class HnBannerWallHolderView extends Holder<HnConfessionWallRankModel.DBean.ListBean> {
    private FrescoImageView mIvLeft;
    private FrescoImageView mIvRight;
    private ImageView mTvRank;

    public HnBannerWallHolderView(View itemView) {
        super(itemView);
    }

    @Override
    protected void initView(View itemView) {
        mIvLeft = itemView.findViewById(R.id.mIvLeft);
        mIvRight = itemView.findViewById(R.id.mIvRight);
        mTvRank = itemView.findViewById(R.id.mTvRank);
    }

    @Override
    public void updateUI(HnConfessionWallRankModel.DBean.ListBean data) {
        try {
            if (mIvLeft != null) FrescoExtKt.setControllerDefUrlNoPlace(mIvLeft, data.getUser_avatar());
            if (mIvRight != null)  FrescoExtKt.setControllerDefUrlNoPlace(mIvRight, data.getGu_user_avatar());
            if (mTvRank != null) {
                switch (data.getRank()){
                    case 1:
                        mTvRank.setImageResource(R.drawable.icon_wall_banner1);
                        break;
                    case 2:
                        mTvRank.setImageResource(R.drawable.icon_wall_banner2);
                        break;
                    case 3:
                        mTvRank.setImageResource(R.drawable.icon_wall_banner3);
                        break;
                }
            }
        } catch (Error e) {
        } catch (Exception e) {
        }
    }
}