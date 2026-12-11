package com.yuyin.live.ui.gift.fragment;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.hn.library.base.BaseFragment;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.recycler.HnGridLayoutManager;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.event.HnGiftEvent;
import com.reslibrarytwo.model.HnGiftListModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.gift.adapter.HnGiftAdapter;
import com.yuyin.live.ui.gift.adapter.HnRecyclerIndicatorAdapter;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 * 类描述：礼物每个选项的viewPager 通过适配器填充recycler->每一个礼物
 */
public class HnGiftPagerFragment extends HnViewPagerBaseFragment {
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mRecyclerIndicator)
    RecyclerView mRecyclerIndicator;
    private List<HnGiftListModel.DBean.GiftBean.ItemsBean> mGiftListData;
    private HnGiftEvent mSelectEvent;
    private boolean fansGroupClickable;
    private String fansLv, mTabId;
    private boolean showRelation = false;

    private HnGiftAdapter mAdapter;
    private HnRecyclerIndicatorAdapter mIndicatorAdapter;
    private List<String> mIndicatorList = new ArrayList<>();
    private boolean mNeedIndicator = false;
    private HnGridLayoutManager mManager;

    @Override
    public int getContentViewId() {
        return R.layout.fragment_gift_pager;
    }

    public static HnGiftPagerFragment newInstance(
            List<HnGiftListModel.DBean.GiftBean.ItemsBean> mGiftListData,
            boolean fansGroupClickable,
            String fansLv, boolean showRelation, String tabId) {
        Bundle bundle = new Bundle();
        HnGiftPagerFragment fragment = new HnGiftPagerFragment();
        bundle.putSerializable("mGiftListData", (Serializable) mGiftListData);
        bundle.putBoolean("fansGroupClickable", fansGroupClickable);
        bundle.putBoolean("showRelation", showRelation);
        bundle.putString("fansLv", fansLv);
        bundle.putString("tabId", tabId);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (!EventBus.getDefault().isRegistered(this)) EventBus.getDefault().register(this);
        mGiftListData = (List<HnGiftListModel.DBean.GiftBean.ItemsBean>) getArguments().getSerializable("mGiftListData");
        fansGroupClickable = getArguments().getBoolean("fansGroupClickable", false);
        showRelation = getArguments().getBoolean("showRelation", false);
        fansLv = getArguments().getString("fansLv", "");
        mTabId = getArguments().getString("tabId", "");

        addOtherData();

    }

    @Override
    public void fetchData() {

        mAdapter = new HnGiftAdapter(mActivity, mGiftListData, fansGroupClickable, fansLv);
        mManager = new HnGridLayoutManager(getActivity(), 4);
        mRecycler.setLayoutManager(mManager);
        mRecycler.setAdapter(mAdapter);

        mIndicatorAdapter = new HnRecyclerIndicatorAdapter(mIndicatorList);
        mRecyclerIndicator.setLayoutManager(new HnLinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false));
        mRecyclerIndicator.setHasFixedSize(true);
        mRecyclerIndicator.setAdapter(mIndicatorAdapter);


        mRecycler.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                if (!mNeedIndicator) return;
                if (!recyclerView.canScrollVertically(-1)) {
                    //到顶部
                    mRecyclerIndicator.smoothScrollToPosition(0);
                    mIndicatorAdapter.setSelectItem(1);
                } else if (!recyclerView.canScrollVertically(1)) {
                    //到底部
                    mRecyclerIndicator.smoothScrollToPosition(mIndicatorAdapter.getDefItemCount() - 1);
                    mIndicatorAdapter.setSelectItem(mIndicatorAdapter.getDefItemCount());
                } else {
                    int firstItemPosition = mManager.findFirstVisibleItemPosition() + 1;
                    if (firstItemPosition != 0) {
                        int num = firstItemPosition / 8 + (firstItemPosition % 8 != 0 ? 1 : 0);
                        mRecyclerIndicator.smoothScrollToPosition(num);
                        mIndicatorAdapter.setSelectItem(num);
                    }
                }

            }
        });
        showIndicator();
    }

    public void changeSwitchTreasure(HnGiftListModel.DBean.GiftBean giftBean) {
        if (giftBean.getCategory_id().equals(mTabId) && giftBean.getItems() != null && !giftBean.getItems().isEmpty()) {
            mGiftListData.clear();
            mGiftListData.addAll(giftBean.getItems());
            addOtherData();
            if (mAdapter != null)
                mAdapter.notifyDataSetChanged();
        }
    }

    private void addOtherData() {
        if (mGiftListData != null && !mGiftListData.isEmpty() && showRelation) {
            HnGiftListModel.DBean.GiftBean.ItemsBean bean = new HnGiftListModel.DBean.GiftBean.ItemsBean();
            bean.setGift_id("-965");
            bean.setGift_name("亲密关系");
            bean.setGift_logo("-965");
            mGiftListData.add(0, bean);
        }
    }

    private void showIndicator() {
        mIndicatorList.clear();
        if (mAdapter.getItemCount() <= 8) {
            mNeedIndicator = false;
            mRecyclerIndicator.setVisibility(View.GONE);
        } else {
            mNeedIndicator = true;
            mRecyclerIndicator.setVisibility(View.VISIBLE);
            int pageNum = mAdapter.getItemCount() / 8;
            int remainder = mAdapter.getItemCount() % 8;
            if (remainder != 0) {
                pageNum = pageNum + 1;
            }
            for (int i = 0; i < pageNum; i++) {
                mIndicatorList.add(String.valueOf(i + 1));
            }
            mIndicatorAdapter.setSelectItem(0);
        }
    }


    public void updateFansGroup(String mFansLevel) {
        fansLv=mFansLevel;
        if (mAdapter != null) {
            mAdapter.setFansLv(mFansLevel);
            mAdapter.notifyDataSetChanged();
        }
    }


    @Subscribe
    public void onGiftEventHandle(HnGiftEvent event) {
        if (mSelectEvent != null && !mSelectEvent.isBackpack())
            if (mAdapter != null) mAdapter.clearSelected(mSelectEvent.getGiftId());
        if (event.isBackpack()) return;
        mSelectEvent = event;
        if (mAdapter != null) mAdapter.updateSelected(event.getGiftId());
    }

    @Subscribe
    public void onGiftEventHandle(EventBusBean event) {
        if (HnGiftEvent.ClearSelect.equals(event.getType())) {
            if (mSelectEvent != null && mAdapter != null)
                mAdapter.clearSelected(mSelectEvent.getGiftId());
        }
    }


    @Override
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }
}
