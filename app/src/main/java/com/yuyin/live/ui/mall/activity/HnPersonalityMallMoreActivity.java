package com.yuyin.live.ui.mall.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.reslibrarytwo.model.HnMallListModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.mall.adapter.HnMallPersonalityTireMoreAdapter;
import com.yuyin.live.biz.HnMallBiz;
import com.yuyin.live.ui.mall.dialog.HnPersonalityBubbleDialog;
import com.yuyin.live.ui.mall.dialog.HnPersonalityFrameDialog;
import com.yuyin.live.ui.mall.dialog.HnPersonalityHeadTitleDialog;
import com.yuyin.live.ui.mall.dialog.HnPersonalityHomeEffDialog;
import com.yuyin.live.ui.mall.dialog.HnPersonalityMountDialog;
import com.yuyin.live.ui.mall.dialog.HnPersonalitySpeakHaloDialog;
import com.yuyin.live.ui.mall.fragment.HnPersonalityTireFragment;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 */

public class HnPersonalityMallMoreActivity extends BaseActivity implements BaseRequestStateListener {

    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private View mEmptyLayout;
    private int mPage = 1;

    private List<HnMallListModel.DBean.ListBean> mData = new ArrayList<>();
    private HnMallPersonalityTireMoreAdapter mAdapter;

    private HnMallBiz mMallBiz;
    private String mType;
    private boolean isCoin=true;

    public static void luncher(Activity activity, String type,boolean isCoin) {
        activity.startActivity(new Intent(activity, HnPersonalityMallMoreActivity.class)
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
        isCoin = getIntent().getBooleanExtra("isCoin",true);
        if (HnPersonalityTireFragment.PersonalityFrame.equals(mType)) {
            setTitle(isCoin?"头饰商城":HnUiUtils.getString(R.string.integral_frame));
        } else if (HnPersonalityTireFragment.PersonalityBubble.equals(mType)) {
            setTitle(isCoin?"气泡商城":HnUiUtils.getString(R.string.integral_bubble));
        } else  if (HnPersonalityTireFragment.PersonalityMount.equals(mType)) {
            setTitle(isCoin?"座驾商城":HnUiUtils.getString(R.string.integral_mount));
        }else  if (HnPersonalityTireFragment.PersonalitySoundWave.equals(mType)) {
            setTitle(isCoin?"光波商城":"积分光波");
        }else if(HnPersonalityTireFragment.PersonalityHeadTitle.equals(mType)) {
            setTitle(isCoin?"头衔商城":"积分头衔");
        }else if(HnPersonalityTireFragment.PersonalityHome.equals(mType)) {
            setTitle(isCoin?"主页特效商城":"积分主页特效");
        }

        mMallBiz = new HnMallBiz(this);
        mMallBiz.setListener(this);
        initListener();

    }

    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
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
//        mRefresh.setBackgroundColor(ContextCompat.getColor(this, R.color.main_color));
        mRecycler.setPadding(10, 36, 10, 0);
        mRecycler.setHasFixedSize(true);
        mRecycler.setLayoutManager(new GridLayoutManager(this, 3));
        mAdapter = new HnMallPersonalityTireMoreAdapter(mData, false);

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
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (position >= mData.size()) return;
            mAdapter.setSelectItem(mData.get(position).getOrnament_id());
            if (HnPersonalityTireFragment.PersonalityFrame.equals(mType)) {
                HnPersonalityFrameDialog.getInstance(mData.get(position), true).setOnDialogCLickListener(() -> {
                    if (!isFinishing()) {
                        buySuccess();
                    }
                }).show(getFragmentManager(), "personalityFrame");
            } else if (HnPersonalityTireFragment.PersonalityMount.equals(mType)) {
                HnPersonalityMountDialog.getInstance(mData.get(position), true).setOnDialogCLickListener(() -> {
                    if (!isFinishing()) {
                        buySuccess();
                    }
                }).show(getFragmentManager(), "personalityMount");
            } else if (HnPersonalityTireFragment.PersonalityBubble.equals(mType)) {
                HnPersonalityBubbleDialog.getInstance(mData.get(position), true).setOnDialogCLickListener(() -> {
                    if (!isFinishing()) {
                        buySuccess();
                    }
                }).show(getFragmentManager(), "personalityBubble");
            }else if(HnPersonalityTireFragment.PersonalitySoundWave.equals(mType)){
                HnPersonalitySpeakHaloDialog.getInstance(mData.get(position), true).setOnDialogCLickListener(() -> {
                    if (!isFinishing()) {
                        buySuccess();
                    }
                }).show(getFragmentManager(), "speakHalo");
            }else if(HnPersonalityTireFragment.PersonalityHome.equals(mType)){
                HnPersonalityHomeEffDialog.getInstance(mData.get(position), true).setOnDialogCLickListener(() -> {
                    if (!isFinishing()) {
                        buySuccess();
                    }
                }).show(getFragmentManager(), "personalityHomeEff");
            }else if(HnPersonalityTireFragment.PersonalityHeadTitle.equals(mType)){
                HnPersonalityHeadTitleDialog.getInstance(mData.get(position), true).setOnDialogCLickListener(() -> {
                    if (!isFinishing()) {
                        buySuccess();
                    }
                }).show(getFragmentManager(), "personalityHeadTitle");
            }

        });
    }

    private void buySuccess() {
        setTipDialog("恭喜你，购买成功", HnTipDialog.Builder.ICON_TYPE_SUCCESS);
    }

    @Override
    public void getInitData() {
        mMallBiz.getMallList(mPage, mType, isCoin);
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
            HnToastUtils.showToastShort(msg);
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
