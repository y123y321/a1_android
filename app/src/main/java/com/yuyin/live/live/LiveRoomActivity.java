package com.yuyin.live.live;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Message;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.ViewPager;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.coorchice.library.SuperTextView;
import com.google.gson.Gson;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.manager.HnAppManager;
import com.hn.library.svga.SVGAUtilKt;
import com.hn.library.svga.SVGALifecycleController;
import com.hn.library.utils.DateUtils;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.view.HnHeadWearContainerView;
import com.hn.library.websocket.WebSocketCodeAndType;
import com.hn.library.websocket.WebSocketHandler;
import com.hn.library.websocket.model.WebSocketSendModel;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.rance.chatui.enity.MessageInfo;
import com.rance.chatui.imsdk.ChatSendMessageUtil;
import com.reslibrarytwo.bean.HnEmojiDownBean;
import com.reslibrarytwo.bean.HnRoomFloatBean;
import com.reslibrarytwo.event.HnRoomPushConst;
import com.reslibrarytwo.model.HnStringModel;
import com.tencent.imsdk.v2.V2TIMMessage;
import com.tencent.qgame.animplayer.AnimConfig;
import com.tencent.qgame.animplayer.AnimView;
import com.tencent.qgame.animplayer.Constant;
import com.tencent.qgame.animplayer.inter.IAnimListener;
import com.tencent.qgame.animplayer.util.ScaleType;
import com.yeyinglove.cheng.extra.RootScene;
import com.yeyinglove.cheng.extra.SceneDelegateWrapper;
import com.yuyin.live.HnMainActivity;
import com.yuyin.live.room.dialog.HnRoomSuperHintInputDialog;
import com.yuyin.live.ui.eggfrenzy.model.HnEggHammerModel;
import com.hn.library.ext.VAPLoadUtilKt;
import com.hn.library.ext.VideoInfo;
import com.yuyin.live.ui.fansgroup.manager.TtFansGroupMountManager;
import com.yuyin.live.ui.gift.HnSendGiftModel;
import com.yuyin.live.ui.gift.biganim.BigGiftActionManager;
import com.yuyin.live.ui.gift.biganim.BigGiftChannel;
import com.yuyin.live.ui.gift.biganim.HnBigGiftBean;
import com.hn.library.base.BaseActivity;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.svga.AvatarFrameLoader;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnDateUtils;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.checkEmulator.HnEmulatorCheckUtil;
import com.hn.library.view.edit.HnSkinTextView;
import com.lzy.okgo.OkGo;
import com.opensource.svgaplayer.SVGACallback;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.HnGetRedpacketModel;
import com.reslibrarytwo.model.HnRoomExitModel;
import com.reslibrarytwo.model.HnRoomHeartBeatModel;
import com.umeng.socialize.ShareAction;
import com.umeng.socialize.UMShareAPI;
import com.yuyin.live.R;
import com.yuyin.live.floatingview.FloatingView;
import com.yuyin.live.ui.gift.dialog.HnGiftDialog;
import com.yuyin.live.ui.gift.biganim.HnBigGiftVideoBeanWrapper;
import com.yuyin.live.live.bean.HnGuideEventBusBean;
import com.yuyin.live.live.bean.HnGuideModel;
import com.yuyin.live.live.bean.HnLiveRoomEndModel;
import com.yuyin.live.live.biz.HnLiveBiz;
import com.yuyin.live.live.dialog.HnLiveGuideDialog;
import com.yuyin.live.live.dialog.HnLiveRoomHostDropPop;
import com.yuyin.live.live.dialog.HnLiveRoomRankDialog;
import com.yuyin.live.live.dialog.HnLiveRoomShareAndOtherDialog;
import com.yuyin.live.live.dialog.LiveRoomCpNoUserDialog;
import com.yuyin.live.live.dialog.LiveRoomEndLiveDialog;
import com.yuyin.live.live.fragment.LiveRoomChatFragment;
import com.yuyin.live.live.fragment.LiveRoomFragment;
import com.yuyin.live.live.fragment.LiveRoomUserParentFragment;
import com.yuyin.live.live.view.HnPileLiveView;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.TtZegoInit;
import com.yuyin.live.room.activity.HnRoomExitCollectActivity;
import com.yuyin.live.room.dialog.appredpacket.HnRoomRedpacketOpenFailDialog;
import com.yuyin.live.room.dialog.appredpacket.HnRoomRedpacketOpenSuccessDialog;
import com.yuyin.live.room.dialog.HnRoomSealRoomDialog;
import com.yuyin.live.room.entity.HnBlindAnimBean;
import com.yuyin.live.room.entity.HnFansGroupEntity;
import com.yuyin.live.room.entity.HnRoomImGiftMsgEntity;
import com.yuyin.live.room.entity.HnRoomImMsgEntity;
import com.yuyin.live.room.manager.HnGifListener;
import com.yuyin.live.room.manager.TtRoomBlindAnimManager;
import com.yuyin.live.room.manager.TtRoomMountManager;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;
import com.yuyin.live.room.model.TtRoomSendMessageModel;
import com.yuyin.live.room.view.HnMoveLinerLayout;
import com.yuyin.live.room.view.RoomBlindAnimLayout;
import com.yuyin.live.room.view.RoomGiftLayout;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.utils.CommonUtil;
import com.yuyin.live.utils.MyCountDownTimer;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;

import butterknife.BindView;
import butterknife.OnClick;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import pl.droidsonroids.gif.GifDrawable;
import com.hn.library.fresco.SizedGifDrawable;
import com.opensource.svgaplayer.utils.AnimationTargetSize;
import pl.droidsonroids.gif.GifImageView;

/**
 * 个人直播首页
 */
public class LiveRoomActivity extends BaseActivity implements BaseRequestStateListener {

    private static final String TAG = LiveRoomActivity.class.getSimpleName();

    @BindView(R.id.mViewPager)
    ViewPager mViewPager;
    @BindView(R.id.mIvRoomBg)
    ImageView mIvRoomBg;
    @BindView(R.id.mTvName)
    HnSkinTextView mTvName;
    @BindView(R.id.mTvRoomId)
    TextView mTvRoomId;

    @BindView(R.id.mLLHead)
    RelativeLayout mLLHead;
    @BindView(R.id.mRoomBlindAnimLayout)
    RoomBlindAnimLayout mRoomBlindAnimLayout;
//    @BindView(R.id.mBigGift)
//    BigGiftChannel mBigGift;

    @BindView(R.id.mSVGARoomBg)
    SVGAImageView mSVGARoomBg;

    @BindView(R.id.mSVGARedPacket)
    SVGAImageView mSVGARedPacket;
    @BindView(R.id.mFlRedPacket)
    FrameLayout mFlRedPacket;
    @BindView(R.id.mIvImConnectState)
    SuperTextView mIvImConnectState;
    @BindView(R.id.mFlMount)
    FrameLayout mFlMount;
    //大礼物特效
    @BindView(R.id.mBigGift)
    BigGiftChannel mBigGift;
    @BindView(R.id.mPlayerView)
    AnimView mPlayerView;  //大礼物特效-MP4格式

    //小心心
    @BindView(R.id.mLlFreeGift)
    HnMoveLinerLayout mLlFreeGift;
    @BindView(R.id.mTvFreeGiftTime)
    TextView mTvFreeGiftTime;
    @BindView(R.id.mIvFreeGiftAnim)
    ImageView mIvFreeGiftAnim;
    //粉丝团免费礼物
    @BindView(R.id.mLlFansGroupGift)
    HnMoveLinerLayout mLlFansGroupGift;
    @BindView(R.id.mTvFansGroupTime)
    TextView mTvFansGroupTime;
    @BindView(R.id.mIvFansGroupGiftAnim)
    ImageView mIvFansGroupGiftAnim;

    /**
     * 赠送礼物动画
     */
    @BindView(R.id.mRoomGiftLayout)
    RoomGiftLayout mRoomGiftLayout;


    @BindView(R.id.tvLiveCountDown)
    TextView tvLiveCountDown;

    @BindView(R.id.tvAttention)
    ImageView tvAttention;
    @BindView(R.id.tvLiveTotalTime)
    TextView tvLiveTotalTime;
    @BindView(R.id.mIvMore)
    ImageView mIvMore;
    @BindView(R.id.mRecyclerRank)
    HnPileLiveView mRecyclerRank;

    private String mRoomId;


    private UMShareAPI mShareAPI = null;
    private ShareAction mShareAction;
    private TtEnterRoomMessageModel.DBean mRoomBean;
    private int mMineSeatPosition = -1;

    private Disposable mChatObservable;

    private Disposable mHostObservable;//房主直播计时
    private long liveTime = 0;//直播时间

    private List<Fragment> mFragments = new ArrayList<>();
    private boolean mCompleteLeaveRoom = false;
    private boolean mIsJoin = true;
    private boolean mFromFloat = false;
    /**
     * 是否被禁言
     */
    private boolean mIsShutUp = false, mSvgaAnimPause = false;

    /**
     * 相亲动画管理器
     */
    private TtRoomBlindAnimManager mRoomBlindAnimManager;
    /**
     * 礼物管理器
     */
    private BigGiftActionManager mBigGiftActionManager;
    private TtRoomMountManager mMountManager;
    private final SVGALifecycleController mSvgaLifecycleController = new SVGALifecycleController();
    private volatile boolean mRoomUiStopped;


    private View mRedpacketView;
    private ImageView mIvRedpacket, mIvRedpacketAnim;
    private SuperTextView mTvRedpacketCount;
    private Random mRandom;
    private RotateAnimation mRotateAnim;
    private TimeCount mTimeCount;
    private boolean mCanGetFreeGift = false;
    private TimeCount mFansGroupTimeCount;
    private boolean mCanGetFansGroupGift = false;

    private HnLiveBiz mRoomBiz;
    private String followState = "";//如果自己不是房主，关注状态

    public boolean isOnLive = false;//是否正在直播

    public boolean getIsOnLive() {
        return isOnLive;
    }


    //************************** 主持位 *******************************
    //主播头像
    @BindView(R.id.mSVGASpeak)
    SVGAImageView mSVGASpeak;
    @BindView(R.id.mIvHost)
    FrescoImageView mIvHost;
    @BindView(R.id.mTvHostTimeCount)
    TextView mTvHostTimeCount;
    @BindView(R.id.mIvHeadWear)
    HnHeadWearContainerView mIvHeadWear;
    @BindView(R.id.mIvMicHostEmoji)
    GifImageView mIvMicHostEmoji;
    @BindView(R.id.mIvMicHostMagical)
    FrescoImageView mIvMicHostMagical;
    @BindView(R.id.mIvCloseHostMic)
    ImageView mIvCloseHostMic;
    @BindView(R.id.ivBack)
    ImageView ivBack;


    @BindView(R.id.rlHeaderHostCard)
    RelativeLayout rlHeaderHostCard;

    public int[] mHostLocation;
    private int topHeight = 0;

    private Drawable liveMenuIcon;
    private Drawable closeIcon;
    @BindView(R.id.mIvCp)
    FrescoImageView mIvCp;
    @BindView(R.id.ivCpBorder)
    ImageView ivCpBorder;
    @BindView(R.id.mFlFansGroup)
    FrameLayout mFlFansGroup;


    private String trackConst;

    public GifImageView getIvMicHostEmoji() {
        return mIvMicHostEmoji;
    }

    public SVGAImageView getSVGASpeak() {
        return mSVGASpeak;
    }

    public FrescoImageView getIvHost() {
        return mIvHost;
    }

    public TextView getTvHostTimeCount() {
        return mTvHostTimeCount;
    }

    public HnHeadWearContainerView getIvHeadWear() {
        return mIvHeadWear;
    }

    public FrescoImageView getIvMicHostMagical() {
        return mIvMicHostMagical;
    }

    public RoomGiftLayout getRoomGiftLayout() {
        return mRoomGiftLayout;
    }

    public ImageView getIvCloseHostMic() {
        return mIvCloseHostMic;
    }

    private boolean isMeOnSeat = false;//我（不是主播）是否在麦上

    private String can_use_seat_count = "";//可以使用的麦位数量，心跳返回的

    public String getCan_use_seat_count() {
        return can_use_seat_count;
    }

