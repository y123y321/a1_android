package com.yuyin.live.ui.userrank.partyorlive;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.hn.library.control.HnAppConfigUtil;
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
import com.hn.library.utils.HnUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.hn.library.view.edit.HnSkinTextView;
import com.reslibrarytwo.model.HnPartyPkRankRoomModel;
import com.reslibrarytwo.model.HnRankPkWeekModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userrank.dialog.HnPkRuleDialog;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.track.HnTrackingConstant;
import com.yuyin.live.ui.userrank.HnRankBiz;
import com.yuyin.live.ui.userrank.adapter.HnRankPartyPkAdapter2;

import java.util.ArrayList;
import java.util.List;
import butterknife.BindView;

/**
 * 玩柚小时榜
 */

public class HnRankPartyPkFragment2 extends HnViewPagerBaseFragment implements BaseRequestStateListener {


    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mSpring;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadingLayout;


    private HnRankPartyPkAdapter2 mAdapter;
    private List<HnRankPkWeekModel.DBean.ListBean> mHeadData = new ArrayList<>();
    
    private HnRankBiz mRankBiz;
    private int mPage = 1;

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

    @BindView(R.id.llEmptyView)
    LinearLayout llEmptyView;
    @BindView(R.id.fivEmpty)
    FrescoImageView fivEmpty;

    @BindView(R.id.mIvGIF1)
    FrescoImageView mIvGIF1;
    @BindView(R.id.mIvGIF2)
    FrescoImageView mIvGIF2;
    @BindView(R.id.mIvGIF3)
    FrescoImageView mIvGIF3;

