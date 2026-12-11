package com.yuyin.live.ui.skill.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import androidx.annotation.Nullable;
import android.text.TextUtils;
import android.view.View;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.emoji.HnEmojiUtil;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.recycler.FlowLayoutManager;
import com.hn.library.utils.DataTimeUtils;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.reslibrarytwo.model.HnSkillCommentListModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnSkillUserCenterCommentAdapter extends BaseQuickAdapter<HnSkillCommentListModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    public HnSkillUserCenterCommentAdapter(@Nullable List<HnSkillCommentListModel.DBean.ListBean> data) {
        super(R.layout.adapter_skill_user_center_comment, data);
        addChildClickViewIds(R.id.mIvHead);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnSkillCommentListModel.DBean.ListBean item) {
        if ((getData().size() - 1) == getData().indexOf(item)) {
            helper.setVisible(R.id.mViewLine, false);
        } else {
            helper.setVisible(R.id.mViewLine, true);
        }
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvHead), item.getUser_avatar());
        helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
        //内容
        if (TextUtils.isEmpty(item.getTechnician_evaluate_content())) {
//            ((ExpandableTextView)helper.getView(R.id.mTvContent)).setText(HnUiUtils.getString( R.string.skill_defult_comment_content));
            helper.setText(R.id.mTvContent, R.string.skill_defult_comment_content);
        } else {
            try {
                HnEmojiUtil.handlerEmojiText(helper.getView(R.id.mTvContent), item.getTechnician_evaluate_content(), getContext(), false);
            } catch (Exception e) {
//            ((ExpandableTextView)helper.getView(R.id.mTvContent)).setText(item.getTechnician_evaluate_content());
                helper.setText(R.id.mTvContent, item.getTechnician_evaluate_content());
            }
        }
        //时间
        if (!TextUtils.isEmpty(item.getTechnician_evaluate_create_time())) {
            helper.setText(R.id.mTvTime, DataTimeUtils.timecha(item.getTechnician_evaluate_create_time()));
        } else {
            helper.setText(R.id.mTvTime, DataTimeUtils.timecha(System.currentTimeMillis() / 1000 + ""));
        }
        switch (item.getTechnician_evaluate_score()) {
            case "1":
            case "2":
                helper.setImageResource(R.id.mIvCommentLv, R.drawable.icon_skill_comm_discontent);
                helper.setText(R.id.mTvLv,"不满意");
                break;
            case "3":
                helper.setImageResource(R.id.mIvCommentLv, R.drawable.icon_skill_comm_general);
                helper.setText(R.id.mTvLv,"一般");
                break;
            case "4":
            default:
            case "5":
                helper.setImageResource(R.id.mIvCommentLv, R.drawable.icon_skill_comm_satisfaction);
                helper.setText(R.id.mTvLv,"满意");
                break;
        }
        HnMeaRecyclerView mTipRecycler = helper.getView(R.id.mTipRecycler);
        if (item.getTechnicianTip() == null || item.getTechnicianTip().size() < 1) {
            mTipRecycler.setVisibility(View.GONE);
        } else {
            mTipRecycler.setVisibility(View.VISIBLE);
            mTipRecycler.setLayoutManager(new FlowLayoutManager());
            mTipRecycler.setAdapter(new CommRecyclerAdapter() {
                @Override
                protected void onBindView(com.hn.library.base.adapter.BaseViewHolder holder, int position) {
                    holder.setTextViewText(R.id.mTvTab, item.getTechnicianTip().get(position));
                }

                @Override
                protected int getLayoutID(int position) {
                    return R.layout.adapter_comment_tip;
                }

                @Override
                public int getItemCount() {
                    return item.getTechnicianTip().size();
                }
            });
        }

    }
}