    public boolean getIsMeOnSeat() {
        return isMeOnSeat;
    }

    public void setIsMeOnSeat(boolean isMeOnSeat) {
        this.isMeOnSeat = isMeOnSeat;
    }


    public static void actionStart(Activity activity, String trackConst, String roomid, TtEnterRoomMessageModel.DBean bean) {
        actionStart(activity, trackConst, roomid, bean, true);
    }

    public static void actionStart(Activity activity, String trackConst, String roomid, TtEnterRoomMessageModel.DBean bean, boolean join) {
        actionStart(activity, trackConst, roomid, bean, join, false);
    }

    public static void actionStart(Activity activity, String trackConst, String roomid, TtEnterRoomMessageModel.DBean bean, boolean join, boolean fromFloat) {
        activity.startActivity(new Intent(activity, LiveRoomActivity.class)
                .putExtra("roomId", roomid)
                .putExtra("bean", bean)
                .putExtra("trackConst", trackConst)
                .putExtra("join", join)
                .putExtra("fromFloat", fromFloat));
        EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Close_SetRoomMessageActivity, null));
    }


    public static void luncher(Activity activity, String roomid, TtEnterRoomMessageModel.DBean bean) {
        luncher(activity, roomid, bean, true);
    }

    public static void luncher(Activity activity, String roomid, TtEnterRoomMessageModel.DBean bean, boolean join) {
        luncher(activity, roomid, bean, join, false);
    }

    public static void luncher(Activity activity, String roomid, TtEnterRoomMessageModel.DBean bean, boolean join, boolean fromFloat) {
        activity.startActivity(new Intent(activity, LiveRoomActivity.class)
                .putExtra("roomId", roomid)
                .putExtra("bean", bean)
                .putExtra("join", join)
                .putExtra("fromFloat", fromFloat));
        EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Close_SetRoomMessageActivity, null));
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
//        setIntent(intent);
//        initViewPager();
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_live_home;
    }

    private SceneDelegateWrapper sceneDelegateWrapper;

    public @Nullable SceneDelegateWrapper getSceneDelegateWrapper(){
        return sceneDelegateWrapper;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        sceneDelegateWrapper = RootScene.Companion.bindActivity(this, R.id.scene_container);

        HnAppManager.getInstance().finishActivity(LiveRoomStartSetMessageActivity.class);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        TtZegoInit.getInstance().createVoiceAPI();
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
//        getWindow().addFlags(WindowManager.LayoutParams.FLAG_SECURE);

        liveMenuIcon = ContextCompat.getDrawable(this, R.drawable.icon_room_more_fun);
        closeIcon = ContextCompat.getDrawable(this, R.drawable.icon_close_live_room);

        setImmersionStatue();
        setSwipeBackEnable(false);
        setShowTitleBar(false);
        mShareAPI = UMShareAPI.get(this);
        mShareAction = new ShareAction(this);


        mRoomId = getIntent().getStringExtra("roomId");
        mIsJoin = getIntent().getBooleanExtra("join", true);
        mFromFloat = getIntent().getBooleanExtra("fromFloat", false);
        mRoomBean = getIntent().getParcelableExtra("bean");
        trackConst = getIntent().getStringExtra("trackConst");

        if (mRoomBean == null) {
            HnToastUtils.showBottomToast("系统开小差了，请稍后再试~");
            finish();
            return;
        }
        if (mIsJoin) {
            if (!TextUtils.isEmpty(trackConst)) {
                random = HnTracking.INSTANCE.getRandomStr();
                HnTracking.INSTANCE.onPageStart(trackConst, random);
            }
        }


        if (mIsJoin || mFromFloat) {
            if (mFromFloat) {
                HnWriteLogSDCard.writeLog(LiveRoomActivity.class.getSimpleName(), "小窗恢复重登Zego roomId=" + mRoomId, null);
            }
            TtZegoInit.getInstance().setLoginRoom(mRoomId, mRoomBean.getRoom_sound_effect_level());
        }

        if (mRoomBean != null && !TextUtils.isEmpty(mRoomBean.getOn_live_flg())) {
            isOnLive = "Y".equals(mRoomBean.getOn_live_flg());
        }

        initViewPager();
        initOther();
        initRank();

        mHostLocation = new int[2];
        mIvHost.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                mIvHost.getLocationOnScreen(mHostLocation);
                mIvHost.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });

        mLLHead.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                HnPrefUtils.setInt(HnConstants.Setting.ROOM_HEAD_HEIGHT, (mLLHead.getHeight()));
                topHeight = mLLHead.getHeight();
                if (mFragments.size() > 2) {
                    ((LiveRoomUserParentFragment) mFragments.get(0)).resetMarginTop(mLLHead.getHeight());
                    ((LiveRoomFragment) mFragments.get(1)).resetMarginTop(mLLHead.getHeight());
                    ((LiveRoomChatFragment) mFragments.get(2)).resetMarginTop(mLLHead.getHeight());
                }
                mLLHead.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });

//        for (int i = 0;i < 10;i++){
//            HnFansGroupEntity entity = new HnFansGroupEntity();
//            entity.setRoom_owner_user_id(mRoomBean.getRoom_owner_info().getUser_id());
//            entity.setUser_nickname(HnUserControl.getInstance().getUserName());
//            entity.setUser_avatar(HnUserControl.getInstance().getUserAvatar());
//            entity.setCurrent_level("55");
//            entity.setFans_num("253");
//            if (i % 2 == 0){
//                HnFansGroupJoinModel.DBean d = new HnFansGroupJoinModel.DBean();
//                d.setFans_number("123");
//                entity.setJoinModel(d);
//                entity.setMsg_type(HnConstants.RoomImMsg.FANS_GROUP_JOIN);
//            }else {
//                entity.setMsg_type(HnConstants.RoomImMsg.FANS_GROUP_LEVEL_UP);
//            }
//            playJoinSuccessAnim(entity);
//        }
    }

    private void initRank() {
        if (mRecyclerRank != null) {
            if (!TextUtils.isEmpty(mRoomBean.getWeek_rank_top_avatar()) && !mRoomBean.getWeek_rank_top_avatar().equals(mRecyclerRank.getData())) {
                List<String> list = Arrays.asList(mRoomBean.getWeek_rank_top_avatar().split(","));
                mRecyclerRank.setUrls(list);
            } else if (!TextUtils.isEmpty(mRecyclerRank.getData())) {
                mRecyclerRank.clearData();
            } else {
                mRecyclerRank.setUrls(new ArrayList<>());
            }
        }
    }

    public synchronized void updateRankRv(String mList) {
        if (mRecyclerRank == null || TextUtils.equals(mRecyclerRank.getData(), mList)) return;
        List<String> list = Arrays.asList(mList.split(","));
        mRecyclerRank.setUrls(list);
    }

    public synchronized void clearRankData() {
        mRecyclerRank.clearData();
    }

    public void showRankDialog() {
//        HnRoomRankActivity.luncher(mActivity, mRoomId);
        if (mRoomBean == null) return;
        HnLiveRoomRankDialog.newInstance(mRoomId, meIsHost())
                .show(getSupportFragmentManager(), "liveRoomRankDialog");
    }

    /**
     * 判断自己是不是主播
     */
    public boolean meIsHost() {
        if (mRoomBean != null) {
            if (mRoomBean.getRoom_owner_info() != null) {
                if (HnUserControl.getInstance().isMe(mRoomBean.getRoom_owner_info().getUser_id())) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * 房主默认上主持位
     */
    private void hostUpToSeat() {
        //掉线在进来，已经在主持位上
        if (mRoomBiz != null && meIsHost()) {
            mRoomBiz.setGoToHostSeat(mRoomId, new BaseRequestStateListener() {
                @Override
                public void requesting() {
                }

                @Override
                public void requestSuccess(String type, String response, Object obj) {
                    HnStringModel model = (HnStringModel) obj;

                    mRoomBean.getNew_room_seat_wait_count().setOrdinary(model.getD().getNew_wait_count().getOrdinary());
                    mRoomBean.setRoom_total_radio_guard(model.getD().getRoom_total_radio_guard());
                    if (mHostMessage == null) {
                        mHostMessage = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
                    }
                    mHostMessage.setRoom_seat_number(TtRoomConstans.HOST_SEAT_NUMBER + "");
                    mHostMessage.setUser_id(HnUserControl.getInstance().getUserId());
                    mHostMessage.setUser_avatar(HnUserControl.getInstance().getUserAvatar());
                    mHostMessage.setUser_nickname(HnUserControl.getInstance().getUserName());
                    mHostMessage.setRoom_seat_voice_flg("Y");
                    mHostMessage.setUser_avatar_frame(HnUserControl.getInstance().getUserInfo().getUser_avatar_frame());
                    mHostMessage.setUser_frame_source(HnUserControl.getInstance().getUserInfo().getUser_frame_source());
                    mHostMessage.setUser_sound_wave_source(HnUserControl.getInstance().getUserInfo().getUser_sound_wave_source());
                    setHostMessage(mHostMessage);
                    if (isOnLive) {
                        setUpMicSeat(0);
                    } else {
                        setMineMuteState(false);
                    }
                }

                @Override
                public void requestFail(String type, int code, String msg) {
                }
            });
        }
    }

    private void initViewPager() {
        if (mRoomBean == null) {
            finish();
            return;
        }
        mFragments.clear();
        if (TextUtils.isEmpty(mRoomId) || "0".equals(mRoomId)) {
            mRoomId = mRoomBean.getRoom_id();
        }
        mRoomBean.setFirstJoin(mIsJoin);

        mFragments.add(LiveRoomUserParentFragment.newInstance(mRoomId, mRoomBean));
        mFragments.add(LiveRoomFragment.newInstance(mRoomId, mRoomBean, mIsJoin, mFromFloat));
        mFragments.add(LiveRoomChatFragment.newInstance(mRoomId, mRoomBean, mIsJoin));


        mViewPager.setAdapter(new ViewPagerAdapter(getSupportFragmentManager()));
        mViewPager.setOffscreenPageLimit(3);
        setCurrentVpItem(1);

    }

    public void setCurrentVpItem(int position) {
        if (mViewPager != null) {
            mViewPager.setCurrentItem(position);
        }
    }

    @Override
    public void getInitData() {
        hostUpToSeat();
        initHostHeader();
        mRedpacketView = View.inflate(this, R.layout.layout_redpacket, null);
        mIvRedpacket = mRedpacketView.findViewById(R.id.mIvRedpacket);
        mTvRedpacketCount = mRedpacketView.findViewById(R.id.mTvRedpacketCount);
        mIvRedpacketAnim = mRedpacketView.findViewById(R.id.mIvRedpacketAnim);
        mIvRedpacket.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mFlRedPacket != null) {
                    mFlRedPacket.removeAllViews();
                    mFlRedPacket.setVisibility(View.GONE);
                }
                if (mTimeCount != null) {
                    mTimeCount.cancel();
                    mTimeCount = null;
                }
                getRedpacket();
            }
        });

        initSvgaAnim();
        setRoomMessage();
        if (mRoomBean != null) {
            updateCpInfo(mRoomBean.getLike_cp());
        }


        if (HnEmulatorCheckUtil.getSingleInstance().readSysProperty(this)) {
            HnPrefUtils.setBoolean(HnEmulatorCheckUtil.DEVICE_NOT_REAL, true);
        }

        if (mRoomBean != null && "0".equals(mRoomBean.getRand_reward_start_duration())) {
            startSvgaAnim();
        }
        if (mRoomBean != null) {
            setRoomBg(mRoomBean.getRoom_category(), mRoomBean.getRoom_background());
        }

