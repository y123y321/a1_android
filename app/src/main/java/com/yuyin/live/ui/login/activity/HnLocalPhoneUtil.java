package com.yuyin.live.ui.login.activity;

import android.app.Activity;
import android.content.Context;

import androidx.appcompat.app.AppCompatActivity;

import com.hn.library.config.NetConstant;
import com.hn.library.utils.HnLogUtils;
import com.netease.nis.quicklogin.QuickLogin;
import com.netease.nis.quicklogin.listener.QuickLoginPreMobileListener;
import com.netease.nis.quicklogin.listener.QuickLoginTokenListener;
import com.yuyin.live.BuildConfig;

public class HnLocalPhoneUtil {
    private static HnLocalPhoneUtil mUtil;
    public static HnLocalPhoneUtil getInstance(){
        if (mUtil == null) {
            synchronized (HnLocalPhoneUtil.class) {
                if (mUtil == null) {
                    mUtil = new HnLocalPhoneUtil();
                }
            }
        }
        return mUtil;
    }
    private QuickLogin mQuickLogin;
    protected HnLocalPhoneListener mListener;

    public QuickLogin getmQuickLogin() {
        return mQuickLogin;
    }



    public void setLocalPhoneListener(HnLocalPhoneListener mListener) {
        this.mListener = mListener;
    }
    public void removeLocalPhoneListener() {
        this.mListener = null;
    }
    public void initQuickLogin(Context activity){
        if(mQuickLogin==null){
            mQuickLogin = QuickLogin.getInstance(activity,  NetConstant.BUSINESS_ID);
        }
        mQuickLogin.setPrefetchNumberTimeout(4);
        mQuickLogin.setFetchNumberTimeout(4);
        mQuickLogin.setDebugMode(BuildConfig.DEBUG);//BuildConfig.DEBUG
    }

    public void setQuickLoginUi(AppCompatActivity activity) {
        if(mQuickLogin==null)initQuickLogin(activity);
        mQuickLogin.setUnifyUiConfig(QuickLoginUiConfig.getDialogUiConfig(activity,mQuickLogin));
    }
    public void prefetchNumber(Activity activity,boolean isPrefetch){
        HnLogUtils.e("消息分配", "prefetchNumber");
        if(mQuickLogin==null)initQuickLogin(activity);
        mQuickLogin.prefetchMobileNumber(new QuickLoginPreMobileListener() {
            @Override
            public void onGetMobileNumberSuccess(String YDToken, final String mobileNumber) {
                if(activity==null||activity.isFinishing())return;
                activity.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if(mListener!=null)mListener.prefetchMobileNumberSuccess(mobileNumber,isPrefetch);
                    }
                });
            }

            @Override
            public void onGetMobileNumberError(String YDToken, final String msg) {
                if(activity==null||activity.isFinishing())return;
                activity.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if(mListener!=null)mListener.prefetchMobileNumberFail(msg,isPrefetch);
                    }
                });
            }
        });
    }

    public void doOnePass(Activity activity) {
        if(mQuickLogin==null)initQuickLogin(activity);
        mQuickLogin.onePass(new QuickLoginTokenListener() {
            @Override
            public void onGetTokenSuccess(final String YDToken, final String accessCode) {
                if(activity==null||activity.isFinishing())return;
                activity.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if(mListener!=null)mListener.doOnePassSuccess(YDToken,accessCode);
                    }
                });
            }

            @Override
            public void onGetTokenError(String YDToken, String msg) {
                if(activity==null||activity.isFinishing())return;
                activity.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if(mListener!=null)mListener.doOnePassFail("获取运营商token失败:" + msg);
                    }
                });
            }



            @Override
            public void onCancelGetToken() {
                if(activity==null||activity.isFinishing())return;
                activity.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if(mListener!=null)mListener.doOnePassCancel("已取消一键登录" );
                    }
                });
            }
        });
    }
}
