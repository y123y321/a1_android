package com.yuyin.live.room.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hn.library.base.BaseActivity;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.HnRoomEarningsSearchModel;
import com.yuyin.live.R;
import com.yuyin.live.room.adapter.HnRoomEaringsDayAdapter;
import com.yuyin.live.room.adapter.HnRoomEaringsHourAdapter;
import com.yuyin.live.room.model.HnRoomEarningHourModel;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 * 房间流水查询
 */

public class HnRoomEarningsHourActivity extends BaseActivity {
    @BindView(R.id.mTvAllEarning)
    TextView mTvAllEarning;
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mRefresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.mLoadingLayout)
    HnLoadingLayout mLoadingLayout;

    private HnRoomEaringsHourAdapter mAdapter;
    private View mEmptyLayout;
    private int mPage = 1;

    private String mRoomId, mStartTime, mEndTime;


    public static void luncher(Activity activity, String roomId, String startTime, String endTime) {
        activity.startActivity(new Intent(activity, HnRoomEarningsHourActivity.class)
                .putExtra("roomId", roomId).putExtra("startTime", startTime)
                .putExtra("endTime", endTime));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_room_search_earnings;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle(R.string.room_earnings);
        setShowBack(true);
        mRoomId = getIntent().getStringExtra("roomId");
        mStartTime = getIntent().getStringExtra("startTime");
        mEndTime = getIntent().getStringExtra("endTime");
        initListener();

    }

    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.NONE);
        setLoadViewState(HnLoadingLayout.Loading, mLoadingLayout);
        mLoadingLayout.setOnReloadListener(v -> {
            mPage = 1;
            getInitData();
        });
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnRoomEaringsHourAdapter(new ArrayList<>());


        /**空数据*/
        mEmptyLayout = LayoutInflater.from(this).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_logs));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mRecycler.setAdapter(mAdapter);
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            mPage += 1;
            getInitData();
        });
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                getInitData();
            }
        });

    }


    @Override
    public void getInitData() {

        OkGo.<HnRoomEarningHourModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_WATERHOUR))
                .params("room_id", mRoomId)
                .params("start_date", mStartTime)
                .params("end_date", mEndTime)
                .params("hour", 0)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomEarningHourModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomEarningHourModel model, String response) {
                        if (isFinishing()) return;
                        refreshFinish();
                        if (model != null && model.getD() != null ) {
                            if(model.getD().getStat() != null) {
                                    mTvAllEarning.setText(String.valueOf(model.getD().getStat().getRoom_stat_consume_coin()));
                            }
                            if(model.getD().getList() != null) {
                                if (mPage == 1) mAdapter.setList(model.getD().getList());
                                else mAdapter.addData(model.getD().getList());
                            }
                        }
                        showEmptyView();
                        HnUiUtils.setRefreshMode(mAdapter);

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        refreshFinish();
                        showEmptyView();
                        HnUiUtils.setRefreshMode(mAdapter);

                    }
                });
    }

    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
        if (mAdapter == null || mAdapter.getData().isEmpty()) {
            if (mAdapter != null && mEmptyLayout != null) {
                if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                mAdapter.setEmptyView(mEmptyLayout);
            }
        }
        setNetwork(mLoadingLayout);

    }

    protected void refreshFinish() {
        if (mRefresh != null) mRefresh.refreshComplete();
    }
}
