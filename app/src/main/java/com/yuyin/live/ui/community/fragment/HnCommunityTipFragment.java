package com.yuyin.live.ui.community.fragment;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnUiUtils;
import com.reslibrarytwo.model.HnCommunityTagsModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnHomeBiz;
import com.yuyin.live.ui.community.activity.HnCommunityTipActivity;
import com.yuyin.live.ui.community.activity.HnCommunityTipAllActivity;
import com.yuyin.live.ui.community.adapter.HnCommunityTipAdapter;

import java.util.ArrayList;

import butterknife.BindView;

/**
 * 动态-话题
 */

public class HnCommunityTipFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {

    @BindView(R.id.recyclerview)
    RecyclerView mRecyclerView;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mPtr;
    @BindView(R.id.loading)
    HnLoadingLayout mLoading;

    private View mEmptyLayout;

    /**
     * 页数
     */
    private int mPage = 1;
    /**
     * 业务逻辑类，处理首页业务
     */
    private HnHomeBiz mHomeBiz;

    /**
     * 热门直播列表适配器
     */
    private HnCommunityTipAdapter mAdapter;


    public static HnCommunityTipFragment getInstance() {
        HnCommunityTipFragment fragment = new HnCommunityTipFragment();
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.bbs_fragment_community_list;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mLoading.setStatus(HnLoadingLayout.Loading);
//        mLoading.setHintTextColor(Color.WHITE);
        mLoading.setEmptyText((R.string.now_no_data_mine_community));
        mLoading.setOnReloadListener(new HnLoadingLayout.OnReloadListener() {
            @Override
            public void onReload(View v) {
                fetchData();
            }
        });
        mHomeBiz = new HnHomeBiz();
        mHomeBiz.setListener(this);
        //初始化适配器
        initAdapter();
        //事件监听
        initEvent();
    }

    @Override
    public void fetchData() {
        mHomeBiz.getCommunityTags("", "");
    }


    /**
     * 初始化适配器
     */
    private void initAdapter() {
        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecyclerView.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
//        mLoadLayout.setHintTextColor(Color.WHITE);
        mLoadLayout.setEmptyText((R.string.now_no_data_mine_community));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);


        mRecyclerView.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnCommunityTipAdapter(new ArrayList<>());
        mRecyclerView.setHasFixedSize(true);
        mRecyclerView.setAdapter(mAdapter);

        View viewFooter=LayoutInflater.from(mActivity).inflate(R.layout.footer_community_more,null);
        viewFooter.findViewById(R.id.mTvLookMore).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                HnCommunityTipAllActivity.Companion.actionStart(mActivity);
            }
        });
        mAdapter.addFooterView(viewFooter);
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                HnCommunityTipActivity.luncher((BaseActivity) getContext(),
                        mAdapter.getItem(position).getShort_posts_tag_id(),
                        mAdapter.getItem(position).getShort_posts_tag_text());
            }
        });
    }

    /**
     * 事件监听
     */
    protected void initEvent() {
        //刷新监听
        mPtr.setMode(PtrFrameLayout.Mode.REFRESH);
        mPtr.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
               fetchData();
            }
        });


    }



    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mHomeBiz == null) return;
        closeRefresh(mPtr);
        if (mHomeBiz.V3_Commnunity_Tag_List == type) {
            HnCommunityTagsModel model = (HnCommunityTagsModel) obj;
            if (model != null && model.getD() != null && model.getD().getList() != null) {
                if (mPage == 1) {
                    mAdapter.setList(model.getD().getList());
                } else {
                    mAdapter.addData(model.getD().getList());
                }
                HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.getDefItemCount());
            }
            setEmpty();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mHomeBiz == null) return;

        if (mHomeBiz.V3_Commnunity_Tag_List == type) {

            closeRefresh(mPtr);
            setEmpty();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.getDefItemCount());
        }
    }

    private void setEmpty() {
        if (mActivity == null) return;
        setLoadViewState(HnLoadingLayout.Success, mLoading);
        if (mAdapter == null || mAdapter.getData().isEmpty()) {
            if (mAdapter != null && mEmptyLayout != null) {
                if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                mAdapter.setEmptyView(mEmptyLayout);
            }
        }
        setNetwork(mLoading);
    }




}
