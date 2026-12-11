package com.yuyin.live.ui.community.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import androidx.annotation.Nullable;
import android.text.TextUtils;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.config.HnConstants;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.view.edit.HnSkinCenterTextView;
import com.hn.library.utils.HnLevelUtil;
import com.yuyin.live.R;
import com.reslibrarytwo.model.HnCommunityMyCommentModel;
import com.hn.library.utils.DataTimeUtils;
import com.hn.library.emoji.HnEmojiUtil;

import java.util.List;

/**
 *
 */

public class HnCommunityMyCommentAdapter extends BaseQuickAdapter<HnCommunityMyCommentModel.DBean.ItemsBean, BaseViewHolder> implements LoadMoreModule {

    public HnCommunityMyCommentAdapter(@Nullable List<HnCommunityMyCommentModel.DBean.ItemsBean> data) {
        super(R.layout.bbs_adapter_community_mycomment, data);
        addChildClickViewIds(R.id.mIvImag,R.id.mIvUserHead,R.id.mTvContent,R.id.mRlClick);
    }

    @Override
    protected void convert(BaseViewHolder helper, final HnCommunityMyCommentModel.DBean.ItemsBean item) {
        if (TextUtils.isEmpty(item.getShort_posts_id()) || "0".equals(item.getShort_posts_id())) {
            helper.setGone(R.id.mIvUserHead, true);
            helper.setGone(R.id.mTvUserName, true);
            helper.setGone(R.id.mTvUserTitle, true);
            helper.setGone(R.id.mTvUserTime, true);

            helper.setGone(R.id.mTvUserDelete, false);
            helper.setText(R.id.mTvUserDelete, R.string.now_no_community_delete);
        } else {
            helper.setGone(R.id.mIvUserHead, false);
            helper.setGone(R.id.mTvUserName, false);
            helper.setGone(R.id.mTvUserTitle, false);
            helper.setGone(R.id.mTvUserTime, false);

            helper.setGone(R.id.mTvUserDelete, true);

            FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvUserHead),item.getUser_avatar());
            helper.setText(R.id.mTvUserName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
            try {
                HnEmojiUtil.handlerEmojiText((TextView) helper.getView(R.id.mTvUserTitle), item.getShort_posts_word(), getContext(), false);
            } catch (Exception e) {
                helper.setText(R.id.mTvUserTitle, item.getShort_posts_word());
            }
            try {
                helper.setText(R.id.mTvUserTime, DataTimeUtils.timecha(item.getCreate_time()));
            } catch (Exception e) {
                helper.setText(R.id.mTvUserTime, "刚刚");
            }
        }

        HnLevelUtil.setRichLevel( helper.getView(R.id.mButLv),item.getUser_rich_level());
        HnSkinCenterTextView mTvSexAge = helper.getView(R.id.mTvSexAge);
        if (HnConstants.BOY.equals(item.getUser_gender())) {//男
            mTvSexAge.setLeftDrawable(R.drawable.icon_boy_single);
        } else {
            mTvSexAge.setLeftDrawable(R.drawable.icon_gril_single);
        }

        if ("Y".equals(item.getUser_is_member())) {
            helper.setVisible(R.id.mIvVip, true);
        } else {
            helper.setVisible(R.id.mIvVip, false);
        }
       FrescoExtKt.setControllerDefUrl( helper.getView(R.id.mIvImag),item.getComment_user_avatar());
        helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getComment_user_nickname(), null));

        try {
            helper.setText(R.id.mTvTime, DataTimeUtils.timecha(item.getComment_create_time()));
        } catch (Exception e) {
            helper.setText(R.id.mTvTime, "刚刚");
        }

        try {
            HnEmojiUtil.handlerEmojiText((TextView) helper.getView(R.id.mTvContent), item.getComment_content(), getContext(), false);
        } catch (Exception e) {
            helper.setText(R.id.mTvContent, item.getComment_content());
        }

    }

}
