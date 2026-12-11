package com.hn.library.base;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.hn.library.HnBaseApplication;
import com.hn.library.R;
import com.hn.library.control.HnUserControl;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.tab.SlidingTabLayout;
import com.tencent.bugly.crashreport.CrashReport;

import butterknife.ButterKnife;
import butterknife.Unbinder;

import static com.hn.library.utils.HnUtils.checkConnectionOk;

/**
 * Copyright (C) 2016,  All rights reserved.
 * 项目名称：
 * 类描述：底部Tab栏第二个对应的Fragment
 * 创建人：Kevin
 * 创建时间：2016/8/8 16:23
 * 修改人：Kevin
 * 修改时间：2016/8/8 16:23
 * 修改备注：
 * Version:  1.0.0
 */
public abstract class HnViewPagerBaseFragment extends Fragment {

    public BaseActivity mActivity;

    /**
     * 视图控件是否初始化完成
     */
    protected boolean isViewInitiated;

    /**
     * Fragment是否可见
     */
    protected boolean isVisibleToUser;

    /**
     * 数据是否初始化完成
     */
    public boolean isDataInitiated;
    private Unbinder mUnbinder;

    public String random = "";

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = View.inflate(mActivity, getContentViewId(), null);
        mUnbinder= ButterKnife.bind(this, view);
        initView(inflater, container, savedInstanceState);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        CrashReport.putUserData(getActivity(), "BUG_HnViewPagerBaseFragment", this.getClass().getName());
        CrashReport.putUserData(getActivity(), "BUG_UserNumber", HnUserControl.getInstance().getUserNumber());
    }

    /**
     * this method must be implement by child activity, instead of setContentView in child activity
     */
    public abstract int getContentViewId();

    /**
     * 子类实现此抽象方法返回view进行展示
     *
     * @param inflater
     * @return
     */
    public abstract void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState);

    /**
     * lazy initialize data
     */
    public abstract void fetchData();

    /**
     * 当Fragment可见的时候所执行的方法
     *
     * @param isVisibleToUser
     */
    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        this.isVisibleToUser = isVisibleToUser;
        prepareFetchData();
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        isViewInitiated = true;
        prepareFetchData();
    }

    /**
     * 改变视图加载状态  需要手动触发
     *
     * @param state
     * @param mHnLoadingLayout
     */
    public void setLoadViewState(int state, HnLoadingLayout mHnLoadingLayout) {
        if (mHnLoadingLayout == null) return;
        if (state != mHnLoadingLayout.getStatus()) {
            mHnLoadingLayout.setStatus(state);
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

    /**
     * prepare initialize data
     */
    private boolean prepareFetchData() {

        if (isVisibleToUser && isViewInitiated && (!isDataInitiated)) {
            fetchData();
            isDataInitiated = true;
            return true;
        }
        return false;
    }

    /**
     * 根据传入的类(class)打开指定的activity
     *
     * @param pClass
     */
    public void openActivity(Class<?> pClass) {
        Intent intent = new Intent();
        intent.setClass(mActivity, pClass);
        startActivity(intent);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if(mUnbinder!=null)mUnbinder.unbind();

    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        mActivity=null;
    }

    /**
     * 滑动到顶部
     */
    public void gotoTop() {

    }
    /**
     * 技能选择更新
     */
    public void updateData(String gender,String lv,String other) {
    }

    protected void setNetwork(HnLoadingLayout mLoading) {
        if (mLoading != null && !checkConnectionOk(HnBaseApplication.getContext())) {
            mLoading.setEmptyText("请检查网络是否正常");
            setLoadViewState(HnLoadingLayout.No_Network, mLoading);
        }
    }

    protected void setTabTextState(int position, boolean isCheck, SlidingTabLayout mSlidTab) {
        if (mSlidTab == null) return;
        TextView titleView = mSlidTab.getTitleView(position);
        titleView.setTextSize(isCheck ? 16 : 14);
    }
    protected void setTabTextStateBold(int position, boolean isCheck, SlidingTabLayout mSlidTab) {
        if (mSlidTab == null) return;
        TextView titleView = mSlidTab.getTitleView(position);
        titleView.setTextSize(isCheck ? 16 : 14);
        titleView.setTypeface(isCheck ? Typeface.defaultFromStyle(Typeface.BOLD) : Typeface.defaultFromStyle(Typeface.NORMAL));
    }
}
