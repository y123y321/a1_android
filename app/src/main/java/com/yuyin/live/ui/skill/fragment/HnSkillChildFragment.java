package com.yuyin.live.ui.skill.fragment;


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
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.reslibrarytwo.model.HnSkillUserListModel;
import com.yuyin.live.R;
import com.yuyin.live.base.fragment.BaseScollFragment;
import com.yuyin.live.biz.HnSkillBiz;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.ui.home.fragment.HnHomeSkillFragment;
import com.yuyin.live.ui.skill.adapter.HnSkillUserChildAdapter;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;

import java.util.ArrayList;

import butterknife.BindView;

public class HnSkillChildFragment extends BaseScollFragment implements BaseRequestStateListener {

    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;

    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private HnSkillBiz mSkillBiz;
    private HnSkillUserChildAdapter mAdapter;
    private View mEmptyLayout;
    private String mCateId;
    private int mPage = 1;
//    private String mSelectLv = "0", mSelectSex = HnConstants.ALLSEX, mSelectOther = HnConstants.ALLSEX;

    public static HnSkillChildFragment newInstance(String cateId) {
        Bundle args = new Bundle();
        args.putString("id", cateId);
        HnSkillChildFragment fragment = new HnSkillChildFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_skill_layout;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mCateId = getArguments().getString("id");
        mSkillBiz = new HnSkillBiz(mActivity);
        mSkillBiz.setListener(this);
        initListener();
    }

    @Override
    public void fetchData() {
        if (mSkillBiz == null) return;
        mSkillBiz.getSkillUserList(mCateId, mPage, "", "", "", -1, -1, "N");

    }

    protected void refreshFinish() {
        if (mRefresh != null) mRefresh.refreshComplete();
        refreshComplete();
    }

    private void initListener() {

        mRefresh.setMode(PtrFrameLayout.Mode.NONE);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                fetchData();
            }
        });

        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            mPage = 1;
            fetchData();
        });


        mRecycler.setHasFixedSize(true);
        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL,false));
        mAdapter = new HnSkillUserChildAdapter(new ArrayList<>());
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            mPage += 1;
            fetchData();
        });

        mRecycler.setAdapter(mAdapter);

        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
//        mLoadLayout.setHintTextColor(Color.WHITE);
        mLoadLayout.setEmptyImage(R.drawable.icon_def_empty).setEmptyText(R.string.now_no_data);
        mLoadLayout.setStatus(HnLoadingLayout.Empty);
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if(position>= mAdapter.getDefItemCount())return;
                if (mAdapter.getItem(position).userInRoom()) {
                    HnRoomEnterActivity.luncher(getContext(), mAdapter.getItem(position).getUser_enter_room_id(), false, "", mAdapter.getItem(position).getUser_id());

                    return;
                }
                HnUserHomeActivity.luncher(getContext(), mAdapter.getItem(position).getUser_id(), mAdapter.getItem(position).getTechnician_id());
            }
        });
    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mActivity.isFinishing() || mSkillBiz == null) return;
        if (mSkillBiz.SkillUserList.equals(type)) {
            refreshFinish();
            HnSkillUserListModel model = (HnSkillUserListModel) obj;

            if (model != null && model.getD().getList() != null && model.getD().getList().size() > 0) {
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


    public synchronized void showEmptyView() {
        if (mActivity.isFinishing() || mLoadLayout == null) return;
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        if (mAdapter.getDefItemCount() < 1) {
            if (mAdapter != null && mEmptyLayout != null) {
                if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                mAdapter.setEmptyView(mEmptyLayout);
            }
        }
        setNetwork(mLoadLayout);
    }


    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mSkillBiz == null) return;
        HnToastUtils.showCenterToast(msg);
        if (mSkillBiz.SkillUserList.equals(type)) {
            refreshFinish();
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.getDefItemCount());
        }
    }

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (!isVisibleToUser) {
            stopPlayingVoice();
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        stopPlayingVoice();
    }


    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (hidden) stopPlayingVoice();
    }

    public void stopPlayingVoice() {
        if (mAdapter != null) {
            mAdapter.setPlayingStop();
        }
    }

    /**
     * 技能选择更新
     */
    @Override
    public void updateData(String gender, String lv, String other) {
//        skillSelect = true;
//        mPage = 1;
//        mSelectLv = lv;
//        mSelectSex = gender;
//        mSelectOther = other;
//        fetchData();
    }

    @Override
    public void pullToRefresh() {
        mPage = 1;
        fetchData();
    }

    @Override
    public void refreshComplete() {
        if (mActivity == null) return;
        if (getParentFragment() != null && this.getParentFragment() instanceof HnHomeSkillFragment) {
            ((HnHomeSkillFragment) (this.getParentFragment())).refreshComplete();
        }
    }

    @Override
    public View getScrollableView() {
        return mRecycler;
    }
}
