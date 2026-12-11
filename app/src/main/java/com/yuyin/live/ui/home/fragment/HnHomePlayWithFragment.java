package com.yuyin.live.ui.home.fragment;

import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.reslibrarytwo.model.HnSkillTopConsumerModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.skill.activity.HnSkillGoldActivity;
import com.yuyin.live.ui.skill.adapter.HnSkillGoldHeadAdapter;
import com.yuyin.live.base.fragment.BaseScollFragment;
import com.yuyin.live.biz.HnSkillBiz;
import com.yuyin.live.ui.skill.dialog.HnSkillActiveGoldDialog;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.ui.skill.fragment.HnSkillGoldChildFragment;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.widget.scollorlayout.ScrollableViewPagerLayout;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 陪玩首页
 */
public class HnHomePlayWithFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {

    private PtrClassicFrameLayout mRefresh;
    private ScrollableViewPagerLayout mScrollableLayout;

    //我是金主
    private RelativeLayout rlImGold;
    private RecyclerView rvGoldMaster1;
    private HnSkillGoldHeadAdapter mHeadAdapter1;
    //活跃金主
    private RelativeLayout rlActiveGold;
    private RecyclerView rvGoldMaster2;
    private HnSkillGoldHeadAdapter mHeadAdapter2;
    //新客
    private RelativeLayout rlNewGold;
    private RecyclerView rvGoldMaster3;
    private HnSkillGoldHeadAdapter mHeadAdapter3;


    //下面金主列表
    private ViewPager mViewPager;
    private List<BaseScollFragment> mFragments = new ArrayList<>();

    //顶部滑动距离
    private LinearLayout llRecommendHead;

    private HnSkillBiz mSkillBiz;
    private String active_consumer_access_level_name;//如果有字符串 则不能点击活跃金主

