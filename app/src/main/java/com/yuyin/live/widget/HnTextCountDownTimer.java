package com.yuyin.live.widget;

import android.os.CountDownTimer;
import android.view.View;
import android.widget.TextView;

import com.hn.library.utils.HnDateUtils;

/**
 * 类描述：倒计时类
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnTextCountDownTimer extends CountDownTimer {
    private TextView mTvTime;

    /**
     * @param millisInFuture    剩余时间  毫秒
     * @param countDownInterval 间隔时间  毫秒
     * @param mTvTime           控件
     */
    public HnTextCountDownTimer(long millisInFuture, long countDownInterval, TextView mTvTime) {
        super(millisInFuture, countDownInterval);
        this.mTvTime = mTvTime;
    }

    @Override
    public void onFinish() {
        if (mTvTime != null)
            mTvTime.setText("00");
        if (onTimeCountFinishListener != null){
            onTimeCountFinishListener.onFinish();
        }
    }

    @Override
    public void onTick(long millisUntilFinished) {
        if (millisUntilFinished < (60 * 1000)) {
            if (mTvTime != null) {
                mTvTime.setText("<1分钟");
                mTvTime.setVisibility(View.GONE);
            }
        } else {
            String day = HnDateUtils.getMinute(millisUntilFinished / 1000);
            if (mTvTime != null) {
                mTvTime.setText("" + day);
                mTvTime.setVisibility(View.VISIBLE);
            }
        }
    }

    private OnTimeCountFinishListener onTimeCountFinishListener;

    public void setOnTimeCountFinishListener(OnTimeCountFinishListener onTimeCountFinishListener) {
        this.onTimeCountFinishListener = onTimeCountFinishListener;
    }

    public interface OnTimeCountFinishListener{
        void onFinish();
    }

}
