package com.yuyin.live.ui.user.adapter;

import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.RelativeLayout;

import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.coorchice.library.SuperTextView;
import com.reslibrarytwo.model.HnSignDetailModel;
import com.yuyin.live.R;

import java.util.List;

import androidx.core.content.ContextCompat;

/**
 */

public class HnSignDayAdapter extends BaseMultiItemQuickAdapter<HnSignDetailModel.DBean.SigninConfigBean, BaseViewHolder> {
    private String todaySign = "N";
    private int totalSignNum = 0;

    public HnSignDayAdapter(List<HnSignDetailModel.DBean.SigninConfigBean> data) {
        super(data);
        addItemType(HnSignDetailModel.SIGN_DAYNOMAL, R.layout.adapter_sign_day_nomal);
        addItemType(HnSignDetailModel.SIGN_DAYEND, R.layout.adapter_sign_day_end);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnSignDetailModel.DBean.SigninConfigBean item) {
        SuperTextView mTvDay = helper.getView(R.id.mTvDay);
        int pos = getData().indexOf(item);
        switch (pos) {
            case 0:
                mTvDay.setText("第一天");
                break;
            case 1:
                mTvDay.setText("第二天");
                break;
            case 2:
                mTvDay.setText("第三天");
                break;
            case 3:
                mTvDay.setText("第四天");
                break;
            case 4:
                mTvDay.setText("第五天");
                break;
            case 5:
                mTvDay.setText("第六天");
                break;
            case 6:
                mTvDay.setText("第七天");
                break;
        }

//        if (pos < totalSignNum) {
//            mTvDay.setSolid(0xffB155FF);
//            mTvDay.setShaderStartColor(0xffB155FF);
//            mTvDay.setShaderEndColor(0xff8B55FF);
//        } else if(pos == totalSignNum&&"N".equals(todaySign)){
//            mTvDay.setSolid(0xffB155FF);
//            mTvDay.setShaderStartColor(0xffB155FF);
//            mTvDay.setShaderEndColor(0xff8B55FF);
//        }else {
//            mTvDay.setSolid(0x7fB155FF);
//            mTvDay.setShaderStartColor(0x7fB155FF);
//            mTvDay.setShaderEndColor(0x7f8B55FF);
//        }

        RelativeLayout superTextView = helper.getView(R.id.ll);
        if (pos < totalSignNum) {
            superTextView.setBackground(getContext().getResources().getDrawable(R.drawable.shape_main_sign_bg));
        } else {
            superTextView.setBackground(getContext().getResources().getDrawable(R.drawable.shape_main_sign_bg_unselect));
        }

        switch (helper.getItemViewType()) {
            case HnSignDetailModel.SIGN_DAYNOMAL:
                helper.setText(R.id.mTvCoin, "+" + item.getUser_signin_score());
                if (pos < totalSignNum) {
                    helper.setGone(R.id.mIvSignAfter, false);
                } else {
//                    if (pos == totalSignNum && "N".equals(todaySign)) {
//                        helper.setGone(R.id.mIvCoin, false);
//                        RotateAnimation anim = new RotateAnimation(0f, 360f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.5f);
//                        anim.setFillAfter(true); // 设置保持动画最后的状态
//                        anim.setDuration(2000); // 设置动画时间
//                        anim.setRepeatCount(-1);
//                        anim.setInterpolator(new LinearInterpolator()); // 设置插入器
//                        helper.getView(R.id.mIvCoin).startAnimation(anim);
//                    } else {
//                        helper.setGone(R.id.mIvCoin, true);
//                    }
                    helper.setGone(R.id.mIvSignAfter, true);
                }
                break;
            case HnSignDetailModel.SIGN_DAYEND:
                if ("Y".equals(todaySign) && totalSignNum == 7) {
                    helper.setImageResource(R.id.mIvBox, R.drawable.icon_sign_day_end_open);
                } else {
                    helper.setImageResource(R.id.mIvBox, R.drawable.icon_sign_day_end);

                }
                break;

        }
    }

    public void setTodaySign(String todaySign, int totalSignNum) {
        this.todaySign = todaySign;
        this.totalSignNum = totalSignNum;
    }

}