    public static HnHomePlayWithFragment newInstance(){
        return new HnHomePlayWithFragment();
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_home_play_with;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

    }

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return View.inflate(mActivity, getContentViewId(), null);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initViewId(view);
        initViewListener();
        initMView();
        fetchData();
    }

    private void initViewListener() {
        if (rlImGold != null){
            ExtKt.onClick(rlImGold,1000,relativeLayout -> {
                if (mActivity != null){
                    HnSkillGoldActivity.Companion.actionStart(mActivity,0);
                }
                return null;
            });
        }
        if (rlActiveGold != null){
            ExtKt.onClick(rlActiveGold,1000,relativeLayout -> {
                if (TextUtils.isEmpty(active_consumer_access_level_name)){
                    HnSkillGoldActivity.Companion.actionStart(mActivity,1);
                }else {
                    HnSkillActiveGoldDialog.newInstance(active_consumer_access_level_name)
                            .show(getChildFragmentManager(),"");
                }
                return null;
            });
        }
        if (rlNewGold != null){
            ExtKt.onClick(rlNewGold,1000,relativeLayout -> {
                if (mActivity != null){
                    HnSkillGoldActivity.Companion.actionStart(mActivity,2);
                }
                return null;
            });
        }
    }

    private void initViewId(View view) {
        mRefresh = view.findViewById(R.id.ptr_refresh);
        mScrollableLayout = view.findViewById(R.id.scrollable_layout);
        rvGoldMaster1 = view.findViewById(R.id.rvGoldMaster1);
        rvGoldMaster2 = view.findViewById(R.id.rvGoldMaster2);
        rvGoldMaster3 = view.findViewById(R.id.rvGoldMaster3);
        mViewPager = view.findViewById(R.id.mViewPager);
//        mLoadLayout = view.findViewById(R.id.loading);
//        mRecycler = view.findViewById(R.id.mRecycler);
        llRecommendHead = view.findViewById(R.id.llRecommendHead);
        rlActiveGold = view.findViewById(R.id.rlActiveGold);
        rlImGold = view.findViewById(R.id.rlImGold);
        rlNewGold = view.findViewById(R.id.rlNewGold);
    }

    private void initMView(){
        mSkillBiz = new HnSkillBiz(mActivity);
        mSkillBiz.setListener(this);
        initGoldRv();
        initRv();
        initRefresh();
        getHeadHeight();
    }

    private void initRv() {
        List<HnTabCateBean> mTitles = new ArrayList<>();
        mTitles.add(new HnTabCateBean(TtRoomConstans.ROOM_LIST_TYPE_HOT, "", "-1"));
        mFragments.add(HnSkillGoldChildFragment.Companion.newInstance(3));
        mViewPager.setOffscreenPageLimit(mFragments.size());
        mViewPager.setAdapter(new FragmentPagerAdapter(getChildFragmentManager()) {
            @NonNull
            @Override
            public Fragment getItem(int position) {
                return mFragments.get(position);
            }

            @Override
            public int getCount() {
                return mFragments.size();
            }
        });
        mViewPager.setCurrentItem(0);
        mScrollableLayout.getHelper().setCurrentScrollableContainer(mFragments.get(0));
//        mRecycler.setHasFixedSize(true);
//        mRecycler.setLayoutManager(new WrapContentLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
//        mAdapter = new HnHomeGoldAdapter();
//
//        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
//        mAdapter.getLoadMoreModule().setPreLoadNumber(2);
//        mAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
//            mPage += 1;
//            getData();
//        });
//
//        mRecycler.setAdapter(mAdapter);
//        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
//            @Override
//            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
//                if (position < 0 || mAdapter == null || position >= mAdapter.getData().size()) return;
//                switch (view.getId()){
//                    case R.id.tvSayHello:
//                        if (mSkillBiz != null){
//                            mSkillBiz.skillUserSayHi(mAdapter.getData().get(position),position);
//                        }
//                        break;
//                }
//            }
//        });
//        mAdapter.setOnItemClickListener(new OnItemClickListener() {
//            @Override
//            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
//                if (mActivity == null || mAdapter == null || position < 0 || position >= mAdapter.getData().size()) return;
//                HnUserHomeActivity.luncher(mActivity,mAdapter.getData().get(position).getUser_id());
//            }
//        });
    }

    private void initGoldRv() {
        mHeadAdapter1 = new HnSkillGoldHeadAdapter();
        mHeadAdapter2 = new HnSkillGoldHeadAdapter();
        mHeadAdapter3 = new HnSkillGoldHeadAdapter();
        try {
            rvGoldMaster1.setLayoutManager(new HnLinearLayoutManager(mActivity, HnLinearLayoutManager.HORIZONTAL,false){
                @Override
                public boolean canScrollHorizontally() {
                    return false;
                }
            });
            rvGoldMaster1.addItemDecoration(new RecyclerView.ItemDecoration() {
                @Override
                public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                    int currentPosition = parent.getChildAdapterPosition(view);
                    if (currentPosition > 0){
                        outRect.left = HnUtils.dip2px(view.getContext(),-8);
                    }else {
                        outRect.left = 0;
                    }
                }
            });
            rvGoldMaster1.setAdapter(mHeadAdapter1);
            rvGoldMaster1.setOnTouchListener((v, event) -> {
                if (rlImGold != null){
                    return rlImGold.onTouchEvent(event);
                }
                return false;
            });

            rvGoldMaster2.setLayoutManager(new HnLinearLayoutManager(mActivity, HnLinearLayoutManager.HORIZONTAL,false){
                @Override
                public boolean canScrollHorizontally() {
                    return false;
                }
            });
            rvGoldMaster2.addItemDecoration(new RecyclerView.ItemDecoration() {
                @Override
                public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                    int currentPosition = parent.getChildAdapterPosition(view);
                    if (currentPosition > 0){
                        outRect.left = HnUtils.dip2px(view.getContext(),-8);
                    }else {
                        outRect.left = 0;
                    }
                }
            });
            rvGoldMaster2.setAdapter(mHeadAdapter2);
            rvGoldMaster2.setOnTouchListener((v, event) -> {
                if (rlActiveGold != null){
                    return rlActiveGold.onTouchEvent(event);
                }
                return false;
            });

            rvGoldMaster3.setLayoutManager(new HnLinearLayoutManager(mActivity, HnLinearLayoutManager.HORIZONTAL,false){
                @Override
                public boolean canScrollHorizontally() {
                    return false;
                }
            });
            rvGoldMaster3.addItemDecoration(new RecyclerView.ItemDecoration() {
                @Override
                public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                    int currentPosition = parent.getChildAdapterPosition(view);
                    if (currentPosition > 0){
                        outRect.left = HnUtils.dip2px(view.getContext(),-8);
                    }else {
                        outRect.left = 0;
                    }
                }
            });
            rvGoldMaster3.setAdapter(mHeadAdapter3);
            rvGoldMaster3.setOnTouchListener((v, event) -> {
                if (rlNewGold != null){
                    return rlNewGold.onTouchEvent(event);
                }
                return false;
            });
        }catch (Exception e){}
    }

    @Override
    public void fetchData() {
        if (mSkillBiz != null){
            mSkillBiz.getSKillConsumerTop();
//            getData();
        }
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mActivity.isFinishing() || mSkillBiz == null || mRefresh == null) return;
        refreshComplete();
        mActivity.done();
        HnUiUtils.closeRefresh(mRefresh);
        if (mSkillBiz.SkillTopConsumerTop.equals(type)){
            HnSkillTopConsumerModel model = (HnSkillTopConsumerModel) obj;
            if (model == null || model.getD() == null){
                return;
            }
            if (rvGoldMaster1 == null || rvGoldMaster2 == null || rvGoldMaster3 == null ||
                    mHeadAdapter1 == null || mHeadAdapter2 == null || mHeadAdapter3 == null){
                return;
            }
            if (TextUtils.isEmpty(model.getD().getMy_consumer_avatar())){
                rvGoldMaster1.setVisibility(View.GONE);
            }else {
                rvGoldMaster1.setVisibility(View.VISIBLE);
                mHeadAdapter1.setList(Arrays.asList(model.getD().getMy_consumer_avatar().split(",")));
            }

            if (TextUtils.isEmpty(model.getD().getActive_consumer_avatar())){
                rvGoldMaster2.setVisibility(View.GONE);
            }else {
                rvGoldMaster2.setVisibility(View.VISIBLE);
                mHeadAdapter2.setList(Arrays.asList(model.getD().getActive_consumer_avatar().split(",")));
            }

            if (TextUtils.isEmpty(model.getD().getNew_consumer_avatar())){
                rvGoldMaster3.setVisibility(View.GONE);
            }else {
                rvGoldMaster3.setVisibility(View.VISIBLE);
                mHeadAdapter3.setList(Arrays.asList(model.getD().getNew_consumer_avatar().split(",")));
            }
            active_consumer_access_level_name = model.getD().getActive_consumer_access_level_name();
        }else if (mSkillBiz.SkillGoldList.equals(type)){
//            HnSkillGoldModel model = (HnSkillGoldModel) obj;
//            if (model == null || model.getD() == null || model.getD().getList() == null){
//                if (mAdapter != null){
//                    mAdapter.setEmptyView(getLayoutInflater().inflate(R.layout.layout_empty_page, null));
//                }
//                return;
//            }
//            mLoadLayout.setStatus(HnLoadingLayout.Success);
//            if (mAdapter != null){
//                if (mPage == 1){
//                    mAdapter.getData().clear();
//                }
//                mAdapter.addData(model.getD().getList());
//                if (mAdapter.getData().size() <= 0){
//                    mAdapter.setEmptyView(getLayoutInflater().inflate(R.layout.layout_empty_page, null));
//                }
//                HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.getData().size());
//            }
        }else if (mSkillBiz.SkillSayHiToGold.equals(type)){

        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mActivity.isFinishing() || mSkillBiz == null || mRefresh == null) return;
        HnUiUtils.closeRefresh(mRefresh);
        if (!TextUtils.isEmpty(msg)){
            HnToastUtils.showBottomToast(msg);
        }
        if (mSkillBiz.SkillTopConsumerTop.equals(type)){

        }else if (mSkillBiz.SkillGoldList.equals(type)){

        }
    }

    public void refreshComplete() {
        if (mRefresh != null) {
            mRefresh.refreshComplete();
        }
    }

    private void initRefresh() {
        mRefresh.disableWhenHorizontalMove(true);
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                fetchData();
                if (mFragments != null){
                    mFragments.get(0).pullToRefresh();
                }
            }

            @Override
            public boolean checkCanDoRefresh(PtrFrameLayout frame, View content, View header) {
                if (mScrollableLayout.isCanPullToRefresh()) {
                    return PtrDefaultHandler.checkContentCanBePulledDown(frame, content, header);
                }
                return false;
            }
        });
//        mLoadLayout.setStatus(HnLoadingLayout.Loading);
//        mLoadLayout.setEmptyText((R.string.now_no_data));
//        mLoadLayout.setOnReloadListener(new HnLoadingLayout.OnReloadListener() {
//            @Override
//            public void onReload(View v) {
//                mPage = 1;
//                fetchData();
//            }
//        });
    }

    private void getHeadHeight() {
        if (llRecommendHead != null)
            llRecommendHead.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                @Override
                public void onGlobalLayout() {
                    if (mScrollableLayout != null)
                        mScrollableLayout.setScrollMaxY((int) (llRecommendHead.getHeight() + HnUtils.dp2px(getResources(),18.0f)));
                    if (llRecommendHead != null)
                        llRecommendHead.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            });
    }

}
