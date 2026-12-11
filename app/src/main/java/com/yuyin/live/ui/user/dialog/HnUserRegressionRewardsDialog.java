package com.yuyin.live.ui.user.dialog;

import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.TextView;

import com.hn.library.dialog.TxBaseDialogBuilder;
import com.hn.library.dialog.TxBaseDialogFragment;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.utils.HnDimenUtil;
import com.yuyin.live.R;

import butterknife.BindView;
import butterknife.OnClick;

public class HnUserRegressionRewardsDialog extends TxBaseDialogFragment {

    @BindView(R.id.mTvName)
    TextView mTvName;
    @BindView(R.id.mIvImg)
    FrescoImageView mIvImg;

    public static HnUserRegressionRewardsDialog newInstance(String name,
                                                            String icon,
                                                            String number) {
        HnUserRegressionRewardsDialog dialog = new HnUserRegressionRewardsDialog();
        Bundle bundle = new Bundle();
        bundle.putString("name", name);
        bundle.putString("icon", icon);
        bundle.putString("number", number);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public int getContentView() {
        return R.layout.dialog_user_regression_rewards;
    }

    @Override
    public TxBaseDialogBuilder getDialogBuilder() {
        return new TxBaseDialogBuilder()
                .setStyleId(R.style.PXCenterDialog)
                .setGravity(Gravity.CENTER)
                .setHeight(PARAMS_WrapContent)
                .setWidth(HnDimenUtil.dp2px(getActivity(),300))
                .setCanCancel(false)
                .setKeyIntercept(true)
                ;
    }

    @Override
    public void initView(View view) {
        String name = getArguments().getString("name");
        String icon = getArguments().getString("icon");
        String number = getArguments().getString("number");
        mTvName.setText(name + " *" + number);
        FrescoExtKt.setControllerDefUrl(mIvImg, icon, FrescoExtKt.Width_Size_Max);
    }


    @Override
    public void initData() {
    }


    @OnClick({R.id.mViewClick})
    public void onBindClick(View view) {
        switch (view.getId()) {
            case R.id.mViewClick:
                dismissDialog();
                break;
        }
    }
}
