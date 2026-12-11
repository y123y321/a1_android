package com.yuyin.live.ui.community.fragment;


import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.config.HnConstants;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.lzy.okgo.OkGo;
import com.rance.chatui.util.MediaManager;
import com.reslibrarytwo.bean.HnChatFriendMsgBean;
import com.reslibrarytwo.bean.HnGiftSendSucceccBean;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.event.HnGiftEvent;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnCommunityListModel;
import com.reslibrarytwo.model.HnCommunityPopModel;
import com.videolibrary.jzvd.JZMediaManager;
import com.videolibrary.jzvd.Jzvd;
import com.videolibrary.jzvd.JzvdMgr;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnCommunityBiz;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;
import com.yuyin.live.ui.chat.activity.HnChatActivity;
import com.yuyin.live.ui.community.adapter.HsCommunityAdapter;
import com.yuyin.live.ui.community.dialog.HnCommunityFunDialog;
import com.yuyin.live.ui.gift.HnOnSendGiftListener;
import com.yuyin.live.ui.gift.dialog.HnGiftDialog;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;

import butterknife.BindView;

/**
 * 动态-热门&&最新
 */

public class HnCommunityChildFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {
    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoading;


    private HsCommunityAdapter mAdapter;
    private HnCommunityBiz mCommunityBiz;
    private int mPage = 1;
    private View mEmptyLayout;

    private String mType = HnCommunityBiz.CommunitySelection;
    private String mTagId;

    public static HnCommunityChildFragment getInstance() {
        HnCommunityChildFragment fragment = new HnCommunityChildFragment();
        return fragment;
    }


    @Override
    public int getContentViewId() {
        return R.layout.common_layout;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        mCommunityBiz = new HnCommunityBiz(mActivity);
        mCommunityBiz.setBaseRequestStateListener(this);
        mLoading.setStatus(HnLoadingLayout.Loading);
        mType = getArguments().getString("type", HnCommunityBiz.CommunitySelection);
        mTagId = getArguments().getString("id", "");
//        mLoading.setHintTextColor(Color.WHITE);
        mLoading.setEmptyImage(R.drawable.icon_def_empty).setEmptyText(HnUiUtils.getString(R.string.now_no_data_mine_community));
        mLoading.setOnReloadListener(new HnLoadingLayout.OnReloadListener() {
            @Override
            public void onReload(View v) {
                fetchData();
            }
        });

        initAdapter();
        initListener();

    }


    @Override
    public void fetchData() {
        mPage = 1;
        mCommunityBiz.getCommunityData(mPage, mType, mTagId, true);
    }


