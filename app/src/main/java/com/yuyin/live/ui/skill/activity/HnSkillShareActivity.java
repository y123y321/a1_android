package com.yuyin.live.ui.skill.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import androidx.viewpager.widget.ViewPager;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.tab.SlidingTabLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.view.edit.HnSkinTextView;
import com.reslibrarytwo.bean.HnSkillFilterBean;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.reslibrarytwo.model.HnSkillFilterModel;
import com.reslibrarytwo.model.HnSkillTabModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.tab.HnScrollViewPagerAdapter;
import com.yuyin.live.base.fragment.BaseScollFragment;
import com.yuyin.live.biz.HnSkillBiz;
import com.yuyin.live.ui.skill.dialog.HnSkillFilterPop;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.ui.skill.fragment.HnSkillCateFragment;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.widget.scollorlayout.ScrollableViewPagerLayout;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function7;
import razerdp.basepopup.BasePopupWindow;

/**
 */

public class HnSkillShareActivity extends BaseActivity implements BaseRequestStateListener {

    @BindView(R.id.mSlidTab)
    SlidingTabLayout mSlidTab;
    @BindView(R.id.mViewPager)
    ViewPager mViewPager;
    @BindView(R.id.scrollable_layout)
    ScrollableViewPagerLayout mScrollableViewPagerLayout;
    @BindView(R.id.mRefresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.mLoadingLayout)
    HnLoadingLayout mLoadingLayout;

    @BindView(R.id.mIvAll)
    HnSkinTextView mIvAll;

    @BindView(R.id.mIvHead1)
    FrescoImageView mIvHead1;
    @BindView(R.id.mIvHead2)
    FrescoImageView mIvHead2;
    @BindView(R.id.rlEnterROom)
    LinearLayout rlEnterROom;


    private float mScrollFactor = 0;

    private List<BaseScollFragment> mFragments = new ArrayList<>();
    private List<HnTabCateBean> mTitles = new ArrayList<>();
    private List<HnSkillFilterBean> mFilterData = new ArrayList<>();

    private HnSkillBiz mSkillBiz;

    private String mRoomId = "0";
    private String mCateId;

    private ArrayList<HnSkillFilterModel.DBean.PriceBean> mPriceData = new ArrayList<>();

    public static void luncher(Activity activity,String cateId){
        activity.startActivity(new Intent(activity,HnSkillShareActivity.class).putExtra("cateId",cateId));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_skill_share;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle(R.string.skill_share);
        setShowBack(true);

        mSkillBiz = new HnSkillBiz(this);
        mSkillBiz.setListener(this);
        initListener();
        mCateId=getIntent().getStringExtra("cateId");
        setLoadViewState(HnLoadingLayout.Loading, mLoadingLayout);
        mLoadingLayout.setOnReloadListener(v -> {
            mSkillBiz.getSkillCate();
        });


        if (rlEnterROom != null){
            ExtKt.onClick(rlEnterROom, 1000, new Function1<View, Unit>() {
                @Override
                public Unit invoke(View relativeLayout) {
                    if (TextUtils.isEmpty(mRoomId) || "0".equals(mRoomId)) return null;
                    HnRoomEnterActivity.luncher(HnSkillShareActivity.this, mRoomId, false, "0", null);
                    return null;
                }
            });
        }
        mPriceData.clear();
        mPriceData.add(new HnSkillFilterModel.DBean.PriceBean(6, 10));
        mPriceData.add(new HnSkillFilterModel.DBean.PriceBean(11, 15));
        mPriceData.add(new HnSkillFilterModel.DBean.PriceBean(16, 20));
        mPriceData.add(new HnSkillFilterModel.DBean.PriceBean(20, 0));
    }

    private void initCate(List<HnSkillTabModel.DBean.ListBean> mSkillData) {
        mFragments.clear();
        mTitles.clear();
        mTitles.add(new HnTabCateBean("-1", "热门"));
        mFragments.add(HnSkillCateFragment.newInstance("-1"));
        mFilterData.add(new HnSkillFilterBean(0,0,-1));

        int pos=0;
        if(mSkillData!=null&&mSkillData.size()>0){
            for (int i = 0; i < mSkillData.size(); i++) {
                mTitles.add(new HnTabCateBean(mSkillData.get(i).getSkill_id(), mSkillData.get(i).getSkill_name()));
                mFragments.add(HnSkillCateFragment.newInstance(mSkillData.get(i).getSkill_id()));
                mFilterData.add(new HnSkillFilterBean(0,0,-1));
                if(!TextUtils.isEmpty(mCateId)&&mCateId.equals(mSkillData.get(i).getSkill_id())){
                    pos=i+1;
                }
            }
        }

        if(pos>=mFragments.size())pos=0;
        if(isFinishing())return;
        mViewPager.setOffscreenPageLimit(mTitles.size());
        mViewPager.setAdapter( new HnScrollViewPagerAdapter(getSupportFragmentManager(), mFragments, mTitles));
        mSlidTab.setViewPager(mViewPager);
        mScrollableViewPagerLayout.getHelper().setCurrentScrollableContainer(mFragments.get(pos));
        mViewPager.setCurrentItem(pos);
        mSlidTab.setCurrentTab(pos);
        setCheckTitle(pos);

        if (mSkillData != null){
            mSkillData.clear();
            mSkillData=null;
        }
    }

    private void setCheckTitle(int position) {
        for (int i = 0; i < mTitles.size(); i++) {
            if (i == position) {
                setTabTextStateBold(position, true, mSlidTab);
            } else {
                setTabTextStateBold(i, false, mSlidTab);
            }
        }
    }

