package com.yuyin.live.ui.login.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;


import com.hn.library.base.BaseActivity;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.okgocallback.JsonCallback;
import com.reslibrarytwo.model.HnUserInfoEditModel;
import com.yuyin.live.R;
import com.hn.library.control.HnUserControl;
import com.lzy.okgo.OkGo;

import butterknife.BindView;
import butterknife.OnClick;

/**
 */

public class HnSelectSexActivity extends BaseActivity {
    @BindView(R.id.mIvMan)
    TextView mIvMan;
    @BindView(R.id.mIvWoMan)
    TextView mIvWoMan;
    @BindView(R.id.mIvStart)
    ImageView mIvStart;
    @BindView(R.id.mLlCenter)
    LinearLayout mLlCenter;

    private int mSex = 0;

    public static void luncher(Activity activity, boolean isLogin) {
        activity.startActivity(new Intent(activity, HnSelectSexActivity.class).putExtra("isLogin", isLogin));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_select_sex;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowTitleBar(true);
        setToolLineVisibility(false);
        if (getIntent().getBooleanExtra("isLogin", true)) {
            setShowBack(true);
        } else {
            setShowBack(false);
        }

        mSex = HnUserControl.getInstance().getUserSex();
        if (1 == mSex) {
            mSex = 1;
            mIvMan.setSelected(true);
            mIvWoMan.setSelected(false);
        } else if (2 == mSex) {
            mSex = 2;
            mIvWoMan.setSelected(true);
            mIvMan.setSelected(false);
        } else {
            mSex = 0;
            mIvWoMan.setSelected(false);
            mIvMan.setSelected(false);
        }
    }

    @Override
    public void getInitData() {

    }


    @OnClick({R.id.mIvMan, R.id.mIvWoMan, R.id.mIvStart})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mIvMan:
                mSex = 1;
                mIvMan.setSelected(true);
                mIvWoMan.setSelected(false);

                break;
            case R.id.mIvWoMan:
                mSex = 2;
                mIvWoMan.setSelected(true);
                mIvMan.setSelected(false);
                break;
            case R.id.mIvStart:
                if (0 == mSex) {
                  HnToastUtils.showCenterToast(  "请选择性别");
                    return;
                }
                mIvStart.setEnabled(false);
                selectSex(mSex);
                break;
        }
    }

    /*
      * 选择性别
     */
    private void selectSex(final int sex) {
        HnHashMap param = new HnHashMap();
        param.put("user_gender", 1 == sex ? "male" : "female");
        showDoing("请稍等...", null);

        OkGo.<HnUserInfoEditModel>post(NetConstant.setHttpUrl(HnUrl.SAVE_USER_INFO))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserInfoEditModel>() {
                    @Override
                    public void onRequestSuccess(HnUserInfoEditModel model, String response) {
                        if (isFinishing()) return;
                        if (mIvStart != null) mIvStart.setEnabled(true);
                        done();
                        HnUserControl.getInstance().getUserInfo().setUser_gender(model.getD().getUser_gender());
                        HnUserControl.getInstance().getUserInfo().setUser_avatar(model.getD().getUser_avatar());
                        openActivity(HnFirstEditMessageActivity.class);
                        finish();
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        if (mIvStart != null) mIvStart.setEnabled(true);
                        done();
                        if (HnServiceErrorUtil.isAccessTokenInvalid(errCode)) {
                            setTipDialog(msg, HnTipDialog.Builder.ICON_TYPE_FAIL, () -> {
                                if (isFinishing()) return;
                                finish();
                            });
                        } else {
                            HnToastUtils.showCenterToast(  msg);
                        }


                    }
                });
    }

}
