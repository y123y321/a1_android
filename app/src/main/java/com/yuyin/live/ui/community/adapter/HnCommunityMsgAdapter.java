package com.yuyin.live.ui.community.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.net.Uri;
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
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.utils.HnLevelUtil;
import com.hn.library.view.edit.HnSkinTextView;
import com.yuyin.live.R;
import com.reslibrarytwo.model.HnCommunityMessageModel;
import com.hn.library.utils.DataTimeUtils;
import com.hn.library.emoji.HnEmojiUtil;

import java.util.List;

/**
 *
 */

public class HnCommunityMsgAdapter extends BaseQuickAdapter<HnCommunityMessageModel.DBean.ItemsBean, BaseViewHolder> implements LoadMoreModule {

    public HnCommunityMsgAdapter(@Nullable List<HnCommunityMessageModel.DBean.ItemsBean> data) {
        super(R.layout.bbs_adapter_community_msg, data);
        addChildClickViewIds(R.id.mIvImag,R.id.mIvUserHead,R.id.mLlContent,R.id.mTvReply,R.id.mRlClick);
    }

    @Override
    protected void convert(BaseViewHolder helper, final HnCommunityMessageModel.DBean.ItemsBean item) {
        if (TextUtils.isEmpty(item.getShort_posts_id()) || "0".equals(item.getShort_posts_id())) {
            helper.setGone(R.id.mIvUserHead, true);
            helper.setGone(R.id.mTvUserName, true);
            helper.setGone(R.id.mTvUserTitle, true);
            helper.setGone(R.id.mTvUserTime, true);

            helper.setGone(R.id.mTvUserDelete, false);
            helper.setText(R.id.mTvUserDelete, R.string.now_no_community_delete);
        } else if ("reply".equals(item.getMessage_type()) || "reply_delete".equals(item.getMessage_type())) {
            helper.setGone(R.id.mIvUserHead, true);
            helper.setGone(R.id.mTvUserName, true);
            helper.setGone(R.id.mTvUserTitle, false);

            helper.setGone(R.id.mTvUserTime, false);
            helper.setGone(R.id.mTvUserDelete, true);
            try {
                helper.setText(R.id.mTvUserTime, DataTimeUtils.timecha(item.getMessage_target_extra().getExtra_time()));
            } catch (Exception e) {
                helper.setText(R.id.mTvUserTime, "刚刚");
            }

            try {
                HnEmojiUtil.handlerEmojiText((TextView) helper.getView(R.id.mTvUserTitle), "\"" + item.getMessage_target_extra().getExtra_content() + "\"", getContext(), false);
            } catch (Exception e) {
                helper.setText(R.id.mTvUserTitle, "\"" + item.getMessage_target_extra().getExtra_content() + "\"");
            }

        } else if ("love_wall_reply".equals(item.getMessage_type())
                || "love_wall_comment".equals(item.getMessage_type())
                || "love_wall_like".equals(item.getMessage_type())) {
            //love_wall_reply(表白墙评论回复)', 'love_wall_comment(表白墙评论)', 'love_wall_like(表白墙点赞)'
            helper.setGone(R.id.mIvUserHead, true);
            helper.setGone(R.id.mTvUserName, true);
            helper.setGone(R.id.mTvUserTitle, false);

            helper.setGone(R.id.mTvUserTime, false);
            helper.setGone(R.id.mTvUserDelete, true);
            try {
                helper.setText(R.id.mTvUserTime, DataTimeUtils.timecha(item.getMessage_target_extra().getExtra_time()));
            } catch (Exception e) {
                helper.setText(R.id.mTvUserTime, "刚刚");
            }
            try {
                SpannableStringBuilder builder = HnEmojiUtil.handlerEmojiText((TextView) helper.getView(R.id.mTvUserTitle), "", "表白墙：" + item.getMessage_target_extra().getExtra_content(), getContext());
                builder.setSpan( new ForegroundColorSpan(HnUiUtils.getResources().getColor(R.color.comm_text_color_black)), "表白墙：".length(), ("表白墙：" + item.getMessage_target_extra().getExtra_content()).length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
                helper.setText(R.id.mTvUserTitle, builder);
            } catch (Exception e) {
                helper.setText(R.id.mTvUserTitle, "表白墙：" + item.getMessage_target_extra().getExtra_content());
            }

           /* try {
                HnEmojiUtil.handlerEmojiText((TextView) helper.getView(R.id.mTvUserTitle), "\"" + item.getMessage_target_extra().getExtra_content() + "\"", getContext(), false);
            } catch (Exception e) {
                helper.setText(R.id.mTvUserTitle, "\"" + item.getMessage_target_extra().getExtra_content() + "\"");
            }*/


        } else {
            helper.setGone(R.id.mIvUserHead, false);
            helper.setGone(R.id.mTvUserName, false);
            helper.setGone(R.id.mTvUserTitle, false);
            helper.setGone(R.id.mTvUserTime, false);

            helper.setGone(R.id.mTvUserDelete, true);

            FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvUserHead), item.getMessage_target_extra().getUser_avatar());
            helper.setText(R.id.mTvUserName, HnColorfulNicknameUtil.buildNickname(item.getMessage_target_extra().getUser_nickname(), item.getMessage_target_extra().getUser_colorful_nickname()));
            try {
                HnEmojiUtil.handlerEmojiText((TextView) helper.getView(R.id.mTvUserTitle), item.getMessage_target_extra().getExtra_content(), getContext(), false);
            } catch (Exception e) {
                helper.setText(R.id.mTvUserTitle, item.getMessage_target_extra().getExtra_content());
            }
            try {
                helper.setText(R.id.mTvUserTime, DataTimeUtils.timecha(item.getMessage_target_extra().getExtra_time()));
            } catch (Exception e) {
                helper.setText(R.id.mTvUserTime, "刚刚");
            }
        }

