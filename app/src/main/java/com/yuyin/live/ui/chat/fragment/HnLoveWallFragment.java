package com.yuyin.live.ui.chat.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.hn.library.banner.convenientbanner.ConvenientBanner;
import com.hn.library.banner.convenientbanner.holder.CBViewHolderCreator;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.reslibrarytwo.model.HnStringModel;
import com.reslibrarytwo.model.HnWallModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.ui.wall.activity.HnConfessionWallDetailActivity;
import com.yuyin.live.ui.wall.adapter.HnLoveWallAdapter;
import com.yuyin.live.biz.HnWallBiz;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.widget.HnBannerLoveWallHolderView;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 * 表白墙
 */
public class HnLoveWallFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {

    @BindView(R.id.tvLoveWallQuestion)
    TextView tvLoveWallQuestion;

    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;
    @BindView(R.id.recyclerview)
    RecyclerView rvLoveWall;
    private HnLoveWallAdapter mAdapter;
    private int mPage = 1;
    private View mEmptyLayout;

    @BindView(R.id.cbBanner)
    ConvenientBanner cbBanner;

    private HnWallBiz mWallBiz;
    private String rule_href;

    @Override
    public int getContentViewId() {
        return R.layout.fragment_love_wall;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        mWallBiz = new HnWallBiz(mActivity);
        mWallBiz.setListener(this);

        if (tvLoveWallQuestion != null) {
            ExtKt.onClick(tvLoveWallQuestion, 1000, textView -> {
                if (!TextUtils.isEmpty(rule_href) && mActivity != null) {
                    HnWebActivity.luncher(mActivity, "", rule_href, HnWebActivity.Rule);
                }
                return null;
            });
        }
        initRefresh();
        initRv();

        if (mWallBiz != null) {
            mWallBiz.getWallDataMostHot();
        }
    }

    private void initRefresh() {
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            mPage = 1;
            fetchData();
        });
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                fetchData();
            }
        });
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) rvLoveWall.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText("还没有人表白哦\n赠送表白礼物给TA\n即可在表白墙展示心意");
        mLoadLayout.setStatus(HnLoadingLayout.Empty);
    }

    private void initRv() {
        if (rvLoveWall == null || mActivity == null) {
            return;
        }
        rvLoveWall.setLayoutManager(new HnLinearLayoutManager(mActivity));
        mAdapter = new HnLoveWallAdapter();
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            mPage += 1;
            fetchData();
        });
        mAdapter.setListener(builder -> {
            builder.onLikeClickFun((s, s2, integer) -> {
                if (integer < 0 || integer >= mAdapter.getData().size()) {
                    return null;
                }
                mWallBiz.getWallLike(s, s2, integer);
                return null;
            });
            return null;
        });
        rvLoveWall.setAdapter(mAdapter);
    }

    @Override
    public void fetchData() {
        if (mWallBiz != null) {
            mWallBiz.getWallData(mPage, HnWallBiz.Wall_New);
        }
    }

    @Override
    public void requesting() {
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mWallBiz == null) return;
        if (mWallBiz.WallData.equals(type)) {
            refreshFinish();
            HnWallModel model = (HnWallModel) obj;
            if (model != null && model.getD() != null && !TextUtils.isEmpty(model.getD().getRule_href())) {
                rule_href = model.getD().getRule_href();
            }
            if (model == null || model.getD() == null || model.getD().getList() == null) {
            } else {
                if (mPage == 1) {
                    mAdapter.setList(model.getD().getList());
                } else {
                    mAdapter.addData(model.getD().getList());
                }
            }
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.getData().size());
        } else if (mWallBiz.WallLike.equals(type)) {
            HnStringModel model = (HnStringModel) obj;
            int pos = Integer.parseInt(response);
            if (pos >= mAdapter.getData().size()) return;
            mAdapter.getData().get(pos).setMy_like_flg("Y".equals(mAdapter.getData().get(pos).getMy_like_flg()) ? "N" : "Y");
            mAdapter.getData().get(pos).setLove_wall_like_number(model.getD().getLove_wall_like_number());
            mAdapter.notifyItemChanged(pos);
        } else if (mWallBiz.WallDataMostHot.equals(type)) {
            HnWallModel model = (HnWallModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
            } else {
                initBanner(model.getD().getList());
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mWallBiz == null) return;
        if (mWallBiz.WallData.equals(type)) {
            refreshFinish();
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.getData().size());
        } else {
            HnToastUtils.showToastShort(msg);
        }
    }

    protected void refreshFinish() {
        if (mRefresh != null) {
            mRefresh.refreshComplete();
        }
    }

    public synchronized void showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        if (mAdapter == null || mAdapter.getData().size() < 1) {
            if (mAdapter != null && mEmptyLayout != null) {
                if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                mAdapter.setEmptyView(mEmptyLayout);
            }
        }
        setNetwork(mLoadLayout);
    }

    private void initBanner(List<HnWallModel.DBean.ListBean> list) {
        if (cbBanner == null) return;
        if (list == null) {
            list = new ArrayList<>();
        }
        if (list.isEmpty()) {
            HnWallModel.DBean.ListBean listBean = new HnWallModel.DBean.ListBean();
            listBean.setLove_wall_id("-996");
            list.add(listBean);
        }
        if (list.size() > 1) {
            cbBanner.startTurning();
        } else {
            cbBanner.stopTurning();
        }
        List<HnWallModel.DBean.ListBean> finalList = list;
        cbBanner.setPages(new CBViewHolderCreator() {
            @Override
            public HnBannerLoveWallHolderView createHolder(View itemView) {
                return new HnBannerLoveWallHolderView(itemView);
            }

            @Override
            public int getLayoutId() {
                return R.layout.adapter_item_love_wall;
            }
        }, list)
                .setPageIndicatorAlign(ConvenientBanner.PageIndicatorAlign.CENTER_HORIZONTAL, HnDimenUtil.dp2px(mActivity, 0))
                .setPageIndicatorAndBottomMargin(new int[]{R.drawable.indicator_normal, R.drawable.icon_banner_select}, HnDimenUtil.dp2px(mActivity, 24))
                .setPointViewVisible(false)
                .setOnItemClickListener(position -> {
                    if (finalList.isEmpty() || position < 0 || position >= finalList.size()) {
                        return;
                    }
                    if ("-996".equals(finalList.get(position).getLove_wall_id())) {
                        return;
                    }
                    if (mActivity == null || mActivity.isFinishing()) {
                        return;
                    }
                    HnConfessionWallDetailActivity.luncher(mActivity, finalList.get(position), finalList.get(position).getLove_wall_id());
                });
    }
}
