package com.yuyin.live.ui.user.adapter;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.coorchice.library.SuperTextView;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnUiUtils;
import com.reslibrarytwo.model.HnTaskDetailModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnTaskAdapter extends BaseQuickAdapter<HnTaskDetailModel.DBean.TaskListBean, BaseViewHolder> {
    public HnTaskAdapter(@Nullable List<HnTaskDetailModel.DBean.TaskListBean> data) {
        super(R.layout.adapter_task, data);
        addChildClickViewIds(R.id.mTvClick);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnTaskDetailModel.DBean.TaskListBean item) {
        helper.setText(R.id.mTvTaskName, item.getTask_name());
        helper.setText(R.id.mTvIntegral, "+" + item.getTask_reward_score()+"积分");
        SuperTextView mTvClick = helper.getView(R.id.mTvClick);
        //'Y(已领取)', 'N(未完成)', 'C(待领取)'
        if ("Y".equals(item.getReward_flg())) {
            mTvClick.setText(R.string.task_finish);
            mTvClick.setTextColor(ContextCompat.getColor(getContext(), R.color.comm_text_color_white));
            mTvClick.setStrokeColor(ContextCompat.getColor(getContext(), R.color.main_color_theme_tra_50));
            mTvClick.setSolid(ContextCompat.getColor(getContext(), R.color.main_color_theme_tra_50));
            mTvClick.setStrokeWidth(HnDimenUtil.dp2px(HnUiUtils.getContext(), 1));
        } else if ("N".equals(item.getReward_flg())) {
            mTvClick.setText(R.string.task_to_finish);
            mTvClick.setTextColor(0xFF8B55FF);
            mTvClick.setStrokeColor(0xFF8B55FF);
            mTvClick.setSolid(0xFFf4f5fa);
            mTvClick.setStrokeWidth(HnDimenUtil.dp2px(HnUiUtils.getContext(), 1));
        } else {
            mTvClick.setText(R.string.get);
            mTvClick.setTextColor(ContextCompat.getColor(getContext(), R.color.comm_text_color_white));
            mTvClick.setSolid(ContextCompat.getColor(getContext(), R.color.main_color_theme));
            mTvClick.setStrokeWidth(0);
        }

        switch (item.getTask_flg()) {
            case HnTaskDetailModel.Task_Once_Set_Voice:
                helper.setImageResource(R.id.mIvTaskType, R.drawable.icon_task_once_set_voice);
                break;
            case HnTaskDetailModel.Task_Once_Set_Image:
                helper.setImageResource(R.id.mIvTaskType, R.drawable.icon_task_once_set_image);
                break;
            case HnTaskDetailModel.Task_Once_Bind_Phone:
                helper.setImageResource(R.id.mIvTaskType, R.drawable.icon_task_once_bind_phone);
                break;
            case HnTaskDetailModel.Task_Once_Collect_Room:
                helper.setImageResource(R.id.mIvTaskType, R.drawable.icon_task_once_collect_room);
                break;
            case HnTaskDetailModel.Task_Once_Certification:
                helper.setImageResource(R.id.mIvTaskType, R.drawable.icon_task_once_certification);
                break;
            case HnTaskDetailModel.Task_Once_Has_Pass_Posts:
                helper.setImageResource(R.id.mIvTaskType, R.drawable.icon_task_once_has_pass_posts);
                break;
            case HnTaskDetailModel.Task_Once_Finish_Once_Task:
            case HnTaskDetailModel.Task_Daily_Finish_Daily_Task:
                helper.setImageResource(R.id.mIvTaskType, R.drawable.icon_task_once_finish_once_task);
                break;
            case HnTaskDetailModel.Task_Daily_Chat_User_Number:
                helper.setImageResource(R.id.mIvTaskType, R.drawable.icon_task_daily_chat_user_number);
                break;
            case HnTaskDetailModel.Task_Daily_Get_Score_Gift:
            case HnTaskDetailModel.Task_Daily_Room_Buy_Gift:
                helper.setImageResource(R.id.mIvTaskType, R.drawable.icon_task_daily_room_buy_gift);
                break;
            case HnTaskDetailModel.Task_Daily_Online_Minute:
                helper.setImageResource(R.id.mIvTaskType, R.drawable.icon_task_daily_online_minute);
                break;
            case HnTaskDetailModel.Task_Daily_Recharge_Times:
            case HnTaskDetailModel.Task_Daily_Recharge_1000_Coin:
            case HnTaskDetailModel.Task_Daily_Recharge_10000_Coin:
            case HnTaskDetailModel.Task_Daily_Recharge_100000_Coin:
                helper.setImageResource(R.id.mIvTaskType, R.drawable.icon_task_daily_recharge_times);
                break;
            case HnTaskDetailModel.Task_Daily_Room_Send_Chat:
                helper.setImageResource(R.id.mIvTaskType, R.drawable.icon_task_daily_room_send_chat);
                break;
            case HnTaskDetailModel.Task_Daily_Pay_Order:
                helper.setImageResource(R.id.mIvTaskType, R.drawable.icon_recharge);
                break;
        }
    }
}
