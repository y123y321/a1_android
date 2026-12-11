package com.yuyin.live.ui.userhome.activity;

import android.app.Activity;
import android.content.Intent;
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
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.rance.chatui.util.MediaManager;
import com.reslibrarytwo.model.HnCommunityListModel;
import com.reslibrarytwo.model.HnCommunityPopModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.community.adapter.HnCommunityVoiceAdapter;
import com.yuyin.live.biz.HnCommunityBiz;
import com.yuyin.live.ui.community.dialog.HnCommunityFunDialog;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 * 类描述：查看他人动态
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnUserHomeVoiceActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoading;
    private List<HnCommunityListModel.DBean.ItemsBean> mData = new ArrayList<>();
    private HnCommunityVoiceAdapter mAdapter;

    private HnCommunityBiz mCommunityBiz;
    private int mPage = 1;
    private View mEmptyLayout;
    private String mUserId;


    public static void luncher(Activity activity,String uid,String name) {
        activity.startActivity(new Intent(activity,HnUserHomeVoiceActivity.class)
                .putExtra("uid",uid)
                .putExtra("name",name)
        );
    }

    @Override
    public int getContentViewId() {
        return R.layout.bbs_fragment_community_list;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowBack(true);
        mUserId = getIntent().getStringExtra("uid");
        setTitle(getIntent().getStringExtra("name")+"的声控动态");
        mCommunityBiz = new HnCommunityBiz(this);
        mCommunityBiz.setBaseRequestStateListener(this);
        mLoading.setStatus(HnLoadingLayout.Loading);
        mLoading.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoading.setOnReloadListener(new HnLoadingLayout.OnReloadListener() {
            @Override
            public void onReload(View v) {
                getInitData();
            }
        });


        initAdapter();
        initListener();
    }

    @Override
    public void getInitData() {
        mPage = 1;
        mCommunityBiz.getCommunityData(mPage, mUserId, null, true,null);
    }




    private void initAdapter() {
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnCommunityVoiceAdapter(mData);
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mAdapter);


        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mData.size()) return;
                if (view.getId() == R.id.mTvZanNum) {
                    if (TextUtils.isEmpty(mData.get(position).getPosts_like_id()) || "0".equals(mData.get(position).getPosts_like_id())) {
                        mCommunityBiz.setCommunityZan(mData.get(position).getShort_posts_id(), "Y", position);
                    } else {
                        mCommunityBiz.setCommunityZan(mData.get(position).getShort_posts_id(), "N", position);
                    }
                } else if (view.getId() == R.id.mTvReport) {
                    showPopWindow(mData.get(position).getShort_posts_id(), position, mData.get(position).getUser_id());
                }
            }
        });

        /**空数据*/
        mEmptyLayout = LayoutInflater.from(this).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);
    }

    private void initListener() {

        mRefresh.disableWhenHorizontalMove(true);
        mRefresh.setMode(PtrFrameLayout.Mode.NONE);
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore() {
                mPage += 1;
                mCommunityBiz.getCommunityData(mPage, mUserId);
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
        if (mCommunityBiz.Commnunity_List.equals(type)) {
            showSuccessView();
            HnCommunityListModel model = (HnCommunityListModel) obj;
            if (model.getD() != null || model.getD().getItems() != null) {
                if (mPage == 1)
                    mData.clear();
                mData.addAll(model.getD().getItems());
                if (mAdapter != null) {
                    mAdapter.notifyDataSetChanged();
                }
            }
            setEmpty();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        } else if (mCommunityBiz.Commnunity_Zan.equals(type)) {
            if (TextUtils.isEmpty(response)) return;
            int item = Integer.parseInt(obj.toString());
            if (item >= mData.size()) return;
            if (TextUtils.isEmpty(mData.get(item).getPosts_like_id()) || "0".equals(mData.get(item).getPosts_like_id())) {
                mData.get(item).setPosts_like_id(response);
                mData.get(item).setShort_posts_like_num(mData.get(item).getShort_posts_like_num() + 1);
            } else {
                mData.get(item).setPosts_like_id(null);
                mData.get(item).setShort_posts_like_num(mData.get(item).getShort_posts_like_num() - 1);
            }
            if (mAdapter != null) mAdapter.notifyItemChanged(item);

        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mCommunityBiz == null) return;
        closeRefresh(mRefresh);
        showSuccessView();
        if (mCommunityBiz.Commnunity_List.equals(type)) {
            HnToastUtils.showToastShort(msg);
            setEmpty();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        } else if (mCommunityBiz.Commnunity_Zan.equals(type)) {
          HnToastUtils.showToastShort( msg);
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

    /**
     * 有直播列表数据时调用
     */
    public void showSuccessView() {
        if (mLoading == null) return;
        setLoadViewState(HnLoadingLayout.Success, mLoading);
    }



    @Override
    public void onDestroy() {
        super.onDestroy();

    }
    //#################################################  弹窗  ###############################################################


    private void showPopWindow(String postId, int position, String userId) {


        String popType;
        if (TextUtils.isEmpty(userId) || !userId.equals(HnUserControl.getInstance().getUserInfo().getUser_id())) {
            popType = HnCommunityPopModel.CommunityListAndDetail;
        } else {
            popType = HnCommunityPopModel.CommunityMine;
        }

        HnCommunityFunDialog.newInstance(popType, userId, postId, position,true).setOnItemClickListener(new HnCommunityFunDialog.OnItemClickListener() {
            @Override
            public void itemClick(int type, String postId, int mPostItemPosition) {
                if (isFinishing()) return;
                if (HnCommunityPopModel.DELETE == type) {
                    setTipDialog("删除成功", HnTipDialog.Builder.ICON_TYPE_SUCCESS);
                    if (mPostItemPosition >= mData.size() || mPostItemPosition < 0) return;
                    mData.remove(mPostItemPosition);
                    if (mAdapter != null) mAdapter.notifyItemRemoved(mPostItemPosition);
                    setEmpty();
                }
            }
        }).show(getSupportFragmentManager(), "communityFun");

    }

    @Override
    public void onPause() {
        super.onPause();
            MediaManager.pause();
        HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
            MediaManager.release();
            if(mAdapter!=null)mAdapter.setPlayingStop();
    }




}
