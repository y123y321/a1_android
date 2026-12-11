package com.yuyin.live.ui.mall.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.reslibrarytwo.model.HnMallListModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.mall.adapter.HnMallEnterRoomEffectAdapter;
import com.yuyin.live.biz.HnMallBiz;
import com.yuyin.live.ui.mall.dialog.HnPersonalityEnterRoomDialog;
import com.yuyin.live.ui.mall.fragment.HnPersonalityTireFragment;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 */

public class HnPersonalityEnterRoomEffectActivity extends BaseActivity implements BaseRequestStateListener {


    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private View mEmptyLayout;
    private int mPage = 1;

    private List<HnMallListModel.DBean.ListBean> mData = new ArrayList<>();
    private HnMallEnterRoomEffectAdapter mAdapter;
    private HnMallBiz mMallBiz;


    private String mType;
    private boolean isCoin = true;

    public static void luncher(Activity activity, String type, boolean isCoin) {
        activity.startActivity(new Intent(activity, HnPersonalityEnterRoomEffectActivity.class)
                .putExtra("type", type)
                .putExtra("isCoin", isCoin)
        );
    }

    @Override
    public int getContentViewId() {
        return R.layout.common_layout;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowBack(true);
        mType = getIntent().getStringExtra("type");
        isCoin = getIntent().getBooleanExtra("isCoin", true);
        setTitle("入场特效");
        mMallBiz = new HnMallBiz(this);
        mMallBiz.setListener(this);
        initListener();
    }

    @Override
    public void getInitData() {
        mMallBiz.getMallList(mPage, HnPersonalityTireFragment.PersonalityEntranceEffects, isCoin);
    }


    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.NONE);
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            mPage = 1;
            getInitData();
        });
        mRecycler.setPadding(8, 36, 8, 0);
        mRecycler.setHasFixedSize(true);
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnMallEnterRoomEffectAdapter(mData, false);


        /**空数据*/
        mEmptyLayout = LayoutInflater.from(this).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText("暂无入场特效");
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mRecycler.setAdapter(mAdapter);
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            mPage += 1;
            getInitData();
        });
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (position >= mData.size()) return;
            mAdapter.setSelectItem(mData.get(position).getOrnament_id());
            HnPersonalityEnterRoomDialog.getInstance(mData.get(position), true).setOnDialogCLickListener(() -> {
                if (!isFinishing()) {
                    setTipDialog("恭喜你，购买成功", HnTipDialog.Builder.ICON_TYPE_SUCCESS);
                }
            }).show(getFragmentManager(), "enterRoom");

        });
    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mMallBiz == null) return;
        if (mMallBiz.MallData.equals(type)) {
            refreshFinish();
            HnMallListModel model = (HnMallListModel) obj;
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
        if (isFinishing() || mMallBiz == null) return;
        if (mMallBiz.MallData.equals(type)) {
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
