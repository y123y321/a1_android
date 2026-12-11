package com.yuyin.live.ui.wall.fragment;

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
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.reslibrarytwo.model.HnStringModel;
import com.reslibrarytwo.model.HnWallModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.wall.adapter.HnConfessionWallAdapter;
import com.yuyin.live.biz.HnWallBiz;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 * 首页聊天室列表
 */

public class HnConfessionWallCateFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {


    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private List<HnWallModel.DBean.ListBean> mData = new ArrayList<>();
    private HnConfessionWallAdapter mAdapter;
    private View mEmptyLayout;
    private int mPage = 1;
    private HnWallBiz mWallBiz;
    private String mType;

    public static HnConfessionWallCateFragment newInstance() {
        HnConfessionWallCateFragment fragment = new HnConfessionWallCateFragment();
        return fragment;
    }


    @Override
    public int getContentViewId() {
        return R.layout.common_layout;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mType = getArguments().getString("type");

        mWallBiz = new HnWallBiz(mActivity);
        mWallBiz.setListener(this);
        initListener();
    }

    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            mPage = 1;
            fetchData();
        });
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                fetchData();
            }
        });
        mRecycler.setHasFixedSize(true);
        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL,false));
        mAdapter = new HnConfessionWallAdapter(mData);


        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        switch (mType){
            case HnWallBiz.Wall_MyGet:
                mLoadLayout.setEmptyText("还没有人给您表白哦\n快去@Ta吧");
                break;
            case HnWallBiz.Wall_MySend:
                mLoadLayout.setEmptyText("您还没有像人表白哦\n赠送表白礼物给TA\n即可在表白墙展示心意");
                break;
            default:
                mLoadLayout.setEmptyText("还没有人表白哦\n赠送表白礼物给TA\n即可在表白墙展示心意");
                break;
        }
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mRecycler.setAdapter(mAdapter);
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            mPage += 1;
            fetchData();
        });
        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mData.size()) return;
                switch (view.getId()){
                    case R.id.mTvLike:
                        mWallBiz.getWallLike(mData.get(position).getLove_wall_id(),mData.get(position).getMy_like_flg(),position);
                        break;
                }
            }
        });

    }

    @Override
    public void fetchData() {
        if (mWallBiz != null) mWallBiz.getWallData(mPage,mType);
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
        if (mActivity == null || mWallBiz == null) return;
        if (mWallBiz.WallData.equals(type)) {
            refreshFinish();
            HnWallModel model = (HnWallModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
            } else {
                if (mPage == 1) mData.clear();
                mData.addAll(model.getD().getList());
                mAdapter.notifyDataSetChanged();
            }
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        }else if(mWallBiz.WallLike.equals(type)){
            HnStringModel model= (HnStringModel) obj;
            int pos=Integer.parseInt(response);
            if(pos>=mData.size())return;
            mData.get(pos).setMy_like_flg("Y".equals(mData.get(pos).getMy_like_flg())?"N":"Y");
            mData.get(pos).setLove_wall_like_number(model.getD().getLove_wall_like_number());
            mAdapter.notifyItemChanged(pos);
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mWallBiz == null) return;
        if (mWallBiz.WallData.equals(type)) {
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
