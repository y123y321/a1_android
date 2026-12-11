package com.yuyin.live.ui.chat.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnSpacesLinearDecoration;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.yuyin.live.R;
import com.yuyin.live.ui.chat.adapter.HnRichNewAdapter;
import com.yuyin.live.biz.HnMostRichBiz;
import com.yuyin.live.ui.chat.model.HnMostRichModel;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 更多最好榜
 */
public class HnMostRichRankActivity extends BaseActivity implements BaseRequestStateListener {

    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;
    @BindView(R.id.rvNewRank)
    RecyclerView rvNewRank;

    private List<HnMostRichModel.DBean.ListBean> mList = new ArrayList<>();
    private HnRichNewAdapter mAdapter;

    private int mPage = 1;
    private HnMostRichBiz mBiz;
    private View mEmptyLayout;

    public static void actionStart(Activity activity){
        activity.startActivity(
                new Intent(activity,HnMostRichRankActivity.class)
        );
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_hn_most_rich_rank;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowTitleBar(false);
        setSwipeBackEnable(true);
        setImmersionStatue();

        mBiz = new HnMostRichBiz();
        mBiz.setListener(this);

        initEmptyLayout();
        initRefresh();
        initRv();
    }

    private void initEmptyLayout() {
        mEmptyLayout = LayoutInflater.from(this).inflate(R.layout.empty_data_layout, (ViewGroup) rvNewRank.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout

                .setEmptyText("这片荒土什么也没有~");
        mLoadLayout.setStatus(HnLoadingLayout.Empty);
    }

    private void initRefresh() {
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                getData();
            }
        });
        mLoadLayout.setOnReloadListener(v -> {
            mPage = 1;
            getData();
        });
        mLoadLayout.setStatus(HnLoadingLayout.Loading);
    }

    private void initRv() {
        rvNewRank.setHasFixedSize(true);
        rvNewRank.addItemDecoration(new HnSpacesLinearDecoration(HnDimenUtil.dp2px(this, 4)));
        rvNewRank.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));

        mAdapter = new HnRichNewAdapter(mList);
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore() {
                mPage += 1;
                getData();
            }
        });
        mAdapter.setEmptyView(mEmptyLayout);
        rvNewRank.setAdapter(mAdapter);
    }

    private void getData(){
        mBiz.getMostRichList(mPage,HnMostRichBiz.Constant_Most_Rich);
    }

    protected void refreshFinish() {
        if (mRefresh != null) {
            mRefresh.refreshComplete();
        }
    }

    private void loadMoreFinish(){
        if (mAdapter != null){
            mAdapter.getLoadMoreModule().loadMoreComplete();
        }
    }

    @Override
    public void getInitData() {
        getData();
    }

    @OnClick({R.id.ivBack})
    public void onClick(View view){
        switch (view.getId()){
            case R.id.ivBack:
                finish();
                break;
        }
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mBiz == null || isFinishing()) return;
        setLoadViewState(HnLoadingLayout.Success,mLoadLayout);
        if (mBiz.Most_Rich_List.equals(type)){
            refreshFinish();
            loadMoreFinish();
            HnMostRichModel model = (HnMostRichModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) return;
            if (mPage == 1){
                mList.clear();
            }
            mList.addAll(model.getD().getList());
            if (mAdapter != null){
                mAdapter.notifyDataSetChanged();
            }
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mList.size());
            if (mEmptyLayout != null && mLoadLayout != null){
                HnUiUtils.showEmptyView(mLoadLayout,mAdapter.getData().size(),mAdapter,mEmptyLayout);
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mBiz == null || isFinishing()) return;
        if (mBiz.Most_Rich_List.equals(type)){
            refreshFinish();
            loadMoreFinish();
            HnToastUtils.showCenterToast(msg);
            if (mEmptyLayout != null && mLoadLayout != null){
                HnUiUtils.showEmptyView(mLoadLayout,mAdapter.getData().size(),mAdapter,mEmptyLayout);
            }
        }
    }
}
