package com.yuyin.live.ui.userrank.all;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.edit.HnSkinTextView;
import com.reslibrarytwo.model.HnRankModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.userrank.HnRankBiz;
import com.yuyin.live.ui.userrank.adapter.HnRoomPartyRankAdapter;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

/**
 */

public class HnRoomPartyRankChildFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
//    @BindView(R.id.mRefresh)
//    PtrClassicFrameLayout mSpring;
    @BindView(R.id.mHnLoadingLayout)
    HnLoadingLayout mLoadingLayout;

    @BindView(R.id.mIvImgTwo)
    FrescoImageView mIvImgTwo;
    @BindView(R.id.mTvNameTwo)
    TextView mTvNameTwo;


    @BindView(R.id.mIvImgOne)
    FrescoImageView mIvImgOne;
    @BindView(R.id.mTvNameOne)
    TextView mTvNameOne;


    @BindView(R.id.mIvImgThree)
    FrescoImageView mIvImgThree;
    @BindView(R.id.mTvNameThree)
    TextView mTvNameThree;


    @BindView(R.id.mTvNumTwo)
    HnSkinTextView mTvNumTwo;
    @BindView(R.id.mTvNumOne)
    HnSkinTextView mTvNumOne;
    @BindView(R.id.mTvNumThree)
    HnSkinTextView mTvNumThree;


    @BindView(R.id.mLlRankTwo)
    RelativeLayout mLlRankTwo;
    @BindView(R.id.mLlRankOne)
    RelativeLayout mLlRankOne;
    @BindView(R.id.mLlRankThree)
    RelativeLayout mLlRankThree;

//    @BindView(R.id.lnScond)
//    LinearLayout lnScond;
//    @BindView(R.id.lnFirst)
//    LinearLayout lnFirst;
//    @BindView(R.id.lnThird)
//    LinearLayout lnThird;


    private HnRoomPartyRankAdapter mAdapter;
    private List<HnRankModel.DBean.RankBean> mData = new ArrayList<>();
    private List<HnRankModel.DBean.RankBean> mHeadData = new ArrayList<>();


//    private ViewHolder mHeadHolder;
    private View mHeadView;

    private HnRankBiz mRankBiz;
    private String mRoomId, mRankType = HnRankBiz.RANK_MODEL_DAY;
    private boolean mIsRick = false;
    private String rankType;

    public static HnRoomPartyRankChildFragment newInstance(String rankType) {
        HnRoomPartyRankChildFragment fragment = new HnRoomPartyRankChildFragment();
        Bundle bundle = new Bundle();
        bundle.putString("rankType", rankType); //榜单类型
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_room_child_rank_new;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mRoomId = getArguments().getString("roomId");
        mRankType = getArguments().getString("type", HnRankBiz.RANK_MODEL_DAY);
        mIsRick = getArguments().getBoolean("isRich", false);
        rankType = getArguments().getString("rankType");
        mRankBiz = new HnRankBiz(mActivity);
        mRankBiz.setListener(this);
        mLoadingLayout.setStatus(HnLoadingLayout.Loading);


        //适配器
        mAdapter = new HnRoomPartyRankAdapter(mIsRick, mData, mRankType, !"0".equals(mRoomId)&&!TextUtils.isEmpty(mRoomId));
        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        mRecycler.setAdapter(mAdapter);

        mHeadView = getLayoutInflater().inflate(R.layout.layout_room_rank_head, null);

        mIvImgOne.setOnClickListener(view -> {

            if (mHeadData.size() > 0 && !"N".equals(mHeadData.get(0).getUser_rank_show_flg())) {
                HnUserHomeActivity.luncher(mActivity, mHeadData.get(0).getUser_id());
            }
        });
        mIvImgTwo.setOnClickListener(view -> {
            if (mHeadData.size() > 1 && !"N".equals(mHeadData.get(1).getUser_rank_show_flg())) {
                HnUserHomeActivity.luncher(mActivity, mHeadData.get(1).getUser_id());
            }
        });
        mIvImgThree.setOnClickListener(view -> {
            if (mHeadData.size() > 2 && !"N".equals(mHeadData.get(2).getUser_rank_show_flg())) {
                HnUserHomeActivity.luncher(mActivity, mHeadData.get(2).getUser_id());
            }
        });

//        mAdapter.addHeaderView(mHeadView);
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (position >= mData.size()) return;
            if (!"N".equals(mData.get(position).getUser_rank_show_flg())) {
                HnUserHomeActivity.luncher(mActivity, mData.get(position).getUser_id());
            }
        });
        //错误重新加载
        mLoadingLayout.setOnReloadListener(v -> {
            mLoadingLayout.setStatus(HnLoadingLayout.Loading);
            fetchData();
        });
//        mSpring.setPtrHandler(new PtrDefaultHandler() {
//            @Override
//            public void onRefreshBegin(PtrFrameLayout frame) {
//                fetchData();
//            }
//        });
    }

    @Override
    public void fetchData() {
        mRankBiz.getRankData(mRoomId, mIsRick, mRankType);
    }

