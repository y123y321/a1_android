package com.yuyin.live.ui.account.activity;

import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;


import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.reslibrarytwo.model.HnDotEaringLogModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.invite.adapter.HnInviteCashLogAdapter;
import com.yuyin.live.biz.HnAccountBiz;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 推广收益
 */

public class HnInviteEarningsActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mTvAllEarningName)
    TextView mTvAllEarningName;
    @BindView(R.id.mTvEarning)
    TextView mTvEarning;
    @BindView(R.id.mTvExchargeCoin)
    TextView mTvExchargeCoin;
    @BindView(R.id.mTvExchargeDiamond)
    TextView mTvExchargeDiamond;
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mRefresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.mLoadLayout)
    HnLoadingLayout mLoadLayout;

    private List<HnDotEaringLogModel.DBean.ListBean> mData = new ArrayList<>();
    private HnInviteCashLogAdapter mAdapter;
    private View mEmptyLayout;
    private int mPage = 1;

    private HnAccountBiz mAccountBiz;

    @Override
    public int getContentViewId() {
        return R.layout.activity_my_earning_invite;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle(R.string.seo_earning);
        setShowBack(true);
        mAccountBiz = new HnAccountBiz(this);
        mAccountBiz.setListener(this);
        mTvAllEarningName.setText(HnUiUtils.getString(R.string.all_earning_name) + "(" + HnAppConfigUtil.getDotName() + ")");
        initListener();
        mTvExchargeCoin.setText(HnUiUtils.getString(R.string.exchange) + HnAppConfigUtil.getCoinName());
        mTvExchargeDiamond.setText(HnUiUtils.getString(R.string.exchange) + HnAppConfigUtil.getDiamondName());
    }

    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            mPage = 1;
            getInitData();
        });
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnInviteCashLogAdapter(mData);
        mRecycler.setHasFixedSize(true);
        /**空数据*/
        mEmptyLayout = LayoutInflater.from(this).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mRecycler.setAdapter(mAdapter);

        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                getInitData();
            }
        });
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            mPage += 1;
            getInitData();
        });


    }

    @Override
    protected void onResume() {
        super.onResume();
        if (mTvEarning != null) mTvEarning.setText(HnUserControl.getInstance().getUserCash());
    }

    @Override
    public void getInitData() {
        mAccountBiz.getCashEarningLog(mPage);
    }


    @OnClick({R.id.mTvExchargeCoin, R.id.mTvWithdraw,R.id.mTvExchargeDiamond})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvExchargeDiamond:
                HnExchangeDiamondActivity.luncher(this, HnAccountBiz.ACCOUNT_CASH);
                break;
            case R.id.mTvExchargeCoin:
                HnExchangeCoinActivity.luncher(this, HnAccountBiz.ACCOUNT_CASH);
                break;
            case R.id.mTvWithdraw:
                HnWithDrawActivity.luncher(this, HnUserControl.getInstance().getUserCash(), HnAccountBiz.ACCOUNT_CASH);
                break;
        }


    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mAccountBiz == null || isFinishing()) return;
        if (mAccountBiz.CashEarningLog.equals(type)) {
            refreshFinish();
            HnDotEaringLogModel model = (HnDotEaringLogModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
                showEmptyView();
            } else {
                if (mPage == 1) mData.clear();
                mData.addAll(model.getD().getList());
                mAdapter.notifyDataSetChanged();
                showEmptyView();
            }
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mAccountBiz == null || isFinishing()) return;
        if (mAccountBiz.CashEarningLog.equals(type)) {
            HnToastUtils.showCenterToast( msg);
            refreshFinish();
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        }
    }

    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        if (mData == null || mData.size() < 1) {
            if (mAdapter != null && mEmptyLayout != null) {
                if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                mAdapter.setEmptyView(mEmptyLayout);
            }
        }
        setNetwork(mLoadLayout);

    }

    protected void refreshFinish() {
        if (mRefresh != null) mRefresh.refreshComplete();
    }
}
