package com.yuyin.live.ui.skill.activity;

import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.reslibrarytwo.model.HnSkillContributionRankModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.skill.adapter.HnSkillContributionRankAdapter;
import com.yuyin.live.biz.HnSkillBiz;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 */

public class HnSkillContributionRankActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mTvDot)
    TextView mTvDot;
    @BindView(R.id.mTvDotHint)
    TextView mTvDotHint;
    @BindView(R.id.mTvNum)
    TextView mTvNum;
    @BindView(R.id.mTvDotName)
    TextView mTvDotName;
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mRefresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.mLoadingLayout)
    HnLoadingLayout mLoadingLayout;


    private List<HnSkillContributionRankModel.DBean.ListBean> mData = new ArrayList<>();
    private HnSkillContributionRankAdapter mAdapter;
    private View mEmptyLayout;
    private int mPage = 1;
    private HnSkillBiz mSkillBiz;

    @Override
    public int getContentViewId() {
        return R.layout.activity_skill_contribution_rank;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle(R.string.contribution_rank);
        setShowBack(true);
        mSkillBiz = new HnSkillBiz(this);
        mSkillBiz.setListener(this);
        initListener();

        mTvDotName.setText("本月收入（" + HnAppConfigUtil.getDiamondName() + "）");
    }

    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        setLoadViewState(HnLoadingLayout.Loading, mLoadingLayout);
        mLoadingLayout.setOnReloadListener(v -> {
            mPage = 1;
            getInitData();
        });
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnSkillContributionRankAdapter(mData);
        mRecycler.setHasFixedSize(true);
        /**空数据*/
        mEmptyLayout = LayoutInflater.from(this).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_skill_contribution_rank));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mRecycler.setAdapter(mAdapter);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                getInitData();
            }
        });
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            mPage += 1;
            getInitData();
        });
        mAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            if (position >= mData.size()) return;
            switch (view.getId()) {
                case R.id.mIvImg:
                    HnUserHomeActivity.luncher(HnSkillContributionRankActivity.this, mData.get(position).getUser_id());
                    break;
            }
        });

    }

    @Override
    public void getInitData() {
        mSkillBiz.getSkillContributionRank(mPage);
    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mSkillBiz == null || isFinishing()) return;
        if (mSkillBiz.SkillContributionRank.equals(type)) {
            closeRefresh(mRefresh);
            HnSkillContributionRankModel model = (HnSkillContributionRankModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
            } else {
                if (mPage == 1) mData.clear();
                mData.addAll(model.getD().getList());
                mAdapter.notifyDataSetChanged();
            }
            if (!TextUtils.isEmpty(model.getD().getTotal_coin()) && mTvDot != null) {
                mTvDot.setText(HnUtils.setTwoPoint(model.getD().getTotal_coin()));
            }
            if (!TextUtils.isEmpty(model.getD().getTotal_user_number()) && mTvNum != null) {
                mTvNum.setText("(共" + model.getD().getTotal_user_number() + "人)");
            }
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {

        if (mSkillBiz == null || isFinishing()) return;
        if (mSkillBiz.SkillContributionRank.equals(type)) {
            HnToastUtils.showToastShort(msg);
            closeRefresh(mRefresh);
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        }
    }

    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
        if (mData == null || mData.size() < 1) {
            if (mAdapter != null && mEmptyLayout != null) {
                if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                mAdapter.setEmptyView(mEmptyLayout);
            }
            if (mTvDotHint != null) mTvDotHint.setText("本月还没有收入，赶紧加油哦~");
        } else {
            if (mTvDotHint != null) mTvDotHint.setText("收入不错哟，继续加油~");
        }
        setNetwork(mLoadingLayout);

    }
}
