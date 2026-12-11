package com.yuyin.live.ui.home.fragment;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.tab.SlidingTabLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnColorfulNicknameUtil;
import com.hn.library.view.poptransformerstip.TipGravity;
import com.hn.library.view.poptransformerstip.TransformersTip;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.reslibrarytwo.model.HnHomeModel;
import com.reslibrarytwo.model.HnPublicChatTopModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.chat.activity.HnChatPublicAndRichActivity;
import com.yuyin.live.ui.search.activity.HnSearchActivity;
import com.yuyin.live.ui.tab.HnViewPagerAdapter;
import com.yuyin.live.biz.HnHomeBiz;
import com.yuyin.live.ui.userrank.activity.HnRankPartyActivity;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

public class HnHomeLivePartyFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {


    @BindView(R.id.mSlidTab)
    SlidingTabLayout mSlidTab;
    @BindView(R.id.mViewPager)
    ViewPager mViewPager;

    @BindView(R.id.mIvHomeTopHeadBg)
    ImageView mIvHomeTopHeadBg;
    @BindView(R.id.mIvHomeTopHead)
    FrescoImageView mIvHomeTopHead;

    private TransformersTip mTopMsgTip;
    private HnPublicChatTopModel.DBean.TopMsgBean mTopBean;
    private HnHomeBiz mHomeBiz;

    @Override
    public int getContentViewId() {
        return R.layout.fragment_home_live_party;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        initTab();
        mHomeBiz = new HnHomeBiz(mActivity);
        mHomeBiz.setListener(this);
    }

    @Override
    public void fetchData() {
        if (mHomeBiz == null) return;
        mHomeBiz.getHomeData();
    }

    private List<HnTabCateBean> mTitles = new ArrayList<>();
    private List<Fragment> mFragments = new ArrayList<>();

    private void initTab() {
        mTitles.clear();
        mFragments.clear();

        HnTabCateBean tabLive = new HnTabCateBean("", "倾听");
        mTitles.add(tabLive);


        mFragments.add(new HnHomeLiveFragment());

        HnViewPagerAdapter adapter = new HnViewPagerAdapter(getChildFragmentManager(), mFragments, mTitles);
        mViewPager.setOffscreenPageLimit(mFragments.size());
        mViewPager.setAdapter(adapter);
        mSlidTab.setViewPager(mViewPager);
        mViewPager.setCurrentItem(0);
        mSlidTab.setCurrentTab(0);
        setCheckTitle(0);

        mViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
                setCheckTitle(position);
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });
    }

    @OnClick({R.id.mIvSearch, R.id.mIvTopList, R.id.mIvHomeTopHeadBg})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mIvSearch:
                HnSearchActivity.actionStart(mActivity);
                break;
            case R.id.mIvTopList:
                HnRankPartyActivity.luncher(mActivity, true);
                break;
            case R.id.mIvHomeTopHeadBg:
                HnChatPublicAndRichActivity.actionStart(mActivity, 0, "-1");
                break;
        }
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
            titleView.setTextSize(isCheck ? 20 : 16);
            titleView.setTypeface(isCheck ? Typeface.defaultFromStyle(Typeface.BOLD) : Typeface.defaultFromStyle(Typeface.NORMAL));
        }

    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mHomeBiz == null) return;
        if (mHomeBiz.HomeData.equals(type)) {
            HnHomeModel model = (HnHomeModel) obj;
            if (model.getD() != null && model.getD().getTop_msg() != null) {
                mTopBean = model.getD().getTop_msg();
                setTopMsg();
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mHomeBiz == null) return;
        if (mHomeBiz.HomeData.equals(type)) {
            mIvHomeTopHead.setVisibility(View.GONE);
            dismissTopMsgUserTip();
        } else {
            HnToastUtils.showToastShort(msg);
        }
    }




    @Subscribe(threadMode = ThreadMode.MAIN)
    public void topMsgUpdata(HnPublicChatTopModel.DBean.TopMsgBean bean) {
        if (bean != null) {
            mTopBean = bean;
            setTopMsg();
        }
    }

    public void setTopMsg() {
        if (HnAppConfigUtil.isMarket()) {
            mIvHomeTopHeadBg.setVisibility(View.GONE);
            mIvHomeTopHead.setVisibility(View.GONE);
            dismissTopMsgUserTip();
            return;
        }
        if (mTopBean != null && !TextUtils.isEmpty(mTopBean.getUser_id()) && !"0".equals(mTopBean.getUser_id())) {
            FrescoExtKt.setControllerDefUrl( mIvHomeTopHead, mTopBean.getUser_avatar());
            if (isVisibleToUser) {
                CharSequence text = HnColorfulNicknameUtil.buildNicknameInText(
                        mTopBean.getUser_nickname() + "：" + mTopBean.getMsg_content(),
                        mTopBean.getUser_nickname(), mTopBean.getUser_colorful_nickname());
                showTopMsgUserPop(mIvHomeTopHead, text);
            }
            mIvHomeTopHead.setVisibility(View.VISIBLE);
        } else {
            mIvHomeTopHead.setVisibility(View.GONE);
            dismissTopMsgUserTip();
        }
    }

    public void showTopMsgUserPop(View view, CharSequence text) {
        dismissTopMsgUserTip();
        if (getActivity() == null || view == null || !isVisibleToUser) return;
        mTopMsgTip = new TransformersTip(view, R.layout.pop_top_msg_user_in_home) {

            @Override
            protected void initView(View contentView) {
                TextView tvTopMsg = contentView.findViewById(R.id.tvTopMsg);
                if (tvTopMsg != null && !TextUtils.isEmpty(text)) {
                    tvTopMsg.setText(text);
                }
            }
        }.setBgColor(ContextCompat.getColor(mActivity, R.color.bg_home_top_msg_tip)) // 设置背景色
                .setShadowColor(Color.parseColor("#33000000")) // 设置阴影色
                .setArrowHeightDp(6) // 设置箭头高度
                .setRadiusDp(4) // 设置浮窗圆角半径
                .setTipGravity(TipGravity.TO_BOTTOM_CENTER) // 设置浮窗相对于锚点控件展示的位置
                .setTipOffsetXDp(0) // 设置浮窗在 x 轴的偏移量
                .setTipOffsetYDp(0) // 设置浮窗在 y 轴的偏移量
                .setArrowOffsetXDp(12) // 设置箭头在 x 轴的偏移量
                .setArrowOffsetYDp(0) // 设置箭头在 y 轴的偏移量
                .setArrowGravity(TipGravity.TO_TOP_ALIGN_START) // 设置浮窗相对于锚点控件展示的位置
                .setShadowSizeDp(0) // 设置阴影宽度
                .setBackgroundDimEnabled(false) // 设置是否允许浮窗的背景变暗
                .setDismissOnTouchOutside(true) // 设置点击浮窗外部时是否自动关闭浮窗
        ;
        mTopMsgTip.setFocusable(false);
        mTopMsgTip.show(); // 显示浮窗
    }

    private void dismissTopMsgUserTip() {
        try {
            if (mTopMsgTip != null) {
                mTopMsgTip.dismissTip();
                mTopMsgTip = null;
            }
        } catch (Exception e) {
        }
    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (hidden) {
            dismissTopMsgUserTip();
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }
}
