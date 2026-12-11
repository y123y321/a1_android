package com.yuyin.live.ui.wall.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import androidx.annotation.Nullable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnUserControl;
import com.hn.library.emoji.HnEmojiUtil;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.DataTimeUtils;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.utils.HnLevelUtil;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.edit.HnSkinCenterTextView;
import com.reslibrarytwo.model.HnConfessionWallCommentModel;
import com.yuyin.live.R;
import com.yuyin.live.widget.SwipeMenuLayout;

import java.util.List;

public class HnConfessionWallCommReplyAdapter extends BaseQuickAdapter<HnConfessionWallCommentModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    public HnConfessionWallCommReplyAdapter( @Nullable List<HnConfessionWallCommentModel.DBean.ListBean> data) {
        super(R.layout.bbs_adapter_community_comment_head, data);
        addChildClickViewIds(R.id.mIvImag,R.id.mTvDelete,R.id.mRlClick);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnConfessionWallCommentModel.DBean.ListBean item) {
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvImag),item.getUser_avatar());
        helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
        if (HnUserControl.getInstance().getUserInfo().getUser_id().equals(item.getUser_id())) {
            ((SwipeMenuLayout) helper.getView(R.id.mSwipeLayout)).setSwipeEnable(true);
        } else {
            ((SwipeMenuLayout) helper.getView(R.id.mSwipeLayout)).setSwipeEnable(false);
        }
        if (TextUtils.isEmpty(item.getAt_user_id()) || "0".equals(item.getAt_user_id())) {
            try {
                HnEmojiUtil.handlerEmojiText((TextView) helper.getView(R.id.mTvContent), item.getLove_wal_reply_content(), getContext(), false);
            } catch (Exception e) {
                helper.setText(R.id.mTvContent, item.getLove_wal_reply_content());
            }
        } else {
            try {
                SpannableStringBuilder builder = HnEmojiUtil.handlerEmojiText((TextView) helper.getView(R.id.mTvReply), "", "@" + item.getAt_user_nickname() + "  " + item.getLove_wal_reply_content(), getContext());
                builder.setSpan( new ForegroundColorSpan(HnUiUtils.getResources().getColor(R.color.comm_text_color_main)), 0, ("@" + item.getAt_user_nickname()).length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
                helper.setText(R.id.mTvContent, HnColorfulNicknameUtil.applyNickname(
                        builder, 1, 1 + item.getAt_user_nickname().length(), null));
            } catch (Exception e) {
                helper.setText(R.id.mTvContent, HnColorfulNicknameUtil.buildNicknameInText(
                        "@" + item.getAt_user_nickname() + "：" + item.getLove_wal_reply_content(),
                        item.getAt_user_nickname(), null));
            }
        }
        HnLevelUtil.setUserLevel(helper.getView(R.id.mIvCharmLv),item.getUser_charm_level(),
                helper.getView(R.id.mIvRichLv),item.getUser_rich_level(),
                helper.getView(R.id.mIvMedal),item.getUser_nobility_source()
        );
        HnSkinCenterTextView mTvSexAge = helper.getView(R.id.mTvSexAge);
        if (HnConstants.BOY.equals(item.getUser_gender() )) {//男
            mTvSexAge.setLeftDrawable(R.drawable.icon_boy_single);
        } else {
            mTvSexAge.setLeftDrawable(R.drawable.icon_gril_single);
        }


        try {
            helper.setText(R.id.mTvAddressAndTime, DataTimeUtils.timecha(item.getLove_wall_reply_create_time()));
        } catch (Exception e) {
            helper.setText(R.id.mTvAddressAndTime, "刚刚");
        }

    }
}
