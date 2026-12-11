package com.hn.library.base;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.hn.library.control.HnUserControl;
import com.hn.library.tab.SlidingTabBottomLayout;
import com.hn.library.tab.SlidingTabLayout;
import com.tencent.bugly.crashreport.CrashReport;

import butterknife.ButterKnife;
import butterknife.Unbinder;

/**
 * Copyright (C) 2016,  All rights reserved.
 * 项目名称：
 * 类描述： 基类Fragment,所对应的Fragment适合手动管理
 * 创建人：Kevin
 * 创建时间：2016/8/8 16:23
 * 修改人：Kevin
 * 修改时间：2016/8/8 16:23
 * 修改备注：
 * Version:  1.0.0
 */
public abstract class BaseFragment extends Fragment {

    protected String TAG = getClass().getSimpleName();
    public BaseActivity mActivity;
    protected View mRootView;
    private Unbinder mUnbinder;
    /**
     * Fragment是否可见
     */
    protected boolean isVisibleToUser;
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if(mUnbinder!=null)mUnbinder.unbind();
    }
    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        mRootView = View.inflate(mActivity, getContentViewId(), null);
        mUnbinder= ButterKnife.bind(this, mRootView);
        initView(inflater, container, savedInstanceState);
        return mRootView;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        CrashReport.putUserData(getActivity(), "BUG_Fragment", this.getClass().getName());
        CrashReport.putUserData(getActivity(), "BUG_UserNumber", HnUserControl.getInstance().getUserNumber());
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        initData();
        initEvent();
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

    protected abstract void initData();

    /**
     * 事件处理
     */
    protected void initEvent() {

    }


    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        this.isVisibleToUser = isVisibleToUser;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        mActivity = null;
//        HnBaseApplication.getWatcher().watch(this);
    }
    public void openActivity(Class<?> pClass) {
        Intent intent = new Intent();
        intent.setClass(mActivity, pClass);
        startActivity(intent);
    }
    protected void setTabTextState(int position, boolean isCheck, SlidingTabBottomLayout mSlidTab) {
        if (mSlidTab == null) return;
        TextView titleView = mSlidTab.getTitleView(position);
        titleView.setTextSize(isCheck ? 16 : 14);
    }
    protected void setTabTextState(int position, boolean isCheck, SlidingTabLayout mSlidTab) {
        if (mSlidTab == null) return;
        TextView titleView = mSlidTab.getTitleView(position);
        titleView.setTextSize(isCheck ? 16 : 14);
    }
}
