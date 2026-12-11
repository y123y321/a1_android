package com.yuyin.live.ui.userrank.partyorlive;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.view.edit.HnSkinTextView;
import com.reslibrarytwo.model.HnRankHotModel;
import com.yuyin.live.R;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.track.HnTrackingConstant;
import com.yuyin.live.ui.userrank.HnRankBiz;
import com.yuyin.live.ui.userrank.activity.PreviousPeriodRankActivity;
import com.yuyin.live.ui.userrank.adapter.HnRankPartyHotAdapter;

import java.util.ArrayList;
import java.util.List;
import butterknife.BindView;
import butterknife.ButterKnife;

/**
 * 热度榜
 */

public class HnRankPartyHotFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {

    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mSpring;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadingLayout;

    @BindView(R.id.rlLastRank)
    RelativeLayout rlLastRank;
    @BindView(R.id.tvTime)
    TextView tvTime;

    private HnRankPartyHotAdapter mAdapter;
    private List<HnRankHotModel.DBean.ListBean> mHeadData = new ArrayList<>();


    private ViewHolder mHeadHolder;
    private View mHeadView;

    private HnRankBiz mRankBiz;

    public static HnRankPartyHotFragment newInstance() {
        HnRankPartyHotFragment fragment = new HnRankPartyHotFragment();
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_rank_party_or_live;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        rlLastRank.setVisibility(View.GONE);
        rlLastRank.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PreviousPeriodRankActivity.actionStart(mActivity);
            }
        });

        mRankBiz = new HnRankBiz(mActivity);
        mRankBiz.setListener(this);
        mLoadingLayout.setStatus(HnLoadingLayout.Loading);
        mLoadingLayout.setEmptyText(R.string.now_no_party_or_live_rank);

        //适配器
        mAdapter = new HnRankPartyHotAdapter(new ArrayList<>());

        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        mRecycler.setAdapter(mAdapter);

        mHeadView = getLayoutInflater().inflate(R.layout.layout_rank_partyor_live_head, null);
        if (mHeadView != null) {
            mHeadHolder = new ViewHolder(mHeadView);
        }
        mHeadHolder.mTvGoOne.setOnClickListener(view -> {
            if (mHeadData.size() > 0) {
//                HnRoomEnterActivity.luncher(getActivity(),mHeadData.get(0).getRoom_id(),false,"0",null);
                HnRoomEnterActivity.actionStart(getActivity(), HnTrackingConstant.Companion.getENTER_ROOM_PARTY_RANK(), mHeadData.get(0).getRoom_id(), false, "0", null);
            }
        });

        mHeadHolder.mTvGoTwo.setOnClickListener(view -> {
            if (mHeadData.size() > 1) {
//                HnRoomEnterActivity.luncher(getActivity(),mHeadData.get(1).getRoom_id(),false,"0",null);
                HnRoomEnterActivity.actionStart(getActivity(), HnTrackingConstant.Companion.getENTER_ROOM_PARTY_RANK(), mHeadData.get(1).getRoom_id(), false, "0", null);
            }
        });
        mHeadHolder.mTvGoThree.setOnClickListener(view -> {
            if (mHeadData.size() > 2) {
//                HnRoomEnterActivity.luncher(getActivity(),mHeadData.get(2).getRoom_id(),false,"0",null);
                HnRoomEnterActivity.actionStart(getActivity(), HnTrackingConstant.Companion.getENTER_ROOM_PARTY_RANK(), mHeadData.get(2).getRoom_id(), false, "0", null);
            }
        });
        mHeadHolder.mTvEmpty.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fetchData();
            }
        });
        mAdapter.addHeaderView(mHeadView);
        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mAdapter.getData().size()) return;
                switch (view.getId()) {
                    case R.id.mIvImage:

                        break;
                    case R.id.mTvGo:
//                        HnRoomEnterActivity.luncher(getActivity(), mAdapter.getData().get(position).getRoom_id(),false,"0",null);
                        HnRoomEnterActivity.actionStart(getActivity(), HnTrackingConstant.Companion.getENTER_ROOM_PARTY_RANK(), mAdapter.getData().get(position).getRoom_id(), false, "0", null);
                        break;
                }
            }
        });

        //错误重新加载
        mLoadingLayout.setOnReloadListener(v -> {
            mLoadingLayout.setStatus(HnLoadingLayout.Loading);

            fetchData();
        });
        mSpring.setMode(PtrFrameLayout.Mode.REFRESH);
        mSpring.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                fetchData();
            }
        });
    }

    @Override
    public void fetchData() {
        mRankBiz.getHotRank();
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
        refreshFinish();
        setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
        if (HnRankBiz.RankHot.equals(type)) {
            HnRankHotModel model = (HnRankHotModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null || model.getD().getList().size() <= 0) {
                setEmpty();
                return;
            }
//            //TODO Delete Test Data
//            for (int i = 0;i < 2;i++){
//                HnRankHotModel.DBean.ListBean bean = new HnRankHotModel.DBean.ListBean();
//                bean.setChange_number(1);
//                bean.setLive_status("Y");
//                bean.setRoom_id("112");
//                bean.setRoom_name("哟哟玩WOW");
//                bean.setRoom_cover("https://tiantong-1259630769.image.myqcloud.com/image/20201118/1605680199752705.png");
//                bean.setRoom_category("normal");
//                bean.setRoom_online_count("4");
//                bean.setRoom_hot_rank_online_value("8");
//                bean.setRoom_hot_rank_total_value(8);
//                model.getD().getList().add(bean);
//            }
            mHeadData.clear();
            mAdapter.getData().clear();
            if (model.getD().getList().size() > 3) {

                mHeadData.addAll(model.getD().getList().subList(0, 3));
                mAdapter.getData().addAll(model.getD().getList().subList(3, model.getD().getList().size()));
            } else {
                mHeadData.addAll(model.getD().getList());
            }

            if (mAdapter != null) {
                mAdapter.notifyDataSetChanged();
            }
        }
        setHeadMessage();
        setEmpty();
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null) return;
        setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
        refreshFinish();
        HnToastUtils.showToastShort(msg);
        setEmpty();
    }

    protected void setEmpty() {
        if (isAdded()) {
            if (mActivity == null) return;
            if (mAdapter == null || mLoadingLayout == null) return;
            if (mHeadData.size() < 1 && mAdapter.getData().size() < 1) {
                setLoadViewState(HnLoadingLayout.Empty, mLoadingLayout);
            } else {
                setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
            }
            if (mHeadHolder == null) return;
            if (mAdapter.getData().size() < 1) {
                if (mHeadData.size() == 0) {
                    FrescoConfig.getGlideGifController(getActivity(), mHeadHolder.mIvImgOne, R.drawable.logo, 14);
                    mHeadHolder.mTvNameOne.setText(R.string.wait_you_to_rank);
                    mHeadHolder.mTvNumOne.setText("—");
                    mHeadHolder.mTvGoOne.setVisibility(View.GONE);

                    FrescoConfig.getGlideGifController(getActivity(), mHeadHolder.mIvImgTwo, R.drawable.logo, 14);
                    mHeadHolder.mTvNameTwo.setText(R.string.wait_you_to_rank);
                    mHeadHolder.mTvNumTwo.setText("—");
                    mHeadHolder.mTvGoTwo.setVisibility(View.GONE);

                    FrescoConfig.getGlideGifController(getActivity(), mHeadHolder.mIvImgThree, R.drawable.logo, 14);
                    mHeadHolder.mTvNameThree.setText(R.string.wait_you_to_rank);
                    mHeadHolder.mTvNumThree.setText("—");
                    mHeadHolder.mTvGoThree.setVisibility(View.GONE);
                }

                if (mHeadData.size() == 1) {
                    FrescoConfig.getGlideGifController(getActivity(), mHeadHolder.mIvImgTwo, R.drawable.logo, 14);
                    mHeadHolder.mTvNameTwo.setText(R.string.wait_you_to_rank);
                    mHeadHolder.mTvNumTwo.setText("—");
                    mHeadHolder.mTvGoTwo.setVisibility(View.GONE);

                    FrescoConfig.getGlideGifController(getActivity(), mHeadHolder.mIvImgThree, R.drawable.logo, 14);
                    mHeadHolder.mTvNameThree.setText(R.string.wait_you_to_rank);
                    mHeadHolder.mTvNumThree.setText("—");
                    mHeadHolder.mTvGoThree.setVisibility(View.GONE);
                }

                if (mHeadData.size() == 2) {
                    FrescoConfig.getGlideGifController(getActivity(), mHeadHolder.mIvImgThree, R.drawable.logo, 14);
                    mHeadHolder.mTvNameThree.setText(R.string.wait_you_to_rank);
                    mHeadHolder.mTvNumThree.setText("—");
                    mHeadHolder.mTvGoThree.setVisibility(View.GONE);
                }

                mHeadHolder.mTvEmpty.setVisibility(View.VISIBLE);
            } else {
                mHeadHolder.mTvEmpty.setVisibility(View.GONE);
            }
            setNetwork(mLoadingLayout);
        }

    }

    private void setHeadMessage() {
        if (mHeadView == null || mActivity == null) return;
        if (mHeadHolder == null) {
            mHeadHolder = new ViewHolder(mHeadView);
        }

        if (mHeadData == null || mHeadData.size() < 1) {
//            mHeadHolder.mLlRankOne.setVisibility(View.GONE);
//            mHeadHolder.mLlRankTwo.setVisibility(View.GONE);
//            mHeadHolder.mLlRankThree.setVisibility(View.GONE);
        } else {
            if (getActivity() == null || mActivity == null) return;
            mHeadHolder.mLlRankOne.setVisibility(View.VISIBLE);
            mHeadHolder.mLlRankTwo.setVisibility(View.VISIBLE);
            mHeadHolder.mLlRankThree.setVisibility(View.VISIBLE);

            mHeadHolder.mTvGoOne.setText(R.string.go_to_room);
            mHeadHolder.mTvGoTwo.setText(R.string.go_to_room);
            mHeadHolder.mTvGoThree.setText(R.string.go_to_room);

            if (mHeadData.size() > 0) {
                FrescoConfig.getGlideGifControllerMin(getActivity(), mHeadHolder.mIvImgOne, mHeadData.get(0).getRoom_cover(), 14);
                mHeadHolder.mTvNameOne.setText(mHeadData.get(0).getRoom_name());
                mHeadHolder.mTvNumOne.setText(mHeadData.get(0).getRoom_hot_rank_total_value() + "");

                FrescoExtKt.setControllerDefRes(mHeadHolder.mIvGIFOne, R.drawable.gif_icon_home_user_inroom);
                if ("Y".equals(mHeadData.get(0).getLive_status())) {
                    mHeadHolder.mIvGIFOne.setVisibility(View.VISIBLE);
                } else {
                    mHeadHolder.mIvGIFOne.setVisibility(View.GONE);
                }

            }
            if (mHeadData.size() > 1) {
                FrescoConfig.getGlideGifControllerMin(getActivity(), mHeadHolder.mIvImgTwo, mHeadData.get(1).getRoom_cover(), 14);
                mHeadHolder.mTvNameTwo.setText(mHeadData.get(1).getRoom_name());
                mHeadHolder.mTvNumTwo.setText(mHeadData.get(1).getRoom_hot_rank_total_value() + "");

                FrescoExtKt.setControllerDefRes(mHeadHolder.mIvGIFTwo, R.drawable.gif_icon_home_user_inroom);
                if ("Y".equals(mHeadData.get(1).getLive_status())) {
                    mHeadHolder.mIvGIFTwo.setVisibility(View.VISIBLE);
                } else {
                    mHeadHolder.mIvGIFTwo.setVisibility(View.GONE);
                }

            } else {
                FrescoConfig.getGlideGifController(getActivity(), mHeadHolder.mIvImgTwo, R.drawable.logo, 14);
                mHeadHolder.mTvNameTwo.setText(R.string.wait_you_to_rank);
                mHeadHolder.mTvNumTwo.setText("—");
                mHeadHolder.mTvGoTwo.setVisibility(View.GONE);

            }
            if (mHeadData.size() > 2) {
                FrescoConfig.getGlideGifControllerMin(getActivity(), mHeadHolder.mIvImgThree, mHeadData.get(2).getRoom_cover(), 14);
                mHeadHolder.mTvNameThree.setText(mHeadData.get(2).getRoom_name());
                mHeadHolder.mTvNumThree.setText(mHeadData.get(2).getRoom_hot_rank_total_value() + "");

                FrescoExtKt.setControllerDefRes(mHeadHolder.mIvGIFThree, R.drawable.gif_icon_home_user_inroom);
                if ("Y".equals(mHeadData.get(2).getLive_status())) {
                    mHeadHolder.mIvGIFThree.setVisibility(View.VISIBLE);
                } else {
                    mHeadHolder.mIvGIFThree.setVisibility(View.GONE);
                }

            } else {
                FrescoConfig.getGlideGifController(getActivity(), mHeadHolder.mIvImgThree, R.drawable.logo, 14);
                mHeadHolder.mTvNameThree.setText(R.string.wait_you_to_rank);
                mHeadHolder.mTvNumThree.setText("—");
                mHeadHolder.mTvGoThree.setVisibility(View.GONE);
            }

        }
    }

    static class ViewHolder {

        @BindView(R.id.mIvImgTwo)
        ImageView mIvImgTwo;
        @BindView(R.id.mTvNameTwo)
        TextView mTvNameTwo;
        @BindView(R.id.mTvGoTwo)
        TextView mTvGoTwo;


        @BindView(R.id.mIvImgOne)
        ImageView mIvImgOne;
        @BindView(R.id.mTvNameOne)
        TextView mTvNameOne;
        @BindView(R.id.mTvGoOne)
        TextView mTvGoOne;


        @BindView(R.id.mIvImgThree)
        ImageView mIvImgThree;
        @BindView(R.id.mTvNameThree)
        TextView mTvNameThree;
        @BindView(R.id.mTvGoThree)
        TextView mTvGoThree;


        @BindView(R.id.mTvNumTwo)
        HnSkinTextView mTvNumTwo;
        @BindView(R.id.mTvNumOne)
        HnSkinTextView mTvNumOne;
        @BindView(R.id.mTvNumThree)
        HnSkinTextView mTvNumThree;


        @BindView(R.id.mLlRankTwo)
        LinearLayout mLlRankTwo;
        @BindView(R.id.mLlRankOne)
        LinearLayout mLlRankOne;
        @BindView(R.id.mLlRankThree)
        LinearLayout mLlRankThree;

        @BindView(R.id.mIvGIFOne)
        FrescoImageView mIvGIFOne;
        @BindView(R.id.mIvGIFTwo)
        FrescoImageView mIvGIFTwo;
        @BindView(R.id.mIvGIFThree)
        FrescoImageView mIvGIFThree;

        @BindView(R.id.mTvEmpty)
        TextView mTvEmpty;

        ViewHolder(View view) {
            ButterKnife.bind(this, view);
        }
    }

   
}