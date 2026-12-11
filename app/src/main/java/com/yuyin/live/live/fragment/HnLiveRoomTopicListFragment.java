package com.yuyin.live.live.fragment;

import android.os.Bundle;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.config.HnConstants;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnSpacesItemDecoration;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.reslibrarytwo.event.HnRoomTopicEventBusBean;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnRoomTopicBiz;
import com.yuyin.live.live.adapter.HnLiveRoomTopicItemAdapter;
import com.yuyin.live.live.bean.topic.HnRoomTopicModel;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 * 话题多选
 */
public class HnLiveRoomTopicListFragment extends HnViewPagerBaseFragment{

    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private List<HnRoomTopicModel.DBean.ListBean> mData = new ArrayList<>();
    private HnLiveRoomTopicItemAdapter mAdapter;
    private View mEmptyLayout;
    private int mPage = 1;
    private HnRoomTopicBiz mTopicBiz;
    private String mCategoryId = "";
    private String mRoomId = "";

    private boolean isCanSelectNext = false;//是否可以选择下一个



    public static HnLiveRoomTopicListFragment newInstance() {
        Bundle bundle = new Bundle();
        HnLiveRoomTopicListFragment fragment = new HnLiveRoomTopicListFragment();
        fragment.setArguments(bundle);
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
        if (getArguments() != null){
            mCategoryId = getArguments().getString("id","");
            mRoomId = getArguments().getString("type","");
        }
        isCanSelectNext = true;
        initListener();
    }

    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.NONE);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                fetchData();
            }
        });
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setEmptyText("暂无数据~");
        mLoadLayout.setOnReloadListener(v -> {
            mLoadLayout.setStatus(HnLoadingLayout.Loading);
            mPage = 1;
            fetchData();
        });
        mRecycler.addItemDecoration(new HnSpacesItemDecoration(HnDimenUtil.dp2px(mActivity, 6), HnDimenUtil.dp2px(mActivity, 4), false));
        mRecycler.setLayoutManager(new GridLayoutManager(mActivity, 2));
        mAdapter = new HnLiveRoomTopicItemAdapter(mData);
        mAdapter.setOnTopicItemClickListener(new HnLiveRoomTopicItemAdapter.OnTopicItemClickListener() {
            @Override
            public void onItemClick(int position, HnRoomTopicModel.DBean.ListBean item) {
                if ("Y".equals(mData.get(position).getSelected())) {
                    HnToastUtils.showCenterToast("此话题已选中");
                    return;
                }
                if (isCanSelectNext){
                    isCanSelectNext = false;
                    selectRoomTopic(mData.get(position));
                }
            }
        });

        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout loadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        loadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        loadLayout.setStatus(HnLoadingLayout.Empty);

        mRecycler.setAdapter(mAdapter);
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            mPage += 1;
            fetchData();
        });
    }

    private synchronized void selectRoomTopic(HnRoomTopicModel.DBean.ListBean listBean){
        if (mTopicBiz == null){
            mTopicBiz = new HnRoomTopicBiz();
        }
        mTopicBiz.getRoomTopicSelect(mRoomId, listBean.getRoom_topic_id(), new BaseRequestStateListener() {
            @Override
            public void requesting() { }
            @Override
            public void requestSuccess(String type, String response, Object obj) {
                if (mActivity == null || mActivity.isFinishing() || !isAdded()) return;
                if (!TextUtils.isEmpty(response)){
                    HnToastUtils.showCenterToast(response);
                }
                isCanSelectNext = true;
            }

            @Override
            public void requestFail(String type, int code, String msg) {
                if (mActivity == null || mActivity.isFinishing() || !isAdded()) return;
                HnToastUtils.showCenterToast(msg);
                isCanSelectNext = true;
            }
        });
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public synchronized void selectTopic(HnRoomTopicEventBusBean event) {
        if (event == null || event.getData() == null) return;
        switch (event.getType()){
            case HnConstants.RoomImMsg.Room_Select_Room_Topic:
                if (event.getData().getTopic() == null
                        || TextUtils.isEmpty(event.getData().getTopic().getRoom_topic_category_id())
                        || TextUtils.isEmpty(event.getData().getTopic().getRoom_topic_id())
                        || TextUtils.isEmpty(mCategoryId)
                        || TextUtils.isEmpty(mRoomId)){
                    return;
                }
                if (mCategoryId.equals(event.getData().getTopic().getRoom_topic_category_id())){
                    if (mData.size() <= 0) return;
                    for (int i = 0;i < mData.size();i++){
                        if (event.getData().getTopic().getRoom_topic_id().equals(mData.get(i).getRoom_topic_id())){
                            mData.get(i).setSelected("Y");
                            if (mAdapter != null){
                                mAdapter.notifyItemChanged(i);
                            }
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override
    public void fetchData() {
        if (mTopicBiz == null) {
            mTopicBiz = new HnRoomTopicBiz();
        }
        mTopicBiz.getRoomTopicList(mRoomId, mCategoryId, new BaseRequestStateListener() {
            @Override
            public void requesting() {}
            @Override
            public void requestSuccess(String type, String response, Object obj) {
                if (mActivity == null || mActivity.isFinishing() || !isAdded()) return;
                refreshFinish();
                HnRoomTopicModel model = (HnRoomTopicModel) obj;
                if (model == null || model.getD() == null || model.getD().getList() == null || model.getD().getList().size() <= 0){
                    showEmptyView();
                    return;
                }
                if (mData.size() > 0){
                    mData.clear();
                }
                mData.addAll(model.getD().getList());
                if (mAdapter != null){
                    mAdapter.notifyDataSetChanged();
                }
                showEmptyView();
                HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
            }

            @Override
            public void requestFail(String type, int code, String msg) {

            }
        });
    }

    public synchronized void showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        if (mData == null || mData.size() < 1) {
            if (mAdapter != null && mEmptyLayout != null) {
                if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                mAdapter.setEmptyView(mEmptyLayout);
            }
        }
        setNetwork(mLoadLayout);
    }

    protected void refreshFinish() {
        if (mRefresh != null){
            mRefresh.refreshComplete();
        }
    }

    @Override
    public void gotoTop() {
        super.gotoTop();
        if (mRecycler != null && mData != null && mData.size() > 0) mRecycler.scrollToPosition(0);
    }

    private long mClickTime = 0;

    private boolean showCanClickTouch() {
        if ((System.currentTimeMillis() - mClickTime) < 1000) {
            return false;
        } else {
            mClickTime = System.currentTimeMillis();
            return true;
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }
}
