package com.yuyin.live.ui.search.fragment;

import android.graphics.Color;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;

import com.chad.library.adapter.base.BaseQuickAdapter;

import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.recycler.FlowLayoutManager;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.hn.library.recycler.HnSpacesFlowDecoration;
import com.hn.library.utils.HnToastUtils;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.event.HnSearchEvent;
import com.reslibrarytwo.model.HnHomeCateRoomModel;
import com.reslibrarytwo.model.HnSearchModel;
import com.reslibrarytwo.model.HnSkillUserListModel;
import com.reslibrarytwo.model.HnUserListModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.community.activity.HnCommunityTipActivity;
import com.yuyin.live.ui.search.activity.HnSearchResultActivity;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.search.adapter.HnSearchRoomAdapter;
import com.yuyin.live.ui.search.adapter.HnSearchSkillAdapter;
import com.yuyin.live.ui.search.adapter.HnSearchUserAdapter;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 */

public class HnSearchAllFragment extends HnViewPagerBaseFragment {

    @BindView(R.id.mRecyclerUser)
    HnMeaRecyclerView mRecyclerUser;
    @BindView(R.id.mRecyclerSkill)
    HnMeaRecyclerView mRecyclerSkill;
    @BindView(R.id.mRecyclerRoom)
    HnMeaRecyclerView mRecyclerRoom;
    @BindView(R.id.mRecyclerTip)
    HnMeaRecyclerView mRecyclerTip;
    @BindView(R.id.mRefresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.mLoading)
    HnLoadingLayout mLoadLayout;
    @BindView(R.id.mRlUser)
    RelativeLayout mRlUser;
    @BindView(R.id.mLineUser)
    View mLineUser;
    @BindView(R.id.mRlSkill)
    RelativeLayout mRlSkill;
    @BindView(R.id.mLineSkill)
    View mLineSkill;
    @BindView(R.id.mRlRoom)
    RelativeLayout mRlRoom;
    @BindView(R.id.mLineRoom)
    View mLineRoom;
    @BindView(R.id.mRlTip)
    RelativeLayout mRlTip;
    private String mSearchKey;
    private HnSearchUserAdapter mUserAdapter;
    private List<HnUserListModel.DBean.ListBean> mUserData = new ArrayList<>();

    private HnSearchRoomAdapter mRoomAdapter;
    private List<HnHomeCateRoomModel.DBean.ListBean> mRoomData = new ArrayList<>();

    private HnSearchSkillAdapter mSkillAdapter;
    private List<HnSkillUserListModel.DBean.ListBean> mSkillData = new ArrayList<>();

    private CommRecyclerAdapter mTipAdapter;
    private List<HnSearchModel.DBean.PostsBean> mTipData = new ArrayList<>();

    private boolean mWaitSearch = false;

    public static HnSearchAllFragment getInstance() {
        HnSearchAllFragment f = new HnSearchAllFragment();
        return f;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_search_all;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        mSearchKey = getArguments().getString("id");
        initAdapter();
        initListener();

    }

