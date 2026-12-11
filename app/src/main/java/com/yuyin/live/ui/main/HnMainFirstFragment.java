package com.yuyin.live.ui.main;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.CycleInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import com.bumptech.glide.Glide;
import com.google.gson.Gson;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.config.HnConstants;
import com.hn.library.config.LyRedpacketContents;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.im.TCChatRoomMgr;
import com.hn.library.manager.HnAppManager;
import com.hn.library.network.HnNetworkUtils;
import com.hn.library.tab.SlidingTabLayout;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.orhanobut.hawk.Hawk;
import com.rance.chatui.util.MediaManager;
import com.reslibrarytwo.bean.HnEnterRoomRedpacketBean;
import com.reslibrarytwo.bean.HnImKnighthoodAllBean;
import com.reslibrarytwo.bean.HnImMessageBean;
import com.reslibrarytwo.bean.HnRoomFloatBean;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.event.ForestBossNotice;
import com.reslibrarytwo.event.ForestGiftNotice;
import com.reslibrarytwo.event.SpaceTravelGiftNotice;
import com.reslibrarytwo.model.HnAppNotificationModel;
import com.reslibrarytwo.model.HnFullNotifyModel;
import com.reslibrarytwo.model.HnRoomCamptionNotiyModel;
import com.reslibrarytwo.model.HnSkillOrderCenterModel;
import com.tencent.imsdk.v2.V2TIMMessage;
import com.videolibrary.jzvd.Jzvd;
import com.yuyin.live.HnMainActivity;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnCommunityBiz;
import com.yuyin.live.biz.HnHomeBiz;
import com.yuyin.live.floatingview.FloatingView;
import com.yuyin.live.floatingview.RedEnvelopeFloatingView;
import com.yuyin.live.model.HnHomeDialogModel;
import com.yuyin.live.model.HnLiveRoomNotifyUserModel;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.TtZegoInit;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.room.activity.HnRoomInviteDialogActivity;
import com.yuyin.live.room.entity.HnRoomImGiftMsgEntity;
import com.yuyin.live.room.entity.HnRoomImMsgEntity;
import com.yuyin.live.room.entity.HnRoomImPkEntity;
import com.yuyin.live.room.entity.HnRoomPublicChatBean;
import com.yuyin.live.room.entity.HnRoomTurntableRewardBean;
import com.yuyin.live.room.fragment.pk.HnPkNowFragment;
import com.yuyin.live.room.game.nugget.model.HnNuggetPushModel;
import com.yuyin.live.room.manager.HnRedpacketAllManager;
import com.yuyin.live.room.manager.TtKnighthoodUpgradManager;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;
import com.yuyin.live.room.utils.HnRoomPublicChatUtils;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.chat.activity.HnCallVoiceActivity;
import com.yuyin.live.ui.heartbeat.activity.HnHearBeatHintEarCallActivity;
import com.yuyin.live.ui.home.fragment.HnHomeLiveFragment;
import com.yuyin.live.ui.home.fragment.HnHomePartyFragment;
import com.yuyin.live.ui.home.fragment.HnHomeSkillFragment;
import com.yuyin.live.ui.home.fragment.HnLiveRoomChildFragment;
import com.yuyin.live.ui.login.activity.HnLoginActivity;
import com.yuyin.live.ui.search.activity.HnSearchActivity;
import com.yuyin.live.ui.skill.activity.HnOrderMessageNewActivity;
import com.yuyin.live.ui.skill.activity.HnSkillHintEarCallActivity;
import com.yuyin.live.ui.skill.fragment.HnSkillGoldChildFragment;
import com.yuyin.live.ui.tab.HnViewPagerAdapter;
import com.yuyin.live.ui.teenagers.activity.HnTeenagersDialogActivity;
import com.yuyin.live.ui.userrank.activity.HnRankLiveActivity;
import com.yuyin.live.ui.userrank.activity.HnRankPartyActivity;
import com.yuyin.live.widget.HnFullNotifyView;
import com.zego.ve.Log;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 首页mIsParty：true
 * 电台mIsParty：false
 */

public class HnMainFirstFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener, TCChatRoomMgr.TCChatRoomListener {


    @BindView(R.id.viewStatus)
    View mViewStatus;
    @BindView(R.id.mTvNetHint)
    TextView mTvNetHint;

    @BindView(R.id.mSlidTab)
    SlidingTabLayout mSlidTab;
    @BindView(R.id.viewPager)
    ViewPager mViewPager;

