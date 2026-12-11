package com.yuyin.live.ui.community.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.hn.library.fresco.FrescoImageView;
import com.reslibrarytwo.bean.HnGiftSendSucceccBean;
import com.reslibrarytwo.event.HnGiftEvent;
import com.reslibrarytwo.model.HnCommunityRewardPeopleModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.community.adapter.HnCommunityRewardPeopleAdapter;
import com.yuyin.live.biz.HnCommunityBiz;
import com.yuyin.live.ui.gift.dialog.HnGiftDialog;
import com.yuyin.live.ui.gift.HnOnSendGiftListener;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 打赏的人
 */

public class HnCommunityDetailGiftActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoading;
    @BindView(R.id.mViewTop)
    View mViewTop;
    @BindView(R.id.mTvNum)
    TextView mTvNum;
    @BindView(R.id.mTvMyRankNum)
    TextView mTvMyRankNum;
    @BindView(R.id.mIvMyHead)
    FrescoImageView mIvMyHead;
    @BindView(R.id.mTvMyName)
    TextView mTvMyName;
    @BindView(R.id.mTvMyContribute)
    TextView mTvMyContribute;
    @BindView(R.id.mTvSend)
    TextView mTvSend;

    private List<HnCommunityRewardPeopleModel.DBean.ListBean> mData = new ArrayList<>();
    private HnCommunityRewardPeopleAdapter mAdapter;

    private HnCommunityBiz mCommunityBiz;
    private int mPage = 1;
    private View mEmptyLayout;

    private String mPostsId;

    public static void luncher(Activity activity, String postId,String name,String userId,String avatar) {
        activity.startActivity(new Intent(activity, HnCommunityDetailGiftActivity.class)
                .putExtra("postId", postId)
                .putExtra("name", name)
                .putExtra("userId", userId)
                .putExtra("avatar", avatar)
        );
    }


    @Override
    public int getContentViewId() {
        return R.layout.bbs_activity_community_detail_gift;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setImmersionStatue();
        setShowTitleBar(false);
        mPostsId = getIntent().getStringExtra("postId");
        mCommunityBiz = new HnCommunityBiz(this);
        mCommunityBiz.setBaseRequestStateListener(this);
        mLoading.setStatus(HnLoadingLayout.Loading);
        mLoading.setEmptyText(HnUiUtils.getString(R.string.now_no_data));


        initAdapter();
        initListener();

        FrescoExtKt.setControllerDefUrl(mIvMyHead, HnUserControl.getInstance().getUserAvatar());
        mTvMyName.setText(HnUserControl.getInstance().getUserName());
    }

    @Override
    public void getInitData() {
        mPage = 1;
        mCommunityBiz.getCommunityRewardPeople(mPage, mPostsId);

    }


    private void initAdapter() {

        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnCommunityRewardPeopleAdapter(mData);
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mAdapter);


        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());

        /**空数据*/
        mEmptyLayout = LayoutInflater.from(this).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data_community_gift));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);
    }

    private void initListener() {

        mRefresh.disableWhenHorizontalMove(true);
        mRefresh.setMode(PtrFrameLayout.Mode.NONE);

        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore() {
                mPage += 1;
                mCommunityBiz.getCommunityRewardPeople(mPage, mPostsId);
            }
        });

    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mCommunityBiz == null) return;
        closeRefresh(mRefresh);
        if (mCommunityBiz.Commnunity_RewardPeopleList.equals(type)) {
            showSuccessView();
            HnCommunityRewardPeopleModel model = (HnCommunityRewardPeopleModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
                setEmpty();
            } else {
                if (mPage == 1)
                    mData.clear();
                mData.addAll(model.getD().getList());
                if (mAdapter != null) {
                    mAdapter.notifyDataSetChanged();
                }
                HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
                setEmpty();

            }
            setMessage(model.getD());
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mCommunityBiz == null) return;
        closeRefresh(mRefresh);
        showSuccessView();
        if (mCommunityBiz.Commnunity_RewardPeopleList.equals(type)) {
            HnToastUtils.showToastShort(msg);
            setEmpty();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        }
    }

    private void setEmpty() {
        if (isFinishing()) return;
        if (mData == null || mData.size() < 1) {
            if (mAdapter != null && mEmptyLayout != null) {
                if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                mAdapter.setEmptyView(mEmptyLayout);
            }
        }
        setNetwork(mLoading);
    }
    private void setMessage(HnCommunityRewardPeopleModel.DBean bean){
        mTvNum.setText(String.format("%1s人送礼  %2s助力值",bean.getTotal_user_num(),bean.getTotal_coin()));
        mTvMyRankNum.setText(bean.getMy().getRank());
        mTvMyContribute.setText("助力值："+bean.getMy().getCoin());

    }

    /**
     * 有直播列表数据时调用
     */
    public void showSuccessView() {
        if (mLoading == null) return;
        setLoadViewState(HnLoadingLayout.Success, mLoading);
    }


    @OnClick({R.id.mIvFinish,R.id.mTvSend})
    public void onViewClicked(View view) {
        switch (view.getId()){
            case R.id.mTvSend:
                sendGiftDialog();
                break;
            case R.id.mIvFinish:
                finish();
                break;
        }

    }
    private void sendGiftDialog(){
        HnGiftDialog.newInstance(mPostsId, getIntent().getStringExtra("userId"),
                getIntent().getStringExtra("name"), getIntent().getStringExtra("avatar"),
                null, HnGiftDialog.SendUserCommunity, false)
                .setOnSendGiftListener(new HnOnSendGiftListener() {
                    @Override
                    public void onSuccess(HnGiftSendSucceccBean bean) {
                        if (isFinishing()) return;
                        setTipDialog(HnUiUtils.getString(R.string.send_gift_success), HnTipDialog.Builder.ICON_TYPE_SUCCESS);
                        mPage = 1;
                        mCommunityBiz.getCommunityRewardPeople(mPage, mPostsId);

                    }

                    @Override
                    public void onWall(String mRoomOrPostId, String mUserId, String mUserName, String mUserAvater, ArrayList<TtEnterRoomMessageModel.DBean.RoomSeatBean> mMicData, String mSendType, boolean mPublicChat, boolean mInRoom, HnGiftEvent mSelectGift) {

                    }
                }).show(getSupportFragmentManager(), "gift");
    }

}