    private void initAdapter() {
        mRecyclerUser.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false){
            @Override
            public boolean canScrollVertically() {
                return false;
            }
        });
        mUserAdapter = new HnSearchUserAdapter(mUserData);
        mRecyclerUser.setHasFixedSize(true);
        mRecyclerUser.setAdapter(mUserAdapter);

        mRecyclerSkill.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false){
            @Override
            public boolean canScrollVertically() {
                return false;
            }
        });
        mSkillAdapter = new HnSearchSkillAdapter(mSkillData);
        mRecyclerSkill.setHasFixedSize(true);
        mRecyclerSkill.setAdapter(mSkillAdapter);

        mRecyclerRoom.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false){
            @Override
            public boolean canScrollVertically() {
                return false;
            }
        });
        mRoomAdapter = new HnSearchRoomAdapter(mRoomData);
        mRecyclerRoom.setHasFixedSize(true);
        mRecyclerRoom.setAdapter(mRoomAdapter);

        mRecyclerTip.setLayoutManager(new FlowLayoutManager(){
            @Override
            public boolean canScrollVertically() {
                return false;
            }
        });
        mRecyclerTip.addItemDecoration(new HnSpacesFlowDecoration(HnDimenUtil.dp2px(getActivity(), 12), HnDimenUtil.dp2px(getActivity(), 16)));
        mTipAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mTipData.size()) return;
                holder.getView(R.id.mTvSelectTip).setSelected(true);
                if (!TextUtils.isEmpty(mTipData.get(position).getShort_posts_tag_text())) {
                    int bstart = mTipData.get(position).getShort_posts_tag_text().indexOf(mSearchKey);
                    if (bstart > -1 ) {
                        SpannableString spannableString = new SpannableString("#"+mTipData.get(position).getShort_posts_tag_text());
                        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF6B64")), bstart+1, bstart+1 + mSearchKey.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                        holder.setTextViewText(R.id.mTvSelectTip,  spannableString);
                    } else {
                        holder.setTextViewText(R.id.mTvSelectTip, "#" + mTipData.get(position));
                    }
                }

            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_community_publish_tip;
            }

            @Override
            public int getItemCount() {
                return mTipData.size();
            }
        };
        mRecyclerTip.setHasFixedSize(true);
        mRecyclerTip.setAdapter(mTipAdapter);
    }


    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            getSearchData();
        });

        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                getSearchData();
            }
        });
        mUserAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (position >= mUserData.size()) return;
            HnUserHomeActivity.luncher(mActivity, mUserData.get(position).getUser_id());
        });


        mSkillAdapter.setOnItemClickListener(new com.chad.library.adapter.base.listener.OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mSkillData.size()) return;
                HnUserHomeActivity.luncher(mActivity, mSkillData.get(position).getUser_id());
            }
        });
        mTipAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position >= mTipData.size()) return;
                HnCommunityTipActivity.luncher(mActivity, mTipData.get(position).getShort_posts_tag_id(),mTipData.get(position).getShort_posts_tag_text());
            }
        });
    }

    @Override
    public void fetchData() {
        getSearchData();
    }

    private void getSearchData() {
        mWaitSearch = false;
        if (mUserAdapter != null) mUserAdapter.setKeyword(mSearchKey);
        if (mSkillAdapter != null) mSkillAdapter.setKeyword(mSearchKey);
        if (mRoomAdapter != null) mRoomAdapter.setKeyword(mSearchKey);
        getSearch();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void searchKey(HnSearchEvent event) {
        if (!TextUtils.isEmpty(event.getKey())) {
            mSearchKey = event.getKey();
            mWaitSearch = true;
            if (0 == event.getPosition()) {
                getSearchData();
            }
        }
    }

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser && mWaitSearch) {
            getSearchData();
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }


    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        if (mUserData.size() < 1&&mRoomData.size()<1&&mSkillData.size()<1&&mTipData.size()<1) {
            setLoadViewState(HnLoadingLayout.Empty, mLoadLayout);
        }
        setNetwork(mLoadLayout);

    }

    protected void refreshFinish() {
        if (mRefresh != null) mRefresh.refreshComplete();
    }


    @OnClick({R.id.mTvMoreUser, R.id.mTvMoreSkill, R.id.mTvMoreRoom, R.id.mTvMoreTip})
    public void onViewClicked(View view) {
        if (getActivity() instanceof HnSearchResultActivity)
            switch (view.getId()) {
                case R.id.mTvMoreUser:
                    ((HnSearchResultActivity) getActivity()).setCurrentItem(1);
                    break;
                case R.id.mTvMoreSkill:
                    ((HnSearchResultActivity) getActivity()).setCurrentItem(2);
                    break;
                case R.id.mTvMoreRoom:
                    ((HnSearchResultActivity) getActivity()).setCurrentItem(3);
                    break;
                case R.id.mTvMoreTip:
                    ((HnSearchResultActivity) getActivity()).setCurrentItem(4);
                    break;
            }
    }


    private void getSearch() {
        OkGo.<HnSearchModel>post(NetConstant.setHttpUrl(HnUrl.APP_BASIC_SEARCH))
                .params("type", "0")
                .params("keyword", mSearchKey)
                .params("page", "1")
                .isMultipart(true)
                .execute(new JsonCallback<HnSearchModel>() {
                    @Override
                    public void onRequestSuccess(HnSearchModel model, String response) {
                        if (getActivity() == null) return;
                        refreshFinish();
                        if (model == null || model.getD() == null ) {
                            showEmptyView();
                        } else {
                            mUserData.clear();
                            if(model.getD().getUser()!=null&&model.getD().getUser().size()>0){
                                mUserData.addAll(model.getD().getUser());
                                mUserAdapter.notifyDataSetChanged();
                                mRlUser.setVisibility(View.VISIBLE);
                                mRecyclerUser.setVisibility(View.VISIBLE);
                                mLineUser.setVisibility(View.VISIBLE);
                            }else {
                                mRlUser.setVisibility(View.GONE);
                                mRecyclerUser.setVisibility(View.GONE);
                                mLineUser.setVisibility(View.GONE);
                            }
                            mRoomData.clear();
                            if(model.getD().getRoom()!=null&&model.getD().getRoom().size()>0){
                                mRoomData.addAll(model.getD().getRoom());
                                mRoomAdapter.notifyDataSetChanged();
                                mRlRoom.setVisibility(View.VISIBLE);
                                mRecyclerRoom.setVisibility(View.VISIBLE);
                                mLineRoom.setVisibility(View.VISIBLE);
                            }else {
                                mRlRoom.setVisibility(View.GONE);
                                mRecyclerRoom.setVisibility(View.GONE);
                                mLineRoom.setVisibility(View.GONE);
                            }
                            mSkillData.clear();
                            if(model.getD().getTechnician()!=null&&model.getD().getTechnician().size()>0){
                                mSkillData.addAll(model.getD().getTechnician());
                                mSkillAdapter.notifyDataSetChanged();
                                mRlSkill.setVisibility(View.VISIBLE);
                                mRecyclerSkill.setVisibility(View.VISIBLE);
                                mLineSkill.setVisibility(View.VISIBLE);
                            }else {
                                mRlSkill.setVisibility(View.GONE);
                                mRecyclerSkill.setVisibility(View.GONE);
                                mLineSkill.setVisibility(View.GONE);
                            }

                            mTipData.clear();
                            if(model.getD().getPosts()!=null&&model.getD().getPosts().size()>0){
                                mTipData.addAll(model.getD().getPosts());
                                mTipAdapter.notifyDataSetChanged();
                                mRlTip.setVisibility(View.VISIBLE);
                                mRecyclerTip.setVisibility(View.VISIBLE);
                            }else {
                                mRlTip.setVisibility(View.GONE);
                                mRecyclerTip.setVisibility(View.GONE);
                            }

                            showEmptyView();
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (getActivity() == null) return;
                        HnToastUtils.showCenterToast( msg);
                        refreshFinish();
                        showEmptyView();
                    }
                });
    }
}