    @BindView(R.id.mIvTopList)
    View mIvTopList;
//    @BindView(R.id.liveSearch)
//    View liveSearch;
//    @BindView(R.id.titleSearch)
//    View titleSearch;
//    @BindView(R.id.titleRank)
//    View titleRank;
    @BindView(R.id.mHScrollRedpacket)
    HorizontalScrollView mHScrollRedpacket;
    @BindView(R.id.mTvGoOtherRoom)
    TextView mTvGoOtherRoom;

    private List<HnTabCateBean> mTitles = new ArrayList<>();
    private List<Fragment> mFragments = new ArrayList<>();

    private TCChatRoomMgr mTcChatRoomListener;
    private Gson mGson;

    private HnHomeBiz mHomeBiz;
    private HnRedpacketAllManager mRedpacketAllManager;
    private String mNowRedpacketAllRoomId = "";//当前飘屏全局红包房间id
    private long mClickTime = 0;
    private boolean mIsParty=true;
    public static HnMainFirstFragment newInstance(boolean party) {
        HnMainFirstFragment fragment = new HnMainFirstFragment();
        Bundle bundle=new Bundle();
        bundle.putBoolean("party",party);
        fragment.setArguments(bundle);
        return fragment;
    }
    @Override
    public int getContentViewId() {
        return R.layout.fragment_home_room;
    }


    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mIsParty=getArguments().getBoolean("party",true);
        mActivity.addLinearStatusBar(mViewStatus);
        mHomeBiz = new HnHomeBiz(mActivity);
        mHomeBiz.setListener(this);
        mTcChatRoomListener = TCChatRoomMgr.getInstance();
        mTcChatRoomListener.setMessageListener(this);