    private void initAdapter() {
        if (mActivity == null) return;
        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HsCommunityAdapter(new ArrayList<>());
        mAdapter.setRecommCommunity(HnCommunityBiz.CommunitySelection.equals(mType));
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mAdapter);


        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mAdapter.getDefItemCount()) return;
                if (view.getId() == R.id.mIvImag) {
                    HnUserHomeActivity.luncher(mActivity, mAdapter.getItem(position).getUser_id());
                } else if (view.getId() == R.id.mTvZanNum) {
                    if (TextUtils.isEmpty(mAdapter.getItem(position).getPosts_like_id()) || "0".equals(mAdapter.getItem(position).getPosts_like_id())) {
                        mCommunityBiz.setCommunityZan(mAdapter.getItem(position).getShort_posts_id(), "Y", position);
                    } else {
                        mCommunityBiz.setCommunityZan(mAdapter.getItem(position).getShort_posts_id(), "N", position);
                    }
                } else if (view.getId() == R.id.mTvReport) {
                    showPopWindow(mAdapter.getItem(position).getShort_posts_id(), mAdapter.getItem(position).getUser_id(), position);
                } else if (view.getId() == R.id.mTvGiftNum) {
                    HnGiftDialog.newInstance(mAdapter.getItem(position).getShort_posts_id(), mAdapter.getItem(position).getUser_id(),
                            mAdapter.getItem(position).getUser_nickname(), mAdapter.getItem(position).getUser_avatar(),
                            null, HnGiftDialog.SendUserCommunity, false)
                            .setOnSendGiftListener(new HnOnSendGiftListener() {
                                @Override
                                public void onSuccess(HnGiftSendSucceccBean bean) {
                                    if (getActivity() == null || mActivity == null) return;
                                    HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.send_gift_success));
                                    if (position < mAdapter.getDefItemCount()) {
                                        mAdapter.getItem(position).setShort_posts_gift_num(mAdapter.getItem(position).getShort_posts_gift_num() + 1);
                                        if (mAdapter != null) mAdapter.notifyItemChanged(position);
                                    }
                                }

                                @Override
                                public void onWall(String mRoomOrPostId, String mUserId, String mUserName, String mUserAvater, ArrayList<TtEnterRoomMessageModel.DBean.RoomSeatBean> mMicData, String mSendType, boolean mPublicChat, boolean mInRoom, HnGiftEvent mSelectGift) {

                                }
                            }).show(mActivity.getSupportFragmentManager(), "gift");
                } else if (view.getId() == R.id.chatTv) {
                    if (isChecking) return;
                    isChecking = true;
                    HnCommunityListModel.DBean.ItemsBean item = mAdapter.getItem(position);
                    HnHashMap mParam = new HnHashMap();
                    mParam.put("toUserId", item.getUser_id());
                    final Activity act = getActivity();
                    OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl("/user/call/strangerMsg"))
                            .params(mParam)
                            .tag("strangerMsg")
                            .execute(new JsonCallback<BaseResponseModel>() {
                                @Override
                                public void onRequestSuccess(BaseResponseModel model, String response) {
                                    if (act == null || act.isDestroyed() || act.isFinishing())
                                        return;
                                    HnChatActivity.luncher(act,
                                            new HnChatFriendMsgBean(item.getUser_id(),
                                                    item.getUser_avatar(),
                                                    item.getUser_nickname(),
                                                    item.getUser_frame_source(),
                                                    item.getUser_bubble_info()),
                                            false);
                                }

                                @Override
                                public void onRequestFailure(int code, String msg) {
                                    isChecking = false;
                                    HnToastUtils.showToastShort(TextUtils.isEmpty(msg) ? "请稍后再试" : msg);
                                }
                            });
                }
            }
        });

        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
