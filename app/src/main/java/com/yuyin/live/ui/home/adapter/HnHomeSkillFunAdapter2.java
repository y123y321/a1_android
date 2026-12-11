package com.yuyin.live.ui.home.adapter;

import android.view.View;

import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.banner.convenientbanner.ConvenientBanner;
import com.hn.library.banner.convenientbanner.holder.CBViewHolderCreator;
import com.hn.library.base.BaseActivity;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.svga.SVGAUtilKt;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.reslibrarytwo.model.HnHomeSkillFunModel;
import com.yuyin.live.R;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.track.HnTrackingConstant;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

public class HnHomeSkillFunAdapter2 extends BaseMultiItemQuickAdapter<HnHomeSkillFunModel.DBean.ListBean, BaseViewHolder> {

    private BaseActivity mActivity;

    public HnHomeSkillFunAdapter2(BaseActivity mActivity, @Nullable List<HnHomeSkillFunModel.DBean.ListBean> data) {
        super(data);
        this.mActivity = mActivity;
        addItemType(HnHomeSkillFunModel.TYPE_Top, R.layout.adapter_home_skill_fun_top);
        addItemType(HnHomeSkillFunModel.TYPE_Bottom, R.layout.adapter_home_skill_fun_bottom2);
        addItemType(HnHomeSkillFunModel.TYPE_Banner, R.layout.adapter_home_skill_fun_banner2);
    }

    @Override
    protected void convert(@NotNull BaseViewHolder helper, HnHomeSkillFunModel.DBean.ListBean item) {
        helper.setText(R.id.mTvTitle, item.getTitle_name());
        helper.setText(R.id.mTvContent, item.getSlogan());
        helper.getView(R.id.mTvTitle).setSelected(!"1".equals(item.getText_color()));
        helper.getView(R.id.mTvContent).setSelected(!"1".equals(item.getText_color()));
        switch (helper.getItemViewType()) {
            case HnHomeSkillFunModel.TYPE_Top:
                FrescoExtKt.setControllerOriginal(helper.getView(R.id.mIvImg), item.getIcon_v2(), FrescoExtKt.Width_Size_Max);
//                FrescoConfig.getControllerNoPlaceOriginal(helper.getView(R.id.mIvImg), item.getIcon_v2());
                break;
            case HnHomeSkillFunModel.TYPE_Bottom:
                FrescoExtKt.setControllerOriginal(helper.getView(R.id.mIvImg), item.getIcon_v2(), FrescoExtKt.Width_Size_Max);
//                FrescoConfig.getControllerNoPlaceOriginal(helper.getView(R.id.mIvImg), item.getIcon_v3());
                break;
            case HnHomeSkillFunModel.TYPE_Banner:
                FrescoExtKt.setControllerOriginal(helper.getView(R.id.mIvImg), item.getIcon_v2(), FrescoExtKt.Width_Size_Max);
//                FrescoConfig.getControllerNoPlaceOriginal(helper.getView(R.id.mIvImg), item.getIcon_v3());
                helper.setGone(R.id.rlBanner, true);
                break;
        }

        helper.getView(R.id.mRLClick).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mListener != null) mListener.onItemClick(item);
            }
        });

    }

    private OnItemViewClickListener mListener;

    public interface OnItemViewClickListener {
        void onItemClick(HnHomeSkillFunModel.DBean.ListBean bean);
    }

    public void setOnItemViewClickListener(OnItemViewClickListener listener) {
        this.mListener = listener;
    }
}
