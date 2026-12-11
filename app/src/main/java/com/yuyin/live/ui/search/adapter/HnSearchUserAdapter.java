package com.yuyin.live.ui.search.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.graphics.Color;
import androidx.annotation.Nullable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.view.edit.HnSkinTextView;
import com.hn.library.utils.HnLevelUtil;
import com.reslibrarytwo.model.HnUserListModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnSearchUserAdapter extends BaseQuickAdapter<HnUserListModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    private String keyword = "";
    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public HnSearchUserAdapter(@Nullable List<HnUserListModel.DBean.ListBean> data) {
        super(R.layout.adapter_search_user, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnUserListModel.DBean.ListBean item) {
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvHead), item.getUser_avatar());
        helper.setText(R.id.mTvId, "ID: " + item.getUser_number());
        HnSkinTextView mTvName = helper.getView(R.id.mTvName);
        if (HnConstants.BOY.equals(item.getUser_gender())) {//男
            mTvName.setRightDrawable(R.drawable.icon_boy_single);
        } else {
            mTvName.setRightDrawable(R.drawable.icon_gril_single);
        }
        if (!TextUtils.isEmpty(item.getUser_nickname())) {
            int bstart = item.getUser_nickname().indexOf(keyword);
            int bend = bstart + keyword.length();
            if(bstart>-1&&bend>-1){
                SpannableString spannableString = new SpannableString(item.getUser_nickname());
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF6B64")),bstart, bend, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                mTvName.setText(spannableString);
            }else {
                mTvName.setText( HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
            }
        }

        if (HnUserControl.getInstance().isGoodUserNumber(item.getUser_number(), "")) {
            ((HnSkinTextView) helper.getView(R.id.mTvId)).setLeftDrawable(R.drawable.icon_goodnumber_type);
        } else {
            ((HnSkinTextView) helper.getView(R.id.mTvId)).setLeftDrawable(0);
        }

        HnLevelUtil.setUserLevel(helper.getView(R.id.mIvCharmLv),item.getUser_charm_level(),helper.getView(R.id.mIvRichLv), item.getUser_rich_level());
    }
}
