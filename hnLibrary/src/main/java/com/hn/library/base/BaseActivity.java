package com.hn.library.base;

import android.app.Activity;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.hn.library.HnBaseApplication;
import com.hn.library.R;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnUserControl;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.manager.HnAppManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.statusbar.HnStatusBarCompat;
import com.hn.library.tab.SlidingTabLayout;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.dialog.HnLoadingDialog;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.utils.ViewColor;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.tencent.bugly.crashreport.CrashReport;
import com.umeng.analytics.MobclickAgent;


import butterknife.ButterKnife;

import static com.hn.library.utils.HnUtils.checkConnectionOk;

/**
 * Copyright (C) 2016,  All rights reserved.
 * 项目名称：
 * 类描述： 基类Activity 主要封装一些工具类的使用，公共方法，配置
 * 创建人：Kevin
 * 创建时间：2016/8/8 16:23
 * 修改人：Kevin
 * 修改时间：2016/8/8 16:23
 * 修改备注：
 * Version:  1.0.0
 */
public abstract class BaseActivity extends BaseLayoutActivity {

    protected String TAG = getClass().getSimpleName();
    protected HnLoadingDialog mLoadingDialog;
    protected Resources.Theme mTheme;
    public boolean mActivityOnResume = false;
//    private ClipboardManager clipboard;

    public String random = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(getContentViewId());
        ButterKnife.bind(this);
        mTheme = getTheme();
        setColorStatue(R.color.white, true);

