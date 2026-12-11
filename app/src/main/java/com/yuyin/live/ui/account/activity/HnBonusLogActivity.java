package com.yuyin.live.ui.account.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.reslibrarytwo.model.HnBonusLogModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnAccountBiz;
import com.yuyin.live.ui.account.adapter.HnBonusLogAdapter;

import java.util.ArrayList;

import butterknife.BindView;

public class HnBonusLogActivity extends BaseActivity implements BaseRequestStateListener {

    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private HnBonusLogAdapter mAdapter;
    private View mEmptyLayout;
    private int mPage = 1;
    private HnAccountBiz mAccountBiz;

    public static void luncher(Activity activity) {
        activity.startActivity(new Intent(activity, HnBonusLogActivity.class));
    }

    @Override
    public int getContentViewId() {
        return R.layout.common_layout;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle("发放记录");
        setShowBack(true);
        mAccountBiz = new HnAccountBiz(this);
        mAccountBiz.setListener(this);
        initListener();
    }

    @Override
    public void getInitData() {
        mAccountBiz.getBonusLog(mPage);
    }

    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            mPage = 1;
            getInitData();
        });
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnBonusLogAdapter(new ArrayList<>());
        mRecycler.setHasFixedSize(true);
        mEmptyLayout = LayoutInflater.from(this).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout emptyLoading = mEmptyLayout.findViewById(R.id.mLoading);
        emptyLoading.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        emptyLoading.setStatus(HnLoadingLayout.Empty);
        mRecycler.setAdapter(mAdapter);
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            mPage += 1;
            getInitData();
        });
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                getInitData();
            }
        });
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mAccountBiz == null || isFinishing()) return;
        if (mAccountBiz.BonusLog.equals(type)) {
            refreshFinish();
            HnBonusLogModel model = (HnBonusLogModel) obj;
            if (model != null && model.getD() != null && model.getD().getList() != null) {
                if (mPage == 1) {
                    mAdapter.setList(model.getD().getList());
                } else {
                    mAdapter.addData(model.getD().getList());
                }
            }
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.getDefItemCount());
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mAccountBiz == null || isFinishing()) return;
        if (mAccountBiz.BonusLog.equals(type)) {
            HnToastUtils.showCenterToast(msg);
            refreshFinish();
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.getDefItemCount());
        }
    }

    public synchronized void showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        if (mAdapter != null && mAdapter.getDefItemCount() < 1 && mEmptyLayout != null) {
            if ((ViewGroup) (mEmptyLayout.getParent()) != null) {
                ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
            }
            mAdapter.setEmptyView(mEmptyLayout);
        }
        setNetwork(mLoadLayout);
    }

    protected void refreshFinish() {
        if (mRefresh != null) mRefresh.refreshComplete();
    }
}
