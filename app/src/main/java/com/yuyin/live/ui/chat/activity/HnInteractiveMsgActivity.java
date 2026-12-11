package com.yuyin.live.ui.chat.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.config.HnConstants;
import com.hn.library.tab.SlidingTabLayout;
import com.hn.library.tab.listener.OnTabSelectListener;
import com.hn.library.utils.HnUiUtils;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.reslibrarytwo.event.EventBusBean;
import com.yuyin.live.R;
import com.yuyin.live.ui.community.fragment.HnCommunityMsgFragment;
import com.yuyin.live.ui.tab.HnTabPagerLazyAdapter;
import com.yuyin.live.ui.chat.fragment.HnFollowMsgFragment;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/**
 * 互动消息
 */

public class HnInteractiveMsgActivity extends BaseActivity {
    @BindView(R.id.mSlidTab)
    SlidingTabLayout mSlidTab;
    @BindView(R.id.mViewPager)
    ViewPager mViewPager;
    private List<HnTabCateBean> mTitles = new ArrayList<>();
    private List<HnViewPagerBaseFragment> mFragments = new ArrayList<>();
    private int mFollowNum;
    private int mCommunityNum;

    public static void luncher(Activity activity, int followNum, int communityNum) {
        activity.startActivity(new Intent(activity, HnInteractiveMsgActivity.class)
                .putExtra("followNum", followNum)
                .putExtra("communityNum", communityNum)
        );
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_interactive_msg;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowBack(true);
        setTitle(R.string.interaction_message);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }

        initViewPager();
    }

    private void initViewPager() {

        mFollowNum = getIntent().getIntExtra("followNum", 0);
        mCommunityNum = getIntent().getIntExtra("communityNum", 0);

        mTitles.add(new HnTabCateBean("0", getFollowTitle()));
        mTitles.add(new HnTabCateBean("1", getCommunityTitle()));
        mFragments.add(HnFollowMsgFragment.getInstance());
        mFragments.add(HnCommunityMsgFragment.getInstance());

        mViewPager.setOffscreenPageLimit(mTitles.size());
        mViewPager.setAdapter(new HnTabPagerLazyAdapter(getSupportFragmentManager(), mFragments, mTitles));

        mSlidTab.setViewPager(mViewPager);
        mSlidTab.setOnTabSelectListener(new OnTabSelectListener() {
            @Override
            public void onTabSelect(int position) {
            }

            @Override
            public void onTabReselect(int position) {
            }
        });

    }

    private String getFollowTitle() {
        return HnUiUtils.getString(R.string.follow) + " (" + mFollowNum + ")";
    }

    private String getCommunityTitle() {
        return HnUiUtils.getString(R.string.community) + " (" + mCommunityNum + ")";
    }

    private void updateInteractionTabTitle() {
        if (mTitles.size() > 0) {
            mTitles.get(0).setName(getFollowTitle());
        }
        if (mTitles.size() > 1) {
            mTitles.get(1).setName(getCommunityTitle());
        }
        if (mSlidTab == null) return;
        TextView followTitle = mSlidTab.getTitleView(0);
        if (followTitle != null) {
            followTitle.setText(getFollowTitle());
        }
        TextView communityTitle = mSlidTab.getTitleView(1);
        if (communityTitle != null) {
            communityTitle.setText(getCommunityTitle());
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void receiveInteractionMessage(EventBusBean event) {
        if (event == null) return;
        if (HnConstants.EventBus.Msg_Community_Msg.equals(event.getType())) {
            mCommunityNum++;
            updateInteractionTabTitle();
        } else if (HnConstants.EventBus.Msg_Notification_Msg.equals(event.getType())) {
            mFollowNum++;
            updateInteractionTabTitle();
        }
    }

    @Override
    public void getInitData() {

    }

    @Override
    protected void onResume() {
        super.onResume();
        random = HnTracking.INSTANCE.getRandomStr();
        HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getMESSAGE_EACHOTHER(),random);
    }

    @Override
    protected void onPause() {
        super.onPause();
        HnTracking.INSTANCE.onPageEnd(HnTrackingConstant.Companion.getMESSAGE_EACHOTHER(),random);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }
}
