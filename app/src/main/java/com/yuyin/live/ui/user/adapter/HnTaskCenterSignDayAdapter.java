package com.yuyin.live.ui.user.adapter;

import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.coorchice.library.SuperTextView;
import com.reslibrarytwo.model.HnSignDetailModel;
import com.yuyin.live.R;

import java.util.List;

/**
 * 任务中心签到
 */

public class HnTaskCenterSignDayAdapter extends BaseMultiItemQuickAdapter<HnSignDetailModel.DBean.SigninConfigBean, BaseViewHolder> {
    private String todaySign = "N";
    private int totalSignNum = 0;

    public HnTaskCenterSignDayAdapter(List<HnSignDetailModel.DBean.SigninConfigBean> data) {
        super(data);
        addItemType(HnSignDetailModel.SIGN_DAYNOMAL, R.layout.adapter_task_center_sign_nomal);
        addItemType(HnSignDetailModel.SIGN_DAYEND, R.layout.adapter_task_center_sign_day_end);
        addChildClickViewIds(R.id.mSignLayout);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnSignDetailModel.DBean.SigninConfigBean item) {
        TextView mTvDay = helper.getView(R.id.mTvDay);
        TextView mTvCoin = helper.getView(R.id.mTvCoin);
        LinearLayout mSignLayout = helper.getView(R.id.mSignLayout);
        int pos = getData().indexOf(item);
        switch (pos) {
            case 0:
                mTvDay.setText("1天");
                break;
            case 1:
                mTvDay.setText("2天");
                break;
            case 2:
                mTvDay.setText("3天");
                break;
            case 3:
                mTvDay.setText("4天");
                break;
            case 4:
                mTvDay.setText("5天");
                break;
            case 5:
                mTvDay.setText("6天");
                break;
            case 6:
                mTvDay.setText("7天");
                break;
        }

        if (pos < totalSignNum) {
            //已经签到
            mSignLayout.setSelected(true);
            mTvCoin.setTextColor(ContextCompat.getColor(getContext(), R.color.white));
            mTvDay.setTextColor(ContextCompat.getColor(getContext(), R.color.comm_text_color_yellow_h));
        } else if (pos == totalSignNum && "N".equals(todaySign)) {
            //当日签到
            mSignLayout.setSelected(true);
            mTvCoin.setTextColor(ContextCompat.getColor(getContext(), R.color.white));
            mTvDay.setTextColor(ContextCompat.getColor(getContext(), R.color.comm_text_color_yellow_h));
        } else {
            //未能签到
            mSignLayout.setSelected(false);
            mTvCoin.setTextColor(ContextCompat.getColor(getContext(), R.color.comm_text_color_black_s));
            mTvDay.setTextColor(ContextCompat.getColor(getContext(), R.color.comm_text_color_black_hs));
        }

        switch (helper.getItemViewType()) {
            case HnSignDetailModel.SIGN_DAYNOMAL:
                helper.setText(R.id.mTvCoin, "+" + item.getUser_signin_score());
                if (pos < totalSignNum) {
                    helper.setGone(R.id.mIvSignSuccess, false);
                    helper.setGone(R.id.mTvDay, true);
                } else {
                    if (pos == totalSignNum && "N".equals(todaySign)) {
                        helper.setText(R.id.mTvDay, "今天");
                    }
                    helper.setGone(R.id.mIvSignSuccess, true);
                    helper.setGone(R.id.mTvDay, false);
                    helper.setImageResource(R.id.mIvCoin, R.drawable.icon_task_center_integral);
                }
                break;
            case HnSignDetailModel.SIGN_DAYEND:
                helper.setText(R.id.mTvCoin, "+" + item.getUser_signin_score());
                if ("Y".equals(todaySign) && totalSignNum == 7) {
                    helper.setImageResource(R.id.mIvBox, R.drawable.icon_sign_day_end_open);
                } else {
                    helper.setImageResource(R.id.mIvBox, R.drawable.icon_sign_day_end);
                }
                if (pos < totalSignNum) {
                    helper.setGone(R.id.mIvSignSuccess, false);
                    helper.setGone(R.id.mTvDay, true);
                } else {
                    if (pos == totalSignNum && "N".equals(todaySign)) {
                        helper.setText(R.id.mTvDay, "今天");
                    }
                    helper.setGone(R.id.mIvSignSuccess, true);
                    helper.setGone(R.id.mTvDay, false);
                }
                break;

        }
    }

    public void setTodaySign(String todaySign, int totalSignNum) {
        this.todaySign = todaySign;
        this.totalSignNum = totalSignNum;
    }

}
