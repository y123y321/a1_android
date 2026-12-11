package com.yuyin.live.ui.home.fragment;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreNoView;
import com.reslibrarytwo.model.HnHomeFollowModel;
import com.reslibrarytwo.model.HnHomeFollowOnlineModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.home.adapter.HnHomeAttentionAdapter;
import com.yuyin.live.ui.home.adapter.HnHomeGuessYouLikeAdapter;
import com.yuyin.live.ui.home.adapter.HnHomePartyingAdapter;
import com.yuyin.live.biz.HnCommunityBiz;
import com.yuyin.live.room.activity.HnRoomEnterActivity;

import java.util.ArrayList;

import butterknife.BindView;

/**
 * 首页关注
 */
public class HnHomeAttentionFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {

    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadingLayout;

    //直播中
    @BindView(R.id.tvLiving)
    TextView tvLiving;
    @BindView(R.id.rvLiving)
    RecyclerView rvLiving;
    //    private HnHomeLivingAdapter mLiveAdapter;
    private HnHomeAttentionAdapter mLiveAdapter;
    private ArrayList<HnHomeFollowOnlineModel.DBean.ListBean> mLiveList = new ArrayList<>();
    private View mLiveEmptyLayout;
    private int mPage = 1;

    //玩柚中
    @BindView(R.id.tvPartying)
    TextView tvPartying;
    @BindView(R.id.rvPartying)
    RecyclerView rvPartying;
    private HnHomePartyingAdapter mPartyAdapter;
    private View mPartyEmptyLayout;

    //
    @BindView(R.id.tvGuessYouLike)
    TextView tvGuessYouLike;
    @BindView(R.id.rvGuessYouLike)
    RecyclerView rvGuessYouLike;
    private HnHomeGuessYouLikeAdapter mGuessAdapter;
    private View mGuessEmptyLayout;

    //空布局
    @BindView(R.id.llEmptyNoFollow)
    LinearLayout llEmptyNoFollow;

    private HnCommunityBiz mCommunityBiz;
    private long mClickTime = 0;

    public static HnHomeAttentionFragment newInstance() {
        HnHomeAttentionFragment fragment = new HnHomeAttentionFragment();
        return fragment;
    }

    public static HnHomeAttentionFragment newInstance(String isFromMessage) {
        HnHomeAttentionFragment fragment = new HnHomeAttentionFragment();
        Bundle bundle = new Bundle();
        bundle.putString("isFromMessage", isFromMessage);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_home_attention;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        tvPartying.setText(getString(R.string.party_online_status, HnAppConfigUtil.getAppName()));
        mLoadingLayout.setLoadViewState(HnLoadingLayout.Loading, mLoadingLayout);
        mCommunityBiz = new HnCommunityBiz(mActivity);
        mCommunityBiz.setBaseRequestStateListener(this);

        initRefresh();
        initEmptyView();
        initAttentionRv();
        if (!TextUtils.isEmpty(getArguments().getString("isFromMessage"))) {
            fetchData();
        }
    }

    private void initAttentionRv() {
        initLiveRv();
        initPartyRv();
        initGuessRv();
        getHomeFollowOnliveList();
    }

