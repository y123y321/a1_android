package com.yuyin.live;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.http.HttpResponseCache;
import android.net.wifi.WifiManager;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;

import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.alibaba.android.arouter.facade.annotation.Route;


import com.hn.library.config.LyRedpacketContents;
import com.google.gson.Gson;

import com.hn.library.HnBaseApplication;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseParseModel;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.statusbar.HnStatusBarCompat;
import com.hn.library.utils.DataTimeUtils;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.utils.DateUtils;
import com.hn.library.utils.HnDateUtils;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnColorfulNicknameUtil;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.view.HnHomeTabLayout;
import com.hn.library.view.viewpager.HnNoScrollViewPager;

import com.hn.library.websocket.WebSocketHandler;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.lzy.okgo.OkGo;
import com.opensource.svgaplayer.SVGAParser;
import com.orhanobut.hawk.Hawk;

import com.hn.library.manager.HnAppManager;
import com.hn.library.network.NetBroadcastReceiver;
import com.hn.library.utils.HnNotifyUtil;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.config.HnConstants;

import com.rance.chatui.enity.IMMessageImpl;
import com.rance.chatui.enity.MessageInfo;
import com.rance.chatui.enity.MessageType;
import com.reslibrarytwo.bean.HnChatFriendMsgBean;
import com.reslibrarytwo.bean.HnImMessageBean;
import com.reslibrarytwo.bean.HnRoomFloatBean;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.HnAdvertisingModel;
import com.reslibrarytwo.model.HnAppNotificationModel;
import com.reslibrarytwo.model.HnAppNotificationReadModel;
import com.reslibrarytwo.model.HnConfigModel;
import com.reslibrarytwo.model.HnFullNotifyModel;
import com.reslibrarytwo.model.HnHomeHaveRedpacketModel;
import com.reslibrarytwo.model.HnLoginModel;
import com.reslibrarytwo.model.HnLoginTargetModel;
import com.reslibrarytwo.model.HnMusicStringModel;
import com.reslibrarytwo.model.HnRoomExitModel;
import com.reslibrarytwo.model.HnRoomHeartBeatModel;
import com.reslibrarytwo.model.HnSkillOrderCenterModel;

import com.hn.library.config.HnSkillConstans;


import com.reslibrarytwo.model.HnTurnBackModel;
import com.videolibrary.imservice.HnImListenerService;
import com.hn.library.im.TCChatRoomMgr;
import com.videolibrary.jzvd.Jzvd;
import com.yuyin.live.floatingview.RedEnvelopeFloatingView;
import com.yuyin.live.model.HnHomeDialogModel;
import com.yuyin.live.room.model.HnRedEnvelopeListModel;
import com.yuyin.live.ui.heartbeat.activity.HnHearBeatHintEarCallActivity;
import com.yuyin.live.ui.home.dailog.HnRedEnvelopeListDialog;
import com.yuyin.live.ui.main.HnMainDiscoverFragment;
import com.yuyin.live.ui.main.HnMainFirstFragment;
import com.yuyin.live.ui.main.HnMainMessageFragment;
import com.yuyin.live.ui.main.HnMainMineFragment;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.chat.activity.HnCallVoiceActivity;
import com.yuyin.live.ui.chat.activity.HnChatActivity;
import com.yuyin.live.ui.home.EarCallUtil;
import com.yuyin.live.ui.home.activity.HnHomeNowCallEarActivity;
import com.yuyin.live.ui.home.OnEarCallListener;
import com.yuyin.live.ui.login.activity.HnLoginActivity;
import com.yuyin.live.ui.skill.activity.HnOrderMessageNewActivity;
import com.yuyin.live.ui.skill.activity.HnSkillHintActivity;
import com.yuyin.live.ui.skill.activity.HnSkillHintEarCallActivity;
import com.yuyin.live.ui.teenagers.activity.HnTeenagersDialogActivity;
import com.yuyin.live.biz.HnHomeBiz;
import com.yuyin.live.biz.HnMusicBiz;
import com.yuyin.live.biz.HnRoomBiz;
import com.yuyin.live.ui.home.dailog.HnUploadAppDialog;
import com.yuyin.live.ui.user.dialog.HnSignDialog;
import com.yuyin.live.ui.teenagers.dialog.HnTeenagersNotOpenDialog;
import com.yuyin.live.ui.user.dialog.HnUserRegressionRewardsDialog;
import com.yuyin.live.floatingview.FloatingView;
import com.yuyin.live.floatingview.MagnetViewListener;
import com.yuyin.live.live.LiveRoomActivity;
import com.yuyin.live.live.biz.HnLiveBiz;
import com.yuyin.live.model.HnLiveRoomNotifyUserModel;
import com.yuyin.live.model.HnUserRegressionRewardsModel;
import com.yuyin.live.receiver.NotificationMessageClickReceiver;
import com.yuyin.live.room.utils.HnRoomPublicChatUtils;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.TtZegoInit;
import com.yuyin.live.room.activity.HnRoomActivity;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.room.activity.HnRoomExitCollectActivity;
import com.yuyin.live.room.activity.HnRoomMessageActivity;
import com.yuyin.live.room.activity.HnRoomMessageOperationActivity;
import com.yuyin.live.room.activity.HnRoomRecommondDailyActivity;
import com.yuyin.live.room.entity.HnRoomImMsgEntity;
import com.yuyin.live.room.entity.HnRoomImPkEntity;
import com.yuyin.live.room.entity.HnRoomPublicChatBean;
import com.yuyin.live.room.entity.HnRoomRecommendDailyBean;
import com.yuyin.live.room.fragment.pk.HnPkNowFragment;
import com.yuyin.live.room.music.HnRoomAddMusicActivity;
import com.yuyin.live.room.music.HnRoomMusicActivity;
import com.yuyin.live.room.music.util.ZegoMusicPlayer;
import com.yuyin.live.room.view.HnMoveLinerLayout;
import com.yuyin.live.room.activity.HnRoomInviteDialogActivity;
import com.yuyin.live.manager.HnSuperRichConfig;
import com.yuyin.live.utils.MyPhoneCallListener;
import com.yuyin.live.widget.HnFullNotifyView;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;

import butterknife.BindView;
import butterknife.OnClick;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;

import static com.hn.library.utils.HnUtils.checkConnectionOk;
import static com.umeng.analytics.MobclickAgent.onKillProcess;
import static com.yuyin.live.ui.transparent.HnTransparentHintActivityKt.startTransparentActivity;
import static com.yuyin.live.ui.transparent.HnTransparentHintSimpleActivityKt.startTransparentSimpleActivity;


/**
 * 类描述：项目主界面
 * 修改备注：
 */
@Route(path = "/app/HnMainActivity")
public class HnMainActivity extends BaseActivity implements BaseRequestStateListener {
    public static final String EXTRA_OPEN_HOME = "extra_open_home";

    @BindView(R.id.mTabHome)
    HnHomeTabLayout mTabHome;
    @BindView(R.id.mTabParty)
    HnHomeTabLayout mTabParty;
    @BindView(R.id.mTabMsg)
    HnHomeTabLayout mTabMsg;
    @BindView(R.id.mTabMine)
    HnHomeTabLayout mTabMine;
    @BindView(R.id.mTabLive)
    HnHomeTabLayout mTabLive;

    @BindView(R.id.mLlTab)
    LinearLayout mLlTab;
    @BindView(R.id.mViewPager)
    HnNoScrollViewPager mViewPager;


    @BindView(R.id.mTvRedPacketName)
    TextView mTvRedPacketName;
    @BindView(R.id.mTvRedPacketTitle)
    TextView mTvRedPacketTitle;
    @BindView(R.id.mIvRedPacketImg)
    FrescoImageView mIvRedPacketImg;
    @BindView(R.id.mRlRedPacketHint)
    RelativeLayout mRlRedPacketHint;

    private List<HnViewPagerBaseFragment> mFragments = new ArrayList<>();
    //退出app间隔时长
    private long mLastTimes = 0;


    private NetBroadcastReceiver netWorkChangReceiver;
    private boolean mUploadAppDialogFirstShow = false, mServiceResumeFirst = true;

    private List<String> mRedPacketRoomIdData = new ArrayList<>();
    private Random mRandom;
    private String mRedPacketId = "-1";
    private boolean mShowGuideDialog = false;
    private HnMusicBiz mMusicBiz;
    private HnLiveBiz mLiveBiz;
    private HnHomeBiz mHomeBiz;

    private Disposable mChatObservable;//全局心跳

    private boolean isShowGuide = false;//是否有引导页显示

    @BindView(R.id.mLlMoveView)
    HnMoveLinerLayout mLlMoveView;
    @BindView(R.id.tvTimeCount)
    TextView tvTimeCount;
    @BindView(R.id.tvCallingText)
    TextView tvCallingText;
    @BindView(R.id.mIvMainBg)
    ImageView mIvMainBg;

    private FetchTimestampTask fetchTimestampTask;


    public boolean isShowGuide() {
        return isShowGuide;
    }

