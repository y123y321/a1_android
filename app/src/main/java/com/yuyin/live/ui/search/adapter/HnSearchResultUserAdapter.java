package com.yuyin.live.ui.search.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.HnLevelUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.view.edit.HnSkinTextView;
import com.reslibrarytwo.model.HnFollowModel;
import com.reslibrarytwo.model.HnSearchResultUserModel;
import com.reslibrarytwo.model.HnUserListModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.chat.activity.HnChatActivity;

import java.util.List;

/**
 */

public class HnSearchResultUserAdapter extends BaseQuickAdapter<HnSearchResultUserModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    private String keyword = "";

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public HnSearchResultUserAdapter(@Nullable List<HnSearchResultUserModel.DBean.ListBean> data) {
        super(R.layout.adapter_search_result_user, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnSearchResultUserModel.DBean.ListBean item) {
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvHead), item.getUser_avatar());
        helper.setText(R.id.mTvId, "ID: " + item.getUser_number());
        HnSkinTextView mTvName = helper.getView(R.id.mTvName);
        if (HnConstants.BOY.equals(item.getUser_gender())) {//男
            mTvName.setRightDrawable(R.drawable.icon_boy_single_community);
        } else {
            mTvName.setRightDrawable(R.drawable.icon_gril_single_cummunity);
        }
        if (!TextUtils.isEmpty(item.getUser_nickname())) {
            int bstart = item.getUser_nickname().indexOf(keyword);
            int bend = bstart + keyword.length();
            if (bstart > -1 && bend > -1) {
                SpannableString spannableString = new SpannableString(item.getUser_nickname());
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF6B64")), bstart, bend, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                mTvName.setText(spannableString);
            } else {
                mTvName.setText( HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
            }
        }

        //是否关注
        if("Y".equals(item.getUser_follow_flg())){
            helper.setText(R.id.mTvFollow, "已关注");
            helper.setBackgroundResource(R.id.mTvFollow,R.drawable.shape_search_unattion);
        }else {
            helper.setText(R.id.mTvFollow, " 关注 ");
            helper.setBackgroundResource(R.id.mTvFollow,R.drawable.shape_search_attion);
        }

        //是否在线
        if ("Y".equals(item.getUser_online_flg())){
            helper.setText(R.id.mSpTvOnline, "在线");
            helper.setImageDrawable(R.id.mSpTvOnlinePoint, getContext().getDrawable(R.drawable.indicator_onlion));
        }else {
            helper.setText(R.id.mSpTvOnline, "离线");
            helper.setImageDrawable(R.id.mSpTvOnlinePoint, getContext().getDrawable(R.drawable.indicator_unonlion));
        }

        if (HnUserControl.getInstance().isGoodUserNumber(item.getUser_number(), "")) {
            ((HnSkinTextView) helper.getView(R.id.mTvId)).setLeftDrawable(R.drawable.icon_goodnumber_type);
        } else {
            ((HnSkinTextView) helper.getView(R.id.mTvId)).setLeftDrawable(0);
        }

        helper.setGone(R.id.mLlLv, true);

        helper.getView(R.id.mTvFollow).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                followUser(item.getUser_id(), item.getUser_follow_flg(),helper.getView(R.id.mTvFollow));
            }
        });
    }

    /**
     * 关注用户
     *
     * @param flg
     */
    private void followUser(String uid, String flg, TextView view) {
        HnUserControl.getInstance().setFollowState(uid, flg, new HnUserControl.OnUserFollowListener() {
            @Override
            public void onSuccess(String uid, String state, Object obj) {
                if("Y".equals(state)){
                    view.setText( " 关注 ");
                    view.setBackgroundResource(R.drawable.shape_search_attion);
                }else {
                    view.setText( "已关注");
                    view.setBackgroundResource(R.drawable.shape_search_unattion);
                    HnToastUtils.showBottomToast("关注成功！");
                }
            }
            @Override
            public void onError(int errCode, String msg) {
                HnToastUtils.showCenterToast(msg);
            }
        });
    }
}
