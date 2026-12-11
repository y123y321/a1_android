package com.yuyin.live.ui.community.fragment;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.utils.HnLogUtils;
import com.rance.chatui.util.MediaManager;
import com.reslibrarytwo.bean.HnGiftSendSucceccBean;
import com.reslibrarytwo.event.EventBusBean;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.config.HnConstants;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.hn.library.dialog.HnTipDialog;
import com.reslibrarytwo.event.HnGiftEvent;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.community.adapter.HsCommunityAdapter;
import com.yuyin.live.biz.HnCommunityBiz;
import com.yuyin.live.ui.community.dialog.HnCommunityFunDialog;
import com.hn.library.control.HnUserControl;
import com.reslibrarytwo.model.HnCommunityListModel;
import com.reslibrarytwo.model.HnCommunityPopModel;
import com.videolibrary.jzvd.JZMediaManager;
import com.videolibrary.jzvd.Jzvd;
import com.videolibrary.jzvd.JzvdMgr;
import com.yuyin.live.ui.gift.dialog.HnGiftDialog;
import com.yuyin.live.ui.gift.HnOnSendGiftListener;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 * Copyright (C) 2017,  All rights reserved.
 * 类描述：首页 分类直播
 * 创建人：mj
 * 创建时间：2017/3/6 16:16
 * 修改人：mj
 * 修改时间：2017/3/6 16:16
 * 修改备注：
 * Version:  1.0.0
 */
public class HnCommunityFollowFragment extends HnViewPagerBaseFragment implements HnLoadingLayout.OnReloadListener, BaseRequestStateListener {
    @BindView(R.id.recyclerview)
    RecyclerView mRecyclerView;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mPtr;
    @BindView(R.id.loading)
    HnLoadingLayout mLoading;

    private View mEmptyLayout;

    /**
     * 页数
     */
    private int mPage = 1;
    /**
     * 业务逻辑类，处理首页业务
     */
    private HnCommunityBiz mCommunityBiz;

    /**
     * 热门直播列表适配器
     */
    private HsCommunityAdapter mAdapter;
    /**
     * 直播列表数据源
     */
    private List<HnCommunityListModel.DBean.ItemsBean> mDatas = new ArrayList<>();

    private String mCommunityType = HnCommunityBiz.CommunityFollow;


    public static HnCommunityFollowFragment getInstance() {
        HnCommunityFollowFragment fragment = new HnCommunityFollowFragment();
        return fragment;
    }

    @Override
    public int getContentViewId() {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        return R.layout.bbs_fragment_community_list;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mLoading.setStatus(HnLoadingLayout.Loading);
        mLoading.setEmptyText(getString(R.string.now_no_data));
        mLoading.setOnReloadListener(this);
        mCommunityBiz = new HnCommunityBiz(mActivity);
        mCommunityBiz.setBaseRequestStateListener(this);
        mCommunityType = getArguments().getString("cateId", HnCommunityBiz.CommunityFollow);
        //初始化适配器
        initAdapter();
        //事件监听
        initEvent();
        mPtr.setFocusableInTouchMode(true);
        mPtr.requestFocus();
    }

    @Override
    public void fetchData() {
        mPage = 1;
        getData();
    }

    /**
     * 初始化适配器
     */
    private void initAdapter() {
        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecyclerView.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);

