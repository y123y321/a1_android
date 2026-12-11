package com.yuyin.live.room.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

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
import com.reslibrarytwo.model.HnRoomFriendModel;
import com.reslibrarytwo.model.HnStringModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.biz.HnAppFriendBiz;
import com.yuyin.live.room.adapter.HnRoomFriendAdapter;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 */

public class HnRoomFriendActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private List<HnRoomFriendModel.DBean.ListBean> mData = new ArrayList<>();
    private HnRoomFriendAdapter mAdapter;
    private View mEmptyLayout;
    private int mPage = 1;

    private HnAppFriendBiz mFriendBiz;


    public static void luncher(Activity activity, String roomId) {
        activity.startActivity(new Intent(activity, HnRoomFriendActivity.class).putExtra("roomId", roomId));
    }

    @Override
    public int getContentViewId() {
        return R.layout.common_layout;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowBack(true);
        setTitle(R.string.private_chat_friend);
        setShowSubTitle(false);
        mSubtitle.setText(R.string.one_key_invite);
        mSubtitle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (mData.size() == 0) return;
                mFriendBiz.sendInviteFriend(true, null, -1);
            }
        });

        mFriendBiz = new HnAppFriendBiz(this);
        mFriendBiz.setListener(this);
        initListener();
    }

    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                getInitData();
            }
        });
        mLoadLayout.setOnReloadListener(v -> {
            mPage = 1;
            getInitData();
        });
        mRecycler.setHasFixedSize(true);
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnRoomFriendAdapter(mData);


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
        mAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            if (position >= mData.size()) return;
            switch (view.getId()) {
                case R.id.mIvHead:
                    HnUserHomeActivity.luncher(HnRoomFriendActivity.this, mData.get(position).getUser_id());
                    break;
                case R.id.mTvInvite:

                    mFriendBiz.sendInviteFriend(false, mData.get(position).getUser_id(), position);
                    break;
            }
        });

    }

    @Override
    public void getInitData() {
        mFriendBiz.getFriendList(mPage);
    }

    @Override
    public void requesting() {
        showDoing("", null);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mFriendBiz == null) return;
        done();
        if (mFriendBiz.FriendList.equals(type)) {
            refreshFinish();
            HnRoomFriendModel model = (HnRoomFriendModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
                showEmptyView();
            } else {
                if (mPage == 1) mData.clear();
                mData.addAll(model.getD().getList());
                mAdapter.notifyDataSetChanged();
                showEmptyView();
            }
            HnUiUtils.setRefreshMode(mAdapter, mPage, 60, mData.size());
        } else if (mFriendBiz.FriendInvite.equals(type)) {
            HnStringModel model = (HnStringModel) obj;
            if (model.getD().isAll()) {
                mPage = 1;
                getInitData();
            } else {
                int pos = Integer.parseInt(response);
                if (pos >= mData.size()) return;
                mData.get(pos).setInvite_count_down(model.getD().getInvite_count_down());
                mData.get(pos).setInvite_flg("N");
                if (mAdapter != null) mAdapter.notifyItemChanged(pos);
            }

        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mFriendBiz == null) return;
        done();
        if (mFriendBiz.FriendList.equals(type)) {
            refreshFinish();
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 60, mData.size());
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
            setShowSubTitle(false);
        } else {
            setShowSubTitle(true);
        }
        setNetwork(mLoadLayout);

    }

    protected void refreshFinish() {
        if (mRefresh != null) mRefresh.refreshComplete();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
    }
}
