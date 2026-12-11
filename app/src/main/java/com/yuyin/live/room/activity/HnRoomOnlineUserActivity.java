package com.yuyin.live.room.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler2;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnRoomBiz;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.adapter.HnRoomUserNoSeatAdapter;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;
import com.yuyin.live.room.model.TtRoomOnlineUserModel;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 */

public class HnRoomOnlineUserActivity extends BaseActivity implements BaseRequestStateListener {

    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mRefresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.mLoading)
    HnLoadingLayout mLoadLayout;

    private View mEmptyLayout;
    private HnRoomUserNoSeatAdapter mAdapter;
    private List<TtRoomOnlineUserModel.DBean.OnlineUserBean> mData = new ArrayList<>();
    private int mPage = 1;
    private String mRoomId;
    private TtEnterRoomMessageModel.DBean mRoomBean;
    private HnRoomBiz mRoomBiz;
    private boolean isShowHost = false;


    @Override
    public int getContentViewId() {
        return R.layout.activity_room_online_user;
    }

    public static void luncher(Activity activity, String roomId, TtEnterRoomMessageModel.DBean bean, int seat) {
        activity.startActivity(new Intent(activity, HnRoomOnlineUserActivity.class)
                .putExtra("roomId", roomId)
                .putExtra("bean", bean).putExtra("seat", seat));
    }

    public static void luncher(Activity activity, String roomId, TtEnterRoomMessageModel.DBean bean, int seat,boolean isShowHost) {
        activity.startActivity(new Intent(activity, HnRoomOnlineUserActivity.class)
                .putExtra("roomId", roomId)
                .putExtra("bean", bean)
                .putExtra("seat", seat)
                .putExtra("isShowHost",isShowHost));
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle("在线用户");
        setShowBack(true);
        mRoomId = getIntent().getStringExtra("roomId");
        mRoomBean =  getIntent().getParcelableExtra("bean");
        isShowHost =  getIntent().getBooleanExtra("isShowHost",true);
        mRoomBiz = new HnRoomBiz(this);
        mRoomBiz.setListener(this);
        initListener();
    }

    @Override
    public void getInitData() {
        mRoomBiz.getRoomOnlineUser(mRoomId, mPage);
    }

    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.BOTH);
        mRefresh.setPtrHandler(new PtrDefaultHandler2() {
            @Override
            public void onLoadMoreBegin(PtrFrameLayout frame) {
                mPage += 1;
                getInitData();
            }

            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                getInitData();
            }
        });
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(new HnLoadingLayout.OnReloadListener() {
            @Override
            public void onReload(View v) {
                mPage = 1;
                getInitData();
            }
        });
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnRoomUserNoSeatAdapter(mData);


        /**空数据*/
        mEmptyLayout = LayoutInflater.from(this).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mRecycler.setAdapter(mAdapter);

        /*mAdapter.setLoadMoreView(new CustomLoadMoreView());
        mAdapter.setPreLoadNumber(6);
        mAdapter.setOnLoadMoreListener(new BaseQuickAdapter.RequestLoadMoreListener() {
            @Override
            public void onLoadMoreRequested() {

            }
        }, mRecycler);*/
        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mData.size()) return;
                switch (view.getId()) {
                    case R.id.mIvHead:

                        break;
                    case R.id.mRlClick:
                        if ("Y".equals(mData.get(position).getRoom_seat_flg())) {
                            HnToastUtils.showCenterToast(  "Ta已在麦上");
                            return;
                        }
                        mRoomBiz.setRoomInviteUserMic(mRoomId, mData.get(position).getUser_id(), getIntent().getIntExtra("seat",-1), position);
                        break;
                }
            }
        });

    }

    @Override
    public void requesting() {
        showDoing("", null);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mRoomBiz == null) return;
        done();
        if (mRoomBiz.RoomOnlineUser.equals(type)) {
            refreshFinish();
            setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
            TtRoomOnlineUserModel model = (TtRoomOnlineUserModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
                showEmptyView();
            } else {
                if (mPage == 1) {
                    mData.clear();
                    if (isShowHost){
                        if (model.getD().getRoom_owner_info() != null && "Y".equals(model.getD().getRoom_owner_info().getUser_on_room_flg())) {
                            model.getD().getRoom_owner_info().setUser_role_flg(TtRoomConstans.ROOM_ROLE_OWNER);
                            mData.add(model.getD().getRoom_owner_info());
                        }
                    }
                }
                mData.addAll(model.getD().getList());
                mAdapter.notifyDataSetChanged();
                showEmptyView();
            }
//            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        } else if (mRoomBiz.RoomHostInviteUserMic.equals(type)) {
            setTipDialog("邀请成功，等待接受", HnTipDialog.Builder.ICON_TYPE_SUCCESS, new OnTipDismissListener() {
                @Override
                public void onTipDisMiss() {
                    if (isFinishing()) return;
                    finish();
                }
            });
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        done();
        if (isFinishing() || mRoomBiz == null) return;
        if (mRoomBiz.RoomOnlineUser.equals(type)) {
            refreshFinish();
            showEmptyView();
//            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        } else {
            HnToastUtils.showCenterToast( msg);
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
}
