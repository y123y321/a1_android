package com.yuyin.live.ui.userrank.all;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnLevelUtil;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.reslibrarytwo.model.HnRoomRankGuardModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.userrank.HnRankBiz;
import com.yuyin.live.ui.userrank.adapter.HnRoomRankGuardAdapter;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 */

public class HnRoomRankGuardFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mRefresh)
    PtrClassicFrameLayout mSpring;
    @BindView(R.id.mHnLoadingLayout)
    HnLoadingLayout mLoadingLayout;


    @BindView(R.id.mLlClick)
    RelativeLayout mLlClick;
    @BindView(R.id.mIvHeadRight)
    FrescoImageView mIvHeadRight;
    @BindView(R.id.mIvHeadLeft)
    FrescoImageView mIvHeadLeft;
    @BindView(R.id.mTvName)
    TextView mTvName;
    @BindView(R.id.mTvOtherName)
    TextView mTvOtherName;
    @BindView(R.id.mTvHint)
    TextView mTvHint;

    @BindView(R.id.mIvCharmLv)
    ImageView mIvCharmLv;
    @BindView(R.id.mIvRichLv)
    ImageView mIvRichLv;
    @BindView(R.id.mIvMedal)
    FrescoImageView mIvMedal;
    @BindView(R.id.mIvHeadTitle)
    FrescoImageView mIvHeadTitle;


    private HnRoomRankGuardAdapter mAdapter;

    private HnRankBiz mRankBiz;
    private String mRoomId;
    private View mEmptyLayout;


    public static HnRoomRankGuardFragment newInstance(String roomId) {
        HnRoomRankGuardFragment fragment = new HnRoomRankGuardFragment();
        Bundle bundle = new Bundle();
        bundle.putString("roomId", roomId);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_room_child_rank_project;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mRoomId = getArguments().getString("id");

        mRankBiz = new HnRankBiz(mActivity);
        mRankBiz.setListener(this);
        mLoadingLayout.setStatus(HnLoadingLayout.Loading);
        mLoadingLayout.setBackgroundColor(ContextCompat.getColor(mActivity, R.color.main_item_bg));


        //适配器
        mAdapter = new HnRoomRankGuardAdapter(new ArrayList<>());
        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        mRecycler.setAdapter(mAdapter);

        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);



        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mAdapter.getDefItemCount()) return;
                switch (view.getId()){
                    case R.id.mIvHeadLeft:
                        if (!"N".equals(mAdapter.getItem(position).getUser().getUser_rank_show_flg())) {
                            HnUserHomeActivity.luncher(mActivity, mAdapter.getItem(position).getUser().getUser_id());
                        }
                        break;
                    case R.id.mIvHeadRight:
                        if (!"N".equals(mAdapter.getItem(position).getGet_user().getUser_rank_show_flg())) {
                            HnUserHomeActivity.luncher(mActivity, mAdapter.getItem(position).getGet_user().getUser_id());
                        }
                        break;
                }
            }
        });
        //错误重新加载
        mLoadingLayout.setOnReloadListener(v -> {
            fetchData();
        });
        mSpring.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                fetchData();
            }
        });
    }

    @Override
    public void fetchData() {
      mRankBiz.getRankGuardData(mRoomId);
    }

    protected void refreshFinish() {
        if (mSpring != null) mSpring.refreshComplete();
    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mRankBiz == null) return;
        if (mRankBiz.RankData.equals(type)) {
            refreshFinish();
            HnRoomRankGuardModel model = (HnRoomRankGuardModel) obj;
            if (model.getD() != null && model.getD().getRows() != null) {

                if(model.getD().getRows().size() > 0){
                    mLlClick.setVisibility(View.VISIBLE);
                    HnRoomRankGuardModel.DBean.RowsBean bean = model.getD().getRows().get(0);
                    FrescoExtKt.setControllerDefUrlNoPlace(mIvHeadLeft, bean.getUser().getUser_avatar());
                    FrescoExtKt.setControllerDefUrlNoPlace(mIvHeadRight, bean.getGet_user().getUser_avatar());
                    mTvName.setText( HnColorfulNicknameUtil.buildNickname(bean.getUser().getUser_nickname(), bean.getUser().getUser_colorful_nickname()));
                    mTvOtherName.setText( HnColorfulNicknameUtil.buildNickname(bean.getGet_user().getUser_nickname(), bean.getGet_user().getUser_colorful_nickname()));
                    mTvHint.setText(HnUtils.setRoomMicHeart(bean.getRank_score(),false));
                    HnLevelUtil.setUserLevel(mIvCharmLv, null,
                            mIvRichLv, bean.getUser().getUser_rich_level(),
                            mIvMedal,bean.getUser().getUser_nobility_source(),
                            mIvHeadTitle, "");

                    mIvHeadLeft.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            if (!"N".equals(bean.getUser().getUser_rank_show_flg())) {
                                HnUserHomeActivity.luncher(mActivity, bean.getUser().getUser_id());
                            }
                        }
                    });
                    mIvHeadRight.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            if (!"N".equals(bean.getGet_user().getUser_rank_show_flg())) {
                                HnUserHomeActivity.luncher(mActivity, bean.getGet_user().getUser_id());
                            }
                        }
                    });
                }else {
                    mLlClick.setVisibility(View.GONE);
                }
                List<HnRoomRankGuardModel.DBean.RowsBean> rowsBeanList = model.getD().getRows();
                if(rowsBeanList.size()>0){
                    rowsBeanList.remove(0);
                }
                mAdapter.setList(rowsBeanList);

            }
            showEmptyView();

        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null) return;
        refreshFinish();
        showEmptyView();

    }

    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
        if (mAdapter.getDefItemCount() < 1) {
            if (mAdapter != null && mEmptyLayout != null) {
                if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                mAdapter.setEmptyView(mEmptyLayout);
            }
        }
        setNetwork(mLoadingLayout);

    }


}
