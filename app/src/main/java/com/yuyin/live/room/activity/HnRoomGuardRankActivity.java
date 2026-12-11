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
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnColorfulNicknameUtil;
import com.hn.library.view.CustomLoadMoreView;
import com.hn.library.fresco.FrescoImageView;
import com.reslibrarytwo.model.HnGuardRankModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.room.adapter.HnRoomGuardRankAdapter;
import com.yuyin.live.room.dialog.radio.HnRoomGuardSuccessDialog;
import com.yuyin.live.room.dialog.radio.HnRoomRadioGuardBuyDialog;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;
import com.yuyin.live.ui.userrank.HnRankBiz;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 守护榜
 */

public class HnRoomGuardRankActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mIvHostHead)
    FrescoImageView mIvHostHead;
    @BindView(R.id.mTvHostName)
    TextView mTvHostName;
    @BindView(R.id.mTvGuardNum)
    TextView mTvGuardNum;
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mRefresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.mLoading)
    HnLoadingLayout mLoadLayout;

    private View mEmptyLayout;
    private int mPage = 1;
    private List<HnGuardRankModel.DBean.RankBean> mData = new ArrayList<>();
    private HnRoomGuardRankAdapter mAdapter;

    private HnRankBiz mRankBiz;
    private String mRoomId;
    private int mGuardNum = 0;
    private TtEnterRoomMessageModel.DBean.RoomSeatBean mHostMessage;

    private HnRoomGuardSuccessDialog mSuccessDialog;

    public static void luncher(Activity activity, String roomId, TtEnterRoomMessageModel.DBean.RoomSeatBean mHostMessage, int num) {
        if (mHostMessage == null) return;
        activity.startActivity(new Intent(activity, HnRoomGuardRankActivity.class)
                .putExtra("roomId", roomId)
                .putExtra("host", mHostMessage)
                .putExtra("num", num)
        );
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_room_guard_rank;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        mRoomId = getIntent().getStringExtra("roomId");
        mHostMessage =  getIntent().getParcelableExtra("host");
        mGuardNum = getIntent().getIntExtra("num", 0);

        setShowBack(true);
        setTitle(R.string.guard_rank);
        mRankBiz = new HnRankBiz(this);
        mRankBiz.setListener(this);
        initListener();

        FrescoExtKt.setControllerDefUrlNoPlace(mIvHostHead, mHostMessage.getUser_avatar());
        String nickname = mHostMessage.getUser_nickname();
        HnColorfulNicknameUtil.setNicknameInText(mTvHostName, nickname + "的守护团",
                nickname, mHostMessage.getUser_colorful_nickname());
        mTvGuardNum.setText("守护人数：" + mGuardNum);
    }


    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.NONE);
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                getInitData();
            }
        });
        mLoadLayout.setOnReloadListener(v -> {
            mPage = 1;
            getInitData();
        });
        mRecycler.setHasFixedSize(true);
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnRoomGuardRankAdapter(mData);

        /**空数据*/
        mEmptyLayout = LayoutInflater.from(this).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mRecycler.setAdapter(mAdapter);
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            mPage += 1;
            getInitData();
        });
        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mData.size()) return;
                if (view.getId() == R.id.mIvHead) {
                    HnUserHomeActivity.luncher(HnRoomGuardRankActivity.this, mData.get(position).getUser_id());
                }
            }
        });

    }

    @Override
    public void getInitData() {
        if (mHostMessage == null || !mHostMessage.haveUser()) {
            showEmptyView();
            return;
        }
        mRankBiz.getGuardRankData(mRoomId, mHostMessage.getUser_id(), mPage);
    }


    @OnClick({R.id.mIvHostHead, R.id.mTvAdd})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mIvHostHead:
                if (mHostMessage == null || !mHostMessage.haveUser()) return;
                HnUserHomeActivity.luncher(this, mHostMessage.getUser_id());
                break;
            case R.id.mTvAdd:
                if (mHostMessage == null || !mHostMessage.haveUser()) return;
                HnRoomRadioGuardBuyDialog.newInstance(mRoomId, -1, mHostMessage).setOnRadioGuardBuyClickListener(new HnRoomRadioGuardBuyDialog.OnRadioGuardBuyClickListener() {
                    @Override
                    public void onClick(int lv, String name) {
                        if (isFinishing() || mRankBiz == null || mLoadLayout == null) return;

                        if (mSuccessDialog == null)
                            mSuccessDialog = HnRoomGuardSuccessDialog.newInstance();
                        mSuccessDialog.setGuardLv(lv);
                        mSuccessDialog.show(getSupportFragmentManager(), "guardSuccess");
                        mLoadLayout.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                if (isFinishing()) return;
                                if (mSuccessDialog != null) mSuccessDialog.dismiss();
                            }
                        }, 3000);
                        mPage = 1;
                        getInitData();
                    }
                }).show(getSupportFragmentManager(), "roomRadioGuradBuy");
                break;
        }
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mRankBiz == null) return;
        if (mRankBiz.RankGuardData.equals(type)) {
            refreshFinish();
            HnGuardRankModel model = (HnGuardRankModel) obj;
            if (model == null || model.getD() == null || model.getD().getRank() == null) {
            } else {
                if (mPage == 1) mData.clear();
                mData.addAll(model.getD().getRank());
                mAdapter.notifyDataSetChanged();
                showEmptyView();
            }
            mGuardNum=model.getD().getTotal();
            mTvGuardNum.setText("守护人数：" + mGuardNum);
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mRankBiz == null) return;
        if (mRankBiz.RankGuardData.equals(type)) {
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
}