    private void initGuessRv() {
        rvGuessYouLike.setHasFixedSize(true);
        rvGuessYouLike.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false) {
            @Override
            public boolean canScrollHorizontally() {
                return false;
            }
        });
        mGuessAdapter = new HnHomeGuessYouLikeAdapter(new ArrayList<>());
        rvGuessYouLike.setAdapter(mGuessAdapter);
        rvGuessYouLike.setNestedScrollingEnabled(false);
        mGuessAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (!showCanClickTouch()) return;
                HnRoomEnterActivity.luncher(mActivity, mGuessAdapter.getData().get(position).getRoom_id(), false, "0", "");
            }
        });
    }

    private synchronized void showGuessEmptyView() {
        if (mGuessAdapter.getData().size() < 1) {
            if (mGuessAdapter != null && mGuessEmptyLayout != null) {
                if (mGuessEmptyLayout.getParent() != null) {
                    ((ViewGroup) (mGuessEmptyLayout.getParent())).removeView(mGuessEmptyLayout);
                }
                mGuessAdapter.setEmptyView(mGuessEmptyLayout);
            }
        }
    }

    private void initPartyRv() {
        mPartyAdapter = new HnHomePartyingAdapter(new ArrayList<>());
        mPartyAdapter.setEmptyView(mPartyEmptyLayout);
        rvPartying.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false) {
            @Override
            public boolean canScrollVertically() {
                return false;
            }
        });
        rvPartying.setAdapter(mPartyAdapter);
        rvPartying.setNestedScrollingEnabled(false);
        mPartyAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (!showCanClickTouch()) return;
                HnRoomEnterActivity.luncher(mActivity, mPartyAdapter.getData().get(position).getRoom_id(), false, "0", "");
            }
        });
    }

    private synchronized void showPartyEmptyView() {
        if (mPartyAdapter.getData().size() < 1) {
            if (mPartyAdapter != null && mPartyEmptyLayout != null) {
                if (mPartyEmptyLayout.getParent() != null) {
                    ((ViewGroup) (mPartyEmptyLayout.getParent())).removeView(mPartyEmptyLayout);
                }
                mPartyAdapter.setEmptyView(mPartyEmptyLayout);
            }
        }
    }

    private void initLiveRv() {
        mLiveAdapter = new HnHomeAttentionAdapter(mLiveList);
        HnLinearLayoutManager hnLinearLayoutManager = new HnLinearLayoutManager(mActivity);
        hnLinearLayoutManager.setOrientation(LinearLayoutManager.HORIZONTAL);
        mLiveAdapter.setEmptyView(mLiveEmptyLayout);
        mLiveAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreNoView());
        mLiveAdapter.getLoadMoreModule().setPreLoadNumber(3);
        mLiveAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            mPage = mPage + 1;
            getHomeFollowOnliveList();
        });
        rvLiving.setLayoutManager(hnLinearLayoutManager);
        rvLiving.setAdapter(mLiveAdapter);
        rvLiving.setNestedScrollingEnabled(false);
        mLiveAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (!showCanClickTouch() || position >= mLiveAdapter.getData().size()) return;
            if ("user".equals(mLiveAdapter.getData().get(position).getUser_category())) {
                HnUserHomeActivity.luncher(mActivity, mLiveAdapter.getData().get(position).getUser_id());
            } else {
                HnRoomEnterActivity.luncher(mActivity, mLiveAdapter.getData().get(position).getUser_enter_room_id(), false, "0", "");
            }
        });
    }

    private synchronized void showLiveEmptyView() {
        if (mLiveAdapter.getData().size() < 1) {
            if (mLiveAdapter != null && mLiveEmptyLayout != null) {
                if (mLiveEmptyLayout.getParent() != null) {
                    ((ViewGroup) (mLiveEmptyLayout.getParent())).removeView(mLiveEmptyLayout);
                }
                mLiveAdapter.setEmptyView(mLiveEmptyLayout);
            }
        }
    }

    private void initRefresh() {
        mRefresh.disableWhenHorizontalMove(true);
        mRefresh.hideFooterView();
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                fetchData();
                mPage = 1;
                getHomeFollowOnliveList();
            }
        });
    }

    @Override
    public void fetchData() {
        mCommunityBiz.getHomeFollowList();
//        mCommunityBiz.getCommunityData(1, HnCommunityBiz.CommunityFollow);
    }

    private void getHomeFollowOnliveList() {
        mCommunityBiz.getHomeAttentionOnlineList(mPage);
    }

    private void showEmptyView() {
        showPartyEmptyView();
//        showLiveEmptyView();
        showGuessEmptyView();
        refreshComplete();
    }

    public void refreshComplete() {
        if (mRefresh != null) {
            mRefresh.refreshComplete();
        }
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        try {
            if (mActivity == null || mCommunityBiz == null) return;
            if (mLoadingLayout != null)
                mLoadingLayout.setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
            if (mCommunityBiz.HomeFollow.equals(type)) {
                HnHomeFollowModel model = (HnHomeFollowModel) obj;
                mActivity.closeRefresh(mRefresh);
                if (model != null && model.getD() != null) {
                    HnHomeFollowModel.DBean d = model.getD();
                    if (!d.isUserHaveFollow()) {
                        if (d.getGuess_you_like() != null && d.getGuess_you_like().size() > 0) {
                            mGuessAdapter.setNewData(d.getGuess_you_like());
                            setGuessVisible(true);
                        } else {
                            setGuessVisible(false);
                        }
                        if (d.getFollow_room() != null && d.getFollow_room().size() > 0) {
                            mPartyAdapter.setNewData(d.getFollow_room());
                        }
                        setEmptyView();
                        return;
                    } else {
                        setGuessVisible(true);
                        mPartyAdapter.getData().clear();
                    }
                    if (d.getFollow_room() != null && d.getFollow_room().size() > 0) {
                        mPartyAdapter.setList(d.getFollow_room());
                    }
                    if (d.getGuess_you_like() != null && d.getGuess_you_like().size() > 0) {
                        mGuessAdapter.setList(d.getGuess_you_like());
                    }
                    setEmptyView();
                }
                showEmptyView();
            } else if (mCommunityBiz.HomeFollowOnline.equals(type)) {
                HnHomeFollowOnlineModel model = (HnHomeFollowOnlineModel) obj;
                if (model == null || model.getD() == null || model.getD().getList() == null || model.getD().getList().size() <= 0) {
                    setEmptyView();
                    return;
                }
                if (mLiveAdapter != null) {
                    if (mPage == 1) {
                        mLiveList.clear();
                    }
                    mLiveList.addAll(model.getD().getList());
                    mLiveAdapter.notifyDataSetChanged();
                    mLiveAdapter.getLoadMoreModule().loadMoreComplete();
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    private void setEmptyView() {
        if (mPartyAdapter != null && mLiveAdapter != null) {
            if (mPartyAdapter.getData().size() <= 0) {
                setPartyVisible(false);
            } else {
                setPartyVisible(true);
            }
            if (mLiveAdapter.getData().size() <= 0) {
                setLiveVisible(false);
            } else {
                setLiveVisible(true);
            }
            if (mPartyAdapter.getData().size() <= 0 && mLiveAdapter.getData().size() <= 0) {
                llEmptyNoFollow.setVisibility(View.VISIBLE);
            } else {
                llEmptyNoFollow.setVisibility(View.GONE);
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mCommunityBiz == null) return;
        if (mLoadingLayout != null)
            mLoadingLayout.setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
        if (mCommunityBiz.Commnunity_List.equals(type)) {
            mActivity.closeRefresh(mRefresh);
            showEmptyView();
            HnToastUtils.showToastShort(msg);
        } else if (mCommunityBiz.Commnunity_Zan.equals(type)) {
            HnToastUtils.showToastShort(msg);
        }
    }

    private void initEmptyView() {
        mLiveEmptyLayout = mActivity.getLayoutInflater().inflate(R.layout.empty_data_layout, null);
        HnLoadingLayout m1 = mLiveEmptyLayout.findViewById(R.id.mLoading);
        mLiveEmptyLayout.setBackgroundColor(ContextCompat.getColor(mActivity, R.color.main_item_bg));
        m1.setEmptyImage(R.drawable.icon_def_empty).setEmptyText("还没有主播开播哦~");
        m1.setStatus(HnLoadingLayout.Empty);

        mPartyEmptyLayout = mActivity.getLayoutInflater().inflate(R.layout.empty_data_layout, null);
        HnLoadingLayout m2 = mPartyEmptyLayout.findViewById(R.id.mLoading);
        mPartyEmptyLayout.setBackgroundColor(ContextCompat.getColor(mActivity, R.color.main_item_bg));
        m2.setEmptyImage(R.drawable.icon_def_empty).setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        m2.setStatus(HnLoadingLayout.Empty);

        mGuessEmptyLayout = mActivity.getLayoutInflater().inflate(R.layout.empty_data_layout, null);
        HnLoadingLayout m4 = mGuessEmptyLayout.findViewById(R.id.mLoading);
        mGuessEmptyLayout.setBackgroundColor(ContextCompat.getColor(mActivity, R.color.main_item_bg));
        m4.setEmptyImage(R.drawable.icon_def_empty).setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        m4.setStatus(HnLoadingLayout.Empty);
    }

    //直播中是否显示
    private void setLiveVisible(boolean visible) {
        tvLiving.setVisibility(visible ? View.VISIBLE : View.GONE);
        rvLiving.setVisibility(visible ? View.VISIBLE : View.GONE);
    }

    private void setPartyVisible(boolean visible) {
        tvPartying.setVisibility(visible ? View.VISIBLE : View.GONE);
        rvPartying.setVisibility(visible ? View.VISIBLE : View.GONE);
    }

    private void setGuessVisible(boolean visible) {
        tvGuessYouLike.setVisibility(visible ? View.VISIBLE : View.GONE);
        rvGuessYouLike.setVisibility(visible ? View.VISIBLE : View.GONE);
    }


    private boolean showCanClickTouch() {
        if ((System.currentTimeMillis() - mClickTime) < 1000) {
            return false;
        } else {
            mClickTime = System.currentTimeMillis();
            return true;
        }
    }

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser) {
            pageResume();
        } else {
            pagePause();
        }
    }

    public void pagePause() {

    }

    public void pageResume() {

    }
}