//    protected void refreshFinish() {
//        if (mSpring != null) mSpring.refreshComplete();
//    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mRankBiz == null) return;
        if (mRankBiz.RankData.equals(type)) {
            if (mActivity == null) return;
//            refreshFinish();
            setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
            HnRankModel model = (HnRankModel) obj;
            if (model.getD() == null || model.getD().getRank() == null || model.getD().getRank() == null) {
                setEmpty(HnUiUtils.getString(R.string.now_no_data));
                return;
            }
            mData.clear();
            mHeadData.clear();
            if (model.getD().getRank().size() > 3) {
                mHeadData.addAll(model.getD().getRank().subList(0, 3));
                mData.addAll(model.getD().getRank().subList(3, model.getD().getRank().size()));
                mAdapter.setThreeCoin(mHeadData.get(2).getRank_score());
            } else {
                mHeadData.addAll(model.getD().getRank());
            }
            setHeadMessage();
            if (mAdapter != null)
                mAdapter.notifyDataSetChanged();
            setEmpty(HnUiUtils.getString(R.string.now_no_data));

        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null) return;
        setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
//        refreshFinish();
        HnToastUtils.showToastShort(msg);
        setEmpty(HnUiUtils.getString(R.string.now_no_data));
    }

    protected void setEmpty(String content) {
        if (isAdded()) {
            if (mActivity == null) return;
            if (mAdapter == null || mLoadingLayout == null) return;
            if (mHeadData.size() < 1 && mData.size() < 1) {
                mLoadingLayout.setEmptyText("").setEmptyImage(R.drawable.icon_def_empty);
                setLoadViewState(HnLoadingLayout.Empty, mLoadingLayout);

            } else {
                setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
            }
//            if (mHeadHolder == null) return;
//            if (mData.size() < 1) {
//                mHeadHolder.mViewLine.setVisibility(View.INVISIBLE);
////                mRecycler.setBackgroundColor(ContextCompat.getColor(mActivity, R.color.transparent));
//            } else {
//                mHeadHolder.mViewLine.setVisibility(View.VISIBLE);
////                mRecycler.setBackgroundColor(ContextCompat.getColor(mActivity, R.color.main_item_bg));
//            }
            setNetwork(mLoadingLayout);
        }

    }

    private void setHeadMessage() {
        if (mHeadView == null || mActivity == null) return;

        if (HnRankBiz.RANK_MODEL_ALL.equals(mRankType)) {
            mTvNumOne.setVisibility(View.GONE);
            mTvNumTwo.setVisibility(View.GONE);
            mTvNumThree.setVisibility(View.GONE);
        } else {
            mTvNumOne.setVisibility(View.VISIBLE);
            mTvNumTwo.setVisibility(View.VISIBLE);
            mTvNumThree.setVisibility(View.VISIBLE);
        }
        if(!"0".equals(mRoomId)&&!TextUtils.isEmpty(mRoomId)){
            if (mIsRick) {
                mTvNumOne.setLeftDrawable(R.drawable.icon_coin_36);
                mTvNumTwo.setLeftDrawable(R.drawable.icon_coin_36);
                mTvNumThree.setLeftDrawable(R.drawable.icon_coin_36);
            } else {
                mTvNumOne.setLeftDrawable(R.drawable.icon_home_hot_value_gif_red);
                mTvNumTwo.setLeftDrawable(R.drawable.icon_home_hot_value_gif_red);
                mTvNumThree.setLeftDrawable(R.drawable.icon_home_hot_value_gif_red);
            }
        }

//        lnScond.setBackgroundResource(rankType.equals("0")?R.drawable.bg_rank_text_second:R.drawable.bg_rank_text_second_s);
//        lnFirst.setBackgroundResource(rankType.equals("0")?R.drawable.bg_rank_text_first:R.drawable.bg_rank_text_first_f);
//        lnThird.setBackgroundResource(rankType.equals("0")?R.drawable.bg_rank_text_third:R.drawable.bg_rank_text_third_t);


        if (mHeadData == null || mHeadData.size() < 1) {
            mLlRankOne.setVisibility(View.GONE);
            mLlRankTwo.setVisibility(View.GONE);
            mLlRankThree.setVisibility(View.GONE);
        } else {
            if (getActivity() == null || mActivity == null) return;
            if (mIsRick) {
                mTvNumOne.setLeftDrawable(R.drawable.icon_coin_36);
                mTvNumTwo.setLeftDrawable(R.drawable.icon_coin_36);
                mTvNumThree.setLeftDrawable(R.drawable.icon_coin_36);
            } else {
                mTvNumOne.setLeftDrawable(R.drawable.icon_home_hot_value_gif_red);
                mTvNumTwo.setLeftDrawable(R.drawable.icon_home_hot_value_gif_red);
                mTvNumThree.setLeftDrawable(R.drawable.icon_home_hot_value_gif_red);
            }

            if (mHeadData.size() == 1) {
                mLlRankOne.setVisibility(View.VISIBLE);
                mLlRankTwo.setVisibility(View.INVISIBLE);
                mLlRankThree.setVisibility(View.INVISIBLE);

                FrescoExtKt.setControllerDefUrlNoPlace(mIvImgOne,mHeadData.get(0).getUser_avatar());
                mTvNameOne.setText( HnColorfulNicknameUtil.buildNickname(mHeadData.get(0).getUser_nickname(), mHeadData.get(0).getUser_colorful_nickname()));
                mTvNumOne.setText(mHeadData.get(0).getRank_score()+"");
//                if("0".equals(mRoomId)||TextUtils.isEmpty(mRoomId)){
//                    mHeadHolder.mTvNumOne.setVisibility(View.GONE);
//                }
            } else if (mHeadData.size() == 2) {
                mLlRankOne.setVisibility(View.VISIBLE);
                mLlRankTwo.setVisibility(View.VISIBLE);
                mLlRankThree.setVisibility(View.INVISIBLE);
                //no1
                FrescoExtKt.setControllerDefUrlNoPlace(mIvImgOne,mHeadData.get(0).getUser_avatar());
                mTvNameOne.setText( HnColorfulNicknameUtil.buildNickname(mHeadData.get(0).getUser_nickname(), mHeadData.get(0).getUser_colorful_nickname()));

                mTvNumOne.setText(mHeadData.get(0).getRank_score()+"");

                //no2
                FrescoExtKt.setControllerDefUrlNoPlace(mIvImgTwo,mHeadData.get(1).getUser_avatar());
                mTvNameTwo.setText( HnColorfulNicknameUtil.buildNickname(mHeadData.get(1).getUser_nickname(), mHeadData.get(1).getUser_colorful_nickname()));
                mTvNumTwo.setText(mHeadData.get(1).getRank_score()+"");


//                if("0".equals(mRoomId)||TextUtils.isEmpty(mRoomId)){
//                    mHeadHolder.mTvNumOne.setVisibility(View.GONE);
//                    mHeadHolder.mTvNumTwo.setText("距前1名"+(mHeadData.get(0).getRank_score()-mHeadData.get(1).getRank_score()) );
//                }else {
//                    mHeadHolder.mTvNumTwo.setText(mHeadData.get(1).getRank_score() + "");
//                }

            } else if (mHeadData.size() == 3) {
                mLlRankOne.setVisibility(View.VISIBLE);
                mLlRankTwo.setVisibility(View.VISIBLE);
                mLlRankThree.setVisibility(View.VISIBLE);
                //no1
                FrescoExtKt.setControllerDefUrlNoPlace(mIvImgOne,mHeadData.get(0).getUser_avatar());
                mTvNameOne.setText( HnColorfulNicknameUtil.buildNickname(mHeadData.get(0).getUser_nickname(), mHeadData.get(0).getUser_colorful_nickname()));
                mTvNumOne.setText(mHeadData.get(0).getRank_score()+"");

                //no2
                FrescoExtKt.setControllerDefUrlNoPlace(mIvImgTwo,mHeadData.get(1).getUser_avatar());
                mTvNameTwo.setText( HnColorfulNicknameUtil.buildNickname(mHeadData.get(1).getUser_nickname(), mHeadData.get(1).getUser_colorful_nickname()));
                mTvNumTwo.setText(mHeadData.get(1).getRank_score()+"");


                //no3
                FrescoExtKt.setControllerDefUrlNoPlace(mIvImgThree,mHeadData.get(2).getUser_avatar());
                mTvNameThree.setText( HnColorfulNicknameUtil.buildNickname(mHeadData.get(2).getUser_nickname(), mHeadData.get(2).getUser_colorful_nickname()));
                mTvNumThree.setText(mHeadData.get(2).getRank_score()+"");
//
//                if("0".equals(mRoomId)||TextUtils.isEmpty(mRoomId)){
//                    mHeadHolder.mTvNumOne.setVisibility(View.GONE);
//                    mHeadHolder.mTvNumTwo.setText("距前1名"+(mHeadData.get(0).getRank_score()-mHeadData.get(1).getRank_score()) );
//                    mHeadHolder.mTvNumThree.setText("距前1名"+(mHeadData.get(1).getRank_score()-mHeadData.get(2).getRank_score()) );
//                }else {
//                    mHeadHolder.mTvNumTwo.setText(mHeadData.get(1).getRank_score() + "");
//                    mHeadHolder.mTvNumThree.setText(mHeadData.get(2).getRank_score() + "");
//                }
            }
        }
    }

    static class ViewHolder {

        @BindView(R.id.mIvImgTwo)
        FrescoImageView mIvImgTwo;
        @BindView(R.id.mTvNameTwo)
        TextView mTvNameTwo;


        @BindView(R.id.mIvImgOne)
        FrescoImageView mIvImgOne;
        @BindView(R.id.mTvNameOne)
        TextView mTvNameOne;


        @BindView(R.id.mIvImgThree)
        FrescoImageView mIvImgThree;
        @BindView(R.id.mTvNameThree)
        TextView mTvNameThree;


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

//        @BindView(R.id.mViewLine)
//        View mViewLine;

        ViewHolder(View view) {
            ButterKnife.bind(this, view);
        }
    }

}