    private void initListener() {
        mRefresh.disableWhenHorizontalMove(true);
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                if (mFragments.size() > mViewPager.getCurrentItem()) {
                    mFragments.get(mViewPager.getCurrentItem()).pullToRefresh();
                }

            }

            @Override
            public boolean checkCanDoRefresh(PtrFrameLayout frame, View content, View header) {
                if (mScrollableViewPagerLayout.isCanPullToRefresh()) {
                    return PtrDefaultHandler.checkContentCanBePulledDown(frame, content, header);
                }
                return false;
            }
        });
        mScrollableViewPagerLayout.setOnScrollListener(new ScrollableViewPagerLayout.OnScrollListener() {
            @Override
            public void onScroll(int currentY, int maxY) {
                mScrollFactor = 10 * currentY * 0.1f / maxY;

            }
        });

        mViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
                setCheckTitle(position);
                mScrollableViewPagerLayout.getHelper().setCurrentScrollableContainer(mFragments.get(position));
                if (mScrollFactor < 1 && position < mFragments.size()) {
                    mFragments.get(position).gotoTop();
                }
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });
    }


    @Override
    public void getInitData() {
        mSkillBiz.getSkillFilter();
        mSkillBiz.getSkillCate();
    }


    @Override
    public void requesting() {

    }

    /**
     * 刷新成功
     */

    public void refreshComplete() {
        if (mRefresh != null) mRefresh.refreshComplete();
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mSkillBiz == null) return;
        if (mSkillBiz.SkillCate.equals(type)) {
            HnSkillTabModel model = (HnSkillTabModel) obj;

            mRoomId = model.getD().getRecommend_room_id();
            initCate(model.getD().getList());
            setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
            if (mIvHead1 != null && mIvHead2 != null){
//                model.getD().setTechnician_show_avatar(HnUserControl.getInstance().getUserAvatar() + "," + HnUserControl.getInstance().getUserAvatar());
                if (!TextUtils.isEmpty(model.getD().getTechnician_show_avatar())){
                    String[] split = model.getD().getTechnician_show_avatar().split(",");
                    if (split == null) return;
                    if (split.length == 1){
                        ExtKt.visible(mIvHead1,true);
                        ExtKt.visible(mIvHead2,false);
                        FrescoExtKt.setControllerDefUrlNoPlace( mIvHead1, split[0]);
                    }else if (split.length  >= 2){
                        ExtKt.visible(mIvHead1,true);
                        ExtKt.visible(mIvHead2,true);
                        FrescoExtKt.setControllerDefUrlNoPlace( mIvHead1,split[0]);
                        FrescoExtKt.setControllerDefUrlNoPlace( mIvHead2, split[1]);
                    }
                    split=null;
                }else {
                    ExtKt.visible(mIvHead1,false);
                    ExtKt.visible(mIvHead2,false);
                }
            }
        } else if (mSkillBiz.SkillUserListFilter.equals(type)) {
            HnSkillFilterModel model = (HnSkillFilterModel) obj;
            if (model.getD() != null&& model.getD().getPrice() != null && model.getD().getPrice().size() != 0) {
                mPriceData.clear();
                mPriceData.addAll(model.getD().getPrice());
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mSkillBiz == null) return;
        if (mSkillBiz.SkillCate.equals(type)) {
            initCate(null);
            HnToastUtils.showToastShort(msg);
            setLoadViewState(HnLoadingLayout.Error, mLoadingLayout);
        }
    }

    private HnSkillFilterPop mFilterPop;

    @OnClick(R.id.mIvAll)
    public void onViewClicked(View view) {
        if (mFilterPop == null){
            mFilterPop = new HnSkillFilterPop(HnSkillShareActivity.this);
            mFilterPop.init(mPriceData, new Function7<String, String, Integer, Integer, Integer, Integer, Integer, Unit>() {
                @Override
                public Unit invoke(String sex, String price, Integer min, Integer max,
                                   Integer sexPos, Integer sortPos, Integer pricePos) {
                    if(mFilterData.size()>0&&mViewPager.getCurrentItem()<mFilterData.size()){
                        mFilterData.set(mViewPager.getCurrentItem(),new HnSkillFilterBean(sexPos,sortPos,pricePos));
                    }
                    if (mFragments != null && mFragments.size() > 0 && mViewPager != null){
                        ((HnSkillCateFragment)mFragments.get(mViewPager.getCurrentItem())).filterData(sex, price, min, max);
                    }
                    return null;
                }
            });
            mFilterPop.setOnDismissListener(new BasePopupWindow.OnDismissListener() {
                @Override
                public void onDismiss() {
                    if (mIvAll == null) return;
                    mIvAll.setRightDrawable(R.drawable.icon_filter_arrow_bottom);
                }
            });
        }
        if (mIvAll == null || mFilterPop == null) return;
        if(mFilterData.size()==0||mViewPager.getCurrentItem()>=mFilterData.size()){
            mFilterPop.setData(0,0,-1);
        }else {
            mFilterPop.setData(mFilterData.get(mViewPager.getCurrentItem()).getSexPos(),
                    mFilterData.get(mViewPager.getCurrentItem()).getSortPos(),
                    mFilterData.get(mViewPager.getCurrentItem()).getPricePos());
        }

        if (!mFilterPop.isShowing()){
            mIvAll.setRightDrawable(R.drawable.icon_filter_arrow_top);
            mFilterPop.showPopupWindow(view);
        }
    }
}