        initTab();
        initListener();

    }

    /**
     * 初始化Tab数据
     */
    private void initTab() {
        mTitles.clear();
        mFragments.clear();
        if(!mIsParty){
            HnTabCateBean tabParty = new HnTabCateBean("", "首页");
            mTitles.add(tabParty);
            mFragments.add(new HnHomeNewPartyFragment());
//            mFragments.add(new HnHomePartyFragment());

//            HnTabCateBean skill = new HnTabCateBean("", getString(R.string.home_skill_tab));
//            mTitles.add(skill);
//            mFragments.add(new HnHomeSkillFragment());

//            HnTabCateBean mengXin = new HnTabCateBean("", "萌新");
//            mTitles.add(mengXin);
//            mFragments.add(HnLiveRoomChildFragment.newInstance("0", TtRoomConstans.ROOM_LIST_TYPE_CATEGORY));

//            if(HnUserControl.getInstance().haveSkill()){
//                HnTabCateBean user = new HnTabCateBean("", "萌新");
//                mTitles.add(user);
//                mFragments.add(HnSkillGoldChildFragment.Companion.newInstance(3));
//            }

//            titleSearch.setOnClickListener((v) -> {
//                HnSearchActivity.actionStart(mActivity);
//            });
//            titleRank.setOnClickListener((v) -> {
//                HnRankPartyActivity.luncher(mActivity, true);
//            });
        }else {
            HnTabCateBean tabCommunity = new HnTabCateBean(HnCommunityBiz.CommunitySelection, getString(R.string.main_live), "");
            mTitles.add(tabCommunity);
            mFragments.add(new HnHomeLiveFragment());

//            mSlidTab.setVisibility(View.INVISIBLE);
//            titleSearch.setVisibility(View.VISIBLE);
//            titleSearch.setOnClickListener((v) -> {
//                HnSearchActivity.actionStart(mActivity);
//            });
//            titleRank.setVisibility(View.INVISIBLE);
//            liveSearch.setVisibility(View.VISIBLE);

//            mIvTopList.setVisibility(View.VISIBLE);
//            mIvTopList.setOnClickListener((v) -> {
//                HnRankLiveActivity.luncher(mActivity, false);
//            });
//            titleRank.setOnClickListener((v) -> {
//                HnRankLiveActivity.luncher(mActivity, false);
//            });
        }
//        liveSearch.setOnClickListener((v) -> {
//            HnSearchActivity.actionStart(mActivity);
//        });

        HnViewPagerAdapter adapter = new HnViewPagerAdapter(getChildFragmentManager(), mFragments, mTitles);
        mViewPager.setOffscreenPageLimit(mFragments.size());
        mViewPager.setAdapter(adapter);
        mSlidTab.setViewPager(mViewPager);

        mViewPager.setCurrentItem(0);
        mSlidTab.setCurrentTab(0);
        selectedTab(0);
    }

    /**
     * 选中指定的tab
     *
     * @param position 下标
     */
    private void selectedTab(int position) {
        if (mActivity == null || mSlidTab == null) return;
        try {
            for (int i = 0; i < mTitles.size(); i++) {
                if (i == position) {
                    updateTabTextUi(position, true);
                } else {
                    updateTabTextUi(i, false);
                }
            }
        } catch (Exception e) {
        }
    }

    /**
     * 更新tab文字样式
     *
     * @param position 下标
     * @param isCheck  是否选中
     */
    private void updateTabTextUi(int position, boolean isCheck) {
        if (mSlidTab == null) return;
        TextView titleView = mSlidTab.getTitleView(position);
        if (titleView != null) {
            titleView.setTypeface(Typeface.createFromAsset(mActivity.getAssets(), "fonts/YouSheBiaoTiYuan.otf"));
            titleView.setTextSize(isCheck ? 25 : 20);
        }
    }


    private void initListener() {
        mViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override
            public void onPageSelected(int position) {
                selectedTab(position);
                RedEnvelopeFloatingView.getInstance().refreshRedEnvelopeList();
            }

            @Override
            public void onPageScrollStateChanged(int state) {
            }
        });
    }



    @Override
    public void fetchData() {
    }

    @OnClick({R.id.mTvNetHint,R.id.mTvGoOtherRoom})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvNetHint:
                HnNetworkUtils.openWirelessSettings(mActivity);
                break;
            case R.id.mTvGoOtherRoom:
                if (!showCanClickTouch()) return;
                if (!TextUtils.isEmpty(mNowRedpacketAllRoomId) && !"0".equals(mNowRedpacketAllRoomId)) {
                    HnRoomEnterActivity.luncher(getActivity(), mNowRedpacketAllRoomId, false, "", "");
                }
                break;
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        Glide.with(this).pauseRequests();
    }

    @Override
    public void onResume() {
        super.onResume();
        ///刷新红包
        RedEnvelopeFloatingView.getInstance().refreshRedEnvelopeList();
        Glide.with(this).resumeRequests();
        if (mActivity != null && mTvNetHint != null) {
            mActivity.setNetHintsetVisibility(HnNetworkUtils.NetworkType.NETWORK_NO != HnNetworkUtils.getNetworkType(), mTvNetHint);
        }

    }

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (!isVisibleToUser) {

            if(!mIsParty){
                if(mFragments.size()>1&&mFragments.get(mFragments.size()-1) instanceof HnHomeSkillFragment){
                    ((HnHomeSkillFragment)mFragments.get(mFragments.size()-1)).stopPlayingVoice();
                }
            }
            pagePause();
        } else {
            pageResume();
            MediaManager.pause();
            HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
            MediaManager.release();
            Jzvd.releaseAllVideos();
        }
    }


    public void pageResume() {
    }

    public void pagePause() {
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

    public void removeGuide() {
      /*  if (mFragments.size() > 0) {
            ((HnHomeRecommondSkillFragment) mFragments.get(0)).removeGuide();
        }*/
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
    }

    @Override
    public void onJoinGroupCallback(int code, String msg) {

    }

    @Override
    public void onReceiveMsg(int type, String content, V2TIMMessage timMessage) {
        try {
            if (TextUtils.isEmpty(content)) return;
            JSONObject jsonObject = new JSONObject(content);
            String msgType = jsonObject.getString("type");
            if (mGson == null) mGson = new Gson();
            if (mActivity != null) mActivity.runOnUiThread(new Runnable() {

                @Override
                public void run() {
                    if (HnConstants.RoomImMsg.Red_Envelope_Coming.equals(msgType)) {
                        HnRoomImMsgEntity entity = mGson.fromJson(content, HnRoomImMsgEntity.class);
                        setAllRedpacketMsg(entity);
                    }
                }
            });
        } catch (Exception e) {
            HnWriteLogSDCard.writeLog("红包消息通知", e.toString(), null);
        }
    }

    @Override
    public void onGroupDelete(String roomId) {

    }

    private synchronized void setAllRedpacketMsg(HnRoomImMsgEntity entity) {
        if (LyRedpacketContents.Redpacket_Type_All.equals(entity.getData().getGet_type())) {
            mNowRedpacketAllRoomId = entity.getData().getRoom_id();
            if (mRedpacketAllManager == null) {
                mRedpacketAllManager = new HnRedpacketAllManager(mHScrollRedpacket, mActivity);
            }
            mRedpacketAllManager.addData(entity.getData());
        }
    }

    /**
     * 判断是否可点击
     *
     * @return
     */
    private boolean showCanClickTouch() {
        if ((System.currentTimeMillis() - mClickTime) < 1000) {
            return false;
        } else {
            mClickTime = System.currentTimeMillis();
            return true;
        }
    }

}
