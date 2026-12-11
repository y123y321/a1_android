package com.yuyin.live.live.fragment.pk;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.hn.library.base.BaseLoadingDialog;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnRoomPkBiz;
import com.yuyin.live.live.adapter.pk.HnLiveRoomReceivePkAdapter;
import com.yuyin.live.live.dialog.pk.HnLiveRoomPkDialog;
import com.yuyin.live.room.model.pk.HnRoomPkReceiveModel;
import com.yuyin.live.room.model.HnAcceptPkInviteModel;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

public class HnLiveReceivePkFragment extends HnViewPagerBaseFragment {

    @BindView(R.id.recyclerview)
    RecyclerView rvSendPkList;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private HnLiveRoomReceivePkAdapter mAdapter;
    private List<HnRoomPkReceiveModel.DBean.ListBean> mData = new ArrayList<>();
    private View mEmptyLayout;
    private String mRoomId = "";
    private HnRoomPkBiz mPkBiz;
    private boolean isFirst=true;

    public static HnLiveReceivePkFragment getInstance(String mRoomId){
        HnLiveReceivePkFragment fragment = new HnLiveReceivePkFragment();
        Bundle bundle = new Bundle();
        bundle.putString("mRoomId",mRoomId);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_room_receive_pk;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (getArguments() != null){
            mRoomId = getArguments().getString("mRoomId");
        }
        initRefresh();
        initRv();
    }

    private void initRefresh() {
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                fetchData();
            }
        });
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            fetchData();
        });
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) rvSendPkList.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText("暂无可pk房间~");
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

    }

    private void initRv() {
        mAdapter = new HnLiveRoomReceivePkAdapter(mData);
        rvSendPkList.setLayoutManager(new LinearLayoutManager(mActivity));
        rvSendPkList.setHasFixedSize(true);
        rvSendPkList.setAdapter(mAdapter);
        mAdapter.setEmptyView(mEmptyLayout);
        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if(position>=mData.size())return;
                switch (view.getId()){
                    case R.id.tvRefruse:
                        mPkBiz.refusePkInvite(mRoomId, mData.get(position).getRoom_pk_invite_id(), new BaseRequestStateListener() {
                            @Override
                            public void requesting() {
                                BaseLoadingDialog.getInstance().showDoing(getActivity(),"",null);
                            }

                            @Override
                            public void requestSuccess(String type, String response, Object obj) {
                                if(getActivity()==null)return;
                                BaseLoadingDialog.getInstance().done();
                                if(position>=mData.size())return;
                                mData.remove(position);
                                mAdapter.notifyDataSetChanged();
                            }

                            @Override
                            public void requestFail(String type, int code, String msg) {
                                if(getActivity()==null)return;
                                BaseLoadingDialog.getInstance().done();
                                HnToastUtils.showCenterToast(msg);
                            }
                        });
                        break;
                    case R.id.tvStart:
                        mPkBiz.acceptPkInvite(mRoomId, mData.get(position).getRoom_pk_invite_id(), new BaseRequestStateListener() {
                            @Override
                            public void requesting() {
                                BaseLoadingDialog.getInstance().showDoing(getActivity(),"",null);
                            }

                            @Override
                            public void requestSuccess(String type, String response, Object obj) {
                                if(getActivity()==null)return;
                                BaseLoadingDialog.getInstance().done();
                                HnAcceptPkInviteModel model= (HnAcceptPkInviteModel) obj;
                                if(model.getD()==null)return;
                                EventBus.getDefault().post(model);
                                if(getParentFragment() instanceof HnLiveRoomPkDialog){
                                    ((HnLiveRoomPkDialog)getParentFragment()).dismissAllowingStateLoss();
                                }
                            }

                            @Override
                            public void requestFail(String type, int code, String msg) {
                                if(getActivity()==null)return;
                                BaseLoadingDialog.getInstance().done();
                                HnToastUtils.showCenterToast(msg);
                            }
                        });
                        break;
                }
            }
        });
    }

    @Override
    public void fetchData() {
        if (mPkBiz == null){
            mPkBiz = new HnRoomPkBiz();
        }
        mPkBiz.getInvitePkList(mRoomId, new BaseRequestStateListener() {
            @Override
            public void requesting() {}
            @Override
            public void requestSuccess(String type, String response, Object obj) {
                if (mPkBiz == null || mActivity == null || mActivity.isFinishing()||mLoadLayout==null){
                    return;
                }
                refreshFinish();
                setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
                HnRoomPkReceiveModel model = (HnRoomPkReceiveModel) obj;
                if (model == null || model.getD() == null || model.getD().getList() == null || model.getD().getList().size() <= 0){
                    return;
                }
                mData.clear();
                mData.addAll(model.getD().getList());
                if (mAdapter != null){
                    mAdapter.notifyDataSetChanged();
                }
            }

            @Override
            public void requestFail(String type, int code, String msg) {
                if (mPkBiz == null || mActivity == null || mActivity.isFinishing()){
                    return;
                }
                if (!TextUtils.isEmpty(msg)){
                    HnToastUtils.showCenterToast(msg);
                }
            }
        });

    }

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if(isVisibleToUser){
            if(isFirst){
                isFirst=false;
                return;
            }
            fetchData();
        }
    }

    protected void refreshFinish() {
        if (mRefresh != null) {
            mRefresh.refreshComplete();
        }
    }
}
