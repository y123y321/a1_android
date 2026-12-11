package com.yuyin.live.ui.main;

import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.yuyin.live.ui.skill.activity.HnOrderMessageNewActivity;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.tab.SlidingTabLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.HnMainActivity;
import com.yuyin.live.R;
import com.yuyin.live.ui.chat.activity.HnChatMatchActivity;
import com.yuyin.live.ui.home.activity.HnAttentionActivity;
import com.yuyin.live.ui.home.activity.HnHotChatActivity;
import com.yuyin.live.ui.home.fragment.HnHomeAttentionFragment;
import com.yuyin.live.ui.skillauth.activity.HnSkillAuthChooseSkillActivity;
import com.yuyin.live.ui.tab.HnTabPagerLazyAdapter;
import com.yuyin.live.ui.chat.fragment.HnHotChatFragment;
import com.yuyin.live.ui.chat.fragment.HnMessageFragment;
import com.yuyin.live.room.view.HnMoveLinerLayout;

import java.util.ArrayList;
import java.util.List;

import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import butterknife.OnClick;

public class HnMainMessageFragment extends HnViewPagerBaseFragment {

    @BindView(R.id.mSlidTab)
    SlidingTabLayout mSlidTab;
    @BindView(R.id.mViewPager)
    ViewPager mViewPager;
    @BindView(R.id.mTvNeglect)
    ImageView mTvNeglect;

    @BindView(R.id.mTvPaiDan)
    ImageView mTvPaiDan;

    @BindView(R.id.viewStatus)
    View viewStatus;
//    @BindView(R.id.mLlMoveView)
//    HnMoveLinerLayout mLlMoveView;

    private List<HnViewPagerBaseFragment> mFragments = new ArrayList<>();
    private List<HnTabCateBean> mTitles = new ArrayList<>();


    @Override
    public int getContentViewId() {
        return R.layout.fragment_home_message;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mActivity.addConstraintStatusBar(viewStatus);
        mTvPaiDan.setVisibility(HnUserControl.getInstance().haveSkill()?View.GONE:View.GONE);

//        if (mLlMoveView != null){
//            mLlMoveView.setOnFloatClickListener(new HnMoveLinerLayout.OnClickListener() {
//                @Override
//                public void onClick() {
//                    if (mActivity == null){
//                        return;
//                    }
//                    mActivity.showDoing("", null);
//                    HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
//                        @Override
//                        public void onGranted() {
//                            if (getActivity() == null || mActivity == null) return;
//                            mActivity.done();
////                            HnLocationBiz.getInsrance().startLocation(getActivity());
//                            openActivity(HnChatMatchActivity.class);
//                        }
//                        @Override
//                        public void onDenied(String message) {
//                            if (getActivity() == null || mActivity == null) return;
//                            mActivity.done();
//                            openActivity(HnChatMatchActivity.class);
//                            HnToastUtils.showCenterToast((R.string.open_location_have_match_good_user));
//                        }
//                        @Override
//                        public void rationale(boolean goPeimission) { }
//                    }).checkPermission(mActivity, Permission.Group.LOCATION);
//                }
//            });
//        }
    }

