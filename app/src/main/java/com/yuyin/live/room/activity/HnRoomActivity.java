package com.yuyin.live.room.activity;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;

import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewStub;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.coorchice.library.SuperTextView;
import com.google.gson.Gson;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.im.HnImInit;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.manager.HnAppManager;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.svga.SVGAUtilKt;
import com.hn.library.svga.SVGALifecycleController;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.websocket.WebSocketCodeAndType;
import com.hn.library.websocket.WebSocketHandler;
import com.hn.library.websocket.model.WebSocketSendModel;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.rance.chatui.enity.MessageInfo;
import com.rance.chatui.imsdk.ChatSendMessageUtil;
import com.reslibrarytwo.bean.HnGiftDownBean;
import com.reslibrarytwo.bean.HnRoomFloatBean;
import com.reslibrarytwo.bean.HnRoomSetBean;
import com.reslibrarytwo.event.HnRoomPushConst;
import com.reslibrarytwo.model.HnRoomPartyRandomModel;
import com.tencent.imsdk.v2.V2TIMGroupInfo;
import com.tencent.imsdk.v2.V2TIMManager;
import com.tencent.imsdk.v2.V2TIMMessage;
import com.tencent.imsdk.v2.V2TIMValueCallback;
import com.tencent.qgame.animplayer.AnimConfig;
import com.tencent.qgame.animplayer.AnimView;
import com.tencent.qgame.animplayer.Constant;
import com.tencent.qgame.animplayer.inter.IAnimListener;
import com.tencent.qgame.animplayer.util.ScaleType;
import com.yeyinglove.cheng.extra.RootScene;
import com.yeyinglove.cheng.extra.SceneDelegateWrapper;
import com.yuyin.live.HnMainActivity;
import com.yuyin.live.biz.HnRoomBiz;
import com.yuyin.live.room.dialog.HnRoomSuperHintInputDialog;
import com.yuyin.live.ui.eggfrenzy.model.HnEggHammerModel;
import com.hn.library.ext.VAPLoadUtilKt;
import com.hn.library.ext.VideoInfo;
import com.hn.library.ext.ViewExtKt;
import com.yuyin.live.ui.gift.HnSendGiftModel;
import com.yuyin.live.ui.gift.biganim.BigGiftActionManager;
import com.yuyin.live.ui.gift.biganim.BigGiftChannel;
import com.yuyin.live.ui.gift.biganim.HnBigGiftBean;
import com.hn.library.base.BaseActivity;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.svga.AvatarFrameLoader;
import com.hn.library.view.HnHeadWearContainerView;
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
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.adapter.HnRoomDrawerAdapter;
import com.yuyin.live.room.adapter.HnRoomDrawerRoomAdapter;
import com.yuyin.live.room.dialog.appredpacket.HnRoomRedpacketOpenFailDialog;
import com.yuyin.live.room.dialog.appredpacket.HnRoomRedpacketOpenSuccessDialog;
import com.yuyin.live.room.dialog.HnRoomSealRoomDialog;
import com.yuyin.live.room.dialog.HnRoomShareAndOtherDialog;
import com.yuyin.live.room.entity.HnBlindAnimBean;
import com.yuyin.live.room.entity.HnRoomImGiftMsgEntity;
import com.yuyin.live.room.entity.HnRoomImMsgEntity;
import com.yuyin.live.room.entity.HnRoomNotifyBean;
import com.yuyin.live.room.fragment.HnRoomChatFragment;
import com.yuyin.live.room.fragment.HnRoomFragment;
import com.yuyin.live.room.fragment.HnRoomUserParentFragment;
import com.yuyin.live.room.manager.TtRoomBlindAnimManager;
import com.yuyin.live.room.manager.TtRoomMountManager;
import com.yuyin.live.room.manager.TtRoomNotifyManager;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;
import com.yuyin.live.room.model.TtRoomSendMessageModel;
import com.yuyin.live.room.view.HnMoveLinerLayout;
import com.yuyin.live.room.view.RoomBlindAnimLayout;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.ui.userrank.activity.HnRoomRankActivity;
import com.yuyin.live.utils.CommonUtil;
import com.yuyin.live.utils.MyCountDownTimer;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.io.File;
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
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;


/**
 */