        if ("gift".equals(item.getMessage_type())) {
            helper.setGone(R.id.mTvLookDetail, false);
        } else {
            helper.setGone(R.id.mTvLookDetail, true);
        }
        HnSkinTextView mTvName=helper.getView(R.id.mTvName);
        mTvName.setText(HnColorfulNicknameUtil.buildNickname(item.getSend_user_nickname(), null));
        helper.setVisible(R.id.mTvSexAge,false);
        if ("posts_delete".equals(item.getMessage_type()) || "reply_delete".equals(item.getMessage_type())) {
            helper.setVisible(R.id.mTvSexAge,true);
            mTvName.setRightDrawable(0);
        } else if (HnConstants.BOY.equals(item.getSend_user_gender())) {//男
            mTvName.setRightDrawable(R.drawable.icon_boy_single);
        } else {
            mTvName.setRightDrawable(R.drawable.icon_gril_single);
        }
        HnLevelUtil.setUserLevel(helper.getView(R.id.mIvCharmLv), item.getSend_charm_level(),
                helper.getView(R.id.mIvRichLv), item.getSend_rich_level());

        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvImag), item.getSend_user_avatar());


        try {
            helper.setText(R.id.mTvTime, DataTimeUtils.timecha(item.getCreate_time()));
        } catch (Exception e) {
            helper.setText(R.id.mTvTime, "刚刚");
        }

        if ("reply".equals(item.getMessage_type()) || "comment".equals(item.getMessage_type())) {
            helper.setVisible(R.id.mTvReply, true);
        } else {
            helper.setVisible(R.id.mTvReply, false);
        }
        //允许值: 'gift(送礼)', 'reply(评论回复)', 'comment(评论)', 'posts_delete(动态删除)', 'reply_delete(评论删除)',
        // 'love_wall_reply(表白墙评论回复)', 'love_wall_comment(表白墙评论)', 'love_wall_like(表白墙点赞)'
        if ("love_wall_reply".equals(item.getMessage_type())) {
            try {
                HnEmojiUtil.handlerEmojiText((TextView) helper.getView(R.id.mTvContent), item.getMessage_content(), getContext(), false);
            } catch (Exception e) {
                helper.setText(R.id.mTvContent, item.getMessage_content());
            }
        } else if ("love_wall_comment".equals(item.getMessage_type())) {
            try {
                HnEmojiUtil.handlerEmojiText((TextView) helper.getView(R.id.mTvContent), item.getMessage_content(), getContext(), false);
            } catch (Exception e) {
                helper.setText(R.id.mTvContent, item.getMessage_content());
            }
        } else if ("love_wall_like".equals(item.getMessage_type())) {
            helper.setText(R.id.mTvContent,"给你们点赞");
        } else if ("posts_delete".equals(item.getMessage_type())) {
            ((FrescoImageView) helper.getView(R.id.mIvImag)).setImageURI(Uri.parse("res://" + getContext().getPackageName() + "/" + R.drawable.bbs_icon_community_sysmsg));
            helper.setText(R.id.mTvName, "系统通知");


            try {
                HnEmojiUtil.handlerEmojiText((TextView) helper.getView(R.id.mTvContent), item.getMessage_content(), getContext(), false);
            } catch (Exception e) {
                helper.setText(R.id.mTvContent, item.getMessage_content());
            }
        } else if ("reply_delete".equals(item.getMessage_type())) {
            ((FrescoImageView) helper.getView(R.id.mIvImag)).setImageURI(Uri.parse("res://" + getContext().getPackageName() + "/" + R.drawable.bbs_icon_community_sysmsg));
            helper.setText(R.id.mTvName, "系统通知");


            try {
                HnEmojiUtil.handlerEmojiText((TextView) helper.getView(R.id.mTvContent), item.getMessage_content(), getContext(), false);
            } catch (Exception e) {
                helper.setText(R.id.mTvContent, item.getMessage_content());
            }
        } else if ("reply".equals(item.getMessage_type())) {

            try {
                HnEmojiUtil.handlerEmojiText((TextView) helper.getView(R.id.mTvContent), "回复了你：" + item.getMessage_content(), getContext(), false);
            } catch (Exception e) {
                helper.setText(R.id.mTvContent, "回复了你：" + item.getMessage_content());
            }
        } else if ("gift".equals(item.getMessage_type())) {
            helper.setText(R.id.mTvContent, "给你打赏了一个" + item.getMessage_target_extra().getGift_name());
        } else {
            try {
                HnEmojiUtil.handlerEmojiText((TextView) helper.getView(R.id.mTvContent), item.getMessage_content(), getContext(), false);
            } catch (Exception e) {
                helper.setText(R.id.mTvContent, item.getMessage_content());
            }
        }


    }

}
