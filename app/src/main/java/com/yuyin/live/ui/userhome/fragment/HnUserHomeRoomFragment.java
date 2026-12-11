package com.yuyin.live.ui.userhome.fragment;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.listener.OnItemChildLongClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnHomeCateRoomModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.userhome.adapter.HnUserHomeRoomAdapter;
import com.yuyin.live.base.fragment.BaseScollFragment;
import com.yuyin.live.biz.HnHomeBiz;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.track.HnTrackingConstant;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 * Copyright (C) 2016,  All rights reserved.
 * 类描述：用户主页小视频
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnUserHomeRoomFragment extends BaseScollFragment implements BaseRequestStateListener {
    public static final String TAG = "HnUserHomeRoomFragment";
    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoading;


    private View mEmptyLayout;

    private int mPage = 1;

    private String mUid;

    private HnHomeBiz mHomeBiz;
    private HnUserHomeRoomAdapter mAdapter;
    private List<HnHomeCateRoomModel.DBean.ListBean> mData = new ArrayList<>();

    public static HnUserHomeRoomFragment newInstance(String uid) {
        HnUserHomeRoomFragment fragment = new HnUserHomeRoomFragment();
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.common_layout;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        mHomeBiz = new HnHomeBiz(mActivity);
        mHomeBiz.setListener(this);
        mUid = getArguments().getString("id");
        initAdapter();
        setLisenter();
    }

    @Override
    public void fetchData() {
        mHomeBiz.getRoomListData(TtRoomConstans.ROOM_LIST_TYPE_USER, "-1", mUid, null, mPage);
    }


    private void initAdapter() {
        setLoadViewState(HnLoadingLayout.Loading, mLoading);
        mLoading.setOnReloadListener(new HnLoadingLayout.OnReloadListener() {
            @Override
            public void onReload(View v) {
                fetchData();
            }
        });
//        mRecycler.addItemDecoration(new HnSpacesItemDecoration(HnDimenUtil.dp2px(mActivity, 8), false));
        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));

        mAdapter = new HnUserHomeRoomAdapter(false, mData);
        mRecycler.setHasFixedSize(true);
        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mRecycler.setAdapter(mAdapter);
    }

    private void setLisenter() {
        mRefresh.setMode(PtrFrameLayout.Mode.NONE);
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore() {
                mPage += 1;
                fetchData();
            }
        });

        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mData.size()) return;
                switch (view.getId()) {
                    case R.id.mRlClick:
                        HnHomeCateRoomModel.DBean.ListBean bean = mData.get(position);
                        if (TtRoomConstans.ROOM_LIVE.equals(bean.getRoom_category())) {
//                            HnRoomEnterActivity.luncher(mActivity, bean.getRoom_id(), false, bean.getRoom_user_id(),mUid);
                            HnRoomEnterActivity.actionStart(mActivity, HnTrackingConstant.Companion.getENTER_ROOM_USER_HOME_PAGE(), bean.getRoom_id(), false, bean.getRoom_user_id(), mUid);
                        } else {
                            if ("Y".equals(bean.getRoom_open_flg()) || HnUserControl.getInstance().isMe(bean.getRoom_user_id())) {
//                                HnRoomEnterActivity.luncher(mActivity,bean.getRoom_id(),
//                                        "Y".equals(bean.getRoom_auth_flg()) ? true : false,
//                                        bean.getRoom_user_id(),mUid);
                                HnRoomEnterActivity.actionStart(mActivity,
                                        HnTrackingConstant.Companion.getENTER_ROOM_USER_HOME_PAGE(),
                                        bean.getRoom_id(),
                                        "Y".equals(bean.getRoom_auth_flg()) ? true : false,
                                        bean.getRoom_user_id(), mUid);
                            } else {
                                mActivity.setTipDialog(HnUiUtils.getString(R.string.room_is_close), HnTipDialog.Builder.ICON_TYPE_SUCCESS);
                            }
                        }
                        break;
                }
            }
        });
        mAdapter.setOnItemChildLongClickListener(new OnItemChildLongClickListener() {
            @Override
            public boolean onItemChildLongClick(@NonNull BaseQuickAdapter adapter, @NonNull View view, int position) {
                if (position >= mData.size()) return true;
                if (view.getId() == R.id.mRlClick){
                    if (TtRoomConstans.userIsAdmin(mData.get(position).getUser_role_flg()) && HnUserControl.getInstance().isMe(mUid)) {
                        CommDialog.newInstance(getActivity()).setClickListen(new CommDialog.TwoSelDialog() {
                            @Override
                            public void leftClick() {

                            }

                            @Override
                            public void rightClick() {
                                if (position >= mData.size()) return;
                                setRoomAdmin(mData.get(position).getRoom_id(), mUid, "Y", position);
                            }
                        }).setContent("是否取消房间的管理").showDialog();
                    }
                }
                return true;
            }
        });
    }

    public void setRoomAdmin(String room_id, String userId, String state, int pos) {
        HnHashMap param = new HnHashMap();
        param.put("room_id", room_id);
        param.put("to_user_id", userId);
        param.put("remove_flg", state);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_SETADMIN))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (getActivity() == null) return;
                        HnToastUtils.showCenterToast((R.string.have_remove));
                        if (pos >= mData.size()) return;
                        mData.remove(pos);
                        if (mAdapter != null) mAdapter.notifyDataSetChanged();

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (getActivity() == null) return;
                        HnToastUtils.showCenterToast(msg);
                    }
                });
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mHomeBiz == null) return;
        if (mHomeBiz.HomeRoomList.equals(type)) {
            refreshFinish();
            refreshComplete();
            HnHomeCateRoomModel model = (HnHomeCateRoomModel) obj;
//            String s = new Gson().toJson(model);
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
        if (mActivity == null || mHomeBiz == null) return;
        if (mHomeBiz.HomeRoomList.equals(type)) {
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
        setLoadViewState(HnLoadingLayout.Success, mLoading);
        if (mData == null || mData.size() < 1) {
            if (mAdapter != null && mEmptyLayout != null) {
                if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                mAdapter.setEmptyView(mEmptyLayout);
            }
        }
        setNetwork(mLoading);

    }

    protected void refreshFinish() {
        if (mRefresh != null) mRefresh.refreshComplete();
    }


    @Override
    public void onDestroy() {
        super.onDestroy();

    }

    @Override
    public void pullToRefresh() {
        mPage = 1;
        fetchData();
    }

    @Override
    public void refreshComplete() {
        if (mActivity == null) return;
        if (this.getActivity() instanceof HnUserHomeActivity) {
            ((HnUserHomeActivity) (this.getActivity())).refreshComplete();
        }
    }

    @Override
    public View getScrollableView() {
        return mRecycler;
    }

    @Override
    public void gotoTop() {
        super.gotoTop();
        if (mRecycler != null && mData != null && mData.size() > 0) mRecycler.scrollToPosition(0);
    }
}
