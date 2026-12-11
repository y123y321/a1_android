package com.yuyin.live.ui.mine.fragment;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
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
import com.yuyin.live.base.fragment.BaseScollFragment;
import com.yuyin.live.biz.HnAccountBiz;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 * 首页聊天室列表
 */

public class HnEarningFragment extends BaseScollFragment implements BaseRequestStateListener {


    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private List<HnDotEaringLogModel.DBean.ListBean> mData = new ArrayList<>();
    private HnGiftDotLogAdapter mAdapter;
    private View mEmptyLayout;
    private int mPage = 1;
    private HnAccountBiz mAccountBiz;
    private String mType, mTypeId;

    public static HnEarningFragment newInstance() {
        HnEarningFragment fragment = new HnEarningFragment();
        return fragment;
    }


    @Override
    public int getContentViewId() {
        return R.layout.common_layout;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mType = getArguments().getString("type");
        mTypeId = getArguments().getString("id");

        mAccountBiz = new HnAccountBiz(mActivity);
        mAccountBiz.setListener(this);
        initListener();
    }

    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            mPage = 1;
            fetchData();
        });
        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnGiftDotLogAdapter(mData);
        mRecycler.setHasFixedSize(true);
        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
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
                fetchData();
            }
        });
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            mPage += 1;
            fetchData();
        });
        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if(position>=mData.size())return;
                switch (view.getId()){
                    case R.id.mIvState:
                        if(mData.get(position).getmDetail()==null||mData.get(position).getmDetail().size()==0){
                            mAccountBiz.getDotBillDetail(mData.get(position).getLog_id(),position,mType);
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
    public void fetchData() {
        mAccountBiz.getDotEarningLog(mPage,mType
        );
    }

    @Override
    public View getScrollableView() {
        return mRecycler;
    }

    @Override
    public void pullToRefresh() {
        mPage = 1;
        fetchData();
    }

    @Override
    public void refreshComplete() {
        if (mActivity == null) return;

    }



    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mAccountBiz == null || mActivity==null) return;
        if (mAccountBiz.DotEarningLog.equals(type)) {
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
        }else if(mAccountBiz.DotEarningLogDetail.equals(type)){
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
        if (mAccountBiz == null || mActivity==null) return;
        if (mAccountBiz.DotEarningLog.equals(type)) {
           HnToastUtils.showToastShort( msg);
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





    @Override
    public void gotoTop() {
        super.gotoTop();
        if (mRecycler != null && mData != null && mData.size() > 0) mRecycler.scrollToPosition(0);
    }
}
