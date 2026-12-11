package com.yuyin.live.ui.chat.adapter;

import android.text.TextUtils;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.coorchice.library.SuperTextView;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.HnDateUtils;
import com.reslibrarytwo.model.HnSystemNotifyModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnSystemNoticeAdapter extends BaseMultiItemQuickAdapter<HnSystemNotifyModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    public HnSystemNoticeAdapter(@Nullable List<HnSystemNotifyModel.DBean.ListBean> data) {
        super( data);
        addItemType(HnSystemNotifyModel.Cover, R.layout.adapter_system_notice);
        addItemType(HnSystemNotifyModel.NoCover, R.layout.adapter_system_notice_nocover);
        addChildClickViewIds(R.id.mTvLeft,R.id.mTvRight);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnSystemNotifyModel.DBean.ListBean item) {
        switch (helper.getItemViewType()) {
            case HnSystemNotifyModel.Cover:
                FrescoExtKt.setControllerOriginal(helper.getView(R.id.mIvImg),item.getCover());
                helper.setText(R.id.mTvTitle, item.getTitle());
                helper.setText(R.id.mTvContent, item.getContent());
                helper.setText(R.id.mTvTime, HnDateUtils.dateFormat(item.getUpdate_time(), "yyyy-MM-dd HH:mm"));

                if (!TextUtils.isEmpty(item.getTarget_url())){
                    helper.setGone(R.id.tvLookDetail,false);
                }else {
                    helper.setGone(R.id.tvLookDetail,true);
                }

                break;
            case HnSystemNotifyModel.NoCover:
                helper.setText(R.id.mTvTitle, item.getTitle());
                helper.setText(R.id.mTvContent, item.getContent());
                helper.setText(R.id.mTvTime, HnDateUtils.dateFormat(item.getUpdate_time(), "yyyy-MM-dd HH:mm"));
                break;
        }

        if ("organization_invite".equals(item.getType())) {
            helper.setGone(R.id.mLlSociety, false);
            //'C(未操作)', 'Y(同意)', 'N(拒绝)', 'O(已过期)'
            switch (item.getStatus()) {
                case "C":
                    helper.setGone(R.id.mTvLeft, false);
                    helper.setGone(R.id.mTvRight, false);
                    helper.setText(R.id.mTvLeft, "拒绝");
                    helper.setText(R.id.mTvRight, "接受");
                    ((SuperTextView)helper.getView(R.id.mTvRight)).setSolid(ContextCompat.getColor(getContext(),R.color.main_color_theme));
                    ((SuperTextView)helper.getView(R.id.mTvLeft)).setSolid(ContextCompat.getColor(getContext(),R.color.comm_text_color_main));
                    break;
                case "Y":
                    helper.setGone(R.id.mTvLeft, true);
                    helper.setGone(R.id.mTvRight, false);
                    helper.setText(R.id.mTvRight, "已接受");
                    ((SuperTextView)helper.getView(R.id.mTvRight)).setSolid(ContextCompat.getColor(getContext(),R.color.comm_bg_ddd));
                    break;
                case "N":
                    helper.setGone(R.id.mTvLeft, true);
                    helper.setGone(R.id.mTvRight, false);
                    helper.setText(R.id.mTvRight, "已拒绝");
                    ((SuperTextView)helper.getView(R.id.mTvRight)).setSolid(ContextCompat.getColor(getContext(),R.color.comm_bg_ddd));
                    break;
                case "O":
                    helper.setGone(R.id.mTvLeft, true);
                    helper.setGone(R.id.mTvRight, false);
                    helper.setText(R.id.mTvRight, "已过期");
                    ((SuperTextView)helper.getView(R.id.mTvRight)).setSolid(ContextCompat.getColor(getContext(),R.color.comm_bg_ddd));
                    break;
            }
        } else {
            helper.setGone(R.id.mLlSociety, true);
        }
    }
}
