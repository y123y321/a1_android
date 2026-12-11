package com.yuyin.live.ui.community.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.config.HnConstants;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.edit.HnSkinCenterTextView;
import com.hn.library.utils.HnLevelUtil;
import com.yuyin.live.R;
import com.yuyin.live.widget.SwipeMenuLayout;
import com.hn.library.control.HnUserControl;
import com.reslibrarytwo.model.HnCommunityCommentModle;
import com.hn.library.utils.DataTimeUtils;
import com.hn.library.emoji.HnEmojiUtil;

import java.util.List;

/**
 *
 */

public class HnCommunityCommentListAdapter extends BaseQuickAdapter<HnCommunityCommentModle.DBean.ItemsBean, BaseViewHolder> implements LoadMoreModule {
    public HnCommunityCommentListAdapter(@Nullable List<HnCommunityCommentModle.DBean.ItemsBean> data) {
        super(R.layout.bbs_adapter_community_commentlist, data);
        addChildClickViewIds(R.id.mTvZanNum,R.id.mIvImag,R.id.mTvDelete,R.id.mRlItem);
    }

    @Override
    protected void convert(BaseViewHolder helper, final HnCommunityCommentModle.DBean.ItemsBean item) {
       FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvImag),item.getUser_avatar());
        helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
        if (HnUserControl.getInstance().getUserInfo().getUser_id().equals(item.getUser_id())) {
            ((SwipeMenuLayout) helper.getView(R.id.mSwipeLayout)).setSwipeEnable(true);
        } else {
            ((SwipeMenuLayout) helper.getView(R.id.mSwipeLayout)).setSwipeEnable(false);
        }
        try {
            HnEmojiUtil.handlerEmojiText((TextView) helper.getView(R.id.mTvContent), item.getComment_content(), getContext(), false);
        } catch (Exception e) {
            helper.setText(R.id.mTvContent, item.getComment_content());
        }

        HnLevelUtil.setUserLevel( helper.getView(R.id.mIvCharmLv),item.getUser_charm_level(),
                helper.getView(R.id.mIvRichLv),item.getUser_rich_level(),
                helper.getView(R.id.mIvMedal),item.getUser_nobility_source());
        HnSkinCenterTextView mTvSexAge = helper.getView(R.id.mTvSexAge);
        if (HnConstants.BOY.equals(item.getUser_gender() )) {//男
            mTvSexAge.setLeftDrawable(R.drawable.icon_boy_single);
        } else {
            mTvSexAge.setLeftDrawable(R.drawable.icon_gril_single);
        }

        if ("Y".equals(item.getUser_is_member())) {
            helper.setVisible(R.id.mIvVip, true);
        } else {
            helper.setVisible(R.id.mIvVip, false);
        }


        helper.setText(R.id.mTvZanNum, HnUtils.setNoPoint(item.getComment_like_num() + ""));
        if (TextUtils.isEmpty(item.getComment_like_id()) || "0".equals(item.getComment_like_id())) {
            helper.getView(R.id.mTvZanNum).setSelected(false);
            helper.setTextColor(R.id.mTvZanNum, ContextCompat.getColor(getContext(), R.color.comm_text_color_black_s));
        } else {
            helper.getView(R.id.mTvZanNum).setSelected(true);
            helper.setTextColor(R.id.mTvZanNum, ContextCompat.getColor(getContext(), R.color.community_zan_select_color));
        }

        try {
            helper.setText(R.id.mTvAddressAndTime, DataTimeUtils.timecha(item.getCreate_time()));
        } catch (Exception e) {
            helper.setText(R.id.mTvAddressAndTime, "刚刚");
        }

        if (TextUtils.isEmpty(item.getShow_reply_user_id()) || "0".equals(item.getShow_reply_user_id())) {
            helper.setGone(R.id.mRlReply, true);
        } else {
            helper.setVisible(R.id.mRlReply, true);

            String mes = item.getShow_reply_user_nickname() + "：" + item.getShow_reply_content();
            try {
                SpannableStringBuilder builder = HnEmojiUtil.handlerEmojiText((TextView) helper.getView(R.id.mTvReply), "", mes, getContext());
                ForegroundColorSpan nickSpan = new ForegroundColorSpan(HnUiUtils.getResources().getColor(R.color.comm_text_color_black_s));
                ForegroundColorSpan contentSpan = new ForegroundColorSpan(HnUiUtils.getResources().getColor(R.color.white));
                builder.setSpan(nickSpan, 0, (item.getShow_reply_user_nickname() + "：").length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
                builder.setSpan(contentSpan, (item.getShow_reply_user_nickname() + "：").length(), mes.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);

                helper.setText(R.id.mTvReply, builder);

            } catch (Exception e) {
                helper.setText(R.id.mTvReply, mes);
            }


            helper.setText(R.id.mTvReplyNum, String.format(HnUiUtils.getString(R.string.bbs_comment_reply_num), item.getReply_num()));
        }


    }


}
