package com.yuyin.live.ui.chat.fragment;

import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;


import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.config.HnConstants;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnColorfulNicknameUtil;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.reslibrarytwo.bean.HnImMessageBean;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.HnFollowMsgModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.chat.adapter.HnFollowMsgAdapter;
import com.yuyin.live.biz.HnMessageBiz;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 */

public class HnFollowMsgFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {
    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private List<HnFollowMsgModel.DBean.ListBean> mData = new ArrayList<>();
    private HnFollowMsgAdapter mAdapter;
    private View mEmptyLayout;
    private int mPage = 1;
    private HnMessageBiz mMsgBiz;

    public static HnFollowMsgFragment getInstance() {
        HnFollowMsgFragment f = new HnFollowMsgFragment();
        return f;
    }

    @Override
    public int getContentViewId() {
        return R.layout.common_layout;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        mMsgBiz = new HnMessageBiz(mActivity);
        mMsgBiz.setListener(this);
        initListener();
    }

    @Override
    public void fetchData() {
        mMsgBiz.getFollowMessage(mPage);
    }

    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            mPage = 1;
            fetchData();
        });
        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnFollowMsgAdapter(mData);
        mRecycler.setHasFixedSize(true);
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
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                fetchData();
            }
        });
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (position >= mData.size()) return;
            HnUserHomeActivity.luncher(mActivity, mData.get(position).getUser_id());
        });

    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mMsgBiz == null || mActivity == null) return;
        if (mMsgBiz.MessageFollow.equals(type)) {
            refreshFinish();
            HnFollowMsgModel model = (HnFollowMsgModel) obj;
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
        if (mMsgBiz == null || mActivity == null) return;
        if (mMsgBiz.MessageFollow.equals(type)) {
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

    @Subscribe(threadMode = ThreadMode.MAIN)
    public synchronized void newMessage(EventBusBean event) {
        if (HnConstants.EventBus.Msg_Notification_Msg.equals(event.getType())) {
            HnImMessageBean messageBean = (HnImMessageBean) event.getObj();
            HnFollowMsgModel.DBean.ListBean bean = new HnFollowMsgModel.DBean.ListBean();
            bean.setTitle(messageBean.getData().getTitle());
            bean.setContent(messageBean.getData().getContent());
            bean.setTarget_url(messageBean.getData().getTarget_url());
            bean.setType(messageBean.getData().getType());
            bean.setUpdate_time(messageBean.getData().getCreate_time());

            bean.setUser_avatar(messageBean.getData().getUser_avatar());
            bean.setUser_id(messageBean.getData().getUser_id());
            bean.setUser_nickname(messageBean.getData().getUser_nickname());

            mData.add(0, bean);
            if (mAdapter != null)
                mAdapter.notifyDataSetChanged();
            showEmptyView();
            mRecycler.scrollToPosition(0);
            HnToastUtils.showToastShort(HnColorfulNicknameUtil.buildNicknameInText(
                    bean.getUser_nickname() + "刚刚关注了您哦~",
                    bean.getUser_nickname(), bean.getUser_colorful_nickname()));
        }

    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }
}
