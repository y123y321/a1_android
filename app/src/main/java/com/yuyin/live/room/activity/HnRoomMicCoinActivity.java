package com.yuyin.live.room.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.reslibrarytwo.model.HnRoomMicCoinModel;
import com.reslibrarytwo.model.TtUserMessageDialogModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnRoomBiz;
import com.yuyin.live.room.adapter.HnRoomMicCoinAdapter;
import com.yuyin.live.room.dialog.HnRoomUserMsgDialog;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 */

public class HnRoomMicCoinActivity extends BaseActivity implements BaseRequestStateListener {

    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private List<HnRoomMicCoinModel.DBean.ListBean> mData = new ArrayList<>();
    private HnRoomMicCoinAdapter mAdapter;
    private View mEmptyLayout;
    private HnRoomBiz mRoomBiz;
    private String mRoomId;

    public static void luncher(Activity activity, String roomId) {
        activity.startActivity(new Intent(activity, HnRoomMicCoinActivity.class)
                .putExtra("roomId", roomId)
        );
    }

    @Override
    public int getContentViewId() {
        return R.layout.common_layout;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle(R.string.mic_coin);
        setShowBack(true);
        mRoomId = getIntent().getStringExtra("roomId");
        mRoomBiz = new HnRoomBiz(this);
        mRoomBiz.setListener(this);

        initListener();
    }

    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            getInitData();
        });

        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                getInitData();
            }
        });
        mRecycler.setHasFixedSize(true);
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnRoomMicCoinAdapter(mData);

        /**空数据*/
        mEmptyLayout = LayoutInflater.from(this).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_rank));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mRecycler.setAdapter(mAdapter);
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(0);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            mAdapter.getLoadMoreModule().loadMoreEnd(true);
        });


        View mFooterView = LayoutInflater.from(this).inflate(R.layout.footer_room_mic_coin, null);
        ((TextView) mFooterView.findViewById(R.id.tvRoomMicCoinConversion)).setText(
                getString(R.string.room_mic_coin_conversion, HnAppConfigUtil.getCoinName()));
        mAdapter.addFooterView(mFooterView);
        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if(position>=mData.size())return;
                if(view.getId()==R.id.mIvImg){
                    if(!TextUtils.isEmpty(mData.get(position).getUser_id())
                            &&!"0".equals(mData.get(position).getUser_id())){
                        showDoing("",null);
                        HnUserControl.getInstance().getRoomUserCardMessage(mData.get(position).getUser_id(), mRoomId, new HnUserControl.OnUserFollowListener() {
                            @Override
                            public void onSuccess(String uid, String state, Object obj) {
                                if (isFinishing()) return;
                                done();
                                HnRoomUserMsgDialog.newInstance((TtUserMessageDialogModel.DBean) obj,
                                        mData.get(position).getUser_id(), mRoomId, false)
                                        .setOnUserMsgClickListener((type, userName) -> {


                                        }).show(getSupportFragmentManager(), "userMessageDialog");
                            }

                            @Override
                            public void onError(int errCode, String msg) {
                                if (isFinishing()) return;
                                done();
                                HnToastUtils.showToastShort(msg);
                            }
                        });

                    }
                }
            }
        });
    }


    @Override
    public void getInitData() {
        mRoomBiz.getRoomMicCoin(mRoomId);
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mRoomBiz == null) return;
        if (mRoomBiz.RoomMicCoin.equals(type)) {
            refreshFinish();
            HnRoomMicCoinModel model = (HnRoomMicCoinModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
                showEmptyView();
            } else {
                mData.clear();
                mData.addAll(model.getD().getList());
                mAdapter.notifyDataSetChanged();
                showEmptyView();
            }
            if (model.getD() != null && "Y".equals(model.getD().getReset_flg())) {
                CommDialog.newInstance(this).setClickListen(new CommDialog.OneSelDialog() {
                    @Override
                    public void sureClick() {

                    }
                })
                        .setContent(model.getD()
                                .getReset_notice_content()).showDialog();
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mRoomBiz == null) return;
        if (mRoomBiz.RoomMicCoin.equals(type)) {
            refreshFinish();
            showEmptyView();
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
