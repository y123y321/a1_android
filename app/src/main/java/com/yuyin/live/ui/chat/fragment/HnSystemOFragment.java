package com.yuyin.live.ui.chat.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.RoutePath;
import com.hn.library.Router;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.control.HnUserControl;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.reslibrarytwo.model.HnSystemNotifyModel;
import com.reslibrarytwo.model.HnUserMessageDetailModel;
import com.reslibrarytwo.model.RelationTopModel;
import com.yeyinglove.cheng.extra.ui.relationList.UserHomeRelationItemView;
import com.yuyin.live.R;
import com.yuyin.live.base.fragment.BaseScollFragment;
import com.yuyin.live.biz.HnMessageBiz;
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity;
import com.yuyin.live.ui.account.activity.HnWithdrawLogActivity;
import com.yuyin.live.ui.chat.activity.HnSystemNoticeActivity;
import com.yuyin.live.ui.chat.adapter.HnSystemNoticeAdapter;
import com.yuyin.live.ui.user.activity.HnUploadMineAlbumActivity;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.wall.activity.HnConfessionWallDetailActivity;
import com.yuyin.live.ui.web.HnWebActivity;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

public class HnSystemOFragment extends BaseScollFragment implements BaseRequestStateListener {

    //系统消息
    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private List<HnSystemNotifyModel.DBean.ListBean> mData = new ArrayList<>();
    private HnSystemNoticeAdapter mAdapter;
    private View mEmptyLayout;
    private int mPage = 1;
    private boolean mIsSystemNotice = false;
    private HnMessageBiz mMsgBiz;



    public static HnSystemOFragment newInstance(boolean isSystemNotice) {
        HnSystemOFragment fragment = new HnSystemOFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("isSystemNotice", isSystemNotice);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_systemo;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        mIsSystemNotice = getArguments().getBoolean("isSystemNotice", false);
//        if (!mIsSystemNotice) {
//            setTitle(R.string.system_message);
//        } else {
//            setTitle(R.string.notice_message);
//        }

        mMsgBiz = new HnMessageBiz(mActivity);
        mMsgBiz.setListener(this);
        initListener();
    }

    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            mPage = 1;
            fetchData();
        });
        mRecycler.setBackgroundColor(ContextCompat.getColor(mActivity, R.color.main_color));
        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnSystemNoticeAdapter(mData);
        mRecycler.setHasFixedSize(true);
        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mRecycler.setAdapter(mAdapter);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                fetchData();
            }
        });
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
                if (!TextUtils.isEmpty(mData.get(position).getType())) {
                    switch (mData.get(position).getType()) {
                        case "organization_invite":
                            if (!"C".equals(mData.get(position).getStatus())) return;
                            if (view.getId() == R.id.mTvLeft) {
                                mMsgBiz.rejectOrganization(mData.get(position).getSystem_message_id(), position);
                            } else if (view.getId() == R.id.mTvRight) {
                                mMsgBiz.acceptOrganization(mData.get(position).getSystem_message_id(), position);
                            }
                            break;
                    }
                }
            }
        });

        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (position >= mData.size()) return;
            //'general', 'recharge(充值)', 'withdraw(提现)', 'withdraw_fail(提现失败)', 'report(举报)'
            // 'image_check(相册审核)', 'avatar_check(头像审核)', 'user_number(用户编号)',
            // 'room_number(房间编号)', 'organization_invite(公会邀请)'
            if (!TextUtils.isEmpty(mData.get(position).getType())) {
                switch (mData.get(position).getType()) {
                    case "general":
                        if (!TextUtils.isEmpty(mData.get(position).getTarget_url())) {
                            HnWebActivity.luncher(mActivity, HnAppConfigUtil.getAppName(),
                                    mData.get(position).getTarget_url(), HnWebActivity.Other);
                        }
                        break;
                    case "recharge":
                        openActivity(HnRechargeCoinActivity.class);
                        break;
                    case "withdraw":
                    case "withdraw_fail":
                        openActivity(HnWithdrawLogActivity.class);
                        break;
                    case "report":

                        break;
                    case "image_check":
                        openActivity(HnUploadMineAlbumActivity.class);
                        break;
                    case "organization_invite":
                        HnUserHomeActivity.luncher(mActivity, mData.get(position).getTarget_id());
                        break;
                    case "love_wall":
                        HnConfessionWallDetailActivity.luncher(mActivity, null, mData.get(position).getTarget_url());
                        break;
                }
            }
        });

    }

    @Override
    public void fetchData() {
        mMsgBiz.getSystemNotify(mPage);
    }



    @Override
    public void pullToRefresh() {

    }

    @Override
    public void refreshComplete() {

    }

    @Override
    public View getScrollableView() {
        return null;
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mMsgBiz == null || mActivity == null || mActivity.isFinishing()) return;
        if (mMsgBiz.MessageSystem.equals(type)) {
            refreshFinish();
            HnSystemNotifyModel model = (HnSystemNotifyModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
                showEmptyView();
            } else {
                if (mPage == 1) mData.clear();
                mData.addAll(model.getD().getList());
                mAdapter.notifyDataSetChanged();
                showEmptyView();
            }
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        } else if (mMsgBiz.MessageAcceptOrganization.equals(type)) {
            if (TextUtils.isEmpty(response)) return;
            int pos = Integer.parseInt(response);
            if (pos >= mData.size()) return;
            mData.get(pos).setStatus("Y");
            mAdapter.notifyItemChanged(pos);
            HnToastUtils.showToastShort("您已接受该公会邀请");
        } else if (mMsgBiz.MessageRejectOrganization.equals(type)) {
            if (TextUtils.isEmpty(response)) return;
            int pos = Integer.parseInt(response);
            if (pos >= mData.size()) return;
            mData.get(pos).setStatus("N");
            mAdapter.notifyItemChanged(pos);
            HnToastUtils.showToastShort("您已拒绝该公会邀请");
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mMsgBiz == null || mActivity == null || mActivity.isFinishing()) return;
        if (mMsgBiz.MessageSystem.equals(type)) {

            refreshFinish();
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        }
        HnToastUtils.showToastShort(msg);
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


}