        if (HnCommunityBiz.CommunityFollow.equals(mCommunityType)) {
            mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data_follow_user_video));
        } else if (HnCommunityBiz.CommunityMine.equals(mCommunityType)) {
            mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data_mine_community));
        } else if (HnCommunityBiz.CommunityLike.equals(mCommunityType)) {
            mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data_like_community));
        } else {
            mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        }

        mLoadLayout.setStatus(HnLoadingLayout.Empty);
        mRecyclerView.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HsCommunityAdapter(mDatas,false,false);
        mRecyclerView.setHasFixedSize(true);
        mRecyclerView.setAdapter(mAdapter);

        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mDatas.size()) return;
                if (view.getId() == R.id.mIvImag) {
                    HnUserHomeActivity.luncher(mActivity, mDatas.get(position).getUser_id());
                } else if (view.getId() == R.id.mTvZanNum) {
                    if (TextUtils.isEmpty(mDatas.get(position).getPosts_like_id()) || "0".equals(mDatas.get(position).getPosts_like_id())) {
                        mCommunityBiz.setCommunityZan(mDatas.get(position).getShort_posts_id(), "Y", position);
                    } else {
                        mCommunityBiz.setCommunityZan(mDatas.get(position).getShort_posts_id(), "N", position);
                    }
                } else if (view.getId() == R.id.mTvReport) {
                    showPopWindow(mDatas.get(position).getShort_posts_id(), mDatas.get(position).getUser_id(), position);
                }else if(view.getId()==R.id.mTvGiftNum){
                    HnGiftDialog.newInstance(mDatas.get(position).getShort_posts_id(), mDatas.get(position).getUser_id(),
                            mDatas.get(position).getUser_nickname(),mDatas.get(position).getUser_avatar(),
                            null, HnGiftDialog.SendUserCommunity,false)
                            .setOnSendGiftListener(new HnOnSendGiftListener() {
                                @Override
                                public void onSuccess(HnGiftSendSucceccBean bean) {
                                    if (getActivity()==null||mActivity==null) return;
                                    HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.send_gift_success));
                                    if (position < mDatas.size()){
                                        mDatas.get(position).setShort_posts_gift_num(mDatas.get(position).getShort_posts_gift_num() + 1);
                                        if (mAdapter != null) mAdapter.notifyItemChanged(position);
                                    }
                                }

                                @Override
                                public void onWall(String mRoomOrPostId, String mUserId, String mUserName, String mUserAvater, ArrayList<TtEnterRoomMessageModel.DBean.RoomSeatBean> mMicData, String mSendType, boolean mPublicChat, boolean mInRoom, HnGiftEvent mSelectGift) {

                                }
                            }).show(mActivity.getSupportFragmentManager(), "gift");
                }
            }
        });
    }

    /**
     * 事件监听
     */
    protected void initEvent() {
        //刷新监听
        mPtr.setMode(PtrFrameLayout.Mode.REFRESH);
        mPtr.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                getData();
            }
        });
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore() {
                mPage = mPage + 1;
                getData();
            }
        });


        mRecyclerView.addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() {
            @Override
            public void onChildViewAttachedToWindow(View view) {
            }

            @Override
            public void onChildViewDetachedFromWindow(View view) {
                Jzvd jzvd = view.findViewById(R.id.mVideoplayer);
                if (jzvd != null && jzvd.jzDataSource != null && jzvd.jzDataSource.containsTheUrl(JZMediaManager.getCurrentUrl())) {
                    Jzvd currentJzvd = JzvdMgr.getCurrentJzvd();
                    if (currentJzvd != null && currentJzvd.currentScreen != Jzvd.SCREEN_WINDOW_FULLSCREEN) {
                        Jzvd.releaseAllVideos();
                    }
                }
            }
        });
    }

    @Override
    public void onPause() {
        super.onPause();
        Jzvd.releaseAllVideos();
        MediaManager.pause();
        HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
        MediaManager.release();
    }


    /**
     * 重新加载
     *
     * @param v
     */
    @Override
    public void onReload(View v) {
        fetchData();
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mLoading == null || mCommunityBiz == null) return;
        if (mCommunityBiz.Commnunity_List.equals(type)) {
            HnCommunityListModel model = (HnCommunityListModel) obj;
            mActivity.closeRefresh(mPtr);
            showSuccessView();
            if (model != null && model.getD() != null) {
                updateUI(model.getD());
            } else {
                if (mPage == 1 || mAdapter.getItemCount() < 1) {
                    mDatas.clear();
                    mAdapter.setNewData(mDatas);
                    showEmptyView();
                }
            }
        } else if (mCommunityBiz.Commnunity_Zan.equals(type)) {
            if (TextUtils.isEmpty(response)) return;
            int item = Integer.parseInt(obj.toString());
            if (item >= mDatas.size()) return;
            if (TextUtils.isEmpty(mDatas.get(item).getPosts_like_id()) || "0".equals(mDatas.get(item).getPosts_like_id())) {
                mDatas.get(item).setPosts_like_id(response);
            } else {
                mDatas.get(item).setPosts_like_id(null);
            }
            if (mAdapter != null) mAdapter.notifyItemChanged(item);

        } else if (mCommunityBiz.Commnunity_Delete.equals(type)) {
            if (TextUtils.isEmpty(response)) return;
            int item = Integer.parseInt(obj.toString());
            mActivity.setTipDialog("删除成功", HnTipDialog.Builder.ICON_TYPE_SUCCESS);
            if (item >= mDatas.size() || item < 0) return;
            mDatas.remove(item);
            if (mAdapter != null) mAdapter.notifyItemRemoved(item);

        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mLoading == null || mCommunityBiz == null) return;
        if (mCommunityBiz.Commnunity_List.equals(type)) {
            mActivity.closeRefresh(mPtr);
            showSuccessView();
            if (mPage == 1 || mAdapter.getItemCount() < 1) {
                showEmptyView();
            }
            HnToastUtils.showToastShort(msg);
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mDatas.size());
        } else if (mCommunityBiz.Commnunity_Zan.equals(type)) {
            HnToastUtils.showCenterToast( msg);
        } else {
            HnToastUtils.showCenterToast( msg);
        }
    }


    /**
     * 更新界面数据
     *
     * @param data 首页数据
     */
    private void updateUI(HnCommunityListModel.DBean data) {
        //直播列表
        if (data.getItems() != null && mAdapter != null) {
            if (data.getItems().size() > 0) {
                if (mPage == 1) {
                    mDatas.clear();
                }
                mDatas.addAll(data.getItems());
                if (mAdapter != null) mAdapter.notifyDataSetChanged();
            }
        }
        showEmptyView();
        HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mDatas.size());
    }

    /**
     * 有直播列表数据时调用
     */
    public void showSuccessView() {
        if (mLoading == null) return;
        mActivity.setLoadViewState(HnLoadingLayout.Success, mLoading);
    }

    /**
     * 没有直播列表数据时调用
     */
    public void showEmptyView() {
        mActivity.setLoadViewState(HnLoadingLayout.Success, mLoading);
        if (mDatas == null || mDatas.size() < 1) {
            if (mAdapter != null && mEmptyLayout != null) {
                if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                mAdapter.setEmptyView(mEmptyLayout);
            }
        }
        setNetwork(mLoading);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void setDataChange(EventBusBean bean) {
        if (bean == null) return;
        if (HnConstants.EventBus.Community_Detail_Click_Zan.equals(bean.getType())) {
            String id = bean.getObj().toString();
            if (!TextUtils.isEmpty(id)) {
                for (int i = 0; i < mDatas.size(); i++) {
                    if (id.equals(mDatas.get(i).getShort_posts_id())) {
                        if (1 == bean.getPos()) {
                            mDatas.get(i).setPosts_like_id(id);
                            mDatas.get(i).setShort_posts_like_num(mDatas.get(i).getShort_posts_like_num() + 1);
                        } else {
                            mDatas.get(i).setPosts_like_id(null);
                            mDatas.get(i).setShort_posts_like_num(mDatas.get(i).getShort_posts_like_num() - 1);
                        }
                        if (mAdapter != null) mAdapter.notifyItemChanged(i);
                        break;
                    }
                }
            }
        } else if (HnConstants.EventBus.Community_Comment.equals(bean.getType())) {
            String id = bean.getObj().toString();
            if (!TextUtils.isEmpty(id)) {
                for (int i = 0; i < mDatas.size(); i++) {
                    if (id.equals(mDatas.get(i).getShort_posts_id())) {
                        if (1 == bean.getPos()) {
                            mDatas.get(i).setShort_posts_comment_num(mDatas.get(i).getShort_posts_comment_num() + 1);
                        } else {
                            mDatas.get(i).setShort_posts_comment_num(mDatas.get(i).getShort_posts_comment_num() - 1);
                        }
                        if (mAdapter != null) mAdapter.notifyItemChanged(i);
                        break;
                    }
                }
            }

        } else if (HnConstants.EventBus.Community_Comment_Delete_Success.equals(bean.getType())) {
            String id = bean.getObj().toString();
            if (!TextUtils.isEmpty(id)) {
                for (int i = 0; i < mDatas.size(); i++) {
                    if (id.equals(mDatas.get(i).getShort_posts_id())) {
                        mDatas.get(i).setShort_posts_comment_num(bean.getPos());
                        if (mAdapter != null) mAdapter.notifyItemChanged(i);
                        break;
                    }
                }
            }
        }
    }


    @Override
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    private void getData() {
        mCommunityBiz.getCommunityData(mPage, mCommunityType);
    }

    @Override
    public void gotoTop() {
        super.gotoTop();
        if (mRecyclerView != null && mDatas != null && mDatas.size() > 0)
            mRecyclerView.scrollToPosition(0);
    }

    //#################################################  弹窗  ###############################################################


    private void showPopWindow(String postId, String userId, int position) {

        String popType;
        if (TextUtils.isEmpty(userId) || !userId.equals(HnUserControl.getInstance().getUserInfo().getUser_id())) {
            popType = HnCommunityPopModel.CommunityListAndDetail;
        } else {
            popType = HnCommunityPopModel.CommunityMine;
        }

        HnCommunityFunDialog.newInstance(popType, userId, postId, position).setOnItemClickListener(new HnCommunityFunDialog.OnItemClickListener() {
            @Override
            public void itemClick(int type, String postId, int mPostItemPosition) {
                if (mActivity == null) return;
                if (HnCommunityPopModel.DELETE == type) {
                    mActivity.setTipDialog("删除成功", HnTipDialog.Builder.ICON_TYPE_SUCCESS);
                    if (mPostItemPosition >= mDatas.size() || mPostItemPosition < 0) return;
                    mDatas.remove(mPostItemPosition);
                    if (mAdapter != null) mAdapter.notifyItemRemoved(mPostItemPosition);

                }
            }
        }).show(mActivity.getSupportFragmentManager(), "communityFun");

    }

}
