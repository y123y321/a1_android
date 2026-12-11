package com.yuyin.live.ui.bindphone.activity;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.HnLoadingDialog;
import com.hn.library.manager.HnAppManager;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.statusbar.StatusBarCompat;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUtils;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.BaseResponseModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.login.activity.HnLocalPhoneListener;
import com.yuyin.live.ui.login.activity.HnLocalPhoneUtil;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

@Route(path = "/main/HnBindPhoneHintActivity", group = "app")
public class HnBindPhoneHintActivity extends AppCompatActivity implements View.OnClickListener {
    private String mLocalNumber;
    protected HnLoadingDialog mLoadingDialog;
    private TextView mTvContent;
    private LinearLayout mRlDialog;
    public static void luncher(Activity activity) {
        luncher(activity,"-1",false);
    }
    public static void luncher(Activity activity,String hint) {
        luncher(activity,hint,false);
    }
    public static void luncher(Activity activity,String hint,boolean noDialog) {
        activity.startActivity(new Intent(activity,HnBindPhoneHintActivity.class)
                .putExtra("hint",hint).putExtra("noDialog",noDialog));
    }
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bind_phone_hint);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }

        HnAppManager.getInstance().addActivity(this);
        StatusBarCompat.translucentStatusBar(this, true);
        setInitLocalPhone();

        findViewById(R.id.mTvLeft).setOnClickListener(this);
        findViewById(R.id.mTvRight).setOnClickListener(this);
        mTvContent=findViewById(R.id.mTvContent);
        mRlDialog=findViewById(R.id.mRlDialog);

        if(!"-1".equals(getIntent().getStringExtra("hint"))){
            mTvContent.setText(getIntent().getStringExtra("hint"));
        }
        if (getIntent().getBooleanExtra("noDialog", false)) {
            mRlDialog.setVisibility(View.GONE);
            HnBindPhoneActivity.luncher(HnBindPhoneHintActivity.this, true, null);
            finish();
            showDoing("", null);
        } else {
            mRlDialog.setVisibility(View.VISIBLE);
        }
        HnLocalPhoneUtil.getInstance().prefetchNumber(this, true);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public synchronized void onEventBusCallBack(EventBusBean event) {
        if (event == null) {
            return;
        }
        if (999 == event.getPos() && "999".equals(event.getType()) && event.getObj() == null) {
            cancelFlg = false;
            if (mTvContent != null) {
                mTvContent.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        HnBindPhoneDialog.Companion.getInstance()
                                .show(getSupportFragmentManager());
                    }
                }, 500);
            } else {
                finish();
            }

        } else if (998 == event.getPos() && "998".equals(event.getType()) && event.getObj() == null) {
            finish();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (isFinishing()) {
            EventBus.getDefault().unregister(this);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        HnAppManager.getInstance().finishActivity(this);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.mTvLeft:
                finish();
                break;
            case R.id.mTvRight:
                HnBindPhoneActivity.luncher(HnBindPhoneHintActivity.this, true, null);
                if (TextUtils.isEmpty(mLocalNumber)) {
                    showDoing("", null);
                    HnLocalPhoneUtil.getInstance().prefetchNumber(this, false);
                } else {
                    HnLocalPhoneUtil.getInstance().doOnePass(HnBindPhoneHintActivity.this);
                }
                finish();
                break;
        }
    }

    /**
     * 显示执行进度状态
     */
    public void showDoing(String TAG, DialogInterface.OnCancelListener listener) {
        if (isFinishing()) {
            return;
        }
        if (mLoadingDialog == null) {
            mLoadingDialog = HnUtils.progressLoading(this, TAG, listener);
        } else {
            if (mLoadingDialog.isShowing()) {
                mLoadingDialog.cancel();
            }
            mLoadingDialog.setTag(TAG);
            mLoadingDialog.setOnCancelListener(listener);
        }
        mLoadingDialog.show();
    }

    /**
     * 隐藏加载状态或执行状态
     */
    public void done() {
        if (mLoadingDialog != null && mLoadingDialog.isShowing()) {
            mLoadingDialog.dismiss();
        }
    }

    private void toBindLoginActivity(){
        HnLocalPhoneUtil.getInstance().getmQuickLogin().quitActivity();
        HnBindPhoneActivity.luncher(HnBindPhoneHintActivity.this, true, null);
        finish();
    }
    private void setInitLocalPhone() {
        HnLocalPhoneUtil.getInstance().setQuickLoginUi(this);
        HnLocalPhoneUtil.getInstance().setLocalPhoneListener(new HnLocalPhoneListener() {

            @Override
            public void prefetchMobileNumberSuccess(String number, boolean isPrefetch) {
                if (isFinishing()) return;
                mLocalNumber = number;
                done();
                if (!isPrefetch) {
                    HnLocalPhoneUtil.getInstance().doOnePass(HnBindPhoneHintActivity.this);
                }else {
                    if(getIntent().getBooleanExtra("noDialog",false)){
                        HnLocalPhoneUtil.getInstance().doOnePass(HnBindPhoneHintActivity.this);
                    }
                }
            }

            @Override
            public void prefetchMobileNumberFail(String msg, boolean isPrefetch) {
                if (isFinishing()) return;
                mLocalNumber="";
                done();
                //toBindLoginActivity();
//                if (isPrefetch) {
//                    if(getIntent().getBooleanExtra("noDialog",false)){
//                        toBindLoginActivity();
//                    }
//                } else {
//                    toBindLoginActivity();
//                }
            }

            @Override
            public void doOnePassSuccess(String YDToken, String accessCode) {
                if (isFinishing()) return;
                mLocalNumber="";
                done();
               bindPhone(YDToken,accessCode);
            }

            @Override
            public void doOnePassFail(String msg) {
                if (isFinishing()) return;
                mLocalNumber="";
                done();
                HnToastUtils.showCenterToast("一键绑定失败，请输入手机号绑定");
                toBindLoginActivity();
            }

            @Override
            public void doOnePassCancel(String msg) {
                if (isFinishing()) return;
                mLocalNumber="";
                done();
                if (cancelFlg) {
                    finish();
                }
            }
        });

    }

    private boolean cancelFlg = true;

    private void bindPhone(String phone, String code) {
        HnHashMap mParam = new HnHashMap();
        mParam.put("token", phone);//用户名
        mParam.put("accessToken", code);//用户名
        mParam.put("businessid", NetConstant.BUSINESS_ID);
        showDoing("",null);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_BIND_PHONE_LOCAL))
                .params(mParam)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (isFinishing()) return;
                        done();
                        HnUserControl.getInstance().setTouristUser(false);
                        HnUserControl.getInstance().getUserInfo().setUser_phone(mLocalNumber);
                        startActivity(new Intent(HnBindPhoneHintActivity.this,HnHavePhoneActivity.class));
                        HnAppManager.getInstance().finishActivity();

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        done();
                        HnToastUtils.showToastShort(msg);
                        toBindLoginActivity();
                    }
                });

    }
}
