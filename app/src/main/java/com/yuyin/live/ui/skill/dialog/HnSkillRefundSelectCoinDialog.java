package com.yuyin.live.ui.skill.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.progressbar.seek.BubbleSeekBar;
import com.hn.library.utils.HnToastUtils;
import com.yuyin.live.R;


/**
 * Copyright (C) 2016,  All rights reserved.
 * 类描述：分享
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnSkillRefundSelectCoinDialog extends AppCompatDialogFragment {


    private Activity mActivity;
    private static HnSkillRefundSelectCoinDialog dialog;
    private BubbleSeekBar mSeekBar;
    private int mMaxCoin = 0;

    public static HnSkillRefundSelectCoinDialog newInstance(int coin) {
        dialog = new HnSkillRefundSelectCoinDialog();
        Bundle bundle = new Bundle();
        bundle.putInt("coin", coin);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        mMaxCoin = getArguments().getInt("coin", 0);
        View view = View.inflate(mActivity, R.layout.dialog_skill_refund_select_coin, null);
        TextView mTvRight = view.findViewById(R.id.mTvRight);
        TextView mTvLeft = view.findViewById(R.id.mTvLeft);
        mTvRight.setText(mMaxCoin + HnAppConfigUtil.getDiamondName());
        mTvLeft.setText("0" + HnAppConfigUtil.getDiamondName());
        mSeekBar = view.findViewById(R.id.mSeekBar);
        mSeekBar.getConfigBuilder()
                .min(0)
                .max(mMaxCoin)
                .progress(0)
                .build();
        view.findViewById(R.id.mTvSure).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mSeekBar.getProgress() == mSeekBar.getMax()) {
                    HnToastUtils.showToastShort("部分退款金额应小于最大退款金额");
                    return;
                }
                if (listener != null) {
                    listener.sureClick(mSeekBar.getProgress());
                    dismiss();
                }

            }
        });
        Dialog dialog = new Dialog(mActivity, R.style.PXDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
//        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.8);
        window.setAttributes(params);
        return dialog;
    }


    public HnSkillRefundSelectCoinDialog setOnSureDialogListener(OnSureDialogListener listener) {
        this.listener = listener;
        return dialog;
    }

    private OnSureDialogListener listener;


    public interface OnSureDialogListener {
        void sureClick(int coin);
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "refundCoin");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }

}
