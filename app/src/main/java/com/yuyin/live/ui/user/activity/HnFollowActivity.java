package com.yuyin.live.ui.user.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;


import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.control.HnUserControl;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.reslibrarytwo.model.HnFollowModel;
import com.reslibrarytwo.model.HnUserListModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.user.adapter.HnFollowAdapter;
import com.yuyin.live.biz.HnUserBiz;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 */

public class HnFollowActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private List<HnUserListModel.DBean.ListBean> mData = new ArrayList<>();
    private HnFollowAdapter mAdapter;
    private View mEmptyLayout;
    private int mPage = 1;
    private HnUserBiz mUserBiz;
    private String mUserId;

    public static void luncher(Activity activity, String mUserId) {
        activity.startActivity(new Intent(activity, HnFollowActivity.class).putExtra("userId", mUserId));
    }

    @Override
    public int getContentViewId() {
        return R.layout.common_layout;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        mUserId = getIntent().getStringExtra("userId");
        setMainColorTitleBar();
        setShowTitleBar(true);
        setShowBack(true);
        setTitle(HnUserControl.getInstance().isMe(mUserId) ? HnUiUtils.getString(R.string.follow) : "Ta的" + HnUiUtils.getString(R.string.follow));
        mUserBiz = new HnUserBiz(this);
        mUserBiz.setListener(this);
        if (mLoadLayout != null){
            mLoadLayout.setBackgroundColor(ContextCompat.getColor(this,R.color.main_line_bg));
        }
        initListener();
    }

    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            mPage = 1;
            getInitData();
        });
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnFollowAdapter(mData);
        mRecycler.setHasFixedSize(true);
        /**空数据*/
        mEmptyLayout = LayoutInflater.from(this).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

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
        mAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            if (position >= mData.size()) return;
            switch (view.getId()) {
                case R.id.mIvHead:
                    HnUserHomeActivity.luncher(HnFollowActivity.this, mData.get(position).getUser_id());
                    break;
                case R.id.mTvFollow:
                    HnUserControl.getInstance().setFollowState(mData.get(position).getUser_id(), mData.get(position).getUser_follow_flg(), new HnUserControl.OnUserFollowListener() {
                        @Override
                        public void onSuccess(String uid, String state, Object obj) {
                            if (isFinishing() || !mData.get(position).getUser_id().equals(uid))
                                return;
                            if ("Y".equals(state)) {
                                mData.get(position).setUser_follow_flg("N");
                            } else {
                                mData.get(position).setUser_follow_flg("Y");
                            }
                            if (mAdapter != null) mAdapter.notifyItemChanged(position);
                            if ("N".equals(state)) {
                                HnFollowModel model = (HnFollowModel) obj;
                                HnUserControl.getInstance().setCollectRoom(HnFollowActivity.this, model.getD().getRoom_collect_flg(), model.getD().getRoom_id());
                            }
                        }

                        @Override
                        public void onError(int errCode, String msg) {
                            if (isFinishing()) return;
                            HnToastUtils.showCenterToast(  msg);
                        }
                    });
                    break;
            }
        });

    }

    @Override
    public void getInitData() {
        mUserBiz.getUserList(mUserBiz.UserLocationFollow, null, mPage, null, mUserId);
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mUserBiz == null || isFinishing()) return;
        if (mUserBiz.UserList.equals(type)) {
            refreshFinish();
            HnUserListModel model = (HnUserListModel) obj;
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
        if (mUserBiz == null || isFinishing()) return;
        if (mUserBiz.UserList.equals(type)) {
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

    @Override
    protected void onResume() {
        super.onResume();
        random = HnTracking.INSTANCE.getRandomStr();
        HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getMINE_FOLLOW(),random);
    }

    @Override
    protected void onPause() {
        super.onPause();
        HnTracking.INSTANCE.onPageEnd(HnTrackingConstant.Companion.getMINE_FOLLOW(),random);
    }
}