    public void setShowGuide(boolean showGuide) {
        isShowGuide = showGuide;
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_main;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        if (!EventBus.getDefault().isRegistered(this))
            EventBus.getDefault().register(this);
//        HnSuperRichConfig.getInstance().getSuperRichConfig();
        try {
            HttpResponseCache.install(new File(HnUiUtils.getContext().getExternalFilesDir(null), "svgaCache"), 1024L * 1024 * 5120);
        } catch (Exception e) {
            e.printStackTrace();
        }

        TtZegoInit.getInstance().destroyZGEngine();
        setImmersionStatue();
        HnStatusBarCompat.changeToLightStatusBar(this);
        setShowTitleBar(false);
        setSwipeBackEnable(false);
        mMusicBiz = new HnMusicBiz(this);
        mMusicBiz.setListener(this);
        mHomeBiz = new HnHomeBiz(this);
        mHomeBiz.setListener(this);
        //启动服务  进行im链接
        HnImListenerService.startService(this);
        mFragments.clear();

        mFragments.add(HnMainFirstFragment.newInstance(false));
//        mFragments.add(HnMainFirstFragment.newInstance(false));
        mFragments.add(new HnMainDiscoverFragment());
        mFragments.add(new HnMainMessageFragment());
        mFragments.add(new HnMainMineFragment());

        mViewPager.setAdapter(new FragmentPagerAdapter(getSupportFragmentManager()) {
            @Override
            public Fragment getItem(int i) {
                return mFragments.get(i);
            }

            @Override
            public int getCount() {
                return mFragments.size();
            }
        });
        mViewPager.setOffscreenPageLimit(mFragments.size());


        mTabHome.setTabName(R.string.main_square);
        mTabLive.setTabName(R.string.main_live);
        mTabParty.setTabName(R.string.main_community);
        mTabMsg.setTabName(R.string.main_msg);
        mTabMine.setTabName(R.string.main_mine);
        mTabHome.performClick();

        mTabHome.changeIcon(HnAppConfigUtil.isActivityTab());
        mTabLive.changeIcon(HnAppConfigUtil.isActivityTab());
        mTabParty.changeIcon(HnAppConfigUtil.isActivityTab());
        mTabMsg.changeIcon(HnAppConfigUtil.isActivityTab());
        mTabMine.changeIcon(HnAppConfigUtil.isActivityTab());
        updateMenu(mTabHome);
        handleOpenHomeIntent(getIntent());


        if (mLlMoveView != null) {
            mLlMoveView.setOnFloatClickListener(new HnMoveLinerLayout.OnClickListener() {
                @Override
                public void onClick() {
                    openActivity(HnHomeNowCallEarActivity.class);
                }
            });
        }
        mViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {


            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
                setMainBg(position);
//                if (position == 0 || position == 1) {
                if (position == 0) {
                    RedEnvelopeFloatingView.getInstance().refreshRedEnvelopeList();
                } else {
                    RedEnvelopeFloatingView.getInstance().hiddenView();
                }
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }


        });

        showRedEnvelopeFloatView();
    }

    private void setMainBg(int position) {
        if (position == 0 || position == mFragments.size() - 1) {
            setContentLayoutColor(R.color.main_color);
        } else {
            setContentLayoutColor(R.color.white);
        }
//        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) mIvMainBg.getLayoutParams();

        if (position == mFragments.size() - 1) {
            mIvMainBg.setImageResource(R.drawable.icon_discover_bg);
//            layoutParams.width = RelativeLayout.LayoutParams.MATCH_PARENT;
//            layoutParams.height = HnDimenUtil.dp2px(this, 450);
        } else if(position ==0){
            mIvMainBg.setImageResource(R.drawable.icon_main_bg);
//            layoutParams.width = RelativeLayout.LayoutParams.MATCH_PARENT;
//            layoutParams.height = HnDimenUtil.dp2px(this, 450);
        }else if(position ==1){
            mIvMainBg.setImageResource(R.drawable.icon_discover1_bg);
//            layoutParams.width = RelativeLayout.LayoutParams.MATCH_PARENT;
//            layoutParams.height = HnDimenUtil.dp2px(this, 450);
        }else {
            mIvMainBg.setImageResource(R.drawable.icon_discover_bg);
//            layoutParams.width = RelativeLayout.LayoutParams.MATCH_PARENT;
//            layoutParams.height = HnDimenUtil.dp2px(this, 450);
        }
//        mIvMainBg.setLayoutParams(layoutParams);
    }

    public void initEarCallListener() {
        EarCallUtil.INSTANCE.setEarCallListener(new OnEarCallListener() {
            @Override
            public void onCallingCountDown(long total, long current) {//正在召唤中倒计时
                if (tvTimeCount != null) {
                    tvTimeCount.setText(DateUtils.secondToTimeCount(total - current));
                }
            }

            @Override
            public void onCallingComplete(int num) {//正在召唤中倒计时结束 如果无人抢单，订单自动取消，小窗状态结束
                HnLogUtils.e("", "一键召唤达人：onCallingComplete：" + num);
                if (num <= 0) {
//                    Bundle bundle = new Bundle();
//                    bundle.putString("type","onCallingEnd");
//                    openActivity(HnHomeNowCallEarActivity.class,bundle);
                    if (EarCallUtil.INSTANCE.getListener() != null) {
                        EarCallUtil.INSTANCE.getListener().onCallFinish();
                        EarCallUtil.INSTANCE.releaseEarCall();
                    }
                    HnAppManager.getInstance().finishActivity(HnHomeNowCallEarActivity.class);
                } else {
                    startEarCallMoveView("召唤结束\n请选择达人");
                }
            }

            @Override
            public void onCalledCountDown(long total, long current) {//选人倒计时
                if (tvTimeCount != null) {
                    tvTimeCount.setText(DateUtils.secondToTimeCount(total - current));
                }
            }

            @Override
            public void onCalledComplete() {//选人倒计时结束
                HnLogUtils.e("", "一键召唤达人：onCalledComplete");
                if (HnPrefUtils.getBoolean(HnConstants.Setting.APP_In_Background, false)) {
                    HnLogUtils.e("", "一键召唤达人：在后台");
                    HnToastUtils.showBottomToast("超时未选择~");
                    if (EarCallUtil.INSTANCE.getListener() != null) {
                        EarCallUtil.INSTANCE.getListener().onCallFinish();
                    }
                    EarCallUtil.INSTANCE.releaseEarCall();
                    HnAppManager.getInstance().finishActivity(HnHomeNowCallEarActivity.class);
                } else {
                    HnLogUtils.e("", "一键召唤达人：不在后台");
                    Bundle bundle = new Bundle();
                    bundle.putString("type", "onCalledComplete");
                    openActivity(HnHomeNowCallEarActivity.class, bundle);
                }
            }


            @Override
            public void onCallingHaveOrder(int size) {//派单中有人抢单
                if (size <= 0) {
                    startEarCallMoveView("正在召唤\n达人");
                } else {
                    startEarCallMoveView("召唤到\n" + size + "个达人");
                }
            }

            @Override
            public void onCallFinish() {//派单倒计时结束（有人抢单）
                if (mLlMoveView == null || tvCallingText == null || tvTimeCount == null) return;
                HnLogUtils.e("", "一键召唤达人：onCallFinish：小窗消失");
                mLlMoveView.setVisibility(View.GONE);
                tvCallingText.setText("");
                tvTimeCount.setText("");
            }
        });
    }

    public void startEarCallMoveView(String status_str) {
        if (mLlMoveView == null || tvCallingText == null) return;
        if (mLlMoveView.getVisibility() != View.VISIBLE) {
            mLlMoveView.setVisibility(View.VISIBLE);
        }
        tvCallingText.setText(status_str);
    }

    public int getCurrentVpPos() {
        if (mViewPager != null && mViewPager.getCurrentItem() < mFragments.size()) {
            return mViewPager.getCurrentItem();
        }
        return -1;
    }


    @Override
    public void getInitData() {
        initRtcEngine();
        TtZegoInit.getInstance().createVoiceAPI();
        SVGAParser.Companion.shareParser().init(this);
        if (Hawk.contains(HnConstants.Setting.ROOM_SHOW_NOTICE_ROOM_ID)) {
            Hawk.delete(HnConstants.Setting.ROOM_SHOW_NOTICE_ROOM_ID);
        }


        firstLoginGuideAndSign();

        getHaveRedPacket();
        initReceiver();

        startHeartBeat();
        mMusicBiz.checkInMusicRoom();
        mHomeBiz.getUserRegressionRewards();

//        HnLocationBiz.getInsrance().startLocation(this);
    }

    private boolean checkDailyRecommendRoom() {
        if (!TextUtils.isEmpty(HnPrefUtils.getString(HnConstants.Setting.ROOM_RECOMMEND_DAILY_DIALOG, ""))
                && HnDateUtils.dateFormat(System.currentTimeMillis() / 1000 + "").equals(HnPrefUtils.getString(HnConstants.Setting.ROOM_RECOMMEND_DAILY_DIALOG, ""))) {
            return false;
        }

        return true;
    }

    private void showGuideDialog() {
        mShowGuideDialog = false;
        if (isFinishing() || mViewPager == null) return;
        showSignAndTeenagersDialog();

    }

    /**
     * 启动页、推送
     */
    private void advertisingClick() {
        if (!TextUtils.isEmpty(HnPrefUtils.getString(HnConstants.Setting.NOTIFY_PUSH_CONTENT, ""))) {
            String pushContent = HnPrefUtils.getString(HnConstants.Setting.NOTIFY_PUSH_CONTENT, "");
            showPushNotifyData(pushContent);
            HnPrefUtils.setString(HnConstants.Setting.NOTIFY_PUSH_CONTENT, "");
        } else if (Hawk.contains(HnConstants.Setting.ADVERTISING_CLICK_INFO) && Hawk.get(HnConstants.Setting.ADVERTISING_CLICK_INFO) != null) {
            HnAdvertisingModel.DBean bean = Hawk.get(HnConstants.Setting.ADVERTISING_CLICK_INFO);
            if (!TextUtils.isEmpty(bean.getStart_ad_id()) && !TextUtils.isEmpty(bean.getStart_ad_target_info())) {
                if (HnAdvertisingModel.ClickBanner.equals(bean.getStart_ad_target_category())) {
                    HnWebActivity.luncher(this, bean.getStart_ad_name(),
                            bean.getStart_ad_target_info(),
                            HnWebActivity.StartAd,
                            bean.getStart_ad_id(),
                            bean.getShare_flg());
                } else if (HnAdvertisingModel.ClickRoom.equals(bean.getStart_ad_target_category())) {
                    HnRoomEnterActivity.luncher(this, bean.getStart_ad_target_info(), false, "0", null);
                }
            }
        }
    }

    /**
     * 推送通知
     *
     * @param pushContent
     */
    private void showPushNotifyData(String pushContent) {

    }

    /**
     * 注册推荐进房
     */
    private void firstLoginGuideAndSign() {
        if (HnUserControl.getInstance().getUserInfo() != null && "Y".equals(HnUserControl.getInstance().getUserInfo().getRegister_flg())) {
            HnUserControl.getInstance().getLoginTarget(new HnUserControl.OnUserFollowListener() {
                @Override
                public void onSuccess(String uid, String state, Object obj) {
                    if (isFinishing()) return;
                    HnLoginTargetModel.DBean bean = (HnLoginTargetModel.DBean) obj;
                    if (bean != null && !TextUtils.isEmpty(bean.getTarget_type()) && "room".equals(bean.getTarget_type())) {
                        if (bean.getTarget_info() != null) {
                            if (!TextUtils.isEmpty(bean.getTarget_info().getRoom_id())) {
                                HnRoomEnterActivity.luncher(HnMainActivity.this, bean.getTarget_info().getRoom_id(), false, "", "", true);
                                return;
                            } else {
                                if (bean.getTarget_info().getRoom_list() != null && bean.getTarget_info().getRoom_list().size() > 0) {
                                    HnRoomEnterActivity.luncher(HnMainActivity.this, bean.getTarget_info().getRoom_list().get(0).getRoom_id(), false, "", "", true);
                                    return;
                                }
                            }
                        }

                    }
                    advertisingClick();
                    showSignAndTeenagersDialog();
                }

                @Override
                public void onError(int errCode, String msg) {
                    if (isFinishing()) return;
                    advertisingClick();
                    showSignAndTeenagersDialog();
                }
            });
        } else {
            advertisingClick();
            showSignAndTeenagersDialog();
        }

    }


    private void initReceiver() {
        //注册监听广播
        netWorkChangReceiver = new NetBroadcastReceiver();
        IntentFilter filter = new IntentFilter();
        filter.addAction(WifiManager.WIFI_STATE_CHANGED_ACTION);
        filter.addAction(WifiManager.NETWORK_STATE_CHANGED_ACTION);
        filter.addAction(ConnectivityManager.CONNECTIVITY_ACTION);
        filter.addAction(Intent.ACTION_SCREEN_ON); // 屏幕亮屏广播
        filter.addAction(Intent.ACTION_SCREEN_OFF); // 屏幕灭屏广播
        filter.addAction(Intent.ACTION_USER_PRESENT);  // 屏幕解锁广播
        filter.addAction(Intent.ACTION_USER_PRESENT);  // 屏幕解锁广播
        registerReceiver(netWorkChangReceiver, filter);


    }

    public void clickKnown(View view) {
        if (mFragments.size() > 0 && mFragments.get(0) instanceof HnMainFirstFragment) {
            ((HnMainFirstFragment) mFragments.get(0)).removeGuide();
            showSignAndTeenagersDialog();
        }
    }

    /**
     * 签到 青少年 引导页
     */
    private void showSignAndTeenagersDialog() {
        if (checkDailyRecommendRoom()) {
            mRoomBiz.getDailyRoomRecommend();
        } else if (HnUserControl.getInstance().getUserInfo() == null || "N".equals(HnUserControl.getInstance().getUserInfo().getUser_teenagers_flg())) {
            if (!DataTimeUtils.IsToday(HnPrefUtils.getLong(HnConstants.Setting.ADOLESCENT_MODEL_NOTOPEN, 0))) {
                HnPrefUtils.setLong(HnConstants.Setting.ADOLESCENT_MODEL_NOTOPEN, (System.currentTimeMillis() / 1000));
                HnTeenagersNotOpenDialog.getInstance().setOnDismissListener(new HnTeenagersNotOpenDialog.OnDismissListener() {
                    @Override
                    public void onDismiss() {
//                        HnSignDialog.getSignDetail(HnMainActivity.this);
                    }
                }).show(getSupportFragmentManager(), "teenagersModel");
            } else {
//                HnSignDialog.getSignDetail(this);
            }
        } else {
//            HnSignDialog.getSignDetail(this);
        }

    }



    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        handleOpenHomeIntent(intent);
    }

    private void handleOpenHomeIntent(Intent intent) {
        if (intent == null || !intent.getBooleanExtra(EXTRA_OPEN_HOME, false)) return;
        mViewPager.setCurrentItem(0);
        updateMenu(mTabHome);
        intent.removeExtra(EXTRA_OPEN_HOME);
    }

    @Override
    protected void onStart() {
        super.onStart();
    }


    @Override
    protected void onResume() {
        super.onResume();
        if (!mServiceResumeFirst) {
            isServiceWork();
        }
        setMainBg(mViewPager.getCurrentItem());
        mServiceResumeFirst = false;
        getUserInfo();
        checkAppCofig();
        if (HnAppConfigUtil.getTencentConfig() == null) {
            HnAppConfigUtil.getUploadConfig();
        }
        if (mShowGuideDialog) {
            showGuideDialog();
        }
        HnPrefUtils.setString(HnConstants.NOW_PRIVITE_CHAT_ID, "");
//        if (mViewPager.getCurrentItem() == 0 || mViewPager.getCurrentItem() == 1) {
        if (mViewPager.getCurrentItem() == 0) {
            RedEnvelopeFloatingView.getInstance().refreshRedEnvelopeList();
        }

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Jzvd.releaseAllVideos();
        if (Hawk.contains(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN)
                && Hawk.get(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN) != null
                && Hawk.get(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN) instanceof HnRoomFloatBean) {
            closeFloat(((HnRoomFloatBean) Hawk.get(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN)).getRoomId());
        }
        closeHeartBeatObservable();
        unregisterReceiver(netWorkChangReceiver);
        EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.Stop_Service, null));
        EventBus.getDefault().unregister(this);
    }

    /**
     * 判断配置是否为null
     */
    private void checkAppCofig() {
        if (HnAppConfigUtil.getmConfihBean() == null) {
            HnAppConfigUtil.getConfig();
            HnAppConfigUtil.setOnConfigListener(new HnAppConfigUtil.OnConfigListener() {
                @Override
                public void onSuccess() {
                    HnAppConfigUtil.removeOnConfigListener();
                    if (HnAppConfigUtil.getmConfihBean() != null && HnAppConfigUtil.getmConfihBean().getVersion() != null) {
                        setVersion(HnAppConfigUtil.getmConfihBean());
                    }
                }

                @Override
                public void onError(int errCode, String msg) {
                    HnAppConfigUtil.removeOnConfigListener();
                }
            });
        } else if (HnAppConfigUtil.getmConfihBean() != null && HnAppConfigUtil.getmConfihBean().getVersion() != null) {
            setVersion(HnAppConfigUtil.getmConfihBean());
        }

    }

    /**
     * 获取个人信息
     */
    private void getUserInfo() {
        HnSuperRichConfig.getInstance().getSuperRichConfig();
        HnUserControl.getInstance().getProfile(new HnUserControl.OnUserInfoListener() {
            @Override
            public void onSuccess(String uid, HnLoginModel model, String response) {
                if (isFinishing()) return;
                try {
                    if (mFragments.get(mFragments.size() - 2) instanceof HnMainMessageFragment) {
                        ((HnMainMessageFragment) mFragments.get(mFragments.size() - 2)).initHeadMsgNum();
                    }
                    if (mFragments.get(mFragments.size() - 1) instanceof HnMainMineFragment
                            && mViewPager.getCurrentItem() == (mFragments.size() - 1)) {
                        ((HnMainMineFragment) mFragments.get(mFragments.size() - 1)).updateUi();
                    }
                } catch (Exception e) {
                }
            }

            @Override
            public void onError(int errCode, String msg) {
            }
        });
    }

    /**
     * 新消息到来通知
     */
    private synchronized void notifyNewMsg(MessageInfo event) {
        if (isFinishing()) return;
        IMMessageImpl result = event.getImMessage();


        if (result == null
                || result.getFromUser() == null
                || MessageType.NOTICE.equals(result.getMsgType())
                || MessageType.ROOMINVITE.equals(result.getMsgType())
                || MessageType.TEAMINVITE.equals(result.getMsgType()))
            return;
        Intent intent = new Intent(this, NotificationMessageClickReceiver.class);//自定义广播接受者，静态注册
        intent.setAction(HnConstants.Setting.CHAT_MESSAGE_ACTION);//自定义的动作，随便什么都可以
        intent.putExtra("type", HnConstants.EventBus.Send_Pri_Msg);
        if (MessageType.ORDER.equals(result.getMsgType())) {
            if (HnUserControl.getInstance().isMe(result.getFromUser().getUser_id())) {
                if (result.getToUser().getUser_id().equals(HnPrefUtils.getString(HnConstants.NOW_PRIVITE_CHAT_ID, "")))
                    return;
                intent.putExtra(HnConstants.Setting.CHAT_MESSAGE_BEAN, new HnChatFriendMsgBean(result.getToUser().getUser_id(),
                        result.getToUser().getUser_avatar(), result.getToUser().getUser_nickname()));//传递的数据
            } else {
                if (result.getFromUser().getUser_id().equals(HnPrefUtils.getString(HnConstants.NOW_PRIVITE_CHAT_ID, "")))
                    return;
                intent.putExtra(HnConstants.Setting.CHAT_MESSAGE_BEAN, new HnChatFriendMsgBean(result.getFromUser().getUser_id(),
                        result.getFromUser().getUser_avatar(), result.getFromUser().getUser_nickname()));//传递的数据
            }
        } else {
            if (HnUserControl.getInstance().isMe(result.getFromUser().getUser_id())
                    || result.getFromUser().getUser_id().equals(HnPrefUtils.getString(HnConstants.NOW_PRIVITE_CHAT_ID, "")))
                return;
            intent.putExtra(HnConstants.Setting.CHAT_MESSAGE_BEAN, new HnChatFriendMsgBean(result.getFromUser().getUser_id(),
                    result.getFromUser().getUser_avatar(), result.getFromUser().getUser_nickname()));//传递的数据
        }


        PendingIntent pIntent = PendingIntent.getBroadcast(this, (int) SystemClock.uptimeMillis(), intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        int smallIcon = R.drawable.logo;
        String ticker = "您有一条新消息";
        String title = result.getFromUser().getUser_nickname();
        String content;
        if (MessageType.ORDER.equals(result.getMsgType())) {
            if (HnUserControl.getInstance().isMe(result.getFromUser().getUser_id())) {
                content = result.getContent();
            } else {
                content = result.getTechnician_content();
            }
        } else {
            content = result.getContent();
        }
        if (MessageType.IMAGE.equals(result.getMsgType())) {
            content = "收到一张图片";
        } else if (MessageType.VIDEO.equals(result.getMsgType())) {
            content = "收到一个视频";
        } else if (MessageType.AUDIO.equals(result.getMsgType())) {
            content = "收到一条语音";
        } else if (MessageType.GIFT.equals(result.getMsgType())) {
            content = "收到一个礼物";
        }
        //实例化工具类，并且调用接口
        HnNotifyUtil notify = new HnNotifyUtil(this, HnConstants.Setting.MSG_NOTIFY_ID/*Integer.parseInt(result.getFromUser().getUser_id())*/);
        notify.notify_normail_moreline(pIntent, smallIcon, ticker, title, content, true, true, false);
    }

    /**
     * 设置未读数
     */
    private void setUnreadNum() {
        if (mTabMsg != null && mViewPager != null && mViewPager.getCurrentItem() != 2) {
            mTabMsg.showHaveMsg(true);
        }
    }

    private void updateInteractionUnreadCache(EventBusBean event) {
        if (event == null
                || HnUserControl.getInstance().getUserInfo() == null
                || HnUserControl.getInstance().getUserInfo().getUnread() == null) {
            return;
        }
        HnLoginModel.DBean.UnreadBean unread = HnUserControl.getInstance().getUserInfo().getUnread();
        String content = getImMessageContent(event);
        long time = getImMessageTime(event);
        unread.setDynamic_message_unread(unread.getDynamic_message_unread() + 1);
        unread.setDynamic_message_last_time(time);
        if (!TextUtils.isEmpty(content)) {
            unread.setDynamic_message_last_content(content);
        }
        if (HnConstants.EventBus.Msg_Community_Msg.equals(event.getType())) {
            unread.setPosts_unread(unread.getPosts_unread() + 1);
        } else if (HnConstants.EventBus.Msg_Notification_Msg.equals(event.getType())) {
            unread.setFollow_unread(unread.getFollow_unread() + 1);
        }
    }

    private String getImMessageContent(EventBusBean event) {
        if (event == null || event.getObj() == null) return "";
        Object obj = event.getObj();
        if (obj instanceof HnImMessageBean) {
            return getImMessageContent((HnImMessageBean) obj);
        }
        try {
            JSONObject jsonObject = new JSONObject(obj.toString());
            JSONObject data = jsonObject.optJSONObject("data");
            if (data != null) {
                String content = data.optString("content");
                if (TextUtils.isEmpty(content)) {
                    content = data.optString("scalar");
                }
                if (!TextUtils.isEmpty(content) && !"null".equals(content)) {
                    return content;
                }
            }
            String msg = jsonObject.optString("msg");
            return "null".equals(msg) ? "" : msg;
        } catch (Exception e) {
            return "";
        }
    }

    private String getImMessageContent(HnImMessageBean bean) {
        if (bean == null) return "";
        String content = "";
        if (bean.getData() != null) {
            content = bean.getData().getContent();
            if (TextUtils.isEmpty(content)) {
                content = bean.getData().getScalar();
            }
        }
        if (TextUtils.isEmpty(content)) {
            content = bean.getMsg();
        }
        return content;
    }

    private long getImMessageTime(EventBusBean event) {
        if (event == null || event.getObj() == null) return System.currentTimeMillis() / 1000;
        if (event.getObj() instanceof HnImMessageBean) {
            long time = ((HnImMessageBean) event.getObj()).getTime();
            return time > 0 ? time : System.currentTimeMillis() / 1000;
        }
        try {
            JSONObject jsonObject = new JSONObject(event.getObj().toString());
            long time = jsonObject.optLong("time", 0);
            return time > 0 ? time : System.currentTimeMillis() / 1000;
        } catch (Exception e) {
            return System.currentTimeMillis() / 1000;
        }
    }

    /**
     * 判断版本更新
     */
    private void setVersion(HnConfigModel.DBean mDBean) {
        if (isFinishing()) return;
        if (mDBean != null && mDBean.getVersion() != null) {
            try {
                if (mDBean.getVersion().getApp_version_code() > 0) {
                    if (BuildConfig.VERSION_CODE < mDBean.getVersion().getApp_version_code()) {
                        if (isFinishing()) return;
                        if (mUploadAppDialogFirstShow) return;
                        mUploadAppDialogFirstShow = true;
                        HnUploadAppDialog.newInstance(mDBean.getVersion().getApp_version_download_url(),
                                mDBean.getVersion().getApp_version_name(),
                                mDBean.getVersion().getApp_version_is_force(),
                                mDBean.getVersion().getApp_version_content()).show(getFragmentManager(), "HnUploadAppDialog");
                    }
                }
            } catch (Exception e) {
            }
        }
    }


    @Override
    public void onBackPressed() {
        if (System.currentTimeMillis() - mLastTimes > 1000) {
            mLastTimes = System.currentTimeMillis();
            HnToastUtils.showToastShort("再按一次退出");
        } else {
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.Stop_Service, null));
            onKillProcess(this);
            finish();
            HnAppManager.getInstance().exit();
        }
    }


    /**
     * 判断某个服务是否正在运行的方法
     * <p>
     * 是包名+服务的类名（例如：net.loonggg.testbackstage.TestService）
     * <p>
     * true代表正在运行，false代表服务没有正在运行
     */
    @SuppressLint("CheckResult")
    public synchronized void isServiceWork() {
        try {
            if (isFinishing()) return;
            Observable.just("1")
                    .map(data -> {
                        boolean isWork = false;
                        ActivityManager myAM = (ActivityManager) getSystemService(Context.ACTIVITY_SERVICE);
                        List<ActivityManager.RunningServiceInfo> myList = myAM.getRunningServices(250);
                        if (myList == null || myList.size() <= 0) {
                            return false;
                        }
                        for (int i = 0; i < myList.size(); i++) {
                            if ("com.hn.library.service.HnImListenerService".equals(myList.get(i).service.getClassName())) {
                                isWork = true;
                                break;
                            }
                        }

                        return isWork;
                    })
                    .observeOn(AndroidSchedulers.mainThread())
                    .subscribeOn(Schedulers.io())
                    .subscribe(isWork -> {
                        if (isFinishing()) return;
                        try {
                            if (HnUserControl.getInstance().isImNotLogin()) {
                                HnImListenerService.startService(HnMainActivity.this);
                            } else if (!isFinishing() && !isWork) {
                                HnImListenerService.startService(HnMainActivity.this);
                            } else {
                                EventBus.getDefault().post(new EventBusBean(1, HnConstants.EventBus.ScreenON_And_UserPresent, null));
                            }
                        } catch (Exception e) {

                        }
                    });
        } catch (Exception e) {
        }
    }


    //######################################################         Tab点击切换                #############################################################################

    @OnClick({R.id.mTabHome, R.id.mTabLive, R.id.mTabParty, R.id.mTabMsg, R.id.mTabMine, R.id.mIvRedPacketRoomIn,
            R.id.mIvRedPacketClose, R.id.mRlRedpacketClick})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.mIvRedPacketClose:
                mRlRedPacketHint.setVisibility(View.GONE);
                break;
            case R.id.mRlRedpacketClick:
            case R.id.mIvRedPacketRoomIn:
                if (mRandom == null) mRandom = new Random();
                if (mRedPacketRoomIdData.size() < 1) {
                    HnToastUtils.showToastShort(getString(R.string.fast_to_go_room));
                    return;
                }
                HnRoomEnterActivity.luncher(this, mRedPacketRoomIdData.get(mRandom.nextInt(mRedPacketRoomIdData.size())), false, "0", null);
                break;
            case R.id.mTabHome: //首页
                if (0 == mViewPager.getCurrentItem()) return;
                mViewPager.setCurrentItem(0);
                updateMenu(mTabHome);
                break;
            case R.id.mTabLive: //小视频
                if (1 == mViewPager.getCurrentItem()) return;
                mViewPager.setCurrentItem(1);
                updateMenu(mTabLive);
                break;
            case R.id.mTabParty: //小视频
                if (1 == mViewPager.getCurrentItem()) return;
                mViewPager.setCurrentItem(1);
                updateMenu(mTabParty);
                break;

            case R.id.mTabMsg: //消息
                mTabMsg.showHaveMsg(false);
                if (2 == mViewPager.getCurrentItem()) return;
                mViewPager.setCurrentItem(2);
                updateMenu(mTabMsg);
                break;
            case R.id.mTabMine: //我的
                getUserInfo();
                if (3 == mViewPager.getCurrentItem()) return;
                mViewPager.setCurrentItem(3);
                updateMenu(mTabMine);

                break;
        }
    }

    public void setTabVisibility(boolean visibility) {
        if (mLlTab == null) return;
        if (visibility) {
            mLlTab.setVisibility(View.VISIBLE);
            ((RelativeLayout.LayoutParams) mViewPager.getLayoutParams()).bottomMargin = HnDimenUtil.dp2px(this, 50);
        } else {
            mLlTab.setVisibility(View.GONE);
            ((RelativeLayout.LayoutParams) mViewPager.getLayoutParams()).bottomMargin = 0;
        }

    }

    /**
     * 更新菜单状态
     */
    public void updateMenu(View button) {
        if (isFinishing()) return;
        if(HnAppConfigUtil.isActivityTab()){
            updateMenu2(button);
            return;
        }
        if (mTabHome != null && button != mTabHome) {
            mTabHome.selectTab(false, R.drawable.icon_tab_home_notselected);
        } else if (mTabHome != null) {
            mTabHome.selectTab(true, R.drawable.icon_tab_home_selected);
        }

        if (mTabLive != null && button != mTabLive) {
            mTabLive.selectTab(false, R.drawable.icon_tab_live_unselect);
        } else if (mTabLive != null) {
            mTabLive.selectTab(true, R.drawable.icon_tab_live_select);
        }

        if (mTabParty != null && button != mTabParty) {
            mTabParty.selectTab(false, R.drawable.icon_tab_video_noselect);
        } else if (mTabParty != null) {
            mTabParty.selectTab(true, R.drawable.icon_tab_video_selected);
        }


        if (mTabMsg != null && button != mTabMsg) {
            mTabMsg.selectTab(false, R.drawable.icon_tab_msg_noselected);
        } else if (mTabMsg != null) {
            mTabMsg.selectTab(true, R.drawable.icon_tab_msg_selected);
        }

        if (mTabMine != null && button != mTabMine) {
            mTabMine.selectTab(false, R.drawable.icon_tab_my_notselected);
        } else if (mTabMine != null) {
            mTabMine.selectTab(true, R.drawable.icon_tab_my_selected);
        }
    }
    public void updateMenu2(View button) {
        if (isFinishing()) return;
        if (mTabHome != null && button != mTabHome) {
            mTabHome.selectTab(false, R.drawable.icon_tab_home_notselected_1);
        } else if (mTabHome != null) {
            mTabHome.selectTab(true, R.drawable.icon_tab_home_selected_1);
        }
        if (mTabLive != null && button != mTabLive) {
            mTabLive.selectTab(false, R.drawable.icon_tab_live_unselect_1);
        } else if (mTabLive != null) {
            mTabLive.selectTab(true, R.drawable.icon_tab_live_select_1);
        }

        if (mTabParty != null && button != mTabParty) {
            mTabParty.selectTab(false, R.drawable.icon_tab_video_noselect_1);
        } else if (mTabParty != null) {
            mTabParty.selectTab(true, R.drawable.icon_tab_video_selected_1);
        }


        if (mTabMsg != null && button != mTabMsg) {
            mTabMsg.selectTab(false, R.drawable.icon_tab_msg_noselected_1);
        } else if (mTabMsg != null) {
            mTabMsg.selectTab(true, R.drawable.icon_tab_msg_selected_1);
        }

        if (mTabMine != null && button != mTabMine) {
            mTabMine.selectTab(false, R.drawable.icon_tab_my_notselected_1);
        } else if (mTabMine != null) {
            mTabMine.selectTab(true, R.drawable.icon_tab_my_selected_1);
        }
    }
    //######################################################         Tab点击切换       end          #############################################################################


    //######################################################                     #############################################################################

    private boolean mFloatClickEnble = true;
    private HnRoomBiz mRoomBiz;

    private void initRtcEngine() {
        Hawk.put(HnConstants.Setting.IS_IN_CALL_VOICE, false);
        FloatingView.clearFloatData();
        FloatingView.get().remove();
        mRoomBiz = new HnRoomBiz(this);
        mRoomBiz.setListener(this);
        //通过getApplication获取的是WindowManagerImpl.CompatModeWrapper

        setFloatListener();
    }


    private void setFloatListener() {
        FloatingView.get().listener(new MagnetViewListener() {
            @Override
            public void onAdd(String roomId) {
                FloatingView.get().startHeartBeat();
            }

            @Override
            public void onRemove() {
                FloatingView.get().closeHeartBeatObservable();
            }

            @Override
            public void onClickCloseFloat(String roomId) {
                closeFloat(roomId);
            }

            @Override
            public void onClickFloat(String roomId) {
                if (!checkConnectionOk(HnBaseApplication.getContext())) {
                    HnToastUtils.showCenterToast("请检查网络");
                    return;
                }
                enterRoom(roomId);
            }

            @Override
            public void onClickOpenMute(boolean open) {
                TtZegoInit.getInstance().openSpeaker(open);
            }

            @Override
            public void onLeavelRoomChanle(String roomId) {
                leaveRoomChanel(roomId);
            }
        });
    }


    private void enterRoom(String roomId) {
        if (!mFloatClickEnble) return;
        if (!Hawk.contains(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN)) return;
        mFloatBean = Hawk.get(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN);
        if (mFloatBean == null || TextUtils.isEmpty(roomId)) return;
        mFloatClickEnble = false;
        HnRoomEnterActivity.luncher(this, roomId, false, "0", "");
        mFloatClickEnble = true;
//            showDoing("", null);
//            OkGo.<TtEnterRoomMessageModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_DETAIL))
//                    .params("room_id", roomId)
//                    .isMultipart(true)
//                    .execute(new JsonCallback<TtEnterRoomMessageModel>() {
//                        @Override
//                        public void onRequestSuccess(TtEnterRoomMessageModel model, String response) {
//                            if (isFinishing()) return;
//                            done();
//                            mFloatClickEnble = true;
//                            if (TtRoomConstans.ROOM_LIVE.equals(model.getD().getRoom_category())) {
//                                //进入直播间
//                                LiveRoomActivity.luncher(HnMainActivity.this, roomId, model.getD(), false);
//                            } else {
//                                startActivity(new Intent(HnMainActivity.this, HnRoomActivity.class)
//                                        .setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP)
//                                        .putExtra("roomId", roomId)
//                                        .putExtra("bean", model.getD())
//                                        .putExtra("join", false));
//                            }
//                        }
//
//                        @Override
//                        public void onRequestFailure(int errCode, String msg) {
//                            if (isFinishing()) return;
//                            done();
//                            mFloatClickEnble = true;
//                            HnToastUtils.showToastShort(msg);
//                            if (mRoomBiz != null) mRoomBiz.leaveRoom(roomId);
//                            HnAppManager.getInstance().finishActivity(HnRoomActivity.class);
//                            HnAppManager.getInstance().finishActivity(LiveRoomActivity.class);
//                            leaveRoomChanel(roomId);
//                        }
//                    });

    }

    private void closeFloat(String roomId) {
        FloatingView.get().remove();
//        HnAppManager.getInstance().finishActivity(HnSongGameActivity.class);
        HnAppManager.getInstance().finishActivity(HnRoomActivity.class);
        HnAppManager.getInstance().finishActivity(HnRoomMessageActivity.class);
        HnAppManager.getInstance().finishActivity(HnRoomMusicActivity.class);
        HnAppManager.getInstance().finishActivity(HnRoomAddMusicActivity.class);
        HnAppManager.getInstance().finishActivity(HnRoomMessageOperationActivity.class);
        HnAppManager.getInstance().finishActivity(LiveRoomActivity.class);

        if (Hawk.contains(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN)) {
            mFloatBean = Hawk.get(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN);
            if (mFloatBean != null) {
                if (mFloatBean.isHostIsLive()) {
                    //弹出结束直播弹窗
                    doLiveEnd(roomId);
                } else {
                    if (mRoomBiz != null) mRoomBiz.leaveRoom(roomId);
                }
            }
        }
        leaveRoomChanel(roomId);
    }

    private void doLiveEnd(String roomId) {
        if (mLiveBiz == null) {
            mLiveBiz = new HnLiveBiz(HnMainActivity.this);
        }
        mLiveBiz.endLive(new BaseRequestStateListener() {
            @Override
            public void requesting() {
            }

            @Override
            public void requestSuccess(String type, String response, Object obj) {
                HnToastUtils.showCenterToast("成功结束直播");
                if (mRoomBiz != null) mRoomBiz.leaveRoom(roomId);
            }

            @Override
            public void requestFail(String type, int code, String msg) {
                HnToastUtils.showCenterToast(msg);
            }
        });
    }

    private void leaveRoomChanel(String roomId) {

        FloatingView.get().closeHeartBeatObservable();
        FloatingView.clearFloatData();
        FloatingView.get().remove();
        if (!TextUtils.isEmpty(roomId))
            TCChatRoomMgr.getInstance().quitGroup(roomId);
        TtZegoInit.getInstance().setUserLeaveChannel(roomId);
        TtZegoInit.getInstance().destroyZGEngine();


    }

    /**
     * 下麦方法
     */
    private void setDownMicSeat() {
        TtZegoInit.getInstance().stopPublishingStream();
        HnPrefUtils.setBoolean(HnConstants.Setting.ROOM_FLOAT_MUSIC_PLAY, false);
        ZegoMusicPlayer.getInstance().stop();
    }


    //######################################################        EventBus             ######################################################################
    private Gson mGson;
    private HnRoomFloatBean mFloatBean;
    /**
     * 判断IM服务是否存在
     */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public synchronized void onEventBusCallBack(EventBusBean event) {
        if (isFinishing() || event == null) return;
        if (mGson == null) mGson = new Gson();
        if (HnConstants.RoomImMsg.Finish_Call.equals(event.getType())) {
            Intent intent = new Intent(HnMainActivity.this, HnCallVoiceActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            return;
        }
        if (mGson == null) mGson = new Gson();
        if (HnConstants.RoomImMsg.LAST_MONTH_SUPER_USER_ONLINE.equals(event.getType())) {
            if (mGson == null) {
                mGson = new Gson();
            }
            HnFullNotifyModel model = mGson.fromJson(event.getObj().toString(), HnFullNotifyModel.class);
            if (model == null || model.getData() == null) {
                return;
            }
            HnFullNotifyView.get().addQueue(model.getData());
            return;
        }
        if (HnConstants.RoomImMsg.APP_NOTIFYCATION.equals(event.getType())) {
            if (mGson == null) {
                mGson = new Gson();
            }
            HnAppNotificationModel model = mGson.fromJson(event.getObj().toString(), HnAppNotificationModel.class);
            if (model == null || model.getData() == null || TextUtils.isEmpty(model.getData().getLog_id())) {
                return;
            }

            HnHomeDialogModel m = new HnHomeDialogModel(HnHomeDialogModel.TYPE_COMMON);
            m.setArg_1(model.getData().getContent());
            m.setArg_2(model.getData().getLog_id());
            CommDialog commDialog = CommDialog.newInstance(this)
                    .setTitleShow(false)
                    .setContent(m.getArg_1())
                    .setClickListen(() -> {
//                        HnAppNotificationReadModel rm = new HnAppNotificationReadModel();
//                        HnAppNotificationReadModel.P p = new HnAppNotificationReadModel.P();
//                        p.setLog_id(m.getArg_2());
//                        rm.setP(p);
//                        WebSocketHandler.getInstance().send(mGson.toJson(rm));
                    })
                    .setRightText(R.string.i_know);
            return;
        }



        if (HnConstants.EventBus.Msg_Notification_Msg.equals(event.getType())
                || HnConstants.EventBus.Msg_Community_Msg.equals(event.getType())) {
            updateInteractionUnreadCache(event);
            setUnreadNum();
            return;
        }
        if (HnServiceErrorUtil.TO_BIND_PHONE == event.getPos()) {
            HnBindPhoneHintActivity.luncher(this, event.getObj().toString());
            return;
        }
        if (HnConstants.Setting.NOTIFY_PUSH_CONTENT.equals(event.getType())) {
            showPushNotifyData(event.getObj().toString());
        } else if (HnConstants.RoomImMsg.Finish_Room.equals(event.getType())) {
            leaveRoomChanel(event.getObj().toString());

        } else if (HnConstants.Setting.TOURIST_FIRST_RECOMMEND_ROOM.equals(event.getType())) {
            mShowGuideDialog = true;
            showSignAndTeenagersDialog();
        } else if (HnConstants.RoomImMsg.Rand_Reward_Start.equals(event.getType())
                || HnConstants.RoomImMsg.Rand_Reward_Show.equals(event.getType())) {
            HnImMessageBean bean = (HnImMessageBean) event.getObj();
            if (!TextUtils.isEmpty(bean.getData().getRand_reward_id())
                    && !"0".equals(bean.getData().getRand_reward_id())) {
                mRedPacketId = bean.getData().getRand_reward_id();
                setRedpacketMessage(bean.getData().getRand_reward_cover(),
                        bean.getData().getRand_reward_name(),
                        bean.getData().getRand_reward_title(),
                        bean.getData().getRoom_ids());
            } else {
                if (mRlRedPacketHint != null) mRlRedPacketHint.setVisibility(View.GONE);
            }
        } else if (HnConstants.RoomImMsg.Rand_Reward_Click.equals(event.getType())) {
            mRedPacketId = "-1";
            if (mRlRedPacketHint != null) mRlRedPacketHint.setVisibility(View.GONE);
        } else if (HnConstants.RoomImMsg.Rand_Reward_End.equals(event.getType())) {
            HnImMessageBean bean = (HnImMessageBean) event.getObj();
            if (TextUtils.isEmpty(bean.getData().getRand_reward_id())
                    || "0".equals(bean.getData().getRand_reward_id())) {
                mRedPacketId = "-1";
                if (mRlRedPacketHint != null) mRlRedPacketHint.setVisibility(View.GONE);
            } else if (mRedPacketId.equals(bean.getData().getRand_reward_id())) {
                mRedPacketId = "-1";
                if (mRlRedPacketHint != null) mRlRedPacketHint.setVisibility(View.GONE);
            }
        } else if (HnConstants.EventBus.Home_Change_Tab.equals(event.getType())) {
            switch (event.getPos()) {
                case 0:
                    if (mTabHome != null) {
                        mTabHome.post(() -> mTabHome.performClick());
                    }
                    break;
                case 1:
                    if (mTabLive != null) {
                        mTabLive.post(() -> mTabLive.performClick());
                    }
                    break;
                case 2:
                    if (mTabParty != null) {
                        mTabParty.post(() -> mTabParty.performClick());
                    }

                    break;
                case 3:
                    if (mTabMsg != null) {
                        mTabMsg.post(() -> mTabMsg.performClick());
                    }
                    break;
                case 4:
                    if (mTabMine != null) {
                        mTabMine.post(() -> mTabMine.performClick());
                    }
                    break;
            }

        } else if (HnConstants.EventBus.Start_Service.equals(event.getType())) {
            isServiceWork();
        } else if (HnConstants.EventBus.LoginFailure.equals(event.getType())) {
            if (event.getObj() == null) {
                HnToastUtils.showCenterToast("登陆状态失效");
            } else {
                HnToastUtils.showCenterToast(event.getObj().toString());
            }

            FloatingView.clearFloatData();
            FloatingView.get().remove();
            HnLoginActivity.luncher(this, true, event.getObj().toString() + "");
            finish();
        } else if (HnConstants.EventBus.Teenagers_Model.equals(event.getType())) {
            if (HnServiceErrorUtil.TEENAGERS_MODEL_ONE == event.getPos()) {
                if (HnAppManager.getInstance().getActivity(HnTeenagersDialogActivity.class) != null) {
                    //防止多次弹出
                    return;
                }
                HnTeenagersDialogActivity.luncher(this, false, event.getObj().toString(), false);
            } else if (HnServiceErrorUtil.TEENAGERS_MODEL_TWO == event.getPos()) {
                if (HnAppManager.getInstance().getActivity(HnTeenagersDialogActivity.class) != null) {
                    //防止多次弹出
                    return;
                }
                HnTeenagersDialogActivity.luncher(this, true, "", false);
            } else if (HnServiceErrorUtil.TEENAGERS_MODEL_THREE == event.getPos()) {
                if (HnAppManager.getInstance().getActivity(HnTeenagersDialogActivity.class) != null) {
                    //防止多次弹出
                    return;
                }
                HnTeenagersDialogActivity.luncher(this, true, "", true);
            }

        } else if (HnConstants.RoomImMsg.Kick_Room.equals(event.getType())
                || HnConstants.RoomImMsg.Leave_Room.equals(event.getType())
                || HnConstants.RoomImMsg.Join_Room.equals(event.getType())
                || HnConstants.RoomImMsg.Update_Room.equals(event.getType())
                || HnConstants.RoomImMsg.User_Not_InThisRoom.equals(event.getType())
                || HnConstants.RoomImMsg.Leave_Room_Seat.equals(event.getType())
                || HnConstants.RoomImMsg.Add_Room_Seat.equals(event.getType())
                || HnConstants.RoomImMsg.Room_Seat_Voice_Flg.equals(event.getType())
                || HnConstants.RoomImMsg.Room_Public_Msg.equals(event.getType())
                || HnConstants.RoomImMsg.Send_Room_Chat_Expression.equals(event.getType())
                || HnConstants.RoomImMsg.Red_Envelope_Coming.equals(event.getType())
                || HnConstants.RoomImMsg.Red_Envelope_Change.equals(event.getType())
                || HnConstants.RoomImMsg.Batch_Leave_Room_Seat.equals(event.getType())
                || HnConstants.RoomImMsg.Room_PK_Step.equals(event.getType())
                || HnConstants.RoomImMsg.Room_PK_Invite.equals(event.getType())
                || HnConstants.RoomImMsg.Room_PK_Change_Voice.equals(event.getType())
        ) {
            if (Hawk.contains(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN)) {
                HnRoomImMsgEntity entity = mGson.fromJson(event.getObj().toString(), HnRoomImMsgEntity.class);
                mFloatBean = Hawk.get(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN);
                if (HnConstants.RoomImMsg.Room_PK_Step.equals(event.getType())) {
                    /**
                     * PK
                     */
                    if (!mFloatBean.getRoomId().equals(entity.getData().getRoom_id()))
                        return;
                    HnRoomImPkEntity roomImPkEntity = mGson.fromJson(event.getObj().toString(), HnRoomImPkEntity.class);
                    if (roomImPkEntity == null) return;
                    if (HnPkNowFragment.PK_STEP_Finish == roomImPkEntity.getData().getRoom_pk_step()) {
                        TtZegoInit.getInstance().setLogoutMultiRoom(roomImPkEntity.getData().getPk_room_id());
                    } else if (HnPkNowFragment.PK_STEP_Ready == roomImPkEntity.getData().getRoom_pk_step()) {
                        if (!"N".equals(roomImPkEntity.getData().getPk_voice_flg())) {
                            TtZegoInit.getInstance().setLoginMultiRoom(roomImPkEntity.getData().getPk_room_id());
                        }
                    }
                    roomImPkEntity = null;
                } else if (HnConstants.RoomImMsg.Room_PK_Invite.equals(event.getType())) {
                    /**
                     * PK邀请
                     */
                    if (!mFloatBean.getRoomId().equals(entity.getData().getRoom_id()))
                        return;
                    HnRoomPublicChatUtils.getInstance().addPublicData(new HnRoomPublicChatBean(HnRoomPublicChatBean.MSG_ROOM_PK_INVITE,
                            entity.getData().getPk_room_name()));

                } else if (HnConstants.RoomImMsg.Join_Room.equals(event.getType())) {
                    HnRoomPublicChatUtils.getInstance().addPublicData(
                            new HnRoomPublicChatBean.Builder()
                                    .setItemType(HnRoomPublicChatBean.MSG_ENTER_ROOM)
                                    .setContent(entity.getData().getFuser().getUser_nicknameLength())
                                    .setUserSex(entity.getData().getFuser().getUser_gender())
                                    .setUserId(entity.getData().getFuser().getUser_id())
                                    .setUserRichLv(entity.getData().getFuser().getUser_rich_level())
                                    .setUserCharmLv(entity.getData().getFuser().getUser_charm_level())
                                    .setUserShowNew(entity.getData().getFuser().getUserShowNew())
                                    .setUserNobilitySource(entity.getData().getFuser().getUser_nobility_source())
                                    .setEnter_room_day_number(entity.getData().getEnter_room_day_number())
                                    .setUser_agent_category(entity.getData().getFuser().getUser_agent_category())
                                    .build()
                    );
                } else if (HnConstants.RoomImMsg.Room_PK_Change_Voice.equals(entity.getType())) {
                    /**
                     * PK中被主持关闭开启声音
                     */
                    if (!mFloatBean.getRoomId().equals(entity.getData().getRoom_id()))
                        return;
                    HnRoomImPkEntity roomImPkEntity = mGson.fromJson(event.getObj().toString(), HnRoomImPkEntity.class);
                    if (roomImPkEntity == null) return;
                    if (!"N".equals(roomImPkEntity.getData().getPk_voice_flg())) {
                        TtZegoInit.getInstance().setLoginMultiRoom(roomImPkEntity.getData().getPk_room_id());
                    } else {
                        TtZegoInit.getInstance().setLogoutMultiRoom(roomImPkEntity.getData().getPk_room_id());
                    }
                    roomImPkEntity = null;
                } else if (HnConstants.RoomImMsg.Red_Envelope_Coming.equals(event.getType())) {
                    if (LyRedpacketContents.Redpacket_Type_All.equals(entity.getData().getGet_type())) {
                        if (entity.getData().getRoom_id().equals(mFloatBean.getRoomId())) {
                            if (entity.getData().getFuser() == null || TextUtils.isEmpty(entity.getData().getFuser().getUser_agent_category())) {
                                HnRoomPublicChatUtils.getInstance().addPublicData(new HnRoomPublicChatBean(HnRoomPublicChatBean.MSG_REDPACKET_ALL_NOTIFY, entity.getData().getContent(),
                                        entity.getData().getFuser().getUser_id(), entity.getData().getFuser().getUser_nickname(),
                                        entity.getData().getFuser().getUser_avatar(), entity.getData().getFuser().getUser_gender(),
                                        entity.getData().getFuser().getUser_rich_level(),
                                        entity.getData().getUser_role_flg(), entity.getData().getFuser().getUserShowNew(),
                                        entity.getData().getUser_radio_guard_top_flg(),
                                        entity.getData().getFuser().getUser_number(),
                                        entity.getData().getFuser().getUser_charm_level(),
                                        entity.getData().getFuser().getUser_nobility_source(),
                                        entity.getData().getRoom_id(),
                                        entity.getData().getRoom_name(),
                                        entity.getData().getUser_agent_category()
                                ));
                            } else {
                                HnRoomPublicChatUtils.getInstance().addPublicData(new HnRoomPublicChatBean(HnRoomPublicChatBean.MSG_REDPACKET_ALL_NOTIFY, entity.getData().getContent(),
                                        entity.getData().getFuser().getUser_id(), entity.getData().getFuser().getUser_nickname(),
                                        entity.getData().getFuser().getUser_avatar(), entity.getData().getFuser().getUser_gender(),
                                        entity.getData().getFuser().getUser_rich_level(),
                                        entity.getData().getUser_role_flg(), entity.getData().getFuser().getUserShowNew(),
                                        entity.getData().getUser_radio_guard_top_flg(),
                                        entity.getData().getFuser().getUser_number(),
                                        entity.getData().getFuser().getUser_charm_level(),
                                        entity.getData().getFuser().getUser_nobility_source(),
                                        entity.getData().getRoom_id(),
                                        entity.getData().getRoom_name(),
                                        entity.getData().getFuser().getUser_agent_category()
                                ));
                            }

                        } else {
                            HnRoomPublicChatUtils.getInstance().addPublicData(new HnRoomPublicChatBean(HnRoomPublicChatBean.MSG_REDPACKET_ALL_NOTIFY_OTHER_ROOM,
                                    entity.getData().getFuser().getUser_id(), entity.getData().getFuser().getUser_nickname(),
                                    entity.getData().getFuser().getUser_avatar(),
                                    entity.getData().getRoom_id(),
                                    entity.getData().getRoom_name(), true
                            ));
                        }
                    } else if (entity.getData().getRoom_id().equals(mFloatBean.getRoomId())) {
                        if (entity.getData().getFuser() == null || TextUtils.isEmpty(entity.getData().getFuser().getUser_agent_category())) {
                            HnRoomPublicChatUtils.getInstance().addPublicData(new HnRoomPublicChatBean(HnRoomPublicChatBean.MSG_REDPACKET_OPEN,
                                    entity.getData().getContent(),
                                    entity.getData().getT_id(),
                                    LyRedpacketContents.Open_Can,
                                    entity.getData().getFuser().getUser_id(),
                                    entity.getData().getFuser().getUser_nickname(),
                                    entity.getData().getFuser().getUser_avatar(),
                                    entity.getData().getFuser().getUser_gender(),
                                    entity.getData().getFuser().getUser_rich_level(),
                                    entity.getData().getUser_role_flg(), entity.getData().getFuser().getUserShowNew(),
                                    entity.getData().getUser_radio_guard_top_flg(),
                                    entity.getData().getFuser().getUser_number(),
                                    entity.getData().getFuser().getUser_charm_level(),
                                    entity.getData().getFuser().getUser_nobility_source(),
                                    entity.getData().getUser_agent_category()
                            ));
                        } else {
                            HnRoomPublicChatUtils.getInstance().addPublicData(new HnRoomPublicChatBean(HnRoomPublicChatBean.MSG_REDPACKET_OPEN,
                                    entity.getData().getContent(),
                                    entity.getData().getT_id(),
                                    LyRedpacketContents.Open_Can,
                                    entity.getData().getFuser().getUser_id(),
                                    entity.getData().getFuser().getUser_nickname(),
                                    entity.getData().getFuser().getUser_avatar(),
                                    entity.getData().getFuser().getUser_gender(),
                                    entity.getData().getFuser().getUser_rich_level(),
                                    entity.getData().getUser_role_flg(), entity.getData().getFuser().getUserShowNew(),
                                    entity.getData().getUser_radio_guard_top_flg(),
                                    entity.getData().getFuser().getUser_number(),
                                    entity.getData().getFuser().getUser_charm_level(),
                                    entity.getData().getFuser().getUser_nobility_source(),
                                    entity.getData().getFuser().getUser_agent_category()
                            ));
                        }

                    }
                } else if (HnConstants.RoomImMsg.Red_Envelope_Change.equals(event.getType())) {
                    if (!mFloatBean.getRoomId().equals(entity.getData().getRoom_id()))
                        return;
                    HnRoomPublicChatUtils.getInstance().addPublicData(new HnRoomPublicChatBean(HnRoomPublicChatBean.MSG_REDPACKET_GET,
                            entity.getData().getGet_user_id(),
                            entity.getData().getGet_user_nickname(),
                            entity.getData().getTo_user_id(),
                            entity.getData().getTo_user_nickname(),
                            entity.getData().getTo_user_avatar(),
                            entity.getData().getT_id(),
                            entity.getData().getState(),
                            entity.getData().getContent(),
                            false
                    ));
                } else if (HnConstants.RoomImMsg.Room_Public_Msg.equals(entity.getType())) {
                    if (!mFloatBean.getRoomId().equals(entity.getData().getRoom_id()))
                        return;
                    if (entity.getData().getFuser() == null || TextUtils.isEmpty(entity.getData().getFuser().getUser_agent_category())) {
                        HnRoomPublicChatUtils.getInstance().addPublicData(new HnRoomPublicChatBean(HnRoomPublicChatBean.MSG_NOMAL_MSG, entity.getData().getContent(),
                                entity.getData().getFuser().getUser_id(), entity.getData().getFuser().getUser_nickname(),
                                entity.getData().getFuser().getUser_avatar(),
                                entity.getData().getFuser().getUser_title_source(),
                                entity.getData().getFuser().getUser_gender(),
                                entity.getData().getFuser().getUser_rich_level(),
                                entity.getData().getUser_role_flg(), entity.getData().getFuser().getUserShowNew(),
                                entity.getData().getUser_radio_guard_top_flg(),
                                entity.getData().getFuser().getUser_number(),
                                entity.getData().getFuser().getUser_charm_level(),
                                entity.getData().getFuser().getUser_nobility_source(),
                                entity.getData().getUser_agent_category(),
                                entity.getData().getFuser().getUser_bubble_source(),250));
                    } else {
                        HnRoomPublicChatUtils.getInstance().addPublicData(new HnRoomPublicChatBean(HnRoomPublicChatBean.MSG_NOMAL_MSG, entity.getData().getContent(),
                                entity.getData().getFuser().getUser_id(), entity.getData().getFuser().getUser_nickname(),
                                entity.getData().getFuser().getUser_avatar(),
                                entity.getData().getFuser().getUser_title_source(),
                                entity.getData().getFuser().getUser_gender(),
                                entity.getData().getFuser().getUser_rich_level(),
                                entity.getData().getUser_role_flg(), entity.getData().getFuser().getUserShowNew(),
                                entity.getData().getUser_radio_guard_top_flg(),
                                entity.getData().getFuser().getUser_number(),
                                entity.getData().getFuser().getUser_charm_level(),
                                entity.getData().getFuser().getUser_nobility_source(),
                                entity.getData().getFuser().getUser_agent_category(),
                                entity.getData().getFuser().getUser_bubble_source(),250));
                    }


                } else if (HnConstants.RoomImMsg.Send_Room_Chat_Expression.equals(entity.getType())) {
                    if (!mFloatBean.getRoomId().equals(entity.getData().getRoom_id()))
                        return;
                    if (entity.getData().getFuser() == null || TextUtils.isEmpty(entity.getData().getFuser().getUser_agent_category())) {
                        HnRoomPublicChatUtils.getInstance().addPublicData(new HnRoomPublicChatBean(HnRoomPublicChatBean.MSG_NOMAL_EMOTION_MSG, entity.getData().getContent(),
                                entity.getData().getFuser().getUser_id(), entity.getData().getFuser().getUser_nickname(),
                                entity.getData().getFuser().getUser_avatar(),
                                entity.getData().getFuser().getUser_title_source(),
                                entity.getData().getFuser().getUser_gender(),
                                entity.getData().getFuser().getUser_rich_level(),
                                entity.getData().getUser_role_flg(), entity.getData().getFuser().getUserShowNew(),
                                entity.getData().getUser_radio_guard_top_flg(),
                                entity.getData().getFuser().getUser_number(),
                                entity.getData().getFuser().getUser_charm_level(),
                                entity.getData().getFuser().getUser_nobility_source(),
                                entity.getData().getUser_agent_category(),
                                entity.getData().getFuser().getUser_bubble_source(),250));
                    } else {
                        HnRoomPublicChatUtils.getInstance().addPublicData(new HnRoomPublicChatBean(HnRoomPublicChatBean.MSG_NOMAL_EMOTION_MSG, entity.getData().getContent(),
                                entity.getData().getFuser().getUser_id(), entity.getData().getFuser().getUser_nickname(),
                                entity.getData().getFuser().getUser_avatar(),
                                entity.getData().getFuser().getUser_title_source(),
                                entity.getData().getFuser().getUser_gender(),
                                entity.getData().getFuser().getUser_rich_level(),
                                entity.getData().getUser_role_flg(), entity.getData().getFuser().getUserShowNew(),
                                entity.getData().getUser_radio_guard_top_flg(),
                                entity.getData().getFuser().getUser_number(),
                                entity.getData().getFuser().getUser_charm_level(),
                                entity.getData().getFuser().getUser_nobility_source(),
                                entity.getData().getFuser().getUser_agent_category(),
                                entity.getData().getFuser().getUser_bubble_source(),250));
                    }

                } else if (HnConstants.RoomImMsg.Send_Super_Gift.equals(event.getType())) {
                    if (!TextUtils.isEmpty(entity.getData().getTreasure_name())) {
                        if (!mFloatBean.getRoomId().equals(entity.getData().getRoom_id()))
                            return;
                        for (HnRoomImMsgEntity.DataBean.UserListBean user : entity.getData().getUser_list()) {
                            HnRoomPublicChatUtils.getInstance().addPublicData(new HnRoomPublicChatBean(HnRoomPublicChatBean.MSG_SEND_TREASURE_OPEN,
                                    entity.getData().getFuser().getUser_id(),
                                    entity.getData().getFuser().getUser_nickname(),
                                    entity.getData().getFuser().getUser_gender(),
                                    user.getUser_id(), user.getUser_nickname(),
                                    entity.getData().getGift_number(),
                                    entity.getData().getGift_name(),
                                    entity.getData().getTreasure_icon(),
                                    entity.getData().getTreasure_number(),
                                    entity.getData().getTreasure_name()
                            ));
                        }
                    } else {
                        for (HnRoomImMsgEntity.DataBean.UserListBean user : entity.getData().getUser_list()) {
                            HnRoomPublicChatUtils.getInstance().addPublicData(new HnRoomPublicChatBean(HnRoomPublicChatBean.MSG_OVERALL_GIFT,
                                    entity.getData().getFuser().getUser_id(),
                                    entity.getData().getFuser().getUser_nickname(),
                                    entity.getData().getFuser().getUser_gender(),
                                    user.getUser_id(),
                                    user.getUser_nickname(),
                                    entity.getData().getGift_number(),
                                    entity.getData().getGift_coin(),
                                    entity.getData().getGift_name()));

                        }
                    }
                } else if (HnConstants.RoomImMsg.Batch_Leave_Room_Seat.equals(event.getType())) {
                    /**
                     * 批量下麦
                     */
                    if (!mFloatBean.getRoomId().equals(entity.getData().getRoom_id()))
                        return;
                    if (entity.getData().getLeave_seat_number_list() != null) {
                        for (HnRoomImMsgEntity.DataBean.LeaveSeatNumberListBean downBean : entity.getData().getLeave_seat_number_list()) {
                            if (HnUserControl.getInstance().isMe(downBean.getRoom_seat_user_id())) {
                                setDownMicSeat();
                            }
                        }
                    }
                } else if (HnConstants.RoomImMsg.Room_Seat_Voice_Flg.equals(event.getType())) {
                    /**
                     * 麦序声音变化
                     */
                    if (!mFloatBean.getRoomId().equals(entity.getData().getRoom_id()))
                        return;
                    if (HnUserControl.getInstance().isMe(entity.getData().getUser_id())) {
                        if ("Y".equals(entity.getData().getRoom_seat_voice_flg())) {
                            if (HnPrefUtils.getBoolean(HnConstants.Setting.ROOM_SAVE_NOW_MIC_OPEN, false)) {
                                TtZegoInit.getInstance().startPublishingStream(entity.getData().getRoom_id() + "_" + HnUserControl.getInstance().getUserId(), entity.getData().getRoom_id());
                            } else {
                                TtZegoInit.getInstance().stopPublishingStream();
                            }
                        } else {
                            TtZegoInit.getInstance().stopPublishingStream();
                        }
                    }
                } else if (HnConstants.RoomImMsg.Add_Room_Seat.equals(event.getType())) {
                    if (!mFloatBean.getRoomId().equals(entity.getData().getRoom_id()))
                        return;
                    if (HnUserControl.getInstance().isMe(entity.getData().getFuser().getUser_id())) {
                        if ("0".equals(entity.getData().getSeat_number())) {
                            TtZegoInit.getInstance().startPublishingStream(entity.getData().getRoom_id() + "_" + HnUserControl.getInstance().getUserId(), entity.getData().getRoom_id());
                        } else if ("Y".equals(entity.getData().getRoom_seat_voice_flg()) && HnPrefUtils.getBoolean(HnConstants.Setting.ROOM_SAVE_NOW_MIC_OPEN, false)) {
                            TtZegoInit.getInstance().startPublishingStream(entity.getData().getRoom_id() + "_" + HnUserControl.getInstance().getUserId(), entity.getData().getRoom_id());
                        }
                    }
                } else if (HnConstants.RoomImMsg.Leave_Room_Seat.equals(event.getType())) {
                    if (!mFloatBean.getRoomId().equals(entity.getData().getRoom_id()))
                        return;
                    if (HnUserControl.getInstance().isMe(entity.getData().getFuser().getUser_id())) {
                        setDownMicSeat();
                    }
                } else if (HnConstants.RoomImMsg.User_Not_InThisRoom.equals(event.getType())) {
                    closeFloat(mFloatBean.getRoomId());
                } else if (HnConstants.RoomImMsg.Kick_Room.equals(event.getType())) {
                    /**
                     * 踢出房间
                     */
                    if (!mFloatBean.getRoomId().equals(entity.getData().getRoom_id()))
                        return;
                    if (HnUserControl.getInstance().getUserId().equals(entity.getData().getUser_id())) {
                        closeFloat(entity.getData().getRoom_id());
                        HnToastUtils.showToastShort(entity.getMsg());
                    }

                } else if (HnConstants.RoomImMsg.Leave_Room.equals(event.getType())) {
                    /**
                     * 离开房间
                     */
                    if (!mFloatBean.getRoomId().equals(entity.getData().getRoom_id()))
                        return;
                    if (HnUserControl.getInstance().getUserId().equals(entity.getData().getFuser().getUser_id())) {
                        closeFloat(entity.getData().getRoom_id());
                    }
                } else if (HnConstants.RoomImMsg.Update_Room.equals(event.getType())) {

                    /**
                     * 房间信息修改
                     * 要注意是自由麦 还是排麦  是否需要密码   房间类型  房间背景等
                     */
                    if (!mFloatBean.getRoomId().equals(entity.getData().getRoom_id()))
                        return;
                    HnRoomFloatBean bean = Hawk.get(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN);

                    if (TtRoomConstans.isNewRoomTip(entity.getData().getRoom_category())) {
                        HnToastUtils.showToastShort(HnUiUtils.getString(R.string.new_room_tip_please_updata_app));
                        closeFloat(entity.getData().getRoom_id());
                        return;
                    }

                    if ("N".equals(entity.getData().getRoom_open_flg()) && bean != null) {
                        if (TtRoomConstans.userIsSuperAdmin(bean.getRoomUserType())
                                || TtRoomConstans.userIsOwner(bean.getRoomUserType())) {

                        } else {
                            closeFloat(entity.getData().getRoom_id());
                        }
                    }
                }
            } else if(HnConstants.RoomImMsg.Red_Envelope_Coming.equals(event.getType()) ){
                if (mViewPager.getCurrentItem() == 0) { //只在首页/玩柚时展示
//                if (mViewPager.getCurrentItem() == 0 || mViewPager.getCurrentItem() == 1) { //只在首页/玩柚时展示
                    HnRoomImMsgEntity entity = mGson.fromJson(event.getObj().toString(), HnRoomImMsgEntity.class);
                    if (LyRedpacketContents.Redpacket_Type_All.equals(entity.getData().getGet_type())) {
                        RedEnvelopeFloatingView.getInstance().refreshRedEnvelopeList();
                    }
                }
            }
        } else if (HnConstants.RoomImMsg.Live_Room_Notify_Fans.equals(event.getType())) {
            /**
             * 直播间主播通知粉丝
             */
            HnLiveRoomNotifyUserModel model = mGson.fromJson(event.getObj().toString(), HnLiveRoomNotifyUserModel.class);
            if (model != null) {
                if (model.getData() != null && !TextUtils.isEmpty(model.getMsg())) {
                    //时间大于两小时就不显示了
                    long nowTime = System.currentTimeMillis() / 1000;
                    long sendTime = model.getData().getSend_time() + 2 * 60 * 60;
                    if (Hawk.contains(HnConstants.Setting.IS_ON_LIVE)) {
                        if (!Hawk.get(HnConstants.Setting.IS_ON_LIVE, false)) {
                            if (nowTime <= sendTime) {
                                HnRoomInviteDialogActivity.luncher(HnMainActivity.this, "live_room", model.getMsg(), model.getData().getRoom_id(), model.getData().getUser_id(), model.getData().getUser_nickname());
                            }
                        }
                    } else {
                        if (nowTime <= sendTime) {
                            HnRoomInviteDialogActivity.luncher(HnMainActivity.this, "live_room", model.getMsg(), model.getData().getRoom_id(), model.getData().getUser_id(), model.getData().getUser_nickname());
                        }
                    }
                }
            }
        } else if (HnConstants.RoomImMsg.User_Release_Order.equals(event.getType())) {
            if (HnAppManager.getInstance().currentActivity() instanceof HnOrderMessageNewActivity)
                return;
            if (mGson == null) {
                mGson = new Gson();
            }
            try {
                HnSkillOrderCenterModel.DBean.ListBean model = mGson.fromJson(new JSONObject(event.getObj().toString()).getJSONObject("data").toString(), HnSkillOrderCenterModel.DBean.ListBean.class);
                if (model != null) {
                    HnSkillHintEarCallActivity.luncher(this, model);
                }
            } catch (JSONException ignored) {
            }
        } else if (HnConstants.RoomImMsg.Match_Technician_Voice_Calls.equals(event.getType())) {//1.2.0用户派单心动信号
            //通话中的达人不接受横幅推送
            if (HnAppManager.getInstance().currentActivity() instanceof HnOrderMessageNewActivity || HnPrefUtils.getBoolean(HnConstants.Setting.IS_IN_HEART_BEAT_CALL_VOICE, false))
                return;
            if (mGson == null) {
                mGson = new Gson();
            }
            try {
                HnSkillOrderCenterModel.DBean.ListBean model = mGson.fromJson(new JSONObject(event.getObj().toString()).getJSONObject("data").toString(), HnSkillOrderCenterModel.DBean.ListBean.class);
                if (model != null) {
                    HnHearBeatHintEarCallActivity.luncher(this, model);
                }
            } catch (JSONException ignored) {
            }
        } else if (HnConstants.RoomImMsg.LEAVE_ROOM.equals(event.getType())) {
            //当点击心动连麦抢单，需要退出房间
            mFloatBean = Hawk.get(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN);
            if (mFloatBean != null) {
                closeFloat(mFloatBean.getRoomId());
            }
        }else if(HnConstants.RoomImMsg.TYPE_REFRESH_OFFSET.equals(event.getType())){
            if (fetchTimestampTask != null && fetchTimestampTask.getStatus() == AsyncTask.Status.RUNNING) {
                fetchTimestampTask.cancel(true);
            }
            fetchTimestampTask = new FetchTimestampTask();
            fetchTimestampTask.execute();
        }
    }


    private void setRedpacketMessage(String cover, String name, String title, String roomIds) {
        if (isFinishing() || mIvRedPacketImg == null) {
            if (mRlRedPacketHint != null) mRlRedPacketHint.setVisibility(View.GONE);
            return;
        }
        if (mRlRedPacketHint != null) mRlRedPacketHint.setVisibility(View.VISIBLE);
        FrescoExtKt.setControllerDefUrl(mIvRedPacketImg, cover);
        mTvRedPacketName.setText(name);
        mTvRedPacketTitle.setText(title);
        mRedPacketRoomIdData.clear();
        if (!TextUtils.isEmpty(roomIds)) {
            mRedPacketRoomIdData.addAll(Arrays.asList(roomIds.split(",")));
        }
    }

    /**
     * 收到socket私信消息
     */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public synchronized void receivePrivateEvent(MessageInfo event) {
        if (isFinishing()) return;
        if (event != null) {
            if (HnConstants.EventBus.Send_Pri_Msg.equals(event.getType())) {
                synchronized (this) {
                    setUnreadNum();
                    notifyNewMsg(event);

//                    if (topMsgView != null){
//                        topMsgView.show(
//                                event.getImMessage().getFromUser().getUser_avatar(),
//                                event.getImMessage().getFromUser().getUser_nickname(),
//                                event.getImMessage().getContent()
//                        );
//                    }

                    if (MessageType.ORDER.equals(event.getImMessage().getMsgType())
                            && HnSkillConstans.ORDER_WaitTake.equals(event.getImMessage().getOrder().getOrder_status())
                            && HnUserControl.getInstance().isMe(event.getImMessage().getToUser().getUser_id())) {
                        if (HnSkillHintActivity.isShowActivity) {
                            HnToastUtils.showToastShort("您有一笔新的订单");
                            EventBus.getDefault().post(new EventBusBean(0, HnSkillConstans.EventBus_ChatHintDialogShow, null));
                            new Handler().postDelayed(new Runnable() {
                                @Override
                                public void run() {
                                    if (isFinishing()) return;
                                    HnSkillHintActivity.luncher(HnMainActivity.this, event.getImMessage(), event.getTimMessage().getMsgID());
                                }
                            }, 1100);
                        } else {
                            HnSkillHintActivity.luncher(this, event.getImMessage(), event.getTimMessage().getMsgID());
                        }
                    } else if (MessageType.ORDER.equals(event.getImMessage().getMsgType())
                            && HnSkillConstans.ORDER_Cancel.equals(event.getImMessage().getOrder().getOrder_status())
                            && HnUserControl.getInstance().isMe(event.getImMessage().getToUser().getUser_id())) {
                        if (HnSkillHintActivity.isShowActivity && event.getImMessage().getOrder().getOrder_id().equals(HnSkillHintActivity.mOrderId)) {
                            HnToastUtils.showToastShort(HnColorfulNicknameUtil.buildNicknameInText(
                                    event.getImMessage().getFromUser().getUser_nickname() + "已取消订单",
                                    event.getImMessage().getFromUser().getUser_nickname(),
                                    event.getImMessage().getFromUser().getUser_colorful_nickname()));
                            EventBus.getDefault().post(new EventBusBean(0, HnSkillConstans.EventBus_ChatHintDialogShow, null));
                        }
                    } else if (MessageType.TEAMINVITE.equals(event.getImMessage().getMsgType())) {
                        if (HnUserControl.getInstance().isMe(event.getImMessage().getFromUser().getUser_id()))
                            return;
                        HnRoomInviteDialogActivity.luncher(HnMainActivity.this, event.getImMessage().getTeam_room_id(),
                                event.getImMessage().getFromUser().getUser_nickname());
                    } else if (MessageType.ORDER.equals(event.getImMessage().getMsgType())
                            && HnSkillConstans.ORDER_WaitServe.equals(event.getImMessage().getOrder().getOrder_status())
                            && HnUserControl.getInstance().isMe(event.getImMessage().getToUser().getUser_id())
                            && event.getImMessage().getFromUser() != null
                    ) {
                        HnChatActivity.luncher(this,
                                new HnChatFriendMsgBean(
                                        event.getImMessage().getFromUser().getUser_id(),
                                        event.getImMessage().getFromUser().getUser_avatar(),
                                        event.getImMessage().getFromUser().getUser_nickname()
                                ), false);
                        EventBus.getDefault().post(new BaseParseModel(BaseParseModel.TYPE_FINISH_ORDER_MESSAGE, ""));
                    }
                }
            }
        }
    }

    private void getHaveRedPacket() {
        OkGo.<HnHomeHaveRedpacketModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_RANDREWARD_INDEX))
                .execute(new JsonCallback<HnHomeHaveRedpacketModel>() {
                    @Override
                    public void onRequestSuccess(HnHomeHaveRedpacketModel model, String response) {
                        if (isFinishing()) return;
                        if (!TextUtils.isEmpty(model.getD().getRand_reward_id())
                                && !"0".equals(model.getD().getRand_reward_id())) {
                            mRedPacketId = model.getD().getRand_reward_id();
                            setRedpacketMessage(model.getD().getRand_reward_cover(),
                                    model.getD().getRand_reward_name(),
                                    model.getD().getRand_reward_title(),
                                    model.getD().getRoom_ids());
                        } else {
                            mRedPacketId = "-1";
                            if (mRlRedPacketHint != null) mRlRedPacketHint.setVisibility(View.GONE);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        mRedPacketId = "-1";
                        if (mRlRedPacketHint != null) mRlRedPacketHint.setVisibility(View.GONE);

                    }
                });
    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mRoomBiz == null) return;
        if (mHomeBiz.Home_UserRegressionRewards.equals(type)) {
            HnUserRegressionRewardsModel model = (HnUserRegressionRewardsModel) obj;
            if (model.getD() != null && !TextUtils.isEmpty(model.getD().getCategory())) {
                HnUserRegressionRewardsDialog.newInstance(model.getD().getName(), model.getD().getIcon(), model.getD().getNumber()).show(getSupportFragmentManager());
            }

        } else if (mRoomBiz.RoomLeaveRoom.equals(type)) {
            HnRoomExitModel model = (HnRoomExitModel) obj;
            if (model.getD() == null || TextUtils.isEmpty(model.getD().getRoom_id()) || !"Y".equals(model.getD().getIs_notify()))
                return;
            HnRoomExitCollectActivity.luncher(this, model.getD().getRoom_id(), model.getD().getRoom_name(), model.getD().getRoom_cover());
        } else if (mMusicBiz.MusicCheckInRoom.equals(type)) {
            HnMusicStringModel model = (HnMusicStringModel) obj;
            if (model.getD() == null || TextUtils.isEmpty(model.getD().getRoom_id()) || "0".equals(model.getD().getRoom_id()))
                return;
            if (HnMusicStringModel.TYPE_Music_Game.equals(model.getD().getRoom_type())) {
                CommDialog.newInstance(this).setClickListen(new CommDialog.TwoSelDialog() {
                    @Override
                    public void leftClick() {
                        mMusicBiz.exitMusicGameRoom(model.getD().getRoom_id());
                    }

                    @Override
                    public void rightClick() {
//                        HnGameEnterActivity.luncher(HnMainActivity.this, model.getD().getRoom_id(), null, true);
                    }
                }).setCanceledOnOutside(false).setContent("对局未结束，是否尝试重新进入").showDialog();
            } else if (HnMusicStringModel.TYPE_Live_Room.equals(model.getD().getRoom_type())) {
                //重新进入直播间
                CommDialog.newInstance(this)
                        .setClickListen(new CommDialog.TwoSelDialog() {
                            @Override
                            public void leftClick() {
                                if (mLiveBiz == null) {
                                    mLiveBiz = new HnLiveBiz(HnMainActivity.this);
                                }
                                mLiveBiz.endLive(new BaseRequestStateListener() {
                                    @Override
                                    public void requesting() {
                                    }

                                    @Override
                                    public void requestSuccess(String type, String response, Object obj) {
                                        HnToastUtils.showCenterToast("成功结束直播");
                                    }

                                    @Override
                                    public void requestFail(String type, int code, String msg) {
                                        HnToastUtils.showCenterToast(msg);
                                    }
                                });
                            }

                            @Override
                            public void rightClick() {
                                HnRoomEnterActivity.luncher(HnMainActivity.this, model.getD().getRoom_id(), false, "", HnUserControl.getInstance().getUserId());
                            }
                        })
                        .setCanceledOnOutside(false)
                        .setContent("未结束直播，是否重新进入")
                        .setRightText("继续直播")
                        .setLeftText("结束直播")
                        .showDialog();
            } else {
                mMusicBiz.exitTeamRoom();
            }
        } else if (mRoomBiz.RoomRecommendDaily.equals(type)) {
            HnRoomRecommendDailyBean bean = (HnRoomRecommendDailyBean) obj;
            if (bean == null || bean.getD() == null || bean.getD().getList() == null || bean.getD().getList().isEmpty()) {
                return;
            }
            if (TextUtils.isEmpty(bean.getD().getList().get(0).getRoom_id()) || "0".equals(bean.getD().getList().get(0).getRoom_id()))
                return;
            HnRoomRecommondDailyActivity.actionStart(this, bean);
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mRoomBiz == null) return;

    }

    /**
     * 定时器：用于计算直播间的时间
     */
    public void startHeartBeat() {

        if (mChatObservable != null) {
            mChatObservable.dispose();
        }
        mChatObservable = Observable.interval(0, 30 * 1000, TimeUnit.MILLISECONDS)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(aLong -> {
                    if (isFinishing()) return;
                    heartBeat();
                });
    }

    /**
     * 关闭定时器
     */
    public void closeHeartBeatObservable() {
        if (mChatObservable != null) {
            mChatObservable.dispose();
        }

    }

    private boolean mHeartIsSmooth = true;//心跳是否顺畅

    private void heartBeat() {
        if (!mHeartIsSmooth) return;
        mHeartIsSmooth = false;
        HnHashMap map = new HnHashMap();
        map.put("category", "all");
        OkGo.<HnRoomHeartBeatModel>post(NetConstant.setHttpUrl(HnUrl.USER_MUSICGAME_GAME_HEARTBEAT))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomHeartBeatModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomHeartBeatModel model, String response) {
                        mHeartIsSmooth = true;
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        mHeartIsSmooth = true;
                    }
                });
    }

    private void startTelephonyListener() {
        TelephonyManager tm = (TelephonyManager) getSystemService(Context.TELEPHONY_SERVICE);
        if (tm != null) {
            try {
                MyPhoneCallListener myPhoneCallListener = new MyPhoneCallListener();
                myPhoneCallListener.setCallListener(new MyPhoneCallListener.CallListener() {
                    @Override
                    public void onCallRinging() {

                    }

                    @Override
                    public void onCallCome() {
//                        HnRoomEnterUtil.exitAndEnterRoom(HnMainActivity.this, "", "", "", "", false);
                    }
                });
                tm.listen(myPhoneCallListener, PhoneStateListener.LISTEN_CALL_STATE);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public synchronized void onBaseModelReceive(BaseParseModel model) {
        if (model == null) return;
        switch (model.getType()) {
            case BaseParseModel.TYPE_REAL_NAME:
                startTransparentActivity(this, model.getMessage(), "实名", 1);
                break;
            case BaseParseModel.TYPE_REAL_NAME_DIRECT:
                startTransparentActivity(this, model.getMessage(), "开始识别", 2);
                break;
            case BaseParseModel.TYPE_SHOW_ONE_BTN_DIALOG:
                startTransparentSimpleActivity(this, model.getMessage(), "我知道了", 101, true);
                break;

        }
    }

    private class FetchTimestampTask extends AsyncTask<Void, Void, String> {

        @Override
        protected String doInBackground(Void... voids) {
            try {
                URL url = new URL("https://www.baidu.com");
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("HEAD");
                connection.connect();

                long timestamp = connection.getDate();
                if (timestamp != -1) {
                    return String.valueOf(timestamp / 1000); // 转换为10位时间戳
                } else {
                    return String.valueOf((System.currentTimeMillis() / 1000));
                }
            } catch (IOException e) {
                e.printStackTrace();
                return String.valueOf((System.currentTimeMillis() / 1000));
            }
        }

        @Override
        protected void onPostExecute(String result) {
            int offset = Integer.valueOf(result) - (int) (System.currentTimeMillis() / 1000);
            if(-10<offset&&offset<10){
                offset=0;
            }
            HnPrefUtils.setLong(NetConstant.TIMEOFFSET,offset);
            cancel(true);

//            EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.LoginFailure, "登录实效"));
        }
    }


    ///展示浮动红包
    private void showRedEnvelopeFloatView() {
        RedEnvelopeFloatingView.getInstance().show(new RedEnvelopeFloatingView.OnRedEnvelopeFloatCallClickListener() {
            @Override
            public void onCallClick() {
                getRedEnvelopeList();
            }
        }, HnMainActivity.this);
    }

    //获取未分配的红包列表
    private void getRedEnvelopeList() {
        OkGo.getInstance().cancelTag(RedEnvelopeFloatingView.class.getSimpleName());
        OkGo.<HnRedEnvelopeListModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_RED_ENVELOPE_DELIVERY))
                .tag(RedEnvelopeFloatingView.class.getSimpleName())
                .execute(new JsonCallback<HnRedEnvelopeListModel>() {
                    @Override
                    public void onRequestSuccess(HnRedEnvelopeListModel model, String response) {
                        if (model != null) {
                            HnRedEnvelopeListDialog.getInstance(model.getD().getList()).show(getSupportFragmentManager(), "HnRedEnvelopeListDialog");
                            EventBus.getDefault().post(model.getD());
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {

                    }
                });
    }
}
