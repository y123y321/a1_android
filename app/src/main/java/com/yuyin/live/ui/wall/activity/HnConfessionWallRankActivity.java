package com.yuyin.live.ui.wall.activity;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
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
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.fresco.FrescoImageView;
import com.reslibrarytwo.model.HnConfessionWallRankModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.wall.adapter.HnConfessionWallRankAdapter;
import com.yuyin.live.biz.HnWallBiz;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

public class HnConfessionWallRankActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mViewTop)
    View mViewTop;
    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;
    @BindView(R.id.mLlTop)
    LinearLayout mLlTop;

    private HnWallBiz mWallBiz;
    private HnConfessionWallRankAdapter mAdapter;
    private List<HnConfessionWallRankModel.DBean.ListBean> mData = new ArrayList<>();
    private List<HnConfessionWallRankModel.DBean.ListBean> mHeadData = new ArrayList<>();
    private ViewHolder mHolder;
    private int mHeight = 0;

    @Override
    public int getContentViewId() {
        return R.layout.activity_confession_wall_rank;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setImmersionStatue();
        setShowTitleBar(false);
        mHeight = addLinearStatusBar(mViewTop);
        mLlTop.setLayoutParams(new RelativeLayout.LayoutParams(RelativeLayout.LayoutParams.MATCH_PARENT,
                mHeight + HnDimenUtil.dp2px(this, 50)));
        mWallBiz = new HnWallBiz(this);
        mWallBiz.setListener(this);

        initAdapter();
    }

    private void initAdapter() {
        //适配器
        mAdapter = new HnConfessionWallRankAdapter(mData);
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mRecycler.setAdapter(mAdapter);
        View mHeadView = getLayoutInflater().inflate(R.layout.layout_wall_rank_head, null);
        mHolder = new ViewHolder(mHeadView);

        mAdapter.addHeaderView(mHeadView);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_rank));
        //错误重新加载
        mLoadLayout.setOnReloadListener(v -> {
            mLoadLayout.setStatus(HnLoadingLayout.Loading);
            getInitData();
        });
        mRefresh.setMode(PtrFrameLayout.Mode.NONE);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                getInitData();
            }
        });

        mHolder.mIvLeft1.setOnClickListener(v -> {
            if (mHeadData.size() > 0 ) {
                HnUserHomeActivity.luncher(HnConfessionWallRankActivity.this, mHeadData.get(0).getUser_id());
            }
        });
        mHolder.mIvLeft2.setOnClickListener(v -> {
            if (mHeadData.size() > 1 ) {
                HnUserHomeActivity.luncher(HnConfessionWallRankActivity.this, mHeadData.get(1).getUser_id());
            }
        });
        mHolder.mIvLeft3.setOnClickListener(v -> {
            if (mHeadData.size() > 2 ) {
                HnUserHomeActivity.luncher(HnConfessionWallRankActivity.this, mHeadData.get(2).getUser_id());
            }
        });
        mHolder.mIvRight1.setOnClickListener(v -> {
            if (mHeadData.size() > 0 ) {
                HnUserHomeActivity.luncher(HnConfessionWallRankActivity.this, mHeadData.get(0).getGu_user_id());
            }
        });
        mHolder.mIvRight2.setOnClickListener(v -> {
            if (mHeadData.size() > 1 ) {
                HnUserHomeActivity.luncher(HnConfessionWallRankActivity.this, mHeadData.get(1).getGu_user_id());
            }
        });
        mHolder.mIvRight3.setOnClickListener(v -> {
            if (mHeadData.size() > 2 ) {
                HnUserHomeActivity.luncher(HnConfessionWallRankActivity.this, mHeadData.get(2).getGu_user_id());
            }
        });
        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if(position>=mData.size())return;
                switch (view.getId()){
                    case R.id.mIvLeft:
                        HnUserHomeActivity.luncher(HnConfessionWallRankActivity.this,mData.get(position).getUser_id());
                        break;
                    case R.id.mIvRight:
                        HnUserHomeActivity.luncher(HnConfessionWallRankActivity.this,mData.get(position).getGu_user_id());
                        break;
                }
            }
        });
    }

    @Override
    public void getInitData() {
        mWallBiz.getRank();
    }


    @OnClick({R.id.mIvFinish, R.id.mTvMine})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mIvFinish:
                finish();
                break;
            case R.id.mTvMine:
                openActivity(HnConfessionWallMineActivity.class);
                break;
        }
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mWallBiz == null) return;
        if (mWallBiz.WallRank.equals(type)) {
            refreshFinish();
            setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
            HnConfessionWallRankModel model = (HnConfessionWallRankModel) obj;
            if (model.getD() == null || model.getD().getList() == null || model.getD().getList() == null) {
                setEmpty();
                return;
            }
            mData.clear();
            mHeadData.clear();
            if (model.getD().getList().size() > 3) {
                mHeadData.addAll(model.getD().getList().subList(0, 3));
                mData.addAll(model.getD().getList().subList(3, model.getD().getList().size()));
            } else {
                mHeadData.addAll(model.getD().getList());
            }
            setHeadMessage();
            if (mAdapter != null)
                mAdapter.notifyDataSetChanged();
            setEmpty();

        }
    }


    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing()) return;
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        refreshFinish();
        HnToastUtils.showToastShort(msg);
        setEmpty();
    }

    private void setHeadMessage() {
        if (mHolder == null || isFinishing()) return;

        if (mHeadData == null || mHeadData.size() < 1) {
            mHolder.mRl1.setVisibility(View.GONE);
            mHolder.mRl2.setVisibility(View.GONE);
            mHolder.mRl3.setVisibility(View.GONE);
        } else {
            if (isFinishing()) return;
            if (mHeadData.size() == 1) {
                mHolder.mRl1.setVisibility(View.VISIBLE);
                mHolder.mRl2.setVisibility(View.INVISIBLE);
                mHolder.mRl3.setVisibility(View.INVISIBLE);
                FrescoExtKt.setControllerDefUrlNoPlace(mHolder.mIvLeft1,mHeadData.get(0).getUser_avatar());
                FrescoExtKt.setControllerDefUrlNoPlace(mHolder.mIvRight1,mHeadData.get(0).getGu_user_avatar());

                mHolder.mTvLeftName1.setText( HnColorfulNicknameUtil.buildNickname(mHeadData.get(0).getUser_nickname(), mHeadData.get(0).getUser_colorful_nickname()));
                mHolder.mTvRightName1.setText(HnColorfulNicknameUtil.buildNickname(mHeadData.get(0).getGu_user_nickname(), null));
                mHolder.mTvLoveNum1.setText(mHeadData.get(0).getTotal_coin() + "");


            } else if (mHeadData.size() == 2) {
                mHolder.mRl1.setVisibility(View.VISIBLE);
                mHolder.mRl2.setVisibility(View.VISIBLE);
                mHolder.mRl3.setVisibility(View.INVISIBLE);

                FrescoExtKt.setControllerDefUrlNoPlace(mHolder.mIvLeft1,mHeadData.get(0).getUser_avatar());
                FrescoExtKt.setControllerDefUrlNoPlace(mHolder.mIvRight1,mHeadData.get(0).getGu_user_avatar());

                mHolder.mTvLeftName1.setText( HnColorfulNicknameUtil.buildNickname(mHeadData.get(0).getUser_nickname(), mHeadData.get(0).getUser_colorful_nickname()));
                mHolder.mTvRightName1.setText(HnColorfulNicknameUtil.buildNickname(mHeadData.get(0).getGu_user_nickname(), null));
                mHolder.mTvLoveNum1.setText(mHeadData.get(0).getTotal_coin() + "");

                //no2

                FrescoExtKt.setControllerDefUrlNoPlace(mHolder.mIvLeft2,mHeadData.get(1).getUser_avatar());
                FrescoExtKt.setControllerDefUrlNoPlace(mHolder.mIvRight2,mHeadData.get(1).getGu_user_avatar());

                mHolder.mTvLeftName2.setText( HnColorfulNicknameUtil.buildNickname(mHeadData.get(1).getUser_nickname(), mHeadData.get(1).getUser_colorful_nickname()));
                mHolder.mTvRightName2.setText(HnColorfulNicknameUtil.buildNickname(mHeadData.get(1).getGu_user_nickname(), null));
                mHolder.mTvLoveNum2.setText(mHeadData.get(1).getTotal_coin() + "");

            } else if (mHeadData.size() == 3) {
                mHolder.mRl1.setVisibility(View.VISIBLE);
                mHolder.mRl2.setVisibility(View.VISIBLE);
                mHolder.mRl3.setVisibility(View.VISIBLE);

                FrescoExtKt.setControllerDefUrlNoPlace(mHolder.mIvLeft1,mHeadData.get(0).getUser_avatar());
                FrescoExtKt.setControllerDefUrlNoPlace(mHolder.mIvRight1,mHeadData.get(0).getGu_user_avatar());

                mHolder.mTvLeftName1.setText( HnColorfulNicknameUtil.buildNickname(mHeadData.get(0).getUser_nickname(), mHeadData.get(0).getUser_colorful_nickname()));
                mHolder.mTvRightName1.setText(HnColorfulNicknameUtil.buildNickname(mHeadData.get(0).getGu_user_nickname(), null));
                mHolder.mTvLoveNum1.setText(mHeadData.get(0).getTotal_coin() + "");

                //no2
                FrescoExtKt.setControllerDefUrlNoPlace(mHolder.mIvLeft2,mHeadData.get(1).getUser_avatar());
                FrescoExtKt.setControllerDefUrlNoPlace(mHolder.mIvRight2,mHeadData.get(1).getGu_user_avatar());

                mHolder.mTvLeftName2.setText( HnColorfulNicknameUtil.buildNickname(mHeadData.get(1).getUser_nickname(), mHeadData.get(1).getUser_colorful_nickname()));
                mHolder.mTvRightName2.setText(HnColorfulNicknameUtil.buildNickname(mHeadData.get(1).getGu_user_nickname(), null));
                mHolder.mTvLoveNum2.setText(mHeadData.get(1).getTotal_coin() + "");
                //no3

                FrescoExtKt.setControllerDefUrlNoPlace(mHolder.mIvLeft3,mHeadData.get(2).getUser_avatar());
                FrescoExtKt.setControllerDefUrlNoPlace(mHolder.mIvRight3,mHeadData.get(2).getGu_user_avatar());
                mHolder.mTvLeftName3.setText( HnColorfulNicknameUtil.buildNickname(mHeadData.get(2).getUser_nickname(), mHeadData.get(2).getUser_colorful_nickname()));
                mHolder.mTvRightName3.setText(HnColorfulNicknameUtil.buildNickname(mHeadData.get(2).getGu_user_nickname(), null));
                mHolder.mTvLoveNum3.setText(mHeadData.get(2).getTotal_coin() + "");

            }
        }
    }

    protected void refreshFinish() {
        if (mRefresh != null) mRefresh.refreshComplete();
    }

    protected void setEmpty() {
        if (isFinishing()) return;
        if (mAdapter == null || mLoadLayout == null) return;
        if (mHeadData.size() < 1 && mData.size() < 1) {
            setLoadViewState(HnLoadingLayout.Empty, mLoadLayout);

        } else {
            setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        }

        if (mData.size() < 1) {
            mHolder.mViewLine.setVisibility(View.INVISIBLE);
        } else {
            mHolder.mViewLine.setVisibility(View.VISIBLE);
        }
        setNetwork(mLoadLayout);

    }



    static
    class ViewHolder {
        @BindView(R.id.mIvLeft1)
        FrescoImageView mIvLeft1;
        @BindView(R.id.mIvRight1)
        FrescoImageView mIvRight1;
        @BindView(R.id.mTvLoveNum1)
        TextView mTvLoveNum1;
        @BindView(R.id.mTvLeftName1)
        TextView mTvLeftName1;
        @BindView(R.id.mTvRightName1)
        TextView mTvRightName1;
        @BindView(R.id.mIvLeft2)
        FrescoImageView mIvLeft2;
        @BindView(R.id.mIvRight2)
        FrescoImageView mIvRight2;
        @BindView(R.id.mTvLoveNum2)
        TextView mTvLoveNum2;
        @BindView(R.id.mTvLeftName2)
        TextView mTvLeftName2;
        @BindView(R.id.mTvRightName2)
        TextView mTvRightName2;
        @BindView(R.id.mIvLeft3)
        FrescoImageView mIvLeft3;
        @BindView(R.id.mIvRight3)
        FrescoImageView mIvRight3;
        @BindView(R.id.mTvLoveNum3)
        TextView mTvLoveNum3;
        @BindView(R.id.mTvLeftName3)
        TextView mTvLeftName3;
        @BindView(R.id.mTvRightName3)
        TextView mTvRightName3;

        @BindView(R.id.mRl3)
        RelativeLayout mRl3;
        @BindView(R.id.mRl2)
        RelativeLayout mRl2;
        @BindView(R.id.mRl1)
        RelativeLayout mRl1;
        @BindView(R.id.mViewLine)
        ImageView mViewLine;

        ViewHolder(View view) {
            ButterKnife.bind(this, view);
        }
    }
}
