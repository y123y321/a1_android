package com.yuyin.live.ui.skill.fragment;

import android.os.Bundle;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.rance.chatui.util.MediaManager;
import com.reslibrarytwo.model.HnSkillUserListModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.skill.activity.HnSkillShareActivity;
import com.yuyin.live.ui.skill.adapter.HnSkillCateUserAdapter;
import com.yuyin.live.base.fragment.BaseScollFragment;
import com.yuyin.live.biz.HnSkillBiz;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 * 首页聊天室列表
 */

public class HnSkillCateFragment extends BaseScollFragment implements BaseRequestStateListener {


    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private List<HnSkillUserListModel.DBean.ListBean> mData = new ArrayList<>();
    private HnSkillCateUserAdapter mAdapter;
    private View mEmptyLayout;
    private int mPage = 1;
    private HnSkillBiz mSkillBiz;
    private String mTypeId;

    private String sort, sex;
    private int min = -1, max = -1;

    public static HnSkillCateFragment newInstance(String id) {
        Bundle bundle = new Bundle();
        HnSkillCateFragment fragment = new HnSkillCateFragment();
        bundle.putString("id", id);
        fragment.setArguments(bundle);
        return fragment;
    }


    @Override
    public int getContentViewId() {
        return R.layout.common_layout;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mTypeId = getArguments().getString("id");

        mSkillBiz = new HnSkillBiz(mActivity);
        mSkillBiz.setListener(this);
        initListener();
    }

    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.NONE);
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            mPage = 1;
            fetchData();
        });
        mRecycler.setHasFixedSize(true);
        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL,false));
//        mAdapter = new HnSkillCateUserAdapter(mData);

        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mRecycler.setAdapter(mAdapter);
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            mPage += 1;
            fetchData();
        });


    }

    @Override
    public void fetchData() {
        if (mSkillBiz != null) {
//            mSkillBiz.getSkillUserList(mTypeId, mPage);
            mSkillBiz.getSkillUserList(mTypeId, mPage,
                    sort,
                    sex,
                    min,
                    max);
        }
    }

    public void filterData(String sex,String sort,int min,int max){
        if (mSkillBiz != null){
            this.sex = sex;
            this.sort = sort;
            this.min = min;
            this.max = max;
            mSkillBiz.getSkillUserList(mTypeId, mPage,
                    sort,
                    sex,
                    min,
                    max);
        }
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
        if (this.getActivity() instanceof HnSkillShareActivity) {
            ((HnSkillShareActivity) (this.getActivity())).refreshComplete();
        }
    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mSkillBiz == null) return;
        if (mSkillBiz.SkillUserList.equals(type)) {
            refreshFinish();
            refreshComplete();
            HnSkillUserListModel model = (HnSkillUserListModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {

            } else {
                if (mPage == 1) mData.clear();
                mData.addAll(model.getD().getList());
                mAdapter.notifyDataSetChanged();
            }

            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mSkillBiz == null) return;
        if (mSkillBiz.SkillUserList.equals(type)) {
            refreshFinish();
            refreshComplete();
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
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (!isVisibleToUser) {
            stopVoicePlay();
        }
    }



    @Override
    public void onPause() {
        super.onPause();
        stopVoicePlay();
    }

    private void stopVoicePlay() {
        MediaManager.pause();
        HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
        MediaManager.release();
        if (mAdapter != null) mAdapter.setPlayingStop();

    }

    @Override
    public void gotoTop() {
        super.gotoTop();
        if(mRecycler!=null&&mData.size()>0)mRecycler.smoothScrollToPosition(0);
    }
}