    public static HnRankPartyPkFragment2 newInstance() {
        HnRankPartyPkFragment2 fragment = new HnRankPartyPkFragment2();
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_rank_party_pk2;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mSpring.getLayoutParams();
        layoutParams.topMargin = HnUtils.dip2px(mActivity,36.0f);
        mSpring.setLayoutParams(layoutParams);



        initTop1("","","","");
        initTop2("","","","");
        initTop3("","","","");

        mRankBiz = new HnRankBiz(mActivity);
        mRankBiz.setListener(this);
        mLoadingLayout.setStatus(HnLoadingLayout.Loading);
        mLoadingLayout.setEmptyText(getString(R.string.party_rank_empty, HnAppConfigUtil.getAppName()));
        mLoadingLayout.setEmptyImage(R.drawable.icon_def_empty);
        LinearLayout.LayoutParams lp = (LinearLayout.LayoutParams) mLoadingLayout.getLayoutParams();
        lp.topMargin = HnUtils.dip2px(mActivity,16.0f);
        mLoadingLayout.setLayoutParams(lp);

        //适配器
        mAdapter = new HnRankPartyPkAdapter2(new ArrayList<>());
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore() {
                mPage += 1;
                fetchData();
            }
        });

        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        mRecycler.setAdapter(mAdapter);

        mLlRankOne.setOnClickListener(view -> {
            if (mHeadData.size() > 0) {
//                HnRoomEnterActivity.luncher(getActivity(),mHeadData.get(0).getRoom_id(),false,"0",null);
                HnRoomEnterActivity.actionStart(getActivity(),HnTrackingConstant.Companion.getENTER_ROOM_PARTY_RANK(),mHeadData.get(0).getRoom_id(),false,"0",null);
            }
        });

        mLlRankTwo.setOnClickListener(view -> {
            if (mHeadData.size() > 1) {
//                HnRoomEnterActivity.luncher(getActivity(),mHeadData.get(1).getRoom_id(),false,"0",null);
                HnRoomEnterActivity.actionStart(getActivity(),HnTrackingConstant.Companion.getENTER_ROOM_PARTY_RANK(),mHeadData.get(1).getRoom_id(),false,"0",null);
            }
        });
        mLlRankThree.setOnClickListener(view -> {
            if (mHeadData.size() > 2) {
//                HnRoomEnterActivity.luncher(getActivity(),mHeadData.get(2).getRoom_id(),false,"0",null);
                HnRoomEnterActivity.actionStart(getActivity(),HnTrackingConstant.Companion.getENTER_ROOM_PARTY_RANK(),mHeadData.get(2).getRoom_id(),false,"0",null);
            }
        });
        llEmptyView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mPage = 1;
                fetchData();
            }
        });
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mAdapter.getData().size()) return;
                HnRoomEnterActivity.actionStart(getActivity(), HnTrackingConstant.Companion.getENTER_ROOM_PARTY_RANK(), mAdapter.getData().get(position).getRoom_id(),false,"0",null);
            }
        });

        //错误重新加载
        mLoadingLayout.setOnReloadListener(v -> {
            mLoadingLayout.setStatus(HnLoadingLayout.Loading);
            mPage = 1;
            fetchData();
        });
        mSpring.setMode(PtrFrameLayout.Mode.REFRESH);
        mSpring.setPtrHandler(new PtrDefaultHandler() {

            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                fetchData();
            }
        });
    }

    private void initTop1(String url,String name,String num,String inPkFlg){
        if (mIvImgOne == null || mTvNameOne == null || mTvNumOne == null || mIvGIF1 == null) return;
        if (TextUtils.isEmpty(url) || TextUtils.isEmpty(name)){
            //默认
            FrescoExtKt.setControllerDefRes(mIvImgOne, R.drawable.icon_leave_for_wait);
            mTvNameOne.setText(R.string.wait_you_to_rank);
            mTvNumOne.setText("-");
        }else {
            FrescoExtKt.setControllerDefUrlNoPlace(mIvImgOne, url,FrescoExtKt.Width_Size_Max);
            mTvNameOne.setText(name);
            mTvNumOne.setText(num);
        }
        if ("Y".equals(inPkFlg)){
            mIvGIF1.setVisibility(View.VISIBLE);
            FrescoExtKt.setGlideGif(mIvGIF1,R.drawable.icon_gif_host_head);
        }else {
            mIvGIF1.setVisibility(View.GONE);
        }
    }

    private void initTop2(String url,String name,String num,String inPkFlg){
        if (mIvImgTwo == null || mTvNameTwo == null || mTvNumTwo == null || mIvGIF2 == null) return;
        if (TextUtils.isEmpty(url) || TextUtils.isEmpty(name)){
            //默认
            FrescoExtKt.setControllerDefRes(mIvImgTwo, R.drawable.icon_leave_for_wait);
            mTvNameTwo.setText(R.string.wait_you_to_rank);
            mTvNumTwo.setText("-");
        }else {
            FrescoExtKt.setControllerDefUrlNoPlace(mIvImgTwo, url,FrescoExtKt.Width_Size_Max);
            mTvNameTwo.setText(name);
            mTvNumTwo.setText(num);
        }

        if ("Y".equals(inPkFlg)){
            mIvGIF2.setVisibility(View.VISIBLE);
            FrescoExtKt.setGlideGif(mIvGIF2,R.drawable.icon_gif_host_head);
        }else {
            mIvGIF2.setVisibility(View.GONE);
        }
    }

    private void initTop3(String url,String name,String num,String inPkFlg){
        if (mIvImgThree == null || mTvNameThree == null || mTvNumThree == null) return;
        if (TextUtils.isEmpty(url) || TextUtils.isEmpty(name)){
            //默认
            FrescoExtKt.setControllerDefRes(mIvImgThree, R.drawable.icon_leave_for_wait);
            mTvNameThree.setText(R.string.wait_you_to_rank);
            mTvNumThree.setText("-");
        }else {
            FrescoExtKt.setControllerDefUrlNoPlace(mIvImgThree, url,FrescoExtKt.Width_Size_Max);
            mTvNameThree.setText(name);
            mTvNumThree.setText(num);
        }

        if ("Y".equals(inPkFlg)){
            mIvGIF3.setVisibility(View.VISIBLE);
            FrescoExtKt.setGlideGif(mIvGIF3,R.drawable.icon_gif_host_head);
        }else {
            mIvGIF3.setVisibility(View.GONE);
        }
    }

    @Override
    public void fetchData() {
        mRankBiz.getPkingRoom();
        mRankBiz.getPkWeekRankData(mPage);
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
        if (HnRankBiz.ROOMPKING.equals(type)){
            HnPartyPkRankRoomModel model = (HnPartyPkRankRoomModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null){
                return;
            }
            mQuestionUrl = model.getD().getRule_url();
        }else if (HnRankBiz.ROOMPKWEEK.equals(type)){
            if (mActivity == null) return;
            refreshFinish();
            HnRankPkWeekModel model = (HnRankPkWeekModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null ) {
                setEmpty();
                return;
            }
            if (mPage == 1) {
                mHeadData.clear();
                mAdapter.getData().clear();
                if (model.getD().getList().size() > 3) {
                    mHeadData.addAll(model.getD().getList().subList(0, 3));
                    mAdapter.getData().addAll(model.getD().getList().subList(3, model.getD().getList().size()));
                } else {
                    mHeadData.addAll(model.getD().getList());
                }
            } else {
                mAdapter.getData().addAll(model.getD().getList().subList(3, model.getD().getList().size()));
            }

            if (mAdapter != null){
                mAdapter.notifyDataSetChanged();
            }
        }

        setHeadMessage();
        setEmpty();
        HnUiUtils.setRefreshMode(mAdapter, mPage, mPage == 1 ? 17 : 20, mAdapter.getData().size());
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
//                setLoadViewState(HnLoadingLayout.Empty, mLoadingLayout);
            } else {
                setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
            }
            if (mAdapter.getData().size() < 1) {
                if (mHeadData.size() == 0){
                    initTop1("","","","");
                    initTop2("","","","");
                    initTop3("","","","");
                }

                if (mHeadData.size() == 1){
                    initTop2("","","","");
                    initTop3("","","","");
                }

                if (mHeadData.size() == 2){
                    initTop3("","","","");
                }

                llEmptyView.setVisibility(View.VISIBLE);
                FrescoExtKt.setControllerDefRes(fivEmpty, R.drawable.icon_def_empty,FrescoExtKt.Width_Size_Max);
            } else {
                llEmptyView.setVisibility(View.GONE);
            }
            setNetwork(mLoadingLayout);
        }

    }

    private void setHeadMessage() {
        if (mActivity == null) return;
        if (mHeadData == null || mHeadData.size() < 1) {

        } else {
            if (getActivity() == null || mActivity == null) return;
            mLlRankOne.setVisibility(View.VISIBLE);
            mLlRankTwo.setVisibility(View.VISIBLE);
            mLlRankThree.setVisibility(View.VISIBLE);

            if (mHeadData.size() > 0) {
                initTop1(
                        mHeadData.get(0).getRoom_cover(),
                        mHeadData.get(0).getRoom_name(),
                        mHeadData.get(0).getScore()+"",
                        mHeadData.get(0).getIn_pk_flg());
            }
            if (mHeadData.size() > 1) {
                initTop2(
                        mHeadData.get(1).getRoom_cover(),
                        mHeadData.get(1).getRoom_name(),
                        mHeadData.get(1).getScore()+"",
                        mHeadData.get(1).getIn_pk_flg());
            } else {
                initTop2("","","","");
            }
            if (mHeadData.size() > 2) {
                initTop3(
                        mHeadData.get(2).getRoom_cover(),
                        mHeadData.get(2).getRoom_name(),
                        mHeadData.get(2).getScore()+"",
                        mHeadData.get(2).getIn_pk_flg());
            } else {
                initTop3("","","","");
            }
        }
    }

    private String mQuestionUrl;

    void showQuestionDialog(){
        if (!TextUtils.isEmpty(mQuestionUrl)){
            HnPkRuleDialog.newInstance(mQuestionUrl).show(getChildFragmentManager(),"");
        }
    }

}
