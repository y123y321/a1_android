package com.yuyin.live.ui.account.activity;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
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
import com.reslibrarytwo.model.HnDotEaringLogModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.account.adapter.HnGiftDotLogAdapter;
import com.yuyin.live.biz.HnAccountBiz;

import java.util.ArrayList;

import butterknife.BindView;

/**
 * 首页聊天室列表
 */

public class HnMyDotLogActivity extends BaseActivity implements BaseRequestStateListener {


    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private HnGiftDotLogAdapter mAdapter;
    private View mEmptyLayout;
    private int mPage = 1;
    private HnAccountBiz mAccountBiz;
    private String mType;

  


    @Override
    public int getContentViewId() {
        return R.layout.common_layout;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle(R.string.earning_log);
        setShowBack(true);
//        mType = getIntent().getStringExtra("type");
        mType="2";
        mAccountBiz = new HnAccountBiz(this);
        mAccountBiz.setListener(this);
        initListener();
    }

    @Override
    public void getInitData() {
        mAccountBiz.getDotEarningLog(mPage,mType);
    }

    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            mPage = 1;
           getInitData();
        });
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnGiftDotLogAdapter(new ArrayList<>());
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
        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if(position>= mAdapter.getDefItemCount())return;
                switch (view.getId()){
                    case R.id.mIvState:
                        if(mAdapter.getItem(position).getmDetail()==null||mAdapter.getItem(position).getmDetail().size()==0){
                            mAccountBiz.getDotBillDetail(mAdapter.getItem(position).getLog_id(),position,mType);
                        }else if(mAdapter.getItem(position).isExpand()){
                            mAdapter.getItem(position).setExpand(false);
                            mAdapter.notifyItemChanged(position);
                        }else {
                            mAdapter.getItem(position).setExpand(true);
                            mAdapter.notifyItemChanged(position);
                        }
                        break;
                }
            }
        });

    }






    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mAccountBiz == null || isFinishing()) return;
        if (mAccountBiz.DotEarningLog.equals(type)) {
            refreshFinish();
            HnDotEaringLogModel model = (HnDotEaringLogModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {

            } else {
                if (mPage == 1) mAdapter.setList(model.getD().getList());
               else mAdapter.addData(model.getD().getList());

            }
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.getDefItemCount());
        }else if(mAccountBiz.DotEarningLogDetail.equals(type)){
            int pos=Integer.parseInt(response);
            HnBillDetailModel model = (HnBillDetailModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {

            }else if(pos<mAdapter.getDefItemCount()){
                mAdapter.getItem(pos).setmDetail(model.getD().getList());
                mAdapter.getItem(pos).setExpand(true);
                mAdapter.notifyItemChanged(pos);
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mAccountBiz == null ||isFinishing()) return;
        if (mAccountBiz.DotEarningLog.equals(type)) {
           HnToastUtils.showToastShort( msg);
            refreshFinish();
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.getDefItemCount());

        }else {
            HnToastUtils.showToastShort(msg);
        }
    }

    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        if (mAdapter.getDefItemCount()<1) {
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
