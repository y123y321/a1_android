package com.yuyin.live.ui.teenagers.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.manager.HnAppManager;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.view.edit.PwdEditText;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.BaseResponseModel;
import com.yuyin.live.R;

import butterknife.BindView;

/**
 */

public class HnTeenagersPwdActivity extends BaseActivity {


    @BindView(R.id.mPwdEt)
    PwdEditText mPwdEt;
    @BindView(R.id.mTvHint)
    TextView mTvHint;
    @BindView(R.id.mTvHintTitle)
    TextView mTvHintTitle;
    @BindView(R.id.mTvWeixin)
    TextView mTvWeixin;

    private boolean mIsOpenModel = true, mIsSecondSure = false;
    private String mPwd, mSecondPwd;

    public static void luncher(Activity activity, boolean open) {
        activity.startActivity(new Intent(activity, HnTeenagersPwdActivity.class).putExtra("open", open));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_teenagers_pwd;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle(R.string.teenager_model);
        setShowBack();
        mBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finishHint();
            }
        });
        mIsOpenModel = getIntent().getBooleanExtra("open", true);
        if (mIsOpenModel) {
            mTvHintTitle.setText("设置独立密码");
            mTvHint.setText("设置密码将用于关闭青少年模式的验证");
            mTvWeixin.setVisibility(View.GONE);
        } else {
            mTvHintTitle.setText("输入密码");
            mTvHint.setText("输入密码正确后，将关闭青少年模式");
            mTvWeixin.setVisibility(View.VISIBLE);
            mTvWeixin.setText("忘记密码？联系" + HnAppConfigUtil.getAppName() + "小秘书 (微信号 " + HnAppConfigUtil.getmConfihBean().getService_wechat()+")");
        }

        mPwdEt.setOnTextChangeListener(new PwdEditText.OnTextChangeListener() {
            @Override
            public void onTextChange(String pwd) {
                if (pwd.length() == mPwdEt.getTextLength()) {
                    //输入监听
                    if (mIsOpenModel) {
                        if (!mIsSecondSure) {
                            mIsSecondSure = true;
                            mPwdEt.clearText();
                            mTvHintTitle.setText("确认密码");
                            mPwd = pwd;
                        } else {
                            mSecondPwd = pwd;
                            if (mSecondPwd.equals(mPwd)) {
                                updateModelOpen("Y", mSecondPwd);
                            } else {
                                mPwdEt.clearText();
                                HnToastUtils.showToastShort("与设置密码不一致，请重新输入");
                            }
                        }
                    } else {
                        mPwd = pwd;
                        updateModelOpen("N", mPwd);
                    }
                }
            }
        });
    }

    @Override
    public void getInitData() {

    }

    @Override
    public void onBackPressed() {
        finishHint();

    }


    private void finishHint() {
        if (mIsOpenModel) {
            if (mIsSecondSure) {
                mIsSecondSure = false;
                if (mPwdEt != null) mPwdEt.clearText();
                mSecondPwd = null;
                mPwd = null;
                mTvHintTitle.setText("设置独立密码");
            } else {
                super.onBackPressed();
            }
        } else {
            super.onBackPressed();
        }
    }

    private void updateModelOpen(String open, String pwd) {
        showDoing("", null);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_UPDATETEENAGERSFLG))
                .params("open_flg", open)
                .params("open_pass", pwd)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (isFinishing()) return;
                        done();
                        if (HnUserControl.getInstance().getUserInfo() != null) {
                            HnUserControl.getInstance().getUserInfo().setUser_teenagers_flg(open);
                        }
                        setTipDialog("N".equals(open) ? "青少年模式已解除" : "开启青少年模式成功", HnTipDialog.Builder.ICON_TYPE_SUCCESS, () -> {
                            HnAppManager.getInstance().finishActivity(HnTeenagersNotOpenHintActivity.class);
                            HnAppManager.getInstance().finishActivity(HnTeenagersDialogActivity.class);
                            finish();
                        });
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        done();
                        HnToastUtils.showToastShort(msg);
                        if (mPwdEt != null) mPwdEt.clearText();
                    }
                });
    }
}
