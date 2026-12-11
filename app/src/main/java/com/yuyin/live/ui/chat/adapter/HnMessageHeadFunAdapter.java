package com.yuyin.live.ui.chat.adapter;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.reslibrarytwo.bean.HnMessageHeadBean;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnMessageHeadFunAdapter extends BaseQuickAdapter<HnMessageHeadBean, BaseViewHolder> {
    public HnMessageHeadFunAdapter(@Nullable List<HnMessageHeadBean> data) {
        super(R.layout.adapter_message_head, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnMessageHeadBean item) {
        if (item.getNum() < 1) {
            helper.setText(R.id.mTvNum, "0");
            helper.setGone(R.id.mTvNum, true);
        } else if (item.getNum() > 99) {
            helper.setText(R.id.mTvNum, "•••");
            helper.setGone(R.id.mTvNum, false);
        } else {
            helper.setText(R.id.mTvNum, item.getNum() + "");
            helper.setGone(R.id.mTvNum, false);
        }
        //内容
        switch (item.getPosition()) {
            case HnMessageHeadBean.TYPE_NOTICE:
                helper.setText(R.id.mTvMsg, R.string.notice_message);
                helper.setImageResource(R.id.mIvIcon, R.drawable.icon_msg_notice);
                break;
//            case 1:
//                helper.setText(R.id.mTvMsg, R.string.system_message);
//                helper.setImageResource(R.id.mIvIcon, R.drawable.icon_msg_sys);
//                break;
            case HnMessageHeadBean.TYPE_INTERACTION:
                helper.setText(R.id.mTvMsg, R.string.interaction_message);
                helper.setImageResource(R.id.mIvIcon, R.drawable.icon_msg_interaction);
                break;
            case HnMessageHeadBean.TYPE_STRANGER:
                helper.setText(R.id.mTvMsg, "打招呼");
                helper.setImageResource(R.id.mIvIcon, R.drawable.icon_msg_msr);
                break;
//            case 3:
//                helper.setText(R.id.mTvMsg, R.string.order_message);
//                helper.setImageResource(R.id.mIvIcon, R.drawable.icon_message_order);
//                break;
        }
    }
}