        onCreateNew(savedInstanceState);
        getInitData();
        HnAppManager.getInstance().addActivity(this);
        if (HnPrefUtils.getBoolean(HnConstants.Setting.FIRST_AGREE_RULE,false)) {
            CrashReport.putUserData(this, "BUG_Activity", this.getClass().getName());
            CrashReport.putUserData(this, "BUG_UserNumber", HnUserControl.getInstance().getUserNumber());
        }
    }

    /**
     * 沉浸式
     */
    public void setImmersionStatue() {
        setToolLineVisibility(false);
//        StatusBarCompat.translucentStatusBar(this, true);
        HnStatusBarCompat.translucentStatusBar(this, true);
    }

    /**
     * 设置各个页面的状态栏颜色
     *
     * @return 颜色值
     */
    public void setColorStatue(int color, boolean isWhite) {
//        StatusBarCompat.setStatusBarColor(this, ContextCompat.getColor(this, color));
//        StatusBarFontHelper.setStatusBarMode(this, isWhite ? true : false);
        HnStatusBarCompat.setStatusBarColor(this, ContextCompat.getColor(this,color));
        if (isWhite) {
            HnStatusBarCompat.changeToLightStatusBar(this);
        } else {
            HnStatusBarCompat.cancelLightStatusBar(this);
        }
    }


    public void setMainColorTitleBar(){
        setColorStatue(R.color.main_color, true);
        setToolbarColor(R.color.main_color);
        setContentLayoutColor(R.color.main_color);
    }

    public void setMainColorTitleBar2() {
        setColorStatue(R.color.white, true);
        setToolbarColor(R.color.white);
        setContentLayoutColor(R.color.white);
    }
    public void setActivityColor(int color,boolean isWhite){
        setColorStatue(color, isWhite);
        setToolbarColor(color);
        setContentLayoutColor(color);
    }
    /**
     * 布局文件id
     *
     * @return
     */
    public abstract int getContentViewId();

    /**
     * 初始化view
     */
    public abstract void onCreateNew(Bundle savedInstanceState);

    /**
     * 初始化data
     */
    public abstract void getInitData();

    public boolean isShowDoing(){
        if (mLoadingDialog != null && !isFinishing()){
            return mLoadingDialog.isShowing();
        }
        return false;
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
        mLoadingDialog.setCancelable(true);
        mLoadingDialog.show();
    }

    public void showDoing(String TAG, boolean isCancel,DialogInterface.OnCancelListener listener) {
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
        mLoadingDialog.setCancelable(isCancel);
        mLoadingDialog.show();
    }

    /**
     * 隐藏加载状态或执行状态
     */
    public void done() {
        try{
            if (mLoadingDialog != null && mLoadingDialog.isShowing()) {
                Context context = ((ContextWrapper)mLoadingDialog.getContext()).getBaseContext();
                if (context instanceof Activity){
                    if (!((Activity)context).isFinishing() && !((Activity)context).isDestroyed()){
                        mLoadingDialog.dismiss();
                    }
                }else {
                    mLoadingDialog.dismiss();
                }
            }else {
                mLoadingDialog = null;
            }
        }catch (Exception e){}
    }


    /**
     * 根据传入的类(class)打开指定的activity
     *
     * @param pClass
     */
    public void openActivity(Class<?> pClass) {
        Intent itent = new Intent();
        itent.setClass(this, pClass);
        startActivity(itent);
    }

    /**
     * 根据传入的类(class)打开指定的activity
     *
     * @param pClass
     */
    public void openActivity(Class<?> pClass, Bundle bundle) {
        Intent itent = new Intent();
        itent.putExtras(bundle);
        itent.setClass(this, pClass);
        startActivity(itent);
    }


    /**
     * 改变视图加载状态  需要手动触发
     *
     * @param state
     * @param mHnLoadingLayout
     */
    public void setLoadViewState(int state, HnLoadingLayout mHnLoadingLayout) {
        try {
            if (mHnLoadingLayout == null) return;
            if (state != mHnLoadingLayout.getStatus()) {
                mHnLoadingLayout.setStatus(state);
            }
        } catch (Exception e) {
        }
    }

    /**
     * 关闭刷新 需要手动触发
     */
    public void closeRefresh(PtrClassicFrameLayout mRefreshView) {
        if (mRefreshView != null) {
            mRefreshView.refreshComplete();
        }
    }


    public void GangUpInvite() {
        try {
//            if (clipboard == null)
//                clipboard = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
//            if (!clipboard.hasPrimaryClip()) {
//                return;
//            }
//            //如果是文本信息
//            if (clipboard.getPrimaryClipDescription().hasMimeType(ClipDescription.MIMETYPE_TEXT_PLAIN)) {
//                //此处是TEXT文本信息
//                String check = ClipBoardUtil.check(HnUiUtils.getContext());
//                if (this.getClass().getName().equals("com.yuyin.live.song.activity.HnSongTeamAndMatchActivity")){
//                    return;
//                }
//                if (!TextUtils.isEmpty(check) && check.startsWith("teamId=")) {
//                    ClipBoardUtil.to("");
//                    EventBus.getDefault().post(new EventBusBean(0, HnConstants.MusicImMsg.Invite_Clip_Team_Id, check));
//                }
//            }
        }catch (Exception e){

        }
    }

    @Override
    protected void onResume() {
        mActivityOnResume = true;
        super.onResume();
        if (HnPrefUtils.getBoolean(HnConstants.Setting.FIRST_AGREE_RULE,false)) {
            MobclickAgent.onResume(this); // 基础指标统计，不能遗漏
//            new Handler().postDelayed(new Runnable() {
//                @Override
//                public void run() {
//                    if(isFinishing()||!mActivityOnResume)return;
//                    GangUpInvite();
//                }
//            },800);

            HnWriteLogSDCard.writeLog("Activity_onResume",this.getClass().getName(),null);

        }

    }

    @Override
    protected void onPause() {
        mActivityOnResume = false;
        super.onPause();
        if (HnPrefUtils.getBoolean(HnConstants.Setting.FIRST_AGREE_RULE,false)) {
            MobclickAgent.onPause(this); // 基础指标统计，不能遗漏
            HnWriteLogSDCard.writeLog("Activity_onPause",this.getClass().getName(),null);
        }

    }

    @Override
    protected void onStop() {
        mActivityOnResume = false;
        super.onStop();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (HnPrefUtils.getBoolean(HnConstants.Setting.FIRST_AGREE_RULE,false)) {
            HnWriteLogSDCard.writeLog("Activity_onDestroy", this.getClass().getName(), null);
        }
        mActivityOnResume = false;
//        clipboard = null;
        HnAppManager.getInstance().finishActivity(this);
    }

    /**
     * 设置无网络提示
     *
     * @param isHaveWork
     */
    public void setNetHintsetVisibility(boolean isHaveWork, TextView mTvNetHint) {
        if (mTvNetHint == null || isFinishing()) return;
        if (isHaveWork) {
            mTvNetHint.setVisibility(View.GONE);
        } else {
            mTvNetHint.setVisibility(View.VISIBLE);
        }
    }


    /**
     * 弱弹窗
     *
     * @param conetent
     * @param type
     */
    public synchronized void setTipDialog(String conetent, int type) {
        if (!mActivityOnResume) return;
        HnTipDialog mTipDialog = new HnTipDialog.Builder(this)
                .setIconType(type)
                .setTipWord(conetent)
                .create();
        showAndDismissTipDialog(mTipDialog, null);
    }

    public synchronized void setTipDialog(String conetent, int type, OnTipDismissListener tipDismissListener) {
        if (!mActivityOnResume) return;
        HnTipDialog mTipDialog = new HnTipDialog.Builder(this)
                .setIconType(type)
                .setTipWord(conetent)
                .create();

        showAndDismissTipDialog(mTipDialog, tipDismissListener);
    }

    /**
     * 若弹窗显示与消失
     */
    protected synchronized void showAndDismissTipDialog(final HnTipDialog mTipDialog, final OnTipDismissListener tipDismissListener) {
        if (!mActivityOnResume) return;
        if (mTipDialog != null) mTipDialog.show();
        if (mRlParent != null) mRlParent.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (!isFinishing() && mTipDialog != null && mRlParent != null) {
                    mTipDialog.dismiss();
                    if (tipDismissListener != null) tipDismissListener.onTipDisMiss();
                }
            }
        }, 1500);
    }

    public interface OnTipDismissListener {
        void onTipDisMiss();
    }

    /**
     * 判断是否有网络
     *
     * @param mLoading
     */
    public void setNetwork(HnLoadingLayout mLoading) {
        if (mLoading != null && !checkConnectionOk(HnBaseApplication.getContext())) {
            mLoading.setEmptyText("请检查网络是否正常");
            setLoadViewState(HnLoadingLayout.No_Network, mLoading);
        }
    }

    protected void setTabTextStateTitle(int position, boolean isCheck, SlidingTabLayout mSlidTab) {
        if (mSlidTab == null) return;
        TextView titleView = mSlidTab.getTitleView(position);
        titleView.setTextSize(isCheck ? 18 : 16);
        titleView.setTypeface(isCheck ? Typeface.defaultFromStyle(Typeface.BOLD) : Typeface.defaultFromStyle(Typeface.NORMAL));
    }

    protected void setTabTextState(int position, boolean isCheck, SlidingTabLayout mSlidTab) {
        if (mSlidTab == null) return;
        try {
            TextView titleView = mSlidTab.getTitleView(position);
            titleView.setTextSize(isCheck ? 16 : 14);
        } catch (Exception e) {
        }
    }

    protected void setTabTextStateBold(int position, boolean isCheck, SlidingTabLayout mSlidTab) {
        if (mSlidTab == null) return;
        try {
            TextView titleView = mSlidTab.getTitleView(position);
            titleView.setTextSize(isCheck ? 16 : 14);
            titleView.setTypeface(isCheck ? Typeface.defaultFromStyle(Typeface.BOLD) : Typeface.defaultFromStyle(Typeface.NORMAL));
        } catch (Exception e) {
        }
    }

    public int addRelateStatusBar(View mStatusBarView) {
        if (mStatusBarView == null) return 0;
        int screenWidth = getResources().getDisplayMetrics().widthPixels;
        int statusBarHeight = ViewColor.getStatusBarHeight(this);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(screenWidth, statusBarHeight);
        mStatusBarView.setLayoutParams(params);
        mStatusBarView.requestLayout();
        return statusBarHeight;
    }

    public int addLinearStatusBar(View mStatusBarView) {
        if (mStatusBarView == null) return 0;
        int screenWidth = getResources().getDisplayMetrics().widthPixels;
        int statusBarHeight = ViewColor.getStatusBarHeight(this);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(screenWidth, statusBarHeight);
        mStatusBarView.setLayoutParams(params);
        mStatusBarView.requestLayout();
        return statusBarHeight;
    }

    public int addConstraintStatusBar(View mStatusBarView) {
        if (mStatusBarView == null) return 0;
        int screenWidth = getResources().getDisplayMetrics().widthPixels;
        int statusBarHeight = ViewColor.getStatusBarHeight(this);
        ConstraintLayout.LayoutParams params = new ConstraintLayout.LayoutParams(screenWidth, statusBarHeight);
        mStatusBarView.setLayoutParams(params);
        mStatusBarView.requestLayout();
        return statusBarHeight;
    }



}
