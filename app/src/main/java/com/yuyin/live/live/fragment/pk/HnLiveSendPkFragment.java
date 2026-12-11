package com.yuyin.live.live.fragment.pk;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnRoomPkBiz;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.live.HnLiveRoomPkSearchActivity;
import com.yuyin.live.live.adapter.pk.HnLiveRoomSendPkAdapter;
import com.yuyin.live.room.model.pk.HnRoomPkModel;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

public class HnLiveSendPkFragment extends HnViewPagerBaseFragment {

    @BindView(R.id.recyclerview)
    RecyclerView rvSendPkList;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;
    @BindView(R.id.tvSearch)
    TextView tvSearch;

    private HnLiveRoomSendPkAdapter mAdapter;
    private List<HnRoomPkModel.DBean.ListBean> mData = new ArrayList<>();
    private View mEmptyLayout;
    private HnRoomPkBiz mPkBiz;
    private String mRoomId = "";
    private int height;
    public static String Rule = "";

    public static HnLiveSendPkFragment getInstance(String mRoomId, int height){
        HnLiveSendPkFragment fragment = new HnLiveSendPkFragment();
        Bundle bundle = new Bundle();
        bundle.putString("mRoomId",mRoomId);
        bundle.putInt("height",height);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_room_send_pk;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (getArguments() != null){
            mRoomId = getArguments().getString("mRoomId");
            height = getArguments().getInt("height");
        }
        initRefresh();
        initRv();
        ExtKt.onClick(tvSearch, 1000, new Function1<TextView, Unit>() {
            @Override
            public Unit invoke(TextView textView) {
                if (mActivity != null){
                    HnLiveRoomPkSearchActivity.Companion.actionStart(mActivity,mRoomId,height);
                }
                return null;
            }
        });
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
        mAdapter = new HnLiveRoomSendPkAdapter(mData);
        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                switch (view.getId()){
                    case R.id.tvInvite:
                        sendPkInvite(position,mAdapter.getData().get(position));
                        break;
                }
            }
        });
        rvSendPkList.setLayoutManager(new LinearLayoutManager(mActivity));
        rvSendPkList.setHasFixedSize(true);
        rvSendPkList.setAdapter(mAdapter);
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.setEmptyView(mEmptyLayout);
    }

    private void sendPkInvite(int position, HnRoomPkModel.DBean.ListBean listBean){
        if (listBean == null) return;
        if (mPkBiz == null){
            mPkBiz = new HnRoomPkBiz();
        }
        mPkBiz.sendPkInvite(mRoomId, listBean.getRoom_id(), HnRoomPkBiz.PK_INVITE_CATEGORY_RANDOM, new BaseRequestStateListener() {
            @Override
            public void requesting() { }
            @Override
            public void requestSuccess(String type, String response, Object obj) {
                if (mPkBiz == null || mActivity == null || mActivity.isFinishing()) {
                    return;
                }
                try {
                    listBean.setIn_invite_flg("Y");
                    if (mAdapter != null){
                        mAdapter.notifyItemChanged(position);
                    }
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
            @Override
            public void requestFail(String type, int code, String msg) {
                if (mPkBiz == null || mActivity == null || mActivity.isFinishing()) {
                    return;
                }
                if (!TextUtils.isEmpty(msg)){
                    HnToastUtils.showCenterToast(msg);
                }
            }
        });
    }

    @Override
    public void fetchData() {
        if (mPkBiz == null){
            mPkBiz = new HnRoomPkBiz();
        }
        mPkBiz.getRandomPkList(mRoomId, new BaseRequestStateListener() {
            @Override
            public void requesting() { }
            @Override
            public void requestSuccess(String type, String response, Object obj) {
                if (mPkBiz == null || mActivity == null || mActivity.isFinishing()) {
                    return;
                }
                refreshFinish();
                setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
                HnRoomPkModel model = (HnRoomPkModel) obj;
                if (model == null || model.getD() == null )return;
                if (!TextUtils.isEmpty(model.getD().getRule())){
                    Rule = model.getD().getRule_image();
                }

                if ( model.getD().getList() == null || model.getD().getList().size() <= 0){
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
                if (mPkBiz == null || mActivity == null || mActivity.isFinishing()) return;
                refreshFinish();
                setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
            }
        });
    }

    protected void refreshFinish() {
        if (mRefresh != null) {
            mRefresh.refreshComplete();
        }
    }
}