    private void initFragments() {
        mFragments.clear();
        mTitles.clear();

        mTitles.add(new HnTabCateBean("home", HnUiUtils.getString(R.string.main_msg), "1"));
//        mTitles.add(new HnTabCateBean("home", HnUiUtils.getString(R.string.follow),"3"));
//        mTitles.add(new HnTabCateBean("home", HnUiUtils.getString(R.string.hot_public_chat),"2"));

        mFragments.add(HnMessageFragment.newInstance());
//        mFragments.add(HnHomeAttentionFragment.newInstance());
//        mFragments.add(HnHotChatFragment.newInstance("home"));


        if (mActivity == null || getActivity() == null) return;
        HnTabPagerLazyAdapter adapter = new HnTabPagerLazyAdapter(getChildFragmentManager(), mFragments, mTitles);
        mViewPager.setOffscreenPageLimit(mFragments.size());
        mViewPager.setAdapter(adapter);
        mSlidTab.setViewPager(mViewPager);

        mViewPager.setCurrentItem(0);
        setCheckTitle(0);
        mViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override
            public void onPageSelected(int position) {
                setCheckTitle(position);
                if (mTvNeglect != null)
                    mTvNeglect.setVisibility(position == 0 ? View.VISIBLE : View.GONE);
                if(mTvPaiDan!=null)
                    mTvPaiDan.setVisibility(HnUserControl.getInstance().haveSkill()?View.VISIBLE:View.GONE);
                if (position == 2) {
                    ((HnMainActivity) getActivity()).setTabVisibility(false);
                } else {
                    ((HnMainActivity) getActivity()).setTabVisibility(true);
                }
            }

            @Override
            public void onPageScrollStateChanged(int state) {
            }
        });
    }

    private void setCheckTitle(int position) {
        if (mActivity == null || mSlidTab == null) return;
        try {
            for (int i = 0; i < mTitles.size(); i++) {
                if (i == position) {
                    setTabTextStateTitle(position, true, mSlidTab);
                } else {
                    setTabTextStateTitle(i, false, mSlidTab);
                }
            }
        } catch (Exception e) {
        }
    }

    protected void setTabTextStateTitle(int position, boolean isCheck, SlidingTabLayout mSlidTab) {
        if (mSlidTab == null) return;
        TextView titleView = mSlidTab.getTitleView(position);
        if (titleView != null) {
            titleView.setTextSize(isCheck ? 20 : 15);
            titleView.setTypeface(isCheck ? Typeface.defaultFromStyle(Typeface.BOLD) : Typeface.defaultFromStyle(Typeface.NORMAL));
        }
    }

    @Override
    public void fetchData() {
        initFragments();
    }


    @OnClick({R.id.mTvNeglect,R.id.mTvPaiDan})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.mTvNeglect:
                if (mViewPager.getCurrentItem() == 0 && mFragments.size() > 0)
                    ((HnMessageFragment) mFragments.get(0)).clearAllMessage();
                break;
            case R.id.mTvPaiDan:
                if (mViewPager.getCurrentItem() == 0 && mFragments.size() > 0)
                    if (HnUserControl.getInstance().getUserInfo() != null) {
                        if (TextUtils.isEmpty(HnUserControl.getInstance().getUserInfo().getTechnician_user_status())) {
                            showAuthDialog();
                        } else if ("N".equals(HnUserControl.getInstance().getUserInfo().getTechnician_user_status())) {
                            if (mActivity != null) {
                                CommDialog.newInstance(mActivity)
                                        .setContent("你已被取消陪玩身份，无法进入派单中心")
                                        .setClickListen(() -> {

                                        })
                                        .setRightText("知道了")
                                        .show();
                            }
                        } else {
                            if (mActivity != null) {
                                HnOrderMessageNewActivity.Companion.actionStart(mActivity);
//                                mHeadData.get(position).setNum(0);
                            }
                        }
                    } else {
                        showAuthDialog();
                    }
                break;

//            case R.id.mIvHotChat:
//                HnHotChatActivity.lunch(mActivity);
//                break;
//
//            case R.id.mIvAttention:
//                HnAttentionActivity.lunch(mActivity);
//                break;
        }
    }


    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser) {
//            if (mActivity != null) mActivity.setColorStatue(R.color.white, true);
            pageResume();
        } else {
            pagePause();
        }
    }


    public void pageResume() {
        pageChildResume();
    }

    public void pageChildResume() {
        if (mViewPager != null && mViewPager.getCurrentItem() < mFragments.size()) {
            switch (mViewPager.getCurrentItem()) {
                case 0:
                    ((HnMessageFragment) mFragments.get(mViewPager.getCurrentItem())).pageResume();
                    break;
                case 1:
                    ((HnHomeAttentionFragment) mFragments.get(mViewPager.getCurrentItem())).pageResume();
                    break;
                case 2:
                    ((HnHotChatFragment) mFragments.get(mViewPager.getCurrentItem())).pageResume();
                    break;
            }
        }
    }

    public void pagePause() {
        if (mViewPager != null && mViewPager.getCurrentItem() < mFragments.size()) {
            switch (mViewPager.getCurrentItem()) {
                case 0:
                    ((HnMessageFragment) mFragments.get(mViewPager.getCurrentItem())).pagePause();
                    break;
                case 1:
                    ((HnHomeAttentionFragment) mFragments.get(mViewPager.getCurrentItem())).pagePause();
                    break;
                case 2:
                    ((HnHotChatFragment) mFragments.get(mViewPager.getCurrentItem())).pagePause();
                    break;
            }
        }
    }

    public void initHeadMsgNum() {
        if (mFragments.size() > 0)
            ((HnMessageFragment) mFragments.get(0)).initHeadMsgNum();
    }

    public void setViewPagerCurrentItem() {
        if (mViewPager == null) return;
        mViewPager.setCurrentItem(0);
    }
    private void showAuthDialog() {
        if (mActivity == null) return;
        CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
            @Override
            public void leftClick() {

            }

            @Override
            public void rightClick() {
                if (mActivity == null) return;
                HnSkillAuthChooseSkillActivity.luncher(mActivity);
            }
        }).setContent((R.string.message_skill_auth_can_to_order_center)).setRightText(R.string.to_certification).showDialog();
    }
}