//        initFreeHeartGift();
        initFreeFansGroupGift();

        if (mRoomBean != null) {
            if (!TextUtils.isEmpty(mRoomBean.getOn_live_flg())) {
                isOnLive = "Y".equals(mRoomBean.getOn_live_flg());
                hostIsOnLive(mRoomBean.getOn_live_flg());
                startLiveTimeCount();
            }
        }

        if (isOnLive && meIsHost()) {
            Hawk.put(HnConstants.Setting.IS_ON_LIVE, true);
        } else {
            setMineMuteState(false);
            Hawk.put(HnConstants.Setting.IS_ON_LIVE, false);
        }

        //我（不是主播）是否在麦上
        if (mRoomBean == null) return;
        if (mRoomBean.getRoom_seat() == null) return;
        for (int i = 0; i < mRoomBean.getRoom_seat().size(); i++) {
            TtEnterRoomMessageModel.DBean.RoomSeatBean roomSeatBean = mRoomBean.getRoom_seat().get(i);
            if (roomSeatBean == null) continue;
            if (TextUtils.isEmpty(roomSeatBean.getUser_id())) continue;
            if (HnUserControl.getInstance().isMe(roomSeatBean.getUser_id()) && !meIsHost()) {
                isMeOnSeat = true;
                break;
            }
        }
    }

    private void initFreeFansGroupGift() {
        mLlFansGroupGift.setOnFloatClickListener(new HnMoveLinerLayout.OnClickListener() {
            @Override
            public void onClick() {
                if (mCanGetFansGroupGift) {
                    getFreeFansGroupGift();
                } else {
                    HnToastUtils.showCenterToast("还没到达领取时间哦，再等等吧~");
                }
            }
        });
        if (mRoomBean != null) {
            startFansGroupCountDown(mRoomBean.getFans_group_gift_duration());
        }
    }

    private void initFreeHeartGift() {
        mLlFreeGift.setVisibility(View.VISIBLE);
        mLlFreeGift.setOnFloatClickListener(new HnMoveLinerLayout.OnClickListener() {
            @Override
            public void onClick() {
                if (mCanGetFreeGift) {
                    getFreeGift();
                } else {
                    HnToastUtils.showCenterToast("还没到达领取时间哦，再等等吧~");
                }
            }
        });
        if (mRoomBean != null) {
            startFreeGiftCountDown(mRoomBean.getHeart_gift_duration());
        }
    }

    //房主开始直播倒计时，与计时
    public void startLiveTimeCount() {
        if (mRoomBean == null) return;
        liveTime = mRoomBean.getLive_duration();
        if (meIsHost() && isOnLive) {
            startHostTimeCount();
            if (liveTime < 3) {//刚开播
                START_LIVE_COUNT_DOWN_TIME = liveTime;
                startLiveCountDown();
            } else {
                //重新进入 开麦
                if (getSupportFragmentManager().getFragments().size() > 0) {
                    if (getSupportFragmentManager().getFragments().get(1) instanceof LiveRoomFragment) {
                        ((LiveRoomFragment) getSupportFragmentManager().getFragments().get(1)).hostShouldOpenMic();
                    }
                }
            }
        }
    }


    public void setRoomCollect(String flg) {
        if (mRoomBean != null) mRoomBean.setCollect_flg(flg);
    }

    private long mClickShowGiftTime = 0;

    public void showGiftDialog(boolean mFreeGiftPacketPopShow) {
        if (isFinishing() || System.currentTimeMillis() - mClickShowGiftTime < 1200) {
            return;
        }
        mClickShowGiftTime = System.currentTimeMillis();
        HnGiftDialog.newInstance(mRoomId, null, null, null,
                ((LiveRoomFragment) mFragments.get(1)).getMicSeatUser(), HnGiftDialog.SendRoomMic, false, true,
                mRoomBean.getRed_envelope_flg(), mFreeGiftPacketPopShow)
                .show(getSupportFragmentManager(), "gift");
    }

    public void showGiftDialog(boolean mFreeGiftPacketPopShow, boolean showGuide) {
        if (isFinishing() || System.currentTimeMillis() - mClickShowGiftTime < 1200) {
            return;
        }
        mClickShowGiftTime = System.currentTimeMillis();
        HnGiftDialog.newInstance(mRoomId, null, null, null,
                ((LiveRoomFragment) mFragments.get(1)).getMicSeatUser(), HnGiftDialog.SendRoomMic, false, true,
                mRoomBean.getRed_envelope_flg(), mFreeGiftPacketPopShow, true).show(getSupportFragmentManager(), "gift");
    }


    public void clickKnown(View view) {
        if (mFragments.size() > 2 && mFragments.get(1) instanceof LiveRoomFragment) {
            ((LiveRoomFragment) mFragments.get(1)).removeGuide();
        }

    }

    /**
     * 0  成功  1断开  2重连中
     */
    public void setImConnectState(int state) {
        if (mIvImConnectState == null) return;
        runOnUiThread(() -> {
            if (mIvImConnectState == null) return;
            switch (state) {
                case 0:
                    mIvImConnectState.setSolid(0xff29EB80);
                    break;
                case 1:
                    mIvImConnectState.setSolid(0xffFF3737);
                    break;
                case 2:
                    mIvImConnectState.setSolid(0xffFFCE37);
                    break;
            }
        });

    }

    private HnLiveRoomHostDropPop mHostDisconnectPop;

    public void showHostDisConnectPop() {
        if (mHostDisconnectPop == null) {
            mHostDisconnectPop = new HnLiveRoomHostDropPop(this);
            mHostDisconnectPop.setOnItemClickListener(new HnLiveRoomHostDropPop.OnItemClickListener() {
                @Override
                public void itemClick(String name, String type) {

                }

                @Override
                public void dismissLis() {
                    mHandler.sendEmptyMessageDelayed(HOST_DISCONNECT_POP, HOST_DISCONNECT_POP_TIME);
                }
            });
        }
        mHostDisconnectPop.showUp(mIvHost, "主播掉线啦，亲亲耐心等待下哦~", false);
    }

    public void hideHostDisConnectPop() {
        if (mHostDisconnectPop != null) {
            if (mHostDisconnectPop.isShowing()) {
                mHostDisconnectPop.dismiss();
            }
        }
        if (mHandler != null) {
            if (mHandler.hasMessages(HOST_DISCONNECT_POP)) {
                mHandler.removeMessages(HOST_DISCONNECT_POP);
            }
        }
    }


    /**
     * 我是否在主持位
     *
     * @return
     */
    public boolean getMineIsHostSeat() {
        if (mMineSeatPosition == 0) return true;
        return false;
    }

    /**
     * 设置我的麦序
     *
     * @param position
     */
    public void setMineSeatPosition(int position) {
        this.mMineSeatPosition = position;
    }

    public int getMineSeatPosition() {
        return mMineSeatPosition;
    }

    public void setCompleteLeaveRoom(boolean completeLeaveRoom) {
        this.mCompleteLeaveRoom = completeLeaveRoom;
    }

    public void setRoomBg(String tip, int position) {
        if (mRoomBean != null) {
            mRoomBean.setRoom_category(tip);
            mRoomBean.setRoom_background(position);
            TtRoomConstans.setRoomBg(mIvRoomBg, mSVGARoomBg, mRoomBean.getRoom_background_img(), mRoomBean.getRoom_background_source());
        }
    }

    //自带背景
    public void updateRoomBg(String img, String svgaImg) {
        if (mRoomBean == null) return;
        mRoomBean.setRoom_background_img(img);
        mRoomBean.setRoom_background_source(svgaImg);
        setRoomBg(mRoomBean.getRoom_category(), mRoomBean.getRoom_background());
    }

    public void setRoomTitle(String titleName) {
        if (mTvName != null) {
            mTvName.setText(titleName);
            mTvName.setSelected(true);
        }
    }

    /**
     * 相亲成功动画
     *
     * @param bean
     */
    public void addRoomBlindSuccessAnim(HnBlindAnimBean bean) {
        if (mRoomBlindAnimManager == null) {
            mRoomBlindAnimManager = new TtRoomBlindAnimManager();
            mRoomBlindAnimLayout.setDanAction(mRoomBlindAnimManager);
            mRoomBlindAnimManager.addChannel(mRoomBlindAnimLayout);
        }
        mRoomBlindAnimManager.addDanmu(bean);
    }

    /**
     * 大礼物动画
     *
     * @param bean
     */
    public void addRoomBigAnim(HnBigGiftBean bean) {
        if (mBigGiftActionManager == null) {
            mBigGiftActionManager = new BigGiftActionManager();
            mBigGift.setCurrentRoomId(mRoomId);
            mBigGiftActionManager.addChannel(mBigGift);
        }
        mBigGiftActionManager.addDanmu(bean);
    }

    /**
     * 播放大礼物视频特效
     * 消息由该{@link BigGiftChannel}发出
     *
     * @param wrapper 数据包装
     */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void playRoomBigGiftVideoAnim(HnBigGiftVideoBeanWrapper wrapper) {
        if (wrapper == null) {
            return;
        }
        //不是同一个房间禁止操作
        if (!wrapper.getRoomId().equals(mRoomId)) {
            return;
        }
        if (wrapper.getBean() == null) {
            return;
        }
        if (wrapper.getStatus() == HnBigGiftVideoBeanWrapper.STATUS.START) {
            if (mRoomUiStopped || isFinishing() || isDestroyed() || mPlayerView == null) {
                return;
            }
            HnBigGiftBean mEntity = wrapper.getBean();
            // 居中（根据父布局按比例居中并全部显示，默认fitXY）
            mPlayerView.setScaleType(ScaleType.CENTER_CROP);
            mPlayerView.enableVersion1(true);
            switch (wrapper.getBean().getSingleDuration()){
                case 1:
                    mPlayerView.setVideoMode(Constant.VIDEO_MODE_SPLIT_HORIZONTAL);
                    break;
                case 2:
                    mPlayerView.setVideoMode(Constant.VIDEO_MODE_SPLIT_HORIZONTAL_REVERSE);
                    break;
                case 3:
                    mPlayerView.setVideoMode(Constant.VIDEO_MODE_SPLIT_VERTICAL);
                    break;
                case 4:
                    mPlayerView.setVideoMode(Constant.VIDEO_MODE_SPLIT_VERTICAL_REVERSE);
                    break;
            }
            // 注册动画监听
            mPlayerView.setAnimListener(new IAnimListener() {
                @Override
                public boolean onVideoConfigReady(@NonNull AnimConfig config) {
                    return true;
                }

                @Override
                public void onVideoStart() {

                }

                @Override
                public void onVideoRender(int frameIndex, @Nullable AnimConfig config) {

                }

                @Override
                public void onVideoComplete() {

                }

                @Override
                public void onVideoDestroy() {
                    HnLogUtils.d("Anim", " onVideoDestroy");
                    if (mEntity != null && !TextUtils.isEmpty(mEntity.getSvgaGiftCachePath())) {
                        File file = new File(mEntity.getSvgaGiftCachePath());
                        if (file.exists()) {
                            file.delete();
                            HnLogUtils.e("mp4文件删除");
                        }
                    }
                    if (!mRoomUiStopped && !isFinishing() && !isDestroyed()) {
                        EventBus.getDefault().post(new HnBigGiftVideoBeanWrapper(mEntity,
                                HnBigGiftVideoBeanWrapper.STATUS.END, wrapper.getRoomId(),
                                wrapper.getGeneration()));
                    }
                }

                @Override
                public void onFailed(int errorType, @Nullable String errorMsg) {
                    if (!mRoomUiStopped && !isFinishing() && !isDestroyed()) {
                        EventBus.getDefault().post(new HnBigGiftVideoBeanWrapper(mEntity,
                                HnBigGiftVideoBeanWrapper.STATUS.ERROR, wrapper.getRoomId(),
                                wrapper.getGeneration()));
                    }
                }
            });
            VAPLoadUtilKt.getVideoCache(mEntity.getBigGiftUrlMp4(), new Function1<VideoInfo, Unit>() {
                @Override
                public Unit invoke(VideoInfo videoInfo) {
                    runOnUiThread(() -> startRoomBigGiftVideo(videoInfo, mEntity, wrapper));
                    return null;
                }
            }, new Function0<Unit>() {
                @Override
                public Unit invoke() {
                    if (!mRoomUiStopped && !isFinishing() && !isDestroyed()) {
                        EventBus.getDefault().post(new HnBigGiftVideoBeanWrapper(mEntity,
                                HnBigGiftVideoBeanWrapper.STATUS.ERROR, wrapper.getRoomId(),
                                wrapper.getGeneration()));
                    }
                    return null;
                }
            });
        }
    }

    private void startRoomBigGiftVideo(VideoInfo videoInfo, HnBigGiftBean entity,
                                       HnBigGiftVideoBeanWrapper wrapper) {
        File videoFile = videoInfo == null ? null : videoInfo.getFile();
        if (mRoomUiStopped || isFinishing() || isDestroyed() || mPlayerView == null) {
            deleteRoomBigGiftVideo(videoFile);
            return;
        }
        if (videoFile == null || !videoFile.exists()) {
            EventBus.getDefault().post(new HnBigGiftVideoBeanWrapper(entity,
                    HnBigGiftVideoBeanWrapper.STATUS.ERROR, wrapper.getRoomId(),
                    wrapper.getGeneration()));
            return;
        }
        HnLogUtils.d("Anim", " animView.startPlay：" + videoFile.getAbsolutePath());
        entity.setSvgaGiftCachePath(videoFile.getAbsolutePath());
        mPlayerView.startPlay(videoFile);
    }

    private void stopRoomBigGiftVideo() {
        if (mBigGiftActionManager != null) {
            mBigGiftActionManager.clearAll();
        }
        if (mPlayerView != null) {
            mPlayerView.stopPlay();
        }
    }

    private void deleteRoomBigGiftVideo(File videoFile) {
        if (videoFile != null && videoFile.exists()) {
            videoFile.delete();
        }
    }

    /**
     * 进入房间座驾
     *
     * @param bean
     */
    public void addRoomEnterMount(HnBigGiftBean bean) {
        if (mRoomUiStopped) {
            return;
        }
        if (mMountManager == null) {
            mMountManager = new TtRoomMountManager(mFlMount, this);
        }
        mMountManager.addMount(bean);
    }

    public void setIdAdmin(boolean idAdmin) {
        mRoomBean.setUser_role_flg(idAdmin ? TtRoomConstans.ROOM_ROLE_ADMIN : TtRoomConstans.ROOM_ROLE_NORMAL);
        ((LiveRoomUserParentFragment) mFragments.get(0)).setIdAdmin(idAdmin);
    }

    /**
     * 是否显示特效
     *
     * @param show
     */
    public void showBigGift(boolean show) {
        if (isFinishing() || mBigGift == null) {
            mBigGift.setVisibility(show ? View.VISIBLE : View.GONE);
        }
        if (!show && mBigGiftActionManager != null) {
            mBigGiftActionManager.clearAll();
        }
        if (!show && mMountManager != null) {
            mMountManager.clear();
        }
    }


    private void setRoomMessage() {
        if (isFinishing() || mRoomBean == null || mRoomBean.getRoom_owner_info() == null) return;
        if (TextUtils.isEmpty(mRoomBean.getRoom_owner_info().getUser_nickname())) return;
        mTvName.setText( HnColorfulNicknameUtil.buildNickname(mRoomBean.getRoom_owner_info().getUser_nickname(), mRoomBean.getRoom_owner_info().getUser_colorful_nickname()));
        mTvName.setSelected(true);
        mTvRoomId.setText("" + mRoomBean.getRoom_number());
        setRoomTip();
        setRoomTitlePwdIcon(mRoomBean.getRoom_auth_flg());

    }

    private TtEnterRoomMessageModel.DBean getRoomBean() {
        return ((LiveRoomFragment) mFragments.get(1)).getRoomBean();
    }

    private void setRoomTip() {
    }

    public void setRoomTitlePwdIcon(String pwdFlg) {
        if ("Y".equals(pwdFlg))
            mTvName.setRightDrawable(R.drawable.icon_room_need_pwd);
        else
            mTvName.setRightDrawable(0);
    }

    /**
     * 修改房间类型
     *
     * @param roomChangeTip
     */
    public void setRoomChangeTip(String roomChangeTip) {
        if (isFinishing() || mRoomBean == null) return;
        mRoomBean.setRoom_category(roomChangeTip);
        setRoomTip();
    }

    /**
     * 修改房间在线人数
     *
     * @param num
     */
    public void changeRoomOnlineNum(int num) {
        try {
            mRoomBean.setRoom_online_count(num);
        } catch (Exception e) {
        }
    }

    public void changeRoomOnlineNum(String num) {
        try {
            mRoomBean.setRoom_online_count(Integer.parseInt(num));
        } catch (Exception e) {
        }
    }

    public boolean ismIsShutUp() {
        return mIsShutUp;
    }

    public void setmIsShutUp(boolean mIsShutUp) {
        this.mIsShutUp = mIsShutUp;
    }

    @OnClick({R.id.mIvMore, R.id.tvAttention, R.id.mRecyclerRank, R.id.ivBack, R.id.mIvCp})
    public void onViewClicked(View view) {
        if (!showCanClickTouch()) return;
        switch (view.getId()) {
            case R.id.mIvMore:
                if (mRoomBean == null) return;
                if (isOnLive) {
                    doShareAction();
                } else {
                    mRoomBiz.leaveRoom(mRoomId);
                }
                //结束直播
//                doLiveEnd();
                break;
            case R.id.tvAttention:
                if (TextUtils.isEmpty(followState)) {
                    return;
                }
                followHost();
                break;
            case R.id.mRecyclerRank:
                showRankDialog();
                break;
            case R.id.ivBack:
                if (meIsHost()) return;
                showDoing("", null);
                if (isOnLive) {
                    smallRoom();
                } else {
                    mRoomBiz.leaveRoom(mRoomId);
                }
                break;
            case R.id.mIvCp:
                if (mRoomBean == null) return;
                if (mRoomBean.getLike_cp() == null || TextUtils.isEmpty(mRoomBean.getLike_cp().getCp_user_id())) {
                    showCpDialog();
                } else {
                    if ("0".equals(mRoomBean.getLike_cp().getCp_user_id())) {
                        HnToastUtils.showBottomToast("TA是一位神秘人哦~");
                    } else {
                        ((LiveRoomFragment) mFragments.get(1)).showCpUserDialog(mRoomBean.getLike_cp().getCp_user_id());
                    }
                }
                break;

        }
    }

    private void showCpDialog() {
        LiveRoomCpNoUserDialog.newInstance()
                .show(getSupportFragmentManager(), "cpNoUserDialog");
    }

    private long mClickTime = 0;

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


    public void followHost() {
        showDoing("liveRoomFollow", null);
        HnUserControl.getInstance().setFollowState(mRoomBean.getRoom_owner_info().getUser_id(), followState, new HnUserControl.OnUserFollowListener() {
            @Override
            public void onSuccess(String uid, String state, Object obj) {
                done();
                if ("Y".equals(state)) {
                    changeFollowState(false);
                    followState = "N";

                } else {
                    changeFollowState(true);
                    followState = "Y";
                    mRoomBean.setUser_follow_flg(followState);
                }
                ((LiveRoomFragment) mFragments.get(1)).changeFollowStatus(followState);
                ((LiveRoomChatFragment) mFragments.get(2)).changeFollowStatus(followState);
            }

            @Override
            public void onError(int errCode, String msg) {
                done();
            }
        });
    }

    private void doLiveEnd() {
        CommDialog.newInstance(this)
                .setContent("确定要结束直播吗？")
                .setCancleShow(true)
                .setClickTwoListener(new CommDialog.TwoSelDialog() {
                    @Override
                    public void leftClick() {

                    }

                    @Override
                    public void rightClick() {
                        showDoing("endLiveDoing", null);
                        if (mRoomBiz == null) return;
                        mRoomBiz.endLive();
                    }
                })
                .show();
    }

    private void showEndLiveDialog(HnLiveRoomEndModel.DBean model) {
        LiveRoomEndLiveDialog.newInstance(mShareAction, mRoomId, mRoomBean.getShare(), model, mHostMessage.getUser_avatar(), mHostMessage.getUser_frame_source(), mHostMessage.getUser_nickname())
                .setOnCloseListener(new LiveRoomEndLiveDialog.OnCloseListener() {
                    @Override
                    public void close() {

                    }

                    @Override
                    public void dismiss() {
                        mRoomBiz.leaveRoom(mRoomId);
                    }
                })
                .show(getSupportFragmentManager(), "liveEnd");
    }

    //分享
    private void doShareAction() {
        HnLiveRoomShareAndOtherDialog.newInstance(mShareAction, mRoomId, mRoomBean.getRoom_owner_info().getUser_nickname(), mRoomBean.getUser_role_flg(), mRoomBean.getShare(), meIsHost(), isOnLive)
                .setOnLeaveRoomListener(new HnLiveRoomShareAndOtherDialog.OnLeaveRoomListener() {
                    @Override
                    public void sealRoom() {
                        HnRoomSealRoomDialog.newInstance(mRoomId).show(getSupportFragmentManager(), "seal");
                    }

                    @Override
                    public void violationPrompt() {
                        HnRoomSuperHintInputDialog.newInstance(true, "", mRoomId, "").show(getSupportFragmentManager());

                    }

                    @Override
                    public void endLive() {
                        doLiveEnd();
                    }

                    @Override
                    public void exitRoom() {
                        CommDialog.newInstance(LiveRoomActivity.this)
                                .setContent("确认退出直播间吗？")
                                .setLeftText("取消")
                                .setRightText("确定")
                                .setClickListen(new CommDialog.TwoSelDialog() {
                                    @Override
                                    public void leftClick() {
                                    }

                                    @Override
                                    public void rightClick() {
                                        mRoomBiz.leaveRoom(mRoomId);
                                    }
                                })
                                .show();
                    }

                    @Override
                    public void suspendHint() {
                        if (!isFinishing() && mRoomBean != null && mRoomBean.getRoom_owner_info() != null) {
                            CommDialog
                                    .newInstance(LiveRoomActivity.this)
                                    .setContent("是否提醒挂播行为？")
                                    .setClickListen(new CommDialog.TwoSelDialog() {
                                        @Override
                                        public void leftClick() {
                                        }

                                        @Override
                                        public void rightClick() {
                                            if (mRoomBiz != null) {
                                                mRoomBiz.sendSuspendNotify(mRoomBean.getRoom_owner_info().getUser_id());
                                            }
                                        }
                                    })
                                    .show();
                        }
                    }
                }).show(getSupportFragmentManager(), "shareAndOther");
    }

    private void leaveActivityRoom() {
        if (isFinishing()) return;
        setCompleteLeaveRoom(true);
        ((LiveRoomFragment) mFragments.get(1)).setUserLeaveChannel();
        if (HnAppManager.getInstance().getActivity(HnMainActivity.class) == null) {
            openActivity(HnMainActivity.class);
        }
        finish();
    }

    public void smallRoom() {
        setCompleteLeaveRoom(false);
        showFloatView(true);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        //将数据返给SDK处理
        UMShareAPI.get(this).onActivityResult(requestCode, resultCode, data);
    }


    @Override
    protected void onStart() {
        super.onStart();
    }

    @Override
    protected void onStop() {
        mRoomUiStopped = true;
        if (mMountManager != null) {
            mMountManager.onHostStop();
        }
        if (getWindow() != null) {
            mSvgaLifecycleController.pauseRunningAnimations(getWindow().getDecorView());
        }
        super.onStop();
    }

    @Override
    protected void onResume() {
        super.onResume();

        mRoomUiStopped = false;
        AvatarFrameLoader.getInstance().onRoomForeground();
        if (getWindow() != null) {
            HnHeadWearContainerView.resumeViewsOnRoomForeground(getWindow().getDecorView());
        }
        if (mMountManager != null) {
            mMountManager.onHostResume();
        }
        closeFloatView();
        if (mSvgaAnimPause && mSVGARoomBg != null && mSVGARoomBg.getVisibility() == View.VISIBLE) {
            mSvgaAnimPause = false;
            mSVGARoomBg.startAnimation();
        }
        if (mRoomBean != null) {
            Hawk.put(HnConstants.Setting.ROOM_NOW_BEAN, new HnRoomFloatBean(mRoomId, HnRoomFloatBean.ROOM_Type_Party));
        }
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            mSvgaLifecycleController.resumeAnimations();
            if (getWindow() != null) {
                HnHeadWearContainerView.resumeViewsOnRoomForeground(getWindow().getDecorView());
            }
        }
    }

    @Override
    protected void onPause() {
        mRoomUiStopped = true;
        stopRoomBigGiftVideo();
        super.onPause();
//        if (!TextUtils.isEmpty(trackConst)){
//            HnTracking.INSTANCE.onPageEnd(trackConst,random);
//        }

        if (isFinishing()) {
            onStopEvent();
            onDestroyEvent();
        } else {
            showFloatView(false);
            if (!isOnLive) {
                liveTime = 0;
            }
        }
    }

    private void onStopEvent() {
        if (mSVGARoomBg != null && mSVGARoomBg.getVisibility() == View.VISIBLE) {
            mSvgaAnimPause = true;
            mSVGARoomBg.stopAnimation();
        }
    }

    @Override
    protected void onDestroy() {
        onDestroyEvent();
        if (mBigGift != null) mBigGift.unregisterEventBus();
        mHandler.removeCallbacksAndMessages(null);
        stopRoomBigGiftVideo();
        mSvgaLifecycleController.release();
        super.onDestroy();
        if (mIvRoomBg != null) {
            mIvRoomBg.setImageDrawable(null);
        }
        if (mSVGARoomBg != null && mSVGARoomBg.getVisibility() == View.VISIBLE) {
            mSVGARoomBg.stopAnimation(true);
            mSVGARoomBg.clearAnimation();
        }
    }

    private boolean mRoomResourcesReleased;

    private void onDestroyEvent() {
        if (mRoomResourcesReleased) return;
        mRoomResourcesReleased = true;
        if (EventBus.getDefault().isRegistered(this)) EventBus.getDefault().unregister(this);

        closeHostObservable();
        closeHeartBeatObservable();
        closeFansGroupCountDown();
        closeFreeGiftCountDown();
        if (mAnimation != null) mAnimation.cancel();
        if (mIvFreeGiftAnim != null) mIvFreeGiftAnim.clearAnimation();

        if (mTimeCount != null) {
            mTimeCount.cancel();
            mTimeCount = null;
        }

        if (mSVGARedPacket != null) {
            mSVGARedPacket.stopAnimation(true);
            mSVGARedPacket.clearAnimation();
        }
        if (mRoomBlindAnimManager != null) {
            mRoomBlindAnimManager.clearAll();
            mRoomBlindAnimManager = null;
        }
        if (mBigGiftActionManager != null) {
            mBigGiftActionManager.clearAll(true);
            mBigGiftActionManager = null;
        }
        try {
            if (mMountManager != null) {
                mMountManager.clearAllData();
                mMountManager = null;
            }
        } catch (Exception e) {
        }
        try {
            if (mFansGroupManager != null) {
                mFansGroupManager.clearAllData();
                mFansGroupManager = null;
            }
        } catch (Exception e) {
        }
        if (mCompleteLeaveRoom) {
            FloatingView.clearFloatData();
        }
    }

    private void closeFloatView() {
        FloatingView.clearFloatData();
        startHeartBeat();
        FloatingView.get().remove();
    }

    private void showFloatView(boolean isFinish) {
        if (!mCompleteLeaveRoom && !Hawk.contains(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN)) {
            HnRoomFloatBean bean = new HnRoomFloatBean(mRoomId, mRoomBean.getRoom_cover(), HnRoomFloatBean.ROOM_Type_Party, mRoomBean.getUser_role_flg());
            bean.setHostIsLive(isOnLive && meIsHost());
            FloatingView.setFloatData(bean);
            closeHeartBeatObservable();
            FloatingView.get().add(mRoomId);
            FloatingView.get().setData(bean);
            if (isFinish) {
                if (mFragments.size() > 1 && mFragments.get(1) instanceof LiveRoomFragment) {
                    ((LiveRoomFragment) mFragments.get(1)).finishAddPublicChatData();
                }
                if (HnAppManager.getInstance().getActivity(HnMainActivity.class) == null) {
                    openActivity(HnMainActivity.class);
                }
                finish();
            }
        }
    }

    private void showLiveEndConfirmDialog() {
        CommDialog.newInstance(this)
                .setContent("您当前正在直播\n是否立即结束直播？")
                .setLeftText("取消")
                .setRightText("确定")
                .setClickTwoListener(new CommDialog.TwoSelDialog() {
                    @Override
                    public void leftClick() {
                    }

                    @Override
                    public void rightClick() {
                        mRoomBiz.endLive();
                    }
                })
                .show();
    }

    public void startHostTimeCount() {
        if (mHostObservable != null) {
            mHostObservable.dispose();
        }

        //总时间 7天
        mHostObservable = Observable.interval(0, 1000, TimeUnit.MILLISECONDS)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(new Consumer<Long>() {
                    @Override
                    public void accept(Long aLong) throws Exception {
                        if (isFinishing()) return;
                        if (tvLiveTotalTime == null) return;

                        tvLiveTotalTime.setText("直播中：" + DateUtils.secondToTimeType(aLong + liveTime));
                    }
                });
    }

    public void closeHostObservable() {
        if (mHostObservable != null) {
            mHostObservable.dispose();
        }
    }

    /**
     * 定时器：用于计算直播间的时间
     */
    public void startHeartBeat() {
        mHeartIsSmooth = true;
        if (mChatObservable != null) mChatObservable.dispose();
        mChatObservable = Observable.interval(5, 10, TimeUnit.SECONDS)
                .subscribeOn(Schedulers.io())
                .subscribe(aLong -> {
                    if (isFinishing()) return;
                    HnWriteLogSDCard.writeLog(TAG, "直播房心跳：" + aLong, null);
                    if (WebSocketHandler.getInstance().haveWebSocket()) {
                        if (mGson == null) {
                            mGson = new Gson();
                        }
                        WebSocketHandler.getInstance().sendRoomHeart("直播房心跳", mGson.toJson(new WebSocketSendModel(WebSocketCodeAndType.getInstance().TYPE_Room_Heart, new WebSocketSendModel.PBean(mRoomId))), aLong < 3);
                        return;
                    }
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
        OkGo.getInstance().cancelTag(TAG);
    }


    int temp = 2;
    private boolean mHeartIsSmooth = true;//心跳是否顺畅

    private void heartBeat() {
        if (!mHeartIsSmooth) return;
        mHeartIsSmooth = false;
        OkGo.getInstance().cancelTag(TAG);
        OkGo.<HnRoomHeartBeatModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_HEARTBEAT))
                .params("room_id", mRoomId)
                .retryCount(0)
                .tag(TAG)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomHeartBeatModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomHeartBeatModel model, String response) {
                        mHeartIsSmooth = true;
                        HnLogUtils.e("heartBeat", "个播房success");

                        if (model != null) {
                            if (model.getD() != null) {
                                model.getD().setRoom_id(mRoomId);
                            }
                            if(!model.getT().isEmpty()){
                                long curTime = System.currentTimeMillis()/1000;
                                long serverTime = Long.parseLong(model.getT());
                                long calibrationTime = serverTime - curTime;
                                HnPrefUtils.setLongAsync(HnConstants.CALIBRATIONTIME, calibrationTime);
                            }
                            HnRoomHeartBeatModel.DBean data = model.getD();
                            if (data != null) {
                                runOnUiThread(() -> heartBeatSuccess(data));
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        HnLogUtils.e("heartBeat", "个播房fail");
                        mHeartIsSmooth = true;
                    }
                });
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void heartBeatSuccess(HnRoomHeartBeatModel.DBean model) {
        if (model == null || !mRoomId.equals(model.getRoom_id())) return;
        if (HnUserControl.getInstance().isImNotLogin()) {
            setImConnectState(2);
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Room_Heart_Reconnect_IM, mRoomId));
        }
        if (meIsHost()) {
            isHostCharmUpLevel(model.getCan_use_seat_count());
        }
        mCanGetFreeGift = "Y".equals(model.getHeart_gift_flg());
        if (!TextUtils.isEmpty(model.getOn_live_flg())) {
            hostIsOnLive(model.getOn_live_flg());
        }
        //粉丝团免费礼物
        if (TextUtils.isEmpty(model.getFans_group_gift_flg())) {
            //不是粉丝团成员
            setFreeFansGroupGiftVisible(false);
        } else {
            mCanGetFansGroupGift = "Y".equals(model.getFans_group_gift_flg());
            setFreeFansGroupGiftVisible(true);
        }

        if (!TextUtils.isEmpty(model.getLive_hot_rank())) {
            if (mFragments.size() > 1) {
                ((LiveRoomFragment) mFragments.get(1)).setRoomCoinRank(model.getLive_hot_rank());
            }
        }
    }

    //主播可用麦位数是否增加
    private void isHostCharmUpLevel(String can_use_seat_count) {
        if (!TextUtils.isEmpty(can_use_seat_count) && !TextUtils.isEmpty(this.can_use_seat_count)) {
            if (!this.can_use_seat_count.equals(can_use_seat_count)) {
                if (getSupportFragmentManager().getFragments().size() > 1) {
                    if (mFragments.size() > 1 && mFragments.get(1) instanceof LiveRoomFragment) {
                        ((LiveRoomFragment) mFragments.get(1)).addHostCanUseSeatNum(can_use_seat_count);
                    }
                }
            }
        }
    }

    public void updateCpInfo(TtEnterRoomMessageModel.DBean.LikeCpBean like_cp) {
        if (like_cp == null) return;
        mRoomBean.setLike_cp(like_cp);
//        if (mRoomBean == null) {
//            ivCpBorder.setImageDrawable(ContextCompat.getDrawable(this,R.drawable.icon_cp_border_small));
//            return;
//        }
//        if (mRoomBean.getLike_cp() == null) {
//            ivCpBorder.setImageDrawable(ContextCompat.getDrawable(this,R.drawable.icon_cp_border_small));
//            return;
//        }
//        if (TextUtils.isEmpty(mRoomBean.getLike_cp().getCp_user_avatar()) || TextUtils.isEmpty(mRoomBean.getLike_cp().getCp_user_id())) {
//            ivCpBorder.setImageDrawable(ContextCompat.getDrawable(this,R.drawable.icon_cp_border_small));
//            return;
//        }
//        FrescoExtKt.setControllerDefUrl(mIvCp, mRoomBean.getLike_cp().getCp_user_avatar());
//        ivCpBorder.setImageDrawable(ContextCompat.getDrawable(this,R.drawable.icon_have_cp_border_small));
    }

    public void hostIsOnLive(String on_live_flg) {
        if (isFinishing() || ivBack == null) return;
        if ("N".equals(on_live_flg)) {
            isOnLive = false;
            setUnOnliveUI();
        } else {
            isOnLive = true;
            setOnLiveUI();
            if (meIsHost() && isOnLive) {
                ivBack.setVisibility(View.GONE);
            } else {
                ivBack.setVisibility(View.VISIBLE);
            }

        }
        if (getSupportFragmentManager() != null) {
            if (mFragments.size() > 1) {
                if (mFragments.get(1) instanceof LiveRoomFragment) {
                    ((LiveRoomFragment) mFragments.get(1)).changeOnLiveStatus(isOnLive);
                }
            }
        }
    }

    //开播显示的UI
    private void setOnLiveUI() {
        if (meIsHost()) {
            //自己是主播
            if (tvAttention.getVisibility() == View.VISIBLE) {
                tvAttention.setVisibility(View.GONE);
            }
        } else {
            tvLiveTotalTime.setText("直播中");
            if ("Y".equals(followState)) {
                if (tvAttention.getVisibility() == View.VISIBLE) {
                    tvAttention.setVisibility(View.GONE);
                }
            } else {
                if (tvAttention.getVisibility() == View.GONE) {
                    tvAttention.setVisibility(View.VISIBLE);
                }
            }
            if (meIsHost() && isOnLive) {
                ivBack.setVisibility(View.INVISIBLE);
            } else {
                ivBack.setVisibility(View.VISIBLE);
            }

        }

        if (mRecyclerRank.getVisibility() == View.GONE) {
            mRecyclerRank.setVisibility(View.VISIBLE);
        }
        if (mIvMore != null && liveMenuIcon != null) {
            mIvMore.setImageDrawable(liveMenuIcon);
        }
    }

    //没开播显示
    private void setUnOnliveUI() {
        tvLiveTotalTime.setText("未开播");
        if (meIsHost()) {
            if (tvAttention.getVisibility() == View.VISIBLE) {
                tvAttention.setVisibility(View.GONE);
            }
        } else {
            if ("Y".equals(followState)) {
                if (tvAttention.getVisibility() == View.VISIBLE) {
                    tvAttention.setVisibility(View.GONE);
                }
            } else {
                if (tvAttention.getVisibility() == View.GONE) {
                    tvAttention.setVisibility(View.VISIBLE);
                }
            }
            ivBack.setVisibility(View.GONE);
        }

        if (mRecyclerRank.getVisibility() == View.VISIBLE) {
            mRecyclerRank.setVisibility(View.GONE);
        }
        if (closeIcon != null && mIvMore != null) {
            mIvMore.setImageDrawable(closeIcon);
        }
    }

    public boolean isHostOnLive() {
        return isOnLive;
    }

    class ViewPagerAdapter extends FragmentPagerAdapter {
        public ViewPagerAdapter(FragmentManager fm) {
            super(fm);
        }

        @Override
        public Fragment getItem(int position) {
            return mFragments.get(position);
        }

        @Override
        public int getCount() {
            return 3;
        }
    }

    @Override
    public void onBackPressed() {
        if (sceneDelegateWrapper != null) {
            if (sceneDelegateWrapper.onBackPressed()) {
                return;
            }
        }
        showFloatView(true);
//        super.onBackPressed();
    }

    //##################################################################   红包 #####################################################################

    /**
     * 倒计时
     */
    class TimeCount extends MyCountDownTimer {
        public TimeCount(long millisInFuture) {
            super(millisInFuture, 1000);
        }

        @Override
        public void onTick(long millisUntilFinished) {//计时过程
            if (mTvRedpacketCount != null)
                mTvRedpacketCount.setText(millisUntilFinished / 1000 + "s 后消失");
        }

        @Override
        public void onFinish() {//计时完毕
            if (isFinishing()) return;
            if (mSVGARedPacket != null) {
                mSVGARedPacket.setVisibility(View.GONE);
                mSVGARedPacket.stopAnimation(true);
                mSVGARedPacket.clearAnimation();
            }
            if (mFlRedPacket != null) {
                mFlRedPacket.removeAllViews();
                mFlRedPacket.setVisibility(View.GONE);
            }
        }
    }

    private void initSvgaAnim() {
        mSVGARedPacket.setCallback(new SVGACallback() {
            @Override
            public void onPause() {
            }

            @Override
            public void onFinished() {
                redpacketAnimFinish();
            }

            @Override
            public void onRepeat() {
            }

            @Override
            public void onStep(int i, double v) {
            }
        });
    }

    private void startSvgaAnim() {
        if (mSVGARedPacket != null) {
            mSVGARedPacket.stopAnimation(true);
            mSVGARedPacket.clearAnimation();
        }

        if (!TextUtils.isEmpty(mRoomBean.getRand_reward_id())
                && !"0".equals(mRoomBean.getRand_reward_id())
                && mSVGARedPacket != null) {
            mSVGARedPacket.setVisibility(View.VISIBLE);
            mFlRedPacket.removeAllViews();
            SVGAUtilKt.loadSVGAFromAssets(mSVGARedPacket, "redpacket.svga", new Function1<SVGAVideoEntity, Unit>() {
                @Override
                public Unit invoke(SVGAVideoEntity videoItem) {
                    if (isFinishing() || mSVGARedPacket == null) return null;
                    mSVGARedPacket.setVideoItem(videoItem);
                    mSVGARedPacket.startAnimation();
                    return null;
                }
            }, () -> {
                redpacketAnimFinish();
                return null;
            });
        } else {
            if (mSVGARedPacket != null) {
                mSVGARedPacket.setVisibility(View.GONE);
            }
            mFlRedPacket.removeAllViews();
            mFlRedPacket.setVisibility(View.GONE);
        }
    }


    private void redpacketAnimFinish() {
        if (isFinishing()) return;
        if (mSVGARedPacket != null) {
            mSVGARedPacket.setVisibility(View.GONE);
            mSVGARedPacket.stopAnimation(true);
            mSVGARedPacket.clearAnimation();
        }
        if (mFlRedPacket == null) return;

        if (mRandom == null) mRandom = new Random();
        //随机生成一个屏内的位置来显示
        mRedpacketView.setX(mRandom.nextInt((HnDimenUtil.getScreenWidth(this) - HnDimenUtil.dp2px(this, 140))));
        mRedpacketView.setY(mRandom.nextInt((HnDimenUtil.getScreenHeight(this) - HnDimenUtil.dp2px(this, 140))));
        FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(HnDimenUtil.dp2px(this, 140), HnDimenUtil.dp2px(this, 140));
        mFlRedPacket.addView(mRedpacketView, lp);
        startRedpacketAnim();
        try {
            if (TextUtils.isEmpty(mRoomBean.getRand_reward_end_duration())
                    || Integer.parseInt(mRoomBean.getRand_reward_end_duration()) < 10
                    || Integer.parseInt(mRoomBean.getRand_reward_end_duration()) > 200) {
                initCountDownTimer(100);
            } else {
                initCountDownTimer(Integer.parseInt(mRoomBean.getRand_reward_end_duration()));
            }
        } catch (Exception e) {
            initCountDownTimer(100);
        }
    }


    private void startRedpacketAnim() {
        if (mIvRedpacketAnim == null) return;
        if (mRotateAnim == null) {
            mRotateAnim = new RotateAnimation(0f, 360f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.5f);
            mRotateAnim.setFillAfter(true); // 设置保持动画最后的状态
            mRotateAnim.setDuration(2000); // 设置动画时间
            mRotateAnim.setRepeatCount(-1);
            mRotateAnim.setInterpolator(new LinearInterpolator()); // 设置插入器
        }
        mIvRedpacketAnim.startAnimation(mRotateAnim);
    }

    public void setRoomRedpacketId(String redpacketId, int endDuration) {
        if (isFinishing() || mRoomBean == null) return;
        mRoomBean.setRand_reward_id(redpacketId);
        mRoomBean.setRand_reward_end_duration(endDuration + "");
        startSvgaAnim();
    }


    private void initCountDownTimer(int time) {
        time = time * 1000;
        if (mTimeCount != null) {
            mTimeCount.cancel();
            mTimeCount = null;
        }
        mFlRedPacket.setVisibility(View.VISIBLE);
        mTimeCount = new TimeCount(time);
        mTimeCount.start();
    }

    private void getRedpacket() {
        if (mRoomBean == null) return;
        OkGo.<HnGetRedpacketModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_RANDREWARD_GETREWARD))
                .params("room_id", mRoomId)
                .params("rand_reward_id", mRoomBean.getRand_reward_id())
                .execute(new JsonCallback<HnGetRedpacketModel>() {
                    @Override
                    public void onRequestSuccess(HnGetRedpacketModel model, String response) {
                        if (isFinishing()) return;
                        EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Rand_Reward_Click, null));
                        if (model.getD() != null)
                            HnRoomRedpacketOpenSuccessDialog.getInstance(model.getD()).show(getSupportFragmentManager(), "redpacketOpenSuccess");
                        else
                            HnRoomRedpacketOpenFailDialog.getInstance().show(getSupportFragmentManager(), "redpacketOpenFail");
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Rand_Reward_Click, null));
                        HnRoomRedpacketOpenFailDialog.getInstance().show(getSupportFragmentManager(), "redpacketOpenFail");
                    }
                });
    }

    //获取粉丝团免费礼物
    private void getFreeFansGroupGift() {
        HnHashMap map = new HnHashMap();
        map.put("room_id", mRoomId);
        map.put("get_type", "fans_group");
        OkGo.<HnRoomHeartBeatModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_GETHEARTGIFT))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomHeartBeatModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomHeartBeatModel model, String response) {
                        if (isFinishing()) return;
                        HnToastUtils.showCenterToast("领取成功");
                        mCanGetFansGroupGift = false;
                        startFansGroupCountDown(model.getD().getHeart_gift_duration());
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        HnToastUtils.showCenterToast(msg);
                    }
                });
    }

    private void getFreeGift() {
        HnHashMap map = new HnHashMap();
        map.put("room_id", mRoomId);
        OkGo.<HnRoomHeartBeatModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_GETHEARTGIFT))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomHeartBeatModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomHeartBeatModel model, String response) {
                        if (isFinishing()) return;
                        HnToastUtils.showCenterToast("领取成功");
                        mCanGetFreeGift = false;
                        if (mAnimation != null) mAnimation.cancel();
                        mIvFreeGiftAnim.animate().rotation(0).setDuration(60).start();
                        startFreeGiftCountDown(model.getD().getHeart_gift_duration());
                        if (!Hawk.contains("freeGiftGet") || !Hawk.get("freeGiftGet", false)) {
                            Hawk.put("freeGiftGet", true);
                            ((LiveRoomFragment) mFragments.get(1)).showFreeGiftPacketPop();
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        HnToastUtils.showCenterToast(msg);
                    }
                });
    }

    private Disposable mFreeGiftObservable;


    private void startFreeGiftCountDown(int time) {
        if (mFreeGiftObservable != null) mFreeGiftObservable.dispose();
        if (time <= 0) {
            canGiveFreeGift();
            return;
        } else {
            mIvFreeGiftAnim.setImageResource(R.drawable.anim_room_free_gift);
            ((AnimationDrawable) mIvFreeGiftAnim.getDrawable()).start();
        }
        mFreeGiftObservable = Observable.interval(0L, 1L, TimeUnit.SECONDS)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(aLong -> {
                    if (isFinishing()) return;
                    if ((time - aLong) <= 0) {
                        mCanGetFreeGift = true;
                        canGiveFreeGift();
                    } else {
                        mTvFreeGiftTime.setText(HnDateUtils.getMinute((time - aLong)));
                    }
                });
    }

    private void canGiveFreeGift() {
        if (isFinishing() || mTvFreeGiftTime == null) return;
        closeFreeGiftCountDown();
        mTvFreeGiftTime.setText("可领取");
        mIvFreeGiftAnim.setImageResource(R.drawable.icon_room_free_gift);
        if (mAnimation == null) {
            startShakeByPropertyAnim(mIvFreeGiftAnim);
        }
        mAnimation.start();
    }

    private void canGiveFansGroupGift() {
        if (isFinishing() || mTvFreeGiftTime == null) return;
        closeFansGroupCountDown();
        mTvFansGroupTime.setText("可领取");
    }

    private void closeFreeGiftCountDown() {
        if (mFreeGiftObservable != null) {
            mFreeGiftObservable.dispose();
        }
    }

    private void closeFansGroupCountDown() {
        if (mFreeFansGroupObservable != null) {
            mFreeFansGroupObservable.dispose();
        }
    }

    private ObjectAnimator mAnimation;

    private void startShakeByPropertyAnim(View view) {
        if (view == null) {
            return;
        }
        //先往左再往右
        PropertyValuesHolder rotateValuesHolder = PropertyValuesHolder.ofKeyframe(View.ROTATION,
                Keyframe.ofFloat(0f, 0f),
                Keyframe.ofFloat(0.1f, -10),
                Keyframe.ofFloat(0.2f, 10),
                Keyframe.ofFloat(0.3f, -10),
                Keyframe.ofFloat(0.4f, 10),
                Keyframe.ofFloat(0.5f, -10),
                Keyframe.ofFloat(0.6f, 10),
                Keyframe.ofFloat(0.7f, -10),
                Keyframe.ofFloat(0.8f, 10),
                Keyframe.ofFloat(0.9f, -10),
                Keyframe.ofFloat(1.0f, 0f)
        );

        mAnimation = ObjectAnimator.ofPropertyValuesHolder(view, rotateValuesHolder);
        mAnimation.setDuration(3000);
        mAnimation.setRepeatCount(ValueAnimator.INFINITE);
    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing()) return;
        done();
        if (mRoomBiz.RoomSendSuspendNotify.equals(type)) {
            HnToastUtils.showBottomToast("提醒成功");
        } else if (mRoomBiz.LiveRoomGotoHostSeat.equals(type)) {

        } else if (mRoomBiz.LiveRoomEnd.equals(type)) {
            /**
             * 结束直播
             */
            HnLiveRoomEndModel model = (HnLiveRoomEndModel) obj;
            if (isFinishing()) return;
            setCompleteLeaveRoom(true);
            ((LiveRoomFragment) mFragments.get(1)).setUserLeaveChannel();
            if (model != null) {
                //弹出主播结束直播弹窗
                Hawk.put(HnConstants.Setting.IS_ON_LIVE, false);
                isOnLive = false;
                showEndLiveDialog(model.getD());
            }
            if (mFragments.size() > 1) {
                ((LiveRoomFragment) mFragments.get(1)).setIvMicGone();
            }
        } else if (mRoomBiz.LiveRoomLeaveRoom.equals(type)) {
            /**
             * 退出直播间
             */
            HnRoomExitModel model = (HnRoomExitModel) obj;
            leaveActivityRoom();
            if (model == null) return;
            if (model.getD() == null || TextUtils.isEmpty(model.getD().getRoom_id()) || !"Y".equals(model.getD().getIs_notify()))
                return;
            HnRoomExitCollectActivity.luncher(LiveRoomActivity.this, model.getD().getRoom_id(), model.getD().getRoom_name(), model.getD().getRoom_cover());
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing()) return;
        done();
        if (mRoomBiz.LiveRoomEnd.equals(type)) {
            HnToastUtils.showCenterToast(msg);
        } else if (mRoomBiz.LiveRoomLeaveRoom.equals(type)) {
            HnToastUtils.showBottomToast(msg);
        } else if (mRoomBiz.RoomSendSuspendNotify.equals(type)) {
            if (!TextUtils.isEmpty(msg)) {
                HnToastUtils.showBottomToast(msg);
            }
        }
    }


    //***************************************  主播头像  ************************************//
    /**
     * 主持位信息
     */
    private TtEnterRoomMessageModel.DBean.RoomSeatBean mHostMessage;
    /**
     * 我的麦被服务器关闭  ，自己不能打开
     */
    private boolean MINE_MIC_SERVER_OPEN = true;
    /**
     * 如果我上麦 是否开启麦声
     */
    private boolean MINE_MIC_OPEN = false;
    private CountDownTimer mHostCountDownTimer;
    private final int CANCLE_HOST_COUNTDOWN_TIMER = 0x0010021;//清除主持定时
    private final int LIVE_START_COUNT_DOWN = 0x0010030;//开始直播321
    private final int HOST_DISCONNECT_POP = 0x0010031;//主播掉线弹窗
    private final int HOST_DISCONNECT_POP_TIME = 5 * 1000;//主播掉线弹窗每隔多久谈一次

    private long START_LIVE_COUNT_DOWN_TIME = 3;//倒计时
    private long mRecommendRoomTime = 0;


    @SuppressLint("HandlerLeak")
    private Handler mHandler = new Handler() {
        @Override
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            if (isFinishing()) return;
            switch (msg.what) {
                case CANCLE_HOST_COUNTDOWN_TIMER:
                    if (mHostCountDownTimer != null) mHostCountDownTimer.cancel();
                    break;
                case LIVE_START_COUNT_DOWN:
                    if (tvLiveCountDown != null) {
                        if (START_LIVE_COUNT_DOWN_TIME <= 0) {
                            tvLiveCountDown.setVisibility(View.GONE);
                            mHandler.removeMessages(LIVE_START_COUNT_DOWN);
                            hostIsOnLive("Y");
                            //如果是主播，这个时候才开卖
                            if (meIsHost()) {
                                //开麦
                                if (getSupportFragmentManager().getFragments().size() > 0) {
                                    if (getSupportFragmentManager().getFragments().get(1) instanceof LiveRoomFragment) {
                                        ((LiveRoomFragment) getSupportFragmentManager().getFragments().get(1)).hostShouldOpenMic();
                                    }
                                }
                                HnToastUtils.showCenterToast("观众可以听到你说话啦");
                                //如果选择了音乐，开始播放
                                ((LiveRoomFragment) mFragments.get(1)).playMusic();
                            }
                            return;
                        }
                        tvLiveCountDown.setText(START_LIVE_COUNT_DOWN_TIME + "");
                        START_LIVE_COUNT_DOWN_TIME--;
                        mHandler.sendEmptyMessageDelayed(LIVE_START_COUNT_DOWN, 1000);
                    }
                    break;
                case HOST_DISCONNECT_POP:
                    showHostDisConnectPop();
                    break;
            }

        }
    };

    public void startLiveCountDown() {
        if (mHandler != null) {
            tvLiveCountDown.setVisibility(View.VISIBLE);
            if (mHandler.hasMessages(LIVE_START_COUNT_DOWN)) {
                mHandler.removeMessages(LIVE_START_COUNT_DOWN);
            }
            mHandler.sendEmptyMessageDelayed(LIVE_START_COUNT_DOWN, 1000);
        }
    }

    private void initHostHeader() {
        //房主位置信息
        if (mHostMessage == null) {
            mHostMessage = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
        }
        if (mRoomBean != null) {

            if (!TextUtils.isEmpty(mRoomBean.getCan_use_seat_count())) {
                can_use_seat_count = mRoomBean.getCan_use_seat_count();
            }

            if (mRoomBean.getRoom_owner_info() != null) {
                TtEnterRoomMessageModel.DBean.RoomOwnerInfoBean room_owner_info = mRoomBean.getRoom_owner_info();

                mHostMessage.setRoom_seat_number(TtRoomConstans.HOST_SEAT_NUMBER + "");
                mHostMessage.setUser_id(room_owner_info.getUser_id());
                mHostMessage.setUser_avatar(room_owner_info.getUser_avatar());
                mHostMessage.setUser_nickname(room_owner_info.getUser_nickname());
                mHostMessage.setRoom_seat_voice_flg("Y");
                mHostMessage.setUser_avatar_frame(room_owner_info.getUser_avatar_frame());
                mHostMessage.setUser_frame_source(room_owner_info.getUser_frame_source());
                mHostMessage.setUser_sound_wave_source(room_owner_info.getUser_sound_wave_source());

                setHostMessage(mHostMessage);
                if (meIsHost()) {
                    if (isOnLive) {
                        setMineMicOpen(true);
                        setUpMicSeat(0);
                    }
                    ivBack.setVisibility(View.GONE);
                } else {
                    //关注
                    if ("Y".equals(mRoomBean.getUser_follow_flg())) {
                        followState = "Y";
                        changeFollowState(true);
                    } else {
                        followState = "N";
                        changeFollowState(false);
                    }

                }
            }

            initHostHeaderBg();

            if (TextUtils.isEmpty(mRoomBean.getHost_online_flg())) {
                return;
            }
            if ("N".equals(mRoomBean.getHost_online_flg())) {
                //主播掉线
                mHandler.sendEmptyMessageDelayed(HOST_DISCONNECT_POP, HOST_DISCONNECT_POP_TIME);
            }

        }
    }

    private void initHostHeaderBg() {
        if (mRoomBean == null || mRoomBean.getRoom_owner_info() == null) {
            return;
        }


    }

    public TtEnterRoomMessageModel.DBean.RoomSeatBean getHostMessage() {
        return mHostMessage;
    }

    public synchronized void changeFollowState(boolean follow) {
        if (follow) {
            tvAttention.setVisibility(View.GONE);
        } else {
            tvAttention.setVisibility(View.VISIBLE);
//            tvAttention.setBackground(ContextCompat.getDrawable(this,R.drawable.bg_live_room_head_attention));
        }
    }

    private synchronized void initOther() {
        if (mRoomBiz == null) {
            mRoomBiz = new HnLiveBiz(this);
            mRoomBiz.setListener(this);
        }
    }

    /**
     * 设置主持位置信息
     */
    public synchronized void setHostMessage(TtEnterRoomMessageModel.DBean.RoomSeatBean hostMessage) {
        mHostMessage = hostMessage;
        if (mIvHost == null || isFinishing()) return;
        if (mHostMessage == null || "0".equals(mHostMessage.getUser_id())) {

            FrescoExtKt.setControllerDefRes(mIvHost, R.drawable.icon_room_mic_anchor);
            mIvMicHostEmoji.setVisibility(View.GONE);
            mHostMessage.getEmojiEmojiIds().clear();
            mHostMessage.getMagicalUrls().clear();
            mIvHeadWear.setVisibility(View.INVISIBLE);
            mSVGASpeak.setVisibility(View.GONE);
            mSVGASpeak.stopAnimation(true);
            mSVGASpeak.clearAnimation();
            mSVGASpeak.clear();
            mIvHeadWear.unbind();
        } else {

            FrescoExtKt.setControllerRoomHead(mIvHost, mHostMessage.getUser_avatar());
            mSVGASpeak.setVisibility(View.VISIBLE);
            setSvgaSpeakHalo(mSVGASpeak, mHostMessage.getUser_sound_wave_source(), true);

            if (!TextUtils.isEmpty(mHostMessage.getUser_frame_source())) {
                mIvHeadWear.loadUrl(mHostMessage.getUser_frame_source(), CommonUtil.getCompleteUserAvatarFrameSvga(mHostMessage.getUser_avatar_frame_svga()));

            } else {
                mIvHeadWear.setVisibility(View.INVISIBLE);
                mIvHeadWear.unbind();
            }

        }

        if (isOnLive && HnUserControl.getInstance().isMe(mHostMessage.getUser_id())) {
            MINE_MIC_SERVER_OPEN = true;
            setMineMicOpen(true);
            setUpMicSeat(0);
        }
//        startHostTimer();
    }

    private void setMineMicOpen(boolean mineMicOpen) {
        MINE_MIC_OPEN = mineMicOpen;
        HnPrefUtils.setBoolean(HnConstants.Setting.ROOM_SAVE_NOW_MIC_OPEN, MINE_MIC_OPEN);
    }

    /**
     * 上麦方法
     */
    private synchronized void setUpMicSeat(int seatPos) {
        setMineSeatPosition(seatPos);
        if (HnUserControl.getInstance().isMe(mRoomBean.getRoom_owner_info().getUser_id())) {
            setMineMuteState(true);
        }
    }

    /**
     * 停止/恢复发送本地音频流
     * 即设置自己的Mic是否推声音上去
     *
     * @param open true开启   false 停止
     */
    public void setMineMuteState(boolean open) {
        if (open) {
            TtZegoInit.getInstance().startPublishingStream(mRoomId + "_" + HnUserControl.getInstance().getUserId(), MINE_MIC_OPEN, mRoomId);
        } else {
            TtZegoInit.getInstance().stopPublishingStream();
        }
    }

    /**
     * 主持位麦上操作
     *
     * @param open
     */
    public void setHostMuteState(boolean open) {
        TtZegoInit.getInstance().openMic(open);

    }

    private synchronized void setSvgaSpeakHalo(SVGAImageView svga, String path, boolean haveUser) {
        try {
            if (mSVGASpeak != null) {
                mSVGASpeak.stopAnimation(true);
                mSVGASpeak.clearAnimation();
            }
            if (TextUtils.isEmpty(path) || !haveUser) {
                SVGAUtilKt.loadSVGAFromAssets(svga, "def_speak_halo.svga", new Function1<SVGAVideoEntity, Unit>() {
                    @Override
                    public Unit invoke(SVGAVideoEntity videoItem) {
                        if (svga != null) {
                            svga.setVideoItem(videoItem);
                        }
                        return null;
                    }
                }, () -> null);
            } else {
                SVGAUtilKt.loadSVGAFromUrl(svga, path, new Function1<SVGAVideoEntity, Unit>() {
                    @Override
                    public Unit invoke(SVGAVideoEntity videoItem) {
                        if (svga != null) {
                            svga.setVideoItem(videoItem);
                        }
                        return null;
                    }
                }, () -> null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 开始主持位倒计时
     */
    private synchronized void startHostTimer() {
        if (mHostCountDownTimer != null) {
            mHostCountDownTimer.cancel();
        }
        if (mHostMessage != null && mHostMessage.getRoom_seat_count_down_duration() > 0) {
            mHostCountDownTimer = new CountDownTimer(mHostMessage.getRoom_seat_count_down_duration() * 1000, 1000) {
                @Override
                public void onTick(long l) {
                    if (isFinishing()) return;
                    if (mTvHostTimeCount != null) {
                        if (mHostMessage == null) {
                            mHostMessage = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
                        }
                        if (mHostMessage.getRoom_seat_count_down_duration() > 0) {
                            if (View.VISIBLE != mTvHostTimeCount.getVisibility()) {
                                mTvHostTimeCount.setVisibility(View.VISIBLE);
                            }
                            mHostMessage.setRoom_seat_count_down_duration((int) (l / 1000));
                            mTvHostTimeCount.setText(l / 1000 + "s");
                        } else {
                            if (mHandler != null) {
                                mHandler.sendEmptyMessage(CANCLE_HOST_COUNTDOWN_TIMER);
                            }
                            mHostMessage.setRoom_seat_count_down_duration(0);
                            if (mTvHostTimeCount != null) {
                                mTvHostTimeCount.setVisibility(View.GONE);
                            }
                        }
                    }
                }

                @Override
                public void onFinish() {
                    if (mHostMessage != null) {
                        mHostMessage.setRoom_seat_count_down_duration(0);
                    }
                    if (mTvHostTimeCount != null) {
                        mTvHostTimeCount.setVisibility(View.GONE);
                    }
                }
            };
            mHostCountDownTimer.start();
        } else {
            if (mHostMessage != null) {
                mHostMessage.setRoom_seat_count_down_duration(0);
            }
            mTvHostTimeCount.setVisibility(View.GONE);
        }
    }

    /**
     * 麦上表情
     */
    public void loadHostEmoji(TtEnterRoomMessageModel.DBean.RoomSeatBean hostMsg) {
        if (mIvMicHostEmoji == null || hostMsg == null || TextUtils.isEmpty(hostMsg.getUser_id()) || hostMsg.getEmojiEmojiIds().size() == 0) {
            return;
        }
        if (mIvMicHostEmoji.getVisibility() == View.VISIBLE) {
            return;
        }
        loadGifEmoji(mIvMicHostEmoji, hostMsg.getEmojiEmojiIds().get(0), new HnGifListener() {
            @Override
            public void gifPlayComplete(GifImageView view, int pos) {
                if (mIvMicHostEmoji != null) {
                    mIvMicHostEmoji.setVisibility(View.GONE);
                }
                if (!hostMsg.haveUser()) return;
                if (hostMsg.getEmojiEmojiIds().size() > 0)
                    hostMsg.getEmojiEmojiIds().remove(0);
                if (hostMsg.getEmojiEmojiIds() != null && hostMsg.getEmojiEmojiIds().size() > 0) {
                    loadHostEmoji(hostMsg);
                }
            }
        });
    }

    private synchronized void loadGifEmoji(GifImageView gifImageView, String emojiId, HnGifListener gifListener) {
        AnimationTargetSize.cancel(gifImageView);
        AnimationTargetSize.withSize(gifImageView, (targetWidth, targetHeight) ->
                loadGifEmoji(gifImageView, emojiId, gifListener, targetWidth, targetHeight));
    }

    private synchronized void loadGifEmoji(GifImageView gifImageView, String emojiId, HnGifListener gifListener,
                                          int targetWidth, int targetHeight) {
        try {
            HnEmojiDownBean downBean = Hawk.get(HnEmojiDownBean.EMOJI_ID + emojiId);
            File file = new File(downBean.getEmojiSourcePath());
            if (file == null || !file.exists()) {
                if (gifListener != null) {
                    gifListener.gifPlayComplete(gifImageView, 0);
                }
                return;
            }
            GifDrawable gifFromResource = SizedGifDrawable.fromFile(downBean.getEmojiSourcePath(), targetWidth, targetHeight);
            gifImageView.setVisibility(View.VISIBLE);
            gifImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            gifImageView.setImageDrawable(gifFromResource);
            gifImageView.postDelayed(new Runnable() {
                @Override
                public void run() {
                    if (gifFromResource != null) gifFromResource.stop();
                    if (gifListener != null) {
                        gifListener.gifPlayComplete(gifImageView, 0);
                    }
                    if (gifFromResource != null && gifFromResource.isRecycled()) {
                        gifFromResource.recycle();
                    }
                }
            }, 3 * 1000);

        } catch (Exception e) {

            if (gifListener != null) {
                gifListener.gifPlayComplete(gifImageView, 0);
            }

        }
    }


    //禁用返回键
    @Override
    public boolean dispatchKeyEvent(KeyEvent event) {
        if (event.getKeyCode() == KeyEvent.KEYCODE_BACK) {
            if (meIsHost()) {
                if (isOnLive) {
                    return true;
                } else {
                    FloatingView.clearFloatData();
                    FloatingView.get().remove();
                    mRoomBiz.leaveRoom(mRoomId);
                    return true;
                }
            } else {
                if (isOnLive) {
                    return super.dispatchKeyEvent(event);
                } else {
                    FloatingView.clearFloatData();
                    FloatingView.get().remove();
                    mRoomBiz.leaveRoom(mRoomId);
                    return true;
                }
            }
        } else {
            return super.dispatchKeyEvent(event);
        }
    }

    private Map<Integer, HnGuideModel> mGuideMap = new HashMap<>();

    /**
     * 引导页
     */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public synchronized void startGuideDialog(HnGuideEventBusBean event) {
        if (!meIsHost()) return;
        if (!isOnLive) return;
        if (event == null) return;
        if (event.getModel() == null) return;
        //是否是第一次开播
        if (!Hawk.contains(HnConstants.Setting.LIVE_ROOM_FIRST_LIVE)) {
            mGuideMap.put(event.getModel().getStep(), event.getModel());
            if (mGuideMap.size() == 2) {
                Hawk.put(HnConstants.GuideSetting.Guide_Live_Room_Location, mGuideMap);
                showGuideDialog();
                mGuideMap.clear();
            }
        }

    }

    public void matchImMessage(HnRoomImMsgEntity object) {
        if (object == null || object.getData() == null) return;
        if (mFragments.size() >= 2) {
            ((LiveRoomFragment) mFragments.get(1)).matchServerImOrSocketMsg(object);
        }
        sendGroupMsg(object);
    }

    private Gson mGson;


    private void showGuideDialog() {
        HnLiveGuideDialog.newInstance()
                .show(getSupportFragmentManager(), "liveGuideDialog");
    }

    private HnRoomImGiftMsgEntity item;

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void sendGift(HnSendGiftModel model) {
        if (model == null || model.getD() == null) {
            return;
        }

        if (model.getD().getMsg_push_data() != null && model.getD().getMsg_push_data().getData() != null) {
            if (mFragments.size() >= 2) {
                ((LiveRoomFragment) mFragments.get(1)).onReceiveGiftMsg(model.getD().getMsg_push_data());
            }
            sendGroupMsg(model.getD().getMsg_push_data());
        } else if (model.getD().getPush_data_user() != null && !model.getD().getPush_data_user().isEmpty()) {
            for (HnRoomImGiftMsgEntity.DataBean e : model.getD().getPush_data_user()) {
                if (e == null) return;
                item = new HnRoomImGiftMsgEntity(HnConstants.RoomImMsg.Send_Treasure_User, e);
                if (mFragments.size() >= 2) {
                    ((LiveRoomFragment) mFragments.get(1)).onReceiveGiftMsg(item);
                }
                sendGroupMsg(item);
            }

//            if (model.getD().getPush_data() != null && !model.getD().getPush_data().isEmpty()) {
//                for (HnRoomImGiftMsgEntity.DataBean e : model.getD().getPush_data()) {
//                    if (e == null) return;
//                    e.setOld_treasure_show("Y");
//                    item = new HnRoomImGiftMsgEntity(HnConstants.RoomImMsg.Send_Gift, e);
//                    if (mFragments.size() >= 2) {
//                        ((LiveRoomFragment) mFragments.get(1)).onReceiveGiftMsg(item);
//                    }
//                    sendGroupMsg(item);
//                }
//            }
        } else if (model.getD().getPush_data() != null && !model.getD().getPush_data().isEmpty()) {
            for (HnRoomImGiftMsgEntity.DataBean e : model.getD().getPush_data()) {
                if (e == null) return;
                item = new HnRoomImGiftMsgEntity(HnConstants.RoomImMsg.Send_Gift, e);
                if (mFragments.size() >= 2) {
                    ((LiveRoomFragment) mFragments.get(1)).onReceiveGiftMsg(item);
                }
                sendGroupMsg(item);
            }
        }

    }

    private void sendGroupMsg(Object object) {
        if (mGson == null) mGson = new Gson();
        //构造一条消息
        String json = mGson.toJson(object);
        HnWriteLogSDCard.writeLog("个播房推送消息", json);
        ChatSendMessageUtil.getInstence().sendGroupMessage(mRoomId, json, new ChatSendMessageUtil.OnMessageSendListener() {
            @Override
            public void onSuccess(MessageInfo messageInfo, V2TIMMessage msg, String isStranger) {

            }

            @Override
            public void onFailure(int code, String desc, V2TIMMessage msg, MessageInfo messageInfo, boolean forbid) {

            }
        });
    }

    //接收数据推送
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void resetHeartValue(HnRoomPushConst model) {
        if (model == null || model.getData() == null)
            return;
        if (HnRoomPushConst.ROOM_EGG_BREAK.equals(model.getType())) {
            HnEggHammerModel bean = (HnEggHammerModel) model.getData();
            if (bean == null || bean.getD() == null || bean.getD().getMsg_push_data() == null) {
                return;
            }
            if (mFragments.size() >= 2) {
                if (mGson == null) mGson = new Gson();
                ((LiveRoomFragment) mFragments.get(1)).onReceiveMsg(0, mGson.toJson(bean.getD().getMsg_push_data()), null);
            }
            sendGroupMsg(bean.getD().getMsg_push_data());
            return;
        } else if (HnRoomPushConst.ROOM_CLEAR_PUBLIC.equals(model.getType())) {
            TtRoomSendMessageModel bean = (TtRoomSendMessageModel) model.getData();
            sendGroupMsg(bean.getD().getMsg_push_data());
            if (mFragments.size() >= 2) {
                if (mGson == null) mGson = new Gson();
                ((LiveRoomFragment) mFragments.get(1)).onReceiveMsg(0, mGson.toJson(bean.getD().getMsg_push_data()), null);
            }
        }

    }

    //**************************************** 粉丝团 ***********************************//
    private TtFansGroupMountManager mFansGroupManager;

    /**
     * 加入粉丝团 和 粉丝团升级 都在这里
     * HnConstants.RoomImMsg.FANS_GROUP_JOIN:当前用户和主播在房间内并且正在直播才显示
     * HnConstants.RoomImMsg.FANS_GROUP_LEVEL_UP:当前房间所有用户可见
     */
    public synchronized void playJoinSuccessAnim(HnFansGroupEntity d) {
        if (mFansGroupManager == null) {
            mFansGroupManager = new TtFansGroupMountManager(meIsHost(), mFlMount, this);
            if (mFragments.size() > 1) {
                mFansGroupManager.setDesUrl(((LiveRoomFragment) mFragments.get(1)).getFansGroupDescUrl());
            }
            if (mRoomBean != null && mRoomBean.getRoom_owner_info() != null) {
                mFansGroupManager.setHostName(mRoomBean.getRoom_owner_info().getUser_nickname());
            }
            mFansGroupManager.setMeIsHost(meIsHost());
        }
        mFansGroupManager.addMount(d);
    }

    public void setFreeFansGroupGiftVisible(boolean visible) {
        if (mLlFansGroupGift == null) {
            return;
        }
        mLlFansGroupGift.setVisibility(visible ? View.VISIBLE : View.GONE);
    }

    private Disposable mFreeFansGroupObservable;

    public void startFansGroupCountDown(int time) {
        if (mFreeFansGroupObservable != null) {
            mFreeFansGroupObservable.dispose();
        }
        if (time <= 0) {
            canGiveFansGroupGift();
            return;
        }
        mFreeFansGroupObservable = Observable.interval(0L, 1L, TimeUnit.SECONDS)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(aLong -> {
                    if (isFinishing()) return;
                    if ((time - aLong) <= 0) {
                        mCanGetFansGroupGift = true;
                        canGiveFansGroupGift();
                    } else {
                        mTvFansGroupTime.setText(HnDateUtils.getMinute((time - aLong)));
                    }
                });
    }

    public void clearPublicData() {
        if (mFragments.size() >= 3) {
            ((LiveRoomChatFragment) mFragments.get(2)).clearPublicData();
        }
    }
}
