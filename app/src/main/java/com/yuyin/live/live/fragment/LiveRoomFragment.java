package com.yuyin.live.live.fragment;

import com.hn.library.utils.RoomPerformanceTrace;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Message;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.coorchice.library.SuperTextView;
import com.example.redpacketlibrary.activity.LyRedpacketDetailActivity;
import com.example.redpacketlibrary.bean.LyOpenModel;
import com.example.redpacketlibrary.dialog.LyRedpacketOpenDialog;
import com.hn.library.RoutePath;
import com.hn.library.Router;
import com.hn.library.config.LyRedpacketContents;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import com.hn.library.banner.convenientbanner.ConvenientBanner;
import com.hn.library.banner.convenientbanner.holder.CBViewHolderCreator;
import com.hn.library.base.BaseFragment;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.utils.HnColorfulNicknameUtil;
import com.hn.library.dialog.CommDialog;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.dialogDismissLis.HnOnDialogDismissBean;
import com.hn.library.dialogDismissLis.HnOnDialogDismissListener;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoGifListener;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.livedatabus.BusConstant;
import com.hn.library.livedatabus.LiveDataBus;
import com.hn.library.manager.HnAppManager;
import com.hn.library.network.HnNetworkUtils;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.permission.RuntimeRationale;
import com.hn.library.recycler.HnSpacesLinearDecoration;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.svga.SVGAUtilKt;
import com.hn.library.userguide.hightlight.HighLight;
import com.hn.library.userguide.hightlight.interfaces.HighLightInterface;
import com.hn.library.userguide.hightlight.position.OnBottomPosCallback;
import com.hn.library.userguide.hightlight.position.OnRightPosCallback;
import com.hn.library.userguide.hightlight.position.OnTopPosCallback;
import com.hn.library.userguide.hightlight.shape.RectLightShape;
import com.hn.library.utils.DateUtils;
import com.hn.library.utils.HnDateUtils;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnSystemUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.utils.checkEmulator.HnEmulatorCheckUtil;
import com.hn.library.view.HnHeadWearContainerView;
import com.hn.library.view.image.HnImageView;
import com.hn.library.view.poptransformerstip.ArrowGravity;
import com.hn.library.view.poptransformerstip.TipGravity;
import com.hn.library.view.poptransformerstip.TransformersTip;
import com.hn.library.view.roundbutton.RoundButton;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.lzy.okgo.OkGo;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.bean.HnChatFriendMsgBean;
import com.reslibrarytwo.bean.HnEmojiDownBean;
import com.reslibrarytwo.bean.HnEnterRoomRedpacketBean;
import com.reslibrarytwo.bean.HnGiftScrawlSendBean;
import com.reslibrarytwo.bean.HnImKnighthoodAllBean;
import com.reslibrarytwo.bean.HnImMessageBean;
import com.reslibrarytwo.bean.HnMediaFileInfo;
import com.reslibrarytwo.bean.HnRoomSayHiBean;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.event.ForestBossNotice;
import com.reslibrarytwo.event.ForestGiftNotice;
import com.reslibrarytwo.event.HnEmojiEvent;
import com.reslibrarytwo.event.HnGiftEvent;
import com.reslibrarytwo.event.HnRecomRoomViewEvent;
import com.reslibrarytwo.event.HnRoomPushConst;
import com.reslibrarytwo.event.HnRoomTopicEndEventBusBean;
import com.reslibrarytwo.event.HnRoomTopicEventBusBean;
import com.reslibrarytwo.event.SpaceTravelGiftNotice;
import com.reslibrarytwo.model.HnBroadCastCurrentModel;
import com.reslibrarytwo.model.HnBroadCastModel;
import com.reslibrarytwo.model.HnFansGroupInfoModel;
import com.reslibrarytwo.model.HnFansGroupJoinModel;
import com.reslibrarytwo.model.HnLiveRoomUserRejectModel;
import com.reslibrarytwo.model.HnMessageListDataModel;
import com.reslibrarytwo.model.HnNewUserRewardModel;
import com.reslibrarytwo.model.HnRecommendRoomModel;
import com.reslibrarytwo.model.HnRoomActivityBannerModel;
import com.reslibrarytwo.model.HnRoomChatRecordModel;
import com.reslibrarytwo.model.HnRoomIntimacyRelationModel;
import com.reslibrarytwo.model.HnRoomMicTimerModel;
import com.reslibrarytwo.model.HnRoomMsgModel;
import com.reslibrarytwo.model.HnRoomOrderSkillModel;
import com.reslibrarytwo.model.TtUserMessageDialogModel;
import com.hn.library.im.TCChatRoomMgr;
import com.tencent.imsdk.v2.V2TIMMessage;
import com.videolibrary.manager.HnEmojiDownManager;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.R;
import com.yuyin.live.room.dialog.HnRoomSuperHintInputDialog;
import com.yuyin.live.room.dialog.MoonDropDialog;
import com.yuyin.live.room.entity.HnRoomGameRewardBean;
import com.yuyin.live.room.game.DragonGiftNotice;
import com.yuyin.live.room.game.cattle.HnCattlePushModel;
import com.yuyin.live.room.model.pk.HnRoomGameDetailtModel;
import com.yuyin.live.ui.gift.anim.box.AnimMessage;
import com.yuyin.live.ui.gift.anim.box.LPAnimationManager;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.ui.setting.activity.HnRealNameActivity;
import com.yuyin.live.ui.setting.activity.HnRealNameStateActivity;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.biz.HnBroadCastBiz;
import com.yuyin.live.biz.HnFansGroupBiz;
import com.yuyin.live.biz.HnNuggetBiz;
import com.yuyin.live.biz.HnRoomBiz;
import com.yuyin.live.biz.HnRoomTopicBiz;
import com.yuyin.live.ui.account.HnFirstRechargeActivityController;
import com.hn.library.ext.ExtKt;
import com.hn.library.ext.SVGALoadUtilKt;
import com.yuyin.live.ui.fansgroup.dialog.HnFansGroupSignDialog;
import com.yuyin.live.ui.fansgroup.dialog.HnFansGroupUserNotJoinDialog;
import com.yuyin.live.floatingview.FloatingView;
import com.yuyin.live.room.fragment.HnRoomBroadCastFragment;
import com.yuyin.live.ui.gift.anim.GiftAnimationControl;
import com.yuyin.live.ui.gift.anim.GiftFrameLayout;
import com.yuyin.live.ui.gift.anim.GiftModel;
import com.yuyin.live.ui.gift.biganim.HnBigGiftBean;
import com.yuyin.live.ui.gift.biganim.scrawl.GraffitiPosition;
import com.yuyin.live.ui.inputdialog.HnInputTextDialog;
import com.yuyin.live.ui.inputdialog.HnOnInputTextSendListener;
import com.yuyin.live.live.HnLiveRoomGiftActivity;
import com.yuyin.live.live.LiveRoomActivity;
import com.yuyin.live.live.LiveRoomStartSetMessageActivity;
import com.yuyin.live.live.bean.HnEndLiveCommondModel;

import com.yuyin.live.live.bean.HnGuideEventBusBean;
import com.yuyin.live.live.bean.HnGuideModel;
import com.yuyin.live.live.bean.HnInviteOnSeatModel;
import com.yuyin.live.live.bean.HnLiveRoomNotifyFansModel;
import com.yuyin.live.live.bean.HnLiveRoomUpdateBgModel;
import com.yuyin.live.live.bean.topic.HnRoomTopicRebindModel;
import com.yuyin.live.live.biz.HnLiveBiz;
import com.yuyin.live.live.dialog.HnLiveRoomBgDialog;
import com.yuyin.live.live.dialog.HnLiveRoomHotInfoDialog;
import com.yuyin.live.live.dialog.HnLiveRoomLuckyBagDialog;
import com.yuyin.live.live.dialog.HnLiveRoomMoreFunDialog;
import com.yuyin.live.live.dialog.HnLiveRoomNoticePop;

import com.yuyin.live.live.dialog.HnLiveRoomSetTopicDialog;
import com.yuyin.live.live.dialog.HnLiveRoomTopicListDialog;
import com.yuyin.live.live.dialog.HnLiveRoomUserMsgDialog;
import com.yuyin.live.live.dialog.LiveRoomEndLiveCommondDialog;
import com.yuyin.live.live.dialog.pk.HnLiveRoomPkDialog;
import com.yuyin.live.live.dialog.pk.HnLiveRoomPkResultDialog;
import com.yuyin.live.live.fragment.pk.HnLiveRoomPkNowFragment;
import com.yuyin.live.ui.music.dialog.HnMusicHomeDialog;
import com.yuyin.live.room.utils.HnRoomMessageBuffer;
import com.yuyin.live.room.utils.RoomGiftMessageParser;
import com.yuyin.live.room.utils.RoomImMessageDispatcher;
import com.yuyin.live.room.utils.HnRoomPublicChatUtils;
import com.yuyin.live.room.utils.OnBufferMessagePollListener;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.utils.TtRoomJoinGroupUtil;
import com.yuyin.live.room.TtZegoInit;


import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.room.adapter.HnRoomPublicChatAdapter;
import com.yuyin.live.room.dialog.HnRoomFirstCardDialog;
import com.yuyin.live.room.dialog.HnRoomVolDialog;
import com.yuyin.live.room.dialog.radio.HnRoomGuardSuccessDialog;
import com.yuyin.live.room.dialog.mic.HnRoomInviteSeatDialog;
import com.yuyin.live.room.dialog.mic.HnRoomMicEmojiDialog;
import com.yuyin.live.room.dialog.mic.HnRoomMicRankAdminDialog;
import com.yuyin.live.room.dialog.mic.HnRoomMicRankUserDialog;
import com.yuyin.live.room.dialog.msg.HnRoomMsgChatDialog;
import com.yuyin.live.room.dialog.msg.HnRoomMsgListDialog;
import com.yuyin.live.room.dialog.order.HnRoomOrderPlayUserApplyOrDownDialog;
import com.yuyin.live.room.dialog.radio.HnRoomRadioGuardBuyDialog;
import com.yuyin.live.room.dialog.radio.HnRoomRadioGuardMicDialog;
import com.yuyin.live.room.dialog.team.HnRoomTeamApplyMicDialog;
import com.yuyin.live.room.dialog.game.HnRoomGameListDialog;
import com.yuyin.live.room.entity.HnFansGroupEntity;
import com.yuyin.live.room.entity.HnMicSeatLocationEntity;
import com.yuyin.live.room.entity.HnMicSeatVacancy;
import com.yuyin.live.room.entity.HnRoomImGiftMsgEntity;
import com.yuyin.live.room.entity.HnRoomImMsgEntity;
import com.yuyin.live.room.entity.HnRoomImPkEntity;
import com.yuyin.live.room.entity.HnRoomNotifyBean;
import com.yuyin.live.room.entity.HnRoomPublicChatBean;
import com.yuyin.live.room.entity.HnRoomTurntableRewardBean;
import com.yuyin.live.room.entity.TtSmallRoomGiftBean;
import com.yuyin.live.room.fragment.micseat.HnBaseMicSeatFragment;
import com.yuyin.live.room.fragment.micseat.HnMicSeatController;
import com.yuyin.live.room.fragment.pk.HnPkNowFragment;
import com.yuyin.live.room.game.nugget.HnNuggetDialog;
import com.reslibrarytwo.model.HnNuggetInfoModel;
import com.yuyin.live.room.game.nugget.model.HnNuggetPushModel;
import com.yuyin.live.room.manager.HnGetBitmapControl;
import com.yuyin.live.room.manager.HnGifListener;
import com.yuyin.live.room.manager.HnRedpacketAllManager;
import com.yuyin.live.room.manager.HnRoomRelationManager;
import com.yuyin.live.room.manager.TtEnterRoomManager;
import com.yuyin.live.room.manager.TtKnighthoodUpgradManager;
import com.yuyin.live.room.manager.TtRoomGiftManager;
import com.yuyin.live.room.manager.TtRoomNotifyManager;
import com.yuyin.live.room.model.HnAcceptPkInviteModel;
import com.yuyin.live.room.model.HnRoomEnterInfoModel;
import com.yuyin.live.room.model.HnFragmentCollectBoostMessage;
import com.yuyin.live.room.model.HnFragmentCollectDropMessage;
import com.yuyin.live.room.model.RoomMsgSendModel;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;
import com.yuyin.live.room.model.TtRoomMicOperateModel;
import com.yuyin.live.room.model.TtRoomSendMessageModel;
import com.yuyin.live.room.music.HnMusicPlayBus;
import com.yuyin.live.room.music.util.ZegoMusicPlayCallback;
import com.yuyin.live.room.music.util.ZegoMusicPlayer;
import com.yuyin.live.room.music.util.ZegoResultCode;
import com.yuyin.live.room.view.HnSpeakHaloAnimator;
import com.yuyin.live.room.view.MoonDropEntryView;
import com.yuyin.live.room.view.RoomGiftLayout;
import com.yuyin.live.ui.web.HnWebDialog;
import com.yuyin.live.utils.CommonUtil;
import com.yuyin.live.widget.HnBannerRecomRoomHolderView;
import com.yuyin.live.widget.HnBannerRoomHolderView;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

import butterknife.BindView;
import butterknife.OnClick;
import im.zego.zegoexpress.callback.IZegoEventHandler;
import im.zego.zegoexpress.constants.ZegoPublisherState;
import im.zego.zegoexpress.constants.ZegoRoomState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import pl.droidsonroids.gif.GifDrawable;
import com.hn.library.fresco.SizedGifDrawable;
import com.opensource.svgaplayer.utils.AnimationTargetSize;
import pl.droidsonroids.gif.GifImageView;

/**
 * 房间
 */

public class LiveRoomFragment extends BaseFragment implements BaseRequestStateListener,
        TCChatRoomMgr.TCChatRoomListener, HnMicSeatController, ZegoMusicPlayCallback {
    private final int CANCLE_HOST_COUNTDOWN_TIMER = 0x0010021;//清除主持定时
    private final int COLLECT_ROOM_HINT = 0x0010022;//收藏房间提示
    private final int RECOMMEND_ROOM_DIALOG_DISMISS = 0x0010025;//取消推荐弹窗
    private final int ROOM_SHOW_NOTICE_POP_AUTO = 0x0010026;//自动弹出公告
    private final int ROOM_TO_SEAT_AUTO = 0x0010027;//自动显示引导上麦
    private final int FREE_GIFT_RANK_HOT_RESULT = 0x0010028;//热度结算弹窗消失
    private final int INVITE_USER_DIALOG_DISMISS = 0x0010029;//取消踩人弹窗
    private final int USER_ENTER_ROOM_ONE_MINUTE_REMIND = 0x0010030;//普通用户进房一分钟提醒

    private int COLLECT_ROOM_HINT_NUM = 0;

    @BindView(R.id.mKeyBoardLayout)
    RelativeLayout mKeyBoardLayout;


    @BindView(R.id.mIvMic)
    ImageView mIvMic;
    @BindView(R.id.mIvPrivateMsg)
    ImageView mIvPrivateMsg;
    @BindView(R.id.mIvGift)
    FrescoImageView mIvGift;


    @BindView(R.id.mFrameMicSeat)
    FrameLayout mFrameMicSeat;
    @BindView(R.id.mRecyclerMsg)
    RecyclerView mRecyclerMsg;


    //进入房间动画

    @BindView(R.id.mFlEnterRoom)
    FrameLayout mFlEnterRoom;

    @BindView(R.id.mRbHintNewMsg)
    RoundButton mRbHintNewMsg;


    @BindView(R.id.mBannerActivity)
    ConvenientBanner mBannerActivity;

    @BindView(R.id.mViewChat)
    View mViewChat;

    @BindView(R.id.mFlKninghtood)
    FrameLayout mFlKninghtood;

    @BindView(R.id.mRlAllRedpacket)
    RelativeLayout mRlAllRedpacket;
    @BindView(R.id.mTvRedracketTime)
    TextView mTvRedracketTime;
    @BindView(R.id.mTvRedpacketNum)
    SuperTextView mTvRedpacketNum;

    @BindView(R.id.mHScrollRedpacket)
    HorizontalScrollView mHScrollRedpacket;
    @BindView(R.id.mTvGoOtherRoom)
    TextView mTvGoOtherRoom;

    @BindView(R.id.mGiftFrame1)
    GiftFrameLayout mGiftFrame1;
    @BindView(R.id.mGiftFrame2)
    GiftFrameLayout mGiftFrame2;

    @BindView(R.id.mFrameNotify)
    FrameLayout mFrameNotify;

    //公告栏
    @BindView(R.id.hivEarning)
    TextView hivEarning;
    @BindView(R.id.mIvNoticeTitle)
    TextView mIvNoticeTitle;
    @BindView(R.id.moonDropEntry)
    MoonDropEntryView moonDropEntry;
    @BindView(R.id.mIvShareMusic)
    TextView mIvShareMusic;
    @BindView(R.id.mLlTop)
    LinearLayout mLlTop;
    //房主未开播中间卡片
    @BindView(R.id.rlUnLiveHostView)
    RelativeLayout rlUnLiveHostView;
    @BindView(R.id.mIvImgCover)
    FrescoImageView mIvImgCover;
    @BindView(R.id.tvLiveRoomName)
    TextView tvLiveRoomName;
    @BindView(R.id.tvLiveNow)
    TextView tvLiveNow;
    @BindView(R.id.tvGoldRank)
    TextView tvGoldRank;
    @BindView(R.id.mIvSoundEffect)
    ImageView mIvSoundEffect;


    @BindView(R.id.mIvPlayGame)
    HnImageView mIvPlayGame;
    //话题
    private View mTopicView;
    @BindView(R.id.ivTopicCard)
    ImageView ivTopicCard;
    private LinearLayout llTopicCardRoot;
    private FrescoImageView ivUserHeader;
    private TextView tvTopicCategory;
    private TextView tvCloseTopic;
    private TextView tvTopicNext;
    private TextView tvTopicContent;
    private HnLiveRoomTopicListDialog hnLiveRoomTopicListDialog;

    @BindView(R.id.flPkAndTopic)
    FrameLayout flPkAndTopic;

    @BindView(R.id.mRlSeatAndChat)
    RelativeLayout mRlSeatAndChat;
    @BindView(R.id.ivEmotion)
    ImageView ivEmotion;
    @BindView(R.id.tvFansGroup)
    TextView tvFansGroup;
    private HnFansGroupInfoModel mFansGroupInfoModel;
    //全服广播
    @BindView(R.id.flBroadCast)
    FrameLayout flBroadCast;
    private HnRoomBroadCastFragment mRoomBroadCastFragment;
    private HnBroadCastBiz mBroadCastBiz;

    private final static String TAG_PK = "mPkFrameLayout";
    private final static String TAG_BROADCAST = "broadCastFragment";

    @BindView(R.id.tvContribution)
    TextView tvContribution;

    @BindView(R.id.ivGameEnter)
    ImageView ivGameEnter;
    @BindView(R.id.ivFirstRechargeActivityEntry)
    ImageView mIvFirstRechargeActivityEntry;

    private int mCurrentTopicPosition = 0;//当前显示的topic位置
    private List<HnRoomTopicRebindModel> mTopicData = new ArrayList<>();
    private HnRoomTopicBiz mTopicBiz;

    private CountDownTimer mHostCountDownTimer, mRedpacketCountDownTimer;
    private HnFirstRechargeActivityController mFirstRechargeActivityController;

    private ObjectAnimator mEggAnimation;

    private Gson mGson;
    private final Set<String> handledMoonBoostMessages = new HashSet<>();
    private final Set<String> displayedMoonBoostMessages = new HashSet<>();
    private final Set<String> handledMoonDropMessages = new HashSet<>();
    private boolean moonBoostEntryShown;
    private HnFragmentCollectDropMessage.DataBean moonDropData;
    private final RoomGiftMessageParser giftMessageParser =
            new RoomGiftMessageParser(entity -> {
                if (mActivity == null || getActivity() == null || getView() == null
                        || mActivity.isFinishing()) return;
                onReceiveGiftMsg(entity);
            });
    private final RoomImMessageDispatcher imMessageDispatcher = new RoomImMessageDispatcher();
    @BindView(R.id.mLuckyBag)
    FrescoImageView mLuckyBag;
    /**
     * 说话动效
     */
    private HnSpeakHaloAnimator mPortraitAnimator;
    private List<HnRoomPublicChatBean> mPublicData;
    private HnRoomPublicChatAdapter mPublicChatAdapter;
    private float mScreenW = 0f;
    private float mScreenH = 0f;
    /**
     * 输入框
     */
    private HnInputTextDialog mInputDialog;
    /**
     * 如果我上麦 是否开启麦声
     */
    private boolean MINE_MIC_OPEN = false;
    /**
     * 我的麦被服务器关闭  ，自己不能打开
     */
    public boolean MINE_MIC_SERVER_OPEN = true;

    /**
     * 房间ID
     */
    private String mRoomId;
    private String mMyStreamId;
    /**
     * 房间信息
     */
    private TtEnterRoomMessageModel.DBean mRoomBean;
    private HnEnterRoomRedpacketBean.DataBean mRedpacketBean;
    /**
     * 主持位信息
     */
    private TtEnterRoomMessageModel.DBean.RoomSeatBean mHostMessage;

    /**
     * 是否正在麦上
     * 我的麦的位置 -1不在麦上   0主持位   1-8下面八个麦
     */
    private int mMineSeatPosition = -1;

    /**
     * 进场动画
     */
    private HnRedpacketAllManager mRedpacketAllManager;
    private TtEnterRoomManager mEnterRoomManager;
    private TtRoomGiftManager mGiftRoomManager;
    private TtRoomNotifyManager mNotifyManager;
    private TtKnighthoodUpgradManager mKnighthoodUpgradManager;
    private GiftAnimationControl mGiftAnimationControl;

    private int mRestartPublishStreamNum = 0;//重新推流次数

    private ZegoMusicPlayer mMusicManager;
    private HnMediaFileInfo mPlayMusicInfo;
    private boolean mIsPlayMusic = false;

    private HnRoomBiz mRoomBiz;
    private HnLiveBiz mLiveBiz;
    private HnFansGroupBiz mFansBiz;
    private TCChatRoomMgr mTcChatRoomListener;

    /**
     * 座位可点击判断
     */
    private HnRoomInviteSeatDialog mInviteSeatDialog;
    private boolean mRecyclerMsgScroll = false;
    private int mRecyclerMsgNewNum = 0;
    private boolean isFirstJoin = true, mFromFloat = false, mRoomAnimOpen = true;
    private long mClickTime = 0;
    private HnLiveRoomNoticePop mPopWindow;

    private HnBaseMicSeatFragment mSeatFragment;
    private HnRoomGuardSuccessDialog mGuardSuccessDialog;
    private List<HnRoomActivityBannerModel.DBean.ListBean> mBannerData;
    private List<HnRecommendRoomModel.DBean.ListBean> mBannerRecommRoomData;
    private int mImReconnectNum = 0;//IM一直再重连次数
    private String mNowRedpacketAllRoomId = "";//当前飘屏全局红包房间id

    private TtEnterRoomMessageModel.DBean.OrderDemandBean mOrderBean;

    private boolean isOnLive = false;//是否在直播
    private HnRoomMessageBuffer msgBuffer;
    private static final long PUBLIC_UI_BATCH_DELAY_MS = 32L;
    private final List<HnRoomPublicChatBean> mPendingPublicUiMessages = new ArrayList<>();
    private boolean mPublicUiFlushScheduled;
    private final Runnable mPublicUiFlushRunnable = this::flushPublicChatUi;

    private HnNuggetBiz mNuggetBiz;

    @BindView(R.id.mFlRelationRoom)
    FrameLayout mFlRelationRoom;
    private HnRoomRelationManager mRelationManager;

    private long currentCountdownTime = 0;

    public static LiveRoomFragment newInstance(String roomId, TtEnterRoomMessageModel.DBean bean, boolean mIsJoin) {
        return newInstance(roomId, bean, mIsJoin, false);
    }

    public static LiveRoomFragment newInstance(String roomId, TtEnterRoomMessageModel.DBean bean, boolean mIsJoin, boolean fromFloat) {
        Bundle bundle = new Bundle();
        LiveRoomFragment fragment = new LiveRoomFragment();
        bundle.putString("roomId", roomId);
        bundle.putParcelable("bean", bean);
        bundle.putBoolean("join", mIsJoin);
        bundle.putBoolean("fromFloat", fromFloat);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_live_room;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        mTcChatRoomListener = TCChatRoomMgr.getInstance();
        mTcChatRoomListener.setMessageListener(this);

        mScreenH = HnSystemUtils.getScreenH(mActivity);
        mScreenW = HnSystemUtils.getScreenW(mActivity);
        mRoomId = getArguments().getString("roomId");
        mMyStreamId = mRoomId + "_" + HnUserControl.getInstance().getUserId();
        mRoomBean = getArguments().getParcelable("bean");
        isFirstJoin = getArguments().getBoolean("join", mRoomBean.isFirstJoin());
        mFromFloat = getArguments().getBoolean("fromFloat", false);
        if (isFirstJoin) {
            HnPrefUtils.setBoolean(HnConstants.Setting.ROOM_SAVE_NOW_MIC_OPEN, false);
            HnPrefUtils.setBoolean(HnConstants.Setting.ROOM_FLOAT_MUSIC_PLAY, false);
        }

        TtZegoInit.getInstance().addIZegoEventHandler(zegoEventHandler);
        TtZegoInit.getInstance().setBuiltInSpeakerOn(true);

        mRoomBiz = new HnRoomBiz(mActivity);
        mRoomBiz.setListener(this);
        mLiveBiz = new HnLiveBiz(mActivity);
        mTopicBiz = new HnRoomTopicBiz();
        mFansBiz = new HnFansGroupBiz(mActivity);
        mFansBiz.setListener(this);
        mBroadCastBiz = new HnBroadCastBiz(mActivity);
        mBroadCastBiz.setListener(this);
        mNuggetBiz = new HnNuggetBiz();
        mNuggetBiz.setListener(this);
        initTopicView();
    }

    private void observeRoomBroadcast() {
        LiveDataBus.INSTANCE.with(BusConstant.Setting.ROOM_BROADCAST_FINISH).observeStick(getViewLifecycleOwner(), object -> {
            if (flBroadCast != null) {
                flBroadCast.setVisibility(View.GONE);
            }
            if (mRoomBroadCastFragment != null) {
                try {
                    if (getChildFragmentManager().findFragmentByTag(TAG_BROADCAST) != null) {
                        getChildFragmentManager().beginTransaction().remove(mRoomBroadCastFragment);
                    }
                    mRoomBroadCastFragment = null;
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            resetViewParams();
        }, true);
//        showFirstEnterRoomDialog("","测试礼物", "222");
    }

    private void initTopicView() {
        mTopicView = LayoutInflater.from(mActivity).inflate(R.layout.adapter_item_room_topic_card, null);
        llTopicCardRoot = mTopicView.findViewById(R.id.llTopicCardRoot);
        ivUserHeader = mTopicView.findViewById(R.id.ivUserHeader);
        tvTopicCategory = mTopicView.findViewById(R.id.tvTopicCategory);
        tvCloseTopic = mTopicView.findViewById(R.id.tvCloseTopic);
        tvTopicNext = mTopicView.findViewById(R.id.tvTopicNext);
        tvTopicContent = mTopicView.findViewById(R.id.tvTopicContent);

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        params.topMargin = HnUtils.dip2px(mActivity, 2);
        params.leftMargin = HnUtils.dip2px(mActivity, 15);
        params.rightMargin = HnUtils.dip2px(mActivity, 15);
        mTopicView.setLayoutParams(params);
    }

    public void updateRoomContribution(String coin) {
        if (tvContribution != null) {
            tvContribution.setText("" + coin);
        }
    }

    @Override
    public void onSendMicGift(String userId, String userName, String userAvatar) {

    }

    @Override
    public void onViewCreated(@NonNull View view, @androidx.annotation.Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        observeRoomBroadcast();
        initMicSeatFragment();
        mMusicManager = ZegoMusicPlayer.getInstance();
        mMusicManager.addMusicPlayCallback(this);



        MINE_MIC_OPEN = HnPrefUtils.getBoolean(HnConstants.Setting.ROOM_SAVE_NOW_MIC_OPEN, false);
        setMineMicOpen(MINE_MIC_OPEN);
        mIsPlayMusic = HnPrefUtils.getBoolean(HnConstants.Setting.ROOM_FLOAT_MUSIC_PLAY, false);

        mOrderBean = mRoomBean.getOrder_demand();
        if (mPublicData == null) {
            mPublicData = new ArrayList<>();
        }
        if (mFromFloat) {
            HnWriteLogSDCard.writeLog(LiveRoomFragment.class.getSimpleName(), "小窗恢复重连IM roomId=" + mRoomId, null);
        }
        joinRoomGroup(mFromFloat);
        initAdapter();
        initOther();
        initListener();
        if (meIsHost()) {
            MINE_MIC_OPEN = true;
            setMineMicOpen(MINE_MIC_OPEN);
            setMineSeatPostion(0);
        }

        setRoomCoinRank(mRoomBean.getRoomHotInfoValue());

        if (ivGameEnter != null) {
            if (!(mRoomBean == null || !"Y".equals(mRoomBean.getEgg_open_flg()))) {
                ivGameEnter.setVisibility(View.VISIBLE);
                if (mActivity != null) {
//                    FrescoExtKt.setGlideGif(ivGameEnter, R.drawable.icon_nugget_luck_tool_silver);
                }
            } else {
                ivGameEnter.setVisibility(View.GONE);
            }

            ExtKt.onClick(ivGameEnter, 1000, imageView -> {
                if(mRoomBean==null)return  null;
                Bundle bundle = new Bundle();
                bundle.putString("roomId", mRoomId);
                Router.Companion.openDialogScene(mActivity, RoutePath.gameList, bundle);
                return null;
            });
        }
    }


    private void initListener() {
        if (getIvHost() != null) {
            getIvHost().setOnClickListener(new View.OnClickListener() {//主持头像
                @Override
                public void onClick(View v) {
                    if (mRoomBean == null) return;
                    clickHostSeat();
                }
            });
        }
        if (tvGoldRank != null) {
            ExtKt.onClick(tvGoldRank, 1000, textView -> {
                HnLiveRoomHotInfoDialog.Companion.newInstance(mRoomId).setOnEnterOtherRoomListener(roomId -> {
                    if (!TextUtils.isEmpty(roomId) && !mRoomId.equals(roomId)) {
                        HnRoomEnterActivity.luncher(mActivity, roomId, false, "", null);
                    }
                }).show(mActivity.getSupportFragmentManager(), "liveGiftRank");
                return null;
            });
        }
    }


    @Override
    protected void initData() {
        if (mRoomBean == null || mRoomBean.getRoom_seat() == null) {
            if (getActivity() != null)
                ((LiveRoomActivity) getActivity()).setCompleteLeaveRoom(true);
            setUserLeaveChannel();
            mActivity.finish();
            return;
        }

        applyRabbitWindowFromRoomData(mRoomBean);

        if (meIsHost()) {
            //主播视角
            mLuckyBag.setVisibility(View.GONE);
            FrescoExtKt.setControllerDefRes(mLuckyBag, R.drawable.icon_lucky_bag_enter);
        } else {
            //用户视角
            boolean isRichLevel = false;
            if (!TextUtils.isEmpty(HnUserControl.getInstance().getUserInfo().getUser_rich_level())) {
                int richLevel = Integer.parseInt(HnUserControl.getInstance().getUserInfo().getUser_rich_level());
                if (richLevel >= 4) {
                    isRichLevel = true;
                }
            }
            //正在直播，用户财富等级>=4级的情况下可见
            if (isOnLive() && isRichLevel) {
                mLuckyBag.setVisibility(View.GONE);
                FrescoExtKt.setControllerDefRes(mLuckyBag, R.drawable.icon_lucky_bag_enter, FrescoExtKt.Width_Size_Max);
            } else {
                mLuckyBag.setVisibility(View.GONE);
            }
        }

        if (mHostMessage == null) {
            mHostMessage = getHostMessage();
        }
        setRoomMessage();
        setSeatData();
        setRoomSoundState();
        setCollect();
        setMineEnterRoomAnim();
        initRoomMic();
        initRoomTopic();
        initGame();
        if (mBroadCastBiz != null) {
            mBroadCastBiz.getCurrentBroadCast();
        }

        //开始一分钟倒计时
        if (mHandler != null) {
            mHandler.sendEmptyMessageDelayed(USER_ENTER_ROOM_ONE_MINUTE_REMIND, 60 * 1000);
        }

        if (mFirstRechargeActivityController == null) {
            mFirstRechargeActivityController = new HnFirstRechargeActivityController(this, mIvFirstRechargeActivityEntry);
            mFirstRechargeActivityController.start();
        }
        if (!"Y".equals(mRoomBean.getUser_follow_flg()) && !meIsHost()) {
            mHandler.sendEmptyMessageDelayed(COLLECT_ROOM_HINT, 30 * 1000);
        }
        if (mRoomBean.getRed_envelope() != null) {
            setRedpacketData(mRoomBean.getRed_envelope().getData());
        }
        mRoomBiz.getActivityBanner();

        if (TextUtils.isEmpty(mRoomBean.getRoom_notice_word())) {
            mRoomBean.setRoom_notice_word("欢迎来到我的直播间，很高兴认识你！");
        }

        if (isFirstJoin) {
            if (meIsHost()) {
                mIvNoticeTitle.setVisibility(View.GONE);
            } else {
                mIvNoticeTitle.setVisibility(View.VISIBLE);
                if (!Hawk.contains(HnConstants.Setting.ROOM_SHOW_NOTICE_ROOM_ID)) {
                    String r = Hawk.get(HnConstants.Setting.ROOM_SHOW_NOTICE_ROOM_ID);
                    if (!mRoomId.equals(r)) {
                        if (!TtRoomConstans.userIsManage(mRoomBean.getUser_role_flg())) {
                            mHandler.sendEmptyMessageDelayed(ROOM_SHOW_NOTICE_POP_AUTO, 1500);
                        }
                    }
                }

            }
        }
//        if (HnUserControl.getInstance().showSkill()) {
//            mIvNoticeTitle.setVisibility(View.VISIBLE);
//        } else {
//            mIvNoticeTitle.setVisibility(View.GONE);
//        }

        if ("Y".equals(mRoomBean.getIn_room_pk_flg())) {
            mRoomBiz.getRoomPKInfo(mRoomId);
        }

        if (mGiftRoomManager == null && getRoomGiftLayout() != null) {
            mGiftRoomManager = new TtRoomGiftManager(getRoomGiftLayout(), mActivity, true, true);
        }
        if (mGiftAnimationControl == null) {
            mGiftAnimationControl = new GiftAnimationControl(mGiftFrame1, mGiftFrame2);
            mGiftAnimationControl.setGiftAnimationEndListener(new GiftAnimationControl.GiftAnimationEndListener() {
                @Override
                public void endAnimation(GiftModel model) {
                    if (model == null || model.getEntity() == null) return;
                    if (model.isHaveAnim()) {
                        showGiftAnim(model.getEntity(), model.getEntity().getUser_list(),
                                model.getEntity().getFuser(),
                                model.getEntity().getGift_id(),
                                model.getEntity().getGift_logo(),
                                model.getEntity().getGift_name(),
                                model.getEntity().getGift_source(),
                                model.getEntity().getGift_mp4_source(),
                                model.getEntity().getSpecial_gift_json_url(),
                                model.getEntity().getSingle_duration());
                        if (!TextUtils.isEmpty(model.getEntity().getTreasure_name())) {
                            addPublicChatData(
                                    new HnRoomPublicChatBean.Builder()
                                            .setItemType(HnRoomPublicChatBean.MSG_SEND_TREASURE_OPEN)
                                            .setUserId(model.getEntity().getFuser().getUser_id())
                                            .setUserName(model.getEntity().getFuser().getUser_nickname()).setUserColorfulNickname(model.getEntity().getFuser().getUser_colorful_nickname())
                                            .setUserSex(model.getEntity().getFuser().getUser_gender())
                                            .setUserMicId(model.getOtherId())
                                            .setUserMicName(model.getOtherName())
                                            .setGiftLogo(model.getGiftPic())
                                            .setGiftNumber(model.getGiftCuont() + "")
                                            .setGiftName(model.getEntity().getGift_name())
                                            .setTreasureIcon(model.getEntity().getTreasure_icon())
                                            .setTreasureNum(model.getEntity().getTreasure_number())
                                            .setTreasureName(model.getEntity().getTreasure_name())
                                            .build(), null
                            );
                        } else {
                            addPublicChatData(
                                    new HnRoomPublicChatBean.Builder()
                                            .setItemType(HnRoomPublicChatBean.MSG_SEND_GIFT)
                                            .setContent(model.getIntimacy_relation())
                                            .setUserId(model.getEntity().getFuser().getUser_id())
                                            .setUserName(model.getEntity().getFuser().getUser_nickname()).setUserColorfulNickname(model.getEntity().getFuser().getUser_colorful_nickname())
                                            .setUserSex(model.getEntity().getFuser().getUser_gender())
                                            .setUserMicId(model.getOtherId())
                                            .setUserMicName(model.getOtherName())
                                            .setGiftNumber(model.getGiftCuont() + "")
                                            .setGiftLogo(model.getEntity().getGift_logo())
                                            .setGiftName(model.getEntity().getGift_name())
                                            .build(), null
                            );
                        }
                    }

                }
            });
        }

        if (isFirstJoin) {
            mKeyBoardLayout.postDelayed(new Runnable() {
                @Override
                public void run() {
                    if (getActivity() == null || getActivity().isFinishing()) return;
                    List<HnRoomSayHiBean> hiData = new ArrayList<>();
                    if (mHostMessage != null && mHostMessage.haveUser() && !HnUserControl.getInstance().isMe(mHostMessage.getUser_id())) {
                        hiData.add(new HnRoomSayHiBean(mHostMessage.getUser_id(), mHostMessage.getUser_gender()));
                    }
                    List<HnMicSeatVacancy> mMicData = getMicSeatUserData();
                    for (HnMicSeatVacancy bean : mMicData) {
                        if (bean.getSeat() != null && bean.getSeat().haveUser()
                                && !HnUserControl.getInstance().isMe(bean.getSeat().getUser_id())) {
                            hiData.add(new HnRoomSayHiBean(bean.getSeat().getUser_id(), bean.getSeat().getUser_gender()));
                        }
                    }
                    if (hiData.size() == 0) return;
                    if (mGson == null) mGson = new Gson();
                    HnUserControl.getInstance().sayHi(HnUserControl.getInstance().SAYHI_Type_Enter_Room, "", "", mGson.toJson(hiData));
                    hiData.clear();
                    hiData = null;
                }
            }, mRoomBean.getSay_hi_stay_duration() * 1000);
        }

        if (isFirstJoin && mRoomBiz != null && !TextUtils.isEmpty(mRoomId)) {
//            mRoomBiz.getRoomChatRecord(mRoomId);
            addPublicChatSysData(isFirstJoin);
        }

//        getFansGroupInfo();
    }

//
//    private int getCurrentTopicPosition(){
//        if (rvTopicCard != null && rvTopicCard.getChildCount() > 0) {
//            try {
//                return ((RecyclerView.LayoutParams) rvTopicCard.getChildAt(0).getLayoutParams()).getViewAdapterPosition();
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        }
//        return 0;
//    }

    private void getFansGroupInfo() {
        if (mFansBiz != null && mRoomBean != null && mRoomBean.getRoom_owner_info() != null) {
            mFansBiz.getFansGroupInfo(mRoomBean.getRoom_owner_info().getUser_id());
        }
    }

    private void initGame() {
        if (mRoomBean == null || !"Y".equals(mRoomBean.getRoom_game_flg())) {
            mIvPlayGame.setVisibility(View.GONE);
        } else {
            mIvPlayGame.setVisibility(View.GONE);//VISIBLE
        }
    }

    private void initRoomTopic() {
        try {
            if (mRoomBean == null || mRoomBean.getRoom_topic() == null
                    || "N".equals(mRoomBean.getRoom_topic().getRoom_topic_status())) {
                ExtKt.visible(ivTopicCard, meIsHost() && isOnLive());
            } else {
                if (mRoomBean.getRoom_topic().getTopic() != null && mRoomBean.getRoom_topic().getTopic().size() > 0) {
                    for (int i = 0; i < mRoomBean.getRoom_topic().getTopic().size(); i++) {
                        TtEnterRoomMessageModel.DBean.RoomTopicBean.TopicBean topicBean = mRoomBean.getRoom_topic().getTopic().get(i);
                        TtEnterRoomMessageModel.DBean.RoomTopicBean.UserBean user = mRoomBean.getRoom_topic().getUser();
                        if (topicBean == null || user == null) continue;
                        mTopicData.add(new HnRoomTopicRebindModel(
                                user.getUser_avatar(),
                                topicBean.getRoom_topic_category_title(),
                                topicBean.getRoom_topic_content(),
                                mRoomBean.getRoom_topic().getWait_chat_count()
                        ));
                    }
                }
                ExtKt.visible(ivTopicCard, isOnLive());
                changeToTopicView();
            }
            //房主和超管
            if (meIsHost() || TtRoomConstans.userIsManage(mRoomBean.getUser_role_flg())) {
                ExtKt.onClick(tvCloseTopic, 1000, new Function1<TextView, Unit>() {
                    @Override
                    public Unit invoke(TextView textView) {
                        closeTopic();
                        return null;
                    }
                });
                ExtKt.onClick(tvTopicNext, 1000, new Function1<TextView, Unit>() {
                    @Override
                    public Unit invoke(TextView textView) {
                        nextTopic();
                        return null;
                    }
                });
            }
            setTopicCard(mCurrentTopicPosition);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private synchronized void setTopicCard(int position) {
        if (position >= mTopicData.size() || mActivity == null) return;
        if (llTopicCardRoot == null || tvCloseTopic == null || tvTopicNext == null || ivUserHeader == null)
            return;
        if (meIsHost()) {
            ExtKt.visible(tvCloseTopic, true);
            Drawable drawable = getResources().getDrawable(R.drawable.icon_topic_next);
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
                tvTopicNext.setCompoundDrawables(null, drawable, null, null);
            }
        } else {
            ExtKt.visible(tvCloseTopic, false);
            tvTopicNext.setCompoundDrawables(null, null, null, null);
        }
        llTopicCardRoot.setBackgroundResource(R.drawable.bg_topic_blue_full);
        FrescoExtKt.setControllerDefUrlNoPlace(ivUserHeader, mTopicData.get(position).getHeaderUrl());
        tvTopicCategory.setText("#" + mTopicData.get(position).getCategoryName());
        tvTopicContent.setText(mTopicData.get(position).getContent());
        tvTopicNext.setText(mTopicData.get(position).getWaitNum() + "条待聊");
    }

    private synchronized void resetTopicCard() {
        mCurrentTopicPosition = 0;
        if (mActivity == null || ivUserHeader == null) return;
        FrescoExtKt.setControllerDefUrlNoPlace(ivUserHeader, mRoomBean.getRoom_owner_info().getUser_avatar());
        tvTopicCategory.setText("");
        tvTopicContent.setText("");
        tvTopicNext.setText("");
    }

    private void nextTopic() {
        if (mTopicBiz == null) {
            mTopicBiz = new HnRoomTopicBiz();
        }
        mTopicBiz.nextRoomTopic(mRoomId, new BaseRequestStateListener() {
            @Override
            public void requesting() {
            }

            @Override
            public void requestSuccess(String type, String response, Object obj) {
                if (mActivity == null || mActivity.isFinishing() || !isAdded()) return;
                if (!TextUtils.isEmpty(response)) {
                    HnToastUtils.showCenterToast(response);
                }
            }

            @Override
            public void requestFail(String type, int code, String msg) {
                if (mActivity == null || mActivity.isFinishing() || !isAdded()) return;
                HnToastUtils.showCenterToast(msg);
            }
        });
    }

    private void closeTopic() {
        if (mTopicBiz == null) {
            mTopicBiz = new HnRoomTopicBiz();
        }
        mTopicBiz.closeRoomTopic(mRoomId, new BaseRequestStateListener() {
            @Override
            public void requesting() {
            }

            @Override
            public void requestSuccess(String type, String response, Object obj) {
                if (mActivity == null || mActivity.isFinishing() || !isAdded()) return;
                if (!TextUtils.isEmpty(response)) {
                    HnToastUtils.showCenterToast(response);
                }
            }

            @Override
            public void requestFail(String type, int code, String msg) {
                if (mActivity == null || mActivity.isFinishing() || !isAdded()) return;
                HnToastUtils.showCenterToast(msg);
            }
        });
    }

    private static final int STATUS_BOTH_NO_HAVE = 0;//都没有
    private static final int STATUS_HAVE_PK = 1;//只有pk
    private static final int STATUS_HAVE_TOPIC = 2;//只有话题卡

    /**
     * 重置房间view层级
     * 麦位：mFrameMicSeat
     * 未开播状态view：rlUnLiveHostView mIvImgCover tvLiveRoomName tvLiveNow
     * 话题卡：mTopicView  llTopicCardRoot (只在麦位下方，有pk时自动结束)
     * PK：mPkFragment (只在麦位下方)
     * 全服广播：mRoomBroadCastFragment(无话题卡无pk：在麦位下方，有话题卡：在话题卡下方，有pk：在pk下方)
     * 公屏消息：mRecyclerMsg
     * 粉丝团：tvFansGroup
     * 公共的FrameLayout：flPkAndTopic (pk和话题卡都往这里面放，只能存在一个)
     */
    private synchronized void resetViewParams() {
        HnLogUtils.e("", "个播房：resetViewParams ----------------------");
        if (rlUnLiveHostView == null
                || flBroadCast == null
                || mRecyclerMsg == null
                || tvFansGroup == null
                || mIvImgCover == null || tvLiveRoomName == null || tvLiveNow == null || mRoomBean == null)
            return;
        RelativeLayout.LayoutParams broadcast_param = (RelativeLayout.LayoutParams) flBroadCast.getLayoutParams();
        RelativeLayout.LayoutParams recycler_param = (RelativeLayout.LayoutParams) mRecyclerMsg.getLayoutParams();
        if (isOnLive) {
            //开播状态
            if (tvFansGroup.getVisibility() == View.GONE) {
                tvFansGroup.setVisibility(View.GONE);
//                tvFansGroup.setVisibility(View.VISIBLE);
            }
            if (rlUnLiveHostView.getVisibility() == View.VISIBLE) {
                rlUnLiveHostView.setVisibility(View.GONE);
            }
            if (flPkAndTopic.getVisibility() == View.VISIBLE) {
                //有pk或者话题卡
                HnLogUtils.e("", "个播房：有pk或者话题卡");
                if (flBroadCast.getVisibility() == View.VISIBLE) {
                    HnLogUtils.e("", "个播房：有全服广播");
                    //有全服广播
                    broadcast_param.addRule(RelativeLayout.BELOW, R.id.flPkAndTopic);
                    recycler_param.addRule(RelativeLayout.BELOW, R.id.flBroadCast);
                } else {
                    HnLogUtils.e("", "个播房：没有全服广播");
                    //没有全服广播
                    recycler_param.addRule(RelativeLayout.BELOW, R.id.flPkAndTopic);
                }

            } else {
                HnLogUtils.e("", "个播房：没有pk或者话题卡");
                if (flBroadCast.getVisibility() == View.VISIBLE) {
                    HnLogUtils.e("", "个播房：有全服广播");
                    //有全服广播
                    broadcast_param.addRule(RelativeLayout.BELOW, R.id.mFrameMicSeat);
                    recycler_param.addRule(RelativeLayout.BELOW, R.id.flBroadCast);
                } else {
                    HnLogUtils.e("", "个播房：没有全服广播");
                    //没有全服广播
                    recycler_param.addRule(RelativeLayout.BELOW, R.id.mFrameMicSeat);
                }
            }

            if (checkPkAndTopicStatus() != STATUS_BOTH_NO_HAVE) {
                HnLogUtils.e("", "个播房：pk和话题卡都有");
                broadcast_param.addRule(RelativeLayout.BELOW, R.id.flPkAndTopic);
            } else {
                HnLogUtils.e("", "个播房：pk和话题卡都没有");
                broadcast_param.addRule(RelativeLayout.BELOW, R.id.mFrameMicSeat);
            }


        } else {
            HnLogUtils.e("", "个播房：未开播");
            //关播状态，没有pk、话题卡、全服广播、粉丝团，只有一个光秃秃的rlUnLiveHostView
            if (flPkAndTopic.getVisibility() == View.VISIBLE) {
                flPkAndTopic.setVisibility(View.GONE);
            }
            try {
                Fragment pkFragment = getChildFragmentManager().findFragmentByTag(TAG_PK);
                if (pkFragment != null) {
                    getChildFragmentManager().beginTransaction().remove(pkFragment);
                }
                if (mPkFragment != null) {
                    mPkFragment = null;
                }
            } catch (Exception e) {
            }

            if (flBroadCast.getVisibility() == View.VISIBLE) {
                flBroadCast.setVisibility(View.GONE);
            }
            try {
                Fragment broadCastFragment = getChildFragmentManager().findFragmentByTag(TAG_BROADCAST);
                if (broadCastFragment != null) {
                    getChildFragmentManager().beginTransaction().remove(broadCastFragment);
                }
                if (mRoomBroadCastFragment != null) {
                    mRoomBroadCastFragment = null;
                }
            } catch (Exception e) {
            }

            if (tvFansGroup.getVisibility() == View.VISIBLE) {
                tvFansGroup.setVisibility(View.GONE);
            }

            if (rlUnLiveHostView.getVisibility() == View.GONE) {
                rlUnLiveHostView.setVisibility(View.VISIBLE);
            }
            FrescoExtKt.setControllerDefUrl(mIvImgCover, mRoomBean.getRoom_cover(), FrescoExtKt.Width_Size_Max);
            if (TextUtils.isEmpty(mRoomBean.getRoom_name())) {
                String nickname = mRoomBean.getRoom_owner_info().getUser_nickname();
                HnColorfulNicknameUtil.setNicknameInText(tvLiveRoomName, nickname + "的直播间",
                        nickname, mRoomBean.getRoom_owner_info().getUser_colorful_nickname());
            } else {
                tvLiveRoomName.setText(mRoomBean.getRoom_name());
            }
            ExtKt.visible(tvLiveNow, meIsHost());
            recycler_param.addRule(RelativeLayout.BELOW, R.id.rlUnLiveHostView);
        }
        flBroadCast.setLayoutParams(broadcast_param);
        mRecyclerMsg.setLayoutParams(recycler_param);
        try {
            if (mRecyclerMsg != null && !mRecyclerMsgScroll && mRecyclerMsg.canScrollVertically(1)) {
                mRecyclerMsg.scrollToPosition(mPublicChatAdapter.getDefItemCount() - 1);
            }
        } catch (Exception e) {
        }
    }

    //变成PK
    private void removeAllCommonChildView() {
        if (flPkAndTopic != null) {
            if (flPkAndTopic.getChildCount() > 0) {
                flPkAndTopic.removeAllViews();
            }
        }
    }

    //变成话题卡
    private void changeToTopicView() {
        removeAllCommonChildView();
        Fragment pkFragment = getChildFragmentManager().findFragmentByTag(TAG_PK);
        if (pkFragment != null) {
            getChildFragmentManager().beginTransaction().remove(pkFragment);
        }
        if (mPkFragment != null) {
            mPkFragment = null;
        }
        if (flPkAndTopic != null) {
            if (mTopicData.size() > 0) {
                //有话题卡
                addTopicView();
            } else {
                flPkAndTopic.setVisibility(View.GONE);
            }
        }
        resetViewParams();
    }

    private void addTopicView() {
        if (flPkAndTopic == null) return;
        if (mTopicView == null) {
            initTopicView();
        }
        mTopicView.setVisibility(View.VISIBLE);
        flPkAndTopic.setVisibility(View.VISIBLE);
        flPkAndTopic.addView(mTopicView);
    }

    public void setIvMicGone() {
        if (mIvSoundEffect != null) {
            mIvSoundEffect.setVisibility(View.GONE);
        }
        if (ivEmotion != null) {
            ivEmotion.setVisibility(View.GONE);
        }
    }

    private void showOnSeatBottomView(boolean show) {
        if (ivEmotion != null) {
            ivEmotion.setVisibility(show ? View.VISIBLE : View.GONE);
        }
        if (mIvSoundEffect != null) {
            mIvSoundEffect.setVisibility(show ? View.VISIBLE : View.GONE);
        }
    }

    private void initRoomMic() {
        if (isOnLive) {
            //在直播
            if (meIsHost()) {
                showOnSeatBottomView(true);
                mIvSoundEffect.setImageDrawable(ContextCompat.getDrawable(mActivity, MINE_MIC_OPEN ? R.drawable.icon_room_mic : R.drawable.icon_room_close_mic));
            } else {
                //是否在麦上
                if (getActivity() != null && getActivity() instanceof LiveRoomActivity) {
                    boolean isMeOnSeat = ((LiveRoomActivity) getActivity()).getIsMeOnSeat();
                    if (isMeOnSeat) {
                        showOnSeatBottomView(true);
                        mIvSoundEffect.setImageDrawable(ContextCompat.getDrawable(mActivity, MINE_MIC_OPEN ? R.drawable.icon_room_mic : R.drawable.icon_room_close_mic));
                    } else {
                        showOnSeatBottomView(false);
                    }
                }
            }
        } else {
            showOnSeatBottomView(false);
        }
    }

    public void setRoomCoinRank(String coin) {
        if (tvGoldRank != null) {
            if (!TextUtils.isEmpty(coin)) {
                tvGoldRank.setText(coin + "");
            }
        }
    }

    private TtEnterRoomMessageModel.DBean.RoomSeatBean getHostMessage() {
        if (getActivity() != null) {
            if (getActivity() instanceof LiveRoomActivity) {
                return ((LiveRoomActivity) getActivity()).getHostMessage();
            }
        }
        return null;
    }

    /**
     * 更新贡献榜
     */
    private synchronized void updataMarqueeData() {
        if (!TextUtils.isEmpty(mRoomBean.getRoom_total_rich())) {
            updateRoomContribution(HnUtils.setTwoPoints(mRoomBean.getRoom_total_rich()));
        }
    }


    /**
     * 初始化房间八个麦位的控制器
     */
    private synchronized void initMicSeatFragment() {
        mSeatFragment = LiveNormalMicSeatFragment.newInstance(mRoomId, mRoomBean, isFirstJoin, meIsHost());
        getChildFragmentManager().beginTransaction().replace(R.id.mFrameMicSeat, mSeatFragment, "seatFragment").commitAllowingStateLoss();
        mSeatFragment.setMicSeatController(this);
    }

    /**
     * 切换房间模式的时候要改变除主持位的模式
     */
    private synchronized void changeRoomMicSeatMode(String oldRoomTip) {
        if (getActivity() == null) return;
        try {
            List<HnMicSeatVacancy> mMicData = getMicSeatUserData();
            for (int i = 0; i < mMicData.size(); i++) {
                if (mMicData.get(i).getSeat() != null) {
                    if ((i + 1) < mRoomBean.getRoom_seat().size()) {
                        mMicData.get(i).getSeat().setUser_hat_flg("0");
                        mRoomBean.getRoom_seat().set(i + 1, mMicData.get(i).getSeat());
                    }
                }
            }
        } catch (Exception e) {

        }
        if (mRoomBean != null) {
            mRoomBean.setRoom_step("0");
            mRoomBean.setRoom_step_duration(0);
        }
        if (mRoomBean.getRoom_seat() != null) {
            for (int i = mRoomBean.getRoom_seat().size() - 1; i < 9; i++) {
                mRoomBean.getRoom_seat().add(new TtEnterRoomMessageModel.DBean.RoomSeatBean());
            }
            if (TtRoomConstans.ROOM_CATE_ORDER.equals(mRoomBean.getRoom_category())) {
                mRoomBean.getRoom_seat().add(new TtEnterRoomMessageModel.DBean.RoomSeatBean());
            }
        }
        if (mSeatFragment != null) {
            mSeatFragment.removeMicSeatController();
            mSeatFragment.setMicSeatController(this);
        }
        setSeatData();

    }


    private synchronized void showNoticePop(View v, boolean auto) {
//        if (!HnUserControl.getInstance().showSkill()) return;
        if (mPopWindow == null) {
            mPopWindow = new HnLiveRoomNoticePop(mActivity);
        }
        mPopWindow.showUp(v, mRoomBean.getRoom_notice_title(), mRoomBean.getRoom_notice_word(), auto);
    }

    private boolean isOnLive() {
        if (getActivity() != null) {
            if (getActivity() instanceof LiveRoomActivity) {
                return ((LiveRoomActivity) getActivity()).isHostOnLive();
            }
        }
        return false;
    }


    private synchronized void initOther() {
        if (getSVGASpeak() != null) {
            mPortraitAnimator = new HnSpeakHaloAnimator(getActivity(), getSVGASpeak());
        }
        initInputDiaolog();

        if (HnPrefUtils.getBoolean(HnConstants.Setting.ROOM_ANIM_OPEN, true)) {
            //  打开特效
            mRoomAnimOpen = true;
            if (getRoomGiftLayout() != null) {
                getRoomGiftLayout().setVisibility(View.VISIBLE);
            }
            if (getActivity() != null) {
                ((LiveRoomActivity) getActivity()).showBigGift(true);
            }
        } else {
            //  关闭特效
            mRoomAnimOpen = false;
            if (getRoomGiftLayout() != null) {
                getRoomGiftLayout().setVisibility(View.GONE);
            }
            if (getActivity() != null) {
                ((LiveRoomActivity) getActivity()).showBigGift(false);
            }
        }

        isOnLive = isOnLive();
        changeOnLiveStatus(isOnLive);
        enterRoomMicHaveUser();
    }

    //改变开播状态的UI
    public void changeOnLiveStatus(boolean isOnLive) {
        if (getActivity() == null || mLlTop == null) return;
        resetViewParams();
        if (meIsHost()) {
            //自己是房主
            if (isOnLive) {
                //直播中
                if (mLlTop.getVisibility() == View.GONE) {
                    mLlTop.setVisibility(View.VISIBLE);
                }
                if (mIvNoticeTitle.getVisibility() == View.GONE) {
                    mIvNoticeTitle.setVisibility(View.VISIBLE);
                }
                if (hivEarning.getVisibility() == View.GONE) {
                    hivEarning.setVisibility(View.VISIBLE);
                }
                if (mIvNoticeTitle.getVisibility() == View.VISIBLE) {
                    mIvNoticeTitle.setVisibility(View.GONE);
                }
                if (mIvShareMusic.getVisibility() == View.GONE) {
                    mIvShareMusic.setVisibility(View.VISIBLE);
                }
            } else {
                if (mLlTop.getVisibility() == View.VISIBLE) {
                    mLlTop.setVisibility(View.GONE);
                }
            }
        } else {
            if (mLlTop.getVisibility() == View.GONE) {
                mLlTop.setVisibility(View.VISIBLE);
            }
            if (mIvNoticeTitle.getVisibility() == View.GONE) {
                mIvNoticeTitle.setVisibility(View.VISIBLE);
            }
            if (hivEarning.getVisibility() == View.VISIBLE) {
                hivEarning.setVisibility(View.GONE);
            }
            if (mIvShareMusic.getVisibility() == View.VISIBLE) {
                mIvShareMusic.setVisibility(View.GONE);
            }
        }
    }

    private synchronized boolean meIsHost() {
        if (mRoomBean != null && mRoomBean.getRoom_owner_info() != null && HnUserControl.getInstance().isMe(mRoomBean.getRoom_owner_info().getUser_id())) {
            return true;
        }
        return false;
    }

    private synchronized void setSvgaSpeakHalo(SVGAImageView svga, String path, boolean haveUser) {
        try {
            if (getSVGASpeak() != null) {
                getSVGASpeak().stopAnimation(true);
                getSVGASpeak().clearAnimation();
            }
            if (TextUtils.isEmpty(path) || !haveUser) {
                HnWriteLogSDCard.writeLog("个播房缓存", "svga文件：主持默认光波");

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
                SVGALoadUtilKt.loadSVGAWithCache(svga, path, new Function1<SVGAVideoEntity, Unit>() {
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

    private synchronized void initInputDiaolog() {
        mInputDialog = HnInputTextDialog.newInstance().setOnInputTextSendListener(new HnOnInputTextSendListener() {
            @Override
            public void onTextSend(String msg, boolean emotion, boolean isReplyUser) {
                if (getActivity() == null || TextUtils.isEmpty(mRoomId)) return;
                if (TextUtils.isEmpty(msg)) {
                    return;
                }
                if (mRoomBiz != null)
                    mRoomBiz.sendRoomPubMsg(mRoomId, msg, emotion, new BaseRequestStateListener() {
                        @Override
                        public void requesting() {
                        }

                        @Override
                        public void requestSuccess(String type, String response, Object obj) {
                            if (mActivity == null || mActivity.isFinishing() || mRoomBiz == null)
                                return;
                            mActivity.done();
                            TtRoomSendMessageModel model = (TtRoomSendMessageModel) obj;
                            if (model.getD() != null && model.getD().getMsg_push_data() != null) {
                                if (getActivity() instanceof LiveRoomActivity) {
                                    ((LiveRoomActivity) getActivity()).matchImMessage(model.getD().getMsg_push_data());
                                }
                            }
                        }

                        @Override
                        public void requestFail(String type, int code, String m) {
                            if (mActivity == null || mActivity.isFinishing()) return;
                            mActivity.done();
                            if (code == HnServiceErrorUtil.ROOM_MSG_FORBIDDEN) {
                                if (HnUserControl.getInstance().getUserInfo() == null) {
                                    return;
                                }
                                addPublicChatData(
                                        new HnRoomPublicChatBean.Builder()
                                                .setItemType(HnRoomPublicChatBean.MSG_NOMAL_MSG)
                                                .setIsForbidden(true)
                                                .setForbiddenMsg(m)
                                                .setContent(msg)
                                                .setUserId(HnUserControl.getInstance().getUserId())
                                                .setUserName(HnUserControl.getInstance().getUserName()).setUserColorfulNickname(HnUserControl.getInstance().getUserColorfulNickname())
                                                .setUserAvater(HnUserControl.getInstance().getUserAvatar())
                                                .setUserTitleSource(HnUserControl.getInstance().getUserInfo().getUser_title_source())
                                                .setUserSex(HnUserControl.getInstance().getUserInfo().getUser_gender())
                                                .setUserRichLv(HnUserControl.getInstance().getUserInfo().getUser_rich_level())
                                                .setUserShowNew(HnUserControl.getInstance().getUserInfo().getUserShowNew())
                                                .setUserNumber(HnUserControl.getInstance().getUserInfo().getUser_number())
                                                .setUserCharmLv(HnUserControl.getInstance().getUserInfo().getUser_charm_level())
                                                .setUserNobilitySource(HnUserControl.getInstance().getUserInfo().getUser_nobility_source())
                                                .setUser_agent_category(HnUserControl.getInstance().getUserInfo().getUser_agent_category())
                                                .setUser_bubble_source(HnUserControl.getInstance().getUserInfo().getUser_bubble_source())
                                                .build(), null
                                );
                            } else {
                                HnToastUtils.showToastShort(m);
                            }
                        }
                    });
            }

            @Override
            public void onTextMsg(String msg) {
                if (mRecyclerMsg != null) mRecyclerMsg.setVisibility(View.VISIBLE);
            }
        });

        mInputDialog.setHintText(HnUiUtils.getString(R.string.please_input_chat_room), false);
        mInputDialog.setFastChatData(mRoomBean.getFast_chat());
    }


    private synchronized void setMineEnterRoomAnim() {
        try {
            if (getArguments().getBoolean("join", true)) {
                mRoomBiz.getRoomEnterInfo(mRoomId, mRoomBean.getInviteUserId());
            }
        } catch (Exception e) {
        }
    }


    public TtEnterRoomMessageModel.DBean getRoomBean() {
        return mRoomBean;
    }


    private void addPublicChatSysData(boolean isFirst) {
        if (isFirst) {
            if (!TextUtils.isEmpty(mRoomBean.getSystem_notice())) {
                mPublicData.add(
                        new HnRoomPublicChatBean.Builder()
                                .setItemType(HnRoomPublicChatBean.MSG_NOTICE)
                                .setContent(mRoomBean.getSystem_notice())
                                .build()
                );
            }
            if (!TextUtils.isEmpty(mRoomBean.getMsg_show())) {
                mPublicData.add(
                        new HnRoomPublicChatBean.Builder()
                                .setItemType(HnRoomPublicChatBean.MSG_NOTICE)
                                .setContent(mRoomBean.getMsg_show())
                                .build()
                );
            }
        }

        if (isFirstJoin) {
            if (TextUtils.isEmpty(mRoomBean.getRoom_welcome_word())) {
                if (TextUtils.isEmpty(mRoomBean.getRoom_welcome_word().trim()) && !TextUtils.isEmpty(mRoomBean.getRoom_notice_word())) {
                    mRoomBean.setRoom_welcome_word(mRoomBean.getRoom_notice_word());
                    mPublicData.add(
                            new HnRoomPublicChatBean.Builder()
                                    .setItemType(HnRoomPublicChatBean.MSG_LIVE_ROOM_TOPIC)
                                    .setContent(mRoomBean.getRoom_welcome_word())
                                    .build()
                    );
                } else {
                    mPublicData.add(
                            new HnRoomPublicChatBean.Builder()
                                    .setItemType(HnRoomPublicChatBean.MSG_LIVE_ROOM_TOPIC)
                                    .setContent("欢迎来到我的直播间，很高兴认识你！")
                                    .build()
                    );
                }
            }
        }
        if (isFirstJoin) {
            mPublicData.add(
                    new HnRoomPublicChatBean.Builder()
                            .setItemType(HnRoomPublicChatBean.MSG_SYSTEM)
                            .setContent(TtRoomConstans.ROOM_MODEL_FREE.equals(mRoomBean.getRoom_live_model()) ? "当前房间为自由麦模式" : "当前房间为排麦模式")
                            .build()
            );
        }
    }

    private synchronized void initAdapter() {
        if (isFirstJoin && !mFromFloat) {
            HnRoomPublicChatUtils.getInstance().clearPublicData();
        } else {
            mPublicData.addAll(HnRoomPublicChatUtils.getInstance().getPublicData(mRoomId));
        }
        ExtKt.cancelTwinkle(mRecyclerMsg);
        mRecyclerMsg.setLayoutManager(new HnLinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false));
        mRecyclerMsg.addItemDecoration(new HnSpacesLinearDecoration(HnDimenUtil.dp2px(mActivity, 8)));
        mPublicChatAdapter = new HnRoomPublicChatAdapter(mPublicData);
        mPublicChatAdapter.setNowRoomId(mRoomId);
        mRecyclerMsg.setAdapter(mPublicChatAdapter);
        mPublicChatAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            if (position >= mPublicChatAdapter.getDefItemCount()) return;
            switch (view.getId()) {
                case R.id.mTvSendName:
                    HnUserHomeActivity.luncher(mActivity, mPublicChatAdapter.getItem(position).getUserId());
                    break;
                case R.id.mTvIncomeName:
                    HnUserHomeActivity.luncher(mActivity, mPublicChatAdapter.getItem(position).getUserMicId());
                    break;
                case R.id.mTvCollectRoom:
                    if ("Y".equals(mRoomBean.getCollect_flg())) {
                        return;
                    }
                    setCollect(mRoomBean.getCollect_flg());
                    break;
                case R.id.mTvToSeatHint:
                    if (!showCanClickTouch()) return;
                    if (meIsHost() && isOnLive) {
                        mRoomBiz.setRoomInviteUserMic(mRoomId, mPublicData.get(position).getUserId(), -1, position);
                    }
                    break;
                case R.id.mTvFollowHost:
                    if ("Y".equals(mRoomBean.getUser_follow_flg())) {
                        return;
                    }
                    if (mPublicData.get(position).isFollowFlg()) return;
                    if (getActivity() != null) {
                        if (getActivity() instanceof LiveRoomActivity) {
                            ((LiveRoomActivity) getActivity()).followHost();
                        }
                    }
                    break;
                case R.id.llPkInviteRoot:
                    showPkInviteDialog();
                    break;
            }
        });
        mPublicChatAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (position < 0 || position >= mPublicChatAdapter.getDefItemCount() || HnRoomPublicChatBean.MSG_OVERALL_GIFT == mPublicChatAdapter.getItem(position).getItemType())
                return;

            if (HnRoomPublicChatBean.MSG_FRAGMENT_COLLECT_BOOST == mPublicChatAdapter.getItem(position).getItemType()) {
                String targetRoomId = mPublicChatAdapter.getItem(position).getRoomId();
                if (isValidFragmentBoostRoomId(targetRoomId) && !targetRoomId.equals(mRoomId)) {
                    HnRoomEnterActivity.luncher(getActivity(), targetRoomId, false, "", null);
                }
            } else if (HnRoomPublicChatBean.MSG_REDPACKET_GET == mPublicChatAdapter.getItem(position).getItemType()) {
                LyRedpacketDetailActivity.Companion.luncher(mActivity, mPublicChatAdapter.getItem(position).getRepacketId(),
                        mPublicChatAdapter.getItem(position).getUserMicAvatar(),
                        mPublicChatAdapter.getItem(position).getUserMicName(),
                        mPublicChatAdapter.getItem(position).getContent());
            } else if (HnRoomPublicChatBean.MSG_REDPACKET_ALL_NOTIFY_OTHER_ROOM == mPublicChatAdapter.getItem(position).getItemType()) {
                if (!TextUtils.isEmpty(mRoomId) && !mRoomId.equals(mPublicChatAdapter.getItem(position).getRoomId())) {
                    if (!meIsHost() && !isOnLive) {
                        HnRoomEnterActivity.luncher(getActivity(), mPublicChatAdapter.getItem(position).getRoomId(), false, "", mPublicChatAdapter.getItem(position).getUserId());
                    } else {
                        HnToastUtils.showCenterToast("您当前正在直播哦~");
                    }
                }
            } else if (HnRoomPublicChatBean.MSG_REDPACKET_ALL_NOTIFY == mPublicChatAdapter.getItem(position).getItemType()) {
                if (!TextUtils.isEmpty(mPublicChatAdapter.getItem(position).getUserId())) {
                    showUserDialog(mPublicChatAdapter.getItem(position).getUserId());
                }
            } else if (HnRoomPublicChatBean.MSG_REDPACKET_OPEN == mPublicChatAdapter.getItem(position).getItemType()) {

                if (LyRedpacketContents.Open_Have.equals(mPublicChatAdapter.getItem(position).getRepacketType())
                        || LyRedpacketContents.Open_RepeatGet.equals(mPublicChatAdapter.getItem(position).getRepacketType())) {
                    LyRedpacketDetailActivity.Companion.luncher(mActivity, mPublicChatAdapter.getItem(position).getRepacketId(),
                            mPublicChatAdapter.getItem(position).getUserAvater(),
                            mPublicChatAdapter.getItem(position).getUserName(),
                            mPublicChatAdapter.getItem(position).getContent());
                    return;
                }
                HnRoomPublicChatBean chatBean = mPublicChatAdapter.getItem(position);
                HnEnterRoomRedpacketBean.DataBean bean = new HnEnterRoomRedpacketBean.DataBean();
                bean.setRoom_id(mRoomId);
                bean.setContent(chatBean.getContent());
                bean.setDuraiont_time("0");
                bean.setUser_id(chatBean.getUserId());
                bean.setUser_avatar(chatBean.getUserAvater());
                bean.setUser_nickname(chatBean.getUserName());
                bean.setT_id(chatBean.getRepacketId());
                bean.setGet_type(LyRedpacketContents.Redpacket_Type_Room);
                bean.setRedpacketType(chatBean.getRepacketType());
                bean.setRedpacketMsg(chatBean.getRedpacketMsg());
                LyRedpacketOpenDialog.Companion.newInstance(bean).setOnNewRedpacketListener(new LyRedpacketOpenDialog.OnNewRedpacketListener() {
                    @Override
                    public void newRedpacket(@Nullable LyOpenModel.DBean.NextRedEnvelopeBean bean, String type, String msg,Integer dataCount) {
                        chatBean.setRedpacketMsg(msg);
                        switch (type) {
                            case LyRedpacketContents.Open_RepeatGet:
                                chatBean.setRepacketType(LyRedpacketContents.Open_Have);
                                break;
                            case LyRedpacketContents.Open_Return:
                                chatBean.setRepacketType(LyRedpacketContents.Open_Sack);
                                break;
                            default:
                                chatBean.setRepacketType(type);
                                break;
                        }
                        mPublicChatAdapter.notifyItemChanged(mPublicChatAdapter.getData().indexOf(chatBean));
                    }
                }).show(mActivity.getSupportFragmentManager(), "");
            }
//            else if (HnRoomPublicChatBean.MSG_EGG_HAMMER == mPublicChatAdapter.getItem(position).getItemType()) {
//
//            }
            else if (!TextUtils.isEmpty(mPublicChatAdapter.getItem(position).getUserId())) {
                showUserDialog(mPublicChatAdapter.getItem(position).getUserId());
            }
        });
        mRecyclerMsg.setOnTouchListener((view, motionEvent) -> {
            switch (motionEvent.getAction()) {
                case MotionEvent.ACTION_DOWN:
                case MotionEvent.ACTION_MOVE:
                    mRecyclerMsgScroll = true;
                    break;
                case MotionEvent.ACTION_CANCEL:
                case MotionEvent.ACTION_UP:// 此处返回false则属于移动事件，返回true则释放事件，可以出发点击否。
                    if (mRecyclerMsg != null && !mRecyclerMsg.canScrollVertically(1)) {
                        mRecyclerMsgScroll = false;
                    }
                    break;
            }
            return false;
        });
        mRecyclerMsg.addOnScrollListener(new RecyclerView.OnScrollListener() {

            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                if (!recyclerView.canScrollVertically(-1)) {
                    //到顶部
                } else if (!recyclerView.canScrollVertically(1)) {
                    //到底部
                    if (mRbHintNewMsg != null) mRbHintNewMsg.setVisibility(View.GONE);
                    mRecyclerMsgScroll = false;
                    mRecyclerMsgNewNum = 0;
                } else if (dy < 0) {
                    //上滑
                } else if (dy > 0) {
                    //下滑
                }
            }
        });
        setNewMsgGone();

        msgBuffer = new HnRoomMessageBuffer.Builder()
                .setDelayTime(HnRoomMessageBuffer.ROOM_MESSAGE_BUFFER_TIME)
                .bindListener(new OnBufferMessagePollListener() {
                    @Override
                    public void onPoll(HnRoomMessageBuffer.MessageBundle mb) {
                        if (mRecyclerMsg == null || mb == null || mPublicChatAdapter == null)
                            return;
                        mRecyclerMsg.post(() -> {
                            if (getView() == null || mPublicChatAdapter == null) return;
                            if (msgBuffer != null) msgBuffer.publicUiDelivered(mb);
                            if (mb.publicUiQueued) {
                                EventBus.getDefault().post(mb.bean);
                                return;
                            }
                            if (mb.bean != null) {
                                enqueuePublicChatUi(mb.bean);
                                if (HnRoomPublicChatBean.MSG_HINT_TO_SEAT != mb.bean.getItemType()) {
                                    EventBus.getDefault().post(mb.bean);
                                }
                            } else if (mb.list != null && mb.list.size() > 0) {
                                enqueuePublicChatUi(mb.list);
                                EventBus.getDefault().post(mb.list);
                            }
                        });
                    }
                })
                .build();
    }

    private synchronized void setBanner() {

        if (mBannerData.size() == 0) {
            mBannerActivity.setVisibility(View.GONE);
            return;
        }
        mBannerActivity.setVisibility(View.VISIBLE);
        if (mBannerData.size() < 2) {
            mBannerActivity.stopTurning();
        } else {
            mBannerActivity.startTurning();
        }

        mBannerActivity.setPages(new CBViewHolderCreator() {
            @Override
            public HnBannerRoomHolderView createHolder(View itemView) {
                return new HnBannerRoomHolderView(itemView);
            }

            @Override
            public int getLayoutId() {
                return R.layout.banner_layout_room;
            }
        }, mBannerData)
                .setPageIndicatorAlign(ConvenientBanner.PageIndicatorAlign.CENTER_HORIZONTAL, 0)
                .setPageIndicator(new int[]{R.drawable.indicator_point_unselect_room, R.drawable.indicator_point_select_room})
                .setOnItemClickListener(position -> {
                    if (getActivity() == null || position >= mBannerData.size()) return;
                    if ("1".equals(mBannerData.get(position).getActivity_target_category_id())
                            && !TextUtils.isEmpty(mBannerData.get(position).getActivity_target_info())) {
                        HnWebActivity.luncher(mActivity, mBannerData.get(position).getActivity_name(),
                                mBannerData.get(position).getActivity_target_info(), HnWebActivity.Activity,
                                mBannerData.get(position).getActivity_id(), mBannerData.get(position).getShare_flg());
                    }
                });
    }


    /**
     * 显示用户信息弹窗
     */
    public synchronized void showUserDialog(String userId) {
        showUserDialog(userId, false);
    }

    private synchronized void showUserDialog(String userId, boolean showSelectBlind) {
        if (getActivity() == null || mActivity == null) return;
        mActivity.showDoing("", null);
        HnUserControl.getInstance().getRoomUserCardMessage(userId, mRoomId, new HnUserControl.OnUserFollowListener() {
            @Override
            public void onSuccess(String uid, String state, Object obj) {
                if (getActivity() == null || mActivity == null) return;
                mActivity.done();
                synchronized (this) {
                    HnLiveRoomUserMsgDialog.newInstance((TtUserMessageDialogModel.DBean) obj,
                            userId, mRoomId, true, showSelectBlind, getMineMicSeatPosition(), meIsHost(), isOnLive)
                            .setOnUserMsgClickListener((type, userName) -> {
                                if (HnLiveRoomUserMsgDialog.UserAtUser.equals(type)) {
                                    if (mInputDialog == null) {
                                        initInputDiaolog();
                                    }
                                    mInputDialog.setHintText("@" + userName, true);
                                    showInputMsgDialog();
                                }
                            })
                            .setOnFollowListener(new HnLiveRoomUserMsgDialog.OnFollowListener() {
                                @Override
                                public void success(String flg) {
                                }

                                @Override
                                public void fail() {

                                }
                            })
                            .show(mActivity.getSupportFragmentManager(), "userMessageDialog");
                }
            }

            @Override
            public void onError(int errCode, String msg) {
                if (getActivity() == null || mActivity == null) return;
                mActivity.done();
                HnToastUtils.showToastShort(msg);
            }
        });
    }

    public synchronized void showCpUserDialog(String userId) {
        if (getActivity() == null || mActivity == null) return;
        mActivity.showDoing("", null);
        HnUserControl.getInstance().getRoomUserCardMessage(userId, mRoomId, new HnUserControl.OnUserFollowListener() {
            @Override
            public void onSuccess(String uid, String state, Object obj) {
                if (getActivity() == null || mActivity == null) return;
                mActivity.done();
                synchronized (this) {
                    HnLiveRoomUserMsgDialog.newInstance((TtUserMessageDialogModel.DBean) obj,
                            userId, mRoomId, true, false, getMineMicSeatPosition(), meIsHost(), isOnLive, true)
                            .setOnUserMsgClickListener((type, userName) -> {
                                if (HnLiveRoomUserMsgDialog.UserAtUser.equals(type)) {
                                    if (mInputDialog == null) {
                                        initInputDiaolog();
                                    }
                                    mInputDialog.setHintText("@" + userName, true);
                                    showInputMsgDialog();
                                }
                            })
                            .setOnFollowListener(new HnLiveRoomUserMsgDialog.OnFollowListener() {
                                @Override
                                public void success(String flg) {
                                }

                                @Override
                                public void fail() {

                                }
                            })
                            .show(mActivity.getSupportFragmentManager(), "userMessageDialog");
                }
            }

            @Override
            public void onError(int errCode, String msg) {
                if (getActivity() == null || mActivity == null) return;
                mActivity.done();
                HnToastUtils.showToastShort(msg);
            }
        });


    }

    /**
     * Coalesce only RecyclerView work. EventBus delivery stays at the call site
     * so existing consumers keep receiving the same bean or list event.
     */
    private void enqueuePublicChatUi(HnRoomPublicChatBean message) {
        if (message == null) return;
        ArrayList<HnRoomPublicChatBean> messages = new ArrayList<>(1);
        messages.add(message);
        enqueuePublicChatUi(messages);
    }

    private void enqueuePublicChatUi(List<HnRoomPublicChatBean> messages) {
        if (messages == null || messages.isEmpty() || mRecyclerMsg == null
                || mPublicChatAdapter == null) return;
        boolean scheduleFlush;
        synchronized (this) {
            mPendingPublicUiMessages.addAll(messages);
            scheduleFlush = !mPublicUiFlushScheduled;
            mPublicUiFlushScheduled = true;
        }
        if (scheduleFlush) {
            mRecyclerMsg.postDelayed(mPublicUiFlushRunnable, PUBLIC_UI_BATCH_DELAY_MS);
        }
    }

    private void flushPublicChatUi() {
        long started = RoomPerformanceTrace.begin("live.public.flush");
        try {
            flushPublicChatUiNow();
        } finally {
            RoomPerformanceTrace.end("live.public.flush", started);
        }
    }

    private void flushPublicChatUiNow() {
        if (mRecyclerMsg != null) mRecyclerMsg.removeCallbacks(mPublicUiFlushRunnable);
        final List<HnRoomPublicChatBean> messages;
        synchronized (this) {
            mPublicUiFlushScheduled = false;
            if (mPendingPublicUiMessages.isEmpty()) return;
            messages = new ArrayList<>(mPendingPublicUiMessages);
            mPendingPublicUiMessages.clear();
        }

        if (mRecyclerMsg == null || mPublicChatAdapter == null
                || messages.isEmpty()) return;

        // Keep the existing list retention behavior; this pass only changes the
        // number of RecyclerView notifications for a burst.
        if (mPublicChatAdapter.getItemCount() > 80) {
            mPublicChatAdapter.removeAt(0);
        }
        mPublicChatAdapter.setNowRoomId(mRoomId);
        mPublicChatAdapter.addData(messages);

        if (mRecyclerMsgScroll) {
            if (mRbHintNewMsg != null) {
                mRbHintNewMsg.setVisibility(View.VISIBLE);
                mRecyclerMsgNewNum += messages.size();
                mRbHintNewMsg.setText(mRecyclerMsgNewNum + "条新消息");
            }
        } else {
            setNewMsgGone();
        }
    }

    private void clearPendingPublicChatUi() {
        if (mRecyclerMsg != null) {
            mRecyclerMsg.removeCallbacks(mPublicUiFlushRunnable);
        }
        synchronized (this) {
            mPendingPublicUiMessages.clear();
            mPublicUiFlushScheduled = false;
        }
    }

    /**
     * 添加公屏内容
     */
    private synchronized void addPublicChatData(HnRoomPublicChatBean chatBean, List<HnRoomPublicChatBean> newMsg) {
        if (getActivity() == null || getActivity().isFinishing()) return;
        if (chatBean != null) {
//            addPublicChatData(chatBean);
//            if (mRecyclerMsg != null && mRecyclerMsg.getVisibility() != View.VISIBLE && mInputDialog != null) {
//                mInputDialog.addMsgChatData(chatBean);
//            }
            if (isPublicGiftMessage(chatBean) && !TextUtils.isEmpty(chatBean.getUserId())
                    && msgBuffer != null) {
                enqueuePublicChatUi(chatBean);
                // Preserve delivery timing and type of the single business event.
                msgBuffer.addDataToBuffer(chatBean, true);
            } else if (TextUtils.isEmpty(chatBean.getUserId())) {
                addPublicChatData(chatBean);
            } else {
                if (msgBuffer != null) {
                    msgBuffer.addDataToBuffer(chatBean);
                }
            }
        } else if (newMsg != null && newMsg.size() > 0) {
            if (newMsg.get(0).getItemType() == HnRoomPublicChatBean.MSG_SEND_GIFT
                    || newMsg.get(0).getItemType() == HnRoomPublicChatBean.MSG_SEND_TREASURE_OPEN
                    || newMsg.get(0).getItemType() == HnRoomPublicChatBean.MSG_ROOM_SEND_TREASURE
                    || newMsg.get(0).getItemType() == HnRoomPublicChatBean.MSG_ROOM_GAMEREWARD
                    || newMsg.get(0).getItemType() == HnRoomPublicChatBean.MSG_OVERALL_GIFT) {
                addPublicChatData(newMsg);
            } else {
                if (msgBuffer != null) {
                    msgBuffer.addDataToBuffer(newMsg);
                }
            }
        }

    }

    private synchronized void addPublicChatData(HnRoomPublicChatBean chatBean) {
        if (chatBean == null || mPublicChatAdapter == null) return;
        enqueuePublicChatUi(chatBean);

        if (HnRoomPublicChatBean.MSG_HINT_TO_SEAT != chatBean.getItemType() && !chatBean.isForbidden()) {
            EventBus.getDefault().post(chatBean);
        }
    }

    private boolean isPublicGiftMessage(HnRoomPublicChatBean bean) {
        int type = bean.getItemType();
        return type == HnRoomPublicChatBean.MSG_SEND_GIFT
                || type == HnRoomPublicChatBean.MSG_SEND_TREASURE_OPEN
                || type == HnRoomPublicChatBean.MSG_ROOM_SEND_TREASURE;
    }

    private synchronized void addPublicChatData(List<HnRoomPublicChatBean> newMsg) {
        if (newMsg == null || newMsg.size() == 0 || mPublicChatAdapter == null) return;

        enqueuePublicChatUi(newMsg);
        EventBus.getDefault().post(newMsg);
    }

    /**
     * 新消息提示隐藏
     */
    private void setNewMsgGone() {
        mRecyclerMsgNewNum = 0;
        mRecyclerMsgScroll = false;
        if (mRbHintNewMsg != null) mRbHintNewMsg.setVisibility(View.GONE);
        if (mRecyclerMsg != null && !mPublicChatAdapter.getData().isEmpty())
            mRecyclerMsg.scrollToPosition(mPublicChatAdapter.getDefItemCount() - 1);
    }

    @SuppressLint("HandlerLeak")
    private Handler mHandler = new Handler() {
        @Override
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            if (getActivity() == null || getActivity().isFinishing()) return;
            switch (msg.what) {
                case FREE_GIFT_RANK_HOT_RESULT:
                    dismissFreeGiftHotTip();
                    break;
                case INVITE_USER_DIALOG_DISMISS:
                    dismissInviteUserTip();
                    break;
                case RECOMMEND_ROOM_DIALOG_DISMISS:
                    dismissRecommendRoomTip();
                    if (mBannerRecommRoomData != null) mBannerRecommRoomData.clear();
                    break;
                case CANCLE_HOST_COUNTDOWN_TIMER:
                    if (mHostCountDownTimer != null) mHostCountDownTimer.cancel();
                    break;
                case COLLECT_ROOM_HINT:
                    if (getActivity() == null || getActivity().isFinishing()) return;
                    if ("Y".equals(mRoomBean.getUser_follow_flg())) return;
                    COLLECT_ROOM_HINT_NUM++;
                    if (COLLECT_ROOM_HINT_NUM > 2) return;
                    addPublicChatData(
                            new HnRoomPublicChatBean.Builder()
                                    .setItemType(HnRoomPublicChatBean.MSG_LIVE_ROOM_FOLLOW_HOST)
                                    .setFollowFlg("Y".equals(mRoomBean.getUser_follow_flg()))
                                    .build(),
                            null);
                    break;
                case ROOM_SHOW_NOTICE_POP_AUTO:
                    Hawk.put(HnConstants.Setting.ROOM_SHOW_NOTICE_ROOM_ID, mRoomId);
                    showNoticePop(mIvNoticeTitle, true);
                    break;
                case USER_ENTER_ROOM_ONE_MINUTE_REMIND:
                    if (mRoomBiz != null && !meIsHost() && isOnLive) {
                        mRoomBiz.sendRemindOneMinuteLater(mRoomId);
                    }
                    mHandler.removeMessages(USER_ENTER_ROOM_ONE_MINUTE_REMIND);
                    break;
            }

        }
    };

    /**
     * 设置Mic位置数据
     */
    private synchronized void setSeatData() {
        List<HnMicSeatVacancy> mMicData = new ArrayList<>();
        setRoomMineMicVisibility(false);
        if (mRoomBean == null || mRoomBean.getRoom_seat() == null) return;
        for (int i = 0; i < mRoomBean.getRoom_seat().size(); i++) {
            if (!"0".equals(mRoomBean.getRoom_seat().get(i).getRoom_seat_number()) && !(TtRoomConstans.BOSS_SEAT_NUMBER + "").equals(mRoomBean.getRoom_seat().get(i).getRoom_seat_number())) {
                mMicData.add(new HnMicSeatVacancy(mRoomBean.getRoom_seat().get(i)));
            }
            if (HnUserControl.getInstance().isMe(mRoomBean.getRoom_seat().get(i).getUser_id())) {
                setMineSeatPostion(new Integer(mRoomBean.getRoom_seat().get(i).getRoom_seat_number()));
                if ("Y".equals(mRoomBean.getRoom_seat().get(i).getRoom_seat_voice_flg())) {
                    MINE_MIC_SERVER_OPEN = true;
                    setUpMicSeat(Integer.parseInt(mRoomBean.getRoom_seat().get(i).getRoom_seat_number()), true, false);
                } else {
                    MINE_MIC_SERVER_OPEN = false;
                    setUpMicSeat(Integer.parseInt(mRoomBean.getRoom_seat().get(i).getRoom_seat_number()), false, false);
                }
            }
        }
        if (mSeatFragment != null) mSeatFragment.seatMicSeatDate(mMicData);
        setWaitMicNum();

    }


    /**
     * 设置房间信息
     */
    private void setRoomMessage() {
        if (mActivity == null || mRoomBean == null) return;
        updataMarqueeData();
    }

    /**
     * 设置主持位甜心值
     */
    private synchronized void setHostHeart() {
        if (mRoomBean == null) return;
        if ("Y".equals(mRoomBean.getRoom_heart_stat_open_flg())
                || TtRoomConstans.ROOM_CATE_FRIEND.equals(mRoomBean.getRoom_category())
                || TtRoomConstans.ROOM_CATE_TEAMBATTLES.equals(mRoomBean.getRoom_category())) {
            if (mHostMessage == null) {
                mHostMessage = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
            }
        }
    }

    /**
     * 开始主持位倒计时
     */
    private synchronized void startHostTimer() {
        if (mHostCountDownTimer != null) mHostCountDownTimer.cancel();
        if (mHostMessage != null && mHostMessage.getRoom_seat_count_down_duration() > 0) {
            mHostCountDownTimer = new CountDownTimer(mHostMessage.getRoom_seat_count_down_duration() * 1000, 1000) {
                @Override
                public void onTick(long l) {
                    if (mActivity == null || mActivity.isFinishing()) return;
                    if (getTvHostTimeCount() != null) {
                        if (mHostMessage == null)
                            mHostMessage = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
                        if (mHostMessage.getRoom_seat_count_down_duration() > 0) {
                            if (View.VISIBLE != getTvHostTimeCount().getVisibility()) {
                                getTvHostTimeCount().setVisibility(View.VISIBLE);
                            }
                            mHostMessage.setRoom_seat_count_down_duration((int) (l / 1000));
                            getTvHostTimeCount().setText(l / 1000 + "s");
                        } else {
                            if (mHandler != null)
                                mHandler.sendEmptyMessage(CANCLE_HOST_COUNTDOWN_TIMER);
                            mHostMessage.setRoom_seat_count_down_duration(0);
                            if (getTvHostTimeCount() != null) {
                                getTvHostTimeCount().setVisibility(View.GONE);
                            }
                        }
                    }
                }

                @Override
                public void onFinish() {
                    if (mHostMessage != null)
                        mHostMessage.setRoom_seat_count_down_duration(0);
                    if (getTvHostTimeCount() != null) {
                        getTvHostTimeCount().setVisibility(View.GONE);
                    }
                }
            };
            mHostCountDownTimer.start();
        } else {
            if (mHostMessage != null) {
                mHostMessage.setRoom_seat_count_down_duration(0);
            }
            if (getTvHostTimeCount() != null) {
                getTvHostTimeCount().setVisibility(View.GONE);
            }
        }
    }

    /**
     * 设置房间等待数量
     */
    private synchronized void setWaitMicNum() {

        if (TtRoomConstans.ROOM_MODEL_FREE.equals(mRoomBean.getRoom_live_model())) {
        } else {
            if (mRoomBean.getNew_room_seat_wait_count().getOrdinary() < 0) {
                mRoomBean.getNew_room_seat_wait_count().setOrdinary(0);
            }
            if (mSeatFragment != null)
                mSeatFragment.setWaitNumState(mRoomBean.getNew_room_seat_wait_count().getOrdinary() + "", -1, mRoomBean.getNew_wait_location());
        }
    }

    /**
     * 设置自己的位置
     */
    public void setMineSeatPostion(int seatPosition) {
        this.mMineSeatPosition = seatPosition;
        if (getActivity() == null) return;
        ((LiveRoomActivity) getActivity()).setMineSeatPosition(mMineSeatPosition);
    }

    /**
     * 获取自己的麦位
     *
     * @return
     */
    public int getMineSeatPosition() {
        return this.mMineSeatPosition;
    }

    /**
     * 设置音乐分享 在麦上才显示
     *
     * @param visibility
     */
    private void setShareMusicVisibility(boolean visibility) {

        if (mIvShareMusic != null) {
            mIvShareMusic.setVisibility(visibility ? View.VISIBLE : View.GONE);
        }
    }

    private void setCollect() {
        if (mRoomBean == null) return;
        if (getActivity() != null && getActivity() instanceof LiveRoomActivity) {
            ((LiveRoomActivity) getActivity()).setRoomCollect(mRoomBean.getCollect_flg());
        }
    }

    public void changeFollowStatus(String state) {
        if (mRoomBean == null || mPublicChatAdapter == null || mHandler == null) return;
        mRoomBean.setUser_follow_flg(state);
        for (int i = 0; i < mPublicChatAdapter.getDefItemCount(); i++) {
            if (HnRoomPublicChatBean.MSG_LIVE_ROOM_FOLLOW_HOST == mPublicChatAdapter.getItem(i).getItemType()) {
                mPublicChatAdapter.getItem(i).setFollowFlg(true);
            }
        }
        if (mPublicChatAdapter != null) {
            mPublicChatAdapter.notifyDataSetChanged();
        }
        mHandler.removeMessages(COLLECT_ROOM_HINT);
    }

    public void setCollect(String state) {
        HnUserControl.getInstance().setCollectRoom(state, mRoomId, new HnUserControl.OnUserFollowListener() {
            @Override
            public void onSuccess(String uid, String state, Object response) {
                if (getActivity() == null) return;
                if ("Y".equals(state)) {
                    mRoomBean.setCollect_flg("N");
                } else {
                    mRoomBean.setCollect_flg("Y");
                }
                if (mHandler != null) mHandler.removeMessages(COLLECT_ROOM_HINT);
                setCollect();
                if (!TtRoomConstans.userIsOwner(mRoomBean.getUser_role_flg())) {
                    EventBus.getDefault().post(new EventBusBean("N".equals(state) ? 1 : 0, HnConstants.RoomImMsg.Collect_Room_State, mRoomBean));
                }

                for (int i = 0; i < mPublicChatAdapter.getDefItemCount(); i++) {
                    if (HnRoomPublicChatBean.MSG_COLLECT_ROOM_HINT == mPublicChatAdapter.getItem(i).getItemType()) {
                        mPublicChatAdapter.getItem(i).setCollectFlg(true);
                    }
                }
                if (mPublicChatAdapter != null) mPublicChatAdapter.notifyDataSetChanged();

            }

            @Override
            public void onError(int errCode, String msg) {
                if (getActivity() == null) return;

                if (HnServiceErrorUtil.USER_NOT_IN_THIS_ROOM == errCode) {
                } else {
                    HnToastUtils.showCenterToast(msg);
                }
            }
        });

    }

    private void clearPublicData() {
        clearPendingPublicChatUi();
        mPublicChatAdapter.getData().clear();
        mPublicChatAdapter.notifyDataSetChanged();
        addPublicChatSysData(true);

    }

    public String getFansGroupDescUrl() {
        if (mFansGroupInfoModel != null
                && mFansGroupInfoModel.getD() != null
                && !TextUtils.isEmpty(mFansGroupInfoModel.getD().getFans_group_desc_url())) {
            return mFansGroupInfoModel.getD().getFans_group_desc_url();
        }
        return "";
    }


    @OnClick({R.id.mIvPublicChat, R.id.mIvMic, R.id.mIvMore, R.id.mRbHintNewMsg, R.id.mIvSoundEffect,
            R.id.mIvGift, R.id.mIvNoticeTitle, R.id.moonDropEntry, R.id.mIvShareMusic, R.id.mIvPrivateMsg, R.id.mTvGoOtherRoom,
            R.id.mRlAllRedpacket, R.id.tvLiveNow, R.id.hivEarning, R.id.ivTopicCard,
            R.id.mIvPlayGame, R.id.tvFansGroup, R.id.ivEmotion, R.id.tvGoldRank, R.id.tvContribution, R.id.mLuckyBag})
    public void onViewClicked(View view) {
        if (!showCanClickTouch()) return;
        switch (view.getId()) {
            case R.id.moonDropEntry:
//                new MoonDropDialog(mActivity, moonDropData).show();
                break;
            //丛林之心
            case R.id.mLuckyBag:
                if (mRoomBean.getRoom_owner_info() == null) return;
                HnLiveRoomLuckyBagDialog.newInstance(mRoomBean.getRoom_owner_info().getUser_id(), meIsHost()).setOnClickUserHeadListener(new Function1<String, Unit>() {
                    @Override
                    public Unit invoke(String userId) {
                        showUserDialog(userId);
                        return null;
                    }
                }).show(getChildFragmentManager(), "");
                break;
            case R.id.ivEmotion:
                judgeLoginReconnect();
                HnRoomMicEmojiDialog.newInstance(mRoomId).show(mActivity.getSupportFragmentManager(), "micEmoji");
                break;
            case R.id.tvFansGroup:
                if (mFansBiz == null) return;
                if (mRoomBean == null || mRoomBean.getRoom_owner_info() == null) return;
                if (mActivity != null) {
                    mActivity.showDoing("fansGroup", null);
                }
                getFansGroupInfo();
                break;
            case R.id.mIvPlayGame:
                HnRoomGameListDialog.newInstance(mRoomId, TtRoomConstans.userIsManage(mRoomBean.getUser_role_flg()))
                        .show(getChildFragmentManager(), "gameListDialog");
                break;
            case R.id.ivTopicCard:
                if (checkPkAndTopicStatus() == STATUS_HAVE_PK) {
                    HnToastUtils.showCenterToast("当前正在pk中，无法开启话题");
                    return;
                }
                hnLiveRoomTopicListDialog = HnLiveRoomTopicListDialog.newInstance(mRoomId);
                hnLiveRoomTopicListDialog.show(getChildFragmentManager(), "topicDialog");
                break;
            case R.id.mIvSoundEffect://开麦闭麦
                if (getMineSeatPosition() >= 0) {
                    if (MINE_MIC_SERVER_OPEN) {
                        if (MINE_MIC_OPEN) {
                            setMicMuteState(false, true);
                            HnToastUtils.showCenterToast("已闭麦");
                        } else {
                            setMicMuteState(true, true);
                            HnToastUtils.showCenterToast("已开麦");
                        }
                        mIvSoundEffect.setImageDrawable(ContextCompat.getDrawable(mActivity, MINE_MIC_OPEN ? R.drawable.icon_room_mic : R.drawable.icon_room_close_mic));
                    } else {
                        HnToastUtils.showCenterToast("你已被管理闭麦");
                    }
                }
//                HnRoomSoundEffectDialog.newInstance(mRoomId).show(getFragmentManager(),"");
                break;
            case R.id.mTvGoOtherRoom:
                if (!TextUtils.isEmpty(mNowRedpacketAllRoomId) && !"0".equals(mNowRedpacketAllRoomId) && !mRoomId.equals(mNowRedpacketAllRoomId)) {
                    if (!meIsHost() && !isOnLive) {
                        HnRoomEnterActivity.luncher(getActivity(), mNowRedpacketAllRoomId, false, "", "");
                    } else {
                        HnToastUtils.showCenterToast("您当前正在直播哦~");
                    }
                }
                break;
            case R.id.mRlAllRedpacket:
                if (mRlAllRedpacket.getVisibility() != View.VISIBLE) return;
                if (mRedpacketBean == null || !mRedpacketBean.havaRedpacket()) return;
                mRedpacketBean.setGet_type(LyRedpacketContents.Redpacket_Type_All);
                LyRedpacketOpenDialog.Companion.newInstance(mRedpacketBean).setOnNewRedpacketListener(new LyRedpacketOpenDialog.OnNewRedpacketListener() {
                    @Override
                    public void newRedpacket(@Nullable LyOpenModel.DBean.NextRedEnvelopeBean bean, String type, String msg, Integer dataCount) {
                        mRoomBean.getRed_envelope().setDataCount(dataCount);
                        if (mRedpacketBean == null)
                            mRedpacketBean = new HnEnterRoomRedpacketBean.DataBean();
                        if (bean == null || !bean.havaRedpacket()) {
                            mRedpacketBean.setT_id("");
                        } else {
                            mRedpacketBean.setRoom_id(bean.getRoom_id());
                            mRedpacketBean.setContent(bean.getContent());
                            mRedpacketBean.setDuraiont_time(bean.getDuraiont_time());
                            mRedpacketBean.setGet_type(bean.getGet_type());
                            mRedpacketBean.setUser_id(bean.getUser_id());
                            mRedpacketBean.setUser_avatar(bean.getUser_avatar());
                            mRedpacketBean.setUser_nickname(bean.getUser_nickname());
                            mRedpacketBean.setT_id(bean.getT_id());
                        }
                        setRedpacketData(mRedpacketBean);
                    }
                }).show(mActivity.getSupportFragmentManager(), "");
                break;
//            case R.id.mIvRoomeEgg:
//                if (View.VISIBLE != mIvRoomeEgg.getVisibility()) return;
//                judgeLoginReconnect();
//                HnEggFrenzyDialog.newInstance(mRoomId).show(mActivity.getSupportFragmentManager(), "eggFrenzy");
//                break;
            case R.id.mIvBossNeed:
                if (mRoomBean != null && TtRoomConstans.ROOM_CATE_ORDER.equals(mRoomBean.getRoom_category())) {
                    if (mHostMessage != null && HnUserControl.getInstance().isMe(mHostMessage.getUser_id())) {
                        if (mOrderBean != null && mOrderBean.haveId()) {

                        } else {
                            HnToastUtils.showToastShort("还没有老板上麦哦");
                        }
                    } else if (mOrderBean != null && mOrderBean.haveId()) {

                    }
                }
                break;
            case R.id.mIvPrivateMsg:
                judgeLoginReconnect();
                mIvPrivateMsg.setSelected(false);
                HnRoomMsgListDialog.newInstance(!(isOnLive && meIsHost()), mRoomId).setOnItemClickListener(new HnRoomMsgListDialog.OnItemClickListener() {
                    @Override
                    public void onClick(boolean isChat, HnMessageListDataModel.DBean.UserDialogBean bean) {
                        if (isChat) {
                            HnRoomMsgChatDialog.newInstance(new HnChatFriendMsgBean(bean.getUser_id(), bean.getUser_avatar(),
                                            bean.getUser_nickname(), bean.getUser_frame_source(), bean.getUser_bubble_info()),
                                    bean.getUserShowNew(), mRoomId, !(isOnLive && meIsHost()))
                                    .show(mActivity.getSupportFragmentManager(), "msgChat");
                        } else {
                            HnUserHomeActivity.luncher(mActivity, bean.getUser_id());
                        }
                    }

                    @Override
                    public void onDismiss() {
                        if (mIvPrivateMsg != null) mIvPrivateMsg.setSelected(false);
                    }
                }).show(mActivity.getSupportFragmentManager(), "msgList");
                break;

            case R.id.mRbHintNewMsg:
                setNewMsgGone();
                break;

            case R.id.mIvShareMusic:
//                HnRoomMusicActivity.luncher(mActivity, mPlayMusicInfo, getMineSeatPosition() == 0 ? MINE_MIC_OPEN : true);
                showMusicDialog();
                break;
            case R.id.mIvPublicChat:
                if (getActivity() == null) return;
                if (((LiveRoomActivity) getActivity()).ismIsShutUp()) {
                    mActivity.setTipDialog(HnUiUtils.getString(R.string.you_have_notcan_send_chat), HnTipDialog.Builder.ICON_TYPE_FAIL);
                } else {
                    showInputMsgDialog();
                }
                break;
            case R.id.mIvMic:
                AndPermission.with(getActivity())
                        .runtime()
                        .permission(Permission.Group.MICROPHONE, Permission.Group.STORAGE)
                        .rationale(new RuntimeRationale())
                        .onGranted(new Action<List<String>>() {
                            @Override
                            public void onAction(List<String> data) {
                                if (getActivity() == null) return;
                                if (getMineSeatPosition() >= 0 && MINE_MIC_SERVER_OPEN) {
                                    if (MINE_MIC_OPEN) {
                                        setMicMuteState(false, true);
                                        HnToastUtils.showCenterToast("已闭麦");
                                    } else {
                                        setMicMuteState(true, true);
                                        HnToastUtils.showCenterToast("已开麦");
                                    }
                                }
                            }
                        })
                        .onDenied(new Action<List<String>>() {
                            @Override
                            public void onAction(List<String> permissions) {
                                // 这些权限被用户总是拒绝。
                                if (getActivity() == null) return;
                                HnCheckPermissionUtil.getInstance().showToSettingDialog(getActivity(), String.format(HnUiUtils.getString(R.string.message_permission_always_failed),
                                        TextUtils.join("\n", Permission.transformText(getContext(), permissions))));
                            }
                        }).start();

                break;


            case R.id.mIvMore:
                boolean isAdmin = false;
                if (TtRoomConstans.userIsManage(mRoomBean.getUser_role_flg())) {
                    isAdmin = true;
                }
                showMoreDialog(isAdmin);
                break;
            case R.id.mIvGift:
                if (getActivity() == null) return;

                ((LiveRoomActivity) getActivity()).showGiftDialog(mFreeGiftPacketPopShow);
                mFreeGiftPacketPopShow = false;
                break;
            case R.id.mRlBossOrder:
                if (mRoomBean == null) return;

                break;
            case R.id.mIvNoticeTitle:
                if (mRoomBean == null) return;
                if (!TextUtils.isEmpty(mRoomBean.getRoom_notice_word())) {

                    showNoticePop(view, false);
                }

                break;
            case R.id.tvLiveNow:
                if (meIsHost()) {
                    HnAppManager.getInstance().finishActivity(mActivity);
                    FloatingView.clearFloatData();
                    FloatingView.get().remove();
                    LiveRoomStartSetMessageActivity.luncher(mActivity, HnUserControl.getInstance().getOwnerLiveRoomId(), true);
                }
                break;
            case R.id.hivEarning:
                HnLiveRoomGiftActivity.luncher(mActivity, mRoomId);
                break;
            case R.id.tvContribution:
                if (getActivity() != null) {
                    if (getActivity() instanceof LiveRoomActivity) {
                        ((LiveRoomActivity) getActivity()).showRankDialog();
                    }
                }
                break;

        }
    }


    private void showMoreDialog(boolean isAdmin) {
        if (mRoomBean == null) return;
        HnLiveRoomMoreFunDialog.newInstance(
                mRoomId,
                ((LiveRoomActivity) getActivity()).getIsMeOnSeat(),
                MINE_MIC_OPEN,
                meIsHost(),
                isOnLive,
                isAdmin,
                mRoomBean.getRoom_welcome_word(),
                mRoomBean.getRoom_heart_stat_open_flg(),
                mRoomBean.getRoom_owner_info().getUser_id(),
                mRoomBean.getRoom_sign_flg(),
                getMineMicSeatPosition(),
                "Y".equals(mRoomBean.getRoom_game_flg()),
                "Y".equals(mRoomBean.getCan_pk_flg()),
                mPkFragment == null ? 0 : mPkFragment.getStep(),
                !(mRoomBean == null || !"Y".equals(mRoomBean.getRoom_game_flg())),
                mRoomBean.getUser_role_flg(),
                mRoomBean.getRoom_background_url(), mRoomBean.getRoom_background_source()
        )
                .setOnSmallOrAnimListener(new HnLiveRoomMoreFunDialog.OnSmallOrAnimListener() {
                    @Override
                    public void onClickType(String type) {
                        if (getActivity() == null || mActivity == null) return;
                        switch (type) {
                            case "clearPublic":
                                TtRoomSendMessageModel sendMessageModel = new TtRoomSendMessageModel();
                                sendMessageModel.setD(new TtRoomSendMessageModel.DBean());

                                HnRoomImMsgEntity model = new HnRoomImMsgEntity();
                                model.setType(HnConstants.RoomImMsg.ROOM_CLEAR_PUBLIC);
                                HnRoomImMsgEntity.DataBean data = new HnRoomImMsgEntity.DataBean();
                                data.setRoom_id(mRoomId);
                                model.setData(data);
                                sendMessageModel.getD().setMsg_push_data(model);
                                EventBus.getDefault().post(new HnRoomPushConst(HnRoomPushConst.ROOM_CLEAR_PUBLIC, sendMessageModel));
                                break;
                            case "roomMicEmoji":
                                judgeLoginReconnect();
                                HnRoomMicEmojiDialog.newInstance(mRoomId).show(mActivity.getSupportFragmentManager(), "micEmoji");
                                break;
                            case "roomMute":
                                setRoomSoundState();
                                break;
                            case "roomClearChat":

                                break;
                            case "notice"://通知粉丝
                                CommDialog.newInstance(mActivity)
                                        .setContent("每2个小时可以通知1次\n" +
                                                "粉丝来收听直播，确认通知？")
                                        .setLeftText("取消")
                                        .setRightText("立即通知")
                                        .setClickTwoListener(new CommDialog.TwoSelDialog() {
                                            @Override
                                            public void leftClick() {
                                            }

                                            @Override
                                            public void rightClick() {
                                                if (mLiveBiz != null) {
                                                    if (mActivity == null) return;
                                                    if (mActivity.isFinishing()) return;
                                                    mActivity.showDoing("notifyFans", null);
                                                    mLiveBiz.notifyFans(mRoomId, new BaseRequestStateListener() {
                                                        @Override
                                                        public void requesting() {
                                                        }

                                                        @Override
                                                        public void requestSuccess(String type, String response, Object obj) {
                                                            if (mActivity == null) return;
                                                            if (mActivity.isFinishing()) return;
                                                            mActivity.done();
                                                            HnLiveRoomNotifyFansModel model = (HnLiveRoomNotifyFansModel) obj;
                                                            if (model != null) {
                                                                if (model.getD() != null) {
                                                                    if (0 == model.getD().getSeconds()) {//0发送成功
                                                                        if (!TextUtils.isEmpty(model.getD().getMsg())) {
                                                                            HnToastUtils.showCenterToast(model.getD().getMsg());
                                                                        }
                                                                    } else {
                                                                        CommDialog.newInstance(mActivity)
                                                                                .setContent("暂时不可通知哦\n" +
                                                                                        DateUtils.secondToTime(model.getD().getSeconds()) + "后可再次通知粉丝")
                                                                                .setRightText("我知道了")
                                                                                .setClickTwoListener(new CommDialog.TwoSelDialog() {
                                                                                    @Override
                                                                                    public void leftClick() {
                                                                                    }

                                                                                    @Override
                                                                                    public void rightClick() {
                                                                                    }
                                                                                })
                                                                                .show();
                                                                    }
                                                                }
                                                            }
                                                        }

                                                        @Override
                                                        public void requestFail(String type, int code, String msg) {
                                                            if (mActivity == null) return;
                                                            if (mActivity.isFinishing()) return;
                                                            mActivity.done();
                                                        }
                                                    });
                                                }
                                            }
                                        })
                                        .show();
                                break;
                            case "bg"://房间背景
                                if (mRoomBean == null) return;
                                if (mRoomBean.getRoom_category() == null) return;
                                HnLiveRoomBgDialog.newInstance(
                                        mRoomBean.getRoom_category(),
                                        mRoomBean.getRoom_background() - 1,
                                        mRoomBean.getRoom_background_img())
                                        .setOnViewClickListener(new HnLiveRoomBgDialog.OnViewClickListener() {
                                            @Override
                                            public void onSureClick(String position) {
                                                if (mActivity == null) return;
                                                if (mActivity.isFinishing()) return;
                                                if (mLiveBiz != null) {
                                                    mLiveBiz.setLiveRoomBg(mRoomId, position, null);
                                                }
                                            }
                                        })
                                        .show(getChildFragmentManager(), "liveRoomChangeBgDialog");
                                break;
                            case "topic"://话题
                                HnLiveRoomSetTopicDialog.newInstance(mRoomBean.getRoom_notice_word())
                                        .setOnItemClickListener(text -> {
                                            if (mActivity == null) return;
                                            if (mActivity.isFinishing()) return;
                                            if (mLiveBiz != null) {
                                                mLiveBiz.setLiveRoomTopic(mRoomId, text, new BaseRequestStateListener() {
                                                    @Override
                                                    public void requesting() {
                                                    }

                                                    @Override
                                                    public void requestSuccess(String type, String response, Object obj) {
                                                        HnToastUtils.showCenterToast("保存成功");
                                                    }

                                                    @Override
                                                    public void requestFail(String type, int code, String msg) {
                                                        if (!TextUtils.isEmpty(msg)) {
                                                            HnToastUtils.showCenterToast(msg);
                                                        }
                                                    }
                                                });
                                            }
                                        })
                                        .show(getChildFragmentManager(), "liveRoomTopicDialog");
                                break;
                            case "soundEffect":
//                        HnRoomSoundEffectDialog.newInstance(mRoomId).show(getFragmentManager(),"");
                                break;
                            case "pk":
                                if (mPkFragment == null) return;
                                mPkFragment.showApplyDialog();
                                break;
                            case "roomVol":
                                showRoomVolDialog();
                                break;
                        }
                    }

                    @Override
                    public void onMicOpenClick(int height) {
//                HnRoomSoundEffectDialog.newInstance(mRoomId,height).show(getFragmentManager(),"");
                    }

                    @Override
                    public void onClickNotify(boolean isAnim) {
                        if (isAnim) {
                            if (!HnPrefUtils.getBoolean(HnConstants.Setting.ROOM_NOTIFY_OPEN, true)) {
                                if (mNotifyManager != null) mNotifyManager.clearAllData();
                            }
                        }
                    }

                    @Override
                    public void onClick(boolean isAnim) {
                        if (isAnim) {
                            if (HnPrefUtils.getBoolean(HnConstants.Setting.ROOM_ANIM_OPEN, true)) {
                                //  打开特效
                                mRoomAnimOpen = true;
                                if (getRoomGiftLayout() != null) {
                                    getRoomGiftLayout().setVisibility(View.VISIBLE);
                                }
                                if (getActivity() != null) {
                                    ((LiveRoomActivity) getActivity()).showBigGift(true);
                                }
                            } else {
                                //  关闭特效
                                mRoomAnimOpen = false;
                                if (getRoomGiftLayout() != null) {
                                    getRoomGiftLayout().setVisibility(View.GONE);
                                }
                                if (mGiftRoomManager != null)
                                    mGiftRoomManager.clear();
                                if (getActivity() != null) {
                                    ((LiveRoomActivity) getActivity()).showBigGift(false);
                                }
                                if (mGiftAnimationControl != null)
                                    mGiftAnimationControl.clearData();
                            }
                        } else {
                            if (getActivity() == null) return;
                            // 最小化
                            ((LiveRoomActivity) getActivity()).smallRoom();
                        }
                    }
                }).show(mActivity.getSupportFragmentManager(), "moreFun");
    }

    private void showRoomVolDialog() {
        if (mActivity == null || mActivity.isFinishing()) {
            return;
        }
        HnRoomVolDialog
                .Companion
                .getInstance()
                .show(getChildFragmentManager());
    }

    /**
     * 礼物存储麦上的有效的人
     */
    private ArrayList<TtEnterRoomMessageModel.DBean.RoomSeatBean> mAllMicUserData = new ArrayList<>();

    public ArrayList<TtEnterRoomMessageModel.DBean.RoomSeatBean> getMicSeatUser() {
        mAllMicUserData.clear();
        if (mHostMessage != null && !"0".equals(mHostMessage.getUser_id()) && !HnUserControl.getInstance().isMe(mHostMessage.getUser_id())) {
            mAllMicUserData.add(new TtEnterRoomMessageModel.DBean.RoomSeatBean(mHostMessage.getUser_id(),
                    mHostMessage.getUser_avatar(), mHostMessage.getUser_nickname(), mHostMessage.getRoom_seat_number()));
        }
        List<HnMicSeatVacancy> mMicData = getMicSeatUserData();
        for (int i = 0; i < mMicData.size(); i++) {
            if (mMicData.get(i).getSeat() != null && !"0".equals(mMicData.get(i).getSeat().getUser_id())
                    && !HnUserControl.getInstance().isMe(mMicData.get(i).getSeat().getUser_id())) {
                mAllMicUserData.add(new TtEnterRoomMessageModel.DBean.RoomSeatBean(mMicData.get(i).getSeat().getUser_id(),
                        mMicData.get(i).getSeat().getUser_avatar(),
                        mMicData.get(i).getSeat().getUser_nickname(),
                        mMicData.get(i).getSeat().getRoom_seat_number()));
            }
        }
        return mAllMicUserData;
    }


    private void clickHostSeat() {
        if (!showCanClickTouch()) return;
        if (mRoomBean == null) return;
        if (getIvHost() == null) return;
        if (mHostMessage == null) {
            mHostMessage = getHostMessage();
        }
        if (mHostMessage == null) return;
        if (HnUserControl.getInstance().isMe(mHostMessage.getUser_id())) {
            showUserDialog(mHostMessage.getUser_id(), false);
        } else {
            showUserDialog(mHostMessage.getUser_id(), true);
        }
    }

    /**
     * 发消息弹出框
     */
    private void showInputMsgDialog() {
        if (mInputDialog == null) {
            initInputDiaolog();
        }
        if (mPublicChatAdapter != null && mPublicChatAdapter.getData() != null)
            mInputDialog.setMsgChatData(mPublicChatAdapter.getData());
//        mInputDialog.setAllRoom(getMineMicSeatPosition() >= 0, mRoomId);
        mInputDialog.setRoomId(mRoomId);
        mInputDialog.show(getActivity().getSupportFragmentManager(), "roomInput");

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

    /**
     * 房间声音设置
     */
    private void setRoomSoundState() {
        if (HnPrefUtils.getBoolean(HnConstants.Setting.ROOM_SOUND_OPEN, true)) {
            setOtherMuteState(true);
        } else {
            setOtherMuteState(false);
        }
    }


    @Override
    public void onResume() {
        super.onResume();
        if (mFirstRechargeActivityController != null) {
            mFirstRechargeActivityController.onRoomResumed();
        }
        FrescoExtKt.setControllerDefRes(mIvGift, R.drawable.gif_room_gift_nomarl_s);
        startEggAnimation();
        setSoundLevelUpdate(isOnLive);
        if (mBannerActivity != null && mBannerData != null && mBannerData.size() > 1) {
            mBannerActivity.startTurning();
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        if (mFirstRechargeActivityController != null) {
            mFirstRechargeActivityController.onRoomPaused();
        }
        if (mBannerActivity != null) mBannerActivity.stopTurning();
        dismissRecommendRoomTip();
        finishAddPublicChatData();
    }

    @Override
    public void onStop() {
        super.onStop();
        if (mPortraitAnimator != null) this.mPortraitAnimator.forceStop();
        if (mSeatFragment != null) {
            mSeatFragment.forceStopAllAnimations();
        }
        setMineMicOpen(MINE_MIC_OPEN);

        stopEggAnimation();
        if (mBannerActivity != null) mBannerActivity.stopTurning();

    }

    @Override
    public void onDestroyView() {
        finishAddPublicChatData();
        giftMessageParser.cancelPending();
        imMessageDispatcher.cancelPending();
        clearPendingPublicChatUi();
        mHandler.removeCallbacksAndMessages(null);
        if (msgBuffer != null) {
            msgBuffer.release();
            msgBuffer = null;
        }
        if (mRecyclerMsg != null) mRecyclerMsg.setAdapter(null);
        mPublicChatAdapter = null;
        if (mFirstRechargeActivityController != null) {
            mFirstRechargeActivityController.release();
            mFirstRechargeActivityController = null;
        }
        super.onDestroyView();
    }

    public void finishAddPublicChatData() {
        if (mPublicChatAdapter == null) return;
        List<HnRoomPublicChatBean> snapshot = new ArrayList<>(mPublicChatAdapter.getData());
        synchronized (this) {
            snapshot.addAll(mPendingPublicUiMessages);
        }
        if (msgBuffer != null) snapshot.addAll(msgBuffer.snapshotPendingPublicMessages());
        HnRoomPublicChatUtils.getInstance().saveRoomSnapshot(mRoomId, snapshot, 0);
    }

    @Override
    public void onDestroy() {
        TtZegoInit.getInstance().removeIZegoEventHandler(zegoEventHandler);
        super.onDestroy();
        EventBus.getDefault().unregister(this);
        if (msgBuffer != null) {
            msgBuffer.release();
            msgBuffer = null;
        }
        clearData();
        if (getMusicPlayer().getCurrentResource() != null) {
            getMusicPlayer().getCurrentResource().setMusicState(2);
        }

        if (mMusicManager != null) mMusicManager.removeMusicPlayCallback(this);
        if (mTcChatRoomListener != null) mTcChatRoomListener.removeMsgListener();
    }

    private void clearData() {
        if (getSVGASpeak() != null) {
            getSVGASpeak().stopAnimation(true);
            getSVGASpeak().clearAnimation();
        }


        if (mRedpacketAllManager != null) {
            mRedpacketAllManager.clearAllData();
            mRedpacketAllManager = null;
        }
        if (mEnterRoomManager != null) {
            mEnterRoomManager.clearAllData();
            mEnterRoomManager = null;
        }
        if (mRelationManager != null) {
            mRelationManager.clearAllData();
            mRelationManager = null;
        }
        if (mGiftRoomManager != null) {
            mGiftRoomManager.clearAllData();
            mGiftRoomManager = null;
        }
        if (mNotifyManager != null) {
            mNotifyManager.clearAllData();
            mNotifyManager = null;
        }
        if (mKnighthoodUpgradManager != null) {
            mKnighthoodUpgradManager.clearAllData();
            mKnighthoodUpgradManager = null;
        }
        if (mGiftAnimationControl != null) {
            mGiftAnimationControl.clearData();
            mGiftAnimationControl = null;
        }
        if (getIvHeadWear() != null) {
            getIvHeadWear().clearFrescoUrl();
        }
        if (mHostCountDownTimer != null) {
            mHostCountDownTimer.cancel();
            mHostCountDownTimer = null;
        }
        if (mRedpacketCountDownTimer != null) {
            mRedpacketCountDownTimer.cancel();
            mRedpacketCountDownTimer = null;
        }
        if (mSeatFragment != null) {
            mSeatFragment.cancelAllTimers();
            getChildFragmentManager().beginTransaction().remove(mSeatFragment).commitAllowingStateLoss();
            mSeatFragment = null;
        }
    }


    //###########################################################        声网回调监听   start  ##################################################################


    //###########################################################        声网回调监听  end  ##################################################################

    //###########################################################        接口请求返回  start ##################################################################

    @Override
    public void requesting() {
        mActivity.showDoing("", null);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mRoomBiz == null) return;
        mActivity.done();
        if (mBroadCastBiz.BroadCastCurrent.equals(type)) {
            HnBroadCastCurrentModel model = (HnBroadCastCurrentModel) obj;
            if (model == null || model.getD() == null || TextUtils.isEmpty(model.getT())) {
                return;
            }
            updateBroadCastData(model.getD().getRow(), model.getT());
        } else if (mRoomBiz.RoomChatRecord.equals(type)) {
            HnRoomChatRecordModel model = (HnRoomChatRecordModel) obj;
            if (model == null
                    || model.getD() == null
                    || model.getD().getList() == null
                    || model.getD().getList().size() <= 0) {
                addPublicChatSysData(isFirstJoin);
                return;
            }
            if (mPublicChatAdapter != null) {
                Collections.reverse(model.getD().getList());
                if (!meIsHost()) {
                    for (int i = 0; i < model.getD().getList().size(); i++) {
                        HnRoomChatRecordModel.DBean.ListBean bean = model.getD().getList().get(i);
                        if (msgBuffer != null) {
                            if ("word".equals(bean.getChat_type())) {
                                msgBuffer.addDataToBuffer(
                                        new HnRoomPublicChatBean.Builder()
                                                .setItemType(HnRoomPublicChatBean.MSG_NOMAL_MSG)
                                                .setContent(bean.getContent())
                                                .setUserId(bean.getUser_id())
                                                .setUserName(bean.getUser_nickname()).setUserColorfulNickname(bean.getUser_colorful_nickname())
                                                .setUserAvater(bean.getUser_avatar())
                                                .setUserTitleSource(bean.getUser_title_source())
                                                .setUserSex(bean.getUser_gender())
                                                .setUserRichLv(bean.getUser_rich_level())
                                                .setUserType(bean.getUser_role_flg())
                                                .setUserShowNew("Y".equals(bean.getUser_show_new()))
                                                .setGuardType(bean.getUser_radio_guard_top_flg())
                                                .setUserNumber(bean.getUser_number())
                                                .setUserCharmLv(bean.getUser_charm_level())
                                                .setUserNobilitySource(bean.getUser_nobility_source())
                                                .setUser_agent_category(bean.getUser_agent_category())
                                                .setFans_group_name(bean.getFans_group_name())
                                                .setFans_group_user_level(bean.getFans_group_user_level())
                                                .setIs_last_month_super_user(bean.getIs_last_month_super_user())
                                                .setUser_bubble_source(bean.getUser_bubble_source())
                                                .build()
                                );
                            } else if ("expression".equals(bean.getChat_type())) {
                                msgBuffer.addDataToBuffer(
                                        new HnRoomPublicChatBean.Builder()
                                                .setItemType(HnRoomPublicChatBean.MSG_NOMAL_EMOTION_MSG)
                                                .setContent(bean.getContent())
                                                .setUserId(bean.getUser_id())
                                                .setUserName(bean.getUser_nickname()).setUserColorfulNickname(bean.getUser_colorful_nickname())
                                                .setUserAvater(bean.getUser_avatar())
                                                .setUserTitleSource(bean.getUser_title_source())
                                                .setUserSex(bean.getUser_gender())
                                                .setUserRichLv(bean.getUser_rich_level())
                                                .setUserType(bean.getUser_role_flg())
                                                .setUserShowNew("Y".equals(bean.getUser_show_new()))
                                                .setGuardType(bean.getUser_radio_guard_top_flg())
                                                .setUserNumber(bean.getUser_number())
                                                .setUserCharmLv(bean.getUser_charm_level())
                                                .setUserNobilitySource(bean.getUser_nobility_source())
                                                .setUser_agent_category(bean.getUser_agent_category())
                                                .setFans_group_name(bean.getFans_group_name())
                                                .setFans_group_user_level(bean.getFans_group_user_level())
                                                .setIs_last_month_super_user(bean.getIs_last_month_super_user())
                                                .setUser_bubble_source(bean.getUser_bubble_source())
                                                .build()
                                );
                            }
                        }
                    }
                }
                addPublicChatSysData(isFirstJoin);
                try {
                    if (mRecyclerMsg != null && !mPublicChatAdapter.getData().isEmpty()) {
                        mRecyclerMsg.smoothScrollToPosition(mPublicChatAdapter.getDefItemCount() - 1);
                    }
                } catch (Exception e) {
                }
            }
        } else if (mFansBiz.FansGroupInfo.equals(type)) {
            mFansGroupInfoModel = (HnFansGroupInfoModel) obj;
            //是否显示免费礼物
            if (mFansGroupInfoModel == null
                    || mFansGroupInfoModel.getD() == null
                    || mFansGroupInfoModel.getD().getGroup_info() == null) {
                ((LiveRoomActivity) mActivity).setFreeFansGroupGiftVisible(false);
                return;
            }
            if (mRoomBean == null || mRoomBean.getRoom_owner_info() == null) {
                return;
            }
            if ("Y".equals(mFansGroupInfoModel.getD().getGroup_info().getMy_exists_flg())) {
                //我已经加入
                HnFansGroupSignDialog
                        .newInstance(
                                mRoomBean.getRoom_owner_info().getUser_id(),
                                mFansGroupInfoModel.getD().getFans_group_desc_url(),
                                mRoomBean.getRoom_owner_info().getUser_nickname(),
                                meIsHost())
                        .setListener(new HnFansGroupSignDialog.OnDismissEvent() {
                            @Override
                            public void dismiss() {
//                                getFansGroupInfo();
                            }
                        })
                        .show(getChildFragmentManager(), "");
            } else {
                HnFansGroupUserNotJoinDialog
                        .newInstance(
                                mFansGroupInfoModel.getD().getGroup_info(),
                                meIsHost(),
                                mFansGroupInfoModel.getD().getUser_coin(),
                                mFansGroupInfoModel.getD().getFans_group_desc_url(),
                                mRoomBean.getRoom_owner_info().getUser_nickname())
                        .setOnJoinFansGroupListener(new HnFansGroupUserNotJoinDialog.OnJoinFansGroupListener() {
                            @Override
                            public void joinSuccess(HnFansGroupJoinModel.DBean d) {
                                if (mActivity != null && d != null) {
                                    ((LiveRoomActivity) mActivity).setFreeFansGroupGiftVisible(true);
                                    ((LiveRoomActivity) mActivity).startFansGroupCountDown(d.getGift_duration());
                                }
                            }

                            @Override
                            public void onDismiss() {
//                                getFansGroupInfo();
                            }
                        })
                        .show(getChildFragmentManager(), "");
            }
//            ((LiveRoomActivity)mActivity).setFreeFansGroupGiftVisible(
//                    "Y".equals(mFansGroupInfoModel.getD().getGroup_info().getMy_exists_flg())
//            );
        } else if (mRoomBiz.RoomEnterInfo.equals(type)) {
            HnRoomEnterInfoModel model = (HnRoomEnterInfoModel) obj;
            if (model == null
                    || model.getD() == null
                    || TextUtils.isEmpty(model.getD().getSend_flgX())
                    || !"Y".equals(model.getD().getSend_flgX())) {
                return;
            }
            setRoomEnterInfo(model);

        } else if (mRoomBiz.RoomHostInviteUserMic.equals(type)) {

        } else if (mRoomBiz.RoomRejectHostInvite.equals(type)) {
            TtRoomSendMessageModel model = (TtRoomSendMessageModel) obj;
            if (model == null || model.getD() == null || model.getD().getMsg_push_data() == null) {
                return;
            }
            if (getActivity() instanceof LiveRoomActivity) {
                ((LiveRoomActivity) getActivity()).matchImMessage(model.getD().getMsg_push_data());
            }
        } else if (mRoomBiz.RoomOrderChangeState.equals(type)) {
            if (mOrderBean == null) {
                mOrderBean = new TtEnterRoomMessageModel.DBean.OrderDemandBean();
            }
            mOrderBean.setId("0");
        } else if (mRoomBiz.RoomOrderSkill.equals(type)) {
            HnRoomOrderSkillModel model = (HnRoomOrderSkillModel) obj;
            if (model.getD() != null && model.getD().getList() != null && model.getD().getList().size() > 0) {

            } else {
                HnToastUtils.showToastShort("暂无可派单技能");
            }
        } else if (mRoomBiz.RoomLeaveMicSeat.equals(type)) {//下麦
            setDownMicSeat(true);
            int leaveSeatItem = Integer.parseInt(response);
            if (-1 != leaveSeatItem) {
                if (mSeatFragment != null) {
                    mSeatFragment.roomMicSeatUpOrDown(null, leaveSeatItem - 1, false);
                }
            }


        } else if (mRoomBiz.RoomGotoSeat.equals(type)) {
            /**
             * 上麦
             */
            TtRoomSendMessageModel model = (TtRoomSendMessageModel) obj;
            if (getActivity() instanceof LiveRoomActivity) {
                ((LiveRoomActivity) getActivity()).matchImMessage(model.getD().getMsg_push_data());
            }
        } else if (mRoomBiz.RoomMicLock.equals(type)) {
            TtRoomMicOperateModel model = (TtRoomMicOperateModel) obj;
            if (model != null && model.getD() != null) {
                if (mSeatFragment != null) {
                    mSeatFragment.roomMicSeatLock(model.getD().getSeat_number() - 1, model.getD().getOpen_flg());
                }
            }
        } else if (mRoomBiz.RoomMicHeartCoinReset.equals(type)) {
            try {
                int seat = Integer.parseInt(response);
                if (seat == 0) {
                    if (mHostMessage == null)
                        mHostMessage = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
                    mHostMessage.setRoom_seat_heart_value("0");
                    setHostHeart();
                } else if (seat > 0 && (seat - 1) < getMicSeatUserData().size()) {
                    if (mSeatFragment != null)
                        mSeatFragment.roomMicSeatHeartCoin(null, seat - 1, "0");
                }
            } catch (Exception e) {
            }

        } else if (mRoomBiz.RoomMicTimer.equals(type)) {
            HnRoomMicTimerModel model = (HnRoomMicTimerModel) obj;
            try {
                int seat = Integer.parseInt(model.getD().getSeat_number());
            } catch (Exception e) {
            }
        } else if (mRoomBiz.ActivityBanner.equals(type)) {
            HnRoomActivityBannerModel model = (HnRoomActivityBannerModel) obj;
            if (model.getD() != null && model.getD().getList() != null) {
                if (mBannerData == null) mBannerData = new ArrayList<>();
                mBannerData.clear();
                mBannerData.addAll(model.getD().getList());
                setBanner();
            } else {
                if (mBannerActivity != null) mBannerActivity.setVisibility(View.GONE);
            }
        } else if (mRoomBiz.RoomSendRoomMsg.equals(type)) {
            TtRoomSendMessageModel model = (TtRoomSendMessageModel) obj;
            if (model.getD() != null && model.getD().getMsg_push_data() != null) {
                if (getActivity() instanceof LiveRoomActivity) {
                    ((LiveRoomActivity) getActivity()).matchImMessage(model.getD().getMsg_push_data());
                }
            }
        } else if (mRoomBiz.RoomPKInfo.equals(type)) {
            HnAcceptPkInviteModel model = (HnAcceptPkInviteModel) obj;
            if (model.getD() == null) return;
            startPkMessage(model.getD());
        } else if (mNuggetBiz.NuggetInfo.equals(type)) {
            HnNuggetInfoModel model = (HnNuggetInfoModel) obj;
            if (model == null || model.getD() == null) {
                return;
            }
            HnNuggetDialog.Companion.getInstance(
                    mRoomId,
                    HnDimenUtil.px2dip(mActivity, (float) (HnSystemUtils.getScreenW(mActivity) * 1.34)),
                    model.getD()
            ).show(mActivity.getSupportFragmentManager());
        } else if(mRoomBiz.ROOM_GAMES_LIST_DETAIL.equals(type)) {
            HnRoomGameDetailtModel model = (HnRoomGameDetailtModel) obj;
            if (model == null) return;
            if (!model.getD().getGameUrl().isEmpty()) {
                HnWebDialog.newInstance(model.getD().getGameUrl()).show(mActivity.getSupportFragmentManager(), "webDialog");
            }
        }
    }

    /** Applies the rabbit bonus window returned by live/room/enter or room/detail. */
    private void applyRabbitWindowFromRoomData(TtEnterRoomMessageModel.DBean roomData) {
        if (moonDropEntry == null || roomData == null) return;
        long startTime = roomData.getRabbit_start_time();
        long endTime = roomData.getRabbit_end_time();
        long now = System.currentTimeMillis() / 1000L;
        if (startTime <= 0L || endTime <= startTime || now >= endTime) {
            moonBoostEntryShown = false;
            moonDropEntry.setVisibility(View.GONE);
            return;
        }
        moonBoostEntryShown = true;
        moonDropEntry.showDuringWindow(startTime, endTime, now);
    }

    /** Handles the dedicated boost message without routing it through notices. */
    private void handleFragmentCollectBoostMessage(String content) {
        if (TextUtils.isEmpty(content)) return;
        try {
            if (mGson == null) mGson = new Gson();
            HnFragmentCollectBoostMessage message = mGson.fromJson(content, HnFragmentCollectBoostMessage.class);
            HnFragmentCollectBoostMessage.DataBean data = message == null ? null : message.getData();
            if (message == null || data == null
                    || !HnConstants.RoomImMsg.FRAGMENT_COLLECT_BOOST.equals(message.getType())) {
                return;
            }
            String event = data.getEvent();
            if (!TextUtils.isEmpty(event) && !"upcoming".equals(event) && !"active".equals(event)) return;

            String channel = data.getChannel();
            boolean currentRoom = !TextUtils.isEmpty(mRoomId)
                    && data.getRoomId() == parseRoomId(mRoomId);
            String listDedupeKey = data.getBoostEventId() + ":" + channel;
            String displayContent = TextUtils.isEmpty(data.getContent()) ? message.getMsg() : data.getContent();
            boolean showInRoomList = ("room".equals(channel) && currentRoom)
                    || ("global".equals(channel) && !currentRoom);
            if (showInRoomList && !TextUtils.isEmpty(displayContent)
                    && displayedMoonBoostMessages.add(listDedupeKey)) {
                addPublicChatData(new HnRoomPublicChatBean.Builder()
                        .setItemType(HnRoomPublicChatBean.MSG_FRAGMENT_COLLECT_BOOST)
                        .setRoomId(String.valueOf(data.getRoomId()))
                        .setContent(displayContent)
                        .build(), null);
            }

            // Only the selected room's room-channel message controls this entry.
            if (!"room".equals(channel) || !currentRoom || moonDropEntry == null) return;

            long serverNow = message.getTime() > 0L
                    ? message.getTime()
                    : System.currentTimeMillis() / 1000L;
            long rabbitStartTime = data.getRabbitStartTime();
            long rabbitEndTime = data.getRabbitEndTime();
            if (rabbitStartTime <= 0L || rabbitEndTime <= rabbitStartTime
                    || serverNow >= rabbitEndTime) {
                moonBoostEntryShown = false;
                moonDropEntry.setVisibility(View.GONE);
                return;
            }
            if (!handledMoonBoostMessages.add(listDedupeKey)) return;
            moonBoostEntryShown = true;
            moonDropEntry.showDuringWindow(rabbitStartTime, rabbitEndTime, serverNow);
        } catch (Exception ignored) {
            // A malformed custom message must not affect normal room messages.
        }
    }

    /** Opens the activity dialog for a drop delivered to the current user. */
    private void handleFragmentCollectDropMessage(String content) {
        if (TextUtils.isEmpty(content)) return;
        try {
            if (mGson == null) mGson = new Gson();
            HnFragmentCollectDropMessage message = mGson.fromJson(content, HnFragmentCollectDropMessage.class);
            HnFragmentCollectDropMessage.DataBean data = message == null ? null : message.getData();
            if (message == null || data == null
                    || !HnConstants.RoomImMsg.FRAGMENT_COLLECT_DROP.equals(message.getType())) {
                return;
            }
            if (!TextUtils.isEmpty(mRoomId) && data.getRoomId() > 0L
                    && data.getRoomId() != parseRoomId(mRoomId)) return;
            if (data.getUserId() > 0L
                    && !HnUserControl.getInstance().isMe(String.valueOf(data.getUserId()))) return;
            String key = data.getEventId() > 0L
                    ? String.valueOf(data.getEventId()) : String.valueOf(content.hashCode());
            if (!handledMoonDropMessages.add(key)) return;
            moonDropData = data;
            new MoonDropDialog(mActivity, data).show();
        } catch (Exception ignored) {
            // A malformed custom message must not affect normal room messages.
        }
    }

    private long parseRoomId(String roomId) {
        try {
            return Long.parseLong(roomId);
        } catch (Exception ignored) {
            return Long.MIN_VALUE;
        }
    }

    private boolean isValidFragmentBoostRoomId(String roomId) {
        return parseRoomId(roomId) > 0L;
    }

    private void setRoomEnterInfo(HnRoomEnterInfoModel model) {
        if (model == null
                || model.getD() == null
                || model.getD().getMsg_push_dataX() == null) return;
        try {
            if (getArguments().getBoolean("join", true)) {
                if (mActivity != null && mActivity instanceof LiveRoomActivity) {
                    ((LiveRoomActivity) mActivity).matchImMessage(model.getD().getMsg_push_dataX());
                }

                if (!TextUtils.isEmpty(mRoomBean.getInviteUserId())) {
                    mHandler.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            if (getActivity() == null || getActivity().isFinishing()) return;
                            if (mHostMessage != null && mHostMessage.haveUser() && mRoomBean.getInviteUserId().equals(mHostMessage.getUser_id())) {
                                if (getIvHost() != null) {
                                    if (!HnUserControl.getInstance().isMe(mHostMessage.getUser_id())) {
                                        showInviteUserPop(getIvHost(), 0);
                                    }
                                }
                            } else {
                                HnRecomRoomViewEvent event = mSeatFragment.getRoomUserMicId(mRoomId + "_" + mRoomBean.getInviteUserId());
                                if (event != null) {
                                    showInviteUserPop(event.getView(), event.isLeft() ? -1 : 1);
                                }
                            }
                        }
                    }, 1500);
                }
            }
        } catch (Exception e) {
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mRoomBiz == null) return;
        mActivity.done();
        if (mRoomBiz.RoomHostInviteUserMic.equals(type)) {
            HnToastUtils.showCenterToast(msg);
        } else if (mRoomBiz.RoomGotoHostSeat.equals(type)) {
            HnToastUtils.showCenterToast(msg);
        } else if (mRoomBiz.RoomLeaveMicSeat.equals(type)) {
            HnToastUtils.showCenterToast(msg);
        } else if (mRoomBiz.RoomGotoSeat.equals(type)) {
            if (HnServiceErrorUtil.USER_IN_WAIT_MIC == code) {
                mRoomBean.setWait_flg("Y");
                if (mSeatFragment != null)
                    mSeatFragment.setWaitNumState(mRoomBean.getNew_room_seat_wait_count().getOrdinary() + "", 0, mRoomBean.getNew_wait_location());
                setWaitMicNum();
            }
            HnToastUtils.showCenterToast(msg);
        } else if (mRoomBiz.ActivityBanner.equals(type)) {
            if (mBannerActivity != null) mBannerActivity.setVisibility(View.GONE);
        } else if (mRoomBiz.RoomSendRoomMsg.equals(type)) {
            if (code == HnServiceErrorUtil.ROOM_MSG_FORBIDDEN) {

            } else {
                HnToastUtils.showToastShort(msg);
            }
        } else if (mRoomBiz.RoomMicLock.equals(type)) {
            HnToastUtils.showToastShort(msg);
        } else if (mRoomBiz.RoomChatRecord.equals(type)) {
            addPublicChatSysData(isFirstJoin);
            try {
                if (mRecyclerMsg != null && !mPublicChatAdapter.getData().isEmpty()) {
                    mRecyclerMsg.smoothScrollToPosition(mPublicChatAdapter.getDefItemCount() - 1);
                }
            } catch (Exception e) {
            }
        } else {
            HnToastUtils.showToastShort(msg);
        }
    }


    //###########################################################        接口请求返回   end ##################################################################


    //###########################################################        接口回调 ##################################################################

    /**
     * 等待位点击事件
     */
    private void waitMicSeatButtonClick() {
        /**
         * 排麦模式
         */

        if (TtRoomConstans.ROOM_CATE_ORDER.equals(mRoomBean.getRoom_category()) && TtRoomConstans.isRoomWaitBoss(mRoomBean.getNew_wait_location())) {
            return;
        }
        if (TtRoomConstans.BOSS_SEAT_NUMBER == getMineSeatPosition()) {
            return;
        }
        if (-1 == getMineSeatPosition()) {//不在麦上
            if (mRoomBean.getWait_flg()) {//在等待位上
                HnRoomMicRankUserDialog.newInstance(mRoomId, mRoomBean.getRoom_category()).setOnItemClickListener(bean -> {
                    if (bean != null && mRoomBean != null) {
                        mRoomBean.setWait_flg(bean.getMyWaitFlg());
                        mRoomBean.setNew_wait_location(mRoomBean.getWait_flg() ? TtRoomConstans.ROOM_WAIT_NORMAL : null);
                        mRoomBean.getNew_room_seat_wait_count().setOrdinary(Integer.parseInt(bean.getWaitCount()));
                        setWaitMicNum();
                    }
                }).show(mActivity.getSupportFragmentManager(), "micUserAdmin");
            } else {//不在等待位上
                if (TtRoomConstans.ROOM_CATE_TEAMBATTLES.equals(mRoomBean.getRoom_category())) {
                    HnRoomTeamApplyMicDialog.newInstance().setOnItemClickListener(new HnRoomTeamApplyMicDialog.OnItemClickListener() {
                        @Override
                        public void onClick(int pos) {
                            mRoomBiz.setGoToSeat(mRoomId, pos + "");
                        }
                    }).show(mActivity.getSupportFragmentManager(), "roomTeamApply");
                } else if (TtRoomConstans.ROOM_CATE_RADIO.equals(mRoomBean.getRoom_category())) {
                    radioGruadMic();
                } else if (TtRoomConstans.ROOM_CATE_ORDER.equals(mRoomBean.getRoom_category())) {
                    if (!HnUserControl.getInstance().haveSkill()) {
                        showRealNameDialog();
                    } else {
                        HnRoomOrderPlayUserApplyOrDownDialog.newInstance(mRoomId, true).setOnDismissListener(new HnOnDialogDismissListener() {
                            @Override
                            public void onDismiss(HnOnDialogDismissBean bean) {
                                mRoomBean.setNew_wait_location(TtRoomConstans.ROOM_WAIT_NORMAL);
                                mRoomBean.getNew_room_seat_wait_count().setOrdinary(Integer.parseInt(bean.getWaitCount()));
                                mRoomBean.setWait_flg("Y");
                                if (mSeatFragment != null)
                                    mSeatFragment.setWaitNumState(bean.getWaitCount() + "", 0, mRoomBean.getNew_wait_location());
                                setWaitMicNum();
                            }
                        }).show(mActivity.getSupportFragmentManager(), "");
                    }
                } else {
                    mRoomBiz.setGoToSeat(mRoomId, "-1");
                }
            }
        } else if (0 == getMineSeatPosition()) {//在主持位
            HnRoomMicRankAdminDialog.newInstance(mRoomId, mRoomBean.getRoom_category()).setOnItemClickListener(bean -> {
                if (bean != null && mRoomBean != null) {
                    mRoomBean.setWait_flg("N");
                    mRoomBean.setNew_wait_location(null);
                    mRoomBean.getNew_room_seat_wait_count().setOrdinary(Integer.parseInt(bean.getWaitCount()));
                    setWaitMicNum();
                }
            }).show(mActivity.getSupportFragmentManager(), "micRankAdmin");
        } else {//在其他位置
//            if (!showCanClickTouch()) return;
            if (TtRoomConstans.ROOM_CATE_ORDER.equals(mRoomBean.getRoom_category())) {
                HnRoomOrderPlayUserApplyOrDownDialog.newInstance(mRoomId, false).setOnDismissListener(new HnOnDialogDismissListener() {
                    @Override
                    public void onDismiss(HnOnDialogDismissBean bean) {
                        mRoomBean.setNew_wait_location("");
                        mRoomBean.getNew_room_seat_wait_count().setOrdinary(Integer.parseInt(bean.getWaitCount()));
                        mRoomBean.setWait_flg("N");
                        if (mSeatFragment != null) {
                            mSeatFragment.setWaitNumState(bean.getWaitCount() + "", 0, mRoomBean.getNew_wait_location());
                        }
                        setWaitMicNum();

                    }
                }).show(mActivity.getSupportFragmentManager(), "");
            } else {
                CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
                    @Override
                    public void leftClick() {

                    }

                    @Override
                    public void rightClick() {
                        mRoomBiz.setLeaveMicSeat(mRoomId, -1);
                    }
                })
                        .setContent(HnUiUtils.getString(R.string.if_you_sure_leave_seat))
                        .showDialog();
            }
        }
    }

    private void showRealNameDialog() {
        CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
            @Override
            public void leftClick() {

            }

            @Override
            public void rightClick() {
                if ("R" == HnUserControl.getInstance().getUserInfo().getUser_certification_flg()
                        || "C" == HnUserControl.getInstance().getUserInfo().getUser_certification_flg()) {
                    openActivity(HnRealNameStateActivity.class);
                } else {
                    openActivity(HnRealNameActivity.class);
                }
            }
        }).setContent("达人资质才能上麦试音哦").setRightText(HnUiUtils.getString(R.string.to_realname)).showDialog();
    }

    /**
     * 电台上麦
     */
    private void radioGruadMic() {
        if (TextUtils.isEmpty(mRoomId)) return;
        if (mHostMessage == null || !mHostMessage.haveUser()) {
            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.room_not_host));
            return;
        }
        HnRoomRadioGuardMicDialog.newInstance(mRoomId, mHostMessage.getUser_id(), "-1", false).setOnRadioGuardMicClickListener(new HnRoomRadioGuardMicDialog.OnRadioGuardMicClickListener() {
            @Override
            public void onClick(int lv, String flg) {
                if (mHostMessage == null || !mHostMessage.haveUser()) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.room_not_host));
                    return;
                }
                if ("Y".equals(flg)) {
                    if (lv == 1) {
                        lv = 3;
                    } else if (lv == 3) {
                        lv = 1;
                    }
                    mRoomBiz.setGoToSeat(mRoomId, lv + "");
                } else {
                    HnRoomRadioGuardBuyDialog.newInstance(mRoomId, lv, mHostMessage).setOnRadioGuardBuyClickListener(new HnRoomRadioGuardBuyDialog.OnRadioGuardBuyClickListener() {
                        @Override
                        public void onClick(int lv, String name) {
                            if (mActivity == null || getActivity() == null || mFrameMicSeat == null)
                                return;
                            if (mGuardSuccessDialog == null)
                                mGuardSuccessDialog = HnRoomGuardSuccessDialog.newInstance();
                            mGuardSuccessDialog.setGuardLv(lv);
                            mGuardSuccessDialog.show(mActivity.getSupportFragmentManager(), "guardSuccess");
                            mFrameMicSeat.postDelayed(new Runnable() {
                                @Override
                                public void run() {
                                    if (mActivity == null || getActivity() == null) return;
                                    if (mGuardSuccessDialog != null) mGuardSuccessDialog.dismiss();
                                }
                            }, 3000);
                        }
                    }).show(mActivity.getSupportFragmentManager(), "roomRadioGuradBuy");
                }

            }
        }).show(mActivity.getSupportFragmentManager(), "roomRadioGuradMic");
    }

    @Override
    public void clickToWaitMicSeat(boolean isInHost) {
        waitMicSeatButtonClick();

    }

    @Override
    public void onGotoMicSeat(String micPos) {

        if (mRoomBean != null && TtRoomConstans.ROOM_CATE_RADIO.equals(mRoomBean.getRoom_category())) {
            radioGruadMic();
        } else if (TtRoomConstans.ROOM_CATE_ORDER.equals(mRoomBean.getRoom_category())) {
            if (!HnUserControl.getInstance().haveSkill()) {
                showRealNameDialog();
            } else {
                HnRoomOrderPlayUserApplyOrDownDialog.newInstance(mRoomId, true).setOnDismissListener(new HnOnDialogDismissListener() {
                    @Override
                    public void onDismiss(HnOnDialogDismissBean bean) {
                        mRoomBean.setNew_wait_location(TtRoomConstans.ROOM_WAIT_NORMAL);
                        mRoomBean.getNew_room_seat_wait_count().setOrdinary(Integer.parseInt(bean.getWaitCount()));
                        mRoomBean.setWait_flg("Y");
                        if (mSeatFragment != null)
                            mSeatFragment.setWaitNumState(bean.getWaitCount() + "", 0, mRoomBean.getNew_wait_location());
                        setWaitMicNum();
                    }
                }).show(mActivity.getSupportFragmentManager(), "");
            }
        } else {
            mRoomBiz.setGoToSeat(mRoomId, micPos);
        }

    }

    @Override
    public void onChangeTvGoMicAndNumBackground(int res) {
//        if (mIvGoMic != null) mIvGoMic.setBackgroundResource(res);
    }

    @Override
    public void onSetMicTimerState(String micPos, String time, String flg) {
        mRoomBiz.setMicTimerState(mRoomId, micPos, time, flg);
    }

    @Override
    public void onSetMicHeartCoin(String micPos, boolean isReset) {
        if (isReset) {
            mRoomBiz.resetMicHeartCoin(mRoomId, micPos);
        }
    }

    @Override
    public void onSetRoomMicLock(String micPos, String flg) {
        mRoomBiz.setRoomMicLock(mRoomId, micPos, flg);
    }

    @Override
    public void onChangeMicSeatNumber(int nowMicPos, int newMicPos) {
        mRoomBiz.setChangeMicSeat(mRoomId, getMineSeatPosition(), newMicPos);
    }

    @Override
    public void onLeveaMicSeat(int micPos) {
        mRoomBiz.setLeaveMicSeat(mRoomId, micPos);
    }

    @Override
    public void onShowUserMessageDialig(String userId, boolean showSelectBlind) {
        showUserDialog(userId, showSelectBlind);
    }

    @Override
    public int getMineMicSeatPosition() {
        return getMineSeatPosition();
    }

    @Override
    public List<HnMicSeatVacancy> getMicSeatUserData() {
        if (mSeatFragment != null) {
            return mSeatFragment.getMicSeatUserData();
        } else {
            List<HnMicSeatVacancy> mMicData = new ArrayList<>();
            for (int i = 0; i < 8; i++) {
                mMicData.add(new HnMicSeatVacancy());
            }
            return mMicData;
        }
    }

    @Override
    public List<HnMicSeatLocationEntity> getMicSeatUserLocationData() {
        if (mSeatFragment != null) {
            return mSeatFragment.getMicSeatUserLocationData();
        }
        return null;
    }

    //###########################################################        IM消息监听   start ##################################################################
    @Override
    public void onJoinGroupCallback(int code, String msg) {

    }



    @Override
    public void onReceiveMsg(int type, String content, V2TIMMessage timMessage) {
        try {
            if (TextUtils.isEmpty(content)) return;
            String msgType = RoomGiftMessageParser.readMessageType(content);
            if (TextUtils.isEmpty(msgType)) return;
            if (HnConstants.RoomImMsg.FRAGMENT_COLLECT_BOOST.equals(msgType)) {
                if (mActivity != null) {
                    mActivity.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            handleFragmentCollectBoostMessage(content);
                        }
                    });
                }
                return;
            }
            if (HnConstants.RoomImMsg.FRAGMENT_COLLECT_DROP.equals(msgType)) {
                if (mActivity != null) {
                    mActivity.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            handleFragmentCollectDropMessage(content);
                        }
                    });
                }
                return;
            }
            if (HnConstants.RoomImMsg.Send_Gift.equals(msgType)
                    || HnConstants.RoomImMsg.Send_Treasure_User.equals(msgType)) {
                giftMessageParser.parse(content);
                return;
            }
            if (shouldDispatchGenericIm(msgType)) {
                imMessageDispatcher.dispatch(content, HnRoomImMsgEntity.class,
                        new RoomImMessageDispatcher.Callback<HnRoomImMsgEntity>() {
                            @Override
                            public void onMessage(String type, HnRoomImMsgEntity entity) {
                                if (mActivity == null || getActivity() == null || mActivity.isFinishing()) return;
                                matchImOrSocketMsg(type, entity, content);
                            }

                            @Override
                            public void onDropped(String type, String reason) {
                                HnWriteLogSDCard.writeLog("LiveRoomIm", type + " " + reason);
                            }
                        });
                return;
            }
            if (mGson == null) mGson = new Gson();
            if (mActivity != null) mActivity.runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    if (HnConstants.RoomImMsg.Red_Envelope_Coming.equals(msgType)) {
                        if (mActivity == null || getActivity() == null || mActivity.isFinishing())
                            return;
                        HnRoomImMsgEntity entity = mGson.fromJson(content, HnRoomImMsgEntity.class);
                        setAllRedpacketMsg(entity);
                    } else if (HnConstants.EventBus.Send_Pri_Msg.equals(msgType)) {
                        /**
                         * 私聊消息
                         */
                        if (mIvPrivateMsg != null) mIvPrivateMsg.setSelected(true);
                    } else if (HnConstants.EventBus.Nobility_Level_Up.equals(msgType)) {
                        /**
                         * 爵位全局升级
                         */
                        HnImKnighthoodAllBean entity = mGson.fromJson(content, HnImKnighthoodAllBean.class);

                        if (mKnighthoodUpgradManager == null) {
                            mKnighthoodUpgradManager = new TtKnighthoodUpgradManager(mFlKninghtood, mActivity);
                        }
                        mKnighthoodUpgradManager.addUpgradUser(entity.getData());
                    } else if (HnConstants.RoomImMsg.Send_Super_Gift.equals(msgType)) {
                        /**
                         * 全局礼物
                         */
                        HnRoomImMsgEntity entity = mGson.fromJson(content, HnRoomImMsgEntity.class);
                        sendSuperGift(entity);
                    }  else if ("send_room_chat_expression_draw_lots".equals(msgType) || "room_chat_expression_game_dice".equals(msgType) || "room_chat_expression_game_rock_paper_scissors".equals(msgType)) {
                        if (mActivity == null || getActivity() == null || mActivity.isFinishing())
                            return;
                        HnRoomImMsgEntity entity = mGson.fromJson(content, HnRoomImMsgEntity.class);
                        onLotsMessage(entity);
                    }  else if("send_game_reward".equals(msgType)){  //游戏统一的提示
                        if (mActivity == null || getActivity() == null || mActivity.isFinishing())
                            return;
                        HnRoomGameRewardBean bean = mGson.fromJson(content, HnRoomGameRewardBean.class);
                        if (bean == null || bean.getData() == null) return;
                        gameRewardNotify(bean.getData());
                    }else if("scroll_show_notify".equals(msgType)){  //新游戏统一的提示
                        if (mActivity == null || getActivity() == null || mActivity.isFinishing())
                            return;
                        HnRoomGameRewardBean bean = mGson.fromJson(content, HnRoomGameRewardBean.class);
                        if (bean == null || bean.getData() == null) return;
                        gameRewardScrollNotify(bean.getData());
                    }else {
                        /**
                         * 其他消息
                         */
                        HnRoomImMsgEntity entity = mGson.fromJson(content, HnRoomImMsgEntity.class);
                        matchImOrSocketMsg(msgType, entity, content);
                    }
                }
            });
        } catch (Exception e) {
            HnWriteLogSDCard.writeLog(LiveRoomFragment.class.getSimpleName(), e.toString());
        }
    }

    private boolean shouldDispatchGenericIm(String msgType) {
        return !HnConstants.RoomImMsg.Red_Envelope_Coming.equals(msgType)
                && !HnConstants.EventBus.Send_Pri_Msg.equals(msgType)
                && !HnConstants.EventBus.Nobility_Level_Up.equals(msgType)
                && !HnConstants.RoomImMsg.Send_Super_Gift.equals(msgType)
                && !"send_room_chat_expression_draw_lots".equals(msgType)
                && !"room_chat_expression_game_dice".equals(msgType)
                && !"room_chat_expression_game_rock_paper_scissors".equals(msgType)
                && !"send_game_reward".equals(msgType)
                && !"scroll_show_notify".equals(msgType);
    }

    private List<HnRoomImGiftMsgEntity> receiveMsgList = new ArrayList<>();
    public void onReceiveGiftMsg(HnRoomImGiftMsgEntity entity) {
        long started = RoomPerformanceTrace.begin("live.gift.receive");
        try {
            handleReceiveGiftMsg(entity);
        } finally {
            RoomPerformanceTrace.end("live.gift.receive", started);
        }
    }

    private void handleReceiveGiftMsg(HnRoomImGiftMsgEntity entity) {
        if(HnConstants.RoomImMsg.Send_Gift.equals(entity.getType())){
            for (HnRoomImGiftMsgEntity dataBean : receiveMsgList) {
                if(entity.getData().getGift_group_log_id()!=null){
                    if(entity.getData().getGift_group_log_id().equals(dataBean.getData().getGift_group_log_id())){
                        return;
                    }
                }
            }
            if(receiveMsgList.size()==10){
                receiveMsgList.remove(0);
            }
            receiveMsgList.add(entity);
        }
//        Log.e("---onReceiveGiftMsg1",new Gson().toJson(entity));
        giftMsgShow(entity.getData(), entity.getType());
    }



    @Override
    public void onGroupDelete(String roomId) {

    }


    private synchronized void giftMsgShow(HnRoomImGiftMsgEntity.DataBean entity, String type) {
        if (TextUtils.isEmpty(mRoomId) || !mRoomId.equals(entity.getRoom_id())) return;
        if ("Y".equals(entity.getOld_treasure_show())) return;
        if (entity.getRoom_hot_value() != null
                && !TextUtils.isEmpty(entity.getRoom_hot_value().getRoom_id())
                && mRoomId.equals(entity.getRoom_hot_value().getRoom_id())
        ) {
            changeHomeHotValue("Y", entity.getRoom_hot_value());
        }

        if (!TextUtils.isEmpty(entity.getWeek_rank_top_avatar())) {
            mRoomBean.setWeek_rank_top_avatar(entity.getWeek_rank_top_avatar());
        }
        if (!TextUtils.isEmpty(entity.getWeek_rank_top_avatar()) && getActivity() != null) {
            if (getActivity() instanceof LiveRoomActivity) {
                ((LiveRoomActivity) getActivity()).updateRankRv(entity.getWeek_rank_top_avatar());
            }
        }

        if (mRoomBean.getLike_cp() != null && entity.getNew_cp() != null) {
            if (!mRoomBean.getLike_cp().getCp_user_id().equals(entity.getNew_cp().getUser_id())) {
                mRoomBean.getLike_cp().setCp_user_id(entity.getNew_cp().getUser_id());
                mRoomBean.getLike_cp().setCp_user_avatar(entity.getNew_cp().getUser_avatar());
            }
        } else {
            TtEnterRoomMessageModel.DBean.LikeCpBean bean = new TtEnterRoomMessageModel.DBean.LikeCpBean();
            if (entity.getNew_cp() != null) {
                bean.setCp_user_id(entity.getNew_cp().getUser_id());
                bean.setCp_user_avatar(entity.getNew_cp().getUser_avatar());
            }
            mRoomBean.setLike_cp(bean);
        }
        //更新cp信息
        //顶部栏cp位
        if (getActivity() != null && getActivity() instanceof LiveRoomActivity) {
            ((LiveRoomActivity) getActivity()).updateCpInfo(mRoomBean.getLike_cp());
        }
        //麦位cp
        ((LiveNormalMicSeatFragment) mSeatFragment).updateMicCpInfo(mRoomBean.getLike_cp().getCp_user_id());


        if (entity.getUser_list() == null || entity.getUser_list().size() == 0)
            return;
        if (HnConstants.RoomImMsg.Send_Treasure_User.equals(type)) {
            if (entity.getGift_list() != null && !entity.getGift_list().isEmpty()) {
                for (HnRoomImGiftMsgEntity.DataBean.GiftBean giftBean : entity.getGift_list()) {
                    mGiftAnimationControl.loadGift(GiftModel.create(giftBean.getGift_id(), giftBean.getGift_name(), Integer.parseInt(giftBean.getGift_number()), giftBean.getGift_logo(), entity.getFuser().getUser_id(), entity.getFuser().getUser_nickname(), entity.getFuser().getUser_avatar(), entity.getUser_list().get(0).getUser_nickname(), entity.getUser_list().get(0).getUser_id(), entity, false, true));
                    entity.setGift_magical_source(giftBean.getGift_magical_source());
                    showGiftAnim(entity, entity.getUser_list(),
                            entity.getFuser(),
                            giftBean.getGift_id(),
                            giftBean.getGift_logo(),
                            giftBean.getGift_name(),
                            giftBean.getGift_source(),
                            giftBean.getGift_mp4_source(),
                            "",
                            giftBean.getSingle_duration());
                }
                addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_ROOM_SEND_TREASURE).setUserId(entity.getFuser().getUser_id()).setUserName(entity.getFuser().getUser_nickname()).setUserColorfulNickname(entity.getFuser().getUser_colorful_nickname()).setUserSex(entity.getFuser().getUser_gender()).setUserMicId(entity.getUser_list().get(0).getUser_id()).setUserMicName(entity.getUser_list().get(0).getUser_nickname()).setGiftList(entity.getGift_list()).setTreasureIcon(entity.getTreasure_icon()).setTreasureNum(entity.getTreasure_number()).setTreasureName(entity.getTreasure_name()).build(), null);
            }
        }else {
            if (entity.getUser_list().size() == 1) {
                mGiftAnimationControl.loadGift(GiftModel.create(entity.getGift_id(), entity.getGift_name(),
                        Integer.parseInt(entity.getGift_number()),
                        entity.getGift_logo(),
                        entity.getFuser().getUser_id(),
                        entity.getFuser().getUser_nickname(),
                        entity.getFuser().getUser_avatar(),
                        entity.getUser_list().get(0).getUser_nickname(),
                        entity.getUser_list().get(0).getUser_id(), entity, true, !TextUtils.isEmpty(entity.getTreasure_name()), entity.getUser_list().get(0).getIntimacy_relation()));
            } else {
                showGiftAnim(entity, entity.getUser_list(),
                        entity.getFuser(),
                        entity.getGift_id(),
                        entity.getGift_logo(),
                        entity.getGift_name(),
                        entity.getGift_source(),
                        entity.getGift_mp4_source(),
                        entity.getSpecial_gift_json_url(),
                        entity.getSingle_duration());
                List<HnRoomPublicChatBean> newMsg = new ArrayList<>();
                if (!TextUtils.isEmpty(entity.getTreasure_name())) {
                    for (HnRoomImGiftMsgEntity.DataBean.UserListBean user : entity.getUser_list()) {
                        mGiftAnimationControl.loadGift(GiftModel.create(entity.getGift_id(),
                                entity.getGift_name(),
                                Integer.parseInt(entity.getGift_number()),
                                entity.getGift_logo(),
                                entity.getFuser().getUser_id(),
                                entity.getFuser().getUser_nickname(),
                                entity.getFuser().getUser_avatar(),
                                user.getUser_nickname(),
                                user.getUser_id(), entity, false, true, user.getIntimacy_relation()));
                        newMsg.add(
                                new HnRoomPublicChatBean.Builder()
                                        .setItemType(HnRoomPublicChatBean.MSG_SEND_TREASURE_OPEN)
                                        .setUserId(entity.getFuser().getUser_id())
                                        .setUserName(entity.getFuser().getUser_nickname()).setUserColorfulNickname(entity.getFuser().getUser_colorful_nickname())
                                        .setUserSex(entity.getFuser().getUser_gender())
                                        .setUserMicId(user.getUser_id())
                                        .setUserMicName(user.getUser_nickname())
                                        .setGiftNumber(entity.getGift_number())
                                        .setGiftName(entity.getGift_name())
                                        .setGiftLogo(entity.getGift_logo())
                                        .setTreasureIcon(entity.getTreasure_icon())
                                        .setTreasureNum(entity.getTreasure_number())
                                        .setTreasureName(entity.getTreasure_name())
                                        .build()
                        );
                    }
                } else {
                    for (HnRoomImGiftMsgEntity.DataBean.UserListBean user : entity.getUser_list()) {
                        mGiftAnimationControl.loadGift(GiftModel.create(entity.getGift_id(),
                                entity.getGift_name(),
                                Integer.parseInt(entity.getGift_number()),
                                entity.getGift_logo(),
                                entity.getFuser().getUser_id(),
                                entity.getFuser().getUser_nickname(),
                                entity.getFuser().getUser_avatar(),
                                user.getUser_nickname(),
                                user.getUser_id(), entity, false, false));
                        addPublicChatData(
                                new HnRoomPublicChatBean.Builder()
                                        .setItemType(HnRoomPublicChatBean.MSG_SEND_GIFT)
                                        .setContent(user.getIntimacy_relation())
                                        .setUserId(entity.getFuser().getUser_id())
                                        .setUserName(entity.getFuser().getUser_nickname()).setUserColorfulNickname(entity.getFuser().getUser_colorful_nickname())
                                        .setUserSex(entity.getFuser().getUser_gender())
                                        .setUserMicId(user.getUser_id())
                                        .setUserMicName(user.getUser_nickname())
                                        .setGiftNumber(entity.getGift_number())
                                        .setGiftLogo(entity.getGift_logo())
                                        .setGiftName(entity.getGift_name())
                                        .build(), null
                        );
                    }
                }
                addPublicChatData(null, newMsg);
                newMsg.clear();
                newMsg = null;
            }
        }

        mRoomBean.setRoom_total_rich(entity.getRoom_total_rich());
        if (entity.getRoom_seat() != null && entity.getRoom_seat().size() > 0) {
            for (HnRoomImGiftMsgEntity.DataBean.RoomSeatBean roomSeatBean : entity.getRoom_seat()) {
                if (0 == Integer.parseInt(roomSeatBean.getRoom_seat_number())) {
                    if (mHostMessage == null)
                        mHostMessage = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
                    mHostMessage.setRoom_seat_heart_value(roomSeatBean.getRoom_seat_heart_value());
                    setHostHeart();
                    break;
                }
            }
//            if (mSeatFragment != null) mSeatFragment.roomMicSeatHeartCoinGift(entity, -1, "0");
        }
        updataMarqueeData();
    }

    /**
     * 游戏统一的大礼物消息
     *
     * @param entity
     */
    private synchronized void gameRewardNotify(HnRoomGameRewardBean.DataBean entity) {
        if (entity != null) {
            initNotifyManager();
            mNotifyManager.addRoomNotify(new HnRoomNotifyBean(HnRoomNotifyBean.Notify_GameReward, entity.getFloatUrl(), entity.getFloatText(), entity.getConversationText(),entity.getShowParam()));
            if (HnAppConfigUtil.isCanChowPublicSuper()) {
                List<HnRoomPublicChatBean> newMsg = new ArrayList<>();
                newMsg.add(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_ROOM_GAMEREWARD).setFloatUrl(entity.getFloatUrl()).setFloatText(entity.getFloatText()).setConversationText(entity.getConversationText()).build());
                addPublicChatData(null, newMsg);
                newMsg.clear();
            }
        }
    }
    /**
     * 游戏统一的大礼物消息
     *
     * @param entity
     */
    private synchronized void gameRewardScrollNotify(HnRoomGameRewardBean.DataBean entity) {
        if (entity != null) {
            initNotifyManager();
            mNotifyManager.addRoomNotify(new HnRoomNotifyBean(HnRoomNotifyBean.SCROLL_SHOW_NOTIFY, entity.getFloatUrl(), entity.getFloatText(), entity.getConversationText(),entity.getShowParam()));
            if (HnAppConfigUtil.isCanChowPublicSuper()) {
                List<HnRoomPublicChatBean> newMsg = new ArrayList<>();
                newMsg.add(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_ROOM_GAMEREWARD).setFloatUrl(entity.getFloatUrl()).setFloatText(entity.getFloatText()).setConversationText(entity.getConversationText()).build());
                addPublicChatData(null, newMsg);
                newMsg.clear();
            }
        }
    }




    public void matchServerImOrSocketMsg(HnRoomImMsgEntity entity) {
        if (mGson == null) mGson = new Gson();
        matchImOrSocketMsg(entity.getType(), entity, mGson.toJson(entity));
    }

    private HnNewUserRewardModel hnNewUserRewardModel;

    private void showFirstEnterRoomDialog(String gift_logo, String gift_name, String gift_num) {
        HnRoomFirstCardDialog
                .newInstance(gift_logo, gift_name, gift_num)
                .setListener(new HnRoomFirstCardDialog.OnUseListener() {
                    @Override
                    public void onUse() {
                        if (getActivity() == null) return;
                        ((LiveRoomActivity) getActivity()).showGiftDialog(mFreeGiftPacketPopShow, true);
                        mFreeGiftPacketPopShow = false;
                    }

                    @Override
                    public void dismiss() {
                        hnNewUserRewardModel = null;
                    }
                })
                .show(getChildFragmentManager(), "");
    }

    private synchronized void matchImOrSocketMsg(String msgType, HnRoomImMsgEntity entity, Object obj) {
        if (mActivity == null || getActivity() == null || mActivity.isFinishing()) return;
        if (HnConstants.RoomImMsg.FRAGMENT_COLLECT_BOOST.equals(msgType)) {
            handleFragmentCollectBoostMessage(obj == null ? null : obj.toString());
            return;
        } else if (HnConstants.RoomImMsg.FRAGMENT_COLLECT_DROP.equals(msgType)) {
            handleFragmentCollectDropMessage(obj == null ? null : obj.toString());
            return;
        } else if (HnConstants.RoomImMsg.ROOM_SYSTEM_NOTIFY.equals(msgType)) {
            /**
             * 房间系统通知推送
             */
            if (mGson == null) {
                mGson = new Gson();
            }
            HnRoomMsgModel model = mGson.fromJson(obj.toString(), HnRoomMsgModel.class);
            if (model == null || model.getData() == null
                    || model.getData().getContent() == null || model.getData().getContent().isEmpty()
                    || TextUtils.isEmpty(model.getData().getRoom_type())) {
                return;
            }
            switch (model.getData().getRoom_type()) {
                case "0"://全部房间
                    addPublicChatData(
                            new HnRoomPublicChatBean.Builder()
                                    .setItemType(HnRoomPublicChatBean.MSG_ROOM_SYSTEM_NOTICE)
                                    .setObj(model.getData().getContent())
                                    .build(),
                            null);
                    break;
                case "1"://玩柚房间

                    break;
                case "2"://认证主播房
                    if (mRoomBean != null && "Y".equals(mRoomBean.getIs_certification_live())) {
                        addPublicChatData(
                                new HnRoomPublicChatBean.Builder()
                                        .setItemType(HnRoomPublicChatBean.MSG_ROOM_SYSTEM_NOTICE)
                                        .setObj(model.getData().getContent())
                                        .build(),
                                null);
                    }
                    break;
                case "3"://个人直播房
                    addPublicChatData(
                            new HnRoomPublicChatBean.Builder()
                                    .setItemType(HnRoomPublicChatBean.MSG_ROOM_SYSTEM_NOTICE)
                                    .setObj(model.getData().getContent())
                                    .build(),
                            null);
                    break;
                case "4"://指定房间
                    if (!TextUtils.isEmpty(mRoomId) && mRoomId.equals(entity.getData().getRoom_id())) {
                        addPublicChatData(
                                new HnRoomPublicChatBean.Builder()
                                        .setItemType(HnRoomPublicChatBean.MSG_ROOM_SYSTEM_NOTICE)
                                        .setObj(model.getData().getContent())
                                        .build(),
                                null);
                    }
                    break;


            }

        } else if (HnConstants.RoomImMsg.ROOM_HANG_UP_NOTIFY.equals(msgType)) {
            /**
             * 挂播提醒
             */
            if (entity != null && entity.getData() != null) {
                if (mHostMessage != null && HnUserControl.getInstance().isMe(mHostMessage.getUser_id())) {
                    CommDialog
                            .newInstance(mActivity)
                            .setCanceledOnOutside(false)
                            .setTitleHint(entity.getData().getTitle())
                            .setContent(entity.getData().getContent())
                            .setRightText(entity.getData().getBtn_text())
                            .setClickListen(new CommDialog.OneSelDialog() {
                                @Override
                                public void sureClick() {
                                }
                            })
                            .show();
                }
            }
        } else if (HnConstants.RoomImMsg.LIVE_ROOM_HOT_CHANGE.equals(msgType)) {
            if (tvGoldRank != null) {
                if (entity != null && entity.getData() != null && !TextUtils.isEmpty(entity.getData().getRoom_rank())) {
                    tvGoldRank.setText(entity.getData().getRoom_rank());
                } else {
                    tvGoldRank.setText("未上榜");
                }
            }
        } else if (HnConstants.RoomImMsg.ALL_PLATFORM_BROADCAST.equals(msgType)) {
            /**
             * 全服广播推送
             */
            if (mGson == null) {
                mGson = new Gson();
            }
            try {
                JSONObject jsonObject = new JSONObject(obj.toString());
                HnBroadCastModel model = mGson.fromJson(
                        jsonObject.getJSONObject("data").toString(),
                        HnBroadCastModel.class
                );
                String time = jsonObject.getString("time");
                updateBroadCastData(model, time);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (HnConstants.RoomImMsg.FANS_GROUP_LEVEL_UP.equals(msgType)) {
            /**
             * 粉丝团升级通知
             */
            if (entity != null && entity.getData() != null) {
                HnFansGroupEntity d = new HnFansGroupEntity();
                d.setUser_id(entity.getData().getUser_id());
                d.setUser_avatar(entity.getData().getUser_avatar());
                d.setUser_nickname(entity.getData().getUser_nickname());
                d.setCurrent_level(entity.getData().getCurrent_level());
                d.setRoom_owner_user_id(mRoomBean.getRoom_owner_info().getUser_id());
                d.setMsg_type(msgType);
                d.setNameplate_level(entity.getData().getNameplate_level());
                if (mActivity != null) {
                    ((LiveRoomActivity) mActivity).playJoinSuccessAnim(d);
                }
            }
        } else if (HnConstants.RoomImMsg.FANS_GROUP_JOIN.equals(msgType)) {
            /**
             * 加入粉丝团通知
             */
            if (entity != null && entity.getData() != null) {
//                if (HnUserControl.getInstance().isMe(entity.getData().getUser_id()) || meIsHost()){
                HnFansGroupJoinModel.DBean d = new HnFansGroupJoinModel.DBean();
                d.setFans_number(entity.getData().getFans_num());
                HnFansGroupEntity fg = new HnFansGroupEntity(d, mRoomBean.getRoom_owner_info().getUser_id(), msgType);
                fg.setUser_avatar(entity.getData().getUser_avatar());
                if (fg.getJoinModel() == null) {
                    HnFansGroupJoinModel.DBean jo = new HnFansGroupJoinModel.DBean();
                    fg.setJoinModel(jo);
                }
                fg.getJoinModel().setUser_id(entity.getData().getUser_id());
                if (mActivity != null) {
                    ((LiveRoomActivity) mActivity).playJoinSuccessAnim(fg);
                }
//                }
                addPublicChatData(
                        new HnRoomPublicChatBean.Builder()
                                 .setItemType(HnRoomPublicChatBean.MSG_ROOM_JOIN_FANS_GROUP)
                                 .setContent(entity.getData().getUser_nickname())
                                 .setContentNickname(entity.getData().getUser_nickname())
                                 .setContentColorfulNickname(entity.getData().getUser_colorful_nickname())
                                .build()
                        , null);
            }
        } else if (HnConstants.RoomImMsg.USER_FIRST_ENTER_ROOM.equals(msgType)) {
            /**
             * 首次进房通知
             */
            if (entity != null && entity.getData() != null) {
                hnNewUserRewardModel = new HnNewUserRewardModel(entity.getData().getGift_logo(),
                        entity.getData().getGift_name(),
                        entity.getData().getGift_num());
            }
        } else if (HnConstants.RoomImMsg.Live_Room_Follow_Host.equals(msgType)) {
            /**
             * 关注主播推送
             */
            if (entity.getData().getFuser() == null || TextUtils.isEmpty(entity.getData().getFuser().getUser_agent_category())) {
                addPublicChatData(
                        new HnRoomPublicChatBean.Builder()
                                 .setItemType(HnRoomPublicChatBean.MSG_FOLLOW_HOST)
                                 .setContent(String.format(HnUiUtils.getString(R.string.user_live_room_follow_host), entity.getData().getUser_nickname(), "", false))
                                 .setContentNickname(entity.getData().getUser_nickname())
                                 .setContentColorfulNickname(entity.getData().getUser_colorful_nickname())
                                .setUser_agent_category(entity.getData().getUser_agent_category())
                                .build(), null
                );
            } else {
                addPublicChatData(
                        new HnRoomPublicChatBean.Builder()
                                 .setItemType(HnRoomPublicChatBean.MSG_FOLLOW_HOST)
                                 .setContent(String.format(HnUiUtils.getString(R.string.user_live_room_follow_host), entity.getData().getUser_nickname(), "", false))
                                 .setContentNickname(entity.getData().getUser_nickname())
                                 .setContentColorfulNickname(entity.getData().getUser_colorful_nickname())
                                .setUser_agent_category(entity.getData().getFuser().getUser_agent_category())
                                .build(), null
                );
            }

        } else if (HnConstants.RoomImMsg.Live_Room_Invite_On_Seat.equals(msgType)) {
            /**
             * 给房主发送邀请上麦通知
             */
            if (meIsHost() && isOnLive) {
                if (mGson == null) {
                    mGson = new Gson();
                }
                HnInviteOnSeatModel model = mGson.fromJson(obj.toString(), HnInviteOnSeatModel.class);
                if (model == null) return;
                if (model.getData() == null) return;
                addPublicChatData(
                        new HnRoomPublicChatBean.Builder()
                                .setItemType(HnRoomPublicChatBean.MSG_ONE_MINUTE_LATER_REMIND)
                                .setUserId(model.getData().getUser_id())
                                .setUserName(model.getData().getUser_nickname()).setUserColorfulNickname(model.getData().getUser_colorful_nickname())
                                .build(), null
                );
            }
        } else if (HnConstants.RoomImMsg.Room_Select_Room_Topic.equals(msgType)) {
            /**
             * 勾选房间话题
             */
            if (mGson == null) {
                mGson = new Gson();
            }
            HnRoomTopicEventBusBean model = mGson.fromJson(obj.toString(), HnRoomTopicEventBusBean.class);
            if (model == null || model.getData() == null
                    || model.getData().getFuser() == null || model.getData().getTopic() == null) {
                return;
            }
            ExtKt.visible(ivTopicCard, true);
            model.setType(msgType);
            EventBus.getDefault().post(model);
            if (mTopicData.size() <= 0) {
                addTopicView();
                resetViewParams();
            }
            if (mTopicData.size() > 0) {
                for (int i = 0; i < mTopicData.size(); i++) {
                    mTopicData.get(i).setWaitNum(model.getData().getWait_chat_count() + "");
                }
            }
            mTopicData.add(new HnRoomTopicRebindModel(
                    model.getData().getFuser().getUser_avatar(),
                    model.getData().getTopic().getRoom_topic_category_title(),
                    model.getData().getTopic().getRoom_topic_content(),
                    model.getData().getWait_chat_count() + ""
            ));
            setTopicCard(mCurrentTopicPosition);
        } else if (HnConstants.RoomImMsg.Room_Switch_Next_Room_Topic.equals(msgType)) {
            /**
             * 切换下一个房间话题
             */
            if (mGson == null) {
                mGson = new Gson();
            }
            HnRoomTopicEventBusBean model = mGson.fromJson(obj.toString(), HnRoomTopicEventBusBean.class);
            if (model == null || model.getData() == null) {
                return;
            }
            model.setType(msgType);
            mCurrentTopicPosition++;
            if (mCurrentTopicPosition < mTopicData.size()) {
                mTopicData.get(mCurrentTopicPosition).setWaitNum(model.getData().getWait_chat_count() + "");
                setTopicCard(mCurrentTopicPosition);
            }
        } else if (HnConstants.RoomImMsg.Room_Change_Room_Topic_Status.equals(msgType)) {
            /**
             * 开启/关闭房间话题通知
             */
            if (mGson == null) {
                mGson = new Gson();
            }
            HnRoomTopicEndEventBusBean model = mGson.fromJson(obj.toString(), HnRoomTopicEndEventBusBean.class);
            if (model == null || model.getData() == null
                    || TextUtils.isEmpty(model.getData().getRoom_topic_status())) {
                return;
            }
            model.setType(msgType);
            if ("N".equals(model.getData().getRoom_topic_status())) {
                resetTopicCard();
                if (!meIsHost()) {
                    ExtKt.visible(ivTopicCard, false);
                }
                mTopicData.clear();
                if (hnLiveRoomTopicListDialog != null) {
                    hnLiveRoomTopicListDialog.dismissAllowingStateLoss();
                }
                changeToTopicView();
            } else {
                ExtKt.visible(llTopicCardRoot, true);
            }
        } else if (HnConstants.RoomImMsg.Live_Room_Reject_Upper_Seat.equals(msgType)) {
            /**
             * 房主收到拒绝上麦通知
             */

            if (meIsHost()) {
                if (mGson == null) {
                    mGson = new Gson();
                }
                HnLiveRoomUserRejectModel model = mGson.fromJson(obj.toString(), HnLiveRoomUserRejectModel.class);
                if (model == null || model.getData() == null
                        || TextUtils.isEmpty(model.getData().getUser_nickname())
                        || TextUtils.isEmpty(model.getData().getText())) {
                    return;
                }
                HnToastUtils.showCenterToast(HnColorfulNicknameUtil.buildNicknameInText(
                        model.getData().getUser_nickname() + model.getData().getText(),
                        model.getData().getUser_nickname(), model.getData().getUser_colorful_nickname()));
            }
        } else if (HnConstants.RoomImMsg.LIVE_ROOM_PK_LIVE_STATUS.equals(msgType)) {
            /**
             * 直播房PK开播状态通知
             */
            if (TextUtils.isEmpty(entity.getData().getLive_status()) || mPkFragment == null) return;
            mPkFragment.showUnLiveView(false, "N".equals(entity.getData().getLive_status()));
        }

        if (TextUtils.isEmpty(entity.getData().getRoom_id())) {
            if (HnConstants.RoomImMsg.Room_System_Notice.equals(msgType)) {
                /**
                 * 系统通知
                 */
                if (entity.getData() != null) {
                    addPublicChatData(
                            new HnRoomPublicChatBean.Builder()
                                    .setItemType(HnRoomPublicChatBean.MSG_NOTICE)
                                    .setContent("系统通知：" + entity.getData().getContent())
                                    .build(), null
                    );
                }
            }
        }
        if (TextUtils.isEmpty(mRoomId) || !mRoomId.equals(entity.getData().getRoom_id())) return;
        if (HnConstants.RoomImMsg.ROOM_CLEAR_PUBLIC.equals(msgType)) {
            clearPublicData();
            if (getActivity() instanceof LiveRoomActivity) {
                ((LiveRoomActivity) getActivity()).clearPublicData();
            }

        } else if (HnConstants.RoomImMsg.ROOM_FORBIDDEN.equals(msgType)) {
            HnToastUtils.showCenterToast("该房间已被封禁");
            if (meIsHost() && isOnLive) {
                mLiveBiz.endLive(new BaseRequestStateListener() {
                    @Override
                    public void requesting() {
                    }

                    @Override
                    public void requestSuccess(String type, String response, Object obj) {
                    }

                    @Override
                    public void requestFail(String type, int code, String msg) {
                    }
                });
            }
            if (getActivity() != null) {
                ((LiveRoomActivity) getActivity()).setCompleteLeaveRoom(true);
            }
            setUserLeaveChannel();
            mActivity.finish();
        } else if (HnConstants.RoomImMsg.ROOM_VIOLATION_PROMPT.equals(msgType)) {
            if (getMineMicSeatPosition() >= 0) {
                HnRoomSuperHintInputDialog.newInstance(false, entity.getData().getContent(), mRoomId, mRoomBean.getRoom_number()).show(getChildFragmentManager());
            }
        } else if (HnConstants.RoomImMsg.Room_System_Notice.equals(msgType)) {
            /**
             * 系统通知
             */
            if (entity.getData() != null) {
                addPublicChatData(
                        new HnRoomPublicChatBean.Builder()
                                .setItemType(HnRoomPublicChatBean.MSG_NOTICE)
                                .setContent("系统通知：" + entity.getData().getContent())
                                .build(),
                        null);
            }
        } else if (HnConstants.RoomImMsg.Add_Room_Seat.equals(msgType)) {
            /**
             * 上麦
             */
            if (mSeatFragment != null) {
                mSeatFragment.roomMicSeatUpOrDown(entity, Integer.parseInt(entity.getData().getSeat_number()) - 1, true);
            }
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Room_Seat_SendALL_Update, getMicSeatUser()));
            mRoomBean.getNew_room_seat_wait_count().setOrdinary(mRoomBean.getNew_room_seat_wait_count().getOrdinary() - 1);
            if (HnUserControl.getInstance().isMe(entity.getData().getFuser().getUser_id())) {
                ((LiveRoomActivity) getActivity()).setIsMeOnSeat(true);
                if ("Y".equals(entity.getData().getRoom_seat_voice_flg())) {
                    MINE_MIC_SERVER_OPEN = true;
                    setUpMicSeat(Integer.parseInt(entity.getData().getSeat_number()), MINE_MIC_OPEN, false);
                } else {
                    MINE_MIC_SERVER_OPEN = false;
                    setUpMicSeat(Integer.parseInt(entity.getData().getSeat_number()), false, false);
                }
                mRoomBean.setWait_flg("N");
                mRoomBean.setNew_wait_location(null);
                if (mSeatFragment != null) {
                    mSeatFragment.setWaitNumState(mRoomBean.getNew_room_seat_wait_count().getOrdinary() + "", 1, mRoomBean.getNew_wait_location());
                }

                if (isOnLive) {
                    showOnSeatBottomView(true);
                    mIvSoundEffect.setImageDrawable(ContextCompat.getDrawable(mActivity, MINE_MIC_OPEN ? R.drawable.icon_room_mic : R.drawable.icon_room_close_mic));
                } else {
                    showOnSeatBottomView(false);
                }
            }

            if (mRoomBean == null) return;
            if (mRoomBean.getRoom_owner_info() == null) return;
            if (TextUtils.isEmpty(mRoomBean.getRoom_owner_info().getUser_id())) return;
            if (entity == null) return;
            if (entity.getData() == null) return;
            if (entity.getData().getFuser() == null) return;
            if (TextUtils.isEmpty(entity.getData().getFuser().getUser_id())) return;

            if (!entity.getData().getFuser().getUser_id().equals(mRoomBean.getRoom_owner_info().getUser_id())) {
                //主持上麦不显示消息
                addPublicChatData(
                        new HnRoomPublicChatBean.Builder()
                                .setItemType(HnRoomPublicChatBean.MSG_ROOM_DOWN_OR_UP_SEAT)
                                .setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname())
                                .setContent(entity.getData().getSeat_number())
                                .setUpSeat(true)
                                .build(), null
                );
            }
            //不是房主，上麦的不是主持，显示麦位
            if (mFrameMicSeat.getVisibility() == View.GONE && !entity.getData().getFuser().getUser_id().equals(mRoomBean.getRoom_owner_info().getUser_id())) {
                mFrameMicSeat.setVisibility(View.VISIBLE);
            }
            changeMicFragmentVisible();
            //亲密关系上麦
            if (entity.getData() == null || entity.getData().getIntimacy_relation() == null) {
                return;
            }
            startRelationAnim(entity.getData().getIntimacy_relation());
        } else if (HnConstants.RoomImMsg.Leave_Room_Seat.equals(msgType)) {
            /**
             * 下麦,其他位下麦
             */
            if (mSeatFragment != null) {
                mSeatFragment.roomMicSeatUpOrDown(null, Integer.parseInt(entity.getData().getSeat_number()) - 1, false);
            }
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Room_Seat_SendALL_Update, getMicSeatUser()));

            if (mRoomBean == null) return;
            if (mRoomBean.getRoom_owner_info() == null) return;
            if (TextUtils.isEmpty(mRoomBean.getRoom_owner_info().getUser_id())) return;
            if (entity == null) return;
            if (entity.getData() == null) return;
            if (entity.getData().getFuser() == null) return;
            if (TextUtils.isEmpty(entity.getData().getFuser().getUser_id())) return;

            if (!entity.getData().getFuser().getUser_id().equals(mRoomBean.getRoom_owner_info().getUser_id())) {
                //主持下麦不显示消息
                addPublicChatData(
                        new HnRoomPublicChatBean.Builder()
                                .setItemType(HnRoomPublicChatBean.MSG_ROOM_DOWN_OR_UP_SEAT)
                                .setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname())
                                .setContent(entity.getData().getSeat_number())
                                .setUpSeat(false)
                                .build(), null
                );
            }

            if (HnUserControl.getInstance().isMe(entity.getData().getFuser().getUser_id())) {
                ((LiveRoomActivity) getActivity()).setIsMeOnSeat(false);
                setDownMicSeat(true);

                if (!meIsHost()) {
                    showOnSeatBottomView(false);
                } else {
                    showOnSeatBottomView(true);
                    mIvSoundEffect.setImageDrawable(ContextCompat.getDrawable(mActivity, MINE_MIC_OPEN ? R.drawable.icon_room_mic : R.drawable.icon_room_close_mic));
                }

            }
            //不是房主，下麦的不是主持，麦位上无人，隐藏麦位
            if (!isMicHaveUser() && mFrameMicSeat.getVisibility() == View.VISIBLE && !meIsHost()) {
                mFrameMicSeat.setVisibility(View.GONE);
            }
        } else if (HnConstants.RoomImMsg.Change_Room_Seat.equals(msgType)) {
            /**
             * 改变麦序
             */
            if (!HnUserControl.getInstance().isMe(entity.getData().getFuser().getUser_id())) {
                int newSeat = Integer.parseInt(entity.getData().getNew_seat_number());
                int oldSeat = Integer.parseInt(entity.getData().getOld_seat_number());

                if (mSeatFragment != null) mSeatFragment.userChangeMicSeat(newSeat, oldSeat);
            } else {
                setMineSeatPostion(Integer.parseInt(entity.getData().getNew_seat_number()));
            }
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Room_Seat_SendALL_Update, getMicSeatUser()));
            addPublicChatData(
                    new HnRoomPublicChatBean.Builder()
                            .setItemType(HnRoomPublicChatBean.MSG_SYSTEM)
                            .setContent(String.format(HnUiUtils.getString(R.string.user_go_to_number_seat),
                                    entity.getData().getFuser().getUser_nickname(),
                                    entity.getData().getNew_seat_number()))
                            .setUserSex(entity.getData().getFuser().getUser_gender())
                            .setUserId(entity.getData().getFuser().getUser_id())
                            .setUserShowNew(false)
                            .build(), null
            );
        } else if (HnConstants.RoomImMsg.Update_Notice.equals(msgType)) {
            /**
             * 修改公告
             */
            mRoomBean.setRoom_notice_word(entity.getData().getRoom_notice_word());
            mRoomBean.setRoom_notice_title(entity.getData().getRoom_notice_title());

        } else if (HnConstants.RoomImMsg.Cancel_Prohibit_Talk.equals(msgType)) {
            /**
             * 取消禁言
             */
            if (HnUserControl.getInstance().isMe(entity.getData().getUser_id())) {
                if (getActivity() != null) {

                    ((LiveRoomActivity) getActivity()).setmIsShutUp(false);
                }
                addPublicChatData(
                        new HnRoomPublicChatBean.Builder()
                                .setItemType(HnRoomPublicChatBean.MSG_SYSTEM)
                                .setContent(HnUiUtils.getString(R.string.you_have_can_send_chat))
                                .setUserSex(HnUserControl.getInstance().getUserGender())
                                .setUserId(entity.getData().getUser_id())
                                .setUserShowNew(false)
                                .build(), null
                );
            }

        } else if (HnConstants.RoomImMsg.Prohibit_Talk.equals(msgType)) {
            /**
             * 被禁言
             */
            if (HnUserControl.getInstance().isMe(entity.getData().getUser_id())) {
                if (getActivity() != null) {
                    ((LiveRoomActivity) getActivity()).setmIsShutUp(true);
                }
                addPublicChatData(
                        new HnRoomPublicChatBean.Builder()
                                .setItemType(HnRoomPublicChatBean.MSG_SYSTEM)
                                .setContent(HnUiUtils.getString(R.string.you_have_notcan_send_chat))
                                .setUserSex(HnUserControl.getInstance().getUserGender())
                                .setUserId(entity.getData().getUser_id())
                                .setUserShowNew(false)
                                .build(), null
                );
            }

        } else if (HnConstants.RoomImMsg.Kick_Room.equals(msgType)) {
            /**
             * 踢出房间
             */
            if (HnUserControl.getInstance().isMe(entity.getData().getUser_id())) {
                /*if ("Y".equals(entity.getData().getAction_black_flg())) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.you_hava_black_room_of_admin));
                } else {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.you_hava_kick_out_room_of_admin));
                }*/
                HnToastUtils.showToastShort(entity.getMsg());
                if (getActivity() != null) {
                    ((LiveRoomActivity) getActivity()).setCompleteLeaveRoom(true);
                }

                mIvSoundEffect.setImageDrawable(ContextCompat.getDrawable(mActivity, MINE_MIC_OPEN ? R.drawable.icon_room_mic : R.drawable.icon_room_close_mic));

                setUserLeaveChannel();
                mActivity.finish();
            } else {

                /**
                 * 如果离开的用户在麦上
                 */
//                if ("Y".equals(entity.getData().getSeat_wait_flg())) {
//
//                    setWaitMicNum();
//                }
                if (TtRoomConstans.ROOM_WAIT_NORMAL.equals(entity.getData().getSeat_wait_category())) {
                    mRoomBean.getNew_room_seat_wait_count().setOrdinary(mRoomBean.getNew_room_seat_wait_count().getOrdinary() - 1);
                    if (mSeatFragment != null) {
                        mSeatFragment.roomMicSeatUpOrDown(null, Integer.parseInt(entity.getData().getSeat_number()) - 1, false);
                    }
                }

                if (getActivity() != null) {
                    ((LiveRoomActivity) getActivity()).changeRoomOnlineNum(entity.getData().getRoom_online_count());
                }
                mRoomBean.setRoom_online_count(entity.getData().getRoom_online_count());
            }
        } else if (HnConstants.RoomImMsg.Join_Room.equals(msgType)) {
            /**
             * 进入房间
             */
            if (HnUserControl.getInstance().isMe(entity.getData().getUser_id())) {

            } else {
                if (getActivity() != null)
                    ((LiveRoomActivity) getActivity()).changeRoomOnlineNum(entity.getData().getRoom_online_count());
            }
            mRoomBean.setRoom_online_count(entity.getData().getRoom_online_count());

            if (entity.getData().getIntimacy_relation_enter_notify() != null
                    && !TextUtils.isEmpty(entity.getData().getIntimacy_relation_enter_notify().getNotify())) {
                addPublicChatData(
                        new HnRoomPublicChatBean.Builder()
                                .setItemType(HnRoomPublicChatBean.MSG_ROOM_RELATION_ENTER_ROOM)
                                .setObj(entity.getData().getIntimacy_relation_enter_notify())
                                .build(),
                        null);
            } else {

                if (!TextUtils.isEmpty(entity.getData().getIs_all_notice()) && "Y".equals(entity.getData().getIs_all_notice())) {
                    if (entity.getData().getFuser() == null
                            || TextUtils.isEmpty(entity.getData().getFuser().getUser_agent_category())) {
                        addPublicChatData(
                                new HnRoomPublicChatBean.Builder()
                                        .setItemType(HnRoomPublicChatBean.MSG_ENTER_ROOM_TREAD)
                                        .setContent(entity.getData().getIs_all_notice())
                                        .setUserId(entity.getData().getFuser().getUser_id())
                                        .setUserName(entity.getData().getFuser().getUser_nicknameLength())
                                        .setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname())
                                        .setUserSex(entity.getData().getFuser().getUser_gender())
                                        .setUserRichLv(entity.getData().getFuser().getUser_rich_level())
                                        .setUserShowNew(entity.getData().getFuser().getUserShowNew())
                                        .setUserMicName(entity.getData().getInvite_user_nickname())
                                        .setUserMicSex(entity.getData().getInvite_user_gender())
                                        .setUser_agent_category(entity.getData().getUser_agent_category())
                                        .build(), null
                        );
                    } else {
                        addPublicChatData(
                                new HnRoomPublicChatBean.Builder()
                                        .setItemType(HnRoomPublicChatBean.MSG_ENTER_ROOM_TREAD)
                                        .setContent(entity.getData().getIs_all_notice())
                                        .setUserId(entity.getData().getFuser().getUser_id())
                                        .setUserName(entity.getData().getFuser().getUser_nicknameLength())
                                        .setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname())
                                        .setUserSex(entity.getData().getFuser().getUser_gender())
                                        .setUserRichLv(entity.getData().getFuser().getUser_rich_level())
                                        .setUserShowNew(entity.getData().getFuser().getUserShowNew())
                                        .setUserMicName(entity.getData().getInvite_user_nickname())
                                        .setUserMicSex(entity.getData().getInvite_user_gender())
                                        .setUser_agent_category(entity.getData().getFuser().getUser_agent_category())
                                        .build(), null
                        );
                    }
                } else {

                    if (TextUtils.isEmpty(entity.getData().getInvite_user_id()) || "0".equals(entity.getData().getInvite_user_id())) {
                        if (entity.getData().getFuser() == null || TextUtils.isEmpty(entity.getData().getFuser().getUser_agent_category())) {
                            addPublicChatData(
                                    new HnRoomPublicChatBean.Builder()
                                             .setItemType(HnRoomPublicChatBean.MSG_ENTER_ROOM)
                                             .setContent(entity.getData().getFuser().getUser_nicknameLength())
                                             .setContentNickname(entity.getData().getFuser().getUser_nicknameLength())
                                             .setContentColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname())
                                            .setUserSex(entity.getData().getFuser().getUser_gender())
                                            .setUserId(entity.getData().getFuser().getUser_id())
                                            .setUserRichLv(entity.getData().getFuser().getUser_rich_level())
                                            .setUserCharmLv(entity.getData().getFuser().getUser_charm_level())
                                            .setUserShowNew(entity.getData().getFuser().getUserShowNew())
                                            .setUserNobilitySource(entity.getData().getFuser().getUser_nobility_source())
                                            .setEnter_room_day_number(entity.getData().getEnter_room_day_number())
                                            .setUser_agent_category(entity.getData().getUser_agent_category())
                                            .build(), null

                            );

                        } else {
                            addPublicChatData(
                                    new HnRoomPublicChatBean.Builder()
                                             .setItemType(HnRoomPublicChatBean.MSG_ENTER_ROOM)
                                             .setContent(entity.getData().getFuser().getUser_nicknameLength())
                                             .setContentNickname(entity.getData().getFuser().getUser_nicknameLength())
                                             .setContentColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname())
                                            .setUserSex(entity.getData().getFuser().getUser_gender())
                                            .setUserId(entity.getData().getFuser().getUser_id())
                                            .setUserRichLv(entity.getData().getFuser().getUser_rich_level())
                                            .setUserCharmLv(entity.getData().getFuser().getUser_charm_level())
                                            .setUserShowNew(entity.getData().getFuser().getUserShowNew())
                                            .setUserNobilitySource(entity.getData().getFuser().getUser_nobility_source())
                                            .setEnter_room_day_number(entity.getData().getEnter_room_day_number())
                                            .setUser_agent_category(entity.getData().getFuser().getUser_agent_category())
                                            .build(), null
                            );
                        }

                    } else {
                        if (entity.getData().getFuser() == null
                                || TextUtils.isEmpty(entity.getData().getFuser().getUser_agent_category())) {
                            addPublicChatData(
                                    new HnRoomPublicChatBean.Builder()
                                            .setItemType(HnRoomPublicChatBean.MSG_ENTER_ROOM_TREAD)
                                            .setUserId(entity.getData().getFuser().getUser_id())
                                            .setUserName(entity.getData().getFuser().getUser_nicknameLength())
                                            .setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname())
                                            .setUserSex(entity.getData().getFuser().getUser_gender())
                                            .setUserRichLv(entity.getData().getFuser().getUser_rich_level())
                                            .setUserShowNew(entity.getData().getFuser().getUserShowNew())
                                            .setUserMicName(entity.getData().getInvite_user_nickname())
                                            .setUserMicSex(entity.getData().getInvite_user_gender())
                                            .setUser_agent_category(entity.getData().getUser_agent_category())
                                            .build(), null
                            );
                        } else {
                            addPublicChatData(
                                    new HnRoomPublicChatBean.Builder()
                                            .setItemType(HnRoomPublicChatBean.MSG_ENTER_ROOM_TREAD)
                                            .setUserId(entity.getData().getFuser().getUser_id())
                                            .setUserName(entity.getData().getFuser().getUser_nicknameLength())
                                            .setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname())
                                            .setUserSex(entity.getData().getFuser().getUser_gender())
                                            .setUserRichLv(entity.getData().getFuser().getUser_rich_level())
                                            .setUserShowNew(entity.getData().getFuser().getUserShowNew())
                                            .setUserMicName(entity.getData().getInvite_user_nickname())
                                            .setUserMicSex(entity.getData().getInvite_user_gender())
                                            .setUser_agent_category(entity.getData().getFuser().getUser_agent_category())
                                            .build(), null
                            );
                        }
                    }

                }

            }

            if (TtEnterRoomManager.shouldShowEnterAnim(
                    mRoomBean.getUser_enter_room_scroll_rich_level(),
                    entity.getData().getFuser(),
                    entity.getData().getUser_radio_guard_top_flg())) {
                if (mEnterRoomManager == null) {
                    mEnterRoomManager = new TtEnterRoomManager(mFlEnterRoom, mActivity);
                }
                entity.getData().getFuser().setGuardType(entity.getData().getUser_radio_guard_top_flg());
                mEnterRoomManager.addEnterUser(entity.getData().getFuser());
            }
//            if (mRoomAnimOpen)
                if (getActivity() != null && entity.getData().getFuser() != null && !TextUtils.isEmpty(entity.getData().getFuser().getUser_mount_source())) {
                    ((LiveRoomActivity) getActivity()).addRoomEnterMount(new HnBigGiftBean(
                            entity.getData().getFuser().getUser_id(),
                            entity.getData().getFuser().getUser_mount_source(),
                            entity.getData().getFuser().getUser_mount(),
                            entity.getData().getFuser().getUser_mount_name(),
                            entity.getData().getFuser().getUser_nicknameLength()));
                }

            if (entity.getData().getWelcome_user() != null && !TextUtils.isEmpty(entity.getData().getWelcome_user().getUser_id())
                    && !HnUserControl.getInstance().isMe(mRoomBean.getRoom_owner_info().getUser_id())) {
                if (entity.getData().getFuser() == null || TextUtils.isEmpty(entity.getData().getFuser().getUser_agent_category())) {
                    addPublicChatData(
                            new HnRoomPublicChatBean.Builder()
                                     .setItemType(HnRoomPublicChatBean.MSG_AUTO_WELCOME)
                                     .setContent(entity.getData().getFuser().getUser_nickname())
                                     .setContentNickname(entity.getData().getFuser().getUser_nickname())
                                     .setContentColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname())
                                    .setUserId(entity.getData().getWelcome_user().getUser_id())
                                    .setUserName(entity.getData().getWelcome_user().getUser_nickname()).setUserColorfulNickname(entity.getData().getWelcome_user().getUser_colorful_nickname())
                                    .setUserAvater(entity.getData().getWelcome_user().getUser_avatar())
                                    .setUserTitleSource(entity.getData().getWelcome_user().getUser_title_source())
                                    .setUserSex(entity.getData().getWelcome_user().getUser_gender())
                                    .setUserRichLv(entity.getData().getWelcome_user().getUser_rich_level())
                                    .setUserType(entity.getData().getWelcome_user().getUser_role_flg())
                                    .setUserShowNew(entity.getData().getWelcome_user().getUserShowNew())
                                    .setGuardType(entity.getData().getWelcome_user().getUser_radio_guard_top_flg())
                                    .setUserNumber(entity.getData().getWelcome_user().getUser_number())
                                    .setUserCharmLv(entity.getData().getWelcome_user().getUser_charm_level())
                                    .setUserNobilitySource(entity.getData().getWelcome_user().getUser_nobility_source())
                                    .setHouse(TtRoomConstans.userIsOwner(entity.getData().getWelcome_user().getUser_role_flg()))
                                    .setRoomName(mRoomBean.getRoom_name())
                                    .setUser_agent_category(entity.getData().getUser_agent_category())
                                    .setUser_bubble_source(entity.getData().getWelcome_user().getUser_bubble_source())
                                    .build(), null
                    );
                } else {
                    addPublicChatData(
                            new HnRoomPublicChatBean.Builder()
                                     .setItemType(HnRoomPublicChatBean.MSG_AUTO_WELCOME)
                                     .setContent(entity.getData().getFuser().getUser_nickname())
                                     .setContentNickname(entity.getData().getFuser().getUser_nickname())
                                     .setContentColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname())
                                    .setUserId(entity.getData().getWelcome_user().getUser_id())
                                    .setUserName(entity.getData().getWelcome_user().getUser_nickname()).setUserColorfulNickname(entity.getData().getWelcome_user().getUser_colorful_nickname())
                                    .setUserAvater(entity.getData().getWelcome_user().getUser_avatar())
                                    .setUserTitleSource(entity.getData().getWelcome_user().getUser_title_source())
                                    .setUserSex(entity.getData().getWelcome_user().getUser_gender())
                                    .setUserRichLv(entity.getData().getWelcome_user().getUser_rich_level())
                                    .setUserType(entity.getData().getWelcome_user().getUser_role_flg())
                                    .setUserShowNew(entity.getData().getWelcome_user().getUserShowNew())
                                    .setGuardType(entity.getData().getWelcome_user().getUser_radio_guard_top_flg())
                                    .setUserNumber(entity.getData().getWelcome_user().getUser_number())
                                    .setUserCharmLv(entity.getData().getWelcome_user().getUser_charm_level())
                                    .setUserNobilitySource(entity.getData().getWelcome_user().getUser_nobility_source())
                                    .setHouse(TtRoomConstans.userIsOwner(entity.getData().getWelcome_user().getUser_role_flg()))
                                    .setRoomName(mRoomBean.getRoom_name())
                                    .setUser_agent_category(entity.getData().getFuser().getUser_agent_category())
                                    .setUser_bubble_source(entity.getData().getWelcome_user().getUser_bubble_source())
                                    .build(), null
                    );
                }

            }

        } else if (HnConstants.RoomImMsg.Leave_Room.equals(msgType)) {

            /**
             * 如果离开的用户在麦上
             * 主播掉线，用户的推送
             */
            if ("Y".equals(entity.getData().getSeat_flg())) {
                if ((TtRoomConstans.BOSS_SEAT_NUMBER + "").equals(entity.getData().getSeat_number())) {
                    addPublicChatData(
                            new HnRoomPublicChatBean.Builder()
                                     .setItemType(HnRoomPublicChatBean.MSG_SYSTEM)
                                     .setContent(String.format(HnUiUtils.getString(R.string.user_leave_boss_seat), entity.getData().getFuser().getUser_nickname()))
                                     .setContentNickname(entity.getData().getFuser().getUser_nickname())
                                     .setContentColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname())
                                    .setUserSex(entity.getData().getFuser().getUser_gender())
                                    .setUserId(entity.getData().getFuser().getUser_id())
                                    .setUserShowNew(false)
                                    .build(), null
                    );
                } else {

                    if (mSeatFragment != null) {
                        mSeatFragment.roomMicSeatUpOrDown(null, Integer.parseInt(entity.getData().getSeat_number()) - 1, false);
                    }

                    if (mRoomBean != null) {
                        if (mRoomBean.getRoom_owner_info() != null) {
                            if (!TextUtils.isEmpty(mRoomBean.getRoom_owner_info().getUser_id())) {
                                if (entity != null) {
                                    if (entity.getData() != null) {
                                        if (entity.getData().getFuser() != null) {
                                            if (!TextUtils.isEmpty(entity.getData().getFuser().getUser_id())) {
                                                if (!entity.getData().getFuser().getUser_id().equals(mRoomBean.getRoom_owner_info().getUser_id())) {
                                                    //主持下麦不显示消息
                                                    addPublicChatData(
                                                            new HnRoomPublicChatBean.Builder()
                                                                    .setItemType(HnRoomPublicChatBean.MSG_SYSTEM)
                                                                     .setContent(String.format(HnUiUtils.getString(R.string.user_leave_number_seat), entity.getData().getFuser().getUser_nickname(),
                                                                             entity.getData().getSeat_number()))
                                                                     .setContentNickname(entity.getData().getFuser().getUser_nickname())
                                                                     .setContentColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname())
                                                                    .setUserSex(entity.getData().getFuser().getUser_gender())
                                                                    .setUserId(entity.getData().getFuser().getUser_id())
                                                                    .setUserShowNew(false)
                                                                    .build(), null
                                                    );
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }


                }
            }
            if ("Y".equals(entity.getData().getSeat_wait_flg())) {
                if (TtRoomConstans.ROOM_WAIT_BOSS.equals(entity.getData().getSeat_wait_category())) {
                    mRoomBean.getNew_room_seat_wait_count().setBoss(mRoomBean.getNew_room_seat_wait_count().getBoss() - 1);
                    EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Leave_RoomWaitBossMicSeat_Num, entity.getData().getFuser()));
                } else {
                    mRoomBean.getNew_room_seat_wait_count().setOrdinary(mRoomBean.getNew_room_seat_wait_count().getOrdinary() - 1);
                    EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Leave_RoomWaitMicSeat_Num, entity.getData().getFuser()));
                }

                if (mSeatFragment != null)
                    mSeatFragment.setWaitNumState(mRoomBean.getNew_room_seat_wait_count().getOrdinary() + "", -1, mRoomBean.getNew_wait_location());
                setWaitMicNum();

            }

            /**
             * 离开房间
             */
            if (HnUserControl.getInstance().isMe(entity.getData().getFuser().getUser_id())) {
                if (getActivity() != null)
                    ((LiveRoomActivity) getActivity()).setCompleteLeaveRoom(true);
                setUserLeaveChannel();
                mActivity.finish();
                return;
            }
            if (getActivity() != null) {
                ((LiveRoomActivity) getActivity()).changeRoomOnlineNum(entity.getData().getRoom_online_count());
            }
            mRoomBean.setRoom_online_count(entity.getData().getRoom_online_count());
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Room_Seat_SendALL_Update, getMicSeatUser()));
        } else if (HnConstants.RoomImMsg.Update_Room.equals(msgType)) {
            /**
             * 房间信息修改
             * 要注意是自由麦 还是排麦  是否需要密码   房间类型  房间背景等
             */
            if (TtRoomConstans.isNewRoomTip(entity.getData().getRoom_category())) {
                HnToastUtils.showToastShort(HnUiUtils.getString(R.string.new_room_tip_please_updata_app));
                if (getActivity() != null) {
                    ((LiveRoomActivity) getActivity()).setCompleteLeaveRoom(true);
                }
                setUserLeaveChannel();
                mActivity.finish();
                return;
            }

            if (entity != null && entity.getData() != null && mRoomBean != null) {
                mRoomBean.setHost_seat_effects_source(entity.getData().getHost_seat_effects_source());
                if (mActivity != null) {
                    ((LiveRoomActivity) mActivity).updateRoomBg(
                            entity.getData().getRoom_background_img(),
                            entity.getData().getRoom_background_source()
                    );
                }
            }

            String mOldRoomTip = mRoomBean.getRoom_category();
            if (!mRoomBean.getRoom_live_model().equals(entity.getData().getRoom_live_model())) {

                addPublicChatData(
                        new HnRoomPublicChatBean.Builder()
                                .setItemType(HnRoomPublicChatBean.MSG_SYSTEM)
                                .setContent(TtRoomConstans.ROOM_MODEL_FREE.equals(entity.getData().getRoom_live_model()) ? "当前房间为自由麦模式" : "当前房间为排麦模式")
                                .build()
                        , null);
            }
            mRoomBean.setRoom_name(entity.getData().getRoom_name());
            mRoomBean.setRoom_category(entity.getData().getRoom_category());
            mRoomBean.setRoom_name(entity.getData().getRoom_name());
            mRoomBean.setRoom_cover(entity.getData().getRoom_cover());
            mRoomBean.setRoom_background(entity.getData().getRoom_background());
            mRoomBean.setRoom_live_model(entity.getData().getRoom_live_model());
            mRoomBean.setRoom_auth_flg(entity.getData().getRoom_auth_flg());
            mRoomBean.setRoom_heart_stat_open_flg(entity.getData().getRoom_heart_stat_open_flg());

            if (mSeatFragment != null) mSeatFragment.roomChangeRoomMessage(mRoomBean);
            if ("Y".equals(entity.getData().getRoom_forbidden_flg())) {
                HnToastUtils.showToastShort(HnUiUtils.getString(R.string.room_is_forbid));
                if (getActivity() != null)
                    ((LiveRoomActivity) getActivity()).setCompleteLeaveRoom(true);
                setUserLeaveChannel();
                mActivity.finish();
                return;
            }
            if ("N".equals(entity.getData().getRoom_open_flg())) {
                if (TtRoomConstans.userIsSuperAdmin(mRoomBean.getUser_role_flg())
                        || TtRoomConstans.userIsOwner(mRoomBean.getUser_role_flg())) {
                } else {
                    if (mActivity.mActivityOnResume) {
                        mActivity.setTipDialog(HnUiUtils.getString(R.string.room_is_close), HnTipDialog.Builder.ICON_TYPE_SUCCESS, () -> {
                            if (mActivity == null || mActivity.isFinishing()) return;
                            if (getActivity() != null)
                                ((LiveRoomActivity) getActivity()).setCompleteLeaveRoom(true);
                            setUserLeaveChannel();
                            mActivity.finish();
                        });
                    } else {
                        HnToastUtils.showToastShort(HnUiUtils.getString(R.string.room_is_close));
                        if (getActivity() != null)
                            ((LiveRoomActivity) getActivity()).setCompleteLeaveRoom(true);
                        setUserLeaveChannel();
                        mActivity.finish();
                    }
                }
                return;
            }
            if (mSeatFragment != null) {
                mSeatFragment.setShowHeart(entity.getData().getRoom_heart_stat_open_flg());
            }
            setHostHeart();
            setRoomMessage();
            setWaitMicNum();

            if (getActivity() != null) {
                ((LiveRoomActivity) getActivity()).setRoomChangeTip(mRoomBean.getRoom_category());
                ((LiveRoomActivity) getActivity()).setRoomBg(mRoomBean.getRoom_category(), mRoomBean.getRoom_background());
                ((LiveRoomActivity) getActivity()).setRoomTitlePwdIcon(mRoomBean.getRoom_auth_flg());
                if (mRoomBean != null && mRoomBean.getRoom_owner_info() != null && !TextUtils.isEmpty(mRoomBean.getRoom_owner_info().getUser_nickname())) {
                    ((LiveRoomActivity) getActivity()).setRoomTitle(mRoomBean.getRoom_owner_info().getUser_nickname());
                }
            }

            if (!mOldRoomTip.equals(mRoomBean.getRoom_category())) {
                changeRoomMicSeatMode(mOldRoomTip);
            }


        } else if (HnConstants.RoomImMsg.Open_Treasure.equals(msgType)) {
            List<HnRoomPublicChatBean> newMsg = new ArrayList<>();
            for (HnRoomImMsgEntity.DataBean.GiftListBean gift : entity.getData().getGift_list()) {
                newMsg.add(
                        new HnRoomPublicChatBean.Builder()
                                .setItemType(HnRoomPublicChatBean.MSG_SEND_TREASURE_OPEN)
                                .setUserId(entity.getData().getFuser().getUser_id())
                                .setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname())
                                .setUserSex(entity.getData().getFuser().getUser_gender())
                                .setUserMicId(entity.getData().getFuser().getUser_id())
                                .setUserMicName(entity.getData().getFuser().getUser_nickname())
                                .setGiftNumber(gift.getGift_number())
                                .setGiftName(gift.getGift_name())
                                .setGiftLogo(gift.getGift_logo())
                                .setTreasureIcon(entity.getData().getTreasure_icon())
                                .setTreasureNum(entity.getData().getTreasure_number())
                                .setTreasureName(entity.getData().getTreasure_name())
                                .build()
                );
            }
            addPublicChatData(null, newMsg);
            newMsg.clear();
            newMsg = null;
        } else if (HnConstants.RoomImMsg.Clear_Seat_Wait.equals(msgType)) {
            /**
             * 清空等待列表
             *  'boss(老板位)', 'ordinary(试音位)', 'all(所有)'
             */
            mRoomBean.setWait_flg("N");
            mRoomBean.setNew_wait_location(null);
            if ("ordinary".equals(entity.getData().getCategory())) {
                mRoomBean.getNew_room_seat_wait_count().setOrdinary(0);
                EventBus.getDefault().post(new EventBusBean(1, HnConstants.RoomImMsg.Leave_RoomWaitMicSeat_Num, entity.getData().getFuser()));
            } else if ("boss".equals(entity.getData().getCategory())) {
                mRoomBean.getNew_room_seat_wait_count().setBoss(0);
                EventBus.getDefault().post(new EventBusBean(1, HnConstants.RoomImMsg.Leave_RoomWaitBossMicSeat_Num, entity.getData().getFuser()));
            } else if ("all".equals(entity.getData().getCategory())) {
                mRoomBean.getNew_room_seat_wait_count().setOrdinary(0);
                mRoomBean.getNew_room_seat_wait_count().setBoss(0);
                EventBus.getDefault().post(new EventBusBean(1, HnConstants.RoomImMsg.Leave_RoomWaitMicSeat_Num, entity.getData().getFuser()));
            }
            setWaitMicNum();
        } else if (HnConstants.RoomImMsg.Room_Seat_Voice_Flg.equals(msgType)) {
            /**
             * 麦序声音变化
             */
            int micPos = -99;
            if (meIsHost()) {
                micPos = Integer.parseInt(entity.getData().getSeat_number()) - 1;
                if (HnUserControl.getInstance().isMe(getMicSeatUserData().get(micPos).getSeat().getUser_id())) {
                    if ("Y".equals(entity.getData().getRoom_seat_voice_flg())) {
                        setMicMuteState(MINE_MIC_OPEN, false);
                        MINE_MIC_SERVER_OPEN = true;
                    } else {
                        setMicMuteState(false, false);
                        MINE_MIC_SERVER_OPEN = false;
                    }
                }
            } else {
                //观众视角，匹配seat_num
                if (mSeatFragment != null && mSeatFragment.getMicSeatUserData() != null) {
                    if (mSeatFragment.getMicSeatUserData().size() > 0) {
                        for (int i = 0; i < mSeatFragment.getMicSeatUserData().size(); i++) {
                            HnMicSeatVacancy vacancy = mSeatFragment.getMicSeatUserData().get(i);
                            if (vacancy == null) continue;
                            if (vacancy.getSeat() == null) continue;
                            if (TextUtils.isEmpty(vacancy.getSeat().getRoom_seat_number()))
                                continue;
                            if (vacancy.getSeat().getRoom_seat_number().equals(entity.getData().getSeat_number() + "")) {
                                //seat_num一样，这才是真正的micPos
                                micPos = i;
                                if (HnUserControl.getInstance().isMe(getMicSeatUserData().get(micPos).getSeat().getUser_id())) {
                                    if ("Y".equals(entity.getData().getRoom_seat_voice_flg())) {
                                        setMicMuteState(MINE_MIC_OPEN, false);
                                        MINE_MIC_SERVER_OPEN = true;
                                    } else {
                                        setMicMuteState(false, false);
                                        MINE_MIC_SERVER_OPEN = false;
                                        MINE_MIC_OPEN = false;
                                    }
                                }
                                break;
                            }
                        }
                    }
                }
            }
            if (mSeatFragment != null) {
                mSeatFragment.roomMicSeatVoiceChange(micPos, entity.getData().getRoom_seat_voice_flg(), false);
            }
        } else if (HnConstants.RoomImMsg.Room_Seat_Open_Flg.equals(msgType)) {
            /**
             *房间麦序是否锁麦
             */
            int seatNumber = Integer.parseInt(entity.getData().getSeat_number());
            if (mSeatFragment != null) {
                mSeatFragment.roomMicSeatLock(seatNumber - 1, entity.getData().getOpen_flg());
            }

        } else if (HnConstants.RoomImMsg.Room_Public_Msg.equals(msgType)) {
            /**
             * 公屏消息
             */
            if (entity.getData().getFuser() == null || TextUtils.isEmpty(entity.getData().getFuser().getUser_agent_category())) {
                addPublicChatData(
                        new HnRoomPublicChatBean.Builder()
                                .setItemType(HnRoomPublicChatBean.MSG_NOMAL_MSG)
                                .setContent(entity.getData().getContent())
                                .setUserId(entity.getData().getFuser().getUser_id())
                                .setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname())
                                .setUserAvater(entity.getData().getFuser().getUser_avatar())
                                .setUserTitleSource(entity.getData().getFuser().getUser_title_source())
                                .setUserSex(entity.getData().getFuser().getUser_gender())
                                .setUserRichLv(entity.getData().getFuser().getUser_rich_level())
                                .setUserType(entity.getData().getUser_role_flg())
                                .setUserShowNew(entity.getData().getFuser().getUserShowNew())
                                .setGuardType(entity.getData().getUser_radio_guard_top_flg())
                                .setUserNumber(entity.getData().getFuser().getUser_number())
                                .setUserCharmLv(entity.getData().getFuser().getUser_charm_level())
                                .setUserNobilitySource(entity.getData().getFuser().getUser_nobility_source())
                                .setColor_word(entity.getData().getColor_word())
                                .setWord_color(entity.getData().getWord_color())
                                .setFans_group_user_level(entity.getData().getFuser().getFans_group_user_level())
                                .setFans_group_name(entity.getData().getFuser().getFans_group_name())
                                .setUser_agent_category(entity.getData().getUser_agent_category())
                                .setIs_last_month_super_user(entity.getData().getFuser().getIs_last_month_super_user())
                                .setUser_bubble_source(entity.getData().getFuser().getUser_bubble_source())
                                .build(), null
                );
            } else {
                addPublicChatData(
                        new HnRoomPublicChatBean.Builder()
                                .setItemType(HnRoomPublicChatBean.MSG_NOMAL_MSG)
                                .setContent(entity.getData().getContent())
                                .setUserId(entity.getData().getFuser().getUser_id())
                                .setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname())
                                .setUserAvater(entity.getData().getFuser().getUser_avatar())
                                .setUserTitleSource(entity.getData().getFuser().getUser_title_source())
                                .setUserSex(entity.getData().getFuser().getUser_gender())
                                .setUserRichLv(entity.getData().getFuser().getUser_rich_level())
                                .setUserType(entity.getData().getUser_role_flg())
                                .setUserShowNew(entity.getData().getFuser().getUserShowNew())
                                .setGuardType(entity.getData().getUser_radio_guard_top_flg())
                                .setUserNumber(entity.getData().getFuser().getUser_number())
                                .setUserCharmLv(entity.getData().getFuser().getUser_charm_level())
                                .setUserNobilitySource(entity.getData().getFuser().getUser_nobility_source())
                                .setColor_word(entity.getData().getColor_word())
                                .setWord_color(entity.getData().getWord_color())
                                .setFans_group_user_level(entity.getData().getFuser().getFans_group_user_level())
                                .setFans_group_name(entity.getData().getFuser().getFans_group_name())
                                .setUser_agent_category(entity.getData().getFuser().getUser_agent_category())
                                .setIs_last_month_super_user(entity.getData().getFuser().getIs_last_month_super_user())
                                .setUser_bubble_source(entity.getData().getFuser().getUser_bubble_source())
                                .build(), null
                );
            }


            changeHomeHotValue(entity.getData().getChange_room_host_value_flg(), entity.getData().getRoom_hot_value());
        } else if (HnConstants.RoomImMsg.Send_Room_Chat_Expression.equals(msgType)) {
            /**
             * 公屏消息
             */
            if (entity.getData().getFuser() == null || TextUtils.isEmpty(entity.getData().getFuser().getUser_agent_category())) {
                addPublicChatData(
                        new HnRoomPublicChatBean.Builder()
                                .setItemType(HnRoomPublicChatBean.MSG_NOMAL_EMOTION_MSG)
                                .setContent(entity.getData().getContent())
                                .setUserId(entity.getData().getFuser().getUser_id())
                                .setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname())
                                .setUserAvater(entity.getData().getFuser().getUser_avatar())
                                .setUserTitleSource(entity.getData().getFuser().getUser_title_source())
                                .setUserSex(entity.getData().getFuser().getUser_gender())
                                .setUserRichLv(entity.getData().getFuser().getUser_rich_level())
                                .setUserType(entity.getData().getUser_role_flg())
                                .setUserShowNew(entity.getData().getFuser().getUserShowNew())
                                .setGuardType(entity.getData().getUser_radio_guard_top_flg())
                                .setUserNumber(entity.getData().getFuser().getUser_number())
                                .setUserCharmLv(entity.getData().getFuser().getUser_charm_level())
                                .setUserNobilitySource(entity.getData().getFuser().getUser_nobility_source())
                                .setFans_group_user_level(entity.getData().getFuser().getFans_group_user_level())
                                .setFans_group_name(entity.getData().getFuser().getFans_group_name())
                                .setUser_agent_category(entity.getData().getUser_agent_category())
                                .setIs_last_month_super_user(entity.getData().getFuser().getIs_last_month_super_user())
                                .setUser_bubble_source(entity.getData().getFuser().getUser_bubble_source())
                                .build(), null
                );
            } else {
                addPublicChatData(
                        new HnRoomPublicChatBean.Builder()
                                .setItemType(HnRoomPublicChatBean.MSG_NOMAL_EMOTION_MSG)
                                .setContent(entity.getData().getContent())
                                .setUserId(entity.getData().getFuser().getUser_id())
                                .setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname())
                                .setUserAvater(entity.getData().getFuser().getUser_avatar())
                                .setUserTitleSource(entity.getData().getFuser().getUser_title_source())
                                .setUserSex(entity.getData().getFuser().getUser_gender())
                                .setUserRichLv(entity.getData().getFuser().getUser_rich_level())
                                .setUserType(entity.getData().getUser_role_flg())
                                .setUserShowNew(entity.getData().getFuser().getUserShowNew())
                                .setGuardType(entity.getData().getUser_radio_guard_top_flg())
                                .setUserNumber(entity.getData().getFuser().getUser_number())
                                .setUserCharmLv(entity.getData().getFuser().getUser_charm_level())
                                .setUserNobilitySource(entity.getData().getFuser().getUser_nobility_source())
                                .setFans_group_user_level(entity.getData().getFuser().getFans_group_user_level())
                                .setFans_group_name(entity.getData().getFuser().getFans_group_name())
                                .setUser_agent_category(entity.getData().getFuser().getUser_agent_category())
                                .setIs_last_month_super_user(entity.getData().getFuser().getIs_last_month_super_user())
                                .setUser_bubble_source(entity.getData().getFuser().getUser_bubble_source())
                                .build(), null
                );
            }

            changeHomeHotValue(entity.getData().getChange_room_host_value_flg(), entity.getData().getRoom_hot_value());

        } else if (HnConstants.RoomImMsg.Cancel_Admin.equals(msgType)) {
            /**
             * 取消管理员
             */
            if (HnUserControl.getInstance().isMe(entity.getData().getUser_id())) {
                mRoomBean.setUser_role_flg(TtRoomConstans.ROOM_ROLE_NORMAL);
                if (getActivity() != null && getActivity() instanceof LiveRoomActivity) {
                    ((LiveRoomActivity) getActivity()).setIdAdmin(false);
                }
            }
            addPublicChatData(
                    new HnRoomPublicChatBean.Builder()
                             .setItemType(HnRoomPublicChatBean.MSG_SYSTEM)
                             .setContent(entity.getData().getUser_nickname() + HnUiUtils.getString(R.string.cancel_username_admin))
                             .setContentNickname(entity.getData().getUser_nickname())
                             .setContentColorfulNickname(entity.getData().getUser_colorful_nickname())
                            .build(), null
            );
        } else if (HnConstants.RoomImMsg.Add_Admin.equals(msgType)) {
            /**
             * 添加管理员
             */
            if (HnUserControl.getInstance().isMe(entity.getData().getUser_id())) {
                mRoomBean.setUser_role_flg(TtRoomConstans.ROOM_ROLE_ADMIN);
                if (getActivity() != null && getActivity() instanceof LiveRoomActivity) {
                    ((LiveRoomActivity) getActivity()).setIdAdmin(true);
                }
            }
            addPublicChatData(
                    new HnRoomPublicChatBean.Builder()
                             .setItemType(HnRoomPublicChatBean.MSG_SYSTEM)
                             .setContent(entity.getData().getUser_nickname() + HnUiUtils.getString(R.string.set_username_admin))
                             .setContentNickname(entity.getData().getUser_nickname())
                             .setContentColorfulNickname(entity.getData().getUser_colorful_nickname())
                            .build(), null
            );
        } else if (HnConstants.RoomImMsg.Add_Collect_Room.equals(msgType)) {
            /**
             * 收藏房间
             */
            addPublicChatData(
                    new HnRoomPublicChatBean.Builder()
                             .setItemType(HnRoomPublicChatBean.MSG_COLLECT_ROOM)
                             .setContent(entity.getData().getFuser().getUser_nickname())
                             .setContentNickname(entity.getData().getFuser().getUser_nickname())
                             .setContentColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname())
                            .setUserSex(entity.getData().getFuser().getUser_gender())
                            .setUserId(entity.getData().getFuser().getUser_id())
                            .setUserShowNew(false)
                            .build(), null
            );
        } else if (HnConstants.RoomImMsg.Invite_Room_Seat.equals(msgType)) {
            /**
             * 邀请上麦
             */
            if (HnUserControl.getInstance().isMe(entity.getData().getUser_id()) && getMineSeatPosition() < 0) {

                if (mInviteSeatDialog != null) {
                    if (mInviteSeatDialog.isShowing()) {
                        mInviteSeatDialog.dismiss();
                    }
                }
                mInviteSeatDialog = HnRoomInviteSeatDialog.newInstance(mActivity, entity.getData().getSeat_number())
                        .setClickListen(new HnRoomInviteSeatDialog.TwoSelDialog() {
                            @Override
                            public void leftClick() {
                                if (!showCanClickTouch()) return;
                                if (mRoomBiz != null) {
                                    mRoomBiz.sendRejectToHost(mRoomId);
                                }
                            }

                            @Override
                            public void rightClick(String seatNumber) {
                                if (!showCanClickTouch()) return;
                                if (getMineSeatPosition() >= 0) return;
                                if (isOnLive) {
                                    HnUserControl.getInstance().setInvited(true);
                                    mRoomBiz.setGoToSeat(mRoomId, seatNumber);
                                    HnUserControl.getInstance().setInvited(false);
                                } else {
                                    HnToastUtils.showBottomToast("当前直播已结束~");
                                }
                            }
                        }).setContent("您被主持邀请上麦，是否接受")
                        .setRightText("接受");
                mInviteSeatDialog.setSeatNumber(entity.getData().getSeat_number());
                mInviteSeatDialog.showDialog();
            }

        } else if (HnConstants.RoomImMsg.Seat_User_Change_Info.equals(msgType)) {
            /**
             * 麦上用户信息变化
             */
            synchronized (this) {
                int seat = Integer.parseInt(entity.getData().getSeat_number());
                if (seat == TtRoomConstans.HOST_SEAT_NUMBER) {
                    if (mHostMessage != null && mHostMessage.getUser_id().equals(entity.getData().getFuser().getUser_id())) {
                        mHostMessage.setUser_nickname(entity.getData().getFuser().getUser_nickname());
                        mHostMessage.setUser_avatar(entity.getData().getFuser().getUser_avatar());
                        mHostMessage.setUser_avatar_frame(entity.getData().getFuser().getUser_avatar_frame());
                        mHostMessage.setUser_frame_source(entity.getData().getFuser().getUser_frame_source());
                        mHostMessage.setUser_sound_wave_source(entity.getData().getFuser().getUser_sound_wave_source());
                        if (getActivity() != null) {
                            if (getActivity() instanceof LiveRoomActivity) {
                                ((LiveRoomActivity) getActivity()).setHostMessage(mHostMessage);
                            }
                        }
                    }
                } else if (seat > 0 && seat < 9) {
                    if (mSeatFragment != null)
                        mSeatFragment.roomMicSeatUserMessageChange(entity, seat - 1, null, null);
                }
            }


        } else if (HnConstants.RoomImMsg.Send_Room_Seat_Emoticon.equals(msgType)) {
            /**
             * 麦上表情
             */
            if (!HnEmojiDownManager.getInstance().isNeedDownloadEmoji(
                    new HnEmojiEvent(entity.getData().getEmoticon_id(), entity.getData().getSeat_emoticon_gif())
            )) {
                int seat = Integer.parseInt(entity.getData().getSeat_number());
                if (seat == TtRoomConstans.HOST_SEAT_NUMBER) {
                    if (mHostMessage != null) {
                        mHostMessage.getEmojiEmojiIds().add(entity.getData().getEmoticon_id());
                        if (mHostMessage.getEmojiEmojiIds() != null
                                && mHostMessage.getEmojiEmojiIds().size() > 0) {
                            if (getActivity() != null) {
                                if (getActivity() instanceof LiveRoomActivity) {
                                    ((LiveRoomActivity) getActivity()).loadHostEmoji(mHostMessage);
                                }
                            }
                        }

                    }
                } else if (seat > 0 && seat < 9) {
                    if (mSeatFragment != null) {
                        if (meIsHost()) {
                            mSeatFragment.roomMicSeatEmoticon(entity, seat - 1);
                        } else {
                            //找到当前userid
                            if (mSeatFragment.getMicSeatUserData() == null || mSeatFragment.getMicSeatUserData().size() <= 0) {
                                return;
                            }
                            if (entity == null || entity.getData() == null) {
                                return;
                            }
                            if (TextUtils.isEmpty(entity.getData().getSeat_number())) {
                                return;
                            }
                            for (int i = 0; i < mSeatFragment.getMicSeatUserData().size(); i++) {
                                HnMicSeatVacancy vacancy = mSeatFragment.getMicSeatUserData().get(i);
                                if (vacancy == null || vacancy.getSeat() == null) return;
                                if (TextUtils.isEmpty(vacancy.getSeat().getRoom_seat_number()))
                                    return;
                                if (entity.getData().getSeat_number().equals(vacancy.getSeat().getRoom_seat_number())) {
                                    mSeatFragment.roomMicSeatEmoticon(entity, i);
                                    break;
                                }
                            }
                        }
                    }
                }
            }

            if (entity.getData().getFuser() == null || TextUtils.isEmpty(entity.getData().getFuser().getUser_agent_category())) {
                addPublicChatData(
                        new HnRoomPublicChatBean.Builder()
                                .setItemType(HnRoomPublicChatBean.MSG_NOMAL_EMOTION_MSG)
                                .setContent(entity.getData().getSeat_emoticon_gif())
                                .setUserId(entity.getData().getUser_id())
                                .setUserName(entity.getData().getUser_nickname()).setUserColorfulNickname(entity.getData().getUser_colorful_nickname())
                                .setUserAvater(entity.getData().getUser_avatar())
                                .setUserTitleSource(entity.getData().getUser_title_source())
                                .setUserSex(entity.getData().getUser_gender())
                                .setUserRichLv(entity.getData().getUser_rich_level())
                                .setUserType(entity.getData().getUser_role_flg())
                                .setUserShowNew(entity.getData().getUserShowNew())
                                .setGuardType(entity.getData().getUser_radio_guard_top_flg())
                                .setUserNumber(entity.getData().getUser_number())
                                .setUserCharmLv(entity.getData().getUser_charm_level())
                                .setUserNobilitySource(entity.getData().getUser_nobility_source())
                                .setFans_group_user_level(entity.getData().getFans_group_user_level())
                                .setFans_group_name(entity.getData().getFans_group_name())
                                .setUser_agent_category(entity.getData().getUser_agent_category())
                                .setIs_last_month_super_user(entity.getData().getIs_last_month_super_user())
                                .setUser_bubble_source(entity.getData().getUser_bubble_source())
                                .build(), null
                );

            } else {
                addPublicChatData(
                        new HnRoomPublicChatBean.Builder()
                                .setItemType(HnRoomPublicChatBean.MSG_NOMAL_EMOTION_MSG)
                                .setContent(entity.getData().getSeat_emoticon_gif())
                                .setUserId(entity.getData().getUser_id())
                                .setUserName(entity.getData().getUser_nickname()).setUserColorfulNickname(entity.getData().getUser_colorful_nickname())
                                .setUserAvater(entity.getData().getUser_avatar())
                                .setUserTitleSource(entity.getData().getUser_title_source())
                                .setUserSex(entity.getData().getUser_gender())
                                .setUserRichLv(entity.getData().getUser_rich_level())
                                .setUserType(entity.getData().getUser_role_flg())
                                .setUserShowNew(entity.getData().getUserShowNew())
                                .setGuardType(entity.getData().getUser_radio_guard_top_flg())
                                .setUserNumber(entity.getData().getUser_number())
                                .setUserCharmLv(entity.getData().getUser_charm_level())
                                .setUserNobilitySource(entity.getData().getUser_nobility_source())
                                .setFans_group_user_level(entity.getData().getFans_group_user_level())
                                .setFans_group_name(entity.getData().getFans_group_name())
                                .setUser_agent_category(entity.getData().getFuser().getUser_agent_category())
                                .setIs_last_month_super_user(entity.getData().getIs_last_month_super_user())
                                .setUser_bubble_source(entity.getData().getUser_bubble_source())
                                .build(), null
                );
            }
        } else if (HnConstants.RoomImMsg.Reset_Heart_Value.equals(msgType)) {
            /**
             * 重置甜心值
             */
            int seat = Integer.parseInt(entity.getData().getSeat_number());
            if (seat == TtRoomConstans.HOST_SEAT_NUMBER) {
                if (mHostMessage == null)
                    mHostMessage = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
                mHostMessage.setRoom_seat_heart_value("0");
                setHostHeart();
            } else if (TtRoomConstans.BOSS_SEAT_NUMBER == seat) {

            } else if (seat > 0 && (seat - 1) < getMicSeatUserData().size()) {
                if (mSeatFragment != null) {
                    mSeatFragment.roomMicSeatHeartCoin(entity, seat - 1, "0");
                    if (TtRoomConstans.ROOM_CATE_FRIEND.equals(mRoomBean.getRoom_category()) && entity.getData().getRoom_friend_hat_info() != null) {
                        mSeatFragment.setMicSeatHeartLevel(entity.getData().getRoom_friend_hat_info());
                    }
                    if (TtRoomConstans.ROOM_CATE_TEAMBATTLES.equals(mRoomBean.getRoom_category()) && entity.getData().getRoom_team_battles_value() != null) {
                        mSeatFragment.teamBattlesValueChange(entity.getData().getRoom_team_battles_value());
                    }
                }
            }
        } else if (HnConstants.RoomImMsg.Seat_Count_Down.equals(msgType)) {
            /**
             * 倒计时
             */
            int seat = Integer.parseInt(entity.getData().getSeat_number());
            if ("Y".equals(entity.getData().getCount_down_open_flg())) {
                if (seat == TtRoomConstans.HOST_SEAT_NUMBER) {
                    if (mHostMessage == null)
                        mHostMessage = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
                    mHostMessage.setRoom_seat_count_down_duration(entity.getData().getCount_down_second());
                    startHostTimer();
                } else if (seat > 0 && (seat - 1) < getMicSeatUserData().size()) {
                    if (mSeatFragment != null)
                        mSeatFragment.roomMicSearCountDown(entity.getData().getCount_down_second(), seat - 1);

                }
            } else {
                if (seat == TtRoomConstans.HOST_SEAT_NUMBER) {
                    if (mHostMessage == null)
                        mHostMessage = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
                    mHostMessage.setRoom_seat_count_down_duration(0);
                    startHostTimer();
                } else if (seat > 0 && (seat - 1) < getMicSeatUserData().size()) {
                    if (mSeatFragment != null) mSeatFragment.roomMicSearCountDown(0, seat - 1);
                }
            }

        } else if (HnConstants.RoomImMsg.Batch_Leave_Room_Seat.equals(msgType)) {
            /**
             * 批量下麦
             */
            if (entity.getData().getLeave_seat_number_list() != null) {
                for (HnRoomImMsgEntity.DataBean.LeaveSeatNumberListBean downBean : entity.getData().getLeave_seat_number_list()) {
                    if (!(TtRoomConstans.HOST_SEAT_NUMBER + "").equals(downBean.getRoom_seat_number()) && !(TtRoomConstans.BOSS_SEAT_NUMBER + "").equals(downBean.getRoom_seat_number())) {
                        if (mSeatFragment != null) {
                            mSeatFragment.roomMicSeatUpOrDown(null, Integer.parseInt(downBean.getRoom_seat_number()) - 1, false);
                        }
                    }
                }
            }
            setDownMicSeat(true);
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Room_Seat_SendALL_Update, getMicSeatUser()));
        } else if (HnConstants.RoomImMsg.Room_Order_Demand.equals(msgType)) {
            /**
             * 派单消息
             */
            if (mOrderBean == null) {
                mOrderBean = new TtEnterRoomMessageModel.DBean.OrderDemandBean();
            }
            if (TtRoomConstans.ORDER_STATE_CANCEL.equals(entity.getData().getState())
                    || TtRoomConstans.ORDER_STATE_OVER.equals(entity.getData().getState())) {
                mOrderBean.setId("0");
            } else {
                mOrderBean.setId(entity.getData().getId());
                mOrderBean.setSkill_id(entity.getData().getSkill_id());
                mOrderBean.setSkill_name(entity.getData().getSkill_name());
                mOrderBean.setState(entity.getData().getState());
                mOrderBean.setGender(entity.getData().getGender());
                mOrderBean.setMax_price(entity.getData().getMax_price());
                mOrderBean.setMin_price(entity.getData().getMin_price());
                mOrderBean.setRemark(entity.getData().getRemark());

            }
        } else if (HnConstants.RoomImMsg.Red_Envelope_Change.equals(msgType)) {
            addPublicChatData(
                    new HnRoomPublicChatBean.Builder()
                            .setItemType(HnRoomPublicChatBean.MSG_REDPACKET_GET)
                            .setUserId(entity.getData().getGet_user_id())
                            .setUserName(entity.getData().getGet_user_nickname())
                            .setUserMicId(entity.getData().getTo_user_id())
                            .setUserMicName(entity.getData().getTo_user_nickname())
                            .setUserMicAvatar(entity.getData().getTo_user_avatar())
                            .setRepacketId(entity.getData().getT_id())
                            .setRepacketType(entity.getData().getState())
                            .setContent(entity.getData().getContent())
                            .build()
            );
        } else if (HnConstants.RoomImMsg.Room_Hot_Change.equals(msgType) ||
                HnConstants.RoomImMsg.Room_Hot_Result.equals(msgType)) {
            if (mRoomBean != null) {
                if (mRoomBean.getRoom_hot_info() == null) {
                    mRoomBean.setRoom_hot_info(new TtEnterRoomMessageModel.DBean.RoomHotInfoBean(entity.getData().getRank_index(), entity.getData().getHot_value()));
                } else {
                    mRoomBean.getRoom_hot_info().setHot_value(entity.getData().getHot_value());
                    mRoomBean.getRoom_hot_info().setRank_index(entity.getData().getRank_index());
                }
                if (tvGoldRank != null) {
                    tvGoldRank.setText(mRoomBean.getRoomHotInfoValue());
                }
            }

            if (HnConstants.RoomImMsg.Room_Hot_Result.equals(msgType)) {
//                showFreeGiftHotPop(entity.getData());
            }
        } else if (HnConstants.RoomImMsg.Live_Room_Start.equals(msgType)) {
            /**
             * 开始直播
             */
            //倒计时
            isOnLive = true;
            if (getActivity() != null) {
                if (getActivity() instanceof LiveRoomActivity) {
                    if (!meIsHost()) {
                        ((LiveRoomActivity) getActivity()).startLiveCountDown();
                        ((LiveRoomActivity) getActivity()).clearRankData();
                    }
//                    ((LiveRoomActivity) getActivity()).hostIsOnLive("Y");
                }
            }
            if (meIsHost()) {
                mFrameMicSeat.setVisibility(View.VISIBLE);
            }
            if (mPkFragment != null) {
                mPkFragment.showUnLiveView(true, false);
            }
            resetViewParams();
            setSoundLevelUpdate(true);
        } else if (HnConstants.RoomImMsg.Live_Room_End.equals(msgType)) {
            /**
             * 结束直播
             */
            isOnLive = false;
            if (getActivity() != null) {
                if (getActivity() instanceof LiveRoomActivity) {
                    ((LiveRoomActivity) getActivity()).closeHostObservable();
                    ((LiveRoomActivity) getActivity()).hostIsOnLive("N");
                    ((LiveRoomActivity) getActivity()).setIsMeOnSeat(false);
                    ((LiveRoomActivity) getActivity()).hideHostDisConnectPop();
                }
            }
            if (mFrameMicSeat.getVisibility() == View.VISIBLE) {
                mFrameMicSeat.setVisibility(View.GONE);
            }
            ExtKt.visible(llTopicCardRoot, false);
            ExtKt.visible(ivTopicCard, false);
            mHandler.removeMessages(USER_ENTER_ROOM_ONE_MINUTE_REMIND);
            if (mGson == null) mGson = new Gson();
            if (!meIsHost() && obj != null) {
                HnEndLiveCommondModel model = mGson.fromJson(obj.toString(), HnEndLiveCommondModel.class);
                if (model != null) {
                    if (model.getData() != null) {
                        LiveRoomEndLiveCommondDialog.newInstance(model.getData())
                                .show(getChildFragmentManager(), "endLiveDialogRecommond");
                    }
                }
            }
            showOnSeatBottomView(false);
            if (mPkFragment != null) {
                mPkFragment.showUnLiveView(true, true);
            }
            resetViewParams();
        } else if (HnConstants.RoomImMsg.Live_Room_Update_Bg.equals(msgType)) {
            /**
             * 修改直播间背景
             */
            if (mGson == null) mGson = new Gson();
            HnLiveRoomUpdateBgModel model = mGson.fromJson(obj.toString(), HnLiveRoomUpdateBgModel.class);
            if (getActivity() != null && model != null) {
                if (model.getData() != null && getActivity() instanceof LiveRoomActivity) {
                    mRoomBean.setRoom_background(Integer.parseInt(model.getData().getBackground()));
                    ((LiveRoomActivity) getActivity()).updateRoomBg(model.getData().getRoom_background_img(), model.getData().getRoom_background_source());
                }
            }
        } else if (HnConstants.RoomImMsg.Live_Room_Host_Leave.equals(msgType)) {
            /**
             * 直播房主播离开(掉线)
             */
            if (!meIsHost() && getActivity() != null) {
                if (getActivity() instanceof LiveRoomActivity) {
                    ((LiveRoomActivity) getActivity()).showHostDisConnectPop();
                }
            }
        } else if (HnConstants.RoomImMsg.Live_Room_Host_Reconnect.equals(msgType)) {
            /**
             * 直播房主播重新进入(重连)
             */
            if (!meIsHost() && getActivity() != null) {
                if (getActivity() instanceof LiveRoomActivity) {
                    ((LiveRoomActivity) getActivity()).hideHostDisConnectPop();
                }
            }
        } else if (HnConstants.RoomImMsg.Room_PK_Invite.equals(msgType)) {
            /**
             * PK邀请
             */
            addPublicChatData(
                    new HnRoomPublicChatBean.Builder()
                            .setItemType(HnRoomPublicChatBean.MSG_ROOM_PK_INVITE)
                            .setContent(entity.getData().getPk_room_name())
                            .build(), null
            );
        } else if (HnConstants.RoomImMsg.Room_PK_Step.equals(msgType)) {
            /**
             * PK步骤变化
             */
            HnRoomImPkEntity roomImPkEntity = mGson.fromJson(obj.toString(), HnRoomImPkEntity.class);
            if (roomImPkEntity == null) return;
            if (TextUtils.isEmpty(mRoomPkId) || mRoomPkId.equals(roomImPkEntity.getData().getRoom_pk_id())) {
                mRoomPkId = roomImPkEntity.getData().getRoom_pk_id();
                if (HnPkNowFragment.PK_STEP_Finish == roomImPkEntity.getData().getRoom_pk_step()) {
                    mRoomPkId = null;
                    TtZegoInit.getInstance().setLogoutMultiRoom(roomImPkEntity.getData().getPk_room_id());
                    HnRoomImPkEntity.DataBean message = mPkFragment.getMessage();
                    message.setSuccess_room_id(roomImPkEntity.getData().getSuccess_room_id());
                    message.setPk_room_follow_flg(roomImPkEntity.getData().getPk_room_follow_flg());

                    if(roomImPkEntity!=null){
                        String content;
                        if (!TextUtils.isEmpty(roomImPkEntity.getData().getSuccess_room_id())&&roomImPkEntity.getData().getSuccess_room_id().equals(mRoomId)) {//我方赢了
                            content = "本场 PK 结束，我方获胜！我方" + roomImPkEntity.getData().getMy_value() + "分｜对方" + roomImPkEntity.getData().getPk_value() + "分";
                        } else if (!TextUtils.isEmpty(roomImPkEntity.getData().getSuccess_room_id())&&roomImPkEntity.getData().getSuccess_room_id().equals(message.getPk_room_id())) {//敌方赢了
                            content = "本场 PK 结束，我方惜败！我方" + roomImPkEntity.getData().getMy_value() + "分｜对方" + roomImPkEntity.getData().getPk_value() + "分";
                        } else {//平局
                            content = "本场 PK 结束，双方平局！我方" + roomImPkEntity.getData().getMy_value() + "分｜对方" + roomImPkEntity.getData().getPk_value() + "分";
                        }
                        addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_ROOM_PK_RESULT_MSG).setContent(content).build(), null);
                    }

                    HnLiveRoomPkResultDialog
                            .newInstance(
                                    message.getSuccess_room_id(),
                                    mRoomId,
                                    message.getPk_room_id(),
                                    mRoomBean.getRoom_cover())
                            .show(getChildFragmentManager(), "");
                    changeToTopicView();
                    return;
                }
                startPkMessage(roomImPkEntity.getData());
            }
        } else if (HnConstants.RoomImMsg.Room_PK_Apply_Skip.equals(msgType)) {
            /**
             * 跳过步骤
             */
            if (mPkFragment != null && getMineMicSeatPosition() == 0) {
                mPkFragment.skipStep(entity.getData().getRoom_pk_step());
            }
        } else if (HnConstants.RoomImMsg.Room_PK_Value_Change.equals(msgType)) {
            /**
             * PK值变化
             */
            if (mPkFragment != null) {
                mPkFragment.pkValueChange(entity.getData().getPk_value(), entity.getData().getMyRoomPKValueChange());
            }
        } else if (HnConstants.RoomImMsg.Room_PK_Invite_Refuse.equals(msgType)) {
            if (getMineMicSeatPosition() == 0)
                HnToastUtils.showCenterToast(entity.getData().getPk_room_name() + "已拒绝你的pk邀请");
        } else if (HnConstants.RoomImMsg.Room_PK_Refuse_Skip.equals(msgType)) {
            if (getMineMicSeatPosition() == 0)
                HnToastUtils.showCenterToast("对方已拒绝结束惩罚申请");
        } else if (HnConstants.RoomImMsg.Room_PK_Refuse_Cut_Short.equals(msgType)) {
            if (getMineMicSeatPosition() == 0)
                if (HnPkNowFragment.PK_STEP_Penalty == entity.getData().getRoom_pk_step()) {
                    HnToastUtils.showCenterToast("对方已拒绝结束惩罚申请");
                } else {
                    HnToastUtils.showCenterToast("对方已拒绝结束pk申请");
                }
        } else if (HnConstants.RoomImMsg.Room_PK_Cut_Short.equals(msgType)) {
            /**
             * 对方申请直接结束
             */
            if (mPkFragment != null && getMineMicSeatPosition() == 0) {
                mPkFragment.otherShowApplyDialog();
            }
        } else if (HnConstants.RoomImMsg.Room_PK_Change_Voice.equals(msgType)) {
            HnRoomImPkEntity roomImPkEntity = mGson.fromJson(obj.toString(), HnRoomImPkEntity.class);
            if (roomImPkEntity == null) return;
            if (!"N".equals(roomImPkEntity.getData().getPk_voice_flg())) {
                TtZegoInit.getInstance().setLoginMultiRoom(roomImPkEntity.getData().getPk_room_id());
            } else {
                TtZegoInit.getInstance().setLogoutMultiRoom(roomImPkEntity.getData().getPk_room_id());
            }
            if (mPkFragment != null) {
                mPkFragment.showOpenOtherSoundState(!"N".equals(roomImPkEntity.getData().getPk_voice_flg()));
            }
        }

    }

    private synchronized void initNotifyManager() {
        if (mNotifyManager == null) {
            mNotifyManager = new TtRoomNotifyManager(mFrameNotify, mActivity);
        }
    }



    private void changeHomeHotValue(String changeFlg, TtEnterRoomMessageModel.DBean.RoomHotInfoBean room_hot_value) {
        if (!"Y".equals(changeFlg) || room_hot_value == null) return;
        if (mRoomBean != null) {
            if (mRoomBean.getRoom_hot_info() == null) {
                mRoomBean.setRoom_hot_info(new TtEnterRoomMessageModel.DBean.RoomHotInfoBean(room_hot_value.getRank_index(), room_hot_value.getHot_value()));
            } else {
                mRoomBean.getRoom_hot_info().setHot_value(room_hot_value.getHot_value());
                mRoomBean.getRoom_hot_info().setRank_index(room_hot_value.getRank_index());
                mRoomBean.getRoom_hot_info().setCountdown(room_hot_value.getCountdown());
            }
            if (tvGoldRank != null) {
                tvGoldRank.setText(mRoomBean.getRoomHotInfoValue());
            }
        }
    }


    /**
     * 赠送全局大礼物动画
     *
     * @param entity
     */
    private void sendSuperGift(HnRoomImMsgEntity entity) {
        if (entity.getData().getUser_list() != null) {
            initNotifyManager();
            List<HnRoomPublicChatBean> newMsg = new ArrayList();
            if (!TextUtils.isEmpty(entity.getData().getTreasure_name())) {
//                if (TextUtils.isEmpty(entity.getData().getRoom_id()) || !mRoomId.equals(entity.getData().getRoom_id())) {
//                    return;
//                }
                for (HnRoomImMsgEntity.DataBean.UserListBean user : entity.getData().getUser_list()) {
                    HnRoomNotifyBean boxNotify = new HnRoomNotifyBean(HnRoomNotifyBean.Notify_BoxGiftRoom,
                            entity.getData().getFuser().getUser_nickname(),
                            entity.getData().getFuser().getUser_avatar(),
                            user.getUser_nickname(),
                            entity.getData().getGift_name(),
                            entity.getData().getGift_logo(),
                            entity.getData().getGift_number(),
                            entity.getData().getGift_coin(),
                            entity.getData().getTreasure_icon(),
                            entity.getData().getTreasure_number()
                    );
                    boxNotify.setFloatUrl(entity.getData().getFloatUrl());
                    mNotifyManager.addRoomNotify(boxNotify);
//                    if (!mRoomId.equals(entity.getData().getRoom_id())) {
                        newMsg.add(
                                new HnRoomPublicChatBean.Builder()
                                        .setItemType(HnRoomPublicChatBean.MSG_SEND_TREASURE_OPEN)
                                        .setUserId(entity.getData().getFuser().getUser_id())
                                        .setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname())
                                        .setUserSex(entity.getData().getFuser().getUser_gender())
                                        .setUserMicId(user.getUser_id())
                                        .setUserMicName(user.getUser_nickname())
                                        .setContent("官方公告：")
                                        .setGiftNumber(entity.getData().getGift_number())
                                        .setGiftName(entity.getData().getGift_name())
                                        .setGiftLogo(entity.getData().getGift_logo())
                                        .setTreasureIcon(entity.getData().getTreasure_icon())
                                        .setTreasureNum(entity.getData().getTreasure_number())
                                        .setTreasureName(entity.getData().getTreasure_name())
                                        .build()
                        );
//                    }
                    mNotifyManager.addRoomNotify(new HnRoomNotifyBean(HnRoomNotifyBean.Notify_TreasureChest,
                            entity.getData().getFuser().getUser_nickname(),
                            entity.getData().getUser_list().get(0).getUser_nickname(),
                            entity.getData().getGift_name(),
                            entity.getData().getGift_logo(),
                            entity.getData().getGift_number(),
                            entity.getData().getTreasure_name(),
                            entity.getData().getTreasure_number(), 0
                    ));
                }
            } else {
                for (HnRoomImMsgEntity.DataBean.UserListBean user : entity.getData().getUser_list()) {
                    if (mRoomId.equals(entity.getData().getRoom_id())) {
                        mNotifyManager.addRoomNotify(new HnRoomNotifyBean(HnRoomNotifyBean.Notify_GiftAllRoom,
                                entity.getData().getFuser().getUser_nickname(),
                                entity.getData().getFuser().getUser_avatar(),
                                user.getUser_nickname(),
                                entity.getData().getGift_name(),
                                entity.getData().getGift_logo(),
                                entity.getData().getGift_number(),
                                entity.getData().getGift_coin(),
                                entity.getData().getSend_gift_text(), false
                        ));
                    } else {
                        mNotifyManager.addRoomNotify(new HnRoomNotifyBean(HnRoomNotifyBean.Notify_GiftAllRoom,
                                entity.getData().getFuser().getUser_nickname(),
                                entity.getData().getFuser().getUser_avatar(),
                                user.getUser_nickname(),
                                entity.getData().getGift_name(),
                                entity.getData().getGift_logo(),
                                entity.getData().getGift_number(),
                                entity.getData().getGift_coin(),
                                entity.getData().getRoom_id(),
                                entity.getData().getSend_gift_text(),
                                false
                        ));
                    }
                    newMsg.add(
                            new HnRoomPublicChatBean.Builder()
                                    .setItemType(HnRoomPublicChatBean.MSG_OVERALL_GIFT)
                                    .setUserId(entity.getData().getFuser().getUser_id())
                                    .setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname())
                                    .setUserSex(entity.getData().getFuser().getUser_gender())
                                    .setUserMicId(user.getUser_id())
                                    .setUserMicName(user.getUser_nickname())
                                    .setGiftNumber(entity.getData().getGift_number())
                                    .setGiftCoin(entity.getData().getGift_coin())
                                    .setGiftName(entity.getData().getGift_name())
                                    .setSend_gift_text(entity.getData().getSend_gift_text())
                                    .build()
                    );
                }
            }
            if (HnAppConfigUtil.isCanChowPublicSuper()) {
                addPublicChatData(null, newMsg);
            }
            newMsg.clear();
            newMsg = null;
        }
    }

    //*************************** 获取主持头像 ****************************
    private GifImageView getHostMicEmoji() {
        if (getActivity() != null) {
            if (getActivity() instanceof LiveRoomActivity) {
                if (((LiveRoomActivity) getActivity()).getIvMicHostEmoji() != null) {
                    return ((LiveRoomActivity) getActivity()).getIvMicHostEmoji();
                }
            }
        }
        return null;
    }

    private SVGAImageView getSVGASpeak() {
        if (getActivity() != null) {
            if (getActivity() instanceof LiveRoomActivity) {
                if (((LiveRoomActivity) getActivity()).getSVGASpeak() != null) {
                    return ((LiveRoomActivity) getActivity()).getSVGASpeak();
                }
            }
        }
        return null;
    }

    private FrescoImageView getIvHost() {
        if (getActivity() != null) {
            if (getActivity() instanceof LiveRoomActivity) {
                if (((LiveRoomActivity) getActivity()).getIvHost() != null) {
                    return ((LiveRoomActivity) getActivity()).getIvHost();
                }
            }
        }
        return null;
    }

    private TextView getTvHostTimeCount() {
        if (getActivity() != null) {
            if (getActivity() instanceof LiveRoomActivity) {
                if (((LiveRoomActivity) getActivity()).getTvHostTimeCount() != null) {
                    return ((LiveRoomActivity) getActivity()).getTvHostTimeCount();
                }
            }
        }
        return null;
    }

    private HnHeadWearContainerView getIvHeadWear() {
        if (getActivity() != null) {
            if (getActivity() instanceof LiveRoomActivity) {
                if (((LiveRoomActivity) getActivity()).getIvHeadWear() != null) {
                    return ((LiveRoomActivity) getActivity()).getIvHeadWear();
                }
            }
        }
        return null;
    }

    private FrescoImageView getIvMicHostMagical() {
        if (getActivity() != null) {
            if (getActivity() instanceof LiveRoomActivity) {
                if (((LiveRoomActivity) getActivity()).getIvMicHostMagical() != null) {
                    return ((LiveRoomActivity) getActivity()).getIvMicHostMagical();
                }
            }
        }
        return null;
    }

    private ImageView getIvCloseHostMic() {
        if (getActivity() != null) {
            if (getActivity() instanceof LiveRoomActivity) {
                if (((LiveRoomActivity) getActivity()).getIvCloseHostMic() != null) {
                    return ((LiveRoomActivity) getActivity()).getIvCloseHostMic();
                }
            }
        }
        return null;
    }

    private RoomGiftLayout getRoomGiftLayout() {
        if (getActivity() != null) {
            if (getActivity() instanceof LiveRoomActivity) {
                return ((LiveRoomActivity) getActivity()).getRoomGiftLayout();
            }
        }
        return null;
    }

    private int getHeartCanUseSeatNum() {
        if (getActivity() != null) {
            if (getActivity() instanceof LiveRoomActivity) {
                if (!TextUtils.isEmpty(((LiveRoomActivity) getActivity()).getCan_use_seat_count())) {
                    return Integer.parseInt(((LiveRoomActivity) getActivity()).getCan_use_seat_count());
                }
            }
        }
        return 0;
    }

    public void addHostCanUseSeatNum(String seatNum) {
        if (mSeatFragment != null) {
            if (mSeatFragment instanceof LiveNormalMicSeatFragment) {
                ((LiveNormalMicSeatFragment) mSeatFragment).addHostMicData(Integer.parseInt(seatNum));
            }
        }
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
        }
    }

    @SuppressLint("CheckResult")
    private synchronized void setScrawlGift(String giftJson, String userId, HnRoomImGiftMsgEntity.DataBean bean) {
        if (TextUtils.isEmpty(giftJson)) return;
        if (mGson == null) mGson = new Gson();
        try {
            ArrayList<HnGiftScrawlSendBean> data = mGson.fromJson(giftJson, new TypeToken<ArrayList<HnGiftScrawlSendBean>>() {
            }.getType());
            if (data == null || data.size() == 0) return;
            List<GraffitiPosition> mPointData = new ArrayList<>();
            HnGetBitmapControl.putImgs(mActivity, data, new HnGetBitmapControl.UploadCallback() {
                @Override
                public void onSuccess(HashMap<String, Bitmap> mBitmapData) {
                    for (int i = 0; i < data.size(); i++) {
                        mPointData.add(i, new GraffitiPosition(data.get(i).getX() * mScreenW / data.get(0).getW(),
                                data.get(i).getY() * mScreenH / data.get(0).getH(),
                                new HnGiftEvent(data.get(i).getModel().getGift_id(), data.get(i).getModel().getGift_coin(), data.get(i).getModel().getGift_logo()), 0));
                    }
                    if (getActivity() != null) {
                        ((LiveRoomActivity) getActivity()).addRoomBigAnim(new HnBigGiftBean(userId,
                                true, mPointData, mBitmapData, bean));
                    }
                    if (data != null) {
                        data.clear();
                    }
                }

                @Override
                public void onError(String msg) {
                    if (data != null) {
                        data.clear();
                    }
                }
            });
        } catch (Exception e) {
        }
    }

    //获取顶部偏差值
    private int getTopOffHeight() {
        return HnPrefUtils.getInt(HnConstants.Setting.ROOM_HEAD_HEIGHT, 108);
    }

    /**
     * 收到礼物显示
     * 用户视角坐标计算
     *
     * @param entity
     */
    private synchronized void showGiftAnim(HnRoomImGiftMsgEntity.DataBean entity,
                                           List<HnRoomImGiftMsgEntity.DataBean.UserListBean> userList,
                                           HnRoomImGiftMsgEntity.DataBean.FuserBean fuser,
                                           String giftId,
                                           String giftLogo,
                                           String giftName,
                                           String giftSource,
                                           String giftMp4Source,
                                           String specialGiftJsonUrl,
                                           int singleDuration) {
        /**
         * 赠送礼物
         */
        try {
            if (mRoomAnimOpen) {
                if (!TextUtils.isEmpty(giftMp4Source) && giftMp4Source.endsWith(".mp4")) {
                    if (getActivity() != null) {
                        HnBigGiftBean hnBigGiftBean = new HnBigGiftBean(
                                fuser != null ? fuser.getUser_id() : "",
                                giftId,
                                "",
                                giftSource,
                                giftName,
                                fuser != null ? fuser.getUser_nickname() : "",
                                "",
                                singleDuration,
                                entity);
                        hnBigGiftBean.setBigGiftUrlMp4(giftMp4Source);
                        ((LiveRoomActivity) getActivity()).addRoomBigAnim(hnBigGiftBean);
                        return;
                    }
                }
                if (!TextUtils.isEmpty(specialGiftJsonUrl) && !HnPrefUtils.getBoolean(HnEmulatorCheckUtil.DEVICE_NOT_REAL, false)) {
                    OkGo.<String>get(specialGiftJsonUrl)
                            .execute(new JsonCallback<String>() {
                                @Override
                                public void onRequestSuccess(String model, String response) {
                                    if (mActivity == null || TextUtils.isEmpty(model)) return;
                                    setScrawlGift(model, fuser.getUser_id(), entity);
                                }

                                @Override
                                public void onRequestFailure(int errCode, String msg) {
                                }
                            });
                } else if (TextUtils.isEmpty(giftSource) || !giftSource.endsWith(".svga") || HnPrefUtils.getBoolean(HnEmulatorCheckUtil.DEVICE_NOT_REAL, false)) {
                    /**
                     * 判断赠送者是否在麦上
                     */

                    List<HnMicSeatVacancy> micSeatUserData = getMicSeatUserData();
                    TtSmallRoomGiftBean mSendUser = new TtSmallRoomGiftBean(-1, -1);//赠送者
                    if (mHostMessage != null && !"0".equals(mHostMessage.getUser_id())
                            && fuser.getUser_id().equals(mHostMessage.getUser_id())) {
                        mSendUser.setSendX(((LiveRoomActivity) getActivity()).mHostLocation[0]);
                        mSendUser.setSendY(((LiveRoomActivity) getActivity()).mHostLocation[1]);
                    } else {
                        if (getMicSeatUserLocationData() == null)
                            return;
                        for (int i = 0; i < micSeatUserData.size(); i++) {
                            if (fuser.getUser_id().equals(micSeatUserData.get(i).getSeat().getUser_id())) {
                                mSendUser.setSendX(getMicSeatUserLocationData().get(i).getX());
                                mSendUser.setSendY(getMicSeatUserLocationData().get(i).getY() //+ getTopOffHeight()
                                );

                                break;
                            }
                        }
                    }
                    /**
                     * 组装收到礼物的Location
                     */
                    List<TtSmallRoomGiftBean> mLocationData = new ArrayList<>();
                    for (HnRoomImGiftMsgEntity.DataBean.UserListBean bean : userList) {
                        if (mHostMessage != null && !"0".equals(mHostMessage.getUser_id()) && bean.getUser_id().equals(mHostMessage.getUser_id())) {
                            if (mSendUser.getSendX() > 0) {
                                mLocationData.add(new TtSmallRoomGiftBean(giftLogo,
                                        ((LiveRoomActivity) getActivity()).mHostLocation[0],
                                        ((LiveRoomActivity) getActivity()).mHostLocation[1],
                                        mSendUser.getSendX(), mSendUser.getSendY()
                                ));
                            } else {
                                mLocationData.add(new TtSmallRoomGiftBean(giftLogo,
                                        ((LiveRoomActivity) getActivity()).mHostLocation[0],
                                        ((LiveRoomActivity) getActivity()).mHostLocation[1],
                                        -1, -1));
                            }

                        } else {
                            if (getMicSeatUserLocationData() == null)
                                return;
                            for (int i = 0; i < micSeatUserData.size(); i++) {
                                if (bean.getUser_id().equals(micSeatUserData.get(i).getSeat().getUser_id())) {
                                    if (mSendUser.getSendX() > 0) {
                                        mLocationData.add(new TtSmallRoomGiftBean(giftLogo,
                                                getMicSeatUserLocationData().get(i).getX(),
                                                getMicSeatUserLocationData().get(i).getY(),
                                                mSendUser.getSendX(), mSendUser.getSendY()
                                        ));
                                    } else {
                                        mLocationData.add(new TtSmallRoomGiftBean(giftLogo,
                                                getMicSeatUserLocationData().get(i).getX(),
                                                getMicSeatUserLocationData().get(i).getY(),
                                                -1, -1));
                                    }

                                }
                            }
                        }
                    }
                    if (mLocationData.size() > 0) {
                        mGiftRoomManager.addGiftMsg(mLocationData, fuser.getUser_id());
                    }
                } else {
                    if (giftSource.endsWith(".svga")) {
                        if (getActivity() != null) {

                            HnBigGiftBean hnBigGiftBean = new HnBigGiftBean(
                                    fuser != null ? fuser.getUser_id() : "",
                                    giftId,
                                    "",
                                    giftSource,
                                    giftName,
                                    fuser != null ? fuser.getUser_nickname() : "",
                                    "",
                                    singleDuration,
                                    entity);
                            hnBigGiftBean.setBigGiftUrlMp4(giftMp4Source);
                            ((LiveRoomActivity) getActivity()).addRoomBigAnim(hnBigGiftBean);
                        }
                    } /*else if (!HnGiftDownManager.getInstance()
                            .isNeedDownloadBigGift(new HnGiftEvent(entity.getGift_id(),
                                    entity.getGift_name(),
                                    "0",
                                    entity.getGift_logo(),
                                    entity.getGift_source()))) {
                        //大礼物动画
                        HnGiftDownBean downBean = Hawk.get(HnGiftDownBean.GIFT_ID + entity.getGift_id());
                        if (getActivity() != null) {
                            ((LiveRoomActivity) getActivity()).addRoomBigAnim(new HnBigGiftBean(
                                    entity.getFuser().getUser_id(),
                                    entity.getGift_id(),
                                    downBean.getGiftSourcePath(),
                                    entity.getGift_source(),
                                    entity.getGift_name(),
                                    entity.getFuser().getUser_nickname(),
                                    "",
                                    entity.getSingle_duration(), entity));
                        }
                    }*/
                }

            }

        } catch (Exception e) {
            HnLogUtils.e("");
        }
    }

    /**
     * 显示魔法小礼物
     *
     * @param entity
     */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void eventBusData(HnRoomImGiftMsgEntity.DataBean entity) {
        if (getActivity() == null || entity == null) return;
        if (!TextUtils.isEmpty(entity.getGift_magical_source())) {
            for (HnRoomImGiftMsgEntity.DataBean.UserListBean bean : entity.getUser_list()) {
                if (bean.getRoom_seat_number() == TtRoomConstans.HOST_SEAT_NUMBER) {
                    if (mHostMessage != null) {
                        mHostMessage.getMagicalUrls().add(entity.getGift_magical_source());
                        showMagicalGif(true);
                    }
                } else if (bean.getRoom_seat_number() > 0) {
                    if (mSeatFragment != null) {
                        if (meIsHost()) {
                            //房主视角是正常的
                            mSeatFragment.roomMicSeatMagical(entity.getGift_magical_source(), bean.getRoom_seat_number() - 1);
                        } else {
                            //观众视角根据seat_num判断，这里传负数过去判断
                            mSeatFragment.roomMicSeatMagical(entity.getGift_magical_source(), 0 - (bean.getRoom_seat_number() - 1));
                        }
                    }
                }
            }
        }
    }
    //###########################################################        IM消息监听   end ##################################################################

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void eventBusData(EventBusBean event) {
        if (HnConstants.EventBus.Network_Change_Hint.equals(event.getType())) {
            if (getActivity() != null) {
                ((LiveRoomActivity) getActivity()).setImConnectState(HnNetworkUtils.NetworkType.NETWORK_NO != HnNetworkUtils.getNetworkType() ? 0 : 2);
            }
        } else if (HnConstants.RoomImMsg.Room_Heart_Reconnect_IM.equals(event.getType())) {
            judgeLoginReconnect();
        } else if (HnConstants.RoomImMsg.Change_HeadWear_Success.equals(event.getType())) {
            if (getMineSeatPosition() == TtRoomConstans.HOST_SEAT_NUMBER) {
                mHostMessage.setUser_avatar_frame(HnUserControl.getInstance().getUserInfo().getUser_avatar_frame());
                mHostMessage.setUser_frame_source(HnUserControl.getInstance().getUserInfo().getUser_frame_source());
                if (getIvHeadWear() != null) {
                    if (!TextUtils.isEmpty(mHostMessage.getUser_frame_source())) {
                        getIvHeadWear().setVisibility(View.VISIBLE);
                        getIvHeadWear().loadUrl(mHostMessage.getUser_frame_source(), CommonUtil.getCompleteUserAvatarFrameSvga(mHostMessage.getUser_avatar_frame_svga()));

                    } else {
                        getIvHeadWear().setVisibility(View.GONE);
                        getIvHeadWear().unbind();
                    }
                }
            }
            if (getMineSeatPosition() > 0) {
                if (mSeatFragment != null) {
                    mSeatFragment.roomMicSeatUserMessageChange(null, getMineSeatPosition() - 1, HnUserControl.getInstance().getUserInfo().getUser_avatar_frame(), null);
                }
            }
        } else if (HnConstants.RoomImMsg.Change_SpeakHalo_Success.equals(event.getType())) {
            if (getMineSeatPosition() == TtRoomConstans.HOST_SEAT_NUMBER) {
                if (mHostMessage != null) {
                    mHostMessage.setUser_sound_wave_source(HnUserControl.getInstance().getUserInfo().getUser_sound_wave_source());
                }
                if (getSVGASpeak() != null) {
                    setSvgaSpeakHalo(getSVGASpeak(), HnUserControl.getInstance().getUserInfo().getUser_sound_wave_source(), true);
                }
            }
            if (getMineSeatPosition() > 0) {
                if (mSeatFragment != null) {
                    mSeatFragment.roomMicSeatUserMessageChange(null, getMineSeatPosition() - 1, null, HnUserControl.getInstance().getUserInfo().getUser_sound_wave_source());
                }
            }
        } else if (HnConstants.RoomImMsg.User_Not_InThisRoom.equals(event.getType())) {
            HnToastUtils.showToastShort("房间服务断开，请重新进入");
            if (getActivity() == null || getActivity().isFinishing()) return;
            ((LiveRoomActivity) getActivity()).setCompleteLeaveRoom(true);
            setUserLeaveChannel();
            getActivity().finish();
        } else if (HnConstants.RoomImMsg.Rand_Reward_Start.equals(event.getType())) {
            HnImMessageBean bean = (HnImMessageBean) event.getObj();
            if (bean != null && bean.getData() != null &&
                    !TextUtils.isEmpty(bean.getData().getRand_reward_id())
                    && !"0".equals(bean.getData().getRand_reward_id())) {
                if (getActivity() != null) {
                    ((LiveRoomActivity) getActivity()).setRoomRedpacketId(bean.getData().getRand_reward_id(), bean.getData().getEnd_duration());
                }
            }
            if (bean != null && bean.getData() != null && !TextUtils.isEmpty(bean.getData().getMsg_show())) {
                addPublicChatData(
                        new HnRoomPublicChatBean.Builder()
                                .setItemType(HnRoomPublicChatBean.MSG_NOTICE)
                                .setContent(bean.getData().getMsg_show())
                                .build(), null
                );
            }
        } else if (HnConstants.RoomImMsg.Rand_Reward_Show.equals(event.getType())) {
            HnImMessageBean bean = (HnImMessageBean) event.getObj();
            if (bean != null && bean.getData() != null && !TextUtils.isEmpty(bean.getData().getMsg_show())) {
                addPublicChatData(
                        new HnRoomPublicChatBean.Builder()
                                .setItemType(HnRoomPublicChatBean.MSG_NOTICE)
                                .setContent(bean.getData().getMsg_show())
                                .build(), null
                );
            }
        } else if (HnConstants.RoomImMsg.Rand_Reward_End.equals(event.getType())) {
            HnImMessageBean bean = (HnImMessageBean) event.getObj();
            if (bean != null && bean.getData() != null && !TextUtils.isEmpty(bean.getData().getMsg_show())) {
                addPublicChatData(
                        new HnRoomPublicChatBean.Builder()
                                .setItemType(HnRoomPublicChatBean.MSG_NOTICE)
                                .setContent(bean.getData().getMsg_show())
                                .build(), null
                );
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void eventBusMusic(HnMusicPlayBus event) {
        event.getInfo().setSelected(event.isPlay());
        mPlayMusicInfo = event.getInfo();
        mIsPlayMusic = event.isPlay();
        if (mIsPlayMusic) {
            mPlayMusicInfo.setMusicState(1);
        }
//        mPlayMusicInfo.setMusicState(mIsPlayMusic ? 1 : 0);
        HnPrefUtils.setBoolean(HnConstants.Setting.ROOM_FLOAT_MUSIC_PLAY, mIsPlayMusic);
        if (getMineSeatPosition() == 0 && !MINE_MIC_OPEN) {
            setMineMuteState(mIsPlayMusic);
        }
    }


    //###########################################################       上麦下麦方法 ##################################################################

    /**
     * 房间声音音浪回调
     *
     * @param open true开启  false关闭
     */
    private void setSoundLevelUpdate(boolean open) {
        try {
            if (open) {
                mRecommendRoomTime = System.currentTimeMillis();
                im.zego.zegoexpress.ZegoExpressEngine zegoAudioRoom = TtZegoInit.getInstance().getZegoAudioRoom();
                if (zegoAudioRoom != null) {
                    zegoAudioRoom.startSoundLevelMonitor(400);
                }


            } else {
//                TtZegoInit.getInstance().getZegoAudioRoom().stopSoundLevelMonitor();
            }
        } catch (Exception e) {
        }
    }


    private void setAudioVolumeItemState(String streamId) {
        List<HnMicSeatVacancy> mMicData = getMicSeatUserData();
        inter:
        for (int j = 0; j < mMicData.size(); j++) {
            if (mMicData.get(j) == null || mMicData.get(j).getSeat() == null || "0".equals(mMicData.get(j).getSeat().getUser_id())) {
                continue;
            } else if (streamId.startsWith(mRoomId + "_" + mMicData.get(j).getSeat().getUser_id())
                    || streamId.equals(mMicData.get(j).getSeat().getUser_id())) {
                if (mSeatFragment != null && mActivity.mActivityOnResume)
                    mSeatFragment.startAnimations(j);
                break inter;
            }
        }
    }

    /**
     * 设置麦是否闭麦
     *
     * @param open
     */
    private void setMicMuteState(boolean open, boolean isClick) {
        if (isClick) {
            setMineMicOpen(open);
        }
        if (getMineSeatPosition() == 0) {
            if (isClick && mIsPlayMusic) {
                setHostMuteState(open);
                mIvMic.setSelected(open);
            } else if (mIsPlayMusic) {
                setHostMuteState(open);
                mIvMic.setSelected(MINE_MIC_OPEN);
            } else {
                if (MINE_MIC_OPEN) {
                    setHostMuteState(open);
                    mIvMic.setSelected(open);
                } else {
                    setHostMuteState(false);
                    mIvMic.setSelected(false);
                }
            }
        } else {
            if (MINE_MIC_OPEN) {
                setHostMuteState(true);
                setMineMuteState(open);
                mIvMic.setSelected(open);
            } else {
                setMineMuteState(false);
                mIvMic.setSelected(false);
            }
        }
        if (getMineSeatPosition() == 0) {
            if (getIvCloseHostMic() != null) {
                if (isOnLive) {
                    if (MINE_MIC_OPEN) {
                        getIvCloseHostMic().setVisibility(View.GONE);
                    } else {
                        getIvCloseHostMic().setVisibility(View.VISIBLE);
                    }
                } else {
                    getIvCloseHostMic().setVisibility(View.GONE);
                }
            }
        } else if (getMineSeatPosition() > 0) {
            if (!getMicSeatUserData().isEmpty()) {
                for (int i = 0; i < getMicSeatUserData().size(); i++) {
                    if (getMicSeatUserData().get(i) == null || getMicSeatUserData().get(i).getSeat() == null) {
                        continue;
                    }
                    if ((getMineSeatPosition() + "").equals(getMicSeatUserData().get(i).getSeat().getRoom_seat_number())) {
                        if (mSeatFragment != null) {
                            mSeatFragment.roomMicSeatVoiceChange(i, MINE_MIC_OPEN ? "Y" : "N", true);
                            break;
                        }
                    }
                }
            }

        }

    }

    /**
     * 上麦方法
     */
    private synchronized void setUpMicSeat(int seatPos, boolean haveVoice, boolean isClick) {
        setMineSeatPostion(seatPos);
        setRoomMineMicVisibility(true);
//        setShareMusicVisibility(true);
        if (isOnLive) {
            setMicMuteState(haveVoice, isClick);
        }

        if (getMineSeatPosition() == 0) {
            setMineMuteState(isOnLive);
        }
    }

    /**
     * 下麦方法
     */
    private synchronized void setDownMicSeat(boolean isCloseMic) {
        setMineMuteState(false);
        setRoomMineMicVisibility(false);
//        setShareMusicVisibility(false);
        mRoomBean.setWait_flg("N");
        setUserLeaveMicSeat();
        setMineSeatPostion(-1);
        setMineMicOpen(false);
        mPlayMusicInfo = null;
        mIsPlayMusic = false;
        HnPrefUtils.setBoolean(HnConstants.Setting.ROOM_FLOAT_MUSIC_PLAY, mIsPlayMusic);
        mMusicManager.stop();


    }


    private void setMineMicOpen(boolean mineMicOpen) {
        MINE_MIC_OPEN = mineMicOpen;
        HnPrefUtils.setBoolean(HnConstants.Setting.ROOM_SAVE_NOW_MIC_OPEN, MINE_MIC_OPEN);
    }

    private void setRoomMineMicVisibility(boolean visibility) {
//        mIvMic.setVisibility(visibility ? View.VISIBLE : View.GONE);
    }

    /**
     * 停止/恢复发送本地音频流
     * 即设置自己的Mic是否推声音上去
     *
     * @param open true开启   false 停止
     */
    public void setMineMuteState(boolean open) {
        if (open) {
            TtZegoInit.getInstance().startPublishingStream(mMyStreamId, MINE_MIC_OPEN, mRoomId);
        } else {
            TtZegoInit.getInstance().stopPublishingStream();
        }
    }

    /**
     * 主持位麦上操作
     *
     * @param open
     */
    private void setHostMuteState(boolean open) {
        TtZegoInit.getInstance().openMic(open);
    }

    /**
     * 停止/恢复接收所有音频流
     * 即是否静音
     *
     * @param open true开启   false 停止
     */
    private void setOtherMuteState(boolean open) {
        TtZegoInit.getInstance().openSpeaker(open);
    }


    /**
     * 设置用户下麦
     */
    public void setUserLeaveMicSeat() {
        TtZegoInit.getInstance().stopPublishingStream();
    }

    /**
     * 用户离开频道
     **/
    public void setUserLeaveChannel() {
        if (getMineSeatPosition() > -1) setDownMicSeat(true);
        if (mTcChatRoomListener != null) mTcChatRoomListener.quitGroup(mRoomId);
        TtZegoInit.getInstance().setUserLeaveChannel(mRoomId);
        TtZegoInit.getInstance().removeIZegoEventHandler(zegoEventHandler);
        HnPrefUtils.setBoolean(HnConstants.Setting.ROOM_SAVE_NOW_MIC_OPEN, false);

    }


    //############################################################   动画   #########################################################################


    private void startShakeByPropertyAnim(View view) {
        if (view == null) {
            return;
        }
        PropertyValuesHolder scaleXValuesHolder = PropertyValuesHolder.ofFloat("scaleX",
                1.0f, 0.85f, 1.0f);
        PropertyValuesHolder scaleYValuesHolder = PropertyValuesHolder.ofFloat("scaleY",
                1.0f, 0.85f, 1.0f);
        mEggAnimation = ObjectAnimator.ofPropertyValuesHolder(view, scaleXValuesHolder, scaleYValuesHolder);
        mEggAnimation.setDuration(1800);
        mEggAnimation.setRepeatCount(ValueAnimator.INFINITE);
        mEggAnimation.start();
    }

    private void startEggAnimation() {
        if (mEggAnimation != null) mEggAnimation.start();
    }

    private void stopEggAnimation() {
        if (mEggAnimation != null) mEggAnimation.cancel();
    }


    private HighLight mHightLight;

    public void showGuide() {
        if (!HnPrefUtils.getBoolean(HnConstants.GuideSetting.Guide_Room, false)) {
            if (mViewChat != null) mViewChat.setVisibility(View.VISIBLE);
            mHightLight = new HighLight(mActivity)//
//                .anchor(mKeyBoardLayout)//如果是Activity上增加引导层，不需要设置anchor
                    .autoRemove(false)//设置背景点击高亮布局自动移除为false 默认为true
                    .intercept(true)//设置拦截属性为false 高亮布局不影响后面布局的滑动效果 而且使下方点击回调失效
//                    .addHighLight(R.id.mTvCollect, R.layout.guide_room_collect, new OnLeftPosCallback(0, 80), new RectLightShape())
                    .addHighLight(R.id.mIvNoticeTitle, R.layout.guide_room_notice, new OnBottomPosCallback(0, 0), new RectLightShape())
                    .addHighLight(R.id.mFrameMicSeat, R.layout.guide_room_micseat, new OnTopPosCallback(0, 0.6f), new RectLightShape())
                    .addHighLight(R.id.mViewChat, R.layout.guide_room_publich_chat, new OnRightPosCallback(0, 28f), new RectLightShape())
                    .addHighLight(R.id.mIvGift, R.layout.guide_room_send_gift, new OnTopPosCallback(10, -6.5f), new RectLightShape())
                    .setOnRemoveCallback(new HighLightInterface.OnRemoveCallback() {
                        @Override
                        public void onRemove() {
                            if (hnNewUserRewardModel != null) {
                                showFirstEnterRoomDialog(hnNewUserRewardModel.getGift_logo(),
                                        hnNewUserRewardModel.getGift_name(),
                                        hnNewUserRewardModel.getGift_num());
                            }
                        }
                    });
            HnPrefUtils.setBoolean(HnConstants.GuideSetting.Guide_Room, true);
            mHightLight.show();
        } else {
            if (mViewChat != null) mViewChat.setVisibility(View.GONE);
            if (hnNewUserRewardModel != null) {
                showFirstEnterRoomDialog(hnNewUserRewardModel.getGift_logo(),
                        hnNewUserRewardModel.getGift_name(),
                        hnNewUserRewardModel.getGift_num());
            }
        }
    }

    public void removeGuide() {
        HnPrefUtils.setBoolean(HnConstants.GuideSetting.Guide_Room, true);
        if (mHightLight != null && mHightLight.isShowing()) {
            mHightLight.remove();
        }
        if (mViewChat != null) mViewChat.setVisibility(View.GONE);
    }

    //******************************** 音乐 *******************************

    private ZegoMusicPlayer getMusicPlayer() {
        if (mMusicManager == null) {
            mMusicManager = ZegoMusicPlayer.getInstance();
        }
        return mMusicManager;
    }

    private void showMusicDialog() {

        if (mActivity == null || mActivity.isFinishing()) {
            return;
        }
        HnMusicHomeDialog
                .Companion
                .getInstance()
                .show(getChildFragmentManager());

    }

    public void playMusic() {
        if (mMusicManager == null) return;
        if (mMusicManager.getPlayList().size() <= 0) return;
        for (int i = 0; i < mMusicManager.getPlayList().size(); i++) {
            HnMediaFileInfo info = mMusicManager.getPlayList().get(i);
            if (info == null) continue;
            if (info.isSelected()) {
                if (!mMusicManager.isPlaying()) {
                    mMusicManager.playMusicFromIndex(i);
                    mMusicManager.setCurrentPos(info.getAdapterPos());
                    mMusicManager.setCurrentResId(info.getResId());
                }
                break;
            }
        }
    }

    @Override
    public void onMusicPlayStateChange(HnMediaFileInfo info, int var2, ZegoResultCode var3) {
        if (info == null) return;
        mPlayMusicInfo = info;
        if (mMusicManager == null || mMusicManager.getPlayList().size() == 0) {
            mPlayMusicInfo = null;
        }
    }

    @Override
    public void onMusicSeekTo(long var1) {

    }

    @Override
    public void onSoundEffectStart(HnMediaFileInfo var1) {

    }

    @Override
    public void onMusicPlayProgress(int mPlayedIndex, long currentPosition, long duration) {
        if (mMusicManager == null || mMusicManager.getCurrentResource() == null) return;
        if (mPlayMusicInfo == null || !mPlayMusicInfo.getFilePath().equals(mMusicManager.getCurrentResource().getFilePath())) {
            mPlayMusicInfo = mMusicManager.getCurrentResource();
            if (mMusicManager == null || mMusicManager.getPlayList().size() == 0) {
                mPlayMusicInfo = null;
            }
        }
    }


    private synchronized void judgeLoginReconnect() {
        if (HnUserControl.getInstance().isImNotLogin()) {
            joinRoomGroup(true);
        }
    }

    private synchronized void joinRoomGroup(boolean reconnect) {
        TtRoomJoinGroupUtil.getInstence().loginAndJoinRoom(mRoomId, reconnect, new TtRoomJoinGroupUtil.TtRoomJoinGroupCallback() {
            @Override
            public void onSuccess(String roomId, boolean reconnect) {
//                if (getActivity() != null) {
//                    ((LiveRoomActivity) getActivity()).setImConnectState(0);
//                }
                mImReconnectNum = 0;
                if (reconnect) {
                    OkGo.<TtEnterRoomMessageModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_DETAIL))
                            .params("room_id", mRoomId)
                            .isMultipart(true)
                            .execute(new JsonCallback<TtEnterRoomMessageModel>() {
                                @Override
                                public void onRequestSuccess(TtEnterRoomMessageModel model, String response) {

                                    if (getActivity() == null) return;
                                    if (model.getD() == null || model.getD().getRoom_seat() == null) {
                                        HnToastUtils.showToastShort("房间不存在");
                                        return;
                                    }
                                    try {
                                        mRoomBean.getRoom_seat().clear();
                                        mRoomBean.getRoom_seat().addAll(model.getD().getRoom_seat());
                                        applyRabbitWindowFromRoomData(model.getD());
                                        setSeatData();
                                    } catch (Exception e) {
                                        HnLogUtils.e("ss");
                                    }
                                }

                                @Override
                                public void onRequestFailure(int errCode, String msg) {
                                }
                            });
                }
            }

            @Override
            public void onFailure(int code, String msg) {
                if (mImReconnectNum >= 5) {
                    if (getActivity() != null) {
                        HnToastUtils.showToastShort("由于网络波动，房间消息服务已断开，请检测网络并重新进入房间");
                    }
                    if (getActivity() != null) {
                        ((LiveRoomActivity) getActivity()).setImConnectState(1);
                    }
                    return;
                }
                if (getActivity() != null) {
                    ((LiveRoomActivity) getActivity()).setImConnectState(2);
                }

                mImReconnectNum++;
                HnToastUtils.showToastShort(msg + "：" + code);
            }
        });
    }


    //#####################################################################################################
    private synchronized void setRedpacketData(HnEnterRoomRedpacketBean.DataBean bean) {
        if (!"Y".equals(mRoomBean.getRed_envelope_flg())) {
            mRlAllRedpacket.setVisibility(View.GONE);
            return;
        }
        mRedpacketBean = bean;
        if (mRedpacketBean == null || !mRedpacketBean.havaRedpacket() || mRoomBean.getRed_envelope().getDataCount() == 0) {
            mRlAllRedpacket.setVisibility(View.GONE);
        } else {
            mRlAllRedpacket.setVisibility(View.VISIBLE);
            mTvRedpacketNum.setText(mRoomBean.getRed_envelope().getRecpacketCount());
            startRedpacketTimer(Integer.parseInt(mRedpacketBean.getDuraiont_time()));
        }
    }

    private synchronized void startRedpacketTimer(int countDownTime) {
        if (mRedpacketCountDownTimer != null) mRedpacketCountDownTimer.cancel();
        if (countDownTime > 0) {
            mRedpacketCountDownTimer = new CountDownTimer(countDownTime * 1000, 1000) {
                @Override
                public void onTick(long l) {
                    if (mActivity == null || mTvRedracketTime == null) return;
                    currentCountdownTime = l;
                    mTvRedracketTime.setText(HnDateUtils.getMinute(l / 1000));
                    if (mRedpacketBean != null) mRedpacketBean.setResidueTime((int) (l / 1000));
                }

                @Override
                public void onFinish() {
                    if (mActivity == null || mTvRedracketTime == null) return;
                    mTvRedracketTime.setText("");
                    if (mRedpacketBean != null) mRedpacketBean.setResidueTime(0);
                }
            };
            mRedpacketCountDownTimer.start();
        } else {
            if (mTvRedracketTime != null) mTvRedracketTime.setText("");
            if (mRedpacketBean != null) mRedpacketBean.setResidueTime(0);
        }
    }

    private synchronized void setAllRedpacketMsg(HnRoomImMsgEntity entity) {
//        ///只要是红包就在这里处理
//        if (mRedpacketBean == null){
//            mRedpacketBean = new HnEnterRoomRedpacketBean.DataBean();
//        }
//        mRoomBean.getRed_envelope().setDataCount(mRoomBean.getRed_envelope().getDataCount() + 1);
//        if(currentCountdownTime>Integer.parseInt(entity.getData().getStart_time())*1000 || currentCountdownTime== 0){
//            mRedpacketBean.setRoom_id(entity.getData().getRoom_id());
//            mRedpacketBean.setContent(entity.getData().getContent());
//            mRedpacketBean.setDuraiont_time(entity.getData().getStart_time());
//            mRedpacketBean.setGet_type(entity.getData().getGet_type());
//            mRedpacketBean.setUser_id(entity.getData().getFuser().getUser_id());
//            mRedpacketBean.setUser_avatar(entity.getData().getFuser().getUser_avatar());
//            mRedpacketBean.setUser_nickname(entity.getData().getFuser().getUser_nickname());
//            mRedpacketBean.setT_id(entity.getData().getT_id());
//            setRedpacketData(mRedpacketBean);
//        }else{
//            mTvRedpacketNum.setText(mRoomBean.getRed_envelope().getRecpacketCount());
//        }
//
//        ///播放消息
//        if (LyRedpacketContents.Redpacket_Type_All.equals(entity.getData().getGet_type())){
//            if (mRedpacketAllManager == null) {
//                mRedpacketAllManager = new HnRedpacketAllManager(mHScrollRedpacket, mActivity);
//            }
//            mRedpacketAllManager.addData(entity.getData());
//            if (mRoomId.equals(entity.getData().getRoom_id())) {
//                if (entity.getData().getFuser() == null || TextUtils.isEmpty(entity.getData().getFuser().getUser_agent_category())) {
//                    addPublicChatData(
//                            new HnRoomPublicChatBean.Builder()
//                                    .setItemType(HnRoomPublicChatBean.MSG_REDPACKET_ALL_NOTIFY)
//                                    .setContent(entity.getData().getContent())
//                                    .setUserId(entity.getData().getFuser().getUser_id())
//                                    .setUserName(entity.getData().getFuser().getUser_nickname())
//                                    .setUserAvater(entity.getData().getFuser().getUser_avatar())
//                                    .setUserSex(entity.getData().getFuser().getUser_gender())
//                                    .setUserType(entity.getData().getUser_role_flg())
//                                    .setUserShowNew(entity.getData().getFuser().getUserShowNew())
//                                    .setGuardType(entity.getData().getUser_radio_guard_top_flg())
//                                    .setUserRichLv(entity.getData().getFuser().getUser_rich_level())
//                                    .setUserNumber(entity.getData().getFuser().getUser_number())
//                                    .setUserCharmLv(entity.getData().getFuser().getUser_charm_level())
//                                    .setUserNobilitySource(entity.getData().getFuser().getUser_nobility_source())
//                                    .setRoomId(entity.getData().getRoom_id())
//                                    .setUser_agent_category(entity.getData().getUser_agent_category())
//                                    .setCount_down_time(entity.getData().getStart_time())
//                                    .setRoomName(entity.getData().getRoom_name())
//                                    .build(), null
//                    );
//                } else {
//                    addPublicChatData(
//                            new HnRoomPublicChatBean.Builder()
//                                    .setItemType(HnRoomPublicChatBean.MSG_REDPACKET_ALL_NOTIFY)
//                                    .setContent(entity.getData().getContent())
//                                    .setUserId(entity.getData().getFuser().getUser_id())
//                                    .setUserName(entity.getData().getFuser().getUser_nickname())
//                                    .setUserAvater(entity.getData().getFuser().getUser_avatar())
//                                    .setUserSex(entity.getData().getFuser().getUser_gender())
//                                    .setUserType(entity.getData().getUser_role_flg())
//                                    .setUserShowNew(entity.getData().getFuser().getUserShowNew())
//                                    .setGuardType(entity.getData().getUser_radio_guard_top_flg())
//                                    .setUserRichLv(entity.getData().getFuser().getUser_rich_level())
//                                    .setUserNumber(entity.getData().getFuser().getUser_number())
//                                    .setUserCharmLv(entity.getData().getFuser().getUser_charm_level())
//                                    .setUserNobilitySource(entity.getData().getFuser().getUser_nobility_source())
//                                    .setRoomId(entity.getData().getRoom_id())
//                                    .setUser_agent_category(entity.getData().getFuser().getUser_agent_category())
//                                    .setCount_down_time(entity.getData().getStart_time())
//                                    .setRoomName(entity.getData().getRoom_name())
//                                    .build(), null
//                    );
//                }
//            }else{
//                mNowRedpacketAllRoomId = entity.getData().getRoom_id();
//                addPublicChatData(
//                        new HnRoomPublicChatBean.Builder()
//                                .setItemType(HnRoomPublicChatBean.MSG_REDPACKET_ALL_NOTIFY_OTHER_ROOM)
//                                .setUserId(entity.getData().getFuser().getUser_id())
//                                .setUserName(entity.getData().getFuser().getUser_nickname())
//                                .setUserAvater(entity.getData().getFuser().getUser_avatar())
//                                .setRoomId(entity.getData().getRoom_id())
//                                .setRoomName(entity.getData().getRoom_name())
//                                .setCount_down_time(entity.getData().getStart_time())
//                                .build(), null
//                );
//            }
//        }
//
//        if (mRoomId.equals(entity.getData().getRoom_id()) && LyRedpacketContents.Redpacket_Type_Room.equals(entity.getData().getGet_type())) {
//            if (entity.getData().getFuser() == null || TextUtils.isEmpty(entity.getData().getFuser().getUser_agent_category())) {
//                addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_REDPACKET_OPEN).setContent(entity.getData().getContent()).setRepacketId(entity.getData().getT_id()).setRepacketType(LyRedpacketContents.Open_Can).setUserId(entity.getData().getFuser().getUser_id()).setUserName(entity.getData().getFuser().getUser_nickname()).setUserAvater(entity.getData().getFuser().getUser_avatar()).setUserSex(entity.getData().getFuser().getUser_gender()).setUserRichLv(entity.getData().getFuser().getUser_rich_level()).setUserType(entity.getData().getUser_role_flg()).setUserShowNew(entity.getData().getFuser().getUserShowNew()).setGuardType(entity.getData().getUser_radio_guard_top_flg()).setUserNumber(entity.getData().getFuser().getUser_number()).setUserCharmLv(entity.getData().getFuser().getUser_charm_level()).setUserNobilitySource(entity.getData().getFuser().getUser_nobility_source()).setUser_agent_category(entity.getData().getUser_agent_category()).build(), null);
//            } else {
//                addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_REDPACKET_OPEN).setContent(entity.getData().getContent()).setRepacketId(entity.getData().getT_id()).setRepacketType(LyRedpacketContents.Open_Can).setUserId(entity.getData().getFuser().getUser_id()).setUserName(entity.getData().getFuser().getUser_nickname()).setUserAvater(entity.getData().getFuser().getUser_avatar()).setUserSex(entity.getData().getFuser().getUser_gender()).setUserRichLv(entity.getData().getFuser().getUser_rich_level()).setUserType(entity.getData().getUser_role_flg()).setUserShowNew(entity.getData().getFuser().getUserShowNew()).setGuardType(entity.getData().getUser_radio_guard_top_flg()).setUserNumber(entity.getData().getFuser().getUser_number()).setUserCharmLv(entity.getData().getFuser().getUser_charm_level()).setUserNobilitySource(entity.getData().getFuser().getUser_nobility_source()).setUser_agent_category(entity.getData().getFuser().getUser_agent_category()).build(), null);
//            }
//        }

        if (LyRedpacketContents.Redpacket_Type_All.equals(entity.getData().getGet_type())) {
            if (mRoomId.equals(entity.getData().getRoom_id())) {
                mRoomBean.getRed_envelope().setDataCount(mRoomBean.getRed_envelope().getDataCount() + 1);
                if (mRedpacketBean == null)
                    mRedpacketBean = new HnEnterRoomRedpacketBean.DataBean();
                if (!mRedpacketBean.havaRedpacket()) {
                    mRedpacketBean.setRoom_id(entity.getData().getRoom_id());
                    mRedpacketBean.setContent(entity.getData().getContent());
                    mRedpacketBean.setDuraiont_time(LyRedpacketContents.Redpacket_All_Time + "");
                    mRedpacketBean.setGet_type(entity.getData().getGet_type());
                    mRedpacketBean.setUser_id(entity.getData().getFuser().getUser_id());
                    mRedpacketBean.setUser_avatar(entity.getData().getFuser().getUser_avatar());
                    mRedpacketBean.setUser_nickname(entity.getData().getFuser().getUser_nickname());
                    mRedpacketBean.setT_id(entity.getData().getT_id());
                    setRedpacketData(mRedpacketBean);
                } else {
                    mTvRedpacketNum.setText(mRoomBean.getRed_envelope().getRecpacketCount());
                }
                if (entity.getData().getFuser() == null || TextUtils.isEmpty(entity.getData().getFuser().getUser_agent_category())) {
                    addPublicChatData(
                            new HnRoomPublicChatBean.Builder()
                                    .setItemType(HnRoomPublicChatBean.MSG_REDPACKET_ALL_NOTIFY)
                                    .setContent(entity.getData().getContent())
                                    .setUserId(entity.getData().getFuser().getUser_id())
                                    .setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname())
                                    .setUserAvater(entity.getData().getFuser().getUser_avatar())
                                    .setUserSex(entity.getData().getFuser().getUser_gender())
                                    .setUserType(entity.getData().getUser_role_flg())
                                    .setUserShowNew(entity.getData().getFuser().getUserShowNew())
                                    .setGuardType(entity.getData().getUser_radio_guard_top_flg())
                                    .setUserRichLv(entity.getData().getFuser().getUser_rich_level())
                                    .setUserNumber(entity.getData().getFuser().getUser_number())
                                    .setUserCharmLv(entity.getData().getFuser().getUser_charm_level())
                                    .setUserNobilitySource(entity.getData().getFuser().getUser_nobility_source())
                                    .setRoomId(entity.getData().getRoom_id())
                                    .setUser_agent_category(entity.getData().getUser_agent_category())
                                    .build(), null
                    );
                } else {
                    addPublicChatData(
                            new HnRoomPublicChatBean.Builder()
                                    .setItemType(HnRoomPublicChatBean.MSG_REDPACKET_ALL_NOTIFY)
                                    .setContent(entity.getData().getContent())
                                    .setUserId(entity.getData().getFuser().getUser_id())
                                    .setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname())
                                    .setUserAvater(entity.getData().getFuser().getUser_avatar())
                                    .setUserSex(entity.getData().getFuser().getUser_gender())
                                    .setUserType(entity.getData().getUser_role_flg())
                                    .setUserShowNew(entity.getData().getFuser().getUserShowNew())
                                    .setGuardType(entity.getData().getUser_radio_guard_top_flg())
                                    .setUserRichLv(entity.getData().getFuser().getUser_rich_level())
                                    .setUserNumber(entity.getData().getFuser().getUser_number())
                                    .setUserCharmLv(entity.getData().getFuser().getUser_charm_level())
                                    .setUserNobilitySource(entity.getData().getFuser().getUser_nobility_source())
                                    .setRoomId(entity.getData().getRoom_id())
                                    .setUser_agent_category(entity.getData().getFuser().getUser_agent_category())
                                    .build(), null
                    );
                }


            } else {
                mNowRedpacketAllRoomId = entity.getData().getRoom_id();
                addPublicChatData(
                        new HnRoomPublicChatBean.Builder()
                                .setItemType(HnRoomPublicChatBean.MSG_REDPACKET_ALL_NOTIFY_OTHER_ROOM)
                                .setUserId(entity.getData().getFuser().getUser_id())
                                .setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname())
                                .setUserAvater(entity.getData().getFuser().getUser_avatar())
                                .setRoomId(entity.getData().getRoom_id())
                                .setRoomName(entity.getData().getRoom_name())
                                .build(), null
                );

                if (mRedpacketAllManager == null) {
                    mRedpacketAllManager = new HnRedpacketAllManager(mHScrollRedpacket, mActivity);
                }
                mRedpacketAllManager.addData(entity.getData());
            }
        } else if (mRoomId.equals(entity.getData().getRoom_id())) {
            if (entity.getData().getFuser() == null || TextUtils.isEmpty(entity.getData().getFuser().getUser_agent_category())) {
                addPublicChatData(
                        new HnRoomPublicChatBean.Builder()
                                .setItemType(HnRoomPublicChatBean.MSG_REDPACKET_OPEN)
                                .setContent(entity.getData().getContent())
                                .setRepacketId(entity.getData().getT_id())
                                .setRepacketType(LyRedpacketContents.Open_Can)
                                .setUserId(entity.getData().getFuser().getUser_id())
                                .setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname())
                                .setUserAvater(entity.getData().getFuser().getUser_avatar())
                                .setUserSex(entity.getData().getFuser().getUser_gender())
                                .setUserRichLv(entity.getData().getFuser().getUser_rich_level())
                                .setUserType(entity.getData().getUser_role_flg())
                                .setUserShowNew(entity.getData().getFuser().getUserShowNew())
                                .setGuardType(entity.getData().getUser_radio_guard_top_flg())
                                .setUserNumber(entity.getData().getFuser().getUser_number())
                                .setUserCharmLv(entity.getData().getFuser().getUser_charm_level())
                                .setUserNobilitySource(entity.getData().getFuser().getUser_nobility_source())
                                .setUser_agent_category(entity.getData().getUser_agent_category())
                                .build(), null
                );
            } else {
                addPublicChatData(
                        new HnRoomPublicChatBean.Builder()
                                .setItemType(HnRoomPublicChatBean.MSG_REDPACKET_OPEN)
                                .setContent(entity.getData().getContent())
                                .setRepacketId(entity.getData().getT_id())
                                .setRepacketType(LyRedpacketContents.Open_Can)
                                .setUserId(entity.getData().getFuser().getUser_id())
                                .setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname())
                                .setUserAvater(entity.getData().getFuser().getUser_avatar())
                                .setUserSex(entity.getData().getFuser().getUser_gender())
                                .setUserRichLv(entity.getData().getFuser().getUser_rich_level())
                                .setUserType(entity.getData().getUser_role_flg())
                                .setUserShowNew(entity.getData().getFuser().getUserShowNew())
                                .setGuardType(entity.getData().getUser_radio_guard_top_flg())
                                .setUserNumber(entity.getData().getFuser().getUser_number())
                                .setUserCharmLv(entity.getData().getFuser().getUser_charm_level())
                                .setUserNobilitySource(entity.getData().getFuser().getUser_nobility_source())
                                .setUser_agent_category(entity.getData().getFuser().getUser_agent_category())
                                .build(), null
                );
            }

        }
    }


    //#############################################   ########################################################
    private TransformersTip mRecommendRoomPop;
    private long mRecommendRoomTime = 0;


    private synchronized void showRecommendRoomPop(View view, boolean isLeft) {
        if (view == null) return;
        dismissRecommendRoomTip();
        if (mBannerRecommRoomData.size() < 1) return;
        mHandler.removeMessages(RECOMMEND_ROOM_DIALOG_DISMISS);
        mRecommendRoomPop = new TransformersTip(view, R.layout.pop_recommend_room) {
            public ConvenientBanner mBannerRoom;

            @Override
            protected void initView(View contentView) {
                mBannerRoom = contentView.findViewById(R.id.mBannerRoom);
                setRecommendRoomBanner(mBannerRoom);
            }
        }.setBgColor(Color.parseColor("#ffffffff")) // 设置背景色
//                .setShadowColor(Color.parseColor("#33000000")) // 设置阴影色
                .setArrowHeightDp(6) // 设置箭头高度
                .setRadiusDp(6) // 设置浮窗圆角半径
                .setTipGravity(isLeft ? TipGravity.TO_BOTTOM_ALIGN_START : TipGravity.TO_BOTTOM_ALIGN_END) // 设置浮窗相对于锚点控件展示的位置
                .setTipOffsetXDp(isLeft ? -10 : 10) // 设置浮窗在 x 轴的偏移量
                .setTipOffsetYDp(0) // 设置浮窗在 y 轴的偏移量
                .setArrowOffsetXDp(isLeft ? 32 : -32) // 设置箭头在 x 轴的偏移量
                .setArrowOffsetYDp(0) // 设置箭头在 y 轴的偏移量
                .setArrowGravity(isLeft ? TipGravity.TO_TOP_ALIGN_START : TipGravity.TO_TOP_ALIGN_END) // 设置浮窗相对于锚点控件展示的位置
                .setShadowSizeDp(6) // 设置阴影宽度
                .setBackgroundDimEnabled(false) // 设置是否允许浮窗的背景变暗
                .setDismissOnTouchOutside(true) // 设置点击浮窗外部时是否自动关闭浮窗
                .show(); // 显示浮窗

        mHandler.sendEmptyMessageDelayed(RECOMMEND_ROOM_DIALOG_DISMISS, mBannerRecommRoomData.size() == 1 ? 4000 : (((mBannerRecommRoomData.size()) * 2000) >= 30000 ? 28000 : ((mBannerRecommRoomData.size() + 1) * 2000)));
    }

    private void dismissRecommendRoomTip() {
        try {
            if (mRecommendRoomPop != null) {
                ((ConvenientBanner) mRecommendRoomPop.getContentView().findViewById(R.id.mBannerRoom)).stopTurning();
                mRecommendRoomPop.dismissTip();
                mRecommendRoomPop = null;
            }
        } catch (Exception e) {
        }
    }

    private synchronized void setRecommendRoomBanner(ConvenientBanner mBannerRoom) {
        if (mBannerRecommRoomData.size() < 2) {
            mBannerRoom.stopTurning();
        } else {
            mBannerRoom.startTurning();
        }
        mBannerRoom.setPages(new CBViewHolderCreator() {
            @Override
            public HnBannerRecomRoomHolderView createHolder(View itemView) {
                return new HnBannerRecomRoomHolderView(itemView);
            }

            @Override
            public int getLayoutId() {
                return R.layout.banner_layout_recommend_room;
            }
        }, mBannerRecommRoomData)
                .setOnItemClickListener(position -> {
                    if (getActivity() == null || position >= mBannerRecommRoomData.size()) return;
                    if (!TextUtils.isEmpty(mRoomId) && !mRoomId.equals(mBannerRecommRoomData.get(position).getRoom_id())) {
                        if (!meIsHost() && !isOnLive) {
                            HnRoomEnterActivity.luncher(mActivity, mBannerRecommRoomData.get(position).getRoom_id(), false, "", "");
                        } else {
                            HnToastUtils.showCenterToast("您当前正在直播哦~");
                        }
                    }
                });
    }

    private void getRecommendRoomUserId(String streamID) {
        if (!isVisibleToUser) return;
        if (mRoomBean != null && "Y".equals(mRoomBean.getTop_recommend_room_flg())
                && System.currentTimeMillis() - mRecommendRoomTime > 30000) {
            if (mSeatFragment != null) {
                mRecommendRoomTime = System.currentTimeMillis();
                HnRecomRoomViewEvent event = mSeatFragment.getRoomUserMicId(streamID);
                if (event != null) {
                    getRecommendRoom(event);
                }
            }
        }
    }

    private void getRecommendRoom(HnRecomRoomViewEvent event) {
        HnHashMap map = new HnHashMap();
        map.put("to_user_id", event.getUserId());
        OkGo.<HnRecommendRoomModel>post(NetConstant.setHttpUrl(HnUrl.USER_ORGANIZATION_USER_ROOM_LIST))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnRecommendRoomModel>() {
                    @Override
                    public void onRequestSuccess(HnRecommendRoomModel model, String response) {
                        if (getActivity() == null || model.getD() == null || model.getD().getList() == null || model.getD().getList().size() == 0)
                            return;
                        if (mBannerRecommRoomData == null)
                            mBannerRecommRoomData = new ArrayList<>();
                        mBannerRecommRoomData.clear();
                        mBannerRecommRoomData.addAll(model.getD().getList());
                        showRecommendRoomPop(event.getView(), event.isLeft());
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {

                    }
                });
    }

    //######################################################################################################################
    private TransformersTip mFreeGiftPacketPop;
    private boolean mFreeGiftPacketPopShow = false;

    private void dismissFreeGiftPacketTip() {
        try {
            if (mFreeGiftPacketPop != null) {
                mFreeGiftPacketPop.dismissTip();
                mFreeGiftPacketPop = null;
            }
        } catch (Exception e) {
        }
    }

    public void showFreeGiftPacketPop() {
        dismissFreeGiftPacketTip();
        mFreeGiftPacketPopShow = true;
        mFreeGiftPacketPop = new TransformersTip(mIvGift, R.layout.pop_free_gift_packet_hint) {

            @Override
            protected void initView(View contentView) {
            }
        }.setBgColor(Color.parseColor("#ffffffff")) // 设置背景色
//                .setShadowColor(Color.parseColor("#33000000")) // 设置阴影色
                .setArrowHeightDp(6) // 设置箭头高度
                .setRadiusDp(6) // 设置浮窗圆角半径
                .setTipGravity(TipGravity.TO_TOP_ALIGN_END) // 设置浮窗相对于锚点控件展示的位置
                .setTipOffsetXDp(10) // 设置浮窗在 x 轴的偏移量
                .setTipOffsetYDp(0) // 设置浮窗在 y 轴的偏移量
                .setArrowOffsetXDp(-16) // 设置箭头在 x 轴的偏移量
                .setArrowOffsetYDp(0) // 设置箭头在 y 轴的偏移量
                .setArrowGravity(ArrowGravity.TO_BOTTOM_ALIGN_END) // 设置浮窗相对于锚点控件展示的位置
                .setShadowSizeDp(6) // 设置阴影宽度
                .setBackgroundDimEnabled(false) // 设置是否允许浮窗的背景变暗
                .setDismissOnTouchOutside(true) // 设置点击浮窗外部时是否自动关闭浮窗
                .show(); // 显示浮窗
    }

    //###########################################  热度弹窗  ###########################################################################
    private TransformersTip mFreeGiftHotPop;

    private void dismissFreeGiftHotTip() {
        try {
            if (mFreeGiftHotPop != null) {
                mFreeGiftHotPop.dismissTip();
                mFreeGiftHotPop = null;
            }
        } catch (Exception e) {
        }
    }

    //###########################################  踩人弹窗  ###########################################################################
    private TransformersTip mInviteUserPop;

    private void dismissInviteUserTip() {
        try {
            if (mInviteUserPop != null) {
                mInviteUserPop.dismissTip();
                mInviteUserPop = null;
            }
        } catch (Exception e) {
        }
    }

    /**
     * -1   0   1
     *
     * @param view
     */
    private void showInviteUserPop(View view, int loction) {
        if (view == null) return;
        dismissInviteUserTip();
        mHandler.removeMessages(INVITE_USER_DIALOG_DISMISS);
        mInviteUserPop = new TransformersTip(view, R.layout.pop_invite_user_in_room) {

            @Override
            protected void initView(View contentView) {
            }
        }.setBgColor(ContextCompat.getColor(mActivity, R.color.main_color_theme)) // 设置背景色
//                .setShadowColor(Color.parseColor("#33000000")) // 设置阴影色
                .setArrowHeightDp(6) // 设置箭头高度
                .setRadiusDp(4) // 设置浮窗圆角半径
                .setTipGravity(loction == 0 ? TipGravity.TO_BOTTOM_CENTER : (loction == -1 ? TipGravity.TO_TOP_ALIGN_START : TipGravity.TO_TOP_ALIGN_END)) // 设置浮窗相对于锚点控件展示的位置
                .setTipOffsetXDp(0) // 设置浮窗在 x 轴的偏移量
                .setTipOffsetYDp(loction == 0 ? -10 : 6) // 设置浮窗在 y 轴的偏移量
                .setArrowOffsetXDp(loction == 0 ? 0 : (loction == -1 ? 16 : -16)) // 设置箭头在 x 轴的偏移量
                .setArrowOffsetYDp(0) // 设置箭头在 y 轴的偏移量
                .setArrowGravity(loction == 0 ? TipGravity.TO_TOP_CENTER : (loction == -1 ? TipGravity.TO_BOTTOM_ALIGN_START : TipGravity.TO_BOTTOM_ALIGN_END)) // 设置浮窗相对于锚点控件展示的位置
                .setShadowSizeDp(0) // 设置阴影宽度
                .setBackgroundDimEnabled(false) // 设置是否允许浮窗的背景变暗
                .setDismissOnTouchOutside(true) // 设置点击浮窗外部时是否自动关闭浮窗
                .show(); // 显示浮窗

        mHandler.sendEmptyMessageDelayed(INVITE_USER_DIALOG_DISMISS, 3000);

    }


    private synchronized void showMagicalGif(boolean isHost) {
        if (getActivity() == null) return;
        String url = null;
        if (isHost) {
            if (getIvMicHostMagical() == null || mHostMessage == null || TextUtils.isEmpty(mHostMessage.getUser_id())
                    || mHostMessage.getMagicalUrls().size() == 0) {
                return;
            }
            if (View.VISIBLE == getIvMicHostMagical().getVisibility()) {
                return;
            }
            url = mHostMessage.getMagicalUrls().get(0);
            if (mHostMessage.getMagicalUrls().size() > 0) {
                mHostMessage.getMagicalUrls().remove(0);
            }
        }
        if (TextUtils.isEmpty(url) || getActivity() == null) {
            return;
        }
        if (getIvMicHostMagical() == null) {
            return;
        }
        FrescoConfig.showGifOnce(getIvMicHostMagical(), url, new FrescoGifListener() {
            @Override
            public void onStart() {

            }

            @Override
            public void onStop() {
                if (getActivity() == null) return;
                if (isHost) {
                    if (getIvMicHostMagical() != null) {
                        getIvMicHostMagical().setVisibility(View.GONE);
                    }
                }
                if (mHostMessage == null || TextUtils.isEmpty(mHostMessage.getUser_id()) || mHostMessage.getMagicalUrls().size() == 0) {
                    return;
                }
                showMagicalGif(isHost);
            }
        });
    }

    //麦上是否有人
    private boolean isMicHaveUser() {
        if (mSeatFragment != null) {
            if (mSeatFragment.getMicSeatUserData() != null) {
                if (mSeatFragment.getMicSeatUserData().size() > 0) {
                    for (HnMicSeatVacancy vacancy : mSeatFragment.getMicSeatUserData()) {
                        if (vacancy.getSeat() != null) {
                            if (vacancy.getSeat().haveUser()) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    private void changeMicFragmentVisible() {
        if (mFrameMicSeat != null) {
            if (meIsHost()) {
                mFrameMicSeat.setVisibility(isOnLive ? View.VISIBLE : View.GONE);
            } else {
                boolean haveUser = isMicHaveUser();
                mFrameMicSeat.setVisibility(haveUser ? View.VISIBLE : View.GONE);
                if (haveUser) {
                    if (mSeatFragment == null) return;
                    if (mSeatFragment instanceof LiveNormalMicSeatFragment) {
                        ((LiveNormalMicSeatFragment) mSeatFragment).hideOtherMic();
                    }
                }
            }
        }
    }

    //房主在恰当的时机开麦
    public void hostShouldOpenMic() {
        if (mFrameMicSeat != null) {
            if (isOnLive) {
                //房主视角开播状态
                setMicMuteState(true, true);
                mFrameMicSeat.setVisibility(View.VISIBLE);
            } else {
                mFrameMicSeat.setVisibility(View.GONE);
            }
        }
    }

    //进入房间的时候麦上是否有人
    private void enterRoomMicHaveUser() {
        if (meIsHost()) {
//            hostShouldOpenMic();
            if (isOnLive) {
                //房主视角开播状态
                mFrameMicSeat.setVisibility(View.VISIBLE);
            } else {
                mFrameMicSeat.setVisibility(View.GONE);
            }
        } else {
            if (mRoomBean == null) return;
            if (mRoomBean.getRoom_seat() == null) return;
            if (mRoomBean.getRoom_seat().size() <= 0) return;
            for (TtEnterRoomMessageModel.DBean.RoomSeatBean bean : mRoomBean.getRoom_seat()) {
                if (TextUtils.isEmpty(bean.getUser_id())) continue;
                if (TextUtils.isEmpty(bean.getRoom_seat_number())) continue;
                if (!"0".equals(bean.getRoom_seat_number())) {
                    //不是主持麦
                    if (!"0".equals(bean.getUser_id())) {
                        //有人
                        if (mFrameMicSeat != null) {
                            if (isOnLive) {
                                mFrameMicSeat.setVisibility(View.VISIBLE);
                            } else {
                                mFrameMicSeat.setVisibility(View.GONE);
                            }
                        }
                        break;
                    } else {
                        if (mFrameMicSeat != null) {
                            if (mFrameMicSeat.getVisibility() == View.VISIBLE) {
                                mFrameMicSeat.setVisibility(View.GONE);
                            }
                        }
                    }
                }
            }
        }
    }

    IZegoEventHandler zegoEventHandler = new IZegoEventHandler() {
        @Override
        public void onRoomStateUpdate(String roomID, ZegoRoomState state, int errorCode, JSONObject extendedData) {
            /** 房间状态回调，在登录房间后，当房间状态发生变化（例如房间断开，认证失败等），SDK会通过该接口通知 */
            if (state == ZegoRoomState.CONNECTED) {
                //已连接
            } else if (state == ZegoRoomState.DISCONNECTED) {
                //未连接
            }
            if (1000002 == errorCode) {//未登录
                TtZegoInit.getInstance().setLoginRoom(mRoomId, mRoomBean.getRoom_sound_effect_level());
            } else if (1002001 == errorCode) {//登录了多个房间

            }

            HnWriteLogSDCard.writeLog("Zego--", "onRoomStateUpdate--" + roomID + ",---errorCode：" + errorCode + ",----state：" + state, null);

        }

        @Override
        public void onRemoteSoundLevelUpdate(HashMap<String, Float> soundLevels) {
            super.onRemoteSoundLevelUpdate(soundLevels);
            if (getActivity() == null || mActivity == null) return;
            int haveNum = 0;
            String pos = "-1";
            for (HashMap.Entry<String, Float> entry : soundLevels.entrySet()) {
                String streamid = entry.getKey();
                if (TextUtils.isEmpty(streamid)) continue;
                if (entry.getValue() >= 1) {
                    if (mHostMessage != null && (streamid.startsWith(mRoomId + "_" + mHostMessage.getUser_id())
                            || streamid.equals(mHostMessage.getUser_id()))) {
                        if (getMineSeatPosition() == 0) {
                            if (mPortraitAnimator != null && MINE_MIC_OPEN && mActivity.mActivityOnResume)
                                mPortraitAnimator.startAnimation();
                        } else {
                            if (mPortraitAnimator != null && mActivity.mActivityOnResume)
                                mPortraitAnimator.startAnimation();
                        }
                        continue;
                    } else {
                        if (haveNum < 2) {
                            pos = streamid;
                        }
                        haveNum++;
                        setAudioVolumeItemState(streamid);
                    }
                }
            }
            if (haveNum < 2 && !"-1".equals(pos)) {
                getRecommendRoomUserId(pos);
            }

        }

        @Override
        public void onCapturedSoundLevelUpdate(float soundLevel) {
            super.onCapturedSoundLevelUpdate(soundLevel);
            if (getActivity() == null || mActivity == null) return;
            if (soundLevel >= 1)
                if (mHostMessage != null &&
                        mMyStreamId.startsWith(mRoomId + "_" + mHostMessage.getUser_id())
                        || mMyStreamId.equals(mHostMessage.getUser_id())) {
                    if (getMineSeatPosition() == 0) {
                        if (mPortraitAnimator != null && mActivity.mActivityOnResume && MINE_MIC_OPEN) {

                        }
                        mPortraitAnimator.startAnimation();
                    } else {
                        if (mPortraitAnimator != null && mActivity.mActivityOnResume)
                            mPortraitAnimator.startAnimation();
                    }
                } else {
                    setAudioVolumeItemState(mMyStreamId);
                }
        }

        @Override
        public void onPublisherStateUpdate(String streamID, ZegoPublisherState state, int errorCode, JSONObject extendedData) {
            super.onPublisherStateUpdate(streamID, state, errorCode, extendedData);
            HnWriteLogSDCard.writeLog(TAG, "onPublisherStateUpdate：" + streamID + "，---errorCode：" + errorCode);

            if (0 == errorCode) {

            } else if (1000002 == errorCode) {
                TtZegoInit.getInstance().setLoginRoom(mRoomId, mRoomBean.getRoom_sound_effect_level());
            } else {
                if (mRestartPublishStreamNum > 3) {
                    HnToastUtils.showBottomToast("上麦失败，请联系客服：" + errorCode);
                    HnWriteLogSDCard.writeLog(TAG, "onPublisherStateUpdate：上麦失败，请联系客服：" + errorCode);
                    mRoomBiz.setLeaveMicSeat(mRoomId, -1);
                } else {
                    mRestartPublishStreamNum++;
                }
            }
        }
    };

    private final static String TAG = LiveRoomFragment.class.getSimpleName();

    //----------------------------- PK ---------------------------------
    private HnLiveRoomPkNowFragment mPkFragment;
    private String mRoomPkId;//当前正在PK的ID
    private int mRoomPkInviteNum = 0;//邀请的数量

    /**
     * 开始PK
     */
    private void startPkMessage(HnRoomImPkEntity.DataBean benn) {
        mRoomPkId = benn.getRoom_pk_id();
        if (mPkFragment == null) {
            removeAllCommonChildView();
            mPkFragment = HnLiveRoomPkNowFragment.newInstence(
                    benn, mHostMessage, mRoomId,
                    mRoomBean.getRoom_owner_info() == null ? "" : mRoomBean.getRoom_owner_info().getUser_nickname(),
                    mRoomBean.getRoom_owner_info() == null ? "" : mRoomBean.getRoom_owner_info().getUser_avatar(),
                    isOnLive());
            HnLogUtils.e("", "个播房：开始PK");
            getChildFragmentManager().beginTransaction().replace(R.id.flPkAndTopic, mPkFragment, TAG_PK).commitAllowingStateLoss();
            resetViewParams();
        } else {
            mPkFragment.setMessage(benn);
        }
        if (flPkAndTopic.getVisibility() != View.VISIBLE) {
            flPkAndTopic.setVisibility(View.VISIBLE);
            resetViewParams();
            if (!"N".equals(benn.getPk_voice_flg())) {
                TtZegoInit.getInstance().setLoginMultiRoom(benn.getPk_room_id());
            }
        }
        if (mPkFragment != null) {
            //红
            mPkFragment.showUnLiveView(true, !isOnLive());
            //蓝
            mPkFragment.showUnLiveView(false, "N".equals(benn.getPk_live_status()));
        }
    }

    /**
     * 同意PK
     */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void agreePkInvite(HnAcceptPkInviteModel model) {
        startPkMessage(model.getD());
    }

    private void showPkInviteDialog() {
        if (getMineMicSeatPosition() != 0) {
            return;
        }
        mRoomPkInviteNum = 0;
        if (checkPkAndTopicStatus() == STATUS_HAVE_PK) {
            HnToastUtils.showCenterToast(R.string.now_in_pk_please_finish_this_pk);
            return;
        }
        HnLiveRoomPkDialog
                .newInstance(true, mRoomId)
                .show(getFragmentManager(), "pkDialogShow");
    }

    private int checkPkAndTopicStatus() {
        if (flPkAndTopic == null || flPkAndTopic.getVisibility() == View.GONE) {
            HnLogUtils.e("", "个播房：checkPkAndTopicStatus：aaa" + STATUS_BOTH_NO_HAVE);
            return STATUS_BOTH_NO_HAVE;
        }
        if (mPkFragment != null) {
            HnLogUtils.e("", "个播房：checkPkAndTopicStatus：" + STATUS_HAVE_PK);
            return STATUS_HAVE_PK;
        } else if (flPkAndTopic.getChildCount() <= 0) {
            HnLogUtils.e("", "个播房：checkPkAndTopicStatus：" + STATUS_BOTH_NO_HAVE);
            return STATUS_BOTH_NO_HAVE;
        } else if (flPkAndTopic.getChildAt(0).getId() == R.id.llTopicCardRoot) {
            HnLogUtils.e("", "个播房：checkPkAndTopicStatus：" + STATUS_HAVE_TOPIC);
            return STATUS_HAVE_TOPIC;
        } else {
            HnLogUtils.e("", "个播房：checkPkAndTopicStatus：bbb" + STATUS_BOTH_NO_HAVE);
            return STATUS_BOTH_NO_HAVE;
        }
    }

    private synchronized void updateBroadCastData(HnBroadCastModel model, String server_time) {
        if (HnAppConfigUtil.isMarket()) return;
        if (model == null || TextUtils.isEmpty(model.getUser_id()) || TextUtils.isEmpty(server_time))
            return;
        try {
            long send_time = Long.parseLong(model.getSend_time());//发送时间
            long ser_time = Long.parseLong(server_time);//当前服务器时间
            if (ser_time >= send_time + Long.parseLong(model.getDuration())) {
                return;
            }
            if (mRoomBroadCastFragment == null) {
                mRoomBroadCastFragment = HnRoomBroadCastFragment.Companion.newInstance(model, ser_time);
                mRoomBroadCastFragment.setLiveHost(isOnLive && getMineMicSeatPosition() == 0);
                getChildFragmentManager()
                        .beginTransaction()
                        .replace(R.id.flBroadCast, mRoomBroadCastFragment, TAG_BROADCAST)
                        .commitAllowingStateLoss();
            } else {
                mRoomBroadCastFragment.updateData(model, ser_time);
            }
            mRoomBroadCastFragment.setMCurrentRoomId(mRoomId);
            flBroadCast.setVisibility(View.VISIBLE);
            resetViewParams();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void resetMarginTop(int topHeight) {
        if (mKeyBoardLayout == null) return;
        mKeyBoardLayout.setPadding(0, topHeight, 0, 0);
        if (mIvShareMusic != null) {
            mIvShareMusic.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                @Override
                public void onGlobalLayout() {
                    int location[] = new int[2];
                    mIvShareMusic.getLocationOnScreen(location);
                    HnGuideModel model = new HnGuideModel(HnGuideModel.GUIDE_2, location, mIvShareMusic.getHeight(), mIvShareMusic.getWidth());
                    EventBus.getDefault().post(new HnGuideEventBusBean(model));
                    mIvShareMusic.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            });
        }
        if (getRoomGiftLayout() != null) {
            getRoomGiftLayout().setTopHeight(topHeight);
        }
        if (mGiftRoomManager == null && getRoomGiftLayout() != null) {
            mGiftRoomManager = new TtRoomGiftManager(getRoomGiftLayout(), mActivity, true, true);
        }


//        if (mSeatFragment != null){
//            ((LiveNormalMicSeatFragment)mSeatFragment).updateMicLocation(topHeight);
//        }
    }

    private void startRelationAnim(HnRoomIntimacyRelationModel model) {
        if (mFlRelationRoom == null || model == null || mActivity == null) {
            return;
        }
        if (mRelationManager == null) {
            mRelationManager = new HnRoomRelationManager(mActivity, mFlRelationRoom);
        }
        mRelationManager.addAnim(model);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void roomMsgForbiddenAdd(RoomMsgSendModel model) {
        if (model == null || model.getBean() == null) {
            return;
        }
        addPublicChatData(model.getBean());
    }


    public void onLotsMessage(HnRoomImMsgEntity entity){
        if (entity.getData().getFuser() == null || TextUtils.isEmpty(entity.getData().getFuser().getUser_agent_category())) {
            addPublicChatData(
                    new HnRoomPublicChatBean.Builder()
                            .setItemType(HnRoomPublicChatBean.MSG_ROOM_LOTS)
                            .setContent(entity.getType() + "#" + entity.getData().getInfo())
                            .setLuck(true)
                            .setUserId(entity.getData().getFuser().getUser_id())
                            .setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname())
                            .setUserAvater(entity.getData().getFuser().getUser_avatar())
                            .setUserTitleSource(entity.getData().getFuser().getUser_title_source())
                            .setUserSex(entity.getData().getFuser().getUser_gender())
                            .setUserRichLv(entity.getData().getFuser().getUser_rich_level())
                            .setUserType(entity.getData().getUser_role_flg())
                            .setUserShowNew(entity.getData().getFuser().getUserShowNew())
                            .setGuardType(entity.getData().getUser_radio_guard_top_flg())
                            .setUserNumber(entity.getData().getFuser().getUser_number())
                            .setUserCharmLv(entity.getData().getFuser().getUser_charm_level())
                            .setUserNobilitySource(entity.getData().getFuser().getUser_nobility_source())
                            .setFans_group_user_level(entity.getData().getFuser().getFans_group_user_level())
                            .setFans_group_name(entity.getData().getFuser().getFans_group_name())
                            .setUser_agent_category(entity.getData().getUser_agent_category())
                            .setIs_last_month_super_user(entity.getData().getFuser().getIs_last_month_super_user())
                            .build(), null
            );
        } else {
            addPublicChatData(
                    new HnRoomPublicChatBean.Builder()
                            .setItemType(HnRoomPublicChatBean.MSG_ROOM_LOTS)
                            .setContent(entity.getType() + "#" + entity.getData().getInfo())
                            .setLuck(true)
                            .setUserId(entity.getData().getFuser().getUser_id())
                            .setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname())
                            .setUserAvater(entity.getData().getFuser().getUser_avatar())
                            .setUserTitleSource(entity.getData().getFuser().getUser_title_source())
                            .setUserSex(entity.getData().getFuser().getUser_gender())
                            .setUserRichLv(entity.getData().getFuser().getUser_rich_level())
                            .setUserType(entity.getData().getUser_role_flg())
                            .setUserShowNew(entity.getData().getFuser().getUserShowNew())
                            .setGuardType(entity.getData().getUser_radio_guard_top_flg())
                            .setUserNumber(entity.getData().getFuser().getUser_number())
                            .setUserCharmLv(entity.getData().getFuser().getUser_charm_level())
                            .setUserNobilitySource(entity.getData().getFuser().getUser_nobility_source())
                            .setFans_group_user_level(entity.getData().getFuser().getFans_group_user_level())
                            .setFans_group_name(entity.getData().getFuser().getFans_group_name())
                            .setUser_agent_category(entity.getData().getFuser().getUser_agent_category())
                            .setIs_last_month_super_user(entity.getData().getFuser().getIs_last_month_super_user())
                            .build(), null
            );
        }
    }



}
