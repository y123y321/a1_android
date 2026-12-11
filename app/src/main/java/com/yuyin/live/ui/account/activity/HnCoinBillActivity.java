package com.yuyin.live.ui.account.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;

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
import com.reslibrarytwo.model.HnBillDetailModel;
import com.reslibrarytwo.model.HnBillModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.account.adapter.HnCoinBillAdapter;
import com.yuyin.live.biz.HnRechargeBiz;
import com.yuyin.live.ui.account.dailog.HnCoinBillTypePop;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 * 金币流水
 */
@Route(path = "/main/HnCoinBillActivity", group = "app")
public class HnCoinBillActivity extends BaseActivity implements BaseRequestStateListener {
    public static final String BILL_ALL = "all";//(所有)'
    public static final String BILL_INCR = "incr";//增加
    public static final String BILL_DESC = "desc";//减少


    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private List<HnBillModel.DBean.ListBean> mData = new ArrayList<>();
    private HnCoinBillAdapter mAdapter;
    private View mEmptyLayout;
    private int mPage = 1;

    private HnRechargeBiz mRechargeBiz;
    private String mType = BILL_ALL;

    private HnCoinBillTypePop mPopWindow;
    private boolean isCoin=true;

    public static void luncher(Activity activity,boolean isCoin){
        activity.startActivity(new Intent(activity,HnCoinBillActivity.class).putExtra("isCoin",isCoin));
    }

    @Override
    public int getContentViewId() {
        return R.layout.common_layout;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle(R.string.my_bill);
        setShowBack(true);
        setShowSubTitle(true);
        mSubtitle.setText(R.string.all_bill);
        setSubLeftDrawable(R.drawable.icon_bill_select);
        isCoin=getIntent().getBooleanExtra("isCoin",true);
        mSubtitle.setTextColor(ContextCompat.getColor(this, R.color.comm_text_color_black));
        mSubtitle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                initPop();
                mPopWindow.showUp(view);
            }
        });
        mRechargeBiz = new HnRechargeBiz(this);
        mRechargeBiz.setListener(this);
        initListener();
    }

    private void initPop() {
        if (mPopWindow == null) {
            mPopWindow = new HnCoinBillTypePop(this);
            mPopWindow.setOnItemClickListener(new HnCoinBillTypePop.OnItemClickListener() {
                @Override
                public void itemClick(String name, String type) {
                    if (BILL_INCR.equals(type)) {
                        mSubtitle.setText(R.string.recharge);
                    } else if (BILL_DESC.equals(type)) {
                        mSubtitle.setText(R.string.expense);
                    } else {
                        mSubtitle.setText(R.string.all_bill);
                    }
                    mType = type;
                    mPage = 1;
                    setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
                    getInitData();
                }

                @Override
                public void dismissLis() {
                }
            });
        }
    }

    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            mPage = 1;
            getInitData();
        });
        mRefresh.setBackgroundColor(ContextCompat.getColor(this,R.color.main_color));
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnCoinBillAdapter(mData,isCoin);
        mRecycler.setHasFixedSize(true);
        /**空数据*/
        mEmptyLayout = LayoutInflater.from(this).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mRecycler.setAdapter(mAdapter);

        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore() {
                mPage += 1;
                getInitData();
            }
        });
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                getInitData();
            }
        });
        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if(position>=mData.size())return;
                switch (view.getId()){
                    case R.id.mIvState:
                        if(mData.get(position).getmDetail()==null||mData.get(position).getmDetail().size()==0){
                            mRechargeBiz.getCoinBillDetail(mData.get(position).getLog_id(),isCoin,position);
                        }else if(mData.get(position).isExpand()){
                            mData.get(position).setExpand(false);
                            mAdapter.notifyItemChanged(position);
                        }else {
                            mData.get(position).setExpand(true);
                            mAdapter.notifyItemChanged(position);
                        }
                        break;
                }
            }
        });


    }

    @Override
    public void getInitData() {
        mRechargeBiz.getCoinBill(mPage, mType,isCoin);
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mRechargeBiz == null || isFinishing()) return;
        if (mRechargeBiz.CoinBill.equals(type)) {
            refreshFinish();
            HnBillModel model = (HnBillModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
                showEmptyView();
            } else {
                if (mPage == 1) mData.clear();
                mData.addAll(model.getD().getList());
                mAdapter.notifyDataSetChanged();
                showEmptyView();
            }
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        }else if(mRechargeBiz.CoinBillDetail.equals(type)){
            int pos=Integer.parseInt(response);
            HnBillDetailModel model = (HnBillDetailModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {

            }else if(pos<mData.size()){
                mData.get(pos).setmDetail(model.getD().getList());
                mData.get(pos).setExpand(true);
                mAdapter.notifyItemChanged(pos);
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mRechargeBiz == null || isFinishing()) return;
        if (mRechargeBiz.CoinBill.equals(type)) {
            HnToastUtils.showCenterToast( msg);
            refreshFinish();
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        }else {
            HnToastUtils.showToastShort(msg);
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
