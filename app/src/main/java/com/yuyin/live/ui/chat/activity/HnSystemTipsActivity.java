package com.yuyin.live.ui.chat.activity;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.hn.library.HnBaseApplication;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.config.HnConstants;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.tab.SlidingTabLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.reslibrarytwo.bean.HnImMessageBean;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.reslibrarytwo.bean.HnTiantongNoticeBean;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.HnSystemNotifyModel;
import com.yuyin.live.R;
import com.yuyin.live.base.fragment.BaseScollFragment;
import com.yuyin.live.ui.chat.fragment.HnSystemOFragment;
import com.yuyin.live.ui.chat.fragment.HnSystemTFragment;
import com.yuyin.live.ui.tab.HnScrollViewPagerAdapter;
import com.yuyin.live.ui.tab.HnTabPagerLazyAdapter;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.userhome.fragment.HnUserHomeAllFragment;
import com.yuyin.live.ui.userhome.fragment.HnUserHomeCommunityFragment;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity;
import com.yuyin.live.ui.account.activity.HnWithdrawLogActivity;
import com.yuyin.live.ui.user.activity.HnUploadMineAlbumActivity;
import com.yuyin.live.ui.wall.activity.HnConfessionWallDetailActivity;
import com.yuyin.live.ui.chat.adapter.HnSystemNoticeAdapter;
import com.yuyin.live.biz.HnMessageBiz;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 */

public class HnSystemTipsActivity extends BaseActivity implements BaseRequestStateListener {

    @BindView(R.id.mSlidTab)
    SlidingTabLayout mSlidTab;

    @BindView(R.id.mViewPager)
    ViewPager mViewPager;

    private List<HnViewPagerBaseFragment> mFragments = new ArrayList<>();

    protected List<HnTabCateBean> mTitles = new ArrayList<>();

    public static void luncher(Activity activity) {
        activity.startActivity(new Intent(activity, HnSystemTipsActivity.class));
    }

    @Override
    public int getContentViewId() {
        return R.layout.systemtips_layout;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {


        initListener();
    }

    private void initListener() {
        setTitle("系统消息");
        setShowBack(true);
        mTitles.add(new HnTabCateBean(0,"系统消息"));
        mTitles.add(new HnTabCateBean(1,"官方公告"));
        mFragments.add(HnSystemTFragment.newInstance(false));
        mFragments.add(HnSystemOFragment.newInstance(true));
        mViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
//                if (ivQuestion == null) return;
//                ExtKt.visible(ivQuestion, position == 1);
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });

        HnTabPagerLazyAdapter adapter = new HnTabPagerLazyAdapter(getSupportFragmentManager(), mFragments, mTitles);
        mViewPager.setOffscreenPageLimit(mFragments.size());
        mViewPager.setAdapter(adapter);
        mSlidTab.setViewPager(mViewPager);
        mViewPager.setCurrentItem(getIntent().getIntExtra("position", 0));
    }

    @Override
    public void getInitData() {
//        mMsgBiz.getSystemNotify(mPage);

    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {

    }

    @Override
    public void requestFail(String type, int code, String msg) {

    }



    private void setCheckTitle(int position) {
        if (mSlidTab == null) return;
        try {
            for (int i = 0; i < mTitles.size(); i++) {
                if (i == position) {
                    setTabTextStateTitle(position, true);
                } else {
                    setTabTextStateTitle(i, false);
                }
            }
        } catch (Exception e) {
        }
    }

    protected void setTabTextStateTitle(int position, boolean isCheck) {
        if (mSlidTab == null) return;
        TextView titleView = mSlidTab.getTitleView(position);
        if (titleView != null) {
            titleView.setTypeface(isCheck ? Typeface.defaultFromStyle(Typeface.BOLD) : Typeface.defaultFromStyle(Typeface.NORMAL));
            titleView.setTextSize(isCheck ? 16 : 14);
        }
    }


    @Override
    public void onDestroy() {
        super.onDestroy();

    }

    @Override
    protected void onResume() {
        super.onResume();

    }

    @Override
    protected void onPause() {
        super.onPause();

    }

}