public class HnRoomActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mViewPager)
    ViewPager mViewPager;
    @BindView(R.id.mIvRoomBg)
    ImageView mIvRoomBg;
    @BindView(R.id.mTvName)
    HnSkinTextView mTvName;
    @BindView(R.id.mTvRoomId)
    TextView mTvRoomId;
    @BindView(R.id.mTvOnlineNum)
    TextView mTvOnlineNum;
    @BindView(R.id.mTvRoomCoinRank)
    TextView mTvRoomCoinRank;
    @BindView(R.id.mViewTop)
    View mViewTop;
    @BindView(R.id.mRoomBlindAnimLayout)
    RoomBlindAnimLayout mRoomBlindAnimLayout;

    @BindView(R.id.mSVGARoomBg)
    SVGAImageView mSVGARoomBg;


    @BindView(R.id.mSVGARedPacket)
    SVGAImageView mSVGARedPacket;
    @BindView(R.id.mFlRedPacket)
    FrameLayout mFlRedPacket;
    @BindView(R.id.mIvImConnectState)
    SuperTextView mIvImConnectState;
    @BindView(R.id.mTvCollect)
    TextView mTvCollect;
    @BindView(R.id.mFlMount)
    FrameLayout mFlMount;
    //大礼物特效
    @BindView(R.id.mBigGift)
    BigGiftChannel mBigGift;
    @BindView(R.id.mPlayerView)
    AnimView mPlayerView;  //大礼物特效-MP4格式

    @BindView(R.id.mLlFreeGift)
    HnMoveLinerLayout mLlFreeGift;
    @BindView(R.id.mTvFreeGiftTime)
    TextView mTvFreeGiftTime;
    @BindView(R.id.mIvFreeGiftAnim)
    ImageView mIvFreeGiftAnim;
    @BindView(R.id.mFrameNotify)
    FrameLayout mFrameNotify;
    //3.0.8新增Drawer
    @BindView(R.id.drawerLayout)
    DrawerLayout drawerLayout;
    @BindView(R.id.drawerStub)
    ViewStub mDrawerStub;
    private RecyclerView rvMore;
    private HnRoomDrawerAdapter mDrawerAdapter;
    private RecyclerView rvMoreRoom;
    private HnRoomDrawerRoomAdapter mDrawerRoomAdapter;
    private List<HnRoomPartyRandomModel.DBean.ListBean> mDrawerRoomList = new ArrayList<>();

    @BindView(R.id.rvRankHead)
    RecyclerView rvRankHead;
    private CommRecyclerAdapter mHeadAdapter;
    private List<String> mHeadData = new ArrayList<>();

    private String mRoomId;
    private String trackConst;

    private UMShareAPI mShareAPI = null;
    private ShareAction mShareAction;
    private TtEnterRoomMessageModel.DBean mRoomBean;
    private int mMineSeatPosition = -1;

    private Disposable mChatObservable;
    private List<Fragment> mFragments = new ArrayList<>();
    private boolean mCompleteLeaveRoom = false;
    private boolean mIsJoin = true;
    private boolean mFromFloat = false;
    private static final long CHECK_ROOM_GROUP_BACKGROUND_TIME = 60 * 1000L;
    private long mLastStopTime = 0L;
    private boolean mCheckingRoomGroup = false;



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

    private HnRoomBiz mRoomBiz;
    private long mClickTime = 0;
    private TtRoomNotifyManager mNotifyManager;

    public static void actionStart(Activity activity, String trackConst, String roomid, TtEnterRoomMessageModel.DBean bean) {
        actionStart(activity, trackConst, roomid, bean, true);
    }

    public static void actionStart(Activity activity, String trackConst, String roomid, TtEnterRoomMessageModel.DBean bean, boolean join) {
        actionStart(activity, trackConst, roomid, bean, join, false);
    }

    public static void actionStart(Activity activity, String trackConst, String roomid, TtEnterRoomMessageModel.DBean bean, boolean join, boolean fromFloat) {
        activity.startActivity(new Intent(activity, HnRoomActivity.class)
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
        activity.startActivity(new Intent(activity, HnRoomActivity.class).putExtra("roomId", roomid)
                .putExtra("bean", bean).putExtra("join", join).putExtra("fromFloat", fromFloat));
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

        return R.layout.activity_room;
    }

    private SceneDelegateWrapper sceneDelegateWrapper;

    public @Nullable SceneDelegateWrapper getSceneDelegateWrapper(){
        return sceneDelegateWrapper;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        sceneDelegateWrapper = RootScene.Companion.bindActivity(this, R.id.scene_container);

        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
//        getWindow().addFlags(WindowManager.LayoutParams.FLAG_SECURE);
        setImmersionStatue();
        setSwipeBackEnable(false);
        setShowTitleBar(false);

        Hawk.delete(HnGiftDownBean.GIFT_LIST_DATA);
        Hawk.delete(HnGiftDownBean.GIFT_LIST_DATA_ROOM);
        Hawk.delete(HnGiftDownBean.GIFT_LIST_DATA_COMMUNITY);
        Hawk.delete(HnGiftDownBean.GIFT_LIST_DATA_OTHER);
        Hawk.delete(HnGiftDownBean.GIFT_LIST_LAST_SCENE);
        mShareAPI = UMShareAPI.get(this);
        mShareAction = new ShareAction(this);

        mRoomId = getIntent().getStringExtra("roomId");
        mIsJoin = getIntent().getBooleanExtra("join", true);
        mFromFloat = getIntent().getBooleanExtra("fromFloat", false);
        mRoomBean = getIntent().getParcelableExtra("bean");
        trackConst = getIntent().getStringExtra("trackConst");

        mRoomBiz = new HnRoomBiz(this);
        mRoomBiz.setListener(this);

        if (mIsJoin) {
            if (!TextUtils.isEmpty(trackConst)) {
                random = HnTracking.INSTANCE.getRandomStr();
                HnTracking.INSTANCE.onPageStart(trackConst, random);
            }

        }

        int mStatusBar = addRelateStatusBar(mViewTop);
        HnPrefUtils.setInt(HnConstants.Setting.ROOM_HEAD_HEIGHT, (mStatusBar + HnDimenUtil.dp2px(this, 44)));

        initDrawer();
        initViewPager(mStatusBar + HnDimenUtil.dp2px(this, 44.0f));
    }

    private boolean showCanClickTouch() {
        if ((System.currentTimeMillis() - mClickTime) < 1000) {
            return false;
        } else {
            mClickTime = System.currentTimeMillis();
            return true;
        }
    }

    private final String DRAWER_EXIT = "DRAWER_EXIT";
    private final String DRAWER_EXPAND = "DRAWER_EXPAND";
    private final String DRAWER_REPORT = "DRAWER_REPORT";
    private final String DRAWER_INVITE = "DRAWER_INVITE";
    private final String DRAWER_REMIND = "DRAWER_REMIND";
    private final String DRAWER_LOCK = "DRAWER_LOCK";
    private final String DRAWER_WEIGUI = "DRAWER_WEIGUI";

    private void initDrawer() {
        if (drawerLayout == null || mRoomBean == null) return;
        drawerLayout.setDrawerLockMode(DrawerLayout.LOCK_MODE_LOCKED_CLOSED);
        drawerLayout.addDrawerListener(new DrawerLayout.DrawerListener() {
            @Override
            public void onDrawerSlide(@NonNull View drawerView, float slideOffset) {
            }

            @Override
            public void onDrawerOpened(@NonNull View drawerView) {
            }

            @Override
            public void onDrawerClosed(@NonNull View drawerView) {
                if (mRoomBiz != null) {
                    mRoomBiz.getPartyRandomRoom();
                }
            }

            @Override
            public void onDrawerStateChanged(int newState) {
            }
        });
        if (ViewExtKt.haveNotInflated(mDrawerStub)) {
            View view = mDrawerStub.inflate();
            if (view != null) {
                rvMore = view.findViewById(R.id.rvMore);
                rvMoreRoom = view.findViewById(R.id.rvMoreRoom);
                initMoreMenu();
                initMoreRoom();
            }
        }
    }

    private void initMoreRoom() {
        if (rvMoreRoom == null) {
            return;
        }
        rvMoreRoom.setLayoutManager(new HnLinearLayoutManager(this));
        if (mDrawerRoomAdapter == null) {
            mDrawerRoomAdapter = new HnRoomDrawerRoomAdapter(mDrawerRoomList);
            mDrawerRoomAdapter.setOnItemClickListener(new com.chad.library.adapter.base.listener.OnItemClickListener() {
                @Override
                public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                    if (isFinishing() || position < 0 || position >= mDrawerRoomList.size()) {
                        return;
                    }
                    if (!TextUtils.isEmpty(mRoomId)
                            && mRoomId.equals(mDrawerRoomList.get(position).getRoom_id())
                            && drawerLayout != null) {
                        drawerLayout.closeDrawer(GravityCompat.END, true);
                        return;
                    }
                    HnRoomEnterActivity.luncher(HnRoomActivity.this, mDrawerRoomList.get(position).getRoom_id(), false, "", null);
                }
            });
            mDrawerRoomAdapter.setOnRvClickListener(new HnRoomDrawerRoomAdapter.OnRvClickListener() {
                @Override
                public void onClick(int position) {
                    if (position >= mDrawerRoomList.size() || position < 0) {
                        return;
                    }
                    if (!TextUtils.isEmpty(mRoomId)
                            && mRoomId.equals(mDrawerRoomList.get(position).getRoom_id())
                            && drawerLayout != null) {
                        drawerLayout.closeDrawer(GravityCompat.END, true);
                        return;
                    }
                    HnRoomEnterActivity.luncher(HnRoomActivity.this, mDrawerRoomList.get(position).getRoom_id(), false, "", null);
                }
            });
            View emptyView = View.inflate(this, R.layout.empty_data_layout, null);
            HnLoadingLayout mLoading = emptyView.findViewById(R.id.mLoading);
            mLoading.setStatus(HnLoadingLayout.Empty);
            mLoading.setEmptyText("暂时没有热门房间哦~");

            mDrawerRoomAdapter.setEmptyView(emptyView);
            rvMoreRoom.setAdapter(mDrawerRoomAdapter);
        }
        if (mRoomBiz != null) {
            mRoomBiz.getPartyRandomRoom();
        }
    }


    private void initMoreMenu() {
        if (rvMore == null) {
            return;
        }
        rvMore.setLayoutManager(new GridLayoutManager(this, 4));
        rvMore.setHasFixedSize(true);
        if (mDrawerAdapter == null) {
            mDrawerAdapter = new HnRoomDrawerAdapter();
            mDrawerAdapter.addData(new HnRoomSetBean(R.drawable.icon_room_drawer_exit, "退出房间", DRAWER_EXIT));
            mDrawerAdapter.addData(new HnRoomSetBean(R.drawable.icon_room_drawer_expand, "收起房间", DRAWER_EXPAND));
            mDrawerAdapter.addData(new HnRoomSetBean(R.drawable.icon_room_drawer_report, "举报房间", DRAWER_REPORT));
            mDrawerAdapter.addData(new HnRoomSetBean(R.drawable.icon_room_drawer_invite, "邀请好友", DRAWER_INVITE));
            if (mRoomBean != null && TtRoomConstans.userIsSuperAdmin(mRoomBean.getUser_role_flg())) {
                mDrawerAdapter.addData(new HnRoomSetBean(R.drawable.icon_room_drawer_remind, "主播提醒", DRAWER_REMIND));
                mDrawerAdapter.addData(new HnRoomSetBean(R.drawable.icon_room_drawer_lock, "封禁房间", DRAWER_LOCK));
                mDrawerAdapter.addData(new HnRoomSetBean(R.drawable.icon_room_drawer_wg, "违规提示", DRAWER_WEIGUI));
            }
        }
        rvMore.setAdapter(mDrawerAdapter);
        mDrawerAdapter.setOnItemClickListener(new com.chad.library.adapter.base.listener.OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (!showCanClickTouch()) {
                    return;
                }
                if (position < 0 || mDrawerAdapter == null || position >= mDrawerAdapter.getData().size()) {
                    return;
                }
                switch (mDrawerAdapter.getData().get(position).getType()) {
                    case DRAWER_EXIT:
                        exitRoom();
                        break;
                    case DRAWER_EXPAND:
                        smallRoom();
                        break;
                    case DRAWER_REPORT:
                        if (mRoomBean != null && mRoomBean.getRoom_owner_info() != null) {
                            HnRoomReportActivity.luncher(HnRoomActivity.this, mRoomId, mRoomBean.getRoom_owner_info().getUser_nickname(), true);
                        }
                        break;
                    case DRAWER_INVITE:
                        showInviteDialog();
                        break;
                    case DRAWER_REMIND:
                        suspendRemind();
                        break;
                    case DRAWER_LOCK:
                        HnRoomSealRoomDialog.newInstance(mRoomId).show(getSupportFragmentManager(), "seal");
                        break;
                    case DRAWER_WEIGUI:
                        HnRoomSuperHintInputDialog.newInstance(true,"",mRoomId,"").show(getSupportFragmentManager());
                        break;
                }
            }
        });
    }

    private void suspendRemind() {
        if (mFragments.size() < 1) return;
        String roomOwnerUserId = ((HnRoomFragment) mFragments.get(1)).getHostUserId();
        if (!isFinishing() && !TextUtils.isEmpty(roomOwnerUserId)) {
            CommDialog
                    .newInstance(this)
                    .setContent("是否提醒挂播行为？")
                    .setClickListen(new CommDialog.TwoSelDialog() {
                        @Override
                        public void leftClick() {
                        }

                        @Override
                        public void rightClick() {
                            if (mRoomBiz != null) {
                                mRoomBiz.sendSuspendNotify(roomOwnerUserId, new BaseRequestStateListener() {
                                    @Override
                                    public void requesting() {
                                    }

                                    @Override
                                    public void requestSuccess(String type, String response, Object obj) {
                                        if (isFinishing()) return;
                                        HnToastUtils.showBottomToast("提醒成功");
                                    }

                                    @Override
                                    public void requestFail(String type, int code, String msg) {
                                        if (isFinishing()) return;
                                        if (!TextUtils.isEmpty(msg)) {
                                            HnToastUtils.showBottomToast(msg);
                                        }
                                    }
                                });
                            }
                        }
                    })
                    .show();
        }
    }

    private void showInviteDialog() {
        if (mRoomBean == null || mFragments.size() < 1 || mRoomBean.getRoom_owner_info() == null)
            return;
        HnRoomShareAndOtherDialog.newInstance(
                mShareAction,
                mRoomId,
                mRoomBean.getRoom_owner_info().getUser_nickname(),
                mRoomBean.getUser_role_flg(),
                mRoomBean.getShare(),
                ((HnRoomFragment) mFragments.get(1)).getHostUserId())
                .setOnLeaveRoomListener(new HnRoomShareAndOtherDialog.OnLeaveRoomListener() {
                    @Override
                    public void leaveRoom(HnRoomExitModel model) {
                        leaveActivityRoom();
                        if (model.getD() == null || TextUtils.isEmpty(model.getD().getRoom_id()) || !"Y".equals(model.getD().getIs_notify()))
                            return;
                        HnRoomExitCollectActivity.luncher(HnRoomActivity.this, model.getD().getRoom_id(), model.getD().getRoom_name(), model.getD().getRoom_cover());
                    }

                    @Override
                    public void sealRoom() {
                        HnRoomSealRoomDialog.newInstance(mRoomId).show(getSupportFragmentManager(), "seal");
                    }
                }).show(getSupportFragmentManager(), "shareAndOther");
    }

    private void exitRoom() {
        mRoomBiz.leaveRoom(mRoomId, new BaseRequestStateListener() {
            @Override
            public void requesting() {
            }

            @Override
            public void requestSuccess(String type, String response, Object obj) {
                if (isFinishing()) return;
                HnRoomExitModel model = (HnRoomExitModel) obj;
                leaveActivityRoom();
                if (model.getD() == null || TextUtils.isEmpty(model.getD().getRoom_id()) || !"Y".equals(model.getD().getIs_notify()))
                    return;
                HnRoomExitCollectActivity.luncher(HnRoomActivity.this, model.getD().getRoom_id(), model.getD().getRoom_name(), model.getD().getRoom_cover());
            }

            @Override
            public void requestFail(String type, int code, String msg) {
                if (isFinishing()) return;
                HnToastUtils.showBottomToast(msg);
            }
        });
    }

    private void initViewPager(int mStatusBar) {
        if (mRoomBean == null) {
            finish();
            return;
        }
        mFragments.clear();
        if (TextUtils.isEmpty(mRoomId) || "0".equals(mRoomId))
            mRoomId = mRoomBean.getRoom_id();
        mRoomBean.setFirstJoin(mIsJoin);
        mFragments.add(HnRoomUserParentFragment.newInstance(mRoomId, mRoomBean));
        mFragments.add(HnRoomFragment.newInstance(mRoomId, mRoomBean, mIsJoin, mFromFloat));
        mFragments.add(HnRoomChatFragment.newInstance(mRoomId, mRoomBean, mIsJoin));

        mViewPager.setAdapter(new ViewPagerAdapter(getSupportFragmentManager()));
        mViewPager.setOffscreenPageLimit(3);
        mViewPager.setCurrentItem(1);

        if (mFragments.size() > 2) {
            ((HnRoomUserParentFragment) mFragments.get(0)).resetMarginTop(mStatusBar);
            ((HnRoomFragment) mFragments.get(1)).resetMarginTop(mStatusBar);
            ((HnRoomChatFragment) mFragments.get(2)).resetMarginTop(mStatusBar);
        }
    }

    @Override
    public void getInitData() {
        mRedpacketView = View.inflate(this, R.layout.layout_redpacket, null);
        mIvRedpacket = mRedpacketView.findViewById(R.id.mIvRedpacket);
        mTvRedpacketCount = mRedpacketView.findViewById(R.id.mTvRedpacketCount);
        mIvRedpacketAnim = mRedpacketView.findViewById(R.id.mIvRedpacketAnim);
        mIvRedpacket.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mIvRedpacket != null) {
                    mIvRedpacket.setEnabled(false);
                }
                if (mTimeCount != null) {
                    mTimeCount.cancel();
                    mTimeCount = null;
                }
                getRedpacket();
            }
        });
        initSvgaAnim();
        setImConnectState(0);
        setRoomMessage();

        if (HnEmulatorCheckUtil.getSingleInstance().readSysProperty(this)) {
            HnPrefUtils.setBoolean(HnEmulatorCheckUtil.DEVICE_NOT_REAL, true);
        }

        if (mRoomBean != null && "0".equals(mRoomBean.getRand_reward_start_duration())) {
            startSvgaAnim();
        }
        if (mRoomBean != null) {
            setRoomBg(mRoomBean.getRoom_category(), mRoomBean.getRoom_background());
        }
       /* if (mRoomBean != null && "Y".equals(mRoomBean.getRoom_party_flg())) {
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
            startFreeGiftCountDown(mRoomBean.getHeart_gift_duration());
        } else {
            mLlFreeGift.setVisibility(View.GONE);
        }*/

        //初始化顶部三个头
        initTopHeadRv();
    }

    private void initTopHeadRv() {
        if (mRoomBean == null || mRoomBean.getWeek_rank_top_avatar() == null || TextUtils.isEmpty(mRoomBean.getWeek_rank_top_avatar()))
            return;
        if (rvRankHead != null && mHeadData != null) {
            mHeadData.clear();
            mHeadData.addAll(Arrays.asList(mRoomBean.getWeek_rank_top_avatar().split(",")));
            checkHeadData();
            mHeadAdapter = new CommRecyclerAdapter() {
                @Override
                public int getItemCount() {
                    return 3;
                }

                @Override
                protected void onBindView(BaseViewHolder holder, int position) {
                    if (position >= mHeadData.size()) return;
                    ImageView ivRoomRankBorder = holder.getView(R.id.ivRoomRankBorder);
                    FrescoImageView ivRoomRankHead = holder.getView(R.id.ivRoomRankHead);
                    switch (position) {
                        case 0:
                            ivRoomRankBorder.setImageResource(R.drawable.icon_room_party_rank_1);
                            if (TextUtils.isEmpty(mHeadData.get(position))) {
                                FrescoExtKt.setControllerDefRes(ivRoomRankHead, R.drawable.icon_room_party_rank_seat_1);
                            } else {
                                FrescoExtKt.setControllerDefUrlNoPlace(ivRoomRankHead, mHeadData.get(position));
                            }
                            break;
                        case 1:
                            ivRoomRankBorder.setImageResource(R.drawable.icon_room_party_rank_2);
                            if (TextUtils.isEmpty(mHeadData.get(position))) {
                                FrescoExtKt.setControllerDefRes(ivRoomRankHead, R.drawable.icon_room_party_rank_seat_2);
                            } else {
                                FrescoExtKt.setControllerDefUrlNoPlace(ivRoomRankHead, mHeadData.get(position));
                            }
                            break;
                        case 2:
                            ivRoomRankBorder.setImageResource(R.drawable.icon_room_party_rank_3);
                            if (TextUtils.isEmpty(mHeadData.get(position))) {
                                FrescoExtKt.setControllerDefRes(ivRoomRankHead, R.drawable.icon_room_party_rank_seat_3);
                            } else {
                                FrescoExtKt.setControllerDefUrlNoPlace(ivRoomRankHead, mHeadData.get(position));
                            }
                            break;
                    }
                }

                @Override
                protected int getLayoutID(int position) {
                    return R.layout.adapter_room_top_head_item;
                }
            };
            mHeadAdapter.setOnItemClickListener(new OnItemClickListener() {
                @Override
                public void onItemClick(int position) {
                    HnRoomRankActivity.luncher(HnRoomActivity.this, mRoomId);
                }
            });
            rvRankHead.setHasFixedSize(true);
            rvRankHead.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
            rvRankHead.setAdapter(mHeadAdapter);
        }
    }

    public void updateHeadRank(String newRank) {
        if (mHeadAdapter != null && mHeadData != null && !TextUtils.isEmpty(newRank)) {
            List<String> newHeads = new ArrayList<>(Arrays.asList(newRank.split(",")));
            while (newHeads.size() < 3) newHeads.add("");
            if (mHeadData.equals(newHeads)) return;
            mHeadData.clear();
            mHeadData.addAll(newHeads);
            checkHeadData();
            mHeadAdapter.notifyDataSetChanged();
        }
    }

    private void checkHeadData() {
        if (mHeadData != null) {
            if (mHeadData.size() == 0) {
                mHeadData.add("");
                mHeadData.add("");
                mHeadData.add("");
            } else if (mHeadData.size() == 1) {
                mHeadData.add("");
                mHeadData.add("");
            } else if (mHeadData.size() == 2) {
                mHeadData.add("");
            }
        }
    }

    public void setRoomCollect(String flg) {
        if (mRoomBean != null) mRoomBean.setCollect_flg(flg);
        if (mTvCollect != null) {
            if ("Y".equals(flg)) mTvCollect.setVisibility(View.GONE);
            mTvCollect.setSelected("Y".equals(flg));
        }
    }

    public void setRoomCoinRank(String coin) {
        if (mTvRoomCoinRank != null) {
            mTvRoomCoinRank.setText("贡献 " + coin);
        }
    }

    private long mClickShowGiftTime = 0;

    public void showGiftDialog(boolean mFreeGiftPacketPopShow) {
        if (System.currentTimeMillis() - mClickShowGiftTime < 1200) {
            return;
        }
        mClickShowGiftTime = System.currentTimeMillis();
        HnGiftDialog.newInstance(mRoomId, null, null, null,
                ((HnRoomFragment) mFragments.get(1)).getMicSeatUser(), HnGiftDialog.SendRoomMic, false, true,
                mRoomBean.getRed_envelope_flg(), mFreeGiftPacketPopShow).show(getSupportFragmentManager(), "gift");
    }

    public void showGiftDialog(boolean mFreeGiftPacketPopShow, boolean showGuide) {
        if (System.currentTimeMillis() - mClickShowGiftTime < 1200) {
            return;
        }
        mClickShowGiftTime = System.currentTimeMillis();
        HnGiftDialog.newInstance(mRoomId, null, null, null,
                ((HnRoomFragment) mFragments.get(1)).getMicSeatUser(), HnGiftDialog.SendRoomMic, false, true,
                mRoomBean.getRed_envelope_flg(), mFreeGiftPacketPopShow, true).show(getSupportFragmentManager(), "gift");
    }


    public void clickKnown(View view) {

    }

    public void showUserDialog(String userId, boolean isOtherRoom) {
        if (TextUtils.isEmpty(userId)) return;
        if (mFragments.size() > 2 && mFragments.get(1) instanceof HnRoomFragment) {
            ((HnRoomFragment) mFragments.get(1)).showUserDialogInPk(userId, isOtherRoom);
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

    public void setCompleteLeaveRoom(boolean completeLeaveRoom) {
        this.mCompleteLeaveRoom = completeLeaveRoom;
    }

    public void updateRoomBg(String img, String svgaImg) {
        if (mRoomBean == null) return;
        mRoomBean.setRoom_background_img(img);
        mRoomBean.setRoom_background_source(svgaImg);
    }

    public void setRoomBg(String tip, int position) {
        if (mRoomBean != null) {
            mRoomBean.setRoom_category(tip);
            mRoomBean.setRoom_background(position);
            TtRoomConstans.setRoomBg(mIvRoomBg, mSVGARoomBg, mRoomBean.getRoom_background_img(), mRoomBean.getRoom_background_source());
        }
//        if (mIvRoomBg != null) mIvRoomBg.setImageResource(R.drawable.icon_room_bg_1);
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
            mBigGift.setDanAction(mBigGiftActionManager);
            mBigGift.setCurrentRoomId(mRoomId);
            mBigGiftActionManager.addChannel(mBigGift);
        }
        mBigGiftActionManager.addDanmu(bean);
    }

    /**
     * 飘屏公告
     *
     * @param bean
     */
    public void addRoomNotifyAnim(HnRoomNotifyBean bean) {
        if (mNotifyManager == null)
            mNotifyManager = new TtRoomNotifyManager(mFrameNotify, this);
        mNotifyManager.addRoomNotify(bean);
    }

    public void clearRoomNotifyAnim() {
        if (mNotifyManager != null)
            mNotifyManager.clearAllData();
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
            // 视频左右对齐（rgb左\alpha右）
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
        ((HnRoomUserParentFragment) mFragments.get(0)).setIdAdmin(idAdmin);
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
        if (isFinishing() || mRoomBean == null) return;
        mTvName.setText(mRoomBean.getRoom_name());
        mTvName.setSelected(true);
        mTvRoomId.setText("" + mRoomBean.getRoom_number());
        mTvOnlineNum.setText(mRoomBean.getRoom_online_count() + "");
        setRoomTip();
        setRoomTitlePwdIcon(mRoomBean.getRoom_auth_flg());

    }

    private TtEnterRoomMessageModel.DBean getRoomBean() {
        return ((HnRoomFragment) mFragments.get(1)).getRoomBean();
    }

    private void setRoomTip() {
    }

    public void setRoomTitlePwdIcon(String pwdFlg) {
        if (mTvOnlineNum == null) return;
        if ("Y".equals(pwdFlg)) {
            mTvOnlineNum.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.icon_room_lock, 0);
        } else {
            mTvOnlineNum.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }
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
        if (mTvOnlineNum != null) mTvOnlineNum.setText(mRoomBean.getRoom_online_count() + "");
    }

    public void changeRoomOnlineNum(String num) {
        try {
            mRoomBean.setRoom_online_count(Integer.parseInt(num));
        } catch (Exception e) {
        }
        if (mTvOnlineNum != null) mTvOnlineNum.setText(mRoomBean.getRoom_online_count() + "");
    }

    public boolean ismIsShutUp() {
        return mIsShutUp;
    }

    public void setmIsShutUp(boolean mIsShutUp) {
        this.mIsShutUp = mIsShutUp;
    }

    @OnClick({R.id.mIvBack, R.id.mIvMore, R.id.mTvCollect, R.id.mTvRoomCoinRank})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvRoomCoinRank:
                HnRoomRankActivity.luncher(this, mRoomId);
                break;
            case R.id.mTvCollect:
                ((HnRoomFragment) mFragments.get(1)).setCollect(mRoomBean.getCollect_flg());
                break;
            case R.id.mIvBack:
                smallRoom();

                break;
            case R.id.mIvMore:
                if (!showCanClickTouch()) return;
                if (mRoomBean == null) return;
                if (drawerLayout != null) {
                    drawerLayout.openDrawer(GravityCompat.END, true);
                }
                break;


        }
    }

    private void leaveActivityRoom() {
        if (isFinishing()) return;
        setCompleteLeaveRoom(true);
        if (!mFragments.isEmpty()) {
            ((HnRoomFragment) mFragments.get(1)).setUserLeaveChannel();
        }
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
        if (!isFinishing()) {
            mLastStopTime = System.currentTimeMillis();
        }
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
        checkRoomGroupOnResume();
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

    private void checkRoomGroupOnResume() {
        Log.e("----check room","star:"+mRoomId);
        if (TextUtils.isEmpty(mRoomId)) return;
        if (System.currentTimeMillis() - mLastStopTime < CHECK_ROOM_GROUP_BACKGROUND_TIME) return;
        mLastStopTime = 0L;
        if (mCheckingRoomGroup) return;
        if (!HnImInit.ensureStarted(getApplicationContext())) {
            HnWriteLogSDCard.writeLog(TAG, "skip check room im group roomId=" + mRoomId + ",msg=" + HnImInit.getSdkUnavailableMessage());
            return;
        }
        if (HnUserControl.getInstance().isImNotLogin()) {
            Log.e("----check room","isImNotLogin"+mRoomId);
            reconnectCurrentRoomImGroup();
            return;
        }
        mCheckingRoomGroup = true;
        V2TIMManager.getGroupManager().getJoinedGroupList(new V2TIMValueCallback<List<V2TIMGroupInfo>>() {
            @Override
            public void onSuccess(List<V2TIMGroupInfo> groupInfoList) {
                Log.e("----check room","groupInfoList:"+new Gson().toJson(groupInfoList));
                mCheckingRoomGroup = false;
                if (isFinishing()) return;
                boolean inCurrentRoom = false;
                if (groupInfoList != null) {
                    for (V2TIMGroupInfo groupInfo : groupInfoList) {
                        if (groupInfo != null && mRoomId.equals(groupInfo.getGroupID())) {
                            Boolean isOnline = getGroupSelfOnline(groupInfo);
                            Log.e("----check room", "groupSelfInfo isOnline:" + isOnline);
                            if (Boolean.TRUE.equals(isOnline)) {
                                inCurrentRoom = true;
                                break;
                            }
                        }
                    }
                }
                if (!inCurrentRoom) {
                    Log.e("----check room","reconnectCurrentRoomImGroup");
                    reconnectCurrentRoomImGroup();
                }
            }

            @Override
            public void onError(int code, String desc) {
                mCheckingRoomGroup = false;
                Log.e("----check room","check room im group error roomId=" + mRoomId + ",code=" + code + ",msg=" + desc);
                HnWriteLogSDCard.writeLog(TAG, "check room im group error roomId=" + mRoomId + ",code=" + code + ",msg=" + desc);
                if (HnUserControl.getInstance().isImNotLogin()) {
                    reconnectCurrentRoomImGroup();
                }
            }
        });
    }

    private Boolean getGroupSelfOnline(V2TIMGroupInfo groupInfo) {
        if (groupInfo == null) return null;
        try {
            java.lang.reflect.Method getGroupInfoMethod = groupInfo.getClass().getDeclaredMethod("getGroupInfo");
            getGroupInfoMethod.setAccessible(true);
            Object innerGroupInfo = getGroupInfoMethod.invoke(groupInfo);
            if (innerGroupInfo == null) return null;

            java.lang.reflect.Method getGroupSelfInfoMethod = innerGroupInfo.getClass().getMethod("getGroupSelfInfo");
            Object groupSelfInfo = getGroupSelfInfoMethod.invoke(innerGroupInfo);
            if (groupSelfInfo == null) return null;

            java.lang.reflect.Method isOnlineMethod = groupSelfInfo.getClass().getMethod("isOnline");
            Object isOnline = isOnlineMethod.invoke(groupSelfInfo);
            return isOnline instanceof Boolean ? (Boolean) isOnline : null;
        } catch (Exception e) {
            HnWriteLogSDCard.writeLog(TAG, "parse groupSelfInfo isOnline error roomId=" + mRoomId, e);
            return null;
        }
    }

    private void reconnectCurrentRoomImGroup() {
        if (TextUtils.isEmpty(mRoomId) || isFinishing()) return;
        setImConnectState(2);
        EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Room_Heart_Reconnect_IM, mRoomId));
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
        stopRoomBigGiftVideo();
        mSvgaLifecycleController.release();
        super.onDestroy();
        if (mIvRoomBg != null) {
            mIvRoomBg.setImageDrawable(null);
        }
        if (mSVGARoomBg != null && mSVGARoomBg.getVisibility() == View.VISIBLE) {
            mSVGARoomBg.stopAnimation(true);
            mSVGARoomBg.clearAnimation();
            mSVGARoomBg.clear();
        }
    }

    private boolean mRoomResourcesReleased;

    private void onDestroyEvent() {
        if (mRoomResourcesReleased) return;
        mRoomResourcesReleased = true;
        if (EventBus.getDefault().isRegistered(this)) EventBus.getDefault().unregister(this);

        closeHeartBeatObservable();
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
            mSVGARedPacket.clear();
        }
        if (mRoomBlindAnimManager != null) {
            mRoomBlindAnimManager.clearAll();
            mRoomBlindAnimManager = null;
        }
        if (mBigGiftActionManager != null) {
            mBigGiftActionManager.clearAll(true);
            mBigGiftActionManager = null;
        }
        if (mNotifyManager != null) {
            mNotifyManager.clearAllData();
            mNotifyManager = null;
        }
        if (mMountManager != null) {
            mMountManager.clearAllData();
            mMountManager = null;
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
            bean.setHostIsLive(false);
            FloatingView.setFloatData(bean);
            closeHeartBeatObservable();
            FloatingView.get().add(mRoomId);
            FloatingView.get().setData(bean);
            if (isFinish) {
                if (mFragments.size() > 1 && mFragments.get(1) instanceof HnRoomFragment) {
                    ((HnRoomFragment) mFragments.get(1)).finishAddPublicChatData();
                }
                if (HnAppManager.getInstance().getActivity(HnMainActivity.class) == null) {
                    openActivity(HnMainActivity.class);
                }
                finish();
            }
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
                    HnWriteLogSDCard.writeLog(TAG, "玩柚房心跳：" + aLong, null);
                    if (WebSocketHandler.getInstance().haveWebSocket()) {
                        if (mGson == null) {
                            mGson = new Gson();
                        }
                        WebSocketHandler.getInstance().sendRoomHeart("玩柚房心跳", mGson.toJson(new WebSocketSendModel(WebSocketCodeAndType.getInstance().TYPE_Room_Heart, new WebSocketSendModel.PBean(mRoomId))), aLong < 3);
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

    private boolean mHeartIsSmooth = true;//心跳是否顺畅

    private void heartBeat() {
        if (!mHeartIsSmooth) return;
        mHeartIsSmooth = false;
        OkGo.getInstance().cancelTag(TAG);
        HnWriteLogSDCard.writeLog(TAG, "玩柚房心跳：start", null);
        OkGo.<HnRoomHeartBeatModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_HEARTBEAT))
                .params("room_id", mRoomId)
                .retryCount(0)
                .tag(TAG)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomHeartBeatModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomHeartBeatModel model, String response) {
                        mHeartIsSmooth = true;
                        HnLogUtils.e("heartBeat", "玩柚房success");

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
                        mHeartIsSmooth = true;
                    }
                });
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void heartBeatSuccess(HnRoomHeartBeatModel.DBean model) {
        if (model == null || !mRoomId.equals(model.getRoom_id())) return;
        if ( HnUserControl.getInstance().isImNotLogin()) {
            setImConnectState(2);
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Room_Heart_Reconnect_IM, mRoomId));
        }
        mCanGetFreeGift = "Y".equals(model.getHeart_gift_flg());
        if (mFragments.size() > 1 && model.getPk_step() >= 0 && mFragments.get(1) instanceof HnRoomFragment) {
            ((HnRoomFragment) mFragments.get(1)).setPKStepChange(model.getPk_step());
        }

        if (!TextUtils.isEmpty(model.getLive_hot_rank())) {
            if (mFragments.size() > 1) {
                ((HnRoomFragment) mFragments.get(1)).changeRoomHotValue(model.getLive_hot_rank());
            }
        }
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
        if (drawerLayout == null || !drawerLayout.isDrawerOpen(GravityCompat.END)) {
            showFloatView(true);
        } else {
            drawerLayout.closeDrawer(GravityCompat.END, true);
        }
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
            mSVGARedPacket.setLoops(new Random().nextInt(3));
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
                        if (mIvRedpacket != null) {
                            mIvRedpacket.setEnabled(true);
                        }
                        if (mFlRedPacket != null) {
                            mFlRedPacket.removeAllViews();
                            mFlRedPacket.setVisibility(View.GONE);
                        }

                        EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Rand_Reward_Click, null));
                        if (model.getD() != null)
                            HnRoomRedpacketOpenSuccessDialog.getInstance(model.getD()).show(getSupportFragmentManager(), "redpacketOpenSuccess");
                        else
                            HnRoomRedpacketOpenFailDialog.getInstance().show(getSupportFragmentManager(), "redpacketOpenFail");
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        if (mIvRedpacket != null) {
                            mIvRedpacket.setEnabled(true);
                        }
                        if (HnServiceErrorUtil.CLICK_LINM==errCode) {
                            HnToastUtils.showCenterToast(msg);
                        } else {
                            if (mFlRedPacket != null) {
                                mFlRedPacket.removeAllViews();
                                mFlRedPacket.setVisibility(View.GONE);
                            }

                            EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Rand_Reward_Click, null));
                            HnRoomRedpacketOpenFailDialog.getInstance().show(getSupportFragmentManager(), "redpacketOpenFail");

                        }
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
                            ((HnRoomFragment) mFragments.get(1)).showFreeGiftPacketPop();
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

    private void closeFreeGiftCountDown() {
        if (mFreeGiftObservable != null) {
            mFreeGiftObservable.dispose();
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

    public void matchImMessage(HnRoomImMsgEntity object) {
        if (object == null || object.getData() == null) return;
        if (mFragments.size() >= 2) {
            ((HnRoomFragment) mFragments.get(1)).matchServerImOrSocketMsg(object);
        }
        sendGroupMsg(object);
    }

    private void sendGroupMsg(Object object) {
        if (mGson == null) mGson = new Gson();
        //向 TIMMessage 中添加自定义内容
        String json = mGson.toJson(object);

        HnWriteLogSDCard.writeLog("玩柚房推送消息", json);
        ChatSendMessageUtil.getInstence().sendGroupMessage(mRoomId, json, new ChatSendMessageUtil.OnMessageSendListener() {
            @Override
            public void onSuccess(MessageInfo messageInfo, V2TIMMessage msg, String isStranger) {
                HnWriteLogSDCard.writeLog("玩柚房sendGroupMsg", "matchImMessage---发送消息成功");

            }

            @Override
            public void onFailure(int code, String desc, V2TIMMessage msg, MessageInfo messageInfo, boolean forbid) {

            }
        });

    }

    private Gson mGson;


    private HnRoomImGiftMsgEntity item;
    private HnRoomImGiftMsgEntity item2;

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void sendGift(HnSendGiftModel model) {
        if (model == null || model.getD() == null) {
            return;
        }

        if (model.getD().getMsg_push_data() != null && model.getD().getMsg_push_data().getData() != null) {
            if (mFragments.size() >= 2) {
                ((HnRoomFragment) mFragments.get(1)).onReceiveGiftMsg(model.getD().getMsg_push_data());
            }
            sendGroupMsg(model.getD().getMsg_push_data());
        } else if (model.getD().getPush_data_user() != null && !model.getD().getPush_data_user().isEmpty()) {
            for (HnRoomImGiftMsgEntity.DataBean e : model.getD().getPush_data_user()) {
                if (e == null) return;

                item = new HnRoomImGiftMsgEntity(HnConstants.RoomImMsg.Send_Treasure_User, e);
                if (mFragments.size() >= 2) {
                    ((HnRoomFragment) mFragments.get(1)).onReceiveGiftMsg(item);
                }
                sendGroupMsg(item);

            }

        } else if (model.getD().getPush_data() != null && !model.getD().getPush_data().isEmpty()) {
            for (HnRoomImGiftMsgEntity.DataBean e : model.getD().getPush_data()) {
                if (e == null) return;
                item = new HnRoomImGiftMsgEntity(HnConstants.RoomImMsg.Send_Gift, e);
                if (mFragments.size() >= 2) {
                    ((HnRoomFragment) mFragments.get(1)).onReceiveGiftMsg(item);
                }

                sendGroupMsg(item);
            }
        }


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
                ((HnRoomFragment) mFragments.get(1)).onReceiveMsg(0, mGson.toJson(bean.getD().getMsg_push_data()), null);
            }
            sendGroupMsg(bean.getD().getMsg_push_data());
            return;
        }
        TtRoomSendMessageModel bean = (TtRoomSendMessageModel) model.getData();
        if (bean == null || bean.getD() == null || bean.getD().getMsg_push_data() == null) {
            return;
        }
        matchImMessage(bean.getD().getMsg_push_data());
    }

    @Override
    public void requesting() {
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mRoomBiz == null) {
            return;
        }
        if (mRoomBiz.RoomPartyRandom.equals(type)) {
            HnRoomPartyRandomModel model = (HnRoomPartyRandomModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
                return;
            }
            if (mDrawerRoomAdapter != null) {
                mDrawerRoomAdapter.setList(model.getD().getList());
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mRoomBiz == null) {
            return;
        }
        if (mRoomBiz.RoomPartyRandom.equals(type)) {
            if (!TextUtils.isEmpty(msg)) {
                HnToastUtils.showBottomToast(msg);
            }
        }
    }

    public void clearPublicData() {
        if (mFragments.size() >= 3) {
            ((HnRoomChatFragment) mFragments.get(2)).clearPublicData();
        }
    }


}
