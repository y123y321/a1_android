package com.yuyin.live.ui.mall.fragment;

import android.os.Bundle;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.reslibrarytwo.model.HnGoodNumberModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity;
import com.yuyin.live.ui.mall.adapter.HnMallGoodNumberAdapter;
import com.yuyin.live.biz.HnMallBiz;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 */

public class HnGoodNumberFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {

    public static final String PersonalityUser = "user";
    public static final String PersonalityRoom = "room";

    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private View mEmptyLayout;
    private int mPage = 1;

    private List<HnGoodNumberModel.DBean.ListBean> mData = new ArrayList<>();
    private HnMallGoodNumberAdapter mAdapter;

    private HnMallBiz mMallBiz;
    private String mType;


    public static HnGoodNumberFragment newInstance(String type) {
        HnGoodNumberFragment fragment = new HnGoodNumberFragment();
        Bundle bundle = new Bundle();
        bundle.putString("type", type);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.common_layout;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mType = getArguments().getString("type");

        mMallBiz = new HnMallBiz(mActivity);
        mMallBiz.setListener(this);
        initListener();
    }

    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.NONE);
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            mPage = 1;
            fetchData();
        });
//        mRecycler.setBackgroundColor(ContextCompat.getColor(mActivity, R.color.main_color));
        mRecycler.setPadding(8, 36, 8, 0);
        mRecycler.setHasFixedSize(true);
        mRecycler.setLayoutManager(new GridLayoutManager(mActivity, 2));
        mAdapter = new HnMallGoodNumberAdapter(mData);


        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText("暂无靓号出售\n有需要请联系官方人员 (微信号 " + HnAppConfigUtil.getmConfihBean().getService_wechat()+")");
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mRecycler.setAdapter(mAdapter);
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            mPage += 1;
            fetchData();
        });
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (position >= mData.size()) return;
            mAdapter.setSelectItem(position);
            CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
                @Override
                public void leftClick() {

                }

                @Override
                public void rightClick() {
                    if (!HnUserControl.getInstance().userCoinEnough(mData.get(position).getSpecial_number_coin())) {
                        HnToastUtils.showToastShort(HnUiUtils.getString(R.string.user_coin_not_enough));
                        HnRechargeCoinActivity.luncher(getActivity());
                        return;
                    }
                    mMallBiz.buyGoodNumber(mData.get(position).getSpecial_number_id(), PersonalityUser.equals(mType) ? true : false);
                }
            })
                    .setContent("是否确认购买该靓号？").showDialog();
        });
    }

    @Override
    public void fetchData() {
        mMallBiz.getGoodNumberList(mPage, mType);
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mMallBiz == null) return;
        if (mMallBiz.MallGoodNumberData.equals(type)) {
            refreshFinish();
            HnGoodNumberModel model = (HnGoodNumberModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
                showEmptyView();
            } else {
                if (mPage == 1) mData.clear();
                mData.addAll(model.getD().getList());
                mAdapter.notifyDataSetChanged();
                showEmptyView();
            }
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        } else if (mMallBiz.MallGoodNumberBuy.equals(type)) {
            mActivity.setTipDialog("恭喜你，购买成功", HnTipDialog.Builder.ICON_TYPE_SUCCESS);
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mMallBiz == null) return;
        if (mMallBiz.MallGoodNumberData.equals(type)) {
            refreshFinish();
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        } else if (mMallBiz.MallGoodNumberBuy.equals(type)) {
            HnToastUtils.showToastShort(msg);
            if (HnServiceErrorUtil.USER_COIN_NOT_ENOUGH == code) {
                mActivity.openActivity(HnRechargeCoinActivity.class);
            }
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
