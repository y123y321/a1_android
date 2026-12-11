package com.yuyin.live.ui.user.activity;

import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.chad.library.adapter.base.listener.OnLoadMoreListener;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.HnHomeCateRoomModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.adapter.HnUserHomeRoomAdapter;
import com.yuyin.live.biz.HnHomeBiz;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 * 房间收藏
 */

public class HnRoomCollectActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private List<HnHomeCateRoomModel.DBean.ListBean> mData = new ArrayList<>();
    private HnUserHomeRoomAdapter mAdapter;
    private View mEmptyLayout;
    private int mPage = 1;
    private HnHomeBiz mHomeBiz;

    @Override
    public int getContentViewId() {
        return R.layout.common_layout;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        setTitle(R.string.my_collect);
        setShowBack(true);
        mHomeBiz = new HnHomeBiz(this);
        mHomeBiz.setListener(this);
        initListener();

    }

    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        mRefresh.disableWhenHorizontalMove(true);
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(new HnLoadingLayout.OnReloadListener() {
            @Override
            public void onReload(View v) {
                mPage = 1;
                getInitData();
            }
        });
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnUserHomeRoomAdapter(true,mData);
        /**空数据*/
        mEmptyLayout = LayoutInflater.from(this).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mRecycler.setAdapter(mAdapter);

        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore() {
                mPage += 1;
                getInitData();
            }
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
                case R.id.mTvDelete:
                    HnUserControl.getInstance().setCollectRoom("Y", mData.get(position).getRoom_id(), new HnUserControl.OnUserFollowListener() {
                        @Override
                        public void onSuccess(String uid, String state, Object response) {
                            if (isFinishing()) return;
                            if(position>=mData.size())return;
                            mData.remove(position);
                            mAdapter.notifyDataSetChanged();
                        }

                        @Override
                        public void onError(int errCode, String msg) {
                            HnToastUtils.showCenterToast(  msg);
                        }
                    });


                    break;
                case R.id.mRlClick:
                    if ("Y".equals(mData.get(position).getRoom_open_flg())||HnUserControl.getInstance().isMe(mData.get(position).getRoom_user_id())) {
                        HnRoomEnterActivity.luncher(HnRoomCollectActivity.this, mData.get(position).getRoom_id(),
                                "Y".equals(mData.get(position).getRoom_auth_flg()) ? true : false,
                                mData.get(position).getRoom_user_id(),null);
                    } else {
                        setTipDialog(HnUiUtils.getString(R.string.room_is_close), HnTipDialog.Builder.ICON_TYPE_SUCCESS);
                    }
                    break;
            }
        });
    }


    @Override
    public synchronized void getInitData() {
        mHomeBiz.getRoomListData(TtRoomConstans.ROOM_LIST_TYPE_COLLECT, "-1", null, null, mPage);
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mHomeBiz == null) return;
        if (mHomeBiz.HomeRoomList.equals(type)) {
            refreshFinish();
            HnHomeCateRoomModel model = (HnHomeCateRoomModel) obj;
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
        if (isFinishing() || mHomeBiz == null) return;
        if (mHomeBiz.HomeRoomList.equals(type)) {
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
    public void collectRoom(EventBusBean event) {
        if (HnConstants.RoomImMsg.Collect_Room_State.equals(event.getType())) {
            TtEnterRoomMessageModel.DBean bean = (TtEnterRoomMessageModel.DBean) event.getObj();
            if (0 == event.getPos()) {
                for (int i = mData.size() - 1; i >= 0; i--) {
                    if (bean.getRoom_id().equals(mData.get(i).getRoom_id())) {
                        mData.remove(i);
                        break;
                    }
                }
            } else {
                HnHomeCateRoomModel.DBean.ListBean listBean = new HnHomeCateRoomModel.DBean.ListBean();
                listBean.setRoom_id(bean.getRoom_id());
                listBean.setRoom_number(bean.getRoom_number());
                listBean.setRoom_name(bean.getRoom_name());
                listBean.setRoom_cover(bean.getRoom_cover());
                listBean.setRoom_auth_flg("N");
                listBean.setRoom_open_flg("Y");
                listBean.setUser_role_flg(bean.getUser_role_flg());
                listBean.setRoom_user_id(bean.getRoom_owner_info().getUser_id());
                mData.add(listBean);
            }
            if (mAdapter != null) mAdapter.notifyDataSetChanged();
            showEmptyView();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Override
    protected void onResume() {
        super.onResume();
        random = HnTracking.INSTANCE.getRandomStr();
        HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getMINE_COLLECT(),random);
    }

    @Override
    protected void onPause() {
        super.onPause();
        HnTracking.INSTANCE.onPageEnd(HnTrackingConstant.Companion.getMINE_COLLECT(),random);
    }
}