//        mLoadLayout.setHintTextColor(Color.WHITE);
        mLoadLayout.setEmptyImage(R.drawable.icon_def_empty).setEmptyText(HnUiUtils.getString(R.string.now_no_data_mine_community));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);
    }

    private void initListener() {

        mRefresh.disableWhenHorizontalMove(true);
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);

        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore() {
                mPage += 1;
                mCommunityBiz.getCommunityData(mPage, mType, mTagId, true);
            }
        });
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                fetchData();
            }
        });

        mRecycler.addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() {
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
        MediaManager.pause();
        MediaManager.release();
        Jzvd.releaseAllVideos();
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mCommunityBiz == null) return;

        if (mCommunityBiz.Commnunity_List.equals(type)) {
            HnCommunityListModel model = (HnCommunityListModel) obj;
            HnUiUtils.closeRefresh(mRefresh);
            if (model != null && model.getD() != null && model.getD().getItems() != null) {
                if (mPage == 1) {
                    mAdapter.setList(model.getD().getItems());
                } else {
                    mAdapter.addData(model.getD().getItems());
                }
            }
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.getDefItemCount());
            HnUiUtils.showEmptyView(mLoading,mAdapter.getDefItemCount(),mAdapter,mEmptyLayout);

        } else if (mCommunityBiz.Commnunity_Zan.equals(type)) {
            if (TextUtils.isEmpty(response)) return;
            int item = Integer.parseInt(obj.toString());
            if (item >= mAdapter.getDefItemCount()) return;
            if (TextUtils.isEmpty(mAdapter.getItem(item).getPosts_like_id()) || "0".equals(mAdapter.getItem(item).getPosts_like_id())) {
                mAdapter.getItem(item).setPosts_like_id(response);
                mAdapter.getItem(item).setShort_posts_like_num(mAdapter.getItem(item).getShort_posts_like_num() + 1);
            } else {
                mAdapter.getItem(item).setPosts_like_id(null);
                mAdapter.getItem(item).setShort_posts_like_num(mAdapter.getItem(item).getShort_posts_like_num() - 1);
            }
            if (mAdapter != null) mAdapter.notifyItemChanged(item, "like");
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mCommunityBiz == null) return;

        if (mCommunityBiz.Commnunity_List.equals(type)) {
            HnToastUtils.showCenterToast(msg);
            HnUiUtils.closeRefresh(mRefresh);
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.getDefItemCount());
            HnUiUtils.showEmptyView(mLoading,mAdapter.getDefItemCount(),mAdapter,mEmptyLayout);

        } else if (mCommunityBiz.Commnunity_Zan.equals(type)) {
            HnToastUtils.showCenterToast(msg);
        } else {
            HnToastUtils.showCenterToast(msg);
        }
    }

    private boolean isChecking = false;
    @Override
    public void onStop() {
        super.onStop();
        isChecking = false;
        OkGo.cancelTag(OkGo.getInstance().getOkHttpClient(), "strangerMsg");
    }


    @Subscribe(threadMode = ThreadMode.MAIN)
    public void setDataChange(EventBusBean bean) {
        if (bean == null) return;
        if (HnConstants.EventBus.Community_Detail_Click_Zan.equals(bean.getType())) {
            String id = bean.getObj().toString();
            if (!TextUtils.isEmpty(id)) {
                for (int i = 0; i < mAdapter.getDefItemCount(); i++) {
                    if (id.equals(mAdapter.getItem(i).getShort_posts_id())) {
                        if (1 == bean.getPos()) {
                            mAdapter.getItem(i).setPosts_like_id(id);
                            mAdapter.getItem(i).setShort_posts_like_num(mAdapter.getItem(i).getShort_posts_like_num() + 1);
                        } else {
                            mAdapter.getItem(i).setPosts_like_id(null);
                            mAdapter.getItem(i).setShort_posts_like_num(mAdapter.getItem(i).getShort_posts_like_num() - 1);
                        }
                        if (mAdapter != null) mAdapter.notifyItemChanged(i);
                        break;
                    }
                }
            }
        } else if (HnConstants.EventBus.Community_Comment.equals(bean.getType())) {
            String id = bean.getObj().toString();
            if (!TextUtils.isEmpty(id)) {
                for (int i = 0; i < mAdapter.getDefItemCount(); i++) {
                    if (id.equals(mAdapter.getItem(i).getShort_posts_id())) {
                        if (1 == bean.getPos()) {
                            mAdapter.getItem(i).setShort_posts_comment_num(mAdapter.getItem(i).getShort_posts_comment_num() + 1);
                        } else {
                            mAdapter.getItem(i).setShort_posts_comment_num(mAdapter.getItem(i).getShort_posts_comment_num() - 1);
                        }
                        if (mAdapter != null) mAdapter.notifyItemChanged(i);
                        break;
                    }
                }
            }

        } else if (HnConstants.EventBus.Community_Comment_Delete_Success.equals(bean.getType())) {
            String id = bean.getObj().toString();
            if (!TextUtils.isEmpty(id)) {
                for (int i = 0; i < mAdapter.getDefItemCount(); i++) {
                    if (id.equals(mAdapter.getItem(i).getShort_posts_id())) {
                        mAdapter.getItem(i).setShort_posts_comment_num(bean.getPos());
                        if (mAdapter != null) mAdapter.notifyItemChanged(i);
                        break;
                    }
                }
            }
        } else if (HnConstants.EventBus.Community_Punlish_Success.equals(bean.getType())) {
            if (HnCommunityBiz.CommunityNew.equals(mType)) {
                mPage = 1;
                mCommunityBiz.getCommunityData(mPage, mType, mTagId, true);
            }
        }
    }


    @Override
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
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
                    if (mPostItemPosition >= mAdapter.getDefItemCount() || mPostItemPosition < 0)
                        return;
                    mAdapter.removeAt(mPostItemPosition);
                }
            }
        }).show(mActivity.getSupportFragmentManager(), "communityFun");
    }
}
