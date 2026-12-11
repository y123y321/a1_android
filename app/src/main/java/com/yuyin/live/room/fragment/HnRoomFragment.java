package com.yuyin.live.room.fragment;

import com.hn.library.utils.HnColorfulNicknameUtil;

import com.hn.library.utils.RoomPerformanceTrace;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.coorchice.library.SuperTextView;
import com.example.redpacketlibrary.activity.LyRedpacketDetailActivity;
import com.example.redpacketlibrary.bean.LyOpenModel;
import com.example.redpacketlibrary.dialog.LyRedpacketOpenDialog;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.hn.library.RoutePath;
import com.hn.library.Router;
import com.hn.library.banner.convenientbanner.ConvenientBanner;
import com.hn.library.banner.convenientbanner.holder.CBViewHolderCreator;
import com.hn.library.banner.mzbanner.holder.MZViewHolder;
import com.hn.library.base.BaseFragment;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.LyRedpacketContents;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.dialog.TxBaseDialogCallBack;
import com.hn.library.dialogDismissLis.HnOnDialogDismissBean;
import com.hn.library.dialogDismissLis.HnOnDialogDismissListener;
import com.hn.library.ext.ExtKt;
import com.hn.library.ext.SVGALoadUtilKt;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoGifListener;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.im.TCChatRoomMgr;
import com.hn.library.livedatabus.BusConstant;
import com.hn.library.livedatabus.LiveDataBus;
import com.hn.library.network.HnNetworkUtils;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.permission.RuntimeRationale;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.recycler.HnSpacesLinearDecoration;
import com.hn.library.svga.SVGAUtilKt;
import com.hn.library.tab.CommonTabLayout;
import com.hn.library.tab.entity.TabEntity;
import com.hn.library.tab.listener.CustomTabEntity;
import com.hn.library.tab.listener.OnTabSelectListener;
import com.hn.library.userguide.newbieguide.NewbieGuide;
import com.hn.library.userguide.newbieguide.core.Controller;
import com.hn.library.userguide.newbieguide.listener.OnLayoutInflatedListener;
import com.hn.library.userguide.newbieguide.model.GuideHighLight;
import com.hn.library.userguide.newbieguide.model.GuidePage;
import com.hn.library.utils.HnDateUtils;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnSystemUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.utils.ViewColor;
import com.hn.library.utils.checkEmulator.HnEmulatorCheckUtil;
import com.hn.library.view.HnHeadWearContainerView;
import com.hn.library.view.edit.HnSkinTextView;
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
import com.reslibrarytwo.event.SpaceTravelGiftNotice;
import com.reslibrarytwo.model.HnBroadCastCurrentModel;
import com.reslibrarytwo.model.HnBroadCastModel;
import com.reslibrarytwo.model.HnMessageListDataModel;
import com.reslibrarytwo.model.HnRecommendRoomModel;
import com.reslibrarytwo.model.HnRoomActivityBannerModel;
import com.reslibrarytwo.model.HnRoomCamptionModel;
import com.reslibrarytwo.model.HnRoomCamptionNotiyModel;
import com.reslibrarytwo.model.HnRoomChatRecordModel;
import com.reslibrarytwo.model.HnRoomIntimacyRelationModel;
import com.reslibrarytwo.model.HnRoomMicTimerModel;
import com.reslibrarytwo.model.HnRoomMsgModel;
import com.reslibrarytwo.model.HnRoomOrderSkillModel;
import com.reslibrarytwo.model.HnRoomPubMsgModle;
import com.reslibrarytwo.model.HnStringModel;
import com.reslibrarytwo.model.TtUserMessageDialogModel;
import com.tencent.imsdk.v2.V2TIMMessage;
import com.videolibrary.manager.HnEmojiDownManager;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.runtime.Permission;
import com.yeyinglove.cheng.extra.SceneDelegateWrapper;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnBroadCastBiz;
import com.yuyin.live.biz.HnNuggetBiz;
import com.yuyin.live.biz.HnRoomBiz;
import com.yuyin.live.live.dialog.pk.HnLiveRoomPkResultDialog;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.TtZegoInit;
import com.yuyin.live.room.activity.HnRoomActivity;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.room.activity.HnRoomGiftActivity;
import com.yuyin.live.room.activity.HnRoomGuardRankActivity;
import com.yuyin.live.room.activity.HnRoomNoticeSetActivity;
import com.yuyin.live.room.activity.HnRoomOnlineUserActivity;
import com.yuyin.live.room.activity.HnRoomPattedRuleActivity;
import com.yuyin.live.room.adapter.HnRoomPublicChatAdapter;
import com.yuyin.live.room.dialog.BidingRoomApplyDialog;
import com.yuyin.live.room.dialog.BidingRoomRelationDialog;
import com.yuyin.live.room.dialog.BidingRoomResultDialog;
import com.yuyin.live.room.dialog.HnRoomBlindFailDialog;
import com.yuyin.live.room.dialog.HnRoomCamptionDialog;
import com.yuyin.live.room.dialog.HnRoomFirstCardDialog;
import com.yuyin.live.room.dialog.HnRoomGuideDialog;
import com.yuyin.live.room.dialog.HnRoomMoreFunDialog;
import com.yuyin.live.room.dialog.HnRoomNoticePop;
import com.yuyin.live.room.dialog.MoonDropDialog;
import com.yuyin.live.room.dialog.HnRoomPattedGXResultDialog;
import com.yuyin.live.room.dialog.HnRoomPattedGXSetDialog;
import com.yuyin.live.room.dialog.HnRoomPattedGXShowDialog;
import com.yuyin.live.room.dialog.HnRoomSoundEffectDialog;
import com.yuyin.live.room.dialog.HnRoomSuperHintInputDialog;
import com.yuyin.live.room.dialog.HnRoomUserMsgDialog;
import com.yuyin.live.room.dialog.HnRoomVolDialog;
import com.yuyin.live.room.dialog.mic.HnRoomHostMicOperateDialog;
import com.yuyin.live.room.dialog.mic.HnRoomInviteSeatDialog;
import com.yuyin.live.room.dialog.mic.HnRoomMicEmojiDialog;
import com.yuyin.live.room.dialog.mic.HnRoomMicOperateDialog;
import com.yuyin.live.room.dialog.mic.HnRoomMicRankAdminDialog;
import com.yuyin.live.room.dialog.mic.HnRoomMicRankUserDialog;
import com.yuyin.live.room.dialog.mic.HnRoomMicTimerDialog;
import com.yuyin.live.room.dialog.msg.HnRoomMsgChatDialog;
import com.yuyin.live.room.dialog.msg.HnRoomMsgListDialog;
import com.yuyin.live.room.dialog.order.HnRoomOrderBossApplyMicDialog;
import com.yuyin.live.room.dialog.order.HnRoomOrderBossApplyOrDownDialog;
import com.yuyin.live.room.dialog.order.HnRoomOrderInputMessageDialog;
import com.yuyin.live.room.dialog.order.HnRoomOrderPlayUserApplyOrDownDialog;
import com.yuyin.live.room.dialog.pk.HnRoomPkDialog;
import com.yuyin.live.room.dialog.pk.HnRoomPkRewardDialog;
import com.yuyin.live.room.dialog.radio.HnRoomGuardSuccessDialog;
import com.yuyin.live.room.dialog.radio.HnRoomRadioGuardBuyDialog;
import com.yuyin.live.room.dialog.radio.HnRoomRadioGuardMicDialog;
import com.yuyin.live.room.dialog.roomhotrank.HnRoomFreeGiftRankDialog;
import com.yuyin.live.room.dialog.team.HnRoomTeamApplyMicDialog;
import com.yuyin.live.room.dialog.team.HnRoomTeamDogfallDialog;
import com.yuyin.live.room.dialog.team.HnRoomTeamWinDialog;
import com.yuyin.live.room.entity.BidingMsgBean;
import com.yuyin.live.room.entity.HnBlindAnimBean;
import com.yuyin.live.room.entity.HnMicSeatLocationEntity;
import com.yuyin.live.room.entity.HnMicSeatVacancy;
import com.yuyin.live.room.entity.HnRoomGameRewardBean;
import com.yuyin.live.room.entity.HnRoomImGiftMsgEntity;
import com.yuyin.live.room.entity.HnRoomImMsgEntity;
import com.yuyin.live.room.entity.HnRoomImPkEntity;
import com.yuyin.live.room.entity.HnRoomNotifyBean;
import com.yuyin.live.room.entity.HnRoomPublicChatBean;
import com.yuyin.live.room.entity.HnRoomTurntableRewardBean;
import com.yuyin.live.room.entity.TtSmallRoomGiftBean;
import com.yuyin.live.room.fragment.micseat.BidingViewBinding;
import com.yuyin.live.room.fragment.micseat.BidingViewClickListener;
import com.yuyin.live.room.fragment.micseat.HnBaseMicSeatFragment;
import com.yuyin.live.room.fragment.micseat.HnBidingSeatFragment;
import com.yuyin.live.room.fragment.micseat.HnBlindDateMicSeatFragment;
import com.yuyin.live.room.fragment.micseat.HnCircleMicSeatFragment;
import com.yuyin.live.room.fragment.micseat.HnMicSeatController;
import com.yuyin.live.room.fragment.micseat.HnNormalMicSeatFragment;
import com.yuyin.live.room.fragment.micseat.HnOrderMicSeatFragment;
import com.yuyin.live.room.fragment.micseat.HnPattedMicSeatFragment;
import com.yuyin.live.room.fragment.micseat.HnRadioMicSeatFragment;
import com.yuyin.live.room.fragment.micseat.HnTeamMicSeatFragment;
import com.yuyin.live.room.fragment.pk.HnPkNowFragment;
import com.yuyin.live.room.game.DragonGiftNotice;
import com.yuyin.live.room.game.cattle.HnCattlePushModel;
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
import com.yuyin.live.room.model.BidingRoomConfigModel;
import com.yuyin.live.room.model.BidingSet;
import com.yuyin.live.room.model.HnAcceptPkInviteModel;
import com.yuyin.live.room.model.HnRoomEnterInfoModel;
import com.yuyin.live.room.model.HnFragmentCollectBoostMessage;
import com.yuyin.live.room.model.HnFragmentCollectDropMessage;
import com.yuyin.live.room.model.HnRoomPattedGxInfoModel;
import com.yuyin.live.room.model.HnRoomPattedGxResultModel;
import com.yuyin.live.room.model.HnRoomPattedValueBean;
import com.yuyin.live.room.model.HnRoomSudGameEvent;
import com.yuyin.live.room.model.HnSeatOperationModel;
import com.yuyin.live.room.model.RoomMsgSendModel;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;
import com.yuyin.live.room.model.TtRoomMicOperateModel;
import com.yuyin.live.room.model.TtRoomSendMessageModel;
import com.yuyin.live.room.model.pk.HnRoomGameDetailtModel;
import com.yuyin.live.room.model.pk.HnRoomPkRewardModel;
import com.yuyin.live.room.music.HnMusicPlayBus;
import com.yuyin.live.room.music.util.ZegoMusicPlayCallback;
import com.yuyin.live.room.music.util.ZegoMusicPlayer;
import com.yuyin.live.room.music.util.ZegoResultCode;
import com.yuyin.live.room.utils.HnRoomMessageBuffer;
import com.yuyin.live.room.utils.RoomGiftMessageParser;
import com.yuyin.live.room.utils.RoomImMessageDispatcher;
import com.yuyin.live.room.utils.HnRoomPublicChatUtils;
import com.yuyin.live.room.utils.OnBufferMessagePollListener;
import com.yuyin.live.room.utils.TtRoomJoinGroupUtil;
import com.yuyin.live.room.view.HnSpeakHaloAnimator;
import com.yuyin.live.room.view.MoonDropEntryView;
import com.yuyin.live.room.view.RoomGiftLayout;
import com.yuyin.live.ui.account.HnFirstRechargeActivityController;
import com.yuyin.live.ui.gift.anim.GiftAnimationControl;
import com.yuyin.live.ui.gift.anim.GiftFrameLayout;
import com.yuyin.live.ui.gift.anim.GiftModel;
import com.yuyin.live.ui.gift.anim.box.AnimMessage;
import com.yuyin.live.ui.gift.anim.box.LPAnimationManager;
import com.yuyin.live.ui.gift.biganim.HnBigGiftBean;
import com.yuyin.live.ui.gift.biganim.scrawl.GraffitiPosition;
import com.yuyin.live.ui.gift.dialog.HnGiftDialog;
import com.yuyin.live.ui.inputdialog.HnInputTextDialog;
import com.yuyin.live.ui.inputdialog.HnOnInputTextSendListener;
import com.yuyin.live.ui.music.dialog.HnMusicHomeDialog;
import com.yuyin.live.ui.setting.activity.HnRealNameActivity;
import com.yuyin.live.ui.setting.activity.HnRealNameStateActivity;
import com.yuyin.live.ui.skillauth.activity.HnSkillAuthChooseSkillActivity;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.ui.web.HnWebDialog;
import com.yuyin.live.utils.CommonUtil;
import com.yuyin.live.utils.QuickStartGameViewModel;
import com.yuyin.live.widget.HnBannerRecomRoomHolderView;
import com.yuyin.live.widget.HnBannerRoomHolderView;
import com.yuyin.live.widget.HnPileView;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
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
import im.zego.zegoexpress.constants.ZegoPlayerState;
import im.zego.zegoexpress.constants.ZegoPublisherState;
import im.zego.zegoexpress.constants.ZegoRoomState;
import im.zego.zegoexpress.constants.ZegoUpdateType;
import im.zego.zegoexpress.entity.ZegoStream;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import pl.droidsonroids.gif.GifDrawable;
import com.hn.library.fresco.SizedGifDrawable;
import com.opensource.svgaplayer.utils.AnimationTargetSize;
import pl.droidsonroids.gif.GifImageView;
import tech.sud.mgp.SudMGPWrapper.state.SudMGPMGState;
import tech.sud.mgp.SudMGPWrapper.utils.ISudFSMStateHandleUtils;
import tech.sud.mgp.core.ISudFSMStateHandle;

/**
 * 房间
 */

public class HnRoomFragment extends BaseFragment implements BaseRequestStateListener, TCChatRoomMgr.TCChatRoomListener, HnMicSeatController, ZegoMusicPlayCallback {
    private final int CANCLE_HOST_COUNTDOWN_TIMER = 0x0010021;//清除主持定时
    private final int COLLECT_ROOM_HINT = 0x0010022;//收藏房间提示
    private final int CANCLE_BOSS_COUNTDOWN_TIMER = 0x0010024;//清除Boss定时
    private final int RECOMMEND_ROOM_DIALOG_DISMISS = 0x0010025;//取消推荐弹窗
    private final int ROOM_SHOW_NOTICE_POP_AUTO = 0x0010026;//自动弹出公告
    private final int ROOM_TO_SEAT_AUTO = 0x0010027;//自动显示引导上麦
    private final int FREE_GIFT_RANK_HOT_RESULT = 0x0010028;//热度结算弹窗消失
    private final int INVITE_USER_DIALOG_DISMISS = 0x0010029;//取消踩人弹窗

    private int COLLECT_ROOM_HINT_NUM = 0;

    @BindView(R.id.mSVGARoomHostBg)
    SVGAImageView mSVGARoomHostBg;

    @BindView(R.id.view123456)
    View view123;

    @BindView(R.id.msgTab)
    CommonTabLayout msgTab;


    @BindView(R.id.rlRoot)
    RelativeLayout rlRoot;
    @BindView(R.id.mKeyBoardLayout)
    RelativeLayout mKeyBoardLayout;
    @BindView(R.id.mIvNoticeTitle)
    TextView mIvNoticeTitle;
    @BindView(R.id.moonDropEntry)
    MoonDropEntryView moonDropEntry;

    @BindView(R.id.mIvMic)
    ImageView mIvMic;
    @BindView(R.id.mIvPrivateMsg)
    ImageView mIvPrivateMsg;
    @BindView(R.id.mIvGift)
    FrescoImageView mIvGift;
    @BindView(R.id.mIvMicHostEmoji)
    GifImageView mIvMicHostEmoji;
    @BindView(R.id.mIvHost)
    FrescoImageView mIvHost;
    @BindView(R.id.mIvMicHostMagical)
    FrescoImageView mIvMicHostMagical;
    @BindView(R.id.mTvName)
    TextView mTvName;


    @BindView(R.id.mFrameMicSeat)
    FrameLayout mFrameMicSeat;
    @BindView(R.id.mRecyclerMsg)
    RecyclerView mRecyclerMsg;

    @BindView(R.id.mIvCloseHostMic)
    ImageView mIvCloseHostMic;
    @BindView(R.id.mIvHeadWear)
    HnHeadWearContainerView mIvHeadWear;
    @BindView(R.id.mTvHostTimeCount)
    TextView mTvHostTimeCount;
    @BindView(R.id.mTvHostHeart)
    TextView mTvHostHeart;

    @BindView(R.id.mLlHostHeart)
    LinearLayout mLlHostHeart;

    @BindView(R.id.mTvHostType)
    SuperTextView mTvHostType;
    //进入房间动画

    @BindView(R.id.mFlEnterRoom)
    FrameLayout mFlEnterRoom;
    /**
     * 赠送礼物动画
     */
    @BindView(R.id.mRoomGiftLayout)
    RoomGiftLayout mRoomGiftLayout;

    @BindView(R.id.mIvShareMusic)
    TextView mIvShareMusic;
    @BindView(R.id.mRbHintNewMsg)
    RoundButton mRbHintNewMsg;

    @BindView(R.id.mBannerActivity)
    ConvenientBanner mBannerActivity;

    @BindView(R.id.mViewChat)
    View mViewChat;
    @BindView(R.id.mSVGASpeak)
    SVGAImageView mSVGASpeak;
    @BindView(R.id.mFlKninghtood)
    FrameLayout mFlKninghtood;
    @BindView(R.id.mIvBossNeed)
    TextView mIvBossNeed;

    @BindView(R.id.mRlGoMic)
    LinearLayout mRlGoMic;
    @BindView(R.id.mTvGoMicUserNum)
    TextView mTvGoMicUserNum;
    @BindView(R.id.mTvGoMic)
    TextView mTvGoMic;

    @BindView(R.id.mRlBossOrder)
    LinearLayout mRlBossOrder;
    @BindView(R.id.mTvBossUserNum)
    TextView mTvBossUserNum;
    @BindView(R.id.mTvGoBossMic)
    TextView mTvGoBossMic;

    //老板位
    @BindView(R.id.mSVGABossSpeak)
    SVGAImageView mSVGABossSpeak;
    @BindView(R.id.mIvBossHead)
    FrescoImageView mIvBossHead;
    @BindView(R.id.mIvBossMicMagical)
    FrescoImageView mIvBossMicMagical;
    @BindView(R.id.mRlBossSeat)
    RelativeLayout mRlBossSeat;
    @BindView(R.id.mIvBossHeadWear)
    HnHeadWearContainerView mIvBossHeadWear;
    @BindView(R.id.mTvBossTimeCount)
    TextView mTvBossTimeCount;
    @BindView(R.id.mTvBossType)
    SuperTextView mTvBossType;
    @BindView(R.id.mIvBossMicEmoji)
    GifImageView mIvBossMicEmoji;
    @BindView(R.id.mIvBossCloseMic)
    ImageView mIvBossCloseMic;
    @BindView(R.id.mTvBossMicName)
    TextView mTvBossMicName;
    @BindView(R.id.mIvGruadRank)
    TextView mIvGruadRank;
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

    //房间冠名
    @BindView(R.id.mIvComption)
    FrescoImageView mIvComption;
    @BindView(R.id.mIvComptionWear)
    ImageView mIvComptionWear;
    @BindView(R.id.tvNoCamption)
    TextView tvNoCamption;

    @BindView(R.id.mIvMore)
    ImageView mIvMore;

    @BindView(R.id.flPk)
    FrameLayout mFramePk;

    @BindView(R.id.mIvPkInvite)
    FrescoImageView mIvPkInvite;
    @BindView(R.id.mTvPkInviteNum)
    TextView mTvPkInviteNum;
    @BindView(R.id.mRlSeatAndChat)
    RelativeLayout mRlSeatAndChat;

    @BindView(R.id.tvRoomHotValue)
    TextView tvRoomHotValue;
    @BindView(R.id.ivEmotion)
    ImageView ivEmotion;

    @BindView(R.id.mIvPublicChat)
    TextView mIvPublicChat;
    @BindView(R.id.ivGameEnter)
    ImageView ivGameEnter;
    @BindView(R.id.ivFirstRechargeActivityEntry)
    ImageView mIvFirstRechargeActivityEntry;
    @BindView(R.id.ivQuickStartGameEnter)
    TextView ivQuickStartGameEnter;
    @BindView(R.id.flQuickStartGame)
    FrameLayout flQuickStartGame;
    @BindView(R.id.flQuickStartGameContent)
    FrameLayout flQuickStartGameContent;
    @BindView(R.id.tvQuickStartGameClose)
    TextView tvQuickStartGameClose;
    @BindView(R.id.tvQuickStartGameLoading)
    TextView tvQuickStartGameLoading;


    @BindView(R.id.mRlBidingStep)
    View mRlBidingStep;
    @BindView(R.id.bidingRoomSpace)
    View bidingRoomSpace;
    @BindView(R.id.mLlCamption)
    LinearLayout mLlCamption;
    @BindView(R.id.mTvRoomPattedRule)
    TextView mTvRoomPattedRule;
    @BindView(R.id.mRlPattedStep)
    RelativeLayout mRlPattedStep;
    @BindView(R.id.mTvPattedStep1)
    TextView mTvPattedStep1;
    @BindView(R.id.mTvPattedStep2)
    TextView mTvPattedStep2;
    @BindView(R.id.mTvPattedStepNow2)
    TextView mTvPattedStepNow2;
    @BindView(R.id.mTvPattedStep3)
    TextView mTvPattedStep3;
    @BindView(R.id.mTvPattedTime)
    TextView mTvPattedTime;
    @BindView(R.id.mIvPattedTimeUser)
    TextView mIvPattedTimeUser;
    @BindView(R.id.mRlPattedTime)
    LinearLayout mRlPattedTime;
    @BindView(R.id.mIvPattedStart)
    ImageView mIvPattedStart;
    @BindView(R.id.mIvAddPattedTime)
    ImageView mIvAddPattedTime;
    @BindView(R.id.mIvSetPattedFinish)
    ImageView mIvSetPattedFinish;
    @BindView(R.id.mIvSetPattedGx2)
    ImageView mIvSetPattedGx2;
    @BindView(R.id.mIvPattedPro1)
    ImageView mIvPattedPro1;
    @BindView(R.id.mIvPattedPro2)
    ImageView mIvPattedPro2;

    private CountDownTimer mHostCountDownTimer, mBossCountDownTimer, mRedpacketCountDownTimer, mPattedCountDownTimer;
    private HnFirstRechargeActivityController mFirstRechargeActivityController;

    private ObjectAnimator mEggAnimation;
    private int[] mHostLocation;
    private int[] mBossLocation;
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
    /**
     * 说话动效
     */
    private HnSpeakHaloAnimator mPortraitAnimator, mPortraitBossAnimator;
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
    private boolean MINE_MIC_SERVER_OPEN = true;

    /**
     * 房间ID
     */
    private String mRoomId;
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
     * 老板信息
     */
    private TtEnterRoomMessageModel.DBean.RoomSeatBean mBossMessage;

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

    private TtKnighthoodUpgradManager mKnighthoodUpgradManager;
    private GiftAnimationControl mGiftAnimationControl;

    private int mRestartPublishStreamNum = 0;//重新推流次数

    private ZegoMusicPlayer mMusicManager;
    private HnMediaFileInfo mPlayMusicInfo;
    private boolean mIsPlayMusic = false;

    private HnRoomBiz mRoomBiz;
    private TCChatRoomMgr mTcChatRoomListener;

    /**
     * 座位可点击判断
     */
    private HnRoomInviteSeatDialog mInviteSeatDialog;
    private boolean mRecyclerMsgScroll = false;
    private int mRecyclerMsgNewNum = 0;
    private boolean isFirstJoin = true, mFromFloat = false, mRoomAnimOpen = true;
    private long mClickTime = 0;
    private HnRoomNoticePop mPopWindow;

    private HnBaseMicSeatFragment mSeatFragment;
    private HnRoomGuardSuccessDialog mGuardSuccessDialog;
    private List<HnRoomActivityBannerModel.DBean.ListBean> mBannerData;
    private List<HnRecommendRoomModel.DBean.ListBean> mBannerRecommRoomData;
    private int mImReconnectNum = 0;//IM一直再重连次数
    private String mNowRedpacketAllRoomId = "";//当前飘屏全局红包房间id

    private TtEnterRoomMessageModel.DBean.OrderDemandBean mOrderBean;

    private TtEnterRoomMessageModel.DBean.NamingUserBean camptionBean;//当前房间的冠名信息
    private HnRoomPattedGXShowDialog mRoomPattedGXShowDialog;
    private boolean isMeOnSeat = false;//我是否在麦上
    private String mMyStreamId;//我的流id;

    private HnPkNowFragment mPkFragment;
    private String mRoomPkId;//当前正在PK的ID
    private int mRoomPkInviteNum = 0;//邀请的数量
    private List<HnRoomPkRewardModel.DataBean.GiftListBean> mPkRewardList = new ArrayList<>();//PK掉落礼物列表

    @BindView(R.id.flBroadCast)
    FrameLayout flBroadCast;
    private HnRoomBroadCastFragment mRoomBroadCastFragment;
    private HnBroadCastBiz mBroadCastBiz;

    private HnRoomMessageBuffer msgBuffer;
    private static final long PUBLIC_UI_BATCH_DELAY_MS = 32L;
    private final List<HnRoomPublicChatBean> mPendingPublicUiMessages = new ArrayList<>();
    private boolean mPublicUiFlushScheduled;
    private final Runnable mPublicUiFlushRunnable = this::flushPublicChatUi;
    private HnNuggetBiz mNuggetBiz;
    private static final long QUICK_START_GAME_ID = 0;
    private QuickStartGameViewModel mQuickStartGameViewModel;
    private boolean mQuickStartGameStarted = false;
    private boolean mSudGameJoined = false;
    private boolean mSudGamePlaying = false;
    private boolean mSudMicrophoneRequested = false;
    private boolean mSudGameVoicePublishing = false;
    private boolean mSudAudioDisabled = false;
    private boolean mSudRoomMicMuted = false;
    private boolean mSudRoomMicOpenBeforePush = false;
    private String mSudCurrentUid;
    private String mSudGameCode;
    private String mSudGameStreamId;
    private String mSudMainStreamId;
    private boolean mSudMainStreamStarted = false;
    private final List<String> mSudGameStreamIds = new ArrayList<>();

    @BindView(R.id.mFlRelationRoom)
    FrameLayout mFlRelationRoom;
    private HnRoomRelationManager mRelationManager;

    private int mStatusBarHeight = 0;

    private boolean mMsgAllowScrolling = true;//是否允许自动滑动 true：可以

    private long currentCountdownTime = 0;

    public static HnRoomFragment newInstance(String roomId, TtEnterRoomMessageModel.DBean bean, boolean mIsJoin) {
        return newInstance(roomId, bean, mIsJoin, false);
    }

    public static HnRoomFragment newInstance(String roomId, TtEnterRoomMessageModel.DBean bean, boolean mIsJoin, boolean fromFloat) {
        Bundle bundle = new Bundle();
        HnRoomFragment fragment = new HnRoomFragment();
        bundle.putString("roomId", roomId);
        bundle.putParcelable("bean", bean);
        bundle.putBoolean("join", mIsJoin);
        bundle.putBoolean("fromFloat", fromFloat);
        fragment.setArguments(bundle);
        return fragment;
    }


    @Override
    public int getContentViewId() {
        return R.layout.fragment_room;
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
        TtZegoInit.getInstance().createVoiceAPI(mRoomBean == null ? "0" : mRoomBean.getRoom_sound_effect_level());
        TtZegoInit.getInstance().addIZegoEventHandler(zegoEventHandler);
        TtZegoInit.getInstance().setBuiltInSpeakerOn(true);
        if (isFirstJoin || mFromFloat) {
            if (mFromFloat) {
                HnWriteLogSDCard.writeLog(HnRoomFragment.class.getSimpleName(), "小窗恢复重登Zego roomId=" + mRoomId, null);
            }
            TtZegoInit.getInstance().setLoginRoom(mRoomId, mRoomBean.getRoom_sound_effect_level());
        }

        mRoomBiz = new HnRoomBiz(mActivity);
        mRoomBiz.setListener(this);
        mBroadCastBiz = new HnBroadCastBiz(mActivity);
        mBroadCastBiz.setListener(this);
        mNuggetBiz = new HnNuggetBiz();
        mNuggetBiz.setListener(this);
        if (mActivity != null) {
            mStatusBarHeight = ViewColor.getStatusBarHeight(mActivity) + HnDimenUtil.dp2px(mActivity, 44.0f);
            resetMarginTop(mStatusBarHeight);
        }
    }

    private void observeRoomBroadcast() {
        LiveDataBus.INSTANCE.with(BusConstant.Setting.ROOM_BROADCAST_FINISH).observeStick(getViewLifecycleOwner(), object -> {
            if (flBroadCast != null) {
                flBroadCast.setVisibility(View.GONE);
            }
            if (mRoomBroadCastFragment != null) {
                try {
                    if (getChildFragmentManager().findFragmentByTag("broadCastFragment") != null) {
                        getChildFragmentManager().beginTransaction().remove(mRoomBroadCastFragment);
                    }
                    mRoomBroadCastFragment = null;
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            resetViewParams();
        }, true);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        observeRoomBroadcast();
        initMicSeatFragment();
        mSeatFragment.setMicSeatController(this);
        mMusicManager = ZegoMusicPlayer.getInstance();
        mMusicManager.addMusicPlayCallback(this);
        mMusicManager.initData();

        MINE_MIC_OPEN = HnPrefUtils.getBoolean(HnConstants.Setting.ROOM_SAVE_NOW_MIC_OPEN, false);
        setMineMicOpen(MINE_MIC_OPEN);
        mIsPlayMusic = HnPrefUtils.getBoolean(HnConstants.Setting.ROOM_FLOAT_MUSIC_PLAY, false);

        mOrderBean = mRoomBean.getOrder_demand();
        if (mPublicData == null) {
            mPublicData = new ArrayList<>();
            if (isFirstJoin && mRoomBiz != null && !TextUtils.isEmpty(mRoomId)) {
//            mRoomBiz.getRoomChatRecord(mRoomId);
                addPublicChatSysData(isFirstJoin);
            }
        }
        joinRoomGroup(mFromFloat);
        initAdapter();
        initOther();
        initQuickStartGame();

        FrescoExtKt.setControllerDefRes(mIvPkInvite, R.drawable.gif_room_pk_inviet_hint, FrescoExtKt.Width_Size_Min);
        if (tvRoomHotValue != null) {
            if ("Y".equals(mRoomBean.getRoom_party_flg())) {
                tvRoomHotValue.setVisibility(View.VISIBLE);
                tvRoomHotValue.setText(mRoomBean.getRoomHotInfoValue());
            } else {
                tvRoomHotValue.setVisibility(View.GONE);
            }

        }
        if (ivGameEnter != null) {
            if (!(mRoomBean == null || !"Y".equals(mRoomBean.getEgg_open_flg()))) {
                ivGameEnter.setVisibility(View.VISIBLE);
                if (mActivity != null) {
//                    FrescoExtKt.setGlideGif(ivGameEnter, R.drawable.icon_room_game);
                }
            } else {
                ivGameEnter.setVisibility(View.GONE);
            }

            ExtKt.onClick(ivGameEnter, 1000, imageView -> {
                if (mRoomBean == null) return null;
                Bundle bundle = new Bundle();
                bundle.putString("roomId", mRoomId);
                Router.Companion.openDialogScene(mActivity, RoutePath.gameList, bundle);
//                HnRoomGameEnterDialog.Companion.getInstance(
//                        mRoomId,
//                        mRoomBean.getGame_status().eggsGameSwitchOpen(),
//                        mRoomBean.getGame_status().turntableGameSwitchOpen(),
//                        mRoomBean.getGame_status().miningGameSwitchOpen(),
//                        mRoomBean.getGame_status().getForest_game_switch_0(),
//                        mRoomBean.getGame_status().isMijinghanghaiOpen(),
//                        mRoomBean.getGame_status().getSpacetravel_game_switch_open(),
//                        mRoomBean.getGame_status().getLasso_game_switch_open()
//                ).setCallBack(new TxBaseDialogCallBack() {
//                    @Override
//                    public void callBack(String event, String other, Object obj) {
//                        if (mActivity == null || mActivity.isFinishing()) return;
//                        switch (event) {
//                            case HnRoomGameEnterDialog.EVENT_EGG:
//                                judgeLoginReconnect();
//                                HnEggFrenzyDialog.newInstance(mRoomId).show(mActivity.getSupportFragmentManager(), "eggFrenzy");
//                                break;
//                            case HnRoomGameEnterDialog.EVENT_ALCHEMICAL:
//                                HnRoomAlchemicalDialog.Companion.getInstance(mRoomId).show(mActivity.getSupportFragmentManager());
//                                break;
//                            case HnRoomGameEnterDialog.EVENT_NUGGET:
//                                if (!TextUtils.isEmpty(mRoomId)) {
//                                    if (mActivity != null) {
//                                        mActivity.showDoing("", null);
//                                    }
//                                    mNuggetBiz.getNuggetInfo(mRoomId);
//                                }
//                                break;
//                            case HnRoomGameEnterDialog.EVENT_TURNABLE:
//                                HnTurntableDialog.Companion.getInstance(mRoomId).show(getChildFragmentManager());
//                                break;
//                            case HnRoomGameEnterDialog.EVENT_FOREST:
//                            {
//                                Bundle bundle = new Bundle();
//                                String url = HnAppConfigUtil.getTencentConfig(NetConstant.IMAGE_CDN_PATH) + "/game/forest/index.html";
//                                bundle.putString("url", url);
//                                bundle.putString("roomId", mRoomId);
//                                Router.Companion.openDialogScene(getContext(), RoutePath.game, bundle);
//                            }
//                                break;
//                            case HnRoomGameEnterDialog.EVENT_MIJING:
//                            {
//                                Bundle bundle = new Bundle();
//                                String url = HnAppConfigUtil.getTencentConfig(NetConstant.IMAGE_CDN_PATH) + "/game/mijinghanghai/index.html";
//                                bundle.putString("url", url);
//                                bundle.putString("roomId", mRoomId);
//                                Router.Companion.openDialogScene(getContext(), RoutePath.mijing, bundle);
//                            }
//                                break;
//                            case HnRoomGameEnterDialog.EVENT_SPACE_TRAVEL:
//                            {
//                                Bundle bundle = new Bundle();
//                                String url = HnAppConfigUtil.getTencentConfig(NetConstant.IMAGE_CDN_PATH) + "/game/spacetravel/index.html";
//                                bundle.putString("url", url);
//                                bundle.putString("roomId", mRoomId);
//                                Router.Companion.openDialogScene(getContext(), RoutePath.spaceTravel, bundle);
//                            }
//                            break;
//                            case HnRoomGameEnterDialog.EVENT_LASSO_GAME: {
//                                mRoomBiz.getGameDetail("1", mRoomId);
//                            }
//                            break;
//                        }
//                    }
//                }).show(getChildFragmentManager());
                return null;
            });
        }

//        View forest_enter = view.findViewById(R.id.forest_enter);
//        if (mRoomBean != null && "Y".equals(mRoomBean.getEgg_open_flg())) {
//            if (mRoomBean.getGame_status().getForest_game_switch_0()) {
//                forest_enter.setVisibility(View.VISIBLE);
//                ExtKt.onClick(forest_enter, 1000, v -> {
//                    FragmentActivity activity = getActivity();
//                    if (activity instanceof HnRoomActivity) {
//                        SceneDelegateWrapper wrapper = ((HnRoomActivity) activity).getSceneDelegateWrapper();
//                        if (wrapper != null) {
//                            Bundle bundle = new Bundle();
//                            String url = HnAppConfigUtil.getTencentConfig(NetConstant.IMAGE_CDN_PATH) + "/game/forest/index.html";
//                            bundle.putString("url", url);
//                            bundle.putString("roomId", mRoomId);
//                            wrapper.toNamed(RoutePath.game, bundle);
//                        }
//                    }
//                    return null;
//                });
//            }
//        }

        initHostBgSvga();

        if (TtRoomConstans.userIsSuperAdmin(mRoomBean.getUser_role_flg()) || TtRoomConstans.userIsOwnerOrAdmin(mRoomBean.getUser_role_flg())) {
            view.findViewById(R.id.mIvGiftLog).setVisibility(View.VISIBLE);
        }
    }


    @Override
    protected void initData() {
        if (mRoomBean == null || mRoomBean.getRoom_seat() == null) {
            if (getActivity() != null) ((HnRoomActivity) getActivity()).setCompleteLeaveRoom(true);
            setUserLeaveChannel();
            mActivity.finish();
            return;
        }

        applyRabbitWindowFromRoomData(mRoomBean);

        if (isOrderOrCircle() || isPattedRoom() || isBiding()) {
            setBossMessage(mRoomBean.getRoom_seat().get(mRoomBean.getRoom_seat().size() - 1));
        } else {
            mRlBossOrder.setVisibility(View.GONE);
        }
        HnUserControl.getInstance().setCanChangeSeatMic(mRoomBean.getRoom_category(), mMineSeatPosition, mRoomBean.getRoom_step());

        setSeatData();
        setWaitMicNum();
        setRoomSoundState();
        setCollect();
        setMineEnterRoomAnim();
        setHostMessage(mRoomBean.getRoom_seat().get(0), true);
        setRoomMessage();
        if (mBroadCastBiz != null) {
            mBroadCastBiz.getCurrentBroadCast();
        }

//        HnFirstRechargeDialog
//                .newInstance()//mRoomBean.getFirst_recharge_reward_href()
//                .show(mActivity.getSupportFragmentManager(), "firstRecharge");

        for (int i = 0; i < mRoomBean.getRoom_seat().size(); i++) {
            TtEnterRoomMessageModel.DBean.RoomSeatBean roomSeatBean = mRoomBean.getRoom_seat().get(i);
            if (roomSeatBean == null) continue;
            if (TextUtils.isEmpty(roomSeatBean.getUser_id())) continue;
            if (HnUserControl.getInstance().isMe(roomSeatBean.getUser_id())) {
                isMeOnSeat = true;
                break;
            }
        }

        mHostLocation = new int[2];
        mIvHost.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                try {
                    mIvHost.getLocationOnScreen(mHostLocation);
//                    if (TtRoomConstans.ROOM_CATE_TEAMBATTLES.equals(mRoomBean.getRoom_category())) {
                    mHostLocation[1] = mHostLocation[1] - mStatusBarHeight;
//                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                mIvHost.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
        mIvBossHead.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                try {
                    mBossLocation = new int[2];
                    mIvBossHead.getLocationOnScreen(mBossLocation);
                    mBossLocation[1] = mBossLocation[1] - mStatusBarHeight;
                } catch (Exception e) {
                    e.printStackTrace();
                }
                mIvBossHead.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });

        mKeyBoardLayout.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (getActivity() == null) return;
                if (TtRoomConstans.ROOM_CATE_NORMAL.equals(mRoomBean.getRoom_category())) {
                    showNormalGuide();
                } else if (TtRoomConstans.ROOM_CATE_ORDER.equals(mRoomBean.getRoom_category())) {
                    showOrderGuide();
                }
            }
        }, 800);
//        mRoomBiz.getRoomPubMsg(mRoomId);

        if (mFirstRechargeActivityController == null) {
            mFirstRechargeActivityController = new HnFirstRechargeActivityController(this, mIvFirstRechargeActivityEntry);
            mFirstRechargeActivityController.start();
        }

        if (!"Y".equals(mRoomBean.getCollect_flg())) {
            mHandler.sendEmptyMessageDelayed(COLLECT_ROOM_HINT, 30 * 1000);
        }
        if (mRoomBean.getRed_envelope() != null) {
            setRedpacketData(mRoomBean.getRed_envelope().getData());
        }
        mRoomBiz.getActivityBanner();

        if (isFirstJoin) {
            mIvNoticeTitle.setVisibility(View.VISIBLE);
            if (!Hawk.contains(HnConstants.Setting.ROOM_SHOW_NOTICE_ROOM_ID) || !mRoomId.equals(Hawk.get(HnConstants.Setting.ROOM_SHOW_NOTICE_ROOM_ID))) {
                if (!TtRoomConstans.userIsManage(mRoomBean.getUser_role_flg()))
                    mHandler.sendEmptyMessageDelayed(ROOM_SHOW_NOTICE_POP_AUTO, 1500);
            }
            mHandler.sendEmptyMessageDelayed(ROOM_TO_SEAT_AUTO, 20 * 1000);
        }
        mIvNoticeTitle.setVisibility(View.VISIBLE);

        if (mGiftRoomManager == null) {
            mGiftRoomManager = new TtRoomGiftManager(mRoomGiftLayout, mActivity, true, false);
        }
        if (mGiftAnimationControl == null) {
            mGiftAnimationControl = new GiftAnimationControl(mGiftFrame1, mGiftFrame2);
            mGiftAnimationControl.setGiftAnimationEndListener(new GiftAnimationControl.GiftAnimationEndListener() {
                @Override
                public void endAnimation(GiftModel model) {
                    if (model == null || model.getEntity() == null) return;
                    if (model.isHaveAnim()) {
                        showGiftAnim(model.getEntity(), model.getEntity().getUser_list(), model.getEntity().getFuser(), model.getEntity().getGift_id(), model.getEntity().getGift_logo(), model.getEntity().getGift_name(), model.getEntity().getGift_source(), model.getEntity().getGift_mp4_source(), model.getEntity().getSpecial_gift_json_url(), model.getEntity().getSingle_duration());
                        if (!TextUtils.isEmpty(model.getEntity().getTreasure_name())) {
                            addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_SEND_TREASURE_OPEN).setUserId(model.getEntity().getFuser().getUser_id()).setUserName(model.getEntity().getFuser().getUser_nickname()).setUserColorfulNickname(model.getEntity().getFuser().getUser_colorful_nickname()).setUserSex(model.getEntity().getFuser().getUser_gender()).setUserMicId(model.getOtherId()).setUserMicName(model.getOtherName()).setGiftLogo(model.getEntity().getGift_logo()).setGiftNumber(model.getGiftCuont() + "").setGiftName(model.getEntity().getGift_name()).setTreasureIcon(model.getEntity().getTreasure_icon()).setTreasureNum(model.getEntity().getTreasure_number()).setTreasureName(model.getEntity().getTreasure_name()).build(), null);
                        } else {
                            addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_SEND_GIFT).setContent(model.getIntimacy_relation()).setUserId(model.getEntity().getFuser().getUser_id()).setUserName(model.getEntity().getFuser().getUser_nickname()).setUserColorfulNickname(model.getEntity().getFuser().getUser_colorful_nickname()).setUserSex(model.getEntity().getFuser().getUser_gender()).setUserMicId(model.getOtherId()).setUserMicName(model.getOtherName()).setGiftNumber(model.getGiftCuont() + "").setGiftLogo(model.getEntity().getGift_logo()).setGiftName(model.getEntity().getGift_name()).build(), null);
                        }
                    }

                }
            });
        }

        if ("Y".equals(mRoomBean.getIn_room_pk_flg())) {
            mRoomBiz.getRoomPKInfo(mRoomId);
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
                        if (bean.getSeat() != null && bean.getSeat().haveUser() && !HnUserControl.getInstance().isMe(bean.getSeat().getUser_id())) {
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

    }

    public void resetMarginTop(int topHeight) {
        if (rlRoot == null) return;
        RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) rlRoot.getLayoutParams();
        params.topMargin = topHeight;
        rlRoot.setLayoutParams(params);
    }

    /**
     * 更新贡献榜
     */
    private synchronized void updataMarqueeData() {
        if (getActivity() != null && getActivity() instanceof HnRoomActivity) {
            ((HnRoomActivity) getActivity()).setRoomCoinRank(mRoomBean.getRoom_total_rich());
        }
        if (mIvGruadRank != null)
            if (TtRoomConstans.ROOM_CATE_RADIO.equals(mRoomBean.getRoom_category()) && mHostMessage != null && mHostMessage.haveUser()) {
                mIvGruadRank.setVisibility(View.VISIBLE);
            } else {
                mIvGruadRank.setVisibility(View.GONE);
            }
    }


    /**
     * 初始化房间八个麦位的控制器
     */
    private synchronized void initMicSeatFragment() {
        if (TtRoomConstans.ROOM_CATE_TEAMBATTLES.equals(mRoomBean.getRoom_category())) {
            mSeatFragment = HnTeamMicSeatFragment.newInstance(mRoomId, mRoomBean, isFirstJoin);
        } else if (TtRoomConstans.ROOM_CATE_FRIEND.equals(mRoomBean.getRoom_category())) {
            mSeatFragment = HnBlindDateMicSeatFragment.newInstance(mRoomId, mRoomBean, isFirstJoin);
        } else if (TtRoomConstans.ROOM_CATE_RADIO.equals(mRoomBean.getRoom_category())) {
            mSeatFragment = HnRadioMicSeatFragment.newInstance(mRoomId, mRoomBean, isFirstJoin);
        } else if (TtRoomConstans.ROOM_CATE_ORDER.equals(mRoomBean.getRoom_category())) {
            mSeatFragment = HnOrderMicSeatFragment.newInstance(mRoomId, mRoomBean, isFirstJoin);
        } else if (TtRoomConstans.ROOM_SMALL_CIRCLE.equals(mRoomBean.getRoom_category())) {
            mSeatFragment = HnCircleMicSeatFragment.newInstance(mRoomId, mRoomBean, isFirstJoin);
        } else if (TtRoomConstans.ROOM_CATE_PATTED.equals(mRoomBean.getRoom_category())) {
            mSeatFragment = HnPattedMicSeatFragment.newInstance(mRoomId, mRoomBean, isFirstJoin);
        } else if (TtRoomConstans.ROOM_CATE_BIDING.equals(mRoomBean.getRoom_category())) {
            mSeatFragment = HnBidingSeatFragment.newInstance(mRoomId, mRoomBean, isFirstJoin);
        } else {
            mSeatFragment = HnNormalMicSeatFragment.newInstance(mRoomId, mRoomBean, isFirstJoin);
        }
        getChildFragmentManager().beginTransaction().replace(R.id.mFrameMicSeat, mSeatFragment, "seatFragment").commitAllowingStateLoss();
        setupBossAndHostSeat();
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
            mRoomBean.setPatted_count_down_duration(0);
            mRoomBean.setBiding_count_down_duration("0");
        }
        if (mRoomBean.getRoom_seat() != null) {
            for (int i = mRoomBean.getRoom_seat().size() - 1; i < 9; i++) {
                mRoomBean.getRoom_seat().add(new TtEnterRoomMessageModel.DBean.RoomSeatBean());
            }
            if (TtRoomConstans.ROOM_CATE_ORDER.equals(mRoomBean.getRoom_category())) {
                mRoomBean.getRoom_seat().add(new TtEnterRoomMessageModel.DBean.RoomSeatBean());
            }
        }
        if (mSeatFragment != null) mSeatFragment.removeMicSeatController();
        if (TtRoomConstans.ROOM_CATE_TEAMBATTLES.equals(mRoomBean.getRoom_category())) {
            HnTeamMicSeatFragment hnTeamMicSeatFragment = HnTeamMicSeatFragment.newInstance(mRoomId, mRoomBean, isFirstJoin);
            getChildFragmentManager().beginTransaction().replace(R.id.mFrameMicSeat, hnTeamMicSeatFragment, "seatFragment").commitAllowingStateLoss();
            mSeatFragment = hnTeamMicSeatFragment;
        } else if (TtRoomConstans.ROOM_CATE_FRIEND.equals(mRoomBean.getRoom_category())) {
            HnBlindDateMicSeatFragment hnBlindDateMicSeatFragment = HnBlindDateMicSeatFragment.newInstance(mRoomId, mRoomBean, isFirstJoin);
            getChildFragmentManager().beginTransaction().replace(R.id.mFrameMicSeat, hnBlindDateMicSeatFragment, "seatFragment").commitAllowingStateLoss();
            mSeatFragment = hnBlindDateMicSeatFragment;
        } else if (TtRoomConstans.ROOM_CATE_RADIO.equals(mRoomBean.getRoom_category())) {
            HnRadioMicSeatFragment mRadioMicSeatFragment = HnRadioMicSeatFragment.newInstance(mRoomId, mRoomBean, isFirstJoin);
            getChildFragmentManager().beginTransaction().replace(R.id.mFrameMicSeat, mRadioMicSeatFragment, "seatFragment").commitAllowingStateLoss();
            mSeatFragment = mRadioMicSeatFragment;
        } else if (TtRoomConstans.ROOM_CATE_ORDER.equals(mRoomBean.getRoom_category())) {
            HnOrderMicSeatFragment hnOrderMicSeatFragment = HnOrderMicSeatFragment.newInstance(mRoomId, mRoomBean, isFirstJoin);
            getChildFragmentManager().beginTransaction().replace(R.id.mFrameMicSeat, hnOrderMicSeatFragment, "seatFragment").commitAllowingStateLoss();
            mSeatFragment = hnOrderMicSeatFragment;
        } else if (TtRoomConstans.ROOM_CATE_PATTED.equals(mRoomBean.getRoom_category())) {
            HnPattedMicSeatFragment hnPattedMicSeatFragment = HnPattedMicSeatFragment.newInstance(mRoomId, mRoomBean, isFirstJoin);
            getChildFragmentManager().beginTransaction().replace(R.id.mFrameMicSeat, hnPattedMicSeatFragment, "seatFragment").commitAllowingStateLoss();
            mSeatFragment = hnPattedMicSeatFragment;
        } else if (TtRoomConstans.ROOM_CATE_BIDING.equals(mRoomBean.getRoom_category())) {
            HnBidingSeatFragment fragment = HnBidingSeatFragment.newInstance(mRoomId, mRoomBean, isFirstJoin);
            getChildFragmentManager().beginTransaction().replace(R.id.mFrameMicSeat, fragment, "seatFragment").commitAllowingStateLoss();
            mSeatFragment = fragment;
        }else {
            if (oldRoomTip.equals(TtRoomConstans.ROOM_CATE_TEAMBATTLES) || oldRoomTip.equals(TtRoomConstans.ROOM_CATE_ORDER) || oldRoomTip.equals(TtRoomConstans.ROOM_CATE_PATTED) || oldRoomTip.equals(TtRoomConstans.ROOM_CATE_BIDING) || oldRoomTip.equals(TtRoomConstans.ROOM_CATE_FRIEND) || oldRoomTip.equals(TtRoomConstans.ROOM_CATE_RADIO)) {
                HnNormalMicSeatFragment hnNormalMicSeatFragment = HnNormalMicSeatFragment.newInstance(mRoomId, mRoomBean, isFirstJoin);
                getChildFragmentManager().beginTransaction().replace(R.id.mFrameMicSeat, hnNormalMicSeatFragment, "seatFragment").commitAllowingStateLoss();
                mSeatFragment = hnNormalMicSeatFragment;
            }
        }
        setupBossAndHostSeat();
        mSeatFragment.setMicSeatController(this);
        setSeatData();
    }

    /**拍拍厅boss和主持麦位要比其他厅更小*/
    private boolean isPattedSeat = false;
    private void setupBossAndHostSeat(){
        if (isPattedSeat == (isPattedRoom() || isBiding())) return;
        isPattedSeat = !isPattedSeat;
        View mIvBossHeadCard = mKeyBoardLayout.findViewById(R.id.mIvBossHeadCard);
        View mIvBossHead = mKeyBoardLayout.findViewById(R.id.mIvBossHead);
        View mIvBossHeadWear = mKeyBoardLayout.findViewById(R.id.mIvBossHeadWear);
        View mRlHead = mKeyBoardLayout.findViewById(R.id.mRlHead);
        View mIvHostCard = mKeyBoardLayout.findViewById(R.id.mIvHostCard);
        View mIvHost = mKeyBoardLayout.findViewById(R.id.mIvHost);
        View mIvHeadWear = mKeyBoardLayout.findViewById(R.id.mIvHeadWear);
        View mRlHostHead = mKeyBoardLayout.findViewById(R.id.mRlHostHead);
        if (isPattedSeat) {
            int dp48 = HnUtils.dip2px(mActivity, 48);
            int dp64 = HnUtils.dip2px(mActivity, 64);
            int dp74 = HnUtils.dip2px(mActivity, 74);
            int dp14 = HnUtils.dip2px(mActivity, 14);
            ViewGroup.LayoutParams layoutParams = mIvBossHeadCard.getLayoutParams();
            layoutParams.width = dp48;
            layoutParams.height = dp48;
            mIvBossHeadCard.setLayoutParams(layoutParams);
            layoutParams = mIvBossHead.getLayoutParams();
            layoutParams.width = dp48;
            layoutParams.height = dp48;
            mIvBossHead.setLayoutParams(layoutParams);
            layoutParams = mIvBossHeadWear.getLayoutParams();
            layoutParams.width = dp64;
            layoutParams.height = dp64;
            mIvBossHeadWear.setLayoutParams(layoutParams);
            layoutParams = mRlHead.getLayoutParams();
            layoutParams.width = dp74;
            layoutParams.height = dp74;
            mRlHead.setLayoutParams(layoutParams);

            layoutParams = mIvHostCard.getLayoutParams();
            layoutParams.width = dp48;
            layoutParams.height = dp48;
            mIvHostCard.setLayoutParams(layoutParams);
            layoutParams = mIvHost.getLayoutParams();
            layoutParams.width = dp48;
            layoutParams.height = dp48;
            mIvHost.setLayoutParams(layoutParams);
            layoutParams = mIvHeadWear.getLayoutParams();
            layoutParams.width = dp64;
            layoutParams.height = dp64;
            mIvHeadWear.setLayoutParams(layoutParams);
            layoutParams = mRlHostHead.getLayoutParams();
            layoutParams.width = dp74;
            layoutParams.height = dp74;
            mRlHostHead.setLayoutParams(layoutParams);

            ViewGroup.MarginLayoutParams params = (ViewGroup.MarginLayoutParams) mRlSeatAndChat.getLayoutParams();
            params.topMargin = -dp14;
            mRlSeatAndChat.setLayoutParams(params);
            params = (ViewGroup.MarginLayoutParams) mFrameMicSeat.getLayoutParams();
            params.bottomMargin = 0;
            mFrameMicSeat.setLayoutParams(params);

        } else {
            int dp60 = HnUtils.dip2px(mActivity, 60);
            int dp80 = HnUtils.dip2px(mActivity, 80);
            int dp84 = HnUtils.dip2px(mActivity, 84);
            ViewGroup.LayoutParams layoutParams = mIvBossHeadCard.getLayoutParams();
            layoutParams.width = dp60;
            layoutParams.height = dp60;
            mIvBossHeadCard.setLayoutParams(layoutParams);
            layoutParams = mIvBossHead.getLayoutParams();
            layoutParams.width = dp60;
            layoutParams.height = dp60;
            mIvBossHead.setLayoutParams(layoutParams);
            layoutParams = mIvBossHeadWear.getLayoutParams();
            layoutParams.width = dp80;
            layoutParams.height = dp80;
            mIvBossHeadWear.setLayoutParams(layoutParams);
            layoutParams = mRlHead.getLayoutParams();
            layoutParams.width = dp84;
            layoutParams.height = dp84;
            mRlHead.setLayoutParams(layoutParams);

            layoutParams = mIvHostCard.getLayoutParams();
            layoutParams.width = dp60;
            layoutParams.height = dp60;
            mIvHostCard.setLayoutParams(layoutParams);
            layoutParams = mIvHost.getLayoutParams();
            layoutParams.width = dp60;
            layoutParams.height = dp60;
            mIvHost.setLayoutParams(layoutParams);
            layoutParams = mIvHeadWear.getLayoutParams();
            layoutParams.width = dp80;
            layoutParams.height = dp80;
            mIvHeadWear.setLayoutParams(layoutParams);
            layoutParams = mRlHostHead.getLayoutParams();
            layoutParams.width = dp84;
            layoutParams.height = dp84;
            mRlHostHead.setLayoutParams(layoutParams);

            ViewGroup.MarginLayoutParams params = (ViewGroup.MarginLayoutParams) mRlSeatAndChat.getLayoutParams();
            params.topMargin = 0;
            mRlSeatAndChat.setLayoutParams(params);
            params = (ViewGroup.MarginLayoutParams) mFrameMicSeat.getLayoutParams();
            params.bottomMargin = HnUtils.dip2px(mActivity, 16);
            mFrameMicSeat.setLayoutParams(params);

        }
    }


    private synchronized void showNoticePop(View v, boolean auto) {
//        if (!HnUserControl.getInstance().showSkill()) return;
        if (mPopWindow == null) {
            mPopWindow = new HnRoomNoticePop(mActivity);
        }
        mPopWindow.showUp(v, mRoomBean.getRoom_notice_title(), mRoomBean.getRoom_notice_word(), auto);
    }


    private synchronized void initOther() {
        mPortraitAnimator = new HnSpeakHaloAnimator(getActivity(), mSVGASpeak);
        mPortraitBossAnimator = new HnSpeakHaloAnimator(getActivity(), mSVGABossSpeak);
        initInputDiaolog();
        if (HnPrefUtils.getBoolean(HnConstants.Setting.ROOM_ANIM_OPEN, true)) {
            //  打开特效
            mRoomAnimOpen = true;
            mRoomGiftLayout.setVisibility(View.VISIBLE);
            if (getActivity() != null) {
                ((HnRoomActivity) getActivity()).showBigGift(true);
            }
        } else {
            //  关闭特效
            mRoomAnimOpen = false;
            mRoomGiftLayout.setVisibility(View.GONE);
            if (getActivity() != null) {
                ((HnRoomActivity) getActivity()).showBigGift(false);
            }
        }

        setCamptionData(mRoomBean.getNaming_user());
    }

    private synchronized void setSvgaSpeakHalo(SVGAImageView svga, String path, boolean haveUser) {
        try {
            if (mSVGASpeak != null) {
                mSVGASpeak.stopAnimation(true);
                mSVGASpeak.clearAnimation();
            }
            if (TextUtils.isEmpty(path) || !haveUser) {
                HnWriteLogSDCard.writeLog("玩柚房缓存", "svga文件：主持默认光波");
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
                                if (getActivity() instanceof HnRoomActivity) {
                                    ((HnRoomActivity) getActivity()).matchImMessage(model.getD().getMsg_push_data());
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
                                addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_NOMAL_MSG).setIsForbidden(true).setForbiddenMsg(m).setContent(msg).setUserId(HnUserControl.getInstance().getUserId()).setUserName(HnUserControl.getInstance().getUserName()).setUserColorfulNickname(HnUserControl.getInstance().getUserColorfulNickname()).setUserAvater(HnUserControl.getInstance().getUserAvatar()).setUserTitleSource(HnUserControl.getInstance().getUserInfo().getUser_title_source()).setUserSex(HnUserControl.getInstance().getUserInfo().getUser_gender()).setUserRichLv(HnUserControl.getInstance().getUserInfo().getUser_rich_level()).setUserShowNew(HnUserControl.getInstance().getUserInfo().getUserShowNew()).setUserNumber(HnUserControl.getInstance().getUserInfo().getUser_number()).setUserCharmLv(HnUserControl.getInstance().getUserInfo().getUser_charm_level()).setUserNobilitySource(HnUserControl.getInstance().getUserInfo().getUser_nobility_source()).setUser_agent_category(HnUserControl.getInstance().getUserInfo().getUser_agent_category()).setUser_bubble_source(HnUserControl.getInstance().getUserInfo().getUser_bubble_source()).build(), null);
                            } else {
                                HnToastUtils.showToastShort(m);
                            }
                        }
                    });

            }

            @Override
            public void onTextMsg(String msg) {

            }
        });
        mInputDialog.setHintText(HnUiUtils.getString(R.string.please_input_chat_room), false);
        mInputDialog.setFastChatData(mRoomBean.getFast_chat());

    }


    public TtEnterRoomMessageModel.DBean getRoomBean() {
        return mRoomBean;
    }

    public String getHostUserId() {
        if (mHostMessage != null) {
            return mHostMessage.getUser_id();
        }
        return "";
    }

    private void addPublicChatSysData(boolean isFirst) {
        if (isFirst) {
            if (!TextUtils.isEmpty(mRoomBean.getSystem_notice())) {
                mPublicData.add(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_NOTICE).setContent(mRoomBean.getSystem_notice()).build());
            }
            if (!TextUtils.isEmpty(mRoomBean.getMsg_show())) {
                mPublicData.add(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_NOTICE).setContent(mRoomBean.getMsg_show()).build());
            }
            if (!TextUtils.isEmpty(mRoomBean.getRoom_welcome_word()) && !TextUtils.isEmpty(mRoomBean.getRoom_welcome_word().trim())) {
                mPublicData.add(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_WELCOME_WORD).setContent(mRoomBean.getRoom_welcome_word()).build());
            }
            mPublicData.add(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_SYSTEM).setContent(TtRoomConstans.ROOM_MODEL_FREE.equals(mRoomBean.getRoom_live_model()) ? "当前房间为自由麦模式" : "当前房间为排麦模式").build());
        }
    }

    //替换finish
//    private void loadTestLoopData() {
//        RxJavaExtKt.startCountDown(1, 10000, new Function1<Long, Unit>() {
//            @Override
//            public Unit invoke(Long aLong) {
//                HnRoomPublicChatBean chatBean = new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_NOMAL_MSG).setUserId("2940084").setUserNumber("999114").setUserAvater("https://tiantong-1259630769.image.myqcloud.com/image/2022/02/07/1644223042367.png").setUserMicName("WAKE").setUserSex("female").setContent("感谢咱们楠楠小可爱111111").setUserRichLv("37").setUserCharmLv("41").setFans_group_user_level("3").setUserNobilitySource("https://tiantong-1259630769.image.myqcloud.com/image/20211110/1636535233875665.png").setIs_last_month_super_user("N").setUserShowNew(false).build();
//                HnRoomPublicChatBean chatBean2 = new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_NOMAL_MSG).setUserId("2940084").setUserNumber("999114").setUserAvater("https://tiantong-1259630769.image.myqcloud.com/image/2022/02/07/1644223042367.png").setUserMicName("WAKE").setUserSex("female").setContent("感谢咱们楠楠小可爱2222222").setUserRichLv("37").setUserCharmLv("41").setFans_group_user_level("3").setUserNobilitySource("https://tiantong-1259630769.image.myqcloud.com/image/20211110/1636535233875665.png").setIs_last_month_super_user("N").setUserShowNew(false).build();
//                msgBuffer.addDataToBuffer(chatBean);
//                msgBuffer.addDataToBuffer(chatBean2);
//                return null;
//            }
//        }, new Function0<Unit>() {
//            @Override
//            public Unit invoke() {
//                return null;
//            }
//        }, TimeUnit.SECONDS);
//    }

    private synchronized void initAdapter() {
        HnLogUtils.e("", "玩柚房：initAdapter -> isFirstJoin ：" + isFirstJoin);
        if (isFirstJoin && !mFromFloat) {
            HnRoomPublicChatUtils.getInstance().clearPublicData();
        } else {
            mPublicData.addAll(HnRoomPublicChatUtils.getInstance().getPublicData(mRoomId));
        }
        int restoredShowType = HnRoomPublicChatUtils.getInstance().getShowType(mRoomId);

        ArrayList<CustomTabEntity> tabs = new ArrayList<>();
        tabs.add(new TabEntity("全部"));
        tabs.add(new TabEntity("聊天"));
        tabs.add(new TabEntity("礼物"));
        msgTab.setTabData(tabs);
        msgTab.setCurrentTab(restoredShowType);
        msgTab.setOnTabSelectListener(new OnTabSelectListener() {
            @Override
            public void onTabSelect(int position) {
                setPublicChatShowType(position);
                setNewMsgGone(false);
            }

            @Override
            public void onTabReselect(int position) {
            }
        });



        ExtKt.cancelTwinkle(mRecyclerMsg);
        mRecyclerMsg.setLayoutManager(new HnLinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false));
        mRecyclerMsg.addItemDecoration(new HnSpacesLinearDecoration(HnDimenUtil.dp2px(mActivity, 8)));
        mPublicChatAdapter = new HnRoomPublicChatAdapter(new ArrayList<>());
        setPublicChatShowType(restoredShowType);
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
                    if (getMineMicSeatPosition() >= 0) {
                        HnToastUtils.showCenterToast("您已经在麦位上了~");
                    } else if (mRoomBean.getWait_flg()) {
                        HnToastUtils.showCenterToast("您已经在等待位了哦~");
                    } else {
                        onGotoMicSeat("-1");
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
                LyRedpacketDetailActivity.Companion.luncher(mActivity, mPublicChatAdapter.getItem(position).getRepacketId(), mPublicChatAdapter.getItem(position).getUserMicAvatar(), mPublicChatAdapter.getItem(position).getUserMicName(), mPublicChatAdapter.getItem(position).getContent());
            } else if (HnRoomPublicChatBean.MSG_REDPACKET_ALL_NOTIFY_OTHER_ROOM == mPublicChatAdapter.getItem(position).getItemType()) {
                if (!TextUtils.isEmpty(mRoomId) && !mRoomId.equals(mPublicChatAdapter.getItem(position).getRoomId())) {
                    HnRoomEnterActivity.luncher(getActivity(), mPublicChatAdapter.getItem(position).getRoomId(), false, "", mPublicChatAdapter.getItem(position).getUserId());
                }
            } else if (HnRoomPublicChatBean.MSG_REDPACKET_ALL_NOTIFY == mPublicChatAdapter.getItem(position).getItemType()) {
                if (!TextUtils.isEmpty(mPublicChatAdapter.getItem(position).getUserId())) {
                    showUserDialog(mPublicChatAdapter.getItem(position).getUserId());
                }
            } else if (HnRoomPublicChatBean.MSG_REDPACKET_OPEN == mPublicChatAdapter.getItem(position).getItemType()) {

                if (LyRedpacketContents.Open_Have.equals(mPublicChatAdapter.getItem(position).getRepacketType()) || LyRedpacketContents.Open_RepeatGet.equals(mPublicChatAdapter.getItem(position).getRepacketType())) {
                    LyRedpacketDetailActivity.Companion.luncher(mActivity, mPublicChatAdapter.getItem(position).getRepacketId(), mPublicChatAdapter.getItem(position).getUserAvater(), mPublicChatAdapter.getItem(position).getUserName(), mPublicChatAdapter.getItem(position).getContent());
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
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                mMsgAllowScrolling = newState == RecyclerView.SCROLL_STATE_IDLE;
            }

            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                if (mMsgAllowScrolling) {
                    mMsgAllowScrolling = false;
                }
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
        setNewMsgGone(true);

        msgBuffer = new HnRoomMessageBuffer.Builder().setDelayTime(HnRoomMessageBuffer.ROOM_MESSAGE_BUFFER_TIME).bindListener(new OnBufferMessagePollListener() {
            @Override
            public void onPoll(HnRoomMessageBuffer.MessageBundle mb) {
                if (mRecyclerMsg == null || mb == null || mPublicChatAdapter == null) return;
                mRecyclerMsg.post(() -> {
                    if (getView() == null || mPublicChatAdapter == null) return;
                    if (msgBuffer != null) msgBuffer.publicUiDelivered(mb);
                    if (mb.publicUiQueued) {
                        EventBus.getDefault().post(mb.bean);
                        return;
                    }
                    if (mb.bean != null) {
                        mPublicData.add(mb.bean);
                        if (shouldShowMessage(showType, mb.bean)) {
                            enqueuePublicChatUi(mb.bean);
                        }

                        if (HnRoomPublicChatBean.MSG_HINT_TO_SEAT != mb.bean.getItemType()) {
                            EventBus.getDefault().post(mb.bean);
                        }
                    } else if (mb.list != null && mb.list.size() > 0) {
                        mPublicData.addAll(mb.list);
                        List<HnRoomPublicChatBean> visibleMessages = new ArrayList<>();
                        for (HnRoomPublicChatBean bean : mb.list) {
                            if (shouldShowMessage(showType, bean)) {
                                visibleMessages.add(bean);
                            }
                        }
                        enqueuePublicChatUi(visibleMessages);
                        EventBus.getDefault().post(mb.list);
                    }
                });
            }
        }).build();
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
        }, mBannerData).setPageIndicatorAlign(ConvenientBanner.PageIndicatorAlign.CENTER_HORIZONTAL, 0).setPageIndicator(new int[]{R.drawable.indicator_point_unselect_room, R.drawable.indicator_point_select_room}).setOnItemClickListener(position -> {
            if (getActivity() == null || position >= mBannerData.size()) return;
            if ("1".equals(mBannerData.get(position).getActivity_target_category_id()) && !TextUtils.isEmpty(mBannerData.get(position).getActivity_target_info())) {
                HnWebActivity.luncher(mActivity, mBannerData.get(position).getActivity_name(), mBannerData.get(position).getActivity_target_info(), HnWebActivity.Activity, mBannerData.get(position).getActivity_id(), mBannerData.get(position).getShare_flg());
            }
        });
    }


    /**
     * 显示用户信息弹窗
     */
    public synchronized void showUserDialog(String userId) {
        if (!showCanClickTouch()) return;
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
                    HnRoomUserMsgDialog.newInstance((TtUserMessageDialogModel.DBean) obj, userId, mRoomId, true, showSelectBlind, getMineMicSeatPosition(), false).setOnUserMsgClickListener((type, userName) -> {
                        if (HnRoomUserMsgDialog.UserAtUser.equals(type)) {
                            if (mInputDialog == null) initInputDiaolog();
                            mInputDialog.setHintText("@" + userName, true);
                            showInputMsgDialog(true);
                        } else if (HnRoomUserMsgDialog.UserDownMicMine.equals(type)) {
                            mRlGoMic.setVisibility(View.VISIBLE);
                            if (mActivity != null) {
                                updateHostBgSvga(null);
                            }
                            mMineSeatPosition = -1;
                            if (mSeatFragment != null && mSeatFragment instanceof HnOrderMicSeatFragment) {
                                ((HnOrderMicSeatFragment) mSeatFragment).changeOrderBossHeader();
                            }
                        }
                    }).show(mActivity.getSupportFragmentManager(), "userMessageDialog");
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



    public synchronized void showUserDialogInPk(String userId, boolean isOtherRoom) {
        if (!showCanClickTouch()) return;
        showUserDialog(userId, false, isOtherRoom);
    }

    private synchronized void showUserDialog(String userId, boolean showSelectBlind, boolean isOtherRoom) {
        if (getActivity() == null || mActivity == null) return;
        mActivity.showDoing("", null);
        HnUserControl.getInstance().getRoomUserCardMessage(userId, mRoomId, new HnUserControl.OnUserFollowListener() {
            @Override
            public void onSuccess(String uid, String state, Object obj) {
                if (getActivity() == null || mActivity == null) return;
                mActivity.done();
                synchronized (this) {
                    HnRoomUserMsgDialog.newInstance((TtUserMessageDialogModel.DBean) obj, userId, mRoomId, true, showSelectBlind, getMineMicSeatPosition(), isOtherRoom).setOnUserMsgClickListener((type, userName) -> {
                        if (HnRoomUserMsgDialog.UserAtUser.equals(type)) {
                            if (mInputDialog == null) initInputDiaolog();
                            mInputDialog.setHintText("@" + userName, true);
                            showInputMsgDialog(true);
                        } else if (HnRoomUserMsgDialog.UserDownMicMine.equals(type)) {
                            mRlGoMic.setVisibility(View.VISIBLE);
                            mMineSeatPosition = -1;
                            if (mSeatFragment != null && mSeatFragment instanceof HnOrderMicSeatFragment) {
                                ((HnOrderMicSeatFragment) mSeatFragment).changeOrderBossHeader();
                            }
                        }
                    }).show(mActivity.getSupportFragmentManager(), "userMessageDialog");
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
    /**0全部 1聊天 2中奖*/
    private int showType;

    private void setPublicChatShowType(int showType) {
        flushPublicChatUi();
        this.showType = showType;
        if (showType == 0) {
            if (mPublicChatAdapter != null) {
                mPublicChatAdapter.setList(new ArrayList<>(mPublicData));
            }
        } else {
            List<HnRoomPublicChatBean> filtedList = new ArrayList<>();
            for (HnRoomPublicChatBean data : mPublicData) {
                if (shouldShowMessage(showType, data)) {
                    filtedList.add(data);
                }
            }
            if (mPublicChatAdapter != null) {
                mPublicChatAdapter.setList(filtedList);
            }
        }
    }

    private boolean shouldShowMessage(int showType, HnRoomPublicChatBean data) {
        if (showType == 0) return true;
        if (isGameMessage(data)) {
            return showType == 2;
        } else {
            return showType == 1;
        }
    }

    private boolean isGameMessage(HnRoomPublicChatBean data) {
        switch (data.getItemType()) {
            case HnRoomPublicChatBean.MSG_SEND_GIFT:
            case HnRoomPublicChatBean.MSG_SEND_TREASURE_OPEN:
            case HnRoomPublicChatBean.MSG_ROOM_SEND_TREASURE:
//            case HnRoomPublicChatBean.MSG_ROOM_TURNTABLE:
//            case HnRoomPublicChatBean.MSG_EGG_HAMMER:
//            case HnRoomPublicChatBean.MSG_ROOM_NUGGET:
//            case HnRoomPublicChatBean.MSG_ROOM_FOREST_BOSS:
//            case HnRoomPublicChatBean.MSG_ROOM_FOREST_GIFT:
//            case HnRoomPublicChatBean.MSG_ROOM_SPACE_TRAVEL_GIFT:
//            case HnRoomPublicChatBean.MSG_ROOM_LASSO_CATTLE:
            case HnRoomPublicChatBean.MSG_OVERALL_GIFT:
//            case HnRoomPublicChatBean.MSG_ROOM_CAPSULE:
//            case HnRoomPublicChatBean.MSG_ROOM_DRAGON_GIFT:
//            case HnRoomPublicChatBean.MSG_ROOM_DRAGONBOUNS_GIFT:
            case HnRoomPublicChatBean.MSG_ROOM_GAMEREWARD:

                return true;
        }
        return false;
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
                mPublicData.add(chatBean);
                if (shouldShowMessage(showType, chatBean)) enqueuePublicChatUi(chatBean);
                // The old buffer still delivers the original single business event.
                msgBuffer.addDataToBuffer(chatBean, true);
            } else if (TextUtils.isEmpty(chatBean.getUserId())) {
                addPublicChatData(chatBean);
            } else {
                if (msgBuffer != null) {
                    msgBuffer.addDataToBuffer(chatBean);
                }
            }
        } else if (newMsg != null && newMsg.size() > 0) {
//            addPublicChatData(newMsg);
//            if (mRecyclerMsg != null && mRecyclerMsg.getVisibility() != View.VISIBLE && mInputDialog != null) {
//                mInputDialog.addMsgChatData(newMsg);
//            }
            if (newMsg.get(0).getItemType() == HnRoomPublicChatBean.MSG_SEND_GIFT
                    || newMsg.get(0).getItemType() == HnRoomPublicChatBean.MSG_SEND_TREASURE_OPEN
                    || newMsg.get(0).getItemType() == HnRoomPublicChatBean.MSG_ROOM_SEND_TREASURE
//                    || newMsg.get(0).getItemType() == HnRoomPublicChatBean.MSG_ROOM_TURNTABLE
//                    || newMsg.get(0).getItemType() == HnRoomPublicChatBean.MSG_EGG_HAMMER
//                    || newMsg.get(0).getItemType() == HnRoomPublicChatBean.MSG_ROOM_LASSO_CATTLE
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
        long started = RoomPerformanceTrace.begin("room.public.flush");
        try {
            flushPublicChatUiNow();
        } finally {
            RoomPerformanceTrace.end("room.public.flush", started);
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
        if (mPublicChatAdapter.getDefItemCount() > 80) {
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
            setNewMsgGone(false);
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

    private boolean isPublicGiftMessage(HnRoomPublicChatBean bean) {
        int type = bean.getItemType();
        return type == HnRoomPublicChatBean.MSG_SEND_GIFT
                || type == HnRoomPublicChatBean.MSG_SEND_TREASURE_OPEN
                || type == HnRoomPublicChatBean.MSG_ROOM_SEND_TREASURE;
    }

    private synchronized void addPublicChatData(HnRoomPublicChatBean chatBean) {
        if (chatBean == null || mPublicChatAdapter == null) return;
       /* mPublicData.add(chatBean);
        if (mPublicData.size() > 180) {
            mPublicData.remove(0);
        }*/
        while (mPublicData.size() > 200) {
            mPublicData.remove(0);
        }
        if (mPublicChatAdapter != null) {
            mPublicChatAdapter.setNowRoomId(mRoomId);
            mPublicData.add(chatBean);
            if (shouldShowMessage(showType, chatBean)) {
                enqueuePublicChatUi(chatBean);
            }
        }

        if (HnRoomPublicChatBean.MSG_HINT_TO_SEAT != chatBean.getItemType() && !chatBean.isForbidden())
            EventBus.getDefault().post(chatBean);
    }

    private synchronized void addPublicChatData(List<HnRoomPublicChatBean> newMsg) {
        if (newMsg == null || newMsg.size() == 0 || mPublicChatAdapter == null) return;

        while (mPublicData.size() > 200) {
            mPublicData.remove(0);
        }
        mPublicData.addAll(newMsg);
        List<HnRoomPublicChatBean> visibleMessages = new ArrayList<>();
        for (HnRoomPublicChatBean bean : newMsg) {
            if (shouldShowMessage(showType, bean)) {
                visibleMessages.add(bean);
            }
        }
        enqueuePublicChatUi(visibleMessages);
        EventBus.getDefault().post(newMsg);
    }

    /**
     * 新消息提示隐藏
     */
    private void setNewMsgGone(boolean can) {
        mRecyclerMsgNewNum = 0;
        mRecyclerMsgScroll = false;
        if (mRbHintNewMsg != null) mRbHintNewMsg.setVisibility(View.GONE);
        if (mRecyclerMsg == null) return;
        if (isFirstJoin || mMsgAllowScrolling || can) {
            if (!mPublicChatAdapter.getData().isEmpty()) {
                mRecyclerMsg.smoothScrollToPosition(mPublicChatAdapter.getDefItemCount() - 1);
            }
        }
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
                case CANCLE_BOSS_COUNTDOWN_TIMER:
                    if (mBossCountDownTimer != null) mBossCountDownTimer.cancel();
                    break;
                case COLLECT_ROOM_HINT:
                    if (getActivity() == null || getActivity().isFinishing()) return;
                    if ("Y".equals(mRoomBean.getCollect_flg())) return;
                    COLLECT_ROOM_HINT_NUM++;
                    if (COLLECT_ROOM_HINT_NUM > 2) return;
                    addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_COLLECT_ROOM_HINT).setCollectFlg(false).build(), null);
//                    mHandler.sendEmptyMessageDelayed(COLLECT_ROOM_HINT, 10 * 60 * 1000); //取消第二次展示 收藏房间的消息
                    break;
                case ROOM_SHOW_NOTICE_POP_AUTO:
                    Hawk.put(HnConstants.Setting.ROOM_SHOW_NOTICE_ROOM_ID, mRoomId);
                    if (Hawk.contains(HnConstants.GuideSetting.Guide_Room_Normal)) {
                        if (!TextUtils.isEmpty(mRoomBean.getRoom_notice_title())) {
                            showNoticePop(mIvNoticeTitle, true);
                        }
                    }
                    break;
                case ROOM_TO_SEAT_AUTO:
                    if (getMineMicSeatPosition() < 0 && !mRoomBean.getWait_flg()) {
                        addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_HINT_TO_SEAT).build(), null);
                    }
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
        boolean isOnMic = false;
        for (int i = 0; i < mRoomBean.getRoom_seat().size(); i++) {


            if (TtRoomConstans.ROOM_SMALL_CIRCLE.equals(mRoomBean.getRoom_category())) {

            } else {
                if (!"0".equals(mRoomBean.getRoom_seat().get(i).getRoom_seat_number()) && !(TtRoomConstans.BOSS_SEAT_NUMBER + "").equals(mRoomBean.getRoom_seat().get(i).getRoom_seat_number())) {
                    mMicData.add(new HnMicSeatVacancy(mRoomBean.getRoom_seat().get(i)));
                }
            }
            if (HnUserControl.getInstance().isMe(mRoomBean.getRoom_seat().get(i).getUser_id())) {
                isOnMic = true;
//                setMineSeatPostion(new Integer(mRoomBean.getRoom_seat().get(i).getRoom_seat_number()));

                if ("Y".equals(mRoomBean.getRoom_seat().get(i).getRoom_seat_voice_flg())) {
                    MINE_MIC_SERVER_OPEN = true;
                    setUpMicSeat(Integer.parseInt(mRoomBean.getRoom_seat().get(i).getRoom_seat_number()), true, false);
                } else {
                    MINE_MIC_SERVER_OPEN = false;
                    setUpMicSeat(Integer.parseInt(mRoomBean.getRoom_seat().get(i).getRoom_seat_number()), false, false);
                }
            }


        }

        if (mMineSeatPosition != -1 && !isOnMic) {
            //之前卖麦位上，新的麦位数据没有自己，自动下麦
            setDownMicSeat(true);
        }

        if (mSeatFragment != null) mSeatFragment.seatMicSeatDate(mMicData);


    }

    /**
     * 换麦消息会携带最新的用户资料；换位后补齐新麦位的彩色昵称，避免只交换旧麦位数据。
     */
    private void syncChangedMicSeatColorfulNickname(HnRoomImMsgEntity entity, int newSeat) {
        if (entity == null || entity.getData() == null || mSeatFragment == null
                || newSeat <= 0 || newSeat > 8 || entity.getData().getFuser() == null) {
            return;
        }
        List<HnMicSeatVacancy> micData = mSeatFragment.getMicSeatUserData();
        int position = newSeat - 1;
        if (micData == null || position >= micData.size()) return;

        HnMicSeatVacancy vacancy = micData.get(position);
        if (vacancy == null || vacancy.getSeat() == null
                || !TextUtils.equals(vacancy.getSeat().getUser_id(), entity.getData().getFuser().getUser_id())) {
            return;
        }
        vacancy.getSeat().setUser_colorful_nickname(
                entity.getData().getFuser().getUser_colorful_nickname());
        mSeatFragment.notifyChangedMicSeat(micData, position);
    }


    /**
     * 设置房间信息
     */
    private void setRoomMessage() {
        if (mActivity == null || mRoomBean == null) return;
        updataMarqueeData();
    }


    /**
     * 设置主持位置信息
     */
    private void setHostMessage(TtEnterRoomMessageModel.DBean.RoomSeatBean hostMessage) {
        setHostMessage(hostMessage, false);
    }

    private void setHostMessage(TtEnterRoomMessageModel.DBean.RoomSeatBean hostMessage, boolean upMic) {
        if (hostMessage != null
                && HnUserControl.getInstance().isMe(hostMessage.getUser_id())
                && hostMessage.getUser_colorful_nickname() == null
                && HnUserControl.getInstance().getUserInfo() != null) {
            hostMessage.setUser_colorful_nickname(
                    HnUserControl.getInstance().getUserInfo().getUser_colorful_nickname());
        }
        mHostMessage = hostMessage;
        if (mActivity == null || mIvHost == null) return;
        if (mHostMessage == null || !mHostMessage.haveUser()) {

            FrescoExtKt.setControllerDefRes(mIvHost, R.drawable.icon_room_mic_anchor);
            mTvName.setTextColor(ContextCompat.getColor(mActivity, R.color.comm_text_color_white));
            mTvName.setText(HnUiUtils.getString(R.string.now_no_host));
            mIvMicHostEmoji.setVisibility(View.GONE);
            mHostMessage.getEmojiEmojiIds().clear();
            mHostMessage.getMagicalUrls().clear();
            mSVGASpeak.setVisibility(View.GONE);
            mTvHostType.setVisibility(View.VISIBLE);
            mSVGASpeak.stopAnimation(true);
            mSVGASpeak.clearAnimation();
            mIvHeadWear.setVisibility(View.GONE);
            mSVGASpeak.clear();
            mIvHeadWear.unbind();
        } else {
            FrescoExtKt.setControllerRoomHead(mIvHost, mHostMessage.getUser_avatar());
            if ("Y".equals(mHostMessage.getIs_last_month_super_user())) {
                mTvName.setTextColor(ContextCompat.getColor(mActivity, R.color.super_rich_in_room));
            } else {
                mTvName.setTextColor(ContextCompat.getColor(mActivity, R.color.comm_text_color_white));
            }
            mTvName.setText( HnColorfulNicknameUtil.buildNickname(mHostMessage.getUser_nickname(), mHostMessage.getUser_colorful_nickname()));
            mSVGASpeak.setVisibility(View.VISIBLE);
            mTvHostType.setVisibility(View.GONE);
            setSvgaSpeakHalo(mSVGASpeak, mHostMessage.getUser_sound_wave_source(), true);

            if (!TextUtils.isEmpty(mHostMessage.getUser_frame_source()) || !TextUtils.isEmpty(mHostMessage.getUser_avatar_frame_svga())) {
                mIvHeadWear.setVisibility(View.VISIBLE);
                mIvHeadWear.loadUrl(mHostMessage.getUser_frame_source(), CommonUtil.getCompleteUserAvatarFrameSvga(mHostMessage.getUser_avatar_frame_svga()));
            } else {
                mIvHeadWear.setVisibility(View.GONE);
                mIvHeadWear.unbind();
            }

            if (HnUserControl.getInstance().isMe(mHostMessage.getUser_id()) && upMic) {
                MINE_MIC_SERVER_OPEN = true;
                if (isFirstJoin) {
                    setMineMicOpen(true);
                    setUpMicSeat(0, true, false);
                } else {
                    setMineMicOpen(MINE_MIC_OPEN);
                    setUpMicSeat(0, MINE_MIC_OPEN, false);
                }
            }

        }
        setWaitMicNum();
        setWaitBossMicNum();
        startHostTimer();
        setHostHeart();
        setBossOrderShow();
        mTvRoomPattedRule.setVisibility((isPattedRoom()|| isBiding()) ? View.VISIBLE : View.GONE);
        if (isPattedRoom()) {
            mRlPattedStep.setVisibility(View.VISIBLE);
            bidingViewBinding = null;
            bidingRoomSpace.setVisibility(View.GONE);
            mRlBidingStep.setVisibility(View.GONE);
            if (mLlCamption.getVisibility() != View.GONE) {
                mLlCamption.setVisibility(View.GONE);
            }
            changePattedStepState(Integer.parseInt(mRoomBean.getRoom_step()));
        } else if (isOrderOrCircle()) {
            bidingViewBinding = null;
            bidingRoomSpace.setVisibility(View.GONE);
            mRlBidingStep.setVisibility(View.GONE);
            mRlPattedStep.setVisibility(View.GONE);
            if (mLlCamption.getVisibility() != View.VISIBLE) {
                mLlCamption.setVisibility(View.VISIBLE);
            }
        } else if (isBiding()) {
            mRlPattedStep.setVisibility(View.GONE);
            if (mLlCamption.getVisibility() != View.GONE) {
                mLlCamption.setVisibility(View.GONE);
            }
            if (mRlBidingStep.getVisibility() == View.VISIBLE) return;
            mRlBidingStep.setVisibility(View.VISIBLE);
            bidingRoomSpace.setVisibility(View.VISIBLE);
            bidingViewBinding = new BidingViewBinding(mRlBidingStep);
            bidingViewBinding.setData(mMineSeatPosition, mRoomBean.getRoom_step(), mRoomBean.getBiding_count_down_duration());
            bidingViewBinding.setListener(new BidingViewClickListener() {

                @Override
                public void onClickEnd() {
                    mRoomBiz.bidingRoomEnd(mRoomId);
                }

                @Override
                public void onClickTime() {
                    mRoomBiz.bidingRoomAddTime(mRoomId);
                }

                @Override
                public void onClickRelation() {
                    mRoomBiz.getBidingRoomConfig(mRoomId);
                }
            });
        }
    }

    private void initQuickStartGame() {
        if (ivQuickStartGameEnter == null || flQuickStartGame == null || flQuickStartGameContent == null) {
            return;
        }
        ivQuickStartGameEnter.setVisibility(View.GONE);
        mQuickStartGameViewModel = new QuickStartGameViewModel();
        mQuickStartGameViewModel.gameViewLiveData.observe(getViewLifecycleOwner(), this::setQuickStartGameView);
        mQuickStartGameViewModel.setOnSudGameCallback(new QuickStartGameViewModel.OnSudGameCallback() {
            @Override
            public void onGameLoadingProgress(int stage, int retCode, int progress) {
                if (tvQuickStartGameLoading == null) {
                    return;
                }
                tvQuickStartGameLoading.post(() -> {
                    if (retCode == 0) {
                        tvQuickStartGameLoading.setText("游戏加载中..." + progress + "%");
                        if (progress >= 100) {
                            notifySudCurrentMicrophoneState();
                        }
                    } else {
                        tvQuickStartGameLoading.setText("游戏加载失败(" + retCode + ")");
                    }
                });
            }

            @Override
            public void onGameMGCommonSelfClickJoinBtn(ISudFSMStateHandle handle, SudMGPMGState.MGCommonSelfClickJoinBtn model) {
                ISudFSMStateHandleUtils.handleSuccess(handle);
                int seatIndex = model == null ? -1 : model.seatIndex;
                setSudGameJoined(true);
                mQuickStartGameViewModel.notifyAPPCommonSelfInV2(true, seatIndex, true, 1);
            }

            @Override
            public void onGameMGCommonSelfClickCancelJoinBtn() {
                setSudGameJoined(false);
            }

            @Override
            public void onGameMGCommonSelfMicrophone(boolean isOn, int state) {
                if (mQuickStartGameViewModel == null) {
                    return;
                }
                mSudMicrophoneRequested = isOn;
                HnLogUtils.d("QuickStartGame", "onGameMGCommonSelfMicrophone isOn ==>> " + isOn + ", state ==>> " + state);
                if (mActivity == null || mActivity.isFinishing()) {
                    return;
                }
                mActivity.runOnUiThread(() -> {
                    if (isOn) {
                        if (isSudGameAudioActive()) {
                            startSudAudioPush();
                        }
                    } else {
                        stopSudAudioPush(false);
                    }
                });
            }

            @Override
            public void onGameMGCommonGameSendBurstWord(String text) {
                if (mQuickStartGameViewModel == null || TextUtils.isEmpty(text)) {
                    return;
                }
                HnLogUtils.d("QuickStartGame", "onGameMGCommonGameSendBurstWord text ==>> " + text);
                mQuickStartGameViewModel.notifyAPPCommonGameSendBurstWord(text);
            }

            @Override
            public void onPlayerMGCommonPlayerIn(String userId, boolean isIn) {
                if (!TextUtils.isEmpty(mSudCurrentUid) && TextUtils.equals(mSudCurrentUid, userId)) {
                    setSudGameJoined(isIn);
                }
            }

            @Override
            public void onPlayerMGCommonPlayerPlaying(String userId, boolean isPlaying, String gameRoundId) {
                if (!TextUtils.isEmpty(mSudCurrentUid) && TextUtils.equals(mSudCurrentUid, userId)) {
                    setSudGamePlaying(isPlaying);
                }
            }
        });

        if (tvQuickStartGameClose != null) {
            ExtKt.onClick(tvQuickStartGameClose, 1000, view -> {
                closeQuickStartGame();
                return null;
            });
        }
    }

    private void notifySudCurrentMicrophoneState() {
        if (mQuickStartGameViewModel == null) {
            return;
        }
        mQuickStartGameViewModel.notifyAPPCommonSelfMicrophone(mSudGameVoicePublishing, mSudAudioDisabled);
    }

    private void startSudAudioPush() {
        if (mActivity == null || mActivity.isFinishing() || mQuickStartGameViewModel == null) {
            return;
        }
        AndPermission.with(mActivity)
                .runtime()
                .permission(Permission.Group.MICROPHONE)
                .rationale(new RuntimeRationale())
                .onGranted(new Action<List<String>>() {
                    @Override
                    public void onAction(List<String> data) {
                        if (mActivity == null || mActivity.isFinishing() || mQuickStartGameViewModel == null) {
                            return;
                        }
                        mSudAudioDisabled = false;
                        mActivity.runOnUiThread(() -> startSudGameVoicePublish());
                    }
                })
                .onDenied(new Action<List<String>>() {
                    @Override
                    public void onAction(List<String> permissions) {
                        mSudAudioDisabled = true;
                        if (mQuickStartGameViewModel != null) {
                            mQuickStartGameViewModel.notifyAPPCommonSelfMicrophone(false, true);
                        }
                        if (getActivity() != null) {
                            HnCheckPermissionUtil.getInstance().showToSettingDialog(getActivity(), String.format(HnUiUtils.getString(R.string.message_permission_always_failed), TextUtils.join("\n", Permission.transformText(getActivity(), permissions))));
                        }
                    }
                })
                .start();
    }

    private void startSudGameVoicePublish() {
        if (mSudGameVoicePublishing || !isSudGameAudioActive() || !mSudMicrophoneRequested
                || mQuickStartGameViewModel == null || TextUtils.isEmpty(mRoomId)) {
            notifySudCurrentMicrophoneState();
            return;
        }
        try {
            if (!muteRoomMicForSudAudio()) {
                mSudAudioDisabled = true;
                notifySudCurrentMicrophoneState();
                return;
            }
            mSudGameStreamId = TtZegoInit.buildSudGameStreamId(mRoomId, mSudGameCode, HnUserControl.getInstance().getUserId());
            if (TextUtils.isEmpty(mSudGameStreamId)) {
                mSudAudioDisabled = true;
                stopSudAudioPush(false);
                notifySudCurrentMicrophoneState();
                return;
            }
            boolean publishStarted = TtZegoInit.getInstance().startPublishingSudGameStream(mSudGameStreamId, mRoomId);
            if (!publishStarted) {
                mSudGameStreamId = null;
                mSudAudioDisabled = true;
                stopSudAudioPush(false);
                notifySudCurrentMicrophoneState();
                return;
            }
            mSudGameVoicePublishing = true;
            mSudAudioDisabled = false;
            startPlayingSudGameStreams();
            HnLogUtils.d("QuickStartGame", "Sud game voice publish started streamId ==>> " + mSudGameStreamId);
            notifySudCurrentMicrophoneState();
        } catch (Exception e) {
            HnLogUtils.e("QuickStartGame", "Sud game voice publish start failed ==>> " + e.getMessage());
            mSudAudioDisabled = true;
            mSudGameVoicePublishing = false;
            stopSudAudioPush(false);
            if (mQuickStartGameViewModel != null) {
                mQuickStartGameViewModel.notifyAPPCommonSelfMicrophone(false, true);
            }
        }
    }

    private void stopSudAudioPush(boolean restoreRoomMic) {
        if (!mSudGameVoicePublishing && !mSudRoomMicMuted) {
            notifySudCurrentMicrophoneState();
            return;
        }
        if (mSudGameVoicePublishing) {
            TtZegoInit.getInstance().stopPublishingSudGameStream();
        }
        mSudGameVoicePublishing = false;
        mSudGameStreamId = null;
        if (restoreRoomMic) {
            restoreRoomMicAfterSudAudio();
        } else {
            stopSudMainStreamAfterRound();
        }
        if (!(getMineSeatPosition() >= 0 && MINE_MIC_OPEN && MINE_MIC_SERVER_OPEN)) {
            TtZegoInit.getInstance().openMic(false);
        }
        HnLogUtils.d("QuickStartGame", "Sud game voice publish stopped");
        notifySudCurrentMicrophoneState();
    }

    private void stopSudMainStreamAfterRound() {
        if (!mSudMainStreamStarted) {
            return;
        }
        TtZegoInit.getInstance().stopPublishingSudMainStream();
        mSudMainStreamStarted = false;
        mSudMainStreamId = null;
        mSudRoomMicMuted = false;
    }

    private boolean muteRoomMicForSudAudio() {
        if (mSudRoomMicMuted) {
            return true;
        }
        mSudRoomMicOpenBeforePush = getMineSeatPosition() >= 0 && MINE_MIC_OPEN && MINE_MIC_SERVER_OPEN;
        if (mSudRoomMicOpenBeforePush) {
            TtZegoInit.getInstance().muteMainPublishStreamAudio(true);
            if (mIvMic != null) {
                mIvMic.setSelected(false);
            }
            mSudRoomMicMuted = true;
            return true;
        }
        mSudMainStreamId = TtZegoInit.buildSudMainStreamId(mRoomId, mSudGameCode, HnUserControl.getInstance().getUserId());
        if (TextUtils.isEmpty(mSudMainStreamId)) {
            return false;
        }
        mSudMainStreamStarted = TtZegoInit.getInstance().startPublishingSudMainStream(mSudMainStreamId, mRoomId);
        mSudRoomMicMuted = mSudMainStreamStarted;
        HnLogUtils.d("QuickStartGame", "prepare sud main audio stream started ==>> " + mSudMainStreamStarted + ", streamId ==>> " + mSudMainStreamId);
        return mSudMainStreamStarted;
    }

    private void restoreRoomMicAfterSudAudio() {
        if (mSudMainStreamStarted) {
            TtZegoInit.getInstance().stopPublishingSudMainStream();
        } else if (mSudRoomMicMuted && mSudRoomMicOpenBeforePush && getMineSeatPosition() >= 0 && MINE_MIC_OPEN && MINE_MIC_SERVER_OPEN) {
            TtZegoInit.getInstance().muteMainPublishStreamAudio(false);
            if (mIvMic != null) {
                mIvMic.setSelected(true);
            }
        }
        mSudMainStreamStarted = false;
        mSudMainStreamId = null;
        mSudRoomMicMuted = false;
        mSudRoomMicOpenBeforePush = false;
    }

    private void setSudGameJoined(boolean joined) {
        if (mSudGameJoined == joined) {
            return;
        }
        mSudGameJoined = joined;
        if (!joined) {
            mSudGamePlaying = false;
        }
        HnLogUtils.d("QuickStartGame", "setSudGameJoined ==>> " + joined);
        updateSudGameAudioMode();
    }

    private void setSudGamePlaying(boolean playing) {
        if (mSudGamePlaying == playing) {
            return;
        }
        mSudGamePlaying = playing;
        HnLogUtils.d("QuickStartGame", "setSudGamePlaying ==>> " + playing);
        updateSudGameAudioMode();
    }

    private boolean isSudGameAudioActive() {
        return mSudGameJoined && mSudGamePlaying;
    }

    private void updateSudGameAudioMode() {
        boolean active = isSudGameAudioActive();
        if (active) {
            startPlayingSudGameStreams();
            if (mSudMicrophoneRequested) {
                startSudAudioPush();
            }
        } else {
            stopSudAudioPush(false);
            stopPlayingSudGameStreams();
        }
    }

    private void handleSudGameStreamUpdate(String roomID, ZegoUpdateType updateType, ArrayList<ZegoStream> streamList) {
        if (streamList == null || TextUtils.isEmpty(roomID)) {
            return;
        }
        for (ZegoStream zegoStream : streamList) {
            if (zegoStream == null || TextUtils.isEmpty(zegoStream.streamID) || !TtZegoInit.isCurrentSudGameStream(zegoStream.streamID)) {
                continue;
            }
            if (TextUtils.equals(zegoStream.streamID, mSudGameStreamId)) {
                continue;
            }
            if (updateType == ZegoUpdateType.ADD) {
                addSudGameStream(zegoStream.streamID);
                if (isSudGameAudioActive()) {
                    TtZegoInit.getInstance().startPlayingStream(zegoStream.streamID, roomID);
                    HnLogUtils.d("QuickStartGame", "start play sud game stream ==>> " + zegoStream.streamID);
                } else {
                    HnLogUtils.d("QuickStartGame", "cache sud game stream, not joined ==>> " + zegoStream.streamID);
                }
            } else if (updateType == ZegoUpdateType.DELETE) {
                mSudGameStreamIds.remove(zegoStream.streamID);
                TtZegoInit.getInstance().stopPlayingStream(zegoStream.streamID);
                HnLogUtils.d("QuickStartGame", "stop play sud game stream ==>> " + zegoStream.streamID);
            }
        }
    }

    private void addSudGameStream(String streamId) {
        if (TextUtils.isEmpty(streamId) || mSudGameStreamIds.contains(streamId)) {
            return;
        }
        mSudGameStreamIds.add(streamId);
    }

    private void startPlayingSudGameStreams() {
        if (!isSudGameAudioActive() || TextUtils.isEmpty(mRoomId)) {
            return;
        }
        List<String> cachedStreams = TtZegoInit.getInstance().getSudGameStreamData();
        for (String streamId : cachedStreams) {
            if (TtZegoInit.isCurrentSudGameStream(streamId)) {
                addSudGameStream(streamId);
            }
        }
        for (String streamId : mSudGameStreamIds) {
            if (!TextUtils.isEmpty(streamId) && !TextUtils.equals(streamId, mSudGameStreamId)) {
                TtZegoInit.getInstance().startPlayingStream(streamId, mRoomId);
                HnLogUtils.d("QuickStartGame", "start play cached sud game stream ==>> " + streamId);
            }
        }
    }

    private void stopPlayingSudGameStreams() {
        for (String streamId : mSudGameStreamIds) {
            if (!TextUtils.isEmpty(streamId)) {
                TtZegoInit.getInstance().stopPlayingStream(streamId);
            }
        }
    }

    private void openQuickStartGame(String gameId, String gameCode, String sudUid, String sudCode,long mgId) {
        if (mActivity == null || mActivity.isFinishing() || TextUtils.isEmpty(mRoomId) || mQuickStartGameViewModel == null || mgId <= 0) {
            return;
        }
        if (TextUtils.isEmpty(gameCode)) {
            gameCode = gameId;
        }
        stopSudAudioPush(true);
        stopPlayingSudGameStreams();
        mSudGameJoined = false;
        mSudGamePlaying = false;
        mSudMicrophoneRequested = false;
        mSudGameVoicePublishing = false;
        mSudAudioDisabled = false;
        mSudRoomMicMuted = false;
        mSudRoomMicOpenBeforePush = false;
        mSudCurrentUid = sudUid;
        mSudGameCode = gameCode;
        mSudGameStreamId = null;
        mSudMainStreamId = null;
        mSudMainStreamStarted = false;
        mSudGameStreamIds.clear();
        TtZegoInit.setSudStreamKey(mRoomId, mSudGameCode);
        TtZegoInit.getInstance().setNormalRoomStreamPausedForSud(true);
        flQuickStartGame.setVisibility(View.VISIBLE);
        flQuickStartGame.bringToFront();
        if (tvQuickStartGameLoading != null) {
            tvQuickStartGameLoading.setText("游戏加载中...");
            tvQuickStartGameLoading.setVisibility(View.VISIBLE);
        }
        mQuickStartGameStarted = true;
        mQuickStartGameViewModel.setSudLoginInfo(sudUid, sudCode);
        mQuickStartGameViewModel.switchGame(mActivity, mRoomId, Long.parseLong(gameId),mgId);
    }

    private void setQuickStartGameView(View gameView) {
        if (flQuickStartGameContent == null) {
            return;
        }
        flQuickStartGameContent.removeAllViews();
        if (gameView == null) {
            return;
        }
        if (tvQuickStartGameLoading != null) {
            tvQuickStartGameLoading.setVisibility(View.GONE);
        }
        if (gameView.getParent() instanceof ViewGroup) {
            ((ViewGroup) gameView.getParent()).removeView(gameView);
        }
        flQuickStartGameContent.addView(gameView, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT));
        if (mQuickStartGameStarted && mQuickStartGameViewModel != null) {
            mQuickStartGameViewModel.onResume();
            if (isSudGameAudioActive() && mSudMicrophoneRequested && !mSudGameVoicePublishing) {
                startSudAudioPush();
            }
        }
    }

    private void closeQuickStartGame() {
        mQuickStartGameStarted = false;
        stopSudAudioPush(true);
        stopPlayingSudGameStreams();
        mSudGameJoined = false;
        mSudGamePlaying = false;
        mSudMicrophoneRequested = false;
        mSudCurrentUid = null;
        mSudGameCode = null;
        mSudMainStreamId = null;
        mSudMainStreamStarted = false;
        mSudGameStreamIds.clear();
        TtZegoInit.getInstance().setNormalRoomStreamPausedForSud(false);
        TtZegoInit.clearSudStreamKey();
        if (mQuickStartGameViewModel != null) {
            mQuickStartGameViewModel.destroyMG();
        }
        if (flQuickStartGameContent != null) {
            flQuickStartGameContent.removeAllViews();
        }
        if (tvQuickStartGameLoading != null) {
            tvQuickStartGameLoading.setVisibility(View.GONE);
        }
        if (flQuickStartGame != null) {
            flQuickStartGame.setVisibility(View.GONE);
        }
    }

    private void notifySudPublicTextHit(HnRoomImMsgEntity entity) {
        if (!mQuickStartGameStarted || mQuickStartGameViewModel == null || entity == null || entity.getData() == null
                || entity.getData().getFuser() == null) {
            return;
        }
        if (!HnUserControl.getInstance().isMe(entity.getData().getFuser().getUser_id())) {
            return;
        }
        mQuickStartGameViewModel.notifySudPublicTextHit(entity.getData().getContent());
    }

    private BidingViewBinding bidingViewBinding;
    private BidingRoomRelationDialog mBidingRelationDialog;
    private BidingRoomApplyDialog bidingRoomApplyDialog;

    /**
     * 设置主持位甜心值
     */
    private synchronized void setHostHeart() {
        if (mRoomBean == null || mTvHostHeart == null) return;
        if ("Y".equals(mRoomBean.getRoom_heart_stat_open_flg()) || TtRoomConstans.ROOM_CATE_FRIEND.equals(mRoomBean.getRoom_category()) || TtRoomConstans.ROOM_CATE_TEAMBATTLES.equals(mRoomBean.getRoom_category())) {
            mTvHostHeart.setVisibility(View.VISIBLE);
            mLlHostHeart.setVisibility(View.VISIBLE);
            if (mHostMessage == null)
                mHostMessage = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
            mTvHostHeart.setText(HnUtils.setRoomMicHeart(mHostMessage.getRoom_seat_heart_value() + ""));


          /*  if (!TtRoomConstans.ROOM_CATE_TEAMBATTLES.equals(mRoomBean.getRoom_category())) {
                setImageResource(R.drawable.icon_room_mic_state_coin_white);
            } else {
                setImageResource(R.drawable.icon_room_mic_state_coin_white_team);
            }*/
        } else {
            mLlHostHeart.setVisibility(View.GONE);
            mTvHostHeart.setVisibility(View.GONE);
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
                    if (mTvHostTimeCount != null) {
                        if (mHostMessage == null)
                            mHostMessage = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
                        if (mHostMessage.getRoom_seat_count_down_duration() > 0) {
                            if (View.VISIBLE != mTvHostTimeCount.getVisibility()) {
                                mTvHostTimeCount.setVisibility(View.VISIBLE);
                            }
                            mHostMessage.setRoom_seat_count_down_duration((int) (l / 1000));
                            mTvHostTimeCount.setText(l / 1000 + "s");
                        } else {
                            if (mHandler != null)
                                mHandler.sendEmptyMessage(CANCLE_HOST_COUNTDOWN_TIMER);
                            mHostMessage.setRoom_seat_count_down_duration(0);
                            if (mTvHostTimeCount != null) mTvHostTimeCount.setVisibility(View.GONE);
                        }
                    }
                }

                @Override
                public void onFinish() {
                    if (mHostMessage != null) mHostMessage.setRoom_seat_count_down_duration(0);
                    if (mTvHostTimeCount != null) mTvHostTimeCount.setVisibility(View.GONE);
                }
            };
            mHostCountDownTimer.start();
        } else {
            if (mHostMessage != null) mHostMessage.setRoom_seat_count_down_duration(0);
            mTvHostTimeCount.setVisibility(View.GONE);
        }
    }

    /**
     * 设置房间等待数量
     */
    private synchronized void setWaitMicNum() {

        if (TtRoomConstans.ROOM_MODEL_FREE.equals(mRoomBean.getRoom_live_model())) {
            if (getMineMicSeatPosition() >= 0) {
                if (mTvGoMic != null) mTvGoMic.setText("下麦");
            } else {
                if (mTvGoMic != null) mTvGoMic.setText("上麦");
            }
        } else {
            if (isBiding()){
                int mineSeatPosition = getMineSeatPosition();
                isMeOnSeat = mineSeatPosition >= 0;
                if (mineSeatPosition > 0) {
                    mTvGoMicUserNum.setVisibility(View.GONE);
                    if (mTvGoMic != null) mTvGoMic.setText("下麦");
                    return;
                }
            }
            if (mRlGoMic != null) {
                if (TtRoomConstans.BOSS_SEAT_NUMBER == getMineSeatPosition()) {
                    mRlGoMic.setVisibility(View.GONE);
                } else {
                    mRlGoMic.setVisibility(View.VISIBLE);
                }
            }

            if (mRlBossOrder != null) {
                if (TtRoomConstans.HOST_SEAT_NUMBER != getMineSeatPosition() && TtRoomConstans.BOSS_SEAT_NUMBER != getMineSeatPosition()) {
                    mRlBossOrder.setVisibility(View.GONE);
                } else {
                    if (TtRoomConstans.ROOM_CATE_ORDER.equals(mRoomBean.getRoom_category())) {
                        mRlBossOrder.setVisibility(View.VISIBLE);
                    } else {
                        mRlBossOrder.setVisibility(View.GONE);
                    }
                }
            }


            if (mRoomBean.getNew_room_seat_wait_count().getOrdinary() < 0) {
                mRoomBean.getNew_room_seat_wait_count().setOrdinary(0);
            }

            if (TtRoomConstans.ROOM_CATE_ORDER.equals(mRoomBean.getRoom_category())) {
                if (mTvGoMic != null) mTvGoMic.setText("试音");
            } else {
                if (mTvGoMic != null) mTvGoMic.setText("上麦");
            }
            if (mSeatFragment != null)
                mSeatFragment.setWaitNumState(mRoomBean.getNew_room_seat_wait_count().getOrdinary() + "", -1, mRoomBean.getNew_wait_location());
            if (mTvGoMicUserNum == null) return;
            if (getMineSeatPosition() == 0) {
                mTvGoMicUserNum.setText(mRoomBean.getNew_room_seat_wait_count().getNormalWaitNum());
                mTvGoMicUserNum.setVisibility(View.VISIBLE);
            } else if (TtRoomConstans.isRoomWaitNormal(mRoomBean.getNew_wait_location())) {
                mTvGoMicUserNum.setVisibility(View.VISIBLE);
                mTvGoMicUserNum.setText(mRoomBean.getNew_room_seat_wait_count().getNormalWaitNum());
            } else if (getMineSeatPosition() > 0 && TtRoomConstans.BOSS_SEAT_NUMBER != getMineSeatPosition()) {
                mTvGoMicUserNum.setVisibility(View.GONE);
                if (mTvGoMic != null) mTvGoMic.setText("下麦");
            } else {
                mTvGoMicUserNum.setVisibility(View.GONE);

            }
        }
    }

    /**
     * 设置自己的位置
     */
    private void setMineSeatPostion(int seatPosition) {
        this.mMineSeatPosition = seatPosition;
        if (getActivity() == null) return;
        ((HnRoomActivity) getActivity()).setMineSeatPosition(mMineSeatPosition);
        if (mSeatFragment != null && TtRoomConstans.HOST_SEAT_NUMBER == seatPosition && mRoomBean != null && mSeatFragment instanceof HnOrderMicSeatFragment && TtRoomConstans.ROOM_CATE_ORDER.equals(mRoomBean.getRoom_category())) {
            ((HnOrderMicSeatFragment) mSeatFragment).changeOrderBossHeader();
        }
        HnUserControl.getInstance().setCanChangeSeatMic(mRoomBean.getRoom_category(), mMineSeatPosition, mRoomBean.getRoom_step());
        if (bidingViewBinding != null)
            bidingViewBinding.setData(mMineSeatPosition, mRoomBean.getRoom_step(), null);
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
        if (getActivity() != null && getActivity() instanceof HnRoomActivity) {
            ((HnRoomActivity) getActivity()).setRoomCollect(mRoomBean.getCollect_flg());
        }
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

                for (int i = 0; i < mPublicChatAdapter.getData().size(); i++) {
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

    private void showPkInviteDialog() {
        if (getMineMicSeatPosition() == 0 || TtRoomConstans.userIsOwner(mRoomBean.getUser_role_flg())) {

            mIvPkInvite.setVisibility(View.GONE);
            mTvPkInviteNum.setVisibility(View.GONE);
            mRoomPkInviteNum = 0;
            if (mFramePk.getVisibility() == View.VISIBLE) {
                HnToastUtils.showCenterToast(R.string.now_in_pk_please_finish_this_pk);
                return;
            }

            HnRoomPkDialog.newInstance(true, mRoomId).show(getFragmentManager(), "pkDialogShow");
        }
    }

    @OnClick({R.id.mIvPublicChat, R.id.mIvMic, R.id.mIvMore, R.id.mRlGoMic, R.id.mRbHintNewMsg, R.id.mIvGruadRank, R.id.mIvGift, R.id.mIvHost, R.id.mIvNoticeTitle, R.id.moonDropEntry, R.id.mIvShareMusic, R.id.mIvPrivateMsg, R.id.mTvGoOtherRoom, R.id.mIvGiftLog, R.id.mIvBossHead, R.id.mRlBossOrder, R.id.mRlAllRedpacket, R.id.mIvPattedStart, R.id.hslCamption, R.id.mIvPkInvite, R.id.tvRoomHotValue, R.id.ivEmotion, R.id.mTvRoomPattedRule, R.id.mIvAddPattedTime, R.id.mIvSetPattedFinish, R.id.mIvSetPattedGx2})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.moonDropEntry:
//                new MoonDropDialog(mActivity, moonDropData).show();
                break;
            case R.id.mIvPattedStart:
                mRoomBiz.startPattedRoomStep(mRoomBean.getRoom_id());
                break;
            case R.id.mIvAddPattedTime:
                mRoomBiz.addPattedRoomTime(mRoomBean.getRoom_id());
                break;
            case R.id.mIvSetPattedFinish:
                mRoomBiz.setPattedRoomFinishTime(mRoomBean.getRoom_id());
                break;
            case R.id.mIvSetPattedGx2:
                mRoomBiz.getPattedRoomGxInfo(mRoomBean.getRoom_id());
                break;
            case R.id.mTvRoomPattedRule:
                if (isBiding()) {
                    Router.Companion.openScene(mActivity, RoutePath.bidingRule, null);
                    return;
                }
                if (HnUserControl.getInstance().isMe(mRoomBean.getRoom_owner_info().getUser_id())) {
                    HnRoomPattedRuleActivity.luncher(mActivity, "10");
                } else {
                    HnRoomPattedRuleActivity.luncher(mActivity, mRoomBean.getRoom_owner_info().getUser_id());
                }
                break;
            case R.id.ivEmotion:
                if (!showCanClickTouch()) return;
                judgeLoginReconnect();
                HnRoomMicEmojiDialog.newInstance(mRoomId).show(mActivity.getSupportFragmentManager(), "micEmoji");
                break;
            case R.id.tvRoomHotValue:
                if (showCanClickTouch()) {
                    HnRoomFreeGiftRankDialog.getInstance(mRoomId).setOnEnterOtherRoomListener(new HnRoomFreeGiftRankDialog.OnEnterOtherRoomListener() {
                        @Override
                        public void onEnter(String roomId) {
                            if (!TextUtils.isEmpty(roomId) && !mRoomId.equals(roomId)) {
                                HnRoomEnterActivity.luncher(mActivity, roomId, false, "", null);
                            }
                        }
                    }).show(mActivity.getSupportFragmentManager(), "freeGiftRank");
                }
                break;
            case R.id.mIvPkInvite:
                showPkInviteDialog();
                break;
            case R.id.hslCamption:
                if (!TtRoomConstans.ROOM_ROLE_NORMAL.equals(mRoomBean.getUser_role_flg())) {
                    //不是一般用户
                    if (!showCanClickTouch()) return;
                    showCamptionDialog();
                } else {
                    if (camptionBean == null) {
                        HnToastUtils.showCenterToast("暂无冠名");
                    } else {
                        showUserDialog(camptionBean.getUser_id());
                    }

                }
                break;
            case R.id.mTvGoOtherRoom:
                if (!showCanClickTouch()) return;
                if (!TextUtils.isEmpty(mNowRedpacketAllRoomId) && !"0".equals(mNowRedpacketAllRoomId) && !mRoomId.equals(mNowRedpacketAllRoomId)) {
                    HnRoomEnterActivity.luncher(getActivity(), mNowRedpacketAllRoomId, false, "", "");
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
                        if (bean == null) {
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

            case R.id.mIvGruadRank:
                if (mHostMessage == null || !mHostMessage.haveUser()) return;
                HnRoomGuardRankActivity.luncher(mActivity, mRoomId, mHostMessage, mRoomBean.getRoom_total_radio_guard());
                break;
//            case R.id.mIvRoomeEgg:
////                if (View.VISIBLE != mIvRoomeEgg.getVisibility()) return;
//                judgeLoginReconnect();
//                HnEggFrenzyDialog.newInstance(mRoomId).show(mActivity.getSupportFragmentManager(), "eggFrenzy");
//                break;
            case R.id.mIvBossNeed:
                if (!showCanClickTouch()) return;
                bossNeedClick();
                break;
            case R.id.mIvGiftLog:
                HnRoomGiftActivity.luncher(mActivity, mRoomId);
                break;

            case R.id.mIvPrivateMsg:
                if (!showCanClickTouch()) return;
                judgeLoginReconnect();

                mIvPrivateMsg.setSelected(false);
                HnRoomMsgListDialog.newInstance(true, mRoomId).setOnItemClickListener(new HnRoomMsgListDialog.OnItemClickListener() {
                    @Override
                    public void onClick(boolean isChat, HnMessageListDataModel.DBean.UserDialogBean bean) {
                        if (isChat) {
                            HnRoomMsgChatDialog.newInstance(new HnChatFriendMsgBean(bean.getUser_id(), bean.getUser_avatar(), bean.getUser_nickname(), bean.getUser_frame_source(), bean.getUser_bubble_info()), bean.getUserShowNew(), mRoomId, true).show(mActivity.getSupportFragmentManager(), "msgChat");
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
                setNewMsgGone(true);
                break;

            case R.id.mIvShareMusic:
                //音乐弹窗
//                HnRoomMusicActivity.luncher(mActivity, mPlayMusicInfo, getMineSeatPosition() == 0 ? MINE_MIC_OPEN : true);
                showMusicPlayDialog();
                break;
            case R.id.mIvPublicChat:
//                Hawk.delete(TtRoomConstans.MUSIC_NEW_DATA);
                if (getActivity() == null) return;
                if (((HnRoomActivity) getActivity()).ismIsShutUp()) {
                    mActivity.setTipDialog(HnUiUtils.getString(R.string.you_have_notcan_send_chat), HnTipDialog.Builder.ICON_TYPE_FAIL);
                } else {
                    showInputMsgDialog(false);
                }
                break;
            case R.id.mIvMic:
                if (!showCanClickTouch()) return;
                AndPermission.with(getActivity()).runtime().permission(Permission.Group.MICROPHONE).rationale(new RuntimeRationale()).onGranted(new Action<List<String>>() {
                    @Override
                    public void onAction(List<String> data) {
                        if (getActivity() == null) return;

                        if (getMineSeatPosition() >= 0) {
                            if (MINE_MIC_SERVER_OPEN) {
                                if (MINE_MIC_OPEN) {
                                    setMicMuteState(false, true);
                                    HnToastUtils.showCenterToast("已闭麦");
                                } else {
                                    setMicMuteState(true, true);
                                    HnToastUtils.showCenterToast("已开麦");
                                }
                            } else {
                                HnToastUtils.showCenterToast("你已被管理闭麦");
                            }
                        }
                    }
                }).onDenied(new Action<List<String>>() {
                    @Override
                    public void onAction(List<String> permissions) {
                        // 这些权限被用户总是拒绝。
                        if (getActivity() == null) return;
                        HnCheckPermissionUtil.getInstance().showToSettingDialog(getActivity(), String.format(HnUiUtils.getString(R.string.message_permission_always_failed), TextUtils.join("\n", Permission.transformText(getActivity(), permissions))));
                    }
                }).start();
                break;

            case R.id.mIvMore:
                showMoreFunDialog();
                break;
            case R.id.mRlGoMic:
                if (!showCanClickTouch()) return;
                if (TtRoomConstans.ROOM_MODEL_FREE.equals(mRoomBean.getRoom_live_model())) {
                    //自由麦随机上麦 下麦
                    if (getMineMicSeatPosition() >= 0) {
                        //在麦上就 下麦
                        mRoomBiz.setLeaveMicSeat(mRoomId, -1, false);
                    } else {
                        if (isBiding()){
                            //自动排7号麦
                            for (int i = 0; i < mRoomBean.getRoom_seat().size(); i++) {
                                TtEnterRoomMessageModel.DBean.RoomSeatBean seat = mRoomBean.getRoom_seat().get(i);
                                if (seat == null) continue;
                                if ("7".equals(seat.getRoom_seat_number()) && !seat.haveUser()) {
                                    mRoomBiz.setGoToSeat(mRoomId, "7");
                                    return;
                                }
                            }
                            HnToastUtils.showCenterToast("当前麦位已满");
                            return;
                        }
                        String micPos = getRandomMicPos();
                        if ("-1".equals(micPos)) {
                            HnToastUtils.showCenterToast("当前麦位已满");
                            return;
                        }
                        onGotoMicSeat(micPos);
//                        mRoomBiz.setGoToSeat(mRoomId, micPos);
                    }

                } else {
                    if (isBiding() && getMineMicSeatPosition() == 9) {
                        mRoomBiz.setLeaveMicSeat(mRoomId, -1, false);
                        return;
                    }
                    waitMicSeatButtonClick();
                }
                break;
            case R.id.mIvGift:
                if (getActivity() == null) return;
                if (!showCanClickTouch()) return;
                ((HnRoomActivity) getActivity()).showGiftDialog(mFreeGiftPacketPopShow);
                mFreeGiftPacketPopShow = false;
                break;
            case R.id.mRlBossOrder:
                if (mRoomBean == null) return;
                if (!showCanClickTouch()) return;
                clickBossApply();
                break;
            case R.id.mIvBossHead://boss头像
                if (mRoomBean == null) return;
                clickBossSeat();
                break;
            case R.id.mIvHost://主持头像
                if (mRoomBean == null) return;
                clickHostSeat();
                break;
            case R.id.mIvNoticeTitle:
                if (mRoomBean == null) return;

                if (TtRoomConstans.userIsManage(mRoomBean.getUser_role_flg())) {
                    HnRoomNoticeSetActivity.luncher(mActivity, mRoomId, mRoomBean.getRoom_notice_title(), mRoomBean.getRoom_notice_word());
                } else if (!TextUtils.isEmpty(mRoomBean.getRoom_notice_word())) {
                   /* HnRoomNoticeDialog.newInstance(mRoomBean.getRoom_notice_title(),
                            mRoomBean.getRoom_notice_word())
                            .show(mActivity.getSupportFragmentManager(), "notice");*/
                    showNoticePop(view, false);
                }

                break;
        }
    }

    public void bossNeedClick() {
        if (mRoomBean != null && TtRoomConstans.ROOM_CATE_ORDER.equals(mRoomBean.getRoom_category())) {
            if (mHostMessage != null && HnUserControl.getInstance().isMe(mHostMessage.getUser_id())) {
                if (mOrderBean != null && mOrderBean.haveId()) {
                    showBossOrderMessage();
                } else if (mBossMessage != null && mBossMessage.haveUser()) {
                    mRoomBiz.getOrderSkillList();
                } else {
//                    HnToastUtils.showToastShort("还没有老板上麦哦");
                    mRoomBiz.getOrderSkillList();
                }
            } else if (mOrderBean != null && mOrderBean.haveId()) {
                showBossOrderMessage();
            }
        }
    }

    private void clearPublicData() {
        clearPendingPublicChatUi();
        mPublicData.clear();
        mPublicChatAdapter.getData().clear();
        mPublicChatAdapter.notifyDataSetChanged();
        addPublicChatSysData(true);

    }

    /**
     * 更多功能弹窗
     */
    private void showMoreFunDialog() {
        if (mActivity == null || mActivity.isFinishing()) {
            return;
        }
        boolean isAdmin = false;
        if (TtRoomConstans.userIsManage(mRoomBean.getUser_role_flg())) isAdmin = true;
        HnRoomMoreFunDialog.newInstance(mRoomId, isAdmin, mRoomBean.getRoom_welcome_word(), mRoomBean.getRoom_heart_stat_open_flg(), mRoomBean.getRoom_owner_info().getUser_id(), mRoomBean.getRoom_sign_flg(), getMineMicSeatPosition(), mRoomBean.getUser_role_flg(), mPkFragment == null ? 0 : mPkFragment.getStep(), "Y".equals(mRoomBean.getCan_pk_flg()), !(mRoomBean == null || !"Y".equals(mRoomBean.getRoom_game_flg())), mRoomBean.getRoom_background_img(), mRoomBean.getRoom_background_source()).setOnSmallOrAnimListener(new HnRoomMoreFunDialog.OnSmallOrAnimListener() {
            @Override
            public void onClickNotify(boolean isAnim) {

                if (isAnim) {
                    if (!HnPrefUtils.getBoolean(HnConstants.Setting.ROOM_NOTIFY_OPEN, true)) {
                        if (getActivity() != null && getActivity() instanceof HnRoomActivity) {
                            ((HnRoomActivity) getActivity()).clearRoomNotifyAnim();
                        }
                    }
                }
            }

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
                    case "clearHeart":
                        CommDialog.newInstance(mActivity).setContent("是否一键清空心动值").setRightText("确认").setLeftText("取消").setClickTwoListener(new CommDialog.TwoSelDialog() {
                            @Override
                            public void leftClick() {
                            }

                            @Override
                            public void rightClick() {
                                if (mRoomBiz != null) {
                                    mRoomBiz.resetMicHeartCoin(mRoomId, "-1");
                                }
                            }
                        }).setTitleHint("清空心动值").show();
                        break;
                    case "roomMicEmoji":
                        judgeLoginReconnect();
                        HnRoomMicEmojiDialog.newInstance(mRoomId).show(mActivity.getSupportFragmentManager(), "micEmoji");
                        break;
                    case "roomMute":
                        setRoomSoundState();
                        break;
                    case "soundEff":
                        if (!showCanClickTouch()) return;
                        HnRoomSoundEffectDialog.newInstance(mRoomId).show(getFragmentManager(), "");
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
            public void onClick(boolean isAnim) {
                if (isAnim) {
                    if (HnPrefUtils.getBoolean(HnConstants.Setting.ROOM_ANIM_OPEN, true)) {
                        //  打开特效
                        mRoomAnimOpen = true;
                        mRoomGiftLayout.setVisibility(View.VISIBLE);
                        if (getActivity() != null) {
                            ((HnRoomActivity) getActivity()).showBigGift(true);
                        }
                        if (mSeatFragment != null) {
                            mSeatFragment.openHeadSvga(true);
                        }
                    } else {
                        //  关闭特效
                        mRoomAnimOpen = false;
                        mRoomGiftLayout.setVisibility(View.GONE);
                        if (mGiftRoomManager != null) mGiftRoomManager.clear();
                        if (getActivity() != null) {
                            ((HnRoomActivity) getActivity()).showBigGift(false);
                        }
                        if (mGiftAnimationControl != null) mGiftAnimationControl.clearData();

                        if (mSeatFragment != null) {
                            mSeatFragment.openHeadSvga(false);
                        }
                    }
                } else {
                    if (getActivity() == null) return;
                    // 最小化
                    ((HnRoomActivity) getActivity()).smallRoom();
                }
            }
        }).show(mActivity.getSupportFragmentManager(), "moreFun");
    }

    private void showRoomVolDialog() {
        if (mActivity == null || mActivity.isFinishing()) {
            return;
        }
        HnRoomVolDialog.Companion.getInstance().show(getChildFragmentManager());
    }

    private ZegoMusicPlayer getMusicPlayer() {
        if (mMusicManager == null) {
            mMusicManager = ZegoMusicPlayer.getInstance();
        }
        return mMusicManager;
    }

    private void showMusicPlayDialog() {
        if (!showCanClickTouch()) {
            return;
        }
        if (mActivity == null || mActivity.isFinishing()) {
            return;
        }
        HnMusicHomeDialog.Companion.getInstance().show(getChildFragmentManager());
    }

    private void showCamptionDialog() {
        HnRoomCamptionDialog.newInstance(mRoomId).setOnCamptionListener(new HnRoomCamptionDialog.OnCamptionListener() {
            @Override
            public void onSureClick() {

            }
        }).show(getChildFragmentManager(), "camptionDialog");
    }

    private ArrayList<TtEnterRoomMessageModel.DBean.RoomSeatBean> mAllMicUserData = new ArrayList<>();

    public synchronized ArrayList<TtEnterRoomMessageModel.DBean.RoomSeatBean> getMicSeatUser() {
        mAllMicUserData.clear();
        if (mHostMessage != null && mHostMessage.haveUser() && !HnUserControl.getInstance().isMe(mHostMessage.getUser_id())) {
            mAllMicUserData.add(new TtEnterRoomMessageModel.DBean.RoomSeatBean(mHostMessage.getUser_id(), mHostMessage.getUser_avatar(), mHostMessage.getUser_nickname(), mHostMessage.getRoom_seat_number()));
        }
        boolean bossAdded = false;
        List<HnMicSeatVacancy> mMicData = getMicSeatUserData();
        for (int i = 0; i < mMicData.size(); i++) {
            if (mMicData.get(i).getSeat() != null && mMicData.get(i).getSeat().haveUser() && !HnUserControl.getInstance().isMe(mMicData.get(i).getSeat().getUser_id())) {
                if ("9".equals(mMicData.get(i).getSeat().getRoom_seat_number())){
                    bossAdded = true;
                }
                mAllMicUserData.add(new TtEnterRoomMessageModel.DBean.RoomSeatBean(mMicData.get(i).getSeat().getUser_id(), mMicData.get(i).getSeat().getUser_avatar(), mMicData.get(i).getSeat().getUser_nickname(), mMicData.get(i).getSeat().getRoom_seat_number()));
            }
        }
        if (!bossAdded) {
            if (mBossMessage != null && mBossMessage.haveUser() && !HnUserControl.getInstance().isMe(mBossMessage.getUser_id())) {
                mAllMicUserData.add(new TtEnterRoomMessageModel.DBean.RoomSeatBean(mBossMessage.getUser_id(), mBossMessage.getUser_avatar(), mBossMessage.getUser_nickname(), mBossMessage.getRoom_seat_number()));
            }
        }
        return mAllMicUserData;
    }

    /**
     * 点击主持位
     * <p>
     * 1没有主持
     * a.是房主或管理员  弹窗上麦
     * b.普通用户 提示无权限
     * 2有主持
     * a.我是主持，出现下麦弹窗
     * b.我不是主持
     * （1）我是房主  弹窗是否抢占主持位
     * （2）我是管理员或用户  弹窗用户信息
     */
    private void clickHostSeat() {
        if (mRoomBean == null) return;

        if (mHostMessage == null || "0".equals(mHostMessage.getUser_id())) {
            if (!showCanClickTouch()) return;
            if (TtRoomConstans.userIsManage(mRoomBean.getUser_role_flg())) {
                CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
                    @Override
                    public void leftClick() {

                    }

                    @Override
                    public void rightClick() {
                        if (getMineSeatPosition() == -1) {
                            /**
                             * 不在麦上
                             */
                            mRoomBiz.setGoToHostSeat(mRoomId);
                        } else {
                            /**
                             * 在麦上  先下麦  在上麦
                             */
                            mRoomBiz.setLeaveMicSeat(mRoomId, getMineSeatPosition(), true);
                        }

                    }
                }).setContent(getMineSeatPosition() == -1 ? HnUiUtils.getString(R.string.if_you_sure_goto_host_seat) : HnUiUtils.getString(R.string.if_you_sure_leave_to_host_seat)).showDialog();
            } else {
                HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.you_is_user_not_have_host_permission));
            }
        } else {
            if (HnUserControl.getInstance().isMe(mHostMessage.getUser_id())) {
                showUserDialog(mHostMessage.getUser_id());
//                clickMineHost();
            } else if (TtRoomConstans.userIsOwner(mRoomBean.getUser_role_flg())) {
                showUserDialog(mHostMessage.getUser_id());
           /*     CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
                    @Override
                    public void leftClick() {

                    }

                    @Override
                    public void rightClick() {
                        // 房主替换当前主持
                        mRoomBiz.setGoToHostSeat(mRoomId);
                    }
                })
                        .setContent(HnUiUtils.getString(R.string.if_you_sure_replace_host_seat))
                        .showDialog();*/
            } else {
                showUserDialog(mHostMessage.getUser_id());
            }
        }
    }

    private void clickMineHost() {
        HnRoomHostMicOperateDialog.newInstance(mRoomBean.getRoom_heart_stat_open_flg(), mHostMessage.getRoom_seat_count_down_duration()).setOnItemClickListener(new HnRoomHostMicOperateDialog.OnItemClickListener() {
            @Override
            public void onDownHostMic() {
                CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
                    @Override
                    public void leftClick() {

                    }

                    @Override
                    public void rightClick() {
                        mRoomBiz.setLeaveMicSeat(mRoomId, 0);
                    }
                }).setContent(HnUiUtils.getString(R.string.if_you_sure_leave_host_seat)).showDialog();
            }

            @Override
            public void onClearHeartbeat() {
                /**
                 清空心动值
                 */
                CommDialog.newInstance(getActivity()).setClickListen(new CommDialog.TwoSelDialog() {
                    @Override
                    public void leftClick() {

                    }

                    @Override
                    public void rightClick() {
                        mRoomBiz.resetMicHeartCoin(mRoomId, "0");

                    }
                }).setContent(getString(R.string.sure_clear_mic_heartbeat)).showDialog();
            }

            @Override
            public void onTimer(boolean isStart) {
                if (isStart) {
                    HnRoomMicTimerDialog.newInstance().setOnItemTimeClickListener(new HnRoomMicTimerDialog.OnItemTimeClickListener() {
                        @Override
                        public void onClick(int position, String time) {
                            mRoomBiz.setMicTimerState(mRoomId, "0", time, "Y");
                        }
                    }).show(mActivity.getSupportFragmentManager(), "timer");
                } else {
                    mRoomBiz.setMicTimerState(mRoomId, "0", "0", "N");
                }
            }
        }).show(mActivity.getSupportFragmentManager(), "hostMicOperate");
    }

    /**
     * 发消息弹出框
     */
    private void showInputMsgDialog(boolean can) {
        if (!can) {
            if (!showCanClickTouch()) return;
        }
        if (mInputDialog == null) initInputDiaolog();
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
        setSoundLevelUpdate(true);
        if (mBannerActivity != null && mBannerData != null && mBannerData.size() > 1) {
            mBannerActivity.startTurning();
        }
        if (mQuickStartGameStarted && mQuickStartGameViewModel != null) {
            mQuickStartGameViewModel.onResume();
            if (isSudGameAudioActive() && mSudMicrophoneRequested && !mSudGameVoicePublishing) {
                startSudAudioPush();
            }
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        if (mFirstRechargeActivityController != null) {
            mFirstRechargeActivityController.onRoomPaused();
        }
        if (mQuickStartGameStarted && mQuickStartGameViewModel != null) {
            stopSudAudioPush(false);
            mQuickStartGameViewModel.onPause();
        }
        if (mBannerActivity != null) mBannerActivity.stopTurning();
        dismissRecommendRoomTip();
        finishAddPublicChatData();
    }

    @Override
    public void onStop() {
        super.onStop();
        if (mPortraitAnimator != null) this.mPortraitAnimator.forceStop();
        if (mPortraitBossAnimator != null) this.mPortraitBossAnimator.forceStop();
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
        closeQuickStartGame();
        if (mFirstRechargeActivityController != null) {
            mFirstRechargeActivityController.release();
            mFirstRechargeActivityController = null;
        }
        super.onDestroyView();
//        setSoundLevelUpdate(false);

    }

    public void finishAddPublicChatData() {
        if (mPublicData == null || mPublicChatAdapter == null) return;
        // History already contains all pending UI batches, including hidden tabs.
        List<HnRoomPublicChatBean> snapshot = new ArrayList<>(mPublicData);
        if (msgBuffer != null) snapshot.addAll(msgBuffer.snapshotPendingPublicMessages());
        HnRoomPublicChatUtils.getInstance().saveRoomSnapshot(mRoomId, snapshot, showType);
    }

    @Override
    public void onDestroy() {
        TtZegoInit.getInstance().removeIZegoEventHandler(zegoEventHandler);
        super.onDestroy();
        if (msgBuffer != null) {
            msgBuffer.release();
            msgBuffer = null;
        }
//        LPAnimationManager.release();
        stopPattedStepTwoTimer();
        EventBus.getDefault().unregister(this);
        clearData();
        if (mMusicManager != null) mMusicManager.removeMusicPlayCallback(this);
        if (mTcChatRoomListener != null) mTcChatRoomListener.removeMsgListener();
    }

    private void clearData() {
        if (mSVGABossSpeak != null) {
            mSVGABossSpeak.stopAnimation(true);
            mSVGABossSpeak.clearAnimation();
        }
        if (mSVGASpeak != null) {
            mSVGASpeak.stopAnimation(true);
            mSVGASpeak.clearAnimation();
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

        if (mKnighthoodUpgradManager != null) {
            mKnighthoodUpgradManager.clearAllData();
            mKnighthoodUpgradManager = null;
        }
        if (mGiftAnimationControl != null) {
            mGiftAnimationControl.clearData();
            mGiftAnimationControl = null;
        }
        if (mIvHeadWear != null) {
            mIvHeadWear.clearFrescoUrl();
        }
        if (mIvBossHeadWear != null) {
            mIvBossHeadWear.clearFrescoUrl();
        }
        if (mHostCountDownTimer != null) {
            mHostCountDownTimer.cancel();
            mHostCountDownTimer = null;
        }
        if (mBossCountDownTimer != null) {
            mBossCountDownTimer.cancel();
            mBossCountDownTimer = null;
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

    /**
     * 上下麦改变团战房间步骤的名称
     */
    private void upOrDownMicChangeTeamStepName() {
        if (mSeatFragment != null) mSeatFragment.teamBattlesSetStepName();
    }

    @Override
    public void requesting() {
        mActivity.showDoing("", null);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mRoomBiz == null) return;
        mActivity.done();
        if (mRoomBiz.BidingRoomConfig.equals(type)) {
            if (mBidingRelationDialog != null && mBidingRelationDialog.isShowing()) return;
            BidingRoomConfigModel model = (BidingRoomConfigModel) obj;
            BidingRoomConfigModel.DBean dBean = model.getD();
            if (dBean == null) return;
            mBidingRelationDialog = BidingRoomRelationDialog.Companion.getInstance(dBean);
            mBidingRelationDialog.setCallBack((v1, v2, v3) -> {
                if ("-1".equals(v1)){
                    mRoomBiz.cancelBidingRoomConfig(mRoomId);
                }else {
                    mRoomBiz.setBidingRoomConfig(mRoomId, v1, v2, (String) v3);
                }
            }).show(getChildFragmentManager());
        } else if (mRoomBiz.RoomPattedFinishTime.equals(type)) {
            HnUserControl.getInstance().setCanChangeSeatMic(mRoomBean.getRoom_category(), mMineSeatPosition, "3");
            mRoomBean.setRoom_step("3");
            changePattedStepState(3);
            if (mSeatFragment != null) mSeatFragment.setBlindStep(3);
        } else if (mRoomBiz.RoomPattedGXSet.equals(type)) {
            HnRoomPattedGxResultModel model = (HnRoomPattedGxResultModel) obj;


            HnRoomPattedGXResultDialog.newInstance(model.getD()).show(getChildFragmentManager());

        } else if (mRoomBiz.RoomPattedGXInfo.equals(type)) {
            HnRoomPattedGxInfoModel model = (HnRoomPattedGxInfoModel) obj;

            HnRoomPattedGXSetDialog.newInstance(model.getD(), TtRoomConstans.HOST_SEAT_NUMBER == getMineSeatPosition()).setCallBack(new TxBaseDialogCallBack() {
                @Override
                public void callBack(String type, String other, Object obj) {
                    mRoomBiz.setPattedRoomGxInfo(mRoomBean.getRoom_id(), !"-1".equals(type) ? type : "", other);
                }
            }).show(getChildFragmentManager());

        } else if (mRoomBiz.RoomPattedStart.equals(type)) {
            HnStringModel model = (HnStringModel) obj;
            if (model == null || model.getD() == null) return;
            mRoomBean.setRoom_step(model.getD().getRoom_step());
            HnUserControl.getInstance().setCanChangeSeatMic(mRoomBean.getRoom_category(), mMineSeatPosition, mRoomBean.getRoom_step());
            mRoomBean.setPatted_count_down_duration(model.getD().getDuration());
            changePattedStepState(Integer.parseInt(mRoomBean.getRoom_step()));
            HnToastUtils.showCenterToast("进入心动表白阶段");
        } else if (mRoomBiz.RoomPattedAddTime.equals(type)) {
            HnStringModel model = (HnStringModel) obj;
            if (model == null || model.getD() == null) return;
            mRoomBean.setRoom_step(model.getD().getRoom_step());
            HnUserControl.getInstance().setCanChangeSeatMic(mRoomBean.getRoom_category(), mMineSeatPosition, mRoomBean.getRoom_step());
            mRoomBean.setPatted_count_down_duration(model.getD().getDuration());
            changePattedStepState(Integer.parseInt(mRoomBean.getRoom_step()));
            HnToastUtils.showCenterToast("已成功增加时长");
        } else if (mBroadCastBiz.BroadCastCurrent.equals(type)) {
            HnBroadCastCurrentModel model = (HnBroadCastCurrentModel) obj;
            if (model == null || model.getD() == null || TextUtils.isEmpty(model.getT())) {
                return;
            }
            updateBroadCastData(model.getD().getRow(), model.getT());
        } else if (mRoomBiz.RoomChatRecord.equals(type)) {
            HnRoomChatRecordModel model = (HnRoomChatRecordModel) obj;


            if (model == null || model.getD() == null || model.getD().getList() == null || model.getD().getList().size() <= 0) {
                addPublicChatSysData(isFirstJoin);
                return;
            }
            if (mPublicChatAdapter != null) {
                Collections.reverse(model.getD().getList());
                for (int i = 0; i < model.getD().getList().size(); i++) {
                    HnRoomChatRecordModel.DBean.ListBean bean = model.getD().getList().get(i);
                    if (msgBuffer != null) {
                        if ("word".equals(bean.getChat_type())) {
                            msgBuffer.addDataToBuffer(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_NOMAL_MSG).setContent(bean.getContent()).setUserId(bean.getUser_id()).setUserName(bean.getUser_nickname()).setUserColorfulNickname(bean.getUser_colorful_nickname()).setUserAvater(bean.getUser_avatar()).setUserTitleSource(bean.getUser_title_source()).setUserSex(bean.getUser_gender()).setUserRichLv(bean.getUser_rich_level()).setUserType(bean.getUser_role_flg()).setUserShowNew("Y".equals(bean.getUser_show_new())).setGuardType(bean.getUser_radio_guard_top_flg()).setUserNumber(bean.getUser_number()).setUserCharmLv(bean.getUser_charm_level()).setUserNobilitySource(bean.getUser_nobility_source()).setUser_agent_category(bean.getUser_agent_category()).setIs_last_month_super_user(bean.getIs_last_month_super_user()).setUser_bubble_source(bean.getUser_bubble_source()).build());
                        } else if ("expression".equals(bean.getChat_type())) {
                            msgBuffer.addDataToBuffer(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_NOMAL_EMOTION_MSG).setContent(bean.getContent()).setUserId(bean.getUser_id()).setUserName(bean.getUser_nickname()).setUserColorfulNickname(bean.getUser_colorful_nickname()).setUserAvater(bean.getUser_avatar()).setUserTitleSource(bean.getUser_title_source()).setUserSex(bean.getUser_gender()).setUserRichLv(bean.getUser_rich_level()).setUserType(bean.getUser_role_flg()).setUserShowNew("Y".equals(bean.getUser_show_new())).setGuardType(bean.getUser_radio_guard_top_flg()).setUserNumber(bean.getUser_number()).setUserCharmLv(bean.getUser_charm_level()).setUserNobilitySource(bean.getUser_nobility_source()).setUser_agent_category(bean.getUser_agent_category()).setIs_last_month_super_user(bean.getIs_last_month_super_user()).setUser_bubble_source(bean.getUser_bubble_source()).build());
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
        } else if (mRoomBiz.RoomPubMsg.equals(type)) {
            HnRoomPubMsgModle modle = (HnRoomPubMsgModle) obj;
            if (modle == null || modle.getD() == null || modle.getD().getList() == null) {
                return;
            }
        } else if (mRoomBiz.RoomEnterInfo.equals(type)) {
            HnRoomEnterInfoModel model = (HnRoomEnterInfoModel) obj;
            if (model == null || model.getD() == null || TextUtils.isEmpty(model.getD().getSend_flgX()) || !"Y".equals(model.getD().getSend_flgX())) {
                return;
            }
            setRoomEnterInfo(model);

        } else if (mRoomBiz.RoomOrderChangeState.equals(type)) {
            if (mOrderBean == null) {
                mOrderBean = new TtEnterRoomMessageModel.DBean.OrderDemandBean();
            }
            mOrderBean.setId("0");

            setBossOrderShow();
        } else if (mRoomBiz.RoomOrderSkill.equals(type)) {
            HnRoomOrderSkillModel model = (HnRoomOrderSkillModel) obj;
            if (model.getD() != null && model.getD().getList() != null && !model.getD().getList().isEmpty()) {
                HnRoomOrderInputMessageDialog.newInstance(mBossMessage.getUser_id(), mRoomId, model.getD().getList(), mOrderBean).show(mActivity.getSupportFragmentManager(), "");
            } else {
                HnToastUtils.showToastShort("暂无可派单技能");
            }
        } else if (mRoomBiz.RoomGotoHostSeat.equals(type)) {
            /**
             * 上主持位
             */

//            showPkGuide();

            mRlGoMic.setVisibility(View.GONE);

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
            mHostMessage.setUser_colorful_nickname(
                    HnUserControl.getInstance().getUserInfo() == null ? null
                            : HnUserControl.getInstance().getUserInfo().getUser_colorful_nickname());
            mHostMessage.setRoom_seat_voice_flg("Y");
            mHostMessage.setUser_avatar_frame(HnUserControl.getInstance().getUserInfo().getUser_avatar_frame());
            mHostMessage.setUser_avatar_frame_svga(HnUserControl.getInstance().getUserInfo().getUser_avatar_frame_svga());
            mHostMessage.setUser_frame_source(HnUserControl.getInstance().getUserInfo().getUser_frame_source());
            mHostMessage.setUser_sound_wave_source(HnUserControl.getInstance().getUserInfo().getUser_sound_wave_source());
            setMineMicOpen(true);
            setHostMessage(mHostMessage, true);
            if (mSeatFragment != null && mRoomBean != null && TtRoomConstans.ROOM_CATE_ORDER.equals(mRoomBean.getRoom_category())) {
                if (mSeatFragment instanceof HnOrderMicSeatFragment) {
                    ((HnOrderMicSeatFragment) mSeatFragment).changeOrderBossHeader();
                }
            }

            if (mPkFragment != null)
                mPkFragment.setHostId(HnUserControl.getInstance().getUserId(), true);
        } else if (mRoomBiz.RoomLeaveMicSeat.equals(type)) {//下麦
            setDownMicSeat(true);
            mRlGoMic.setVisibility(View.VISIBLE);
            if (mActivity != null) {
                updateHostBgSvga(null);
            }


            int leaveSeatItem = Integer.parseInt(response);
            if (TtRoomConstans.HOST_SEAT_NUMBER == leaveSeatItem) {//主持下麦
                if (mPkFragment != null) mPkFragment.setHostId("", true);
                if (mHostMessage == null) {
                    mHostMessage = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
                }
                mHostMessage.setRoom_seat_number(TtRoomConstans.HOST_SEAT_NUMBER + "");
                mHostMessage.setUser_id("0");
                mHostMessage.setUser_avatar("");
                mHostMessage.setUser_nickname("");
                mHostMessage.setUser_avatar_frame("0");
                mHostMessage.setUser_frame_source(null);
                mHostMessage.setUser_sound_wave_source("");
                mIvCloseHostMic.setVisibility(View.GONE);
                mHostMessage.setIs_last_month_super_user("");
                if (mPortraitAnimator != null) mPortraitAnimator.forceStop();
                setHostMessage(mHostMessage, true);


            } else if (TtRoomConstans.BOSS_SEAT_NUMBER == leaveSeatItem) {
                if (mBossMessage == null) {
                    mBossMessage = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
                }
                mBossMessage.setRoom_seat_number(TtRoomConstans.BOSS_SEAT_NUMBER + "");
                mBossMessage.setUser_id("0");
                mBossMessage.setUser_avatar("");
                mBossMessage.setUser_nickname("");
                mBossMessage.setUser_avatar_frame("0");
                mBossMessage.setUser_frame_source(null);
                mBossMessage.setUser_sound_wave_source("");
                mIvBossCloseMic.setVisibility(View.GONE);
                mBossMessage.setIs_last_month_super_user("");
                setBossMessage(mBossMessage);
                if (mPortraitBossAnimator != null) mPortraitBossAnimator.forceStop();
            } else if (-1 != leaveSeatItem) {
                if (mSeatFragment != null)
                    mSeatFragment.roomMicSeatUpOrDown(null, leaveSeatItem - 1, false);
            }

            if (TtRoomConstans.ROOM_MODEL_FREE.equals(mRoomBean.getRoom_live_model())) {
                //自由麦模式
                mTvGoMic.setText("上麦");
                isMeOnSeat = false;
            }

            if (mSeatFragment != null && mRoomBean != null && TtRoomConstans.ROOM_CATE_ORDER.equals(mRoomBean.getRoom_category())) {
                if (mSeatFragment instanceof HnOrderMicSeatFragment) {
                    ((HnOrderMicSeatFragment) mSeatFragment).changeOrderBossHeader();
                }
            }
            try {
                boolean isUpHostSeat = (boolean) obj;
                if (isUpHostSeat) {
                    mRoomBiz.setGoToHostSeat(mRoomId);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (mRoomBiz.RoomGotoSeat.equals(type)) {
            /**
             * 上麦
             */
            TtRoomSendMessageModel model = (TtRoomSendMessageModel) obj;
            if (getActivity() instanceof HnRoomActivity) {
                ((HnRoomActivity) getActivity()).matchImMessage(model.getD().getMsg_push_data());
            }
            if (TextUtils.isEmpty(model.getD().getLive_model())) return;
            mRoomBean.setRoom_live_model(model.getD().getLive_model());
            boolean canToSeat = false;
            if (TtRoomConstans.userIsAdmin(mRoomBean.getUser_role_flg()) && TtRoomConstans.ROOM_CATE_NORMAL.equals(mRoomBean.getRoom_category())) {
                canToSeat = true;
            }
            if (model.getD().getMsg_push_data() != null && HnConstants.RoomImMsg.Add_Room_Seat.equals(model.getD().getMsg_push_data().getType())) {
                canToSeat = true;
            }
            if ("Y".equals(model.getD().getAuth_can_enter_seat())) {
                canToSeat = true;
            }
            if (TtRoomConstans.ROOM_MODEL_FREE.equals(model.getD().getLive_model()) || canToSeat) {

                if ("Y".equals(model.getD().getSeat_voice_flg())) {
                    MINE_MIC_SERVER_OPEN = true;
                } else {
                    MINE_MIC_SERVER_OPEN = false;
                }
                if (!TextUtils.isEmpty(model.getD().getSave_seat_number())) {
                    setUpMicSeat(Integer.parseInt(model.getD().getSave_seat_number()), MINE_MIC_OPEN, false);
                    mRoomBean.setRoom_live_model(model.getD().getLive_model());
                } else {
                    setUpMicSeat(Integer.parseInt(response), MINE_MIC_OPEN, false);
                }
                mTvGoMic.setText("下麦");
                isMeOnSeat = true;

            } else {
                mRoomBean.setNew_wait_location(TtRoomConstans.ROOM_WAIT_NORMAL);
                mRoomBean.getNew_room_seat_wait_count().setOrdinary(model.getD().getNew_wait_count().getOrdinary());
                mRoomBean.setWait_flg("Y");
                if (mSeatFragment != null)
                    mSeatFragment.setWaitNumState(model.getD().getNew_wait_count().getOrdinary() + "", 0, mRoomBean.getNew_wait_location());
                setWaitMicNum();
            }


        } else if (mRoomBiz.RoomChangeMicSeat.equals(type)) {
            HnSeatOperationModel model = (HnSeatOperationModel) obj;
            if (TtRoomConstans.ROOM_MODEL_FREE.equals(model.getD().getLive_model())) {
                if ("Y".equals(model.getD().getSeat_voice_flg())) {
                    MINE_MIC_SERVER_OPEN = true;
                } else {
                    MINE_MIC_SERVER_OPEN = false;
                }
            }
            int newSeat = Integer.parseInt(model.getD().getSave_seat_number());
            int oldSeat = Integer.parseInt(response);
            setMineSeatPostion(newSeat);
            if (mSeatFragment != null) mSeatFragment.userChangeMicSeat(newSeat, oldSeat);

            setMineMicOpen(false);
            setMicMuteState(false, false);


        } else if (mRoomBiz.RoomMicLock.equals(type)) {
            TtRoomMicOperateModel model = (TtRoomMicOperateModel) obj;
            if (model != null && model.getD() != null) {
                if (mSeatFragment != null)
                    mSeatFragment.roomMicSeatLock(model.getD().getSeat_number() - 1, model.getD().getOpen_flg());
            }
        } else if (mRoomBiz.RoomMicHeartCoinReset.equals(type)) {
            TtRoomSendMessageModel model = (TtRoomSendMessageModel) obj;
            if (getActivity() instanceof HnRoomActivity) {
                ((HnRoomActivity) getActivity()).matchImMessage(model.getD().getMsg_push_data());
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
        } else if (mRoomBiz.PartyRoomCamption.equals(type)) {
            HnRoomCamptionModel model = (HnRoomCamptionModel) obj;
            if (model == null) return;
            if (model.getD() == null) return;

        } else if (mRoomBiz.RoomPKInfo.equals(type)) {
            HnAcceptPkInviteModel model = (HnAcceptPkInviteModel) obj;
            if (model.getD() == null) return;
            startPkMessage(model.getD());
        } else if (mRoomBiz.RoomSendRoomMsg.equals(type)) {
            TtRoomSendMessageModel model = (TtRoomSendMessageModel) obj;
            if (getActivity() instanceof HnRoomActivity) {
                ((HnRoomActivity) getActivity()).matchImMessage(model.getD().getMsg_push_data());
            }
        } else if (mNuggetBiz.NuggetInfo.equals(type)) {
            HnNuggetInfoModel model = (HnNuggetInfoModel) obj;
            if (model == null || model.getD() == null) {
                return;
            }
            HnNuggetDialog.Companion.getInstance(mRoomId, HnDimenUtil.px2dip(mActivity, (float) (HnSystemUtils.getScreenW(mActivity) * 1.34)), model.getD()).show(mActivity.getSupportFragmentManager());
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

    private void startRelationAnim(HnRoomIntimacyRelationModel model) {
        if (mFlRelationRoom == null || model == null || mActivity == null) {
            return;
        }
        if (mRelationManager == null) {
            mRelationManager = new HnRoomRelationManager(mActivity, mFlRelationRoom);
        }
        mRelationManager.addAnim(model);
    }

    private void setRoomEnterInfo(HnRoomEnterInfoModel model) {
        if (model == null || model.getD() == null || model.getD().getMsg_push_dataX() == null)
            return;
        try {
            if (getArguments().getBoolean("join", true)) {
                if (mActivity != null && mActivity instanceof HnRoomActivity) {
                    ((HnRoomActivity) mActivity).matchImMessage(model.getD().getMsg_push_dataX());
                }

//                if (Integer.parseInt(mRoomBean.getUser_enter_room_scroll_rich_level())
//                        <=
//                        Integer.parseInt(HnUserControl.getInstance().getUserInfo().getUser_rich_level())
//                        || !TextUtils.isEmpty(mRoomBean.getUser_radio_guard_top_flg())
//                        || (mRoomBean.getUser() != null && !TextUtils.isEmpty(mRoomBean.getUser().getUser_mount_source()))
//                ) {
//                    if (mEnterRoomManager == null) {
//                        mEnterRoomManager = new TtEnterRoomManager(mFlEnterRoom, mActivity);
//                    }
//                    FuserBean fuserBean = new FuserBean();
//                    fuserBean.setUser_nickname(HnUserControl.getInstance().getUserName());
//                    fuserBean.setUser_id(HnUserControl.getInstance().getUserId());
//                    fuserBean.setUser_avatar(HnUserControl.getInstance().getUserAvatar());
//                    fuserBean.setUser_rich_level(HnUserControl.getInstance().getUserInfo().getUser_rich_level());
//                    fuserBean.setGuardType(mRoomBean.getUser_radio_guard_top_flg());
//                    fuserBean.setUser_mount(mRoomBean.getUser().getUser_mount());
//                    fuserBean.setUser_mount_name(mRoomBean.getUser().getUser_mount_name());
//                    fuserBean.setUser_entrance_effects_source(mRoomBean.getUser().getUser_entrance_effects_source());
//                    mEnterRoomManager.addEnterUser(fuserBean);
//                }
//                addPublicChatData(new HnRoomPublicChatBean(HnRoomPublicChatBean.MSG_ENTER_ROOM,
//                        HnUserControl.getInstance().getUserNameMaxLength(), HnUserControl.getInstance().getUserGender(), HnUserControl.getInstance().getUserId(),
//                        HnUserControl.getInstance().getUserInfo().getUser_rich_level(), HnUserControl.getInstance().getUserInfo().getUser_charm_level(),
//                        HnUserControl.getInstance().getUserShowNew(), HnUserControl.getInstance().getUserInfo().getUser_nobility_source(), mRoomBean.getEnter_room_day_number()), null);

//                if (getActivity() != null && mRoomBean.getUser() != null && !TextUtils.isEmpty(mRoomBean.getUser().getUser_mount_source())) {
//                    ((HnRoomActivity) getActivity()).addRoomEnterMount(new HnBigGiftBean(
//                            HnUserControl.getInstance().getUserId(),
//                            mRoomBean.getUser().getUser_mount_source(),
//                            mRoomBean.getUser().getUser_mount(),
//                            mRoomBean.getUser().getUser_mount_name(),
//                            HnUserControl.getInstance().getUserNameMaxLength()));
//                }
//                if (mRoomBean != null && mRoomBean.getWelcome_user() != null
//                        && !TextUtils.isEmpty(mRoomBean.getWelcome_user().getUser_id())
//                        && !HnUserControl.getInstance().isMe(mRoomBean.getRoom_owner_info().getUser_id())) {
//                    addPublicChatData(new HnRoomPublicChatBean(HnRoomPublicChatBean.MSG_AUTO_WELCOME, HnUserControl.getInstance().getUserName(),
//                            mRoomBean.getWelcome_user().getUser_id(),
//                            mRoomBean.getWelcome_user().getUser_nickname(),
//                            mRoomBean.getWelcome_user().getUser_avatar(),
//                            mRoomBean.getWelcome_user().getUser_title_source(),
//                            mRoomBean.getWelcome_user().getUser_gender(),
//                            mRoomBean.getWelcome_user().getUser_rich_level(),
//                            mRoomBean.getWelcome_user().getUser_role_flg(),
//                            mRoomBean.getWelcome_user().getUserShowNew(),
//                            mRoomBean.getWelcome_user().getUser_radio_guard_top_flg(),
//                            mRoomBean.getWelcome_user().getUser_number(),
//                            mRoomBean.getWelcome_user().getUser_charm_level(),
//                            mRoomBean.getWelcome_user().getUser_nobility_source(),
//                            TtRoomConstans.userIsOwner(mRoomBean.getWelcome_user().getUser_role_flg()),
//                            mRoomBean.getRoom_name()), null);
//                }

                if (!TextUtils.isEmpty(mRoomBean.getInviteUserId())) {
                    mHandler.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            if (getActivity() == null || getActivity().isFinishing()) return;
                            if (mHostMessage != null && mHostMessage.haveUser() && mRoomBean.getInviteUserId().equals(mHostMessage.getUser_id())) {
                                showInviteUserPop(mIvHost, 0);
                            } else if (mBossMessage != null && mBossMessage.haveUser() && mRoomBean.getInviteUserId().equals(mBossMessage.getUser_id())) {
                                showInviteUserPop(mIvBossHead, 0);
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
        if (mRoomBiz.RoomGotoHostSeat.equals(type)) {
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
            HnToastUtils.showCenterToast(msg);
        } else if (mRoomBiz.RoomMicLock.equals(type)) {
            HnToastUtils.showCenterToast(msg);
        } else if (mRoomBiz.RoomPKInfo.equals(type)) {
        } else {
            HnToastUtils.showCenterToast(msg);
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
        if (TtRoomConstans.BOSS_SEAT_NUMBER == getMineSeatPosition()) return;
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
                } else if (isBiding()) {
                    //自动排7号麦
                    for (int i = 0; i < mRoomBean.getRoom_seat().size(); i++) {
                        TtEnterRoomMessageModel.DBean.RoomSeatBean seat = mRoomBean.getRoom_seat().get(i);
                        if (seat == null) continue;
                        if ("7".equals(seat.getRoom_seat_number())) {// && !seat.haveUser()
                            mRoomBiz.setGoToSeat(mRoomId, "7");
                            return;
                        }
                    }
                    HnToastUtils.showCenterToast("当前麦位已满");
                    return;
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
                        if (mSeatFragment != null)
                            mSeatFragment.setWaitNumState(bean.getWaitCount() + "", 0, mRoomBean.getNew_wait_location());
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
                        mRoomBiz.setLeaveMicSeat(mRoomId, -1, false);
                    }
                }).setContent(HnUiUtils.getString(R.string.if_you_sure_leave_seat)).showDialog();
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
                if (HnUserControl.getInstance().isCertificationPass()) {
                    HnSkillAuthChooseSkillActivity.luncher(mActivity);
                } else if ("R".equals(HnUserControl.getInstance().getUserInfo().getUser_certification_flg()) || "C".equals(HnUserControl.getInstance().getUserInfo().getUser_certification_flg())) {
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
//            if (HnUserControl.getInstance().haveSkill() || TtRoomConstans.userIsOwnerOrAdmin(mRoomBean.getUser_role_flg())) {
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
//            } else {
//                showRealNameDialog();
//
//            }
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
    public void onSendMicGift(String userId, String userName, String userAvatar) {
        if (TextUtils.isEmpty(userId) || "0".equals(userId)) {
            ((HnRoomActivity) getActivity()).showGiftDialog(mFreeGiftPacketPopShow);
            mFreeGiftPacketPopShow = false;
        } else {
            HnGiftDialog.newInstance(mRoomId, userId, userName, userAvatar, null, HnGiftDialog.SendRoomUser, false, true, "N", false).show(mActivity.getSupportFragmentManager(), "gift");

        }

    }

    @Override
    public void onLeveaMicSeat(int micPos) {
        mRoomBiz.setLeaveMicSeat(mRoomId, micPos, false);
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
    public void onReceiveMsg(int code, String content, V2TIMMessage timMessage) {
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
                                HnWriteLogSDCard.writeLog("RoomIm", type + " " + reason, null);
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
                    } else if (HnConstants.RoomImMsg.Party_Room_Camption.equals(msgType)) {
                        /**
                         * 冠名通知
                         */
                        HnRoomCamptionNotiyModel model = mGson.fromJson(content, HnRoomCamptionNotiyModel.class);
                        if (model == null || model.getData() == null) return;
                        TtEnterRoomMessageModel.DBean.NamingUserBean bean = new TtEnterRoomMessageModel.DBean.NamingUserBean();
                        bean.setRoom_id(model.getData().getRoom_id());
                        bean.setUser_avatar(model.getData().getUser_avatar());
                        bean.setUser_id(model.getData().getUser_id());
                        bean.setUser_nickname(model.getData().getUser_nickname());
                        bean.setUser_number(model.getData().getUser_number());
                        setCamptionData(bean);

                    }else if ("send_room_chat_expression_draw_lots".equals(msgType) || "room_chat_expression_game_dice".equals(msgType) || "room_chat_expression_game_rock_paper_scissors".equals(msgType)) {
                        if (mActivity == null || getActivity() == null || mActivity.isFinishing())
                            return;
                        HnRoomImMsgEntity entity = mGson.fromJson(content, HnRoomImMsgEntity.class);
                        if(mRoomId.equals(entity.getData().getRoom_id())){
                            onLotsMessage(entity);
                        }
                    } else if ("biding_config_set".equals(msgType) || "biding_config_cancel".equals(msgType)
                            || "next_room_step".equals(msgType) || "biding_add_count_down".equals(msgType)
                            || "biding_bind_relationship".equals(msgType)) {
                        if (mActivity == null || getActivity() == null || mActivity.isFinishing())
                            return;
                        BidingMsgBean entity = mGson.fromJson(content, BidingMsgBean.class);
                        String duration = entity.getData().getDuration();
                        String preStep = mRoomBean.getRoom_step();
                        String newStep = entity.getData().getRoom_step();
//                        if (!TextUtils.isEmpty(duration)) {
//                            mRoomBean.setBiding_count_down_duration(duration);
//                        }
                        if (bidingViewBinding != null) {
                            bidingViewBinding.setData(mMineSeatPosition, newStep, duration);
                        }
                        if (!TextUtils.isEmpty(newStep) && !newStep.equals(preStep)) {
                            HnUserControl.getInstance().setCanChangeSeatMic(mRoomBean.getRoom_category(), mMineSeatPosition, newStep);
                            mRoomBean.setRoom_step(newStep);
                            if (mSeatFragment != null) {
                                mSeatFragment.setBlindStep(Integer.parseInt(newStep));
                            }
                            if ("0".equals(newStep)) {//拍卖结束，显示结果并清空面板
                                BidingMsgBean.BindInfo bindInfo = entity.getData().getBind_info();
                                if (bindInfo != null) {
                                    BidingRoomResultDialog.Companion.getInstance(bindInfo).show(getChildFragmentManager());
                                }
                                mRoomBean.setBiding_set(null);
                                if (mSeatFragment != null) {
                                    mSeatFragment.setCustomData(null);
                                }
                            } else {
                                BidingSet bidingSet = entity.getData().getBiding_set();
                                if (bidingSet != null && !TextUtils.isEmpty(bidingSet.getIntimacy_category_id())) {
                                    mRoomBean.setBiding_set(bidingSet);
                                    if (mSeatFragment != null) {
                                        mSeatFragment.setCustomData(bidingSet);
                                    }
                                }
                            }
                        }
                    } else if ("biding_apply_quit".equals(msgType)) {
                        //拍卖人申请下麦
                        if (mMineSeatPosition != 0) return;
                        if (bidingRoomApplyDialog != null && bidingRoomApplyDialog.isShowing())
                            return;
                        bidingRoomApplyDialog = BidingRoomApplyDialog.Companion.getInstance();
                        bidingRoomApplyDialog.setCallBack((v1, v2, v3) -> {
                            if ("-1".equals(v1)) {
                                //拒绝下麦
                                mRoomBiz.bidingRoomRefuse(mRoomId);
                            } else {
                                //同意就直接结束拍卖
                                mRoomBiz.bidingRoomEnd(mRoomId);
                            }
                        }).show(getChildFragmentManager());
                    } else if ("biding_refuse_quit".equals(msgType)) {
                        if (mMineSeatPosition == 7)
                            HnToastUtils.showToastShort("主持拒绝了你的下麦申请");
                    }else if("send_game_reward".equals(msgType)){  //游戏统一的提示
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
                    } else {
                        /**
                         * 其他消息
                         */
                        HnRoomImMsgEntity entity = mGson.fromJson(content, HnRoomImMsgEntity.class);
                        matchImOrSocketMsg(msgType, entity, content);
                    }
                }
            });
        } catch (Exception e) {
            HnWriteLogSDCard.writeLog("玩柚房消息分配", e.toString(), null);
        }
    }

    private boolean shouldDispatchGenericIm(String msgType) {
        return !HnConstants.RoomImMsg.Red_Envelope_Coming.equals(msgType)
                && !HnConstants.EventBus.Send_Pri_Msg.equals(msgType)
                && !HnConstants.EventBus.Nobility_Level_Up.equals(msgType)
                && !HnConstants.RoomImMsg.Send_Super_Gift.equals(msgType)
                && !HnConstants.RoomImMsg.Party_Room_Camption.equals(msgType)
                && !"send_room_chat_expression_draw_lots".equals(msgType)
                && !"room_chat_expression_game_dice".equals(msgType)
                && !"room_chat_expression_game_rock_paper_scissors".equals(msgType)
                && !"biding_config_set".equals(msgType)
                && !"biding_config_cancel".equals(msgType)
                && !"next_room_step".equals(msgType)
                && !"biding_add_count_down".equals(msgType)
                && !"biding_bind_relationship".equals(msgType)
                && !"biding_apply_quit".equals(msgType)
                && !"biding_refuse_quit".equals(msgType)
                && !"send_game_reward".equals(msgType)
                && !"scroll_show_notify".equals(msgType);
    }

    private List<HnRoomImGiftMsgEntity> receiveMsgList = new ArrayList<>();
    public void onReceiveGiftMsg(HnRoomImGiftMsgEntity entity) {
        long started = RoomPerformanceTrace.begin("room.gift.receive");
        try {
            handleReceiveGiftMsg(entity);
        } finally {
            RoomPerformanceTrace.end("room.gift.receive", started);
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


    private void giftMsgShow(HnRoomImGiftMsgEntity.DataBean entity, String type) {
        if (TextUtils.isEmpty(mRoomId) || !mRoomId.equals(entity.getRoom_id())) return;
        if ("Y".equals(entity.getOld_treasure_show())) return;
        if (entity.getRoom_hot_value() != null && !TextUtils.isEmpty(entity.getRoom_hot_value().getRoom_id()) && mRoomId.equals(entity.getRoom_hot_value().getRoom_id()) && !TextUtils.isEmpty(entity.getRoom_hot_value().getRank_index()) && !TextUtils.isEmpty(entity.getRoom_hot_value().getHot_value())) {
            changeHomeHotValue("Y", entity.getRoom_hot_value());
        }
        if (entity.getUser_list() == null || entity.getUser_list().isEmpty()) return;
        if (HnConstants.RoomImMsg.Send_Treasure_User.equals(type)) {
            if (entity.getGift_list() != null && !entity.getGift_list().isEmpty()) {
                for (HnRoomImGiftMsgEntity.DataBean.GiftBean giftBean : entity.getGift_list()) {
                    mGiftAnimationControl.loadGift(GiftModel.create(giftBean.getGift_id(), giftBean.getGift_name(), Integer.parseInt(giftBean.getGift_number()), giftBean.getGift_logo(), entity.getFuser().getUser_id(), entity.getFuser().getUser_nickname(), entity.getFuser().getUser_avatar(), entity.getUser_list().get(0).getUser_nickname(), entity.getUser_list().get(0).getUser_id(), entity, false, true));
                    entity.setGift_magical_source(giftBean.getGift_magical_source());
                    showGiftAnim(entity, entity.getUser_list(), entity.getFuser(), giftBean.getGift_id(), giftBean.getGift_logo(), giftBean.getGift_name(), giftBean.getGift_source(), giftBean.getGift_mp4_source(), "", giftBean.getSingle_duration());
                }
                addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_ROOM_SEND_TREASURE).setUserId(entity.getFuser().getUser_id()).setUserName(entity.getFuser().getUser_nickname()).setUserColorfulNickname(entity.getFuser().getUser_colorful_nickname()).setUserSex(entity.getFuser().getUser_gender()).setUserMicId(entity.getUser_list().get(0).getUser_id()).setUserMicName(entity.getUser_list().get(0).getUser_nickname()).setGiftList(entity.getGift_list()).setTreasureIcon(entity.getTreasure_icon()).setTreasureNum(entity.getTreasure_number()).setTreasureName(entity.getTreasure_name()).build(), null);
            }
        }else {
            if (entity.getUser_list().size() == 1) {
                mGiftAnimationControl.loadGift(GiftModel.create(entity.getGift_id(), entity.getGift_name(), Integer.parseInt(entity.getGift_number()), entity.getGift_logo(), entity.getFuser().getUser_id(), entity.getFuser().getUser_nickname(), entity.getFuser().getUser_avatar(), entity.getUser_list().get(0).getUser_nickname(), entity.getUser_list().get(0).getUser_id(), entity, true, !TextUtils.isEmpty(entity.getTreasure_name()), entity.getUser_list().get(0).getIntimacy_relation()));
            } else {
                showGiftAnim(entity, entity.getUser_list(), entity.getFuser(), entity.getGift_id(), entity.getGift_logo(), entity.getGift_name(), entity.getGift_source(), entity.getGift_mp4_source(), entity.getSpecial_gift_json_url(), entity.getSingle_duration());
                List<HnRoomPublicChatBean> newMsg = new ArrayList<>();
                if (!TextUtils.isEmpty(entity.getTreasure_name())) {
                    for (HnRoomImGiftMsgEntity.DataBean.UserListBean user : entity.getUser_list()) {
                        mGiftAnimationControl.loadGift(GiftModel.create(entity.getGift_id(), entity.getGift_name(), Integer.parseInt(entity.getGift_number()), entity.getGift_logo(), entity.getFuser().getUser_id(), entity.getFuser().getUser_nickname(), entity.getFuser().getUser_avatar(), user.getUser_nickname(), user.getUser_id(), entity, false, true));
                        newMsg.add(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_SEND_TREASURE_OPEN).setUserId(entity.getFuser().getUser_id()).setUserName(entity.getFuser().getUser_nickname()).setUserColorfulNickname(entity.getFuser().getUser_colorful_nickname()).setUserSex(entity.getFuser().getUser_gender()).setUserMicId(user.getUser_id()).setUserMicName(user.getUser_nickname()).setGiftNumber(entity.getGift_number()).setGiftName(entity.getGift_name()).setGiftLogo(entity.getGift_logo()).setTreasureIcon(entity.getTreasure_icon()).setTreasureNum(entity.getTreasure_number()).setTreasureName(entity.getTreasure_name()).build());
                    }
                } else {
                    for (HnRoomImGiftMsgEntity.DataBean.UserListBean user : entity.getUser_list()) {
                        mGiftAnimationControl.loadGift(GiftModel.create(entity.getGift_id(), entity.getGift_name(), Integer.parseInt(entity.getGift_number()), entity.getGift_logo(), entity.getFuser().getUser_id(), entity.getFuser().getUser_nickname(), entity.getFuser().getUser_avatar(), user.getUser_nickname(), user.getUser_id(), entity, false, false, user.getIntimacy_relation()));
                        addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_SEND_GIFT).setContent(user.getIntimacy_relation()).setUserId(entity.getFuser().getUser_id()).setUserName(entity.getFuser().getUser_nickname()).setUserColorfulNickname(entity.getFuser().getUser_colorful_nickname()).setUserSex(entity.getFuser().getUser_gender()).setUserMicId(user.getUser_id()).setUserMicName(user.getUser_nickname()).setGiftNumber(entity.getGift_number()).setGiftLogo(entity.getGift_logo()).setGiftName(entity.getGift_name()).build(), null);
                    }
                }
                addPublicChatData(null, newMsg);
                newMsg.clear();
                newMsg = null;
            }
        }


        mRoomBean.setRoom_total_rich(entity.getRoom_total_rich());
        if (!TextUtils.isEmpty(entity.getWeek_rank_top_avatar())) {
            mRoomBean.setWeek_rank_top_avatar(entity.getWeek_rank_top_avatar());
        }
        //更新顶部三个头
        if (mActivity != null && mRoomBean != null) {
            ((HnRoomActivity) mActivity).updateHeadRank(mRoomBean.getWeek_rank_top_avatar());
        }

        if (entity.getRoom_seat() != null && !entity.getRoom_seat().isEmpty()) {
            for (HnRoomImGiftMsgEntity.DataBean.RoomSeatBean roomSeatBean : entity.getRoom_seat()) {
                if (0 == Integer.parseInt(roomSeatBean.getRoom_seat_number())) {
                    if (mHostMessage == null)
                        mHostMessage = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
                    mHostMessage.setRoom_seat_heart_value(roomSeatBean.getRoom_seat_heart_value());
                    setHostHeart();
                    break;
                }
            }
            if (mSeatFragment != null) mSeatFragment.roomMicSeatHeartCoinGift(entity, -1, "0");

        }

        if (TtRoomConstans.ROOM_CATE_TEAMBATTLES.equals(mRoomBean.getRoom_category())) {
            if (mSeatFragment != null && entity.getRoom_team_battles_value() != null)
                mSeatFragment.teamBattlesValueChange(entity.getRoom_team_battles_value());
        }
        if (TtRoomConstans.ROOM_CATE_FRIEND.equals(mRoomBean.getRoom_category())) {
            if (mSeatFragment != null && entity.getRoom_friend_hat_info() != null)
                mSeatFragment.setMicSeatHeartLevel(entity.getRoom_friend_hat_info());
        }
        updataMarqueeData();
    }

    /**
     * 设置冠名信息
     */
    @SuppressLint("SetTextI18n")
    private void setCamptionData(TtEnterRoomMessageModel.DBean.NamingUserBean bean) {
        if (bean == null) return;
        if (TextUtils.isEmpty(bean.getUser_id())) return;

        if ("0".equals(bean.getUser_id())) {
            mIvComption.setVisibility(View.GONE);
            //没有冠名信息
            tvNoCamption.setText("暂无冠名");
//            mIvComptionWear.setImageResource(R.drawable.icon_no_camption);

            camptionBean = null;
        } else {
            FrescoExtKt.setControllerDefUrlNoPlace(mIvComption, bean.getUser_avatar());
            mIvComption.setVisibility(View.VISIBLE);
            if (!TextUtils.isEmpty(bean.getUser_nickname())) {
                String displayNickname = bean.getUser_nickname().length() >= 3
                        ? bean.getUser_nickname().substring(0, 3) : bean.getUser_nickname();
                HnColorfulNicknameUtil.setNicknameInText(tvNoCamption,
                        displayNickname + "...冠名", displayNickname,
                        bean.getUser_colorful_nickname());
            }
//            mIvComptionWear.setImageResource(R.drawable.icon_camption);
            camptionBean = bean;
        }
    }

    private void addNotifyAnim(HnRoomNotifyBean bean) {
        if (!HnPrefUtils.getBoolean(HnConstants.Setting.ROOM_NOTIFY_OPEN, true)) {
            return;
        }
        if (getActivity() != null && getActivity() instanceof HnRoomActivity) {
            ((HnRoomActivity) getActivity()).addRoomNotifyAnim(bean);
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
                HnLogUtils.e("", "房间全服广播：ser_time=" + ser_time + ",send_time=" + send_time + ",Long.parseLong(model.getDuration())=" + Long.parseLong(model.getDuration()));
                return;
            }
            if (mRoomBroadCastFragment == null) {
                mRoomBroadCastFragment = HnRoomBroadCastFragment.Companion.newInstance(model, ser_time);
                mRoomBroadCastFragment.setLiveHost(false);
                getChildFragmentManager().beginTransaction().replace(R.id.flBroadCast, mRoomBroadCastFragment, "broadCastFragment").commitAllowingStateLoss();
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

    private synchronized void resetViewParams() {
        if (mFramePk == null || flBroadCast == null || mRecyclerMsg == null || mActivity == null)
            return;
        RelativeLayout.LayoutParams boradcast_param = (RelativeLayout.LayoutParams) flBroadCast.getLayoutParams();
        RelativeLayout.LayoutParams recycler_param = (RelativeLayout.LayoutParams) msgTab.getLayoutParams();
        RelativeLayout.LayoutParams pk_param = (RelativeLayout.LayoutParams) mFramePk.getLayoutParams();
        boradcast_param.leftMargin = HnUtils.dip2px(mActivity, 16);
        boradcast_param.rightMargin = HnUtils.dip2px(mActivity, 75);

        if (mFramePk.getVisibility() == View.VISIBLE) {
            //有PK
            pk_param.addRule(RelativeLayout.BELOW, R.id.mFrameMicSeat);
            if (flBroadCast.getVisibility() == View.VISIBLE) {
                //有全服广播
                boradcast_param.topMargin = HnUtils.dip2px(mActivity, 52);
                recycler_param.addRule(RelativeLayout.BELOW, R.id.flBroadCast);
            } else {
                //没有全服广播
                boradcast_param.topMargin = HnUtils.dip2px(mActivity, 8);
                recycler_param.addRule(RelativeLayout.BELOW, R.id.flPk);
            }
        } else {
            //没有pk
            if (flBroadCast.getVisibility() == View.VISIBLE) {
                //有全服广播
                boradcast_param.topMargin = HnUtils.dip2px(mActivity, 16);
                boradcast_param.addRule(RelativeLayout.BELOW, R.id.mFrameMicSeat);
                recycler_param.addRule(RelativeLayout.BELOW, R.id.flBroadCast);
            } else {
                //没有全服广播
                boradcast_param.topMargin = HnUtils.dip2px(mActivity, 8);
                recycler_param.addRule(RelativeLayout.BELOW, R.id.mFrameMicSeat);
            }
        }
        flBroadCast.setLayoutParams(boradcast_param);
        msgTab.setLayoutParams(recycler_param);
        mFramePk.setLayoutParams(pk_param);
        try {
            if (mRecyclerMsg != null && !mRecyclerMsgScroll && mRecyclerMsg.canScrollVertically(1)) {
                mRecyclerMsg.scrollToPosition(mPublicChatAdapter.getDefItemCount() - 1);
            }
        } catch (Exception e) {
        }
    }

    public void matchServerImOrSocketMsg(HnRoomImMsgEntity entity) {
        if (mGson == null) mGson = new Gson();
        matchImOrSocketMsg(entity.getType(), entity, mGson.toJson(entity));
    }

    private synchronized void setMineEnterRoomAnim() {
        try {
            if (getArguments().getBoolean("join", true)) {
                mRoomBiz.getRoomEnterInfo(mRoomId, mRoomBean.getInviteUserId());
            }
        } catch (Exception e) {
        }
    }


    private void matchImOrSocketMsg(String msgType, HnRoomImMsgEntity entity, Object obj) {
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
            if (model == null || model.getData() == null || model.getData().getContent() == null || model.getData().getContent().isEmpty() || TextUtils.isEmpty(model.getData().getRoom_type())) {
                return;
            }
            switch (model.getData().getRoom_type()) {
                case "0"://全部房间
                    addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_ROOM_SYSTEM_NOTICE).setObj(model.getData().getContent()).build(), null);
                    break;
                case "1"://玩柚房间
                    addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_ROOM_SYSTEM_NOTICE).setObj(model.getData().getContent()).build(), null);
                    break;
                case "2"://认证主播房
                    break;
                case "3"://个人直播房
                    break;
                case "4"://指定房间
                    if (!TextUtils.isEmpty(mRoomId) && mRoomId.equals(entity.getData().getRoom_id())) {
                        addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_ROOM_SYSTEM_NOTICE).setObj(model.getData().getContent()).build(), null);
                    }
                    break;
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
                HnBroadCastModel model = mGson.fromJson(jsonObject.getJSONObject("data").toString(), HnBroadCastModel.class);
                String time = jsonObject.getString("time");
                updateBroadCastData(model, time);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (HnConstants.RoomImMsg.ROOM_HANG_UP_NOTIFY.equals(msgType)) {
            /**
             * 挂播提醒
             */
            if (entity != null && entity.getData() != null) {
                if (mHostMessage != null && HnUserControl.getInstance().isMe(mHostMessage.getUser_id())) {
                    CommDialog.newInstance(mActivity).setCanceledOnOutside(false).setTitleHint(entity.getData().getTitle()).setContent(entity.getData().getContent()).setRightText(entity.getData().getBtn_text()).setClickListen(new CommDialog.OneSelDialog() {
                        @Override
                        public void sureClick() {
                        }
                    }).show();
                }
            }
        } else if (HnConstants.RoomImMsg.USER_FIRST_ENTER_ROOM.equals(msgType)) {
            /**
             * 首次进房通知
             */
            if (entity != null && entity.getData() != null) {
//                hnNewUserRewardModel = new HnNewUserRewardModel(entity.getData().getGift_logo(),
//                        entity.getData().getGift_name(),
//                        entity.getData().getGift_num());
            }
        } else if (HnConstants.RoomImMsg.ROOM_SEND_PK_REWARD_NOTIFY.equals(msgType)) {
            /**
             * 获得PK场次奖励通知
             */
            if (mGson == null) {
                mGson = new Gson();
            }
            HnRoomPkRewardModel model = mGson.fromJson(obj.toString(), HnRoomPkRewardModel.class);
            if (model == null || model.getData() == null || model.getData().getGift_list() == null || model.getData().getGift_list().size() <= 0) {
                return;
            }
            mPkRewardList = model.getData().getGift_list();
            if (mPkFragment != null) {
                mPkFragment.setmRewardList(model.getData().getGift_list());
            }
        }
        if (TextUtils.isEmpty(entity.getData().getRoom_id())) {
            if (HnConstants.RoomImMsg.Room_System_Notice.equals(msgType)) {
                /**
                 * 系统通知
                 */
                if (entity.getData() != null) {
                    addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_NOTICE).setContent("系统通知：" + entity.getData().getContent()).build(), null);
                }
            }
        }
        if (TextUtils.isEmpty(mRoomId) || !mRoomId.equals(entity.getData().getRoom_id())) return;
        if (HnConstants.RoomImMsg.ROOM_CLEAR_PUBLIC.equals(msgType)) {
            clearPublicData();
            if (getActivity() instanceof HnRoomActivity) {
                ((HnRoomActivity) getActivity()).clearPublicData();
            }

        } else if (HnConstants.RoomImMsg.ROOM_VIOLATION_PROMPT.equals(msgType)) {
            if (getMineMicSeatPosition() >= 0) {
                HnRoomSuperHintInputDialog.newInstance(false, entity.getData().getContent(), mRoomId, mRoomBean.getRoom_number()).show(getChildFragmentManager());
            }
        } else if (HnConstants.RoomImMsg.Room_System_Notice.equals(msgType)) {
            /**
             * 系统通知
             */
            if (entity.getData() != null) {
                addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_NOTICE).setContent("系统通知：" + entity.getData().getContent()).build(), null);
            }
        } else if (HnConstants.RoomImMsg.Add_Room_Seat.equals(msgType)) {
            HnWriteLogSDCard.writeLog("玩柚房消息分配-" + msgType, obj.toString(), null);
            /**
             * 上麦
             */
            if ((TtRoomConstans.HOST_SEAT_NUMBER + "").equals(entity.getData().getSeat_number())) {
                /**
                 * 主持位
                 */
                if (entity != null && entity.getData() != null && mRoomBean != null) {
                    mRoomBean.setHost_seat_effects_source(entity.getData().getHost_seat_effects_source());
                    mRoomBean.setRoom_background_img(entity.getData().getRoom_background_img());
                    mRoomBean.setHost_seat_effects_source(entity.getData().getRoom_background_source());
                    if (mActivity != null) {
                        updateHostBgSvga(entity.getData().getRoom_background_img(), entity.getData().getRoom_background_source(), entity.getData().getHost_seat_effects_source());
                    }
                }
                if (getMineSeatPosition() == 0) {
                    /**
                     * 被挤下主持位
                     */
                    if (!HnUserControl.getInstance().isMe(entity.getData().getFuser().getUser_id())) {
                        setDownMicSeat(true);
                        setWaitMicNum();
                    }
                    if (mIvCloseHostMic != null) mIvCloseHostMic.setVisibility(View.GONE);
                }
                mRoomBean.setRoom_total_radio_guard(entity.getData().getRoom_total_radio_guard());
                if (mHostMessage == null) {
                    mHostMessage = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
                }
                mHostMessage.setRoom_seat_number(TtRoomConstans.HOST_SEAT_NUMBER + "");
                mHostMessage.setUser_id(entity.getData().getFuser().getUser_id());
                mHostMessage.setUser_avatar(entity.getData().getFuser().getUser_avatar());
                mHostMessage.setUser_nickname(entity.getData().getFuser().getUser_nickname());
                mHostMessage.setUser_colorful_nickname(entity.getData().getFuser().getUser_colorful_nickname());
                mHostMessage.setRoom_seat_voice_flg("Y");
                mHostMessage.setUser_avatar_frame(entity.getData().getFuser().getUser_avatar_frame());
                mHostMessage.setUser_frame_source(entity.getData().getFuser().getUser_frame_source());
                mHostMessage.setUser_sound_wave_source(entity.getData().getFuser().getUser_sound_wave_source());
                mHostMessage.setIs_last_month_super_user(entity.getData().getFuser().getIs_last_month_super_user());
                setHostMessage(mHostMessage);

                addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_ROOM_DOWN_OR_UP_SEAT).setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname()).setContent(entity.getData().getSeat_number()).setUpSeat(true).build(), null);
            } else if ((TtRoomConstans.BOSS_SEAT_NUMBER + "").equals(entity.getData().getSeat_number())) {
                if (mBossMessage == null) {
                    mBossMessage = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
                }
                if (HnUserControl.getInstance().isMe(entity.getData().getFuser().getUser_id())) {
                    mRoomBean.setWait_flg("N");
                    mRoomBean.setNew_wait_location(null);
                }
                mBossMessage.setRoom_seat_number(TtRoomConstans.BOSS_SEAT_NUMBER + "");
                mBossMessage.setUser_id(entity.getData().getFuser().getUser_id());
                mBossMessage.setUser_avatar(entity.getData().getFuser().getUser_avatar());
                mBossMessage.setUser_nickname(entity.getData().getFuser().getUser_nickname());
                mBossMessage.setRoom_seat_voice_flg(entity.getData().getRoom_seat_voice_flg());
                mBossMessage.setUser_avatar_frame(entity.getData().getFuser().getUser_avatar_frame());
                mBossMessage.setUser_frame_source(entity.getData().getFuser().getUser_frame_source());
                mBossMessage.setUser_sound_wave_source(entity.getData().getFuser().getUser_sound_wave_source());
                mBossMessage.setIs_last_month_super_user(entity.getData().getFuser().getIs_last_month_super_user());
                setBossMessage(mBossMessage);

                addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_ROOM_DOWN_OR_UP_SEAT).setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname()).setContent(entity.getData().getSeat_number()).setUpSeat(true).build(), null);

                if (mRoomBean != null && TtRoomConstans.ROOM_SMALL_CIRCLE.equals(mRoomBean.getRoom_category())) {
                    setWaitMicNum();
                }
                if (isBiding() && HnUserControl.getInstance().isMe(entity.getData().getFuser().getUser_id())) {
                    isMeOnSeat = true;
                    mTvGoMicUserNum.setVisibility(View.GONE);
                    if (mTvGoMic != null) mTvGoMic.setText("下麦");
                }
            } else {
                if (mSeatFragment != null) {
                    mSeatFragment.roomMicSeatUpOrDown(entity, Integer.parseInt(entity.getData().getSeat_number()) - 1, true);
                }
                if (TtRoomConstans.ROOM_TOMIC_ACTIVE.equals(entity.getData().getAction_flg())) {
                    /**
                     * 自由麦上麦，匹配room_seat
                     */
                    if (HnUserControl.getInstance().isMe(entity.getData().getFuser().getUser_id())) {
                        setUpMicSeat(Integer.parseInt(entity.getData().getSeat_number()), MINE_MIC_OPEN, false);
                        if (TtRoomConstans.ROOM_MODEL_FREE.equals(mRoomBean.getRoom_live_model())) {
                            //自由麦模式
                            mTvGoMic.setText("下麦");
                            isMeOnSeat = true;
                        }
                    }
                } else {
                    /**
                     * 被抱上麦
                     */
                    mRoomBean.getNew_room_seat_wait_count().setOrdinary(mRoomBean.getNew_room_seat_wait_count().getOrdinary() - 1);
                    if (HnUserControl.getInstance().isMe(entity.getData().getFuser().getUser_id())) {
                        if ("Y".equals(entity.getData().getRoom_seat_voice_flg())) {
                            MINE_MIC_SERVER_OPEN = true;
                            setUpMicSeat(Integer.parseInt(entity.getData().getSeat_number()), MINE_MIC_OPEN, false);
                        } else {
                            MINE_MIC_SERVER_OPEN = false;
                            setUpMicSeat(Integer.parseInt(entity.getData().getSeat_number()), false, false);
                        }
                        mRoomBean.setWait_flg("N");
                        mRoomBean.setNew_wait_location(null);
                        if (mSeatFragment != null)
                            mSeatFragment.setWaitNumState(mRoomBean.getNew_room_seat_wait_count().getOrdinary() + "", 1, mRoomBean.getNew_wait_location());
                    }
                    EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Leave_RoomWaitMicSeat_Num, entity.getData().getFuser()));
                    setWaitMicNum();
                }
                addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_ROOM_DOWN_OR_UP_SEAT).setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname()).setContent(entity.getData().getSeat_number()).setUpSeat(true).build(), null);

            }
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Room_Seat_SendALL_Update, getMicSeatUser()));

            //亲密关系上麦
            if (entity.getData() == null || entity.getData().getIntimacy_relation() == null) {
                return;
            }
            startRelationAnim(entity.getData().getIntimacy_relation());

        } else if (HnConstants.RoomImMsg.Leave_Room_Seat.equals(msgType)) {
            /**
             * 下麦
             */
            if (HnUserControl.getInstance().isMe(entity.getData().getFuser().getUser_id())) {
                setDownMicSeat(true);
            }
            if ((TtRoomConstans.HOST_SEAT_NUMBER + "").equals(entity.getData().getSeat_number())) {
                /**
                 * 下主持位
                 */

                if (entity != null && entity.getData() != null && mRoomBean != null) {
                    mRoomBean.setHost_seat_effects_source(entity.getData().getHost_seat_effects_source());
                    mRoomBean.setRoom_background_img(entity.getData().getRoom_background_img());
                    mRoomBean.setHost_seat_effects_source(entity.getData().getRoom_background_source());
                    if (mActivity != null) {
                        updateHostBgSvga(entity.getData().getRoom_background_img(), entity.getData().getRoom_background_source(), entity.getData().getHost_seat_effects_source());
                    }
                }

                if (mHostMessage == null) {
                    mHostMessage = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
                }
                mHostMessage.setRoom_seat_number(TtRoomConstans.HOST_SEAT_NUMBER + "");
                mHostMessage.setUser_id("0");
                mHostMessage.setUser_avatar("");
                mHostMessage.setUser_nickname("");
                mHostMessage.setUser_avatar_frame("0");
                mHostMessage.setUser_frame_source(null);
                mHostMessage.setIs_last_month_super_user("");
                if (mIvCloseHostMic != null) {
                    mIvCloseHostMic.setVisibility(View.GONE);
                }
                if (mPortraitAnimator != null) {
                    mPortraitAnimator.forceStop();
                }
                setHostMessage(mHostMessage);
                if (mPkFragment != null) {
                    mPkFragment.setHostId("", true);
                }

                addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_ROOM_DOWN_OR_UP_SEAT).setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname()).setContent(entity.getData().getSeat_number()).setUpSeat(false).build(), null);

            } else if ((TtRoomConstans.BOSS_SEAT_NUMBER + "").equals(entity.getData().getSeat_number())) {
                if (mBossMessage == null) {
                    mBossMessage = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
                }
                mBossMessage.setRoom_seat_number(TtRoomConstans.BOSS_SEAT_NUMBER + "");
                mBossMessage.setUser_id("0");
                mBossMessage.setUser_avatar("");
                mBossMessage.setUser_nickname("");
                mBossMessage.setUser_avatar_frame("0");
                mBossMessage.setUser_frame_source(null);
                if (mIvBossCloseMic != null) mIvBossCloseMic.setVisibility(View.GONE);
                if (mPortraitBossAnimator != null) mPortraitBossAnimator.forceStop();
                mBossMessage.setIs_last_month_super_user("");
                setBossMessage(mBossMessage);

                addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_ROOM_DOWN_OR_UP_SEAT).setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname()).setContent(entity.getData().getSeat_number()).setUpSeat(false).build(), null);
            } else {
                /**
                 * 其他位下麦
                 */
                if (mSeatFragment != null) {
                    mSeatFragment.roomMicSeatUpOrDown(null, Integer.parseInt(entity.getData().getSeat_number()) - 1, false);
                }

                addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_ROOM_DOWN_OR_UP_SEAT).setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname()).setContent(entity.getData().getSeat_number()).setUpSeat(false).build(), null);
            }

            setWaitMicNum();
            setWaitBossMicNum();
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Room_Seat_SendALL_Update, getMicSeatUser()));
        } else if (HnConstants.RoomImMsg.Change_Room_Seat.equals(msgType)) {
            /**
             * 改变麦序
             */
            int oldSeat = Integer.parseInt(entity.getData().getOld_seat_number());
            if (TtRoomConstans.BOSS_SEAT_NUMBER == oldSeat) {
                setBossMessage(null);
            }
            if (!HnUserControl.getInstance().isMe(entity.getData().getFuser().getUser_id())) {
                int newSeat = Integer.parseInt(entity.getData().getNew_seat_number());

                if (mSeatFragment != null) mSeatFragment.userChangeMicSeat(newSeat, oldSeat);
                syncChangedMicSeatColorfulNickname(entity, newSeat);
            } else {
                setMineSeatPostion(Integer.parseInt(entity.getData().getNew_seat_number()));
            }
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Room_Seat_SendALL_Update, getMicSeatUser()));
            addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_SYSTEM).setContent(String.format(HnUiUtils.getString(R.string.user_go_to_number_seat), entity.getData().getFuser().getUser_nickname(), entity.getData().getNew_seat_number())).setContentNickname(entity.getData().getFuser().getUser_nickname()).setContentColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname()).setUserSex(entity.getData().getFuser().getUser_gender()).setUserId(entity.getData().getFuser().getUser_id()).setUserShowNew(false).build(), null);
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
                    ((HnRoomActivity) getActivity()).setmIsShutUp(false);
                }
                addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_SYSTEM).setContent(HnUiUtils.getString(R.string.you_have_can_send_chat)).setUserSex(HnUserControl.getInstance().getUserGender()).setUserId(entity.getData().getUser_id()).setUserShowNew(false).build(), null);
            }

        } else if (HnConstants.RoomImMsg.Prohibit_Talk.equals(msgType)) {
            /**
             * 被禁言
             */
            if (HnUserControl.getInstance().isMe(entity.getData().getUser_id())) {
                if (getActivity() != null) {
                    ((HnRoomActivity) getActivity()).setmIsShutUp(true);
                }
                addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_SYSTEM).setContent(HnUiUtils.getString(R.string.you_have_notcan_send_chat)).setUserSex(HnUserControl.getInstance().getUserGender()).setUserId(entity.getData().getUser_id()).setUserShowNew(false).build(), null);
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
                if (getActivity() != null)
                    ((HnRoomActivity) getActivity()).setCompleteLeaveRoom(true);
                setUserLeaveChannel();
                mActivity.finish();
            } else {

                /**
                 * 如果离开的用户在麦上
                 */
                if ("Y".equals(entity.getData().getSeat_flg())) {
                    if ((TtRoomConstans.HOST_SEAT_NUMBER + "").equals(entity.getData().getSeat_number())) {
                        if (mHostMessage == null) {
                            mHostMessage = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
                        }
                        mHostMessage.setRoom_seat_number(TtRoomConstans.HOST_SEAT_NUMBER + "");
                        mHostMessage.setUser_id("0");
                        mHostMessage.setUser_avatar("");
                        mHostMessage.setUser_nickname("");
                        mHostMessage.setUser_avatar_frame("0");
                        mHostMessage.setUser_frame_source(null);
                        if (mPortraitAnimator != null) mPortraitAnimator.forceStop();
                        mHostMessage.setIs_last_month_super_user("");
                        setHostMessage(mHostMessage);
                        if (mPkFragment != null) {
                            mPkFragment.setHostId("", true);
                        }
                        addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_SYSTEM).setContent(String.format(HnUiUtils.getString(R.string.user_leave_host_seat), entity.getData().getUser_nickname())).setContentNickname(entity.getData().getUser_nickname()).setContentColorfulNickname(entity.getData().getUser_colorful_nickname()).setUserSex(HnConstants.GIRL).setUserId(entity.getData().getUser_id()).setUserShowNew(false).build(), null);
                    } else if ((TtRoomConstans.BOSS_SEAT_NUMBER + "").equals(entity.getData().getSeat_number())) {
                        if (mBossMessage == null) {
                            mBossMessage = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
                        }
                        mBossMessage.setRoom_seat_number(TtRoomConstans.BOSS_SEAT_NUMBER + "");
                        mBossMessage.setUser_id("0");
                        mBossMessage.setUser_avatar("");
                        mBossMessage.setUser_nickname("");
                        mBossMessage.setUser_avatar_frame("0");
                        mBossMessage.setUser_frame_source(null);
                        if (mPortraitBossAnimator != null) mPortraitBossAnimator.forceStop();
                        mBossMessage.setIs_last_month_super_user("");
                        setBossMessage(mBossMessage);
                        addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_SYSTEM).setContent(String.format(HnUiUtils.getString(R.string.user_leave_boss_seat), entity.getData().getUser_nickname())).setContentNickname(entity.getData().getUser_nickname()).setContentColorfulNickname(entity.getData().getUser_colorful_nickname()).setUserSex(HnConstants.GIRL).setUserId(entity.getData().getUser_id()).setUserShowNew(false).build(), null);
                    } else {

                        if (mSeatFragment != null) {
                            mSeatFragment.roomMicSeatUpOrDown(null, Integer.parseInt(entity.getData().getSeat_number()) - 1, false);
                        }
                        addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_SYSTEM).setContent(String.format(HnUiUtils.getString(R.string.user_leave_number_seat), entity.getData().getUser_nickname(), entity.getData().getSeat_number())).setContentNickname(entity.getData().getUser_nickname()).setContentColorfulNickname(entity.getData().getUser_colorful_nickname()).setUserSex(HnConstants.GIRL).setUserId(entity.getData().getUser_id()).setUserShowNew(false).build(), null);
                    }
                }
                if ("Y".equals(entity.getData().getSeat_wait_flg())) {
                    if (TtRoomConstans.ROOM_WAIT_BOSS.equals(entity.getData().getSeat_wait_category())) {
                        mRoomBean.getNew_room_seat_wait_count().setBoss(mRoomBean.getNew_room_seat_wait_count().getBoss() - 1);
//                        EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Leave_RoomWaitBossMicSeat_Num, entity.getData().getFuser()));
                    } else {
                        mRoomBean.getNew_room_seat_wait_count().setOrdinary(mRoomBean.getNew_room_seat_wait_count().getOrdinary() - 1);
//                        EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Leave_RoomWaitMicSeat_Num, entity.getData().getFuser()));
                    }

                    if (mSeatFragment != null)
                        mSeatFragment.setWaitNumState(mRoomBean.getNew_room_seat_wait_count().getOrdinary() + "", -1, mRoomBean.getNew_wait_location());
                    setWaitMicNum();
                    setWaitBossMicNum();
                }

                if (getActivity() != null)
                    ((HnRoomActivity) getActivity()).changeRoomOnlineNum(entity.getData().getRoom_online_count());
                mRoomBean.setRoom_online_count(entity.getData().getRoom_online_count());
            }
        } else if (HnConstants.RoomImMsg.Join_Room.equals(msgType)) {
            /**
             * 进入房间
             */
            if (HnUserControl.getInstance().isMe(entity.getData().getUser_id())) {

            } else {
                if (getActivity() != null) {
                    ((HnRoomActivity) getActivity()).changeRoomOnlineNum(entity.getData().getRoom_online_count());
                }
            }
            mRoomBean.setRoom_online_count(entity.getData().getRoom_online_count());

            if (entity.getData().getIntimacy_relation_enter_notify() != null && !TextUtils.isEmpty(entity.getData().getIntimacy_relation_enter_notify().getNotify())) {
                addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_ROOM_RELATION_ENTER_ROOM).setObj(entity.getData().getIntimacy_relation_enter_notify()).build(), null);
            } else {

                if (!TextUtils.isEmpty(entity.getData().getIs_all_notice()) && "Y".equals(entity.getData().getIs_all_notice())) {
                    if (entity.getData().getFuser() == null || TextUtils.isEmpty(entity.getData().getFuser().getUser_agent_category())) {
                        addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_ENTER_ROOM_TREAD).setContent(entity.getData().getIs_all_notice()).setUserId(entity.getData().getFuser().getUser_id()).setUserName(entity.getData().getFuser().getUser_nicknameLength()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname()).setUserSex(entity.getData().getFuser().getUser_gender()).setUserRichLv(entity.getData().getFuser().getUser_rich_level()).setUserShowNew(entity.getData().getFuser().getUserShowNew()).setUserMicName(entity.getData().getInvite_user_nickname()).setUserMicSex(entity.getData().getInvite_user_gender()).setUser_agent_category(entity.getData().getUser_agent_category()).build(), null);
                    } else {
                        addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_ENTER_ROOM_TREAD).setContent(entity.getData().getIs_all_notice()).setUserId(entity.getData().getFuser().getUser_id()).setUserName(entity.getData().getFuser().getUser_nicknameLength()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname()).setUserSex(entity.getData().getFuser().getUser_gender()).setUserRichLv(entity.getData().getFuser().getUser_rich_level()).setUserShowNew(entity.getData().getFuser().getUserShowNew()).setUserMicName(entity.getData().getInvite_user_nickname()).setUserMicSex(entity.getData().getInvite_user_gender()).setUser_agent_category(entity.getData().getFuser().getUser_agent_category()).build(), null);
                    }
                } else {

                    if (TextUtils.isEmpty(entity.getData().getInvite_user_id()) || "0".equals(entity.getData().getInvite_user_id())) {
                        if (entity.getData().getFuser() == null || TextUtils.isEmpty(entity.getData().getFuser().getUser_agent_category())) {
                            addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_ENTER_ROOM).setContent(entity.getData().getFuser().getUser_nicknameLength()).setContentNickname(entity.getData().getFuser().getUser_nicknameLength()).setContentColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname()).setUserSex(entity.getData().getFuser().getUser_gender()).setUserId(entity.getData().getFuser().getUser_id()).setUserRichLv(entity.getData().getFuser().getUser_rich_level()).setUserCharmLv(entity.getData().getFuser().getUser_charm_level()).setUserShowNew(entity.getData().getFuser().getUserShowNew()).setUserNobilitySource(entity.getData().getFuser().getUser_nobility_source()).setEnter_room_day_number(entity.getData().getEnter_room_day_number()).setUser_agent_category(entity.getData().getUser_agent_category()).build(), null

                            );

                        } else {
                            addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_ENTER_ROOM).setContent(entity.getData().getFuser().getUser_nicknameLength()).setContentNickname(entity.getData().getFuser().getUser_nicknameLength()).setContentColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname()).setUserSex(entity.getData().getFuser().getUser_gender()).setUserId(entity.getData().getFuser().getUser_id()).setUserRichLv(entity.getData().getFuser().getUser_rich_level()).setUserCharmLv(entity.getData().getFuser().getUser_charm_level()).setUserShowNew(entity.getData().getFuser().getUserShowNew()).setUserNobilitySource(entity.getData().getFuser().getUser_nobility_source()).setEnter_room_day_number(entity.getData().getEnter_room_day_number()).setUser_agent_category(entity.getData().getFuser().getUser_agent_category()).build(), null);
                        }

                    } else {
                        if (entity.getData().getFuser() == null || TextUtils.isEmpty(entity.getData().getFuser().getUser_agent_category())) {
                            addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_ENTER_ROOM_TREAD).setUserId(entity.getData().getFuser().getUser_id()).setUserName(entity.getData().getFuser().getUser_nicknameLength()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname()).setUserSex(entity.getData().getFuser().getUser_gender()).setUserRichLv(entity.getData().getFuser().getUser_rich_level()).setUserShowNew(entity.getData().getFuser().getUserShowNew()).setUserMicName(entity.getData().getInvite_user_nickname()).setUserMicSex(entity.getData().getInvite_user_gender()).setUser_agent_category(entity.getData().getUser_agent_category()).build(), null);
                        } else {
                            addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_ENTER_ROOM_TREAD).setUserId(entity.getData().getFuser().getUser_id()).setUserName(entity.getData().getFuser().getUser_nicknameLength()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname()).setUserSex(entity.getData().getFuser().getUser_gender()).setUserRichLv(entity.getData().getFuser().getUser_rich_level()).setUserShowNew(entity.getData().getFuser().getUserShowNew()).setUserMicName(entity.getData().getInvite_user_nickname()).setUserMicSex(entity.getData().getInvite_user_gender()).setUser_agent_category(entity.getData().getFuser().getUser_agent_category()).build(), null);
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
                    ((HnRoomActivity) getActivity()).addRoomEnterMount(new HnBigGiftBean(entity.getData().getFuser().getUser_id(), entity.getData().getFuser().getUser_mount_source(), entity.getData().getFuser().getUser_mount(), entity.getData().getFuser().getUser_mount_name(), entity.getData().getFuser().getUser_nicknameLength()));
                }

            if (entity.getData().getWelcome_user() != null && !TextUtils.isEmpty(entity.getData().getWelcome_user().getUser_id()) && !HnUserControl.getInstance().isMe(mRoomBean.getRoom_owner_info().getUser_id())) {
                if (entity.getData().getFuser() == null || TextUtils.isEmpty(entity.getData().getFuser().getUser_agent_category())) {
                    addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_AUTO_WELCOME).setContent(entity.getData().getFuser().getUser_nickname()).setUserId(entity.getData().getWelcome_user().getUser_id()).setUserName(entity.getData().getWelcome_user().getUser_nickname()).setUserColorfulNickname(entity.getData().getWelcome_user().getUser_colorful_nickname()).setUserAvater(entity.getData().getWelcome_user().getUser_avatar()).setUserTitleSource(entity.getData().getWelcome_user().getUser_title_source()).setUserSex(entity.getData().getWelcome_user().getUser_gender()).setUserRichLv(entity.getData().getWelcome_user().getUser_rich_level()).setUserType(entity.getData().getWelcome_user().getUser_role_flg()).setUserShowNew(entity.getData().getWelcome_user().getUserShowNew()).setGuardType(entity.getData().getWelcome_user().getUser_radio_guard_top_flg()).setUserNumber(entity.getData().getWelcome_user().getUser_number()).setUserCharmLv(entity.getData().getWelcome_user().getUser_charm_level()).setUserNobilitySource(entity.getData().getWelcome_user().getUser_nobility_source()).setHouse(TtRoomConstans.userIsOwner(entity.getData().getWelcome_user().getUser_role_flg())).setRoomName(mRoomBean.getRoom_name()).setUser_agent_category(entity.getData().getUser_agent_category()).setUser_bubble_source(entity.getData().getWelcome_user().getUser_bubble_source()).build(), null);
                } else {
                    addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_AUTO_WELCOME).setContent(entity.getData().getFuser().getUser_nickname()).setUserId(entity.getData().getWelcome_user().getUser_id()).setUserName(entity.getData().getWelcome_user().getUser_nickname()).setUserColorfulNickname(entity.getData().getWelcome_user().getUser_colorful_nickname()).setUserAvater(entity.getData().getWelcome_user().getUser_avatar()).setUserTitleSource(entity.getData().getWelcome_user().getUser_title_source()).setUserSex(entity.getData().getWelcome_user().getUser_gender()).setUserRichLv(entity.getData().getWelcome_user().getUser_rich_level()).setUserType(entity.getData().getWelcome_user().getUser_role_flg()).setUserShowNew(entity.getData().getWelcome_user().getUserShowNew()).setGuardType(entity.getData().getWelcome_user().getUser_radio_guard_top_flg()).setUserNumber(entity.getData().getWelcome_user().getUser_number()).setUserCharmLv(entity.getData().getWelcome_user().getUser_charm_level()).setUserNobilitySource(entity.getData().getWelcome_user().getUser_nobility_source()).setHouse(TtRoomConstans.userIsOwner(entity.getData().getWelcome_user().getUser_role_flg())).setRoomName(mRoomBean.getRoom_name()).setUser_agent_category(entity.getData().getFuser().getUser_agent_category()).setUser_bubble_source(entity.getData().getWelcome_user().getUser_bubble_source()).build(), null);
                }

            }

        } else if (HnConstants.RoomImMsg.Leave_Room.equals(msgType)) {

            /**
             * 如果离开的用户在麦上
             */
            if ("Y".equals(entity.getData().getSeat_flg())) {
                if ((TtRoomConstans.HOST_SEAT_NUMBER + "").equals(entity.getData().getSeat_number())) {
                    if (mHostMessage == null) {
                        mHostMessage = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
                    }
                    mHostMessage.setRoom_seat_number(TtRoomConstans.HOST_SEAT_NUMBER + "");
                    mHostMessage.setUser_id("0");
                    mHostMessage.setUser_avatar("");
                    mHostMessage.setUser_nickname("");
                    mHostMessage.setUser_avatar_frame("0");
                    mHostMessage.setUser_frame_source(null);
                    if (mPortraitAnimator != null) mPortraitAnimator.forceStop();
                    mHostMessage.setIs_last_month_super_user("");
                    setHostMessage(mHostMessage);

                    addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_SYSTEM).setContent(String.format(HnUiUtils.getString(R.string.user_leave_host_seat), entity.getData().getFuser().getUser_nickname())).setContentNickname(entity.getData().getFuser().getUser_nickname()).setContentColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname()).setUserSex(entity.getData().getFuser().getUser_gender()).setUserId(entity.getData().getFuser().getUser_id()).setUserShowNew(false).build(), null);
                    if (mActivity != null && !mActivity.isFinishing()) {
                        updateHostBgSvga(null);
                    }
                } else if ((TtRoomConstans.BOSS_SEAT_NUMBER + "").equals(entity.getData().getSeat_number())) {
                    if (mBossMessage == null) {
                        mBossMessage = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
                    }
                    mBossMessage.setRoom_seat_number(TtRoomConstans.BOSS_SEAT_NUMBER + "");
                    mBossMessage.setUser_id("0");
                    mBossMessage.setUser_avatar("");
                    mBossMessage.setUser_nickname("");
                    mBossMessage.setUser_avatar_frame("0");
                    mBossMessage.setUser_frame_source(null);
                    if (mPortraitBossAnimator != null) mPortraitBossAnimator.forceStop();
                    mBossMessage.setIs_last_month_super_user("");
                    setBossMessage(mBossMessage);
                    addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_SYSTEM).setContent(String.format(HnUiUtils.getString(R.string.user_leave_boss_seat), entity.getData().getFuser().getUser_nickname())).setContentNickname(entity.getData().getFuser().getUser_nickname()).setContentColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname()).setUserSex(entity.getData().getFuser().getUser_gender()).setUserId(entity.getData().getFuser().getUser_id()).setUserShowNew(false).build(), null);
                } else {

                    if (mSeatFragment != null)
                        mSeatFragment.roomMicSeatUpOrDown(null, Integer.parseInt(entity.getData().getSeat_number()) - 1, false);

                    addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_SYSTEM).setContent(String.format(HnUiUtils.getString(R.string.user_leave_number_seat), entity.getData().getFuser().getUser_nickname(), entity.getData().getSeat_number())).setContentNickname(entity.getData().getFuser().getUser_nickname()).setContentColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname()).setUserSex(entity.getData().getFuser().getUser_gender()).setUserId(entity.getData().getFuser().getUser_id()).setUserShowNew(false).build(), null);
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
                setWaitBossMicNum();

            }

            /**
             * 离开房间
             */
            if (HnUserControl.getInstance().isMe(entity.getData().getFuser().getUser_id())) {
                if (getActivity() != null)
                    ((HnRoomActivity) getActivity()).setCompleteLeaveRoom(true);
                setUserLeaveChannel();
                mActivity.finish();
                return;
            }
            if (getActivity() != null)
                ((HnRoomActivity) getActivity()).changeRoomOnlineNum(entity.getData().getRoom_online_count());
            mRoomBean.setRoom_online_count(entity.getData().getRoom_online_count());
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Room_Seat_SendALL_Update, getMicSeatUser()));
        } else if (HnConstants.RoomImMsg.Update_Room.equals(msgType)) {
            /**
             * 房间信息修改
             * 要注意是自由麦 还是排麦  是否需要密码   房间类型  房间背景等
             */
            if (TtRoomConstans.isNewRoomTip(entity.getData().getRoom_category())) {
                HnToastUtils.showToastShort(HnUiUtils.getString(R.string.new_room_tip_please_updata_app));
                if (getActivity() != null)
                    ((HnRoomActivity) getActivity()).setCompleteLeaveRoom(true);
                setUserLeaveChannel();
                mActivity.finish();
                return;
            }

            if (entity.getData() != null && mRoomBean != null) {
                mRoomBean.setHost_seat_effects_source(entity.getData().getHost_seat_effects_source());
                if (mActivity != null) {
                    updateHostBgSvga(entity.getData().getRoom_background_img(), entity.getData().getRoom_background_source(), entity.getData().getHost_seat_effects_source());
                }
            }


            String mOldRoomTip = mRoomBean.getRoom_category();
            if (!mRoomBean.getRoom_live_model().equals(entity.getData().getRoom_live_model())) {
                addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_SYSTEM).setContent(TtRoomConstans.ROOM_MODEL_FREE.equals(entity.getData().getRoom_live_model()) ? "当前房间为自由麦模式" : "当前房间为排麦模式").build(), null);
            }
            mRoomBean.setRoom_step("0");
            mRoomBean.setRoom_step_duration(0);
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
                    ((HnRoomActivity) getActivity()).setCompleteLeaveRoom(true);
                setUserLeaveChannel();
                mActivity.finish();
                return;
            }
            if ("N".equals(entity.getData().getRoom_open_flg())) {
                if (TtRoomConstans.userIsSuperAdmin(mRoomBean.getUser_role_flg()) || TtRoomConstans.userIsOwner(mRoomBean.getUser_role_flg())) {
                } else {
                    if (mActivity.mActivityOnResume) {
                        mActivity.setTipDialog(HnUiUtils.getString(R.string.room_is_close), HnTipDialog.Builder.ICON_TYPE_SUCCESS, () -> {
                            if (mActivity == null || mActivity.isFinishing()) return;
                            if (getActivity() != null)
                                ((HnRoomActivity) getActivity()).setCompleteLeaveRoom(true);
                            setUserLeaveChannel();
                            mActivity.finish();
                        });
                    } else {
                        HnToastUtils.showToastShort(HnUiUtils.getString(R.string.room_is_close));
                        if (getActivity() != null)
                            ((HnRoomActivity) getActivity()).setCompleteLeaveRoom(true);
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
            setWaitBossMicNum();
            if (getActivity() != null) {
                ((HnRoomActivity) getActivity()).setRoomChangeTip(mRoomBean.getRoom_category());
                ((HnRoomActivity) getActivity()).setRoomTitle(mRoomBean.getRoom_name());
                ((HnRoomActivity) getActivity()).setRoomTitlePwdIcon(mRoomBean.getRoom_auth_flg());
            }

            if (TtRoomConstans.ROOM_CATE_RADIO.equals(mRoomBean.getRoom_category())) {
                /**
                 * 电台全部下麦
                 */
                if (getMineSeatPosition() != 0) {
                    setDownMicSeat(true);
                }
                if (mSeatFragment != null) mSeatFragment.roomMicSeatUpOrDown(null, -1, false);
            }

            if (!mOldRoomTip.equals(mRoomBean.getRoom_category())) {
                setHostMessage(mHostMessage);

                if (mBossMessage == null) {
                    mBossMessage = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
                    mBossMessage.setRoom_seat_number(TtRoomConstans.BOSS_SEAT_NUMBER + "");
                    mBossMessage.setUser_id("0");
                    mBossMessage.setUser_avatar("");
                    mBossMessage.setUser_nickname("");
                    mBossMessage.setUser_avatar_frame("0");
                    mBossMessage.setUser_frame_source(null);
                    if (mPortraitBossAnimator != null) mPortraitBossAnimator.forceStop();
                }
                mBossMessage.setIs_last_month_super_user("");
                setBossMessage(mBossMessage);

                changeRoomMicSeatMode(mOldRoomTip);
            }


        } else if (HnConstants.RoomImMsg.Open_Treasure.equals(msgType)) {
            List<HnRoomPublicChatBean> newMsg = new ArrayList<>();
            for (HnRoomImMsgEntity.DataBean.GiftListBean gift : entity.getData().getGift_list()) {
                newMsg.add(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_SEND_TREASURE_OPEN).setUserId(entity.getData().getFuser().getUser_id()).setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname()).setUserSex(entity.getData().getFuser().getUser_gender()).setUserMicId(entity.getData().getFuser().getUser_id()).setUserMicName(entity.getData().getFuser().getUser_nickname()).setGiftNumber(gift.getGift_number()).setGiftLogo(gift.getGift_logo()).setGiftName(gift.getGift_name()).setTreasureIcon(entity.getData().getTreasure_icon()).setTreasureNum(entity.getData().getTreasure_number()).setTreasureName(entity.getData().getTreasure_name()).build());
            }
            addPublicChatData(null, newMsg);
            newMsg.clear();
            newMsg = null;
        } else if (HnConstants.RoomImMsg.Enter_Seat_Wait.equals(msgType)) {
            /**
             * 新增上麦申请
             */
            mRoomBean.getNew_room_seat_wait_count().setOrdinary(entity.getData().getNew_wait_count().getOrdinary());
            mRoomBean.getNew_room_seat_wait_count().setBoss(entity.getData().getNew_wait_count().getBoss());
            if (HnUserControl.getInstance().isMe(entity.getData().getUser_id())) {
                setMineSeatPostion(-1);
                mRoomBean.setWait_flg("Y");
                if (TtRoomConstans.BOSS_SEAT_NUMBER == entity.getData().getWait_number()) {
                    mRoomBean.setNew_wait_location(TtRoomConstans.ROOM_WAIT_BOSS);
                    mRoomBean.getNew_room_seat_wait_count().setBoss(entity.getData().getNew_wait_count().getBoss());

                } else {
                    mRoomBean.getNew_room_seat_wait_count().setOrdinary(entity.getData().getNew_wait_count().getOrdinary());
                    mRoomBean.setNew_wait_location(TtRoomConstans.ROOM_WAIT_NORMAL);
                    if (mSeatFragment != null)
                        mSeatFragment.setWaitNumState(mRoomBean.getNew_room_seat_wait_count().getOrdinary() + "", 0, mRoomBean.getNew_wait_location());
                }
            }
            if (TtRoomConstans.BOSS_SEAT_NUMBER == entity.getData().getWait_number()) {
                setWaitBossMicNum();
                EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Add_RoomWaitBossMicSeat_Num, entity.getData().getFuser()));
            } else {
                setWaitMicNum();
                EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Add_RoomWaitMicSeat_Num, entity.getData().getFuser()));
            }
        } else if (HnConstants.RoomImMsg.Leave_Seat_Wait.equals(msgType)) {
            /**
             * 退出上麦申请
             */
            mRoomBean.getNew_room_seat_wait_count().setOrdinary(entity.getData().getNew_wait_count().getOrdinary());
            mRoomBean.getNew_room_seat_wait_count().setBoss(entity.getData().getNew_wait_count().getBoss());
            if (getMineSeatPosition() == TtRoomConstans.HOST_SEAT_NUMBER) {

            } else if (HnUserControl.getInstance().isMe(entity.getData().getUser_id())) {
                mRoomBean.setWait_flg("N");
                mRoomBean.setNew_wait_location(null);
                setMineSeatPostion(-1);
                if (mSeatFragment != null)
                    mSeatFragment.setWaitNumState(entity.getData().getNew_wait_count().getOrdinary() + "", 1, mRoomBean.getNew_wait_location());
            }
            mRoomBean.getNew_room_seat_wait_count().setBoss(entity.getData().getNew_wait_count().getBoss());
            mRoomBean.getNew_room_seat_wait_count().setOrdinary(entity.getData().getNew_wait_count().getOrdinary());
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Leave_RoomWaitBossMicSeat_Num, entity.getData().getFuser()));
            setWaitBossMicNum();
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Leave_RoomWaitMicSeat_Num, entity.getData().getFuser()));
            setWaitMicNum();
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
            setWaitBossMicNum();
        } else if (HnConstants.RoomImMsg.Room_Seat_Voice_Flg.equals(msgType)) {
            /**
             * 麦序声音变化
             */
            int micPos = Integer.parseInt(entity.getData().getSeat_number()) - 1;
            if (HnUserControl.getInstance().isMe(getMicSeatUserData().get(micPos).getSeat().getUser_id())) {
                if ("Y".equals(entity.getData().getRoom_seat_voice_flg())) {
                    setMicMuteState(MINE_MIC_OPEN, false);
                    MINE_MIC_SERVER_OPEN = true;
                } else {
                    setMicMuteState(false, false);
                    MINE_MIC_SERVER_OPEN = false;
                }
            }
            if ((TtRoomConstans.BOSS_SEAT_NUMBER + "").equals(entity.getData().getSeat_number())) {
                if ("Y".equals(entity.getData().getRoom_seat_voice_flg())) {
                    mIvBossCloseMic.setVisibility(View.GONE);
                } else {
                    mIvBossCloseMic.setVisibility(View.VISIBLE);
                }
            } else {
                if (mSeatFragment != null)
                    mSeatFragment.roomMicSeatVoiceChange(micPos, entity.getData().getRoom_seat_voice_flg(), false);
            }
        } else if (HnConstants.RoomImMsg.Room_Seat_Open_Flg.equals(msgType)) {
            /**
             *房间麦序是否锁麦
             */
            int seatNumber = Integer.parseInt(entity.getData().getSeat_number());
            if (TtRoomConstans.BOSS_SEAT_NUMBER == seatNumber) {
                if (mBossMessage != null) {
                    mBossMessage.setRoom_seat_open_flg(entity.getData().getOpen_flg());
                    mBossMessage.setIs_last_month_super_user(entity.getData().getFuser().getIs_last_month_super_user());
                    setBossMessage(mBossMessage);
                }
            } else if ((seatNumber - 1) >= 0) {
                if (mSeatFragment != null)
                    mSeatFragment.roomMicSeatLock(seatNumber - 1, entity.getData().getOpen_flg());
            }

        } else if (HnConstants.RoomImMsg.Room_Public_Msg.equals(msgType)) {
            /**
             * 公屏消息
             */
            notifySudPublicTextHit(entity);
            if (entity.getData().getFuser() == null || TextUtils.isEmpty(entity.getData().getFuser().getUser_agent_category())) {
                addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_NOMAL_MSG).setContent(entity.getData().getContent()).setUserId(entity.getData().getFuser().getUser_id()).setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname()).setUserAvater(entity.getData().getFuser().getUser_avatar()).setUserTitleSource(entity.getData().getFuser().getUser_title_source()).setUserSex(entity.getData().getFuser().getUser_gender()).setUserRichLv(entity.getData().getFuser().getUser_rich_level()).setUserType(entity.getData().getUser_role_flg()).setUserShowNew(entity.getData().getFuser().getUserShowNew()).setGuardType(entity.getData().getUser_radio_guard_top_flg()).setUserNumber(entity.getData().getFuser().getUser_number()).setUserCharmLv(entity.getData().getFuser().getUser_charm_level()).setUserNobilitySource(entity.getData().getFuser().getUser_nobility_source()).setColor_word(entity.getData().getColor_word()).setWord_color(entity.getData().getWord_color()).setUser_agent_category(entity.getData().getUser_agent_category()).setIs_last_month_super_user(entity.getData().getFuser().getIs_last_month_super_user()).setUser_bubble_source(entity.getData().getFuser().getUser_bubble_source()).build(), null);
            } else {
                addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_NOMAL_MSG).setContent(entity.getData().getContent()).setUserId(entity.getData().getFuser().getUser_id()).setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname()).setUserAvater(entity.getData().getFuser().getUser_avatar()).setUserTitleSource(entity.getData().getFuser().getUser_title_source()).setUserSex(entity.getData().getFuser().getUser_gender()).setUserRichLv(entity.getData().getFuser().getUser_rich_level()).setUserType(entity.getData().getUser_role_flg()).setUserShowNew(entity.getData().getFuser().getUserShowNew()).setGuardType(entity.getData().getUser_radio_guard_top_flg()).setUserNumber(entity.getData().getFuser().getUser_number()).setUserCharmLv(entity.getData().getFuser().getUser_charm_level()).setUserNobilitySource(entity.getData().getFuser().getUser_nobility_source()).setColor_word(entity.getData().getColor_word()).setWord_color(entity.getData().getWord_color()).setUser_agent_category(entity.getData().getFuser().getUser_agent_category()).setIs_last_month_super_user(entity.getData().getFuser().getIs_last_month_super_user()).setUser_bubble_source(entity.getData().getFuser().getUser_bubble_source()).build(), null);
            }
            changeHomeHotValue(entity.getData().getChange_room_host_value_flg(), entity.getData().getRoom_hot_value());
        } else if (HnConstants.RoomImMsg.Send_Room_Chat_Expression.equals(msgType)) {
            /**
             * 公屏消息
             */
            if (entity.getData().getFuser() == null || TextUtils.isEmpty(entity.getData().getFuser().getUser_agent_category())) {
                addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_NOMAL_EMOTION_MSG).setContent(entity.getData().getContent()).setUserId(entity.getData().getFuser().getUser_id()).setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname()).setUserAvater(entity.getData().getFuser().getUser_avatar()).setUserTitleSource(entity.getData().getFuser().getUser_title_source()).setUserSex(entity.getData().getFuser().getUser_gender()).setUserRichLv(entity.getData().getFuser().getUser_rich_level()).setUserType(entity.getData().getUser_role_flg()).setUserShowNew(entity.getData().getFuser().getUserShowNew()).setGuardType(entity.getData().getUser_radio_guard_top_flg()).setUserNumber(entity.getData().getFuser().getUser_number()).setUserCharmLv(entity.getData().getFuser().getUser_charm_level()).setUserNobilitySource(entity.getData().getFuser().getUser_nobility_source()).setUser_agent_category(entity.getData().getUser_agent_category()).setIs_last_month_super_user(entity.getData().getFuser().getIs_last_month_super_user()).setUser_bubble_source(entity.getData().getFuser().getUser_bubble_source()).build(), null);
            } else {
                addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_NOMAL_EMOTION_MSG).setContent(entity.getData().getContent()).setUserId(entity.getData().getFuser().getUser_id()).setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname()).setUserAvater(entity.getData().getFuser().getUser_avatar()).setUserTitleSource(entity.getData().getFuser().getUser_title_source()).setUserSex(entity.getData().getFuser().getUser_gender()).setUserRichLv(entity.getData().getFuser().getUser_rich_level()).setUserType(entity.getData().getUser_role_flg()).setUserShowNew(entity.getData().getFuser().getUserShowNew()).setGuardType(entity.getData().getUser_radio_guard_top_flg()).setUserNumber(entity.getData().getFuser().getUser_number()).setUserCharmLv(entity.getData().getFuser().getUser_charm_level()).setUserNobilitySource(entity.getData().getFuser().getUser_nobility_source()).setUser_agent_category(entity.getData().getFuser().getUser_agent_category()).setIs_last_month_super_user(entity.getData().getFuser().getIs_last_month_super_user()).setUser_bubble_source(entity.getData().getFuser().getUser_bubble_source()).build(), null);
            }

            changeHomeHotValue(entity.getData().getChange_room_host_value_flg(), entity.getData().getRoom_hot_value());

        } else if (HnConstants.RoomImMsg.Cancel_Admin.equals(msgType)) {
            /**
             * 取消管理员
             */
            if (HnUserControl.getInstance().isMe(entity.getData().getUser_id())) {
                mRoomBean.setUser_role_flg(TtRoomConstans.ROOM_ROLE_NORMAL);
                if (getActivity() != null && getActivity() instanceof HnRoomActivity) {
                    ((HnRoomActivity) getActivity()).setIdAdmin(false);
                }
            }
            addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_SYSTEM).setContent(entity.getData().getUser_nickname() + HnUiUtils.getString(R.string.cancel_username_admin)).setContentNickname(entity.getData().getUser_nickname()).setContentColorfulNickname(entity.getData().getUser_colorful_nickname()).build(), null);
        } else if (HnConstants.RoomImMsg.Add_Admin.equals(msgType)) {
            /**
             * 添加管理员
             */
            if (HnUserControl.getInstance().isMe(entity.getData().getUser_id())) {
                mRoomBean.setUser_role_flg(TtRoomConstans.ROOM_ROLE_ADMIN);
                if (getActivity() != null && getActivity() instanceof HnRoomActivity) {
                    ((HnRoomActivity) getActivity()).setIdAdmin(true);
                }
            }
            addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_SYSTEM).setContent(entity.getData().getUser_nickname() + HnUiUtils.getString(R.string.set_username_admin)).setContentNickname(entity.getData().getUser_nickname()).setContentColorfulNickname(entity.getData().getUser_colorful_nickname()).build(), null);
        } else if (HnConstants.RoomImMsg.Add_Collect_Room.equals(msgType)) {
            /**
             * 收藏房间
             */
            addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_COLLECT_ROOM).setContent(entity.getData().getFuser().getUser_nickname()).setContentNickname(entity.getData().getFuser().getUser_nickname()).setContentColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname()).setUserSex(entity.getData().getFuser().getUser_gender()).setUserId(entity.getData().getFuser().getUser_id()).setUserShowNew(false).build(), null);
        } else if (HnConstants.RoomImMsg.Invite_Room_Seat.equals(msgType)) {
            if (HnUserControl.getInstance().isMe(entity.getData().getUser_id()) && getMineSeatPosition() < 0) {
                if (mInviteSeatDialog == null)
                    mInviteSeatDialog = HnRoomInviteSeatDialog.newInstance(mActivity, entity.getData().getSeat_number()).setClickListen(new HnRoomInviteSeatDialog.TwoSelDialog() {
                        @Override
                        public void leftClick() {

                        }

                        @Override
                        public void rightClick(String seatNumber) {
                            if (!showCanClickTouch()) return;
                            if (getMineSeatPosition() >= 0) return;
                            HnUserControl.getInstance().setInvited(true);
                            mRoomBiz.setGoToSeat(mRoomId, seatNumber);
                            HnUserControl.getInstance().setInvited(false);
                        }
                    }).setContent("您被主持邀请上麦，是否接受").setRightText("接受");
                if (mInviteSeatDialog.isShowing()) mInviteSeatDialog.dismiss();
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
                        mHostMessage.setUser_colorful_nickname(entity.getData().getFuser().getUser_colorful_nickname());
                        mHostMessage.setUser_avatar(entity.getData().getFuser().getUser_avatar());
                        mHostMessage.setUser_avatar_frame(entity.getData().getFuser().getUser_avatar_frame());
                        mHostMessage.setUser_frame_source(entity.getData().getFuser().getUser_frame_source());
                        mHostMessage.setUser_sound_wave_source(entity.getData().getFuser().getUser_sound_wave_source());
                        mHostMessage.setIs_last_month_super_user(entity.getData().getFuser().getIs_last_month_super_user());
                        setHostMessage(mHostMessage);
                    }
                } else if (TtRoomConstans.BOSS_SEAT_NUMBER == seat) {
                    if (mBossMessage != null && mBossMessage.getUser_id().equals(entity.getData().getFuser().getUser_id())) {
                        mBossMessage.setUser_nickname(entity.getData().getFuser().getUser_nickname());
                        mBossMessage.setUser_avatar(entity.getData().getFuser().getUser_avatar());
                        mBossMessage.setUser_avatar_frame(entity.getData().getFuser().getUser_avatar_frame());
                        mBossMessage.setUser_frame_source(entity.getData().getFuser().getUser_frame_source());
                        mBossMessage.setUser_sound_wave_source(entity.getData().getFuser().getUser_sound_wave_source());
                        mBossMessage.setIs_last_month_super_user(entity.getData().getFuser().getIs_last_month_super_user());
                        setBossMessage(mBossMessage);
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

            if (!HnEmojiDownManager.getInstance().isNeedDownloadEmoji(new HnEmojiEvent(entity.getData().getEmoticon_id(), entity.getData().getSeat_emoticon_gif()))) {

                int seat = Integer.parseInt(entity.getData().getSeat_number());
                if (seat == TtRoomConstans.HOST_SEAT_NUMBER) {
                    if (mHostMessage != null) {
                        mHostMessage.getEmojiEmojiIds().add(entity.getData().getEmoticon_id());
                        if (mHostMessage.getEmojiEmojiIds() != null && mHostMessage.getEmojiEmojiIds().size() > 0 && mIvMicHostEmoji.getVisibility() != View.VISIBLE) {
                            loadHostEmoji();
                        }
                    }
                } else if (TtRoomConstans.BOSS_SEAT_NUMBER == seat) {
                    if (mBossMessage != null) {
                        mBossMessage.getEmojiEmojiIds().add(entity.getData().getEmoticon_id());
                        if (mBossMessage.getEmojiEmojiIds() != null && mBossMessage.getEmojiEmojiIds().size() > 0 && mIvBossMicEmoji.getVisibility() != View.VISIBLE) {
                            loadBossEmoji();
                        }
                    }
                } else if (seat > 0 && seat < 9) {
                    if (mSeatFragment != null) mSeatFragment.roomMicSeatEmoticon(entity, seat - 1);

                }
            }

            if (entity.getData().getFuser() == null || TextUtils.isEmpty(entity.getData().getFuser().getUser_agent_category())) {
                addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_NOMAL_EMOTION_MSG).setContent(entity.getData().getSeat_emoticon_gif()).setUserId(entity.getData().getUser_id()).setUserName(entity.getData().getUser_nickname()).setUserColorfulNickname(entity.getData().getUser_colorful_nickname()).setUserAvater(entity.getData().getUser_avatar()).setUserTitleSource(entity.getData().getUser_title_source()).setUserSex(entity.getData().getUser_gender()).setUserRichLv(entity.getData().getUser_rich_level()).setUserType(entity.getData().getUser_role_flg()).setUserShowNew(entity.getData().getUserShowNew()).setGuardType(entity.getData().getUser_radio_guard_top_flg()).setUserNumber(entity.getData().getUser_number()).setUserCharmLv(entity.getData().getUser_charm_level()).setUserNobilitySource(entity.getData().getUser_nobility_source()).setFans_group_user_level(entity.getData().getFans_group_user_level()).setFans_group_name(entity.getData().getFans_group_name()).setUser_agent_category(entity.getData().getUser_agent_category()).setIs_last_month_super_user(entity.getData().getIs_last_month_super_user()).setUser_bubble_source(entity.getData().getUser_bubble_source()).build(), null);
            } else {
                addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_NOMAL_EMOTION_MSG).setContent(entity.getData().getSeat_emoticon_gif()).setUserId(entity.getData().getUser_id()).setUserName(entity.getData().getUser_nickname()).setUserColorfulNickname(entity.getData().getUser_colorful_nickname()).setUserAvater(entity.getData().getUser_avatar()).setUserTitleSource(entity.getData().getUser_title_source()).setUserSex(entity.getData().getUser_gender()).setUserRichLv(entity.getData().getUser_rich_level()).setUserType(entity.getData().getUser_role_flg()).setUserShowNew(entity.getData().getUserShowNew()).setGuardType(entity.getData().getUser_radio_guard_top_flg()).setUserNumber(entity.getData().getUser_number()).setUserCharmLv(entity.getData().getUser_charm_level()).setUserNobilitySource(entity.getData().getUser_nobility_source()).setFans_group_user_level(entity.getData().getFans_group_user_level()).setFans_group_name(entity.getData().getFans_group_name()).setUser_agent_category(entity.getData().getFuser().getUser_agent_category()).setIs_last_month_super_user(entity.getData().getIs_last_month_super_user()).setUser_bubble_source(entity.getData().getUser_bubble_source()).build(), null);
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

            } else if (-1 == seat) {
                //清空全部
                //主持位
                if (mHostMessage == null) {
                    mHostMessage = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
                }
                mHostMessage.setRoom_seat_heart_value("0");
                setHostHeart();
                //麦位
                if (mSeatFragment != null && mSeatFragment.getMicSeatUserData() != null && !mSeatFragment.getMicSeatUserData().isEmpty()) {
                    for (int i = 0; i < mSeatFragment.getMicSeatUserData().size(); i++) {
                        mSeatFragment.roomMicSeatHeartCoin(entity, i, "0");
                    }
                }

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
                } else if (seat == TtRoomConstans.BOSS_SEAT_NUMBER) {
                    if (mBossMessage == null)
                        mBossMessage = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
                    mBossMessage.setRoom_seat_count_down_duration(entity.getData().getCount_down_second());
                    startBossTimer();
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
                } else if (seat == TtRoomConstans.BOSS_SEAT_NUMBER) {
                    if (mBossMessage == null)
                        mBossMessage = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
                    mBossMessage.setRoom_seat_count_down_duration(0);
                    startBossTimer();
                } else if (seat > 0 && (seat - 1) < getMicSeatUserData().size()) {
                    if (mSeatFragment != null) mSeatFragment.roomMicSearCountDown(0, seat - 1);
                }
            }

        } else if (HnConstants.RoomImMsg.Patted_Binding_Info.equals(msgType)) {
            mRoomBean.setRoom_step(entity.getData().getRoom_step());
            HnUserControl.getInstance().setCanChangeSeatMic(mRoomBean.getRoom_category(), mMineSeatPosition, mRoomBean.getRoom_step());
            changePattedStepState(Integer.parseInt(mRoomBean.getRoom_step()));
            if (mSeatFragment != null) {
                mSeatFragment.setBlindStep(Integer.parseInt(mRoomBean.getRoom_step()));
            }
            if (TtRoomConstans.HOST_SEAT_NUMBER == getMineMicSeatPosition()) {
                if (mRoomBiz != null) {
                    mRoomBiz.resetMicHeartCoin(mRoomId, "-1");
                }
                return;
            }
//            if (getMineMicSeatPosition() > TtRoomConstans.HOST_SEAT_NUMBER && getMineMicSeatPosition() < TtRoomConstans.BOSS_SEAT_NUMBER) {
//                mRoomBiz.setLeaveMicSeat(mRoomId, getMineMicSeatPosition());
//            }

            HnRoomPattedGXResultDialog.newInstance(entity.getData().getBind_info()).show(getChildFragmentManager());
            if (mRoomPattedGXShowDialog != null) {
                mRoomPattedGXShowDialog.dismissDialog();
                mRoomPattedGXShowDialog = null;
            }
        } else if (HnConstants.RoomImMsg.Batch_Change_Room_Seat.equals(msgType)) {
            if (entity.getData().getRoom_seat() == null || entity.getData().getRoom_seat().isEmpty()) {
                return;
            }

            if (mSeatFragment != null) {
                mSeatFragment.pattedChangeMicSeat(entity.getData().getRoom_seat(), entity.getData().getRoom_patted_info());
                for (TtEnterRoomMessageModel.DBean.RoomSeatBean bean : entity.getData().getRoom_seat()) {
                    if (HnUserControl.getInstance().isMe(bean.getUser_id())) {
                        setMineSeatPostion(Integer.parseInt(bean.getRoom_seat_number()));
                    }
                }
            }
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Room_Seat_SendALL_Update, getMicSeatUser()));
        } else if (HnConstants.RoomImMsg.Host_Selection_Relationship.equals(msgType)) {
            if (entity.getData().getWin_user() == null || entity.getData().getWin_user().size() < 2) {
                return;
            }


            if (HnUserControl.getInstance().isMe(entity.getData().getWin_user().get(0).getUser_id()) || HnUserControl.getInstance().isMe(entity.getData().getWin_user().get(1).getUser_id())) {
                if (mRoomPattedGXShowDialog == null) {
                    mRoomPattedGXShowDialog = HnRoomPattedGXShowDialog.newInstance(entity.getData().getWin_user().get(0).getAvatar(), entity.getData().getWin_user().get(1).getAvatar(), entity.getData().getWin_user().get(0).getNickname(), entity.getData().getWin_user().get(1).getNickname());
                }
                if (!mRoomPattedGXShowDialog.isShowing()) {
                    mRoomPattedGXShowDialog.show(getChildFragmentManager());
                }
            }
        } else if (HnConstants.RoomImMsg.Patted_Express_Finish.equals(msgType)) {
            mRoomBean.setRoom_step(entity.getData().getRoom_step());
            HnUserControl.getInstance().setCanChangeSeatMic(mRoomBean.getRoom_category(), mMineSeatPosition, mRoomBean.getRoom_step());
            if (mSeatFragment != null)
                mSeatFragment.setBlindStep(Integer.parseInt(entity.getData().getRoom_step()));
            if (isPattedRoom()) {
                changePattedStepState(Integer.parseInt(entity.getData().getRoom_step()));
            }


        } else if (HnConstants.RoomImMsg.Add_Patted_Express_Count_Down.equals(msgType)) {
            mRoomBean.setRoom_step(entity.getData().getRoom_step());
            HnUserControl.getInstance().setCanChangeSeatMic(mRoomBean.getRoom_category(), mMineSeatPosition, mRoomBean.getRoom_step());
            mRoomBean.setPatted_count_down_duration(entity.getData().getDuration());
            if (mSeatFragment != null)
                mSeatFragment.setBlindStep(Integer.parseInt(entity.getData().getRoom_step()));
            if (isPattedRoom()) {
                changePattedStepState(Integer.parseInt(entity.getData().getRoom_step()));
            }
        } else if (HnConstants.RoomImMsg.Blind_Next_Room_Step.equals(msgType)) {
            /**
             * 房间下一步
             */
            mRoomBean.setRoom_step(entity.getData().getRoom_step());
            HnUserControl.getInstance().setCanChangeSeatMic(mRoomBean.getRoom_category(), mMineSeatPosition, mRoomBean.getRoom_step());
            mRoomBean.setRoom_step_duration(entity.getData().getDuration());
            mRoomBean.setPatted_count_down_duration(entity.getData().getDuration());
            if (mSeatFragment != null)
                mSeatFragment.setBlindStep(Integer.parseInt(entity.getData().getRoom_step()));
            if (isPattedRoom()) {
                changePattedStepState(Integer.parseInt(entity.getData().getRoom_step()));
            }
            if ("0".equals(entity.getData().getRoom_step())) {
                if (mHostMessage == null)
                    mHostMessage = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
                mHostMessage.setRoom_seat_heart_value("0");
                setHostHeart();
            }
        } else if (HnConstants.RoomImMsg.Blind_Select_Like_User.equals(msgType)) {
            /**
             * 相亲选择心动用户
             */
            if (mSeatFragment != null)
                mSeatFragment.setSelectLoveUser(entity.getData().getSeat_number(), entity.getData().getLike_seat_number());


        } else if (HnConstants.RoomImMsg.Blind_Friend_Finish.equals(msgType)) {
            /**
             * 心动公布
             */
            if (mSeatFragment != null) mSeatFragment.setSelectLoveUserFinish(entity);
            if (getMicSeatUserLocationData() == null || getMicSeatUserLocationData().size() < 4)
                return;
            if (entity.getData().getSuccess_list() == null || entity.getData().getSuccess_list().size() < 1) {
                HnRoomBlindFailDialog.newInstance().show(mActivity.getSupportFragmentManager(), "blindFail");
            } else {
                for (HnRoomImMsgEntity.DataBean.SuccessListBean bean : entity.getData().getSuccess_list()) {
                    if (getActivity() != null) {
                        ((HnRoomActivity) getActivity()).addRoomBlindSuccessAnim(new HnBlindAnimBean(bean, getMicSeatUserLocationData().get(Integer.parseInt(bean.getFirst_room_seat_number()) - 1), getMicSeatUserLocationData().get(Integer.parseInt(bean.getSecond_room_seat_number()) - 1)));
                    }
                }
            }
        } else if (HnConstants.RoomImMsg.Team_Battles_Finish.equals(msgType)) {
            /**
             * 团战结束
             */
            if (mSeatFragment != null) mSeatFragment.teamBattlesFinish(entity);

            if ("draw".equals(entity.getData().getResult_flg())) {
                HnRoomTeamDogfallDialog.newInstance().showDialog(mActivity.getSupportFragmentManager(), "teamDogfall");
            } else {
                HnRoomTeamWinDialog.newInstance(entity.getData().getSuccess_team(), entity.getData().getResult_flg()).showDialog(mActivity.getSupportFragmentManager(), "teamWin");
            }
        } else if (HnConstants.RoomImMsg.Batch_Leave_Room_Seat.equals(msgType)) {
            /**
             * 批量下麦
             */
            if (entity.getData().getLeave_seat_number_list() != null) {
                for (HnRoomImMsgEntity.DataBean.LeaveSeatNumberListBean downBean : entity.getData().getLeave_seat_number_list()) {
                    if ((TtRoomConstans.HOST_SEAT_NUMBER + "").equals(downBean.getRoom_seat_number())) {
                        /**
                         * 下主持位
                         */
                        if (mHostMessage == null) {
                            mHostMessage = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
                        }
                        mHostMessage.setRoom_seat_number(TtRoomConstans.HOST_SEAT_NUMBER + "");
                        mHostMessage.setUser_id("0");
                        mHostMessage.setUser_avatar("");
                        mHostMessage.setUser_nickname("");
                        mHostMessage.setUser_avatar_frame("0");
                        mHostMessage.setUser_frame_source(null);
                        if (mPortraitAnimator != null) mPortraitAnimator.forceStop();
                        mHostMessage.setIs_last_month_super_user("");
                        setHostMessage(mHostMessage);


                    } else if ((TtRoomConstans.BOSS_SEAT_NUMBER + "").equals(downBean.getRoom_seat_number())) {
                        if (mBossMessage == null) {
                            mBossMessage = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
                        }
                        mBossMessage.setRoom_seat_number(TtRoomConstans.BOSS_SEAT_NUMBER + "");
                        mBossMessage.setUser_id("0");
                        mBossMessage.setUser_avatar("");
                        mBossMessage.setUser_nickname("");
                        mBossMessage.setUser_avatar_frame("0");
                        mBossMessage.setUser_frame_source(null);
                        if (mPortraitBossAnimator != null) mPortraitBossAnimator.forceStop();
                        mBossMessage.setIs_last_month_super_user("");
                        setBossMessage(mBossMessage);
                    } else {
                        if (mSeatFragment != null)
                            mSeatFragment.roomMicSeatUpOrDown(null, Integer.parseInt(downBean.getRoom_seat_number()) - 1, false);
                    }
                    if (HnUserControl.getInstance().isMe(downBean.getRoom_seat_user_id()) || String.valueOf(getMineMicSeatPosition()).equals(downBean.getRoom_seat_number())) {
                        setDownMicSeat(true);
                        isMeOnSeat = false;
                        if (mTvGoMic != null) mTvGoMic.setText("上麦");
                    }
                }
            }
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Room_Seat_SendALL_Update, getMicSeatUser()));

        } else if (HnConstants.RoomImMsg.Buy_Radio_Guard.equals(msgType)) {
            /**
             * 守护
             */
            mRoomBean.setRoom_total_radio_guard(entity.getData().getRoom_total_radio_guard());
            updataMarqueeData();
            if (entity.getData().getFuser() != null) {
                addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_RADIO_GUARD).setUserId(entity.getData().getFuser().getUser_id()).setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname()).setUserMicId(entity.getData().getGuard_user_id()).setUserMicName(entity.getData().getGuard_user_nickname()).setGuardType(entity.getData().getGuard_category()).build(), null);
            }
        } else if (HnConstants.RoomImMsg.Room_Order_Demand.equals(msgType)) {
            /**
             * 派单消息
             */
            if (mOrderBean == null) {
                mOrderBean = new TtEnterRoomMessageModel.DBean.OrderDemandBean();
            }
            if (TtRoomConstans.ORDER_STATE_CANCEL.equals(entity.getData().getState()) || TtRoomConstans.ORDER_STATE_OVER.equals(entity.getData().getState())) {
                mOrderBean.setId("0");

                setBossOrderShow();
            } else {
                mOrderBean.setId(entity.getData().getId());
                mOrderBean.setSkill_id(entity.getData().getSkill_id());
                mOrderBean.setSkill_name(entity.getData().getSkill_name());
                mOrderBean.setState(entity.getData().getState());
                mOrderBean.setGender(entity.getData().getGender());
                mOrderBean.setMax_price(entity.getData().getMax_price());
                mOrderBean.setMin_price(entity.getData().getMin_price());
                mOrderBean.setRemark(entity.getData().getRemark());
                mOrderBean.setAccompany_type(entity.getData().getAccompany_type());
                mOrderBean.setSkill_unit(entity.getData().getSkill_unit());
                setBossOrderShow();
                showBossOrderMessage();

            }
        } else if (HnConstants.RoomImMsg.Red_Envelope_Change.equals(msgType)) {
            /**
             * 红包状态改变
             */
            addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_REDPACKET_GET).setUserId(entity.getData().getGet_user_id()).setUserName(entity.getData().getGet_user_nickname()).setUserMicId(entity.getData().getTo_user_id()).setUserMicName(entity.getData().getTo_user_nickname()).setUserMicAvatar(entity.getData().getTo_user_avatar()).setRepacketId(entity.getData().getT_id()).setRepacketType(entity.getData().getState()).setContent(entity.getData().getContent()).build());
        } else if (HnConstants.RoomImMsg.Room_Hot_Change.equals(msgType) || HnConstants.RoomImMsg.Room_Hot_Result.equals(msgType)) {
            /**
             * 房间热度变化
             */
            if (mRoomBean != null) {
                if (mRoomBean.getRoom_hot_info() == null) {
                    mRoomBean.setRoom_hot_info(new TtEnterRoomMessageModel.DBean.RoomHotInfoBean(entity.getData().getRank_index(), entity.getData().getHot_value()));
                } else {
                    mRoomBean.getRoom_hot_info().setHot_value(entity.getData().getHot_value());
                    mRoomBean.getRoom_hot_info().setRank_index(entity.getData().getRank_index());
                }
                if (tvRoomHotValue != null) {
                    tvRoomHotValue.setText(mRoomBean.getRoomHotInfoValue());
                }
            }

            if (HnConstants.RoomImMsg.Room_Hot_Result.equals(msgType)) {
                showFreeGiftHotPop(entity.getData());
            }
        } else if (HnConstants.RoomImMsg.Room_PK_Invite.equals(msgType)) {
            /**
             * PK邀请
             */
            showPkInviteNum(true);
            addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_ROOM_PK_INVITE).setContent(entity.getData().getPk_room_name()).build(), null);
        } else if (HnConstants.RoomImMsg.Room_PK_Step.equals(msgType)) {
            /**
             * PK步骤变化
             */

            HnRoomImPkEntity roomImPkEntity = mGson.fromJson(obj.toString(), HnRoomImPkEntity.class);
            if (roomImPkEntity == null) return;
//            if (HnPkNowFragment.PK_STEP_Ready == roomImPkEntity.getData().getRoom_pk_step()) {
//                showPkInviteNum(false);
//            }
            if (TextUtils.isEmpty(mRoomPkId) || mRoomPkId.equals(roomImPkEntity.getData().getRoom_pk_id())) {
                mRoomPkId = roomImPkEntity.getData().getRoom_pk_id();

                if (HnPkNowFragment.PK_STEP_Finish == roomImPkEntity.getData().getRoom_pk_step()) {
                    mRoomPkId = null;
                    TtZegoInit.getInstance().setLogoutMultiRoom(roomImPkEntity.getData().getPk_room_id());
                    HnRoomImPkEntity.DataBean message = mPkFragment.getMessage();
                    message.setSuccess_room_id(roomImPkEntity.getData().getSuccess_room_id());
                    message.setPk_room_follow_flg(roomImPkEntity.getData().getPk_room_follow_flg());

                    try {
                        if (mPkFragment != null && getChildFragmentManager().findFragmentByTag("mPkFrameLayout") != null) {
                            getChildFragmentManager().beginTransaction().remove(mPkFragment);
                        }
                        mPkFragment = null;
                    } catch (Exception e) {

                    }
                    removePkView();
                    resetViewParams();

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

                    HnLiveRoomPkResultDialog.newInstance(message.getSuccess_room_id(), mRoomId, message.getPk_room_id(), mRoomBean.getRoom_cover()).setOnPkResultDismiss(new HnLiveRoomPkResultDialog.OnPkResultDismiss() {
                        @Override
                        public void dismiss() {
                            if (mPkRewardList != null && !mPkRewardList.isEmpty()) {
                                HnRoomPkRewardDialog.newInstance(mPkRewardList).show(getChildFragmentManager(), "pkRewardDialog");
                                mPkRewardList.clear();
                            }
                        }
                    }).show(getChildFragmentManager(), "");
//                    HnRoomPkResultDialog
//                            .newInstance(message, mRoomBean.getCollect_flg(), mHostMessage, mRoomId, mRoomBean.getRoom_name(), mRoomBean.getRoom_cover())
//                            .setOnPkResultDismiss(new HnRoomPkResultDialog.OnPkResultDismiss() {
//                                @Override
//                                public void dismiss() {
//                                    if (giftListBeans != null && !giftListBeans.isEmpty()) {
//                                        HnRoomPkRewardDialog.newInstance(giftListBeans).show(getChildFragmentManager(), "pkRewardDialog");
//                                    }
//                                }
//                            })
//                            .show(getChildFragmentManager(), "");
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
                if (entity.getData().getMyRoomPKValueChange()) {
                    mPkFragment.updateConsumeAvatar(entity.getData().getSend_gift_avatar(), null);
                } else {
                    mPkFragment.updateConsumeAvatar(null, entity.getData().getSend_gift_avatar());
                }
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
        } else if ("biding_batch_change_room_seat".equals(msgType)) {
            //批量更新麦位,可能会有上下麦的情况
            BidingSet bidingSet = entity.getData().getBiding_set();
            if (bidingSet != null) {
                mRoomBean.setBiding_set(bidingSet);
            }
            HnRoomPattedValueBean roomIntimacys = entity.getData().getRoom_intimacys();
            if (roomIntimacys != null) {
                mRoomBean.setRoom_intimacys(roomIntimacys);
            }
            List<TtEnterRoomMessageModel.DBean.RoomSeatBean> roomSeat = entity.getData().getRoom_seat();
            if (roomSeat == null || roomSeat.isEmpty()) return;
            mRoomBean.getRoom_seat().clear();
            mRoomBean.getRoom_seat().addAll(roomSeat);
            setSeatData();
            if (getMineMicSeatPosition() >= 0) {
                isMeOnSeat = true;
                if (mTvGoMic != null) mTvGoMic.setText("下麦");
            } else {
                isMeOnSeat = false;
                if (mTvGoMic != null) mTvGoMic.setText("上麦");
            }
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Room_Seat_SendALL_Update, getMicSeatUser()));
        }
    }

    public void changeRoomHotValue(String value) {
        if (tvRoomHotValue != null && !TextUtils.isEmpty(value)) {
            tvRoomHotValue.setText(value + "");
        }
    }

    /**
     * 房间热度改变
     *
     * @param changeFlg
     * @param room_hot_value
     */
    private void changeHomeHotValue(String changeFlg, TtEnterRoomMessageModel.DBean.RoomHotInfoBean room_hot_value) {
        if (!"Y".equals(changeFlg) || room_hot_value == null) return;
        if (mRoomBean != null) {
            if (mRoomBean.getRoom_hot_info() == null) {
                mRoomBean.setRoom_hot_info(new TtEnterRoomMessageModel.DBean.RoomHotInfoBean(room_hot_value.getRank_index(), room_hot_value.getHot_value()));
            } else {
                mRoomBean.getRoom_hot_info().setHot_value(room_hot_value.getHot_value());
                mRoomBean.getRoom_hot_info().setRank_index(room_hot_value.getRank_index());
            }
            if (tvRoomHotValue != null) {
                tvRoomHotValue.setText(mRoomBean.getRoomHotInfoValue());
            }
        }
    }

    /**
     * 同意PK
     *
     * @param model
     */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void agreePkInvite(HnAcceptPkInviteModel model) {
        startPkMessage(model.getD());
        showPkInviteNum(false);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void openSudGame(HnRoomSudGameEvent event) {
        if (event == null || TextUtils.isEmpty(event.getRoomId()) || !event.getRoomId().equals(mRoomId)) {
            return;
        }
        openQuickStartGame(event.getGameId(), event.getGameCode(), event.getUid(), event.getCode(),event.getMgId());
    }

    /**
     * 开始PK
     *
     * @param benn
     */
    private void startPkMessage(HnRoomImPkEntity.DataBean benn) {
        mRoomPkId = benn.getRoom_pk_id();
        if (mPkFragment == null) {
            mPkFragment = HnPkNowFragment.newInstence(benn, mHostMessage, mRoomId, mRoomBean.getRoom_name(), mRoomBean.getRoom_cover());
            getChildFragmentManager().beginTransaction().replace(R.id.flPk, mPkFragment, "mPkFrameLayout").commitAllowingStateLoss();
        } else {
            mPkFragment.setMessage(benn);
        }
        if (mFramePk.getVisibility() != View.VISIBLE) {
            mFramePk.setVisibility(View.VISIBLE);
            resetViewParams();
            if (!"N".equals(benn.getPk_voice_flg())) {
                TtZegoInit.getInstance().setLoginMultiRoom(benn.getPk_room_id());
            }
//            mFramePk.setInitPosition();
        }
    }

    private void removePkView() {
        if (mFramePk.getVisibility() == View.VISIBLE) {
            mFramePk.setVisibility(View.GONE);
        }
    }

    /**
     * 心跳PK步骤变化
     *
     * @param step
     */
    public void setPKStepChange(int step) {
        if (mPkFragment == null || mFramePk == null || mFramePk.getVisibility() != View.VISIBLE) {
            return;
        } else {
            mPkFragment.setHeartStep(step);
        }

    }

    /**
     * 显示PK邀请数量
     *
     * @param add
     */
    private void showPkInviteNum(boolean add) {

        if (add) {
            if (mIvPkInvite != null) {
                mIvPkInvite.setVisibility(View.VISIBLE);
            }
            if (mRoomPkInviteNum < 0) {
                mRoomPkInviteNum = 0;
            }
            if (mTvPkInviteNum != null) {
                mTvPkInviteNum.setVisibility(View.VISIBLE);
                mTvPkInviteNum.setText(mRoomPkInviteNum + 1 + "");
            }
            return;
        }
        if (mTvPkInviteNum != null) {
            mRoomPkInviteNum = mRoomPkInviteNum - 1;
            if (mRoomPkInviteNum < 0) {
                mRoomPkInviteNum = 0;
                mTvPkInviteNum.setVisibility(View.GONE);
                mIvPkInvite.setVisibility(View.GONE);
            } else {
                mIvPkInvite.setVisibility(View.VISIBLE);
                mTvPkInviteNum.setVisibility(View.VISIBLE);
                mTvPkInviteNum.setText(mRoomPkInviteNum + "");
            }
        }
    }

//    private void onCapsuleToysReward(HnRoomTurntableRewardBean.DataBean bean) {
//        if (bean != null ) {
//
//            addNotifyAnim(new HnRoomNotifyBean(HnRoomNotifyBean.Notify_Capsule, bean.getUser_nickname(), bean.getGift_name(), bean.getGift_logo(), bean.getGift_number() + ""));
//
//            if(HnAppConfigUtil.isCanChowPublicSuper()){
//                HnRoomPublicChatBean newMsg = new HnRoomPublicChatBean.Builder()
//                        .setItemType(HnRoomPublicChatBean.MSG_ROOM_CAPSULE)
//                        .setUserName(bean.getUser_nickname())
//                        .setGiftName(bean.getGift_name())
//                        .setGiftLogo(bean.getGift_logo())
//                        .setGiftNumber(bean.getGift_number()+"")
//                        .build();
//                addPublicChatData(newMsg);
//
//            }
//        }
//    }


    /**
     * 游戏统一的大礼物消息
     *
     * @param entity
     */
    private synchronized void gameRewardNotify(HnRoomGameRewardBean.DataBean entity) {
        if (entity != null) {
            addNotifyAnim(new HnRoomNotifyBean(HnRoomNotifyBean.Notify_GameReward, entity.getFloatUrl(), entity.getFloatText(), entity.getConversationText(),entity.getShowParam()));

            if (HnAppConfigUtil.isCanChowPublicSuper()) {
                List<HnRoomPublicChatBean> newMsg = new ArrayList<>();
                newMsg.add(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_ROOM_GAMEREWARD).setFloatUrl(entity.getFloatUrl()).setFloatText(entity.getFloatText()).setConversationText(entity.getConversationText()).build());
                addPublicChatData(null, newMsg);
                newMsg.clear();
                newMsg = null;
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
            addNotifyAnim(new HnRoomNotifyBean(HnRoomNotifyBean.SCROLL_SHOW_NOTIFY, entity.getFloatUrl(), entity.getFloatText(), entity.getConversationText(),entity.getShowParam()));

            if (HnAppConfigUtil.isCanChowPublicSuper()) {
                List<HnRoomPublicChatBean> newMsg = new ArrayList<>();
                newMsg.add(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_ROOM_GAMEREWARD).setFloatUrl(entity.getFloatUrl()).setFloatText(entity.getFloatText()).setConversationText(entity.getConversationText()).build());
                addPublicChatData(null, newMsg);
                newMsg.clear();
                newMsg = null;
            }
        }
    }

//    public void onDragonGiftNotice(DragonGiftNotice model) {
//        DragonGiftNotice.DataBean bean = model.getData();
//        if (bean == null) return;
//
//        ArrayList<HnRoomImGiftMsgEntity.DataBean.GiftBean> giftBeans = new ArrayList<>();
//        List<DragonGiftNotice.GiftBean> giftInfo = bean.getGift_info().getGifts();
//        if (giftInfo != null && !giftInfo.isEmpty()) {
//            for (DragonGiftNotice.GiftBean giftItem : giftInfo) {
//                HnRoomImGiftMsgEntity.DataBean.GiftBean gift = new HnRoomImGiftMsgEntity.DataBean.GiftBean();
//                gift.setGift_name(giftItem.getGift_name());
//                gift.setGift_number(giftItem.getGift_num());
//                gift.setGift_coin(giftItem.getGift_coin());
//                giftBeans.add(gift);
//            }
//        }
//
//        addNotifyAnim(new HnRoomNotifyBean(HnRoomNotifyBean.Notify_Dragon, bean.getUser_nickname(), bean.getGame_name(), giftBeans));
//        if (HnAppConfigUtil.isCanChowPublicSuper()) {
//            HnRoomPublicChatBean newMsg = new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_ROOM_DRAGON_GIFT).setUserName(bean.getUser_nickname()).setContent(bean.getGame_name()).setGiftList(giftBeans).build();
//            addPublicChatData(newMsg);
//
//        }
//
//        if(!bean.getGift_info().bonus.equals("0")){
//            addNotifyAnim(new HnRoomNotifyBean(HnRoomNotifyBean.Notify_DragonBouns, bean.getUser_nickname(), bean.getGame_name(), giftBeans,bean.getGift_info().getBonus()));
//            if (HnAppConfigUtil.isCanChowPublicSuper()) {
//                HnRoomPublicChatBean newMsg = new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_ROOM_DRAGONBOUNS_GIFT).setUserName(bean.getUser_nickname()).setContent(bean.getGame_name()).setGiftList(giftBeans).setBouns(bean.getGift_info().bonus).build();
//                addPublicChatData(newMsg);
//            }
//        }
//
//    }
//

//    /**
//     * 荒漠捕牛
//     *
//     * @param entity
//     */
//    private synchronized void cattleRewardNotify(HnCattlePushModel.DataBean entity) {
//        if (entity != null) {
//            addNotifyAnim(new HnRoomNotifyBean(HnRoomNotifyBean.Notify_Cattle,
//                    entity.getFuser().getUser_nickname(),
//                    entity.getGift_list().get(0).getGift_name(),
//                    entity.getGift_list().get(0).getGift_logo(),
//                    entity.getGift_list().get(0).getGift_logo(),
//                    entity.getCattle_info().getCattle_name(),
//                    entity.getCattle_info().getCattle_odds() + ""
//            ));
//
//
//            if (HnAppConfigUtil.isCanChowPublicSuper()) {
//                List<HnRoomPublicChatBean> newMsg = new ArrayList<>();
//                newMsg.add(
//                        new HnRoomPublicChatBean.Builder()
//                                .setItemType(HnRoomPublicChatBean.MSG_ROOM_LASSO_CATTLE)
//                                .setUserName(entity.getFuser().getUser_nickname())
//                                .setGiftName(entity.getGift_list().get(0).getGift_name())
//                                .setGiftNumber(entity.getGift_list().get(0).getGift_number() + "")
//                                .setCattleName(entity.getCattle_info().getCattle_name())
//                                .setCattleOdd(entity.getCattle_info().getCattle_odds())
//                                .setGameId(entity.getGame_id())
//                                .build()
//                );
//                addPublicChatData(null, newMsg);
//                newMsg.clear();
//                newMsg = null;
//            }
//        }
//    }
//

//    //挖矿
//    private synchronized void nuggetNotify(HnNuggetPushModel.DataBean data, boolean isLuck) {
//        if (data == null || data.getFuser() == null || data.getGift_list() == null || data.getGift_list().isEmpty())
//            return;
//        List<HnRoomPublicChatBean> newMsg = new ArrayList<>();
//        for (HnNuggetPushModel.DataBean.GiftListBean bean : data.getGift_list()) {
//            if (bean != null) {
//                addNotifyAnim(new HnRoomNotifyBean(HnRoomNotifyBean.Notify_Nugget, data.getFuser().getUser_nickname(), bean.getGift_name(), bean.getGift_coin(), bean.getGift_logo(), isLuck));
//
////                newMsg.add(
////                        new HnRoomPublicChatBean.Builder()
////                                .setItemType(HnRoomPublicChatBean.MSG_EGG_HAMMER)
////                                .setUserId(data.getFuser().getUser_id())
////                                .setUserName(data.getFuser().getUser_nickname())
////                                .setUserAvater(data.getFuser().getUser_avatar())
////                                .setUserSex(data.getFuser().getUser_gender())
////                                .setGiftName(bean.getGift_name())
////                                .setGiftNumber(bean.getGift_number())
////                                .setGiftLogo(bean.getGift_logo())
////                                .setGiftCoin(bean.getGift_coin())
////                                .setRoomId(data.getRoom_id())
////                                .setMsg(data.getMsg())
////                                .build()
////                );
//
//                newMsg.add(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_ROOM_NUGGET).setUserName(data.getFuser().getUser_nickname()).setGiftName(bean.getGift_name()).setGiftNumber(bean.getGift_number() + "").setGiftCoin(bean.getGift_coin()).setLuck(isLuck).build());
//            }
//        }
//        if (HnAppConfigUtil.isCanChowPublicSuper()) {
//            addPublicChatData(null, newMsg);
//        }
//        newMsg.clear();
//        newMsg = null;
//
//    }
//
//    /**
//     * 大转盘
//     *
//     * @param entity
//     */
//    private synchronized void turntableRewardNotify(HnRoomTurntableRewardBean.DataBean entity) {
//        if (entity != null) {
//            addNotifyAnim(new HnRoomNotifyBean(HnRoomNotifyBean.Notify_TurntableReward, entity.getUser_nickname(), entity.getGift_name(), entity.getGift_logo(), entity.getGift_number() + ""));
//
//
//            if (HnAppConfigUtil.isCanChowPublicSuper()) {
//                List<HnRoomPublicChatBean> newMsg = new ArrayList<>();
//                newMsg.add(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_ROOM_TURNTABLE).setUserName(entity.getUser_nickname()).setGiftName(entity.getGift_name()).setGiftNumber(entity.getGift_number() + "").build());
//                addPublicChatData(null, newMsg);
//                newMsg.clear();
//                newMsg = null;
//            }
//        }
//    }
//
//    /**
//     * 金蛋礼物
//     *
//     * @param entity
//     * @param isAllRoom 全局稀有礼物
//     */
//    private void hammerEggNotify(HnRoomImMsgEntity entity, boolean isAllRoom) {
//        if (isAllRoom && entity.getData().getFuser() != null) {
//            List<HnRoomPublicChatBean> newMsg = new ArrayList<>();
//            for (HnRoomImMsgEntity.DataBean.GiftListBean giftBean : entity.getData().getGift_list()) {
//                addNotifyAnim(new HnRoomNotifyBean(isAllRoom ? HnRoomNotifyBean.Notify_EggAllRoom : HnRoomNotifyBean.Notify_EggSingleRoom, entity.getData().getFuser().getUser_nickname(), entity.getData().getFuser().getUser_avatar(), giftBean.getGift_name(), giftBean.getGift_logo(), giftBean.getGift_number(), giftBean.getGift_coin(), true, entity.getData().getMsg()));
//
//                if (HnAppConfigUtil.isCanChowPublicSuper()) {
//                    newMsg.add(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_EGG_HAMMER).setUserId(entity.getData().getFuser().getUser_id()).setUserName(entity.getData().getFuser().getUser_nickname()).setUserAvater(entity.getData().getFuser().getUser_avatar()).setUserSex(entity.getData().getFuser().getUser_gender()).setGiftName(giftBean.getGift_name()).setGiftNumber(giftBean.getGift_number()).setGiftLogo(giftBean.getGift_logo()).setGiftCoin(giftBean.getGift_coin()).setRoomId(entity.getData().getRoom_id()).setMsg(entity.getData().getMsg()).build());
//                }
//            }
//
//            addPublicChatData(null, newMsg);
//            newMsg.clear();
//            newMsg = null;
//        }
//    }

    /**
     * 赠送全局大礼物动画
     *
     * @param entity
     */
    private void sendSuperGift(HnRoomImMsgEntity entity) {
        if (entity.getData().getUser_list() != null) {
            List<HnRoomPublicChatBean> newMsg = new ArrayList();
            if (!TextUtils.isEmpty(entity.getData().getTreasure_name())) {
                for (HnRoomImMsgEntity.DataBean.UserListBean user : entity.getData().getUser_list()) {
                    HnRoomNotifyBean boxNotify = new HnRoomNotifyBean(HnRoomNotifyBean.Notify_BoxGiftRoom, entity.getData().getFuser().getUser_nickname(), entity.getData().getFuser().getUser_avatar(), user.getUser_nickname(), entity.getData().getGift_name(), entity.getData().getGift_logo(), entity.getData().getGift_number(), entity.getData().getGift_coin(), entity.getData().getTreasure_icon(), entity.getData().getTreasure_number());
                    boxNotify.setFloatUrl(entity.getData().getFloatUrl());
                    addNotifyAnim(boxNotify);
//                    if (!mRoomId.equals(entity.getData().getRoom_id())) {
                        newMsg.add(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_SEND_TREASURE_OPEN).setUserId(entity.getData().getFuser().getUser_id()).setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname()).setUserSex(entity.getData().getFuser().getUser_gender()).setUserMicId(user.getUser_id()).setUserMicName(user.getUser_nickname()).setContent("官方公告：").setGiftNumber(entity.getData().getGift_number()).setGiftLogo(entity.getData().getGift_logo()).setGiftName(entity.getData().getGift_name()).setTreasureIcon(entity.getData().getTreasure_icon()).setTreasureNum(entity.getData().getTreasure_number()).setTreasureName(entity.getData().getTreasure_name()).build());
//                    }

                    addNotifyAnim(new HnRoomNotifyBean(HnRoomNotifyBean.Notify_TreasureChest, entity.getData().getFuser().getUser_nickname(), user.getUser_nickname(), entity.getData().getGift_name(), entity.getData().getGift_logo(), entity.getData().getGift_number(), entity.getData().getTreasure_name(), entity.getData().getTreasure_number(), 0));

                }
            } else {
                for (HnRoomImMsgEntity.DataBean.UserListBean user : entity.getData().getUser_list()) {
                    if (mRoomId.equals(entity.getData().getRoom_id())) {
                        addNotifyAnim(new HnRoomNotifyBean(HnRoomNotifyBean.Notify_GiftAllRoom, entity.getData().getFuser().getUser_nickname(), entity.getData().getFuser().getUser_avatar(), user.getUser_nickname(), entity.getData().getGift_name(), entity.getData().getGift_logo(), entity.getData().getGift_number(), entity.getData().getGift_coin(), entity.getData().getSend_gift_text(), false));
                    } else {
                        addNotifyAnim(new HnRoomNotifyBean(HnRoomNotifyBean.Notify_GiftAllRoom, entity.getData().getFuser().getUser_nickname(), entity.getData().getFuser().getUser_avatar(), user.getUser_nickname(), entity.getData().getGift_name(), entity.getData().getGift_logo(), entity.getData().getGift_number(), entity.getData().getGift_coin(), entity.getData().getRoom_id(), entity.getData().getSend_gift_text(), false));
                    }
                    newMsg.add(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_OVERALL_GIFT).setUserId(entity.getData().getFuser().getUser_id()).setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname()).setUserSex(entity.getData().getFuser().getUser_gender()).setUserMicId(user.getUser_id()).setUserMicName(user.getUser_nickname()).setGiftNumber(entity.getData().getGift_number()).setGiftCoin(entity.getData().getGift_coin()).setGiftName(entity.getData().getGift_name()).setSend_gift_text(entity.getData().getSend_gift_text()).build());
                }
            }
            if (HnAppConfigUtil.isCanChowPublicSuper()) {
                addPublicChatData(null, newMsg);
            }

            newMsg.clear();
            newMsg = null;
        }
    }

    /**
     * 麦上表情
     */
    private void loadHostEmoji() {
        if (mHostMessage == null || TextUtils.isEmpty(mHostMessage.getUser_id()) || mHostMessage.getEmojiEmojiIds().size() == 0)
            return;
        loadGifEmoji(mIvMicHostEmoji, mHostMessage.getEmojiEmojiIds().get(0), new HnGifListener() {
            @Override
            public void gifPlayComplete(GifImageView view, int pos) {
                if (mIvMicHostEmoji != null) mIvMicHostEmoji.setVisibility(View.GONE);
                if (!mHostMessage.haveUser()) return;
                if (mHostMessage.getEmojiEmojiIds().size() > 0)
                    mHostMessage.getEmojiEmojiIds().remove(0);
                if (mHostMessage.getEmojiEmojiIds() != null && mHostMessage.getEmojiEmojiIds().size() > 0) {
                    loadHostEmoji();
                }
            }
        });
    }

    private void loadBossEmoji() {
        if (mBossMessage == null || TextUtils.isEmpty(mBossMessage.getUser_id()) || mBossMessage.getEmojiEmojiIds().size() == 0)
            return;
        loadGifEmoji(mIvBossMicEmoji, mBossMessage.getEmojiEmojiIds().get(0), new HnGifListener() {
            @Override
            public void gifPlayComplete(GifImageView view, int pos) {
                if (mIvBossMicEmoji != null) mIvBossMicEmoji.setVisibility(View.GONE);
                if (!mBossMessage.haveUser()) return;
                if (mBossMessage.getEmojiEmojiIds().size() > 0)
                    mBossMessage.getEmojiEmojiIds().remove(0);
                if (mBossMessage.getEmojiEmojiIds() != null && mBossMessage.getEmojiEmojiIds().size() > 0) {
                    loadBossEmoji();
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
            if (!file.exists()) {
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
                        mPointData.add(i, new GraffitiPosition(data.get(i).getX() * mScreenW / data.get(0).getW(), data.get(i).getY() * mScreenH / data.get(0).getH(), new HnGiftEvent(data.get(i).getModel().getGift_id(), data.get(i).getModel().getGift_coin(), data.get(i).getModel().getGift_logo()), 0));
                    }
                    if (getActivity() != null) {
                        ((HnRoomActivity) getActivity()).addRoomBigAnim(new HnBigGiftBean(userId, true, mPointData, mBitmapData, bean));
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

    /**
     * 收到礼物显示
     *
     * @param entity
     */
    private synchronized void showGiftAnim(HnRoomImGiftMsgEntity.DataBean entity, List<HnRoomImGiftMsgEntity.DataBean.UserListBean> userList, HnRoomImGiftMsgEntity.DataBean.FuserBean fuser, String giftId, String giftLogo, String giftName, String giftSource, String giftMp4Source, String specialGiftJsonUrl, int singleDuration) {
        /**
         * 赠送礼物
         */
        try {
            if (mRoomAnimOpen) {
                if (!TextUtils.isEmpty(giftMp4Source) && giftMp4Source.endsWith(".mp4")) {
                    if (getActivity() != null) {
                        HnBigGiftBean hnBigGiftBean = new HnBigGiftBean(fuser != null ? fuser.getUser_id() : "", giftId, "", giftSource, giftName, fuser != null ? fuser.getUser_nickname() : "", "", singleDuration, entity);
                        hnBigGiftBean.setBigGiftUrlMp4(giftMp4Source);
                        ((HnRoomActivity) getActivity()).addRoomBigAnim(hnBigGiftBean);
                        return;
                    }
                }//special_gift_json_url = "http://106.55.177.125/special_gift/20230509/31906.json"
                if (!TextUtils.isEmpty(specialGiftJsonUrl) && !HnPrefUtils.getBoolean(HnEmulatorCheckUtil.DEVICE_NOT_REAL, false)) {
                    OkGo.<String>get(specialGiftJsonUrl).execute(new JsonCallback<String>() {
                        @Override
                        public void onRequestSuccess(String model, String response) {
                            if (mActivity == null || TextUtils.isEmpty(model)) return;
                            setScrawlGift(model, fuser.getUser_id(), entity);
                        }

                        @Override
                        public void onRequestFailure(int errCode, String msg) {
                        }
                    });
                } else if (TextUtils.isEmpty(giftSource) || !giftSource.endsWith(".svga") || (entity.getTreasure_name()!=null&&entity.getTreasure_name().contains("宝箱")) /*|| HnPrefUtils.getBoolean(HnEmulatorCheckUtil.DEVICE_NOT_REAL, false)*/) {
                    /**
                     * 判断赠送者是否在麦上
                     */

                    List<HnMicSeatVacancy> micSeatUserData = getMicSeatUserData();
                    TtSmallRoomGiftBean mSendUser = new TtSmallRoomGiftBean(-1, -1);//赠送者
                    if (mHostMessage != null && !"0".equals(mHostMessage.getUser_id()) && fuser.getUser_id().equals(mHostMessage.getUser_id())) {
                        mSendUser.setSendX(mHostLocation[0]);
                        mSendUser.setSendY(mHostLocation[1]);
                    } else if (mBossMessage != null && !"0".equals(mBossMessage.getUser_id()) && fuser.getUser_id().equals(mBossMessage.getUser_id())) {
                        mSendUser.setSendX(mBossLocation[0]);
                        mSendUser.setSendY(mBossLocation[1]);
                    } else {
                        if (getMicSeatUserLocationData() == null) return;
                        for (int i = 0; i < micSeatUserData.size(); i++) {
                            if (fuser.getUser_id().equals(micSeatUserData.get(i).getSeat().getUser_id())) {
                                mSendUser.setSendX(getMicSeatUserLocationData().get(i).getX());
                                mSendUser.setSendY(getMicSeatUserLocationData().get(i).getY());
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
                                mLocationData.add(new TtSmallRoomGiftBean(giftLogo, mHostLocation[0], mHostLocation[1], mSendUser.getSendX(), mSendUser.getSendY()));
                            } else {
                                mLocationData.add(new TtSmallRoomGiftBean(giftLogo, mHostLocation[0], mHostLocation[1], -1, -1));
                            }

                        } else if (mBossMessage != null && !"0".equals(mBossMessage.getUser_id()) && bean.getUser_id().equals(mBossMessage.getUser_id())) {
                            if (mSendUser.getSendX() > 0) {
                                mLocationData.add(new TtSmallRoomGiftBean(giftLogo, mBossLocation[0], mBossLocation[1], mSendUser.getSendX(), mSendUser.getSendY()));
                            } else {
                                mLocationData.add(new TtSmallRoomGiftBean(giftLogo, mBossLocation[0], mBossLocation[1], -1, -1));
                            }

                        } else {
                            if (getMicSeatUserLocationData() == null) return;
                            for (int i = 0; i < micSeatUserData.size(); i++) {
                                if (bean.getUser_id().equals(micSeatUserData.get(i).getSeat().getUser_id())) {
                                    if (mSendUser.getSendX() > 0) {
                                        mLocationData.add(new TtSmallRoomGiftBean(giftLogo, getMicSeatUserLocationData().get(i).getX(), getMicSeatUserLocationData().get(i).getY(), mSendUser.getSendX(), mSendUser.getSendY()));
                                    } else {
                                        mLocationData.add(new TtSmallRoomGiftBean(giftLogo, getMicSeatUserLocationData().get(i).getX(), getMicSeatUserLocationData().get(i).getY(), -1, -1));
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

                            HnBigGiftBean hnBigGiftBean = new HnBigGiftBean(fuser != null ? fuser.getUser_id() : "", giftId, "", giftSource, giftName, fuser != null ? fuser.getUser_nickname() : "", "", singleDuration, entity);
                            hnBigGiftBean.setBigGiftUrlMp4(giftMp4Source);
                            ((HnRoomActivity) getActivity()).addRoomBigAnim(hnBigGiftBean);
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
                            ((HnRoomActivity) getActivity()).addRoomBigAnim(new HnBigGiftBean(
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
                } else if (bean.getRoom_seat_number() == TtRoomConstans.BOSS_SEAT_NUMBER) {
                    if (mBossMessage != null) {
                        mBossMessage.getMagicalUrls().add(entity.getGift_magical_source());
                        showMagicalGif(false);
                    }
                } else if (bean.getRoom_seat_number() > 0) {
                    if (mSeatFragment != null)
                        mSeatFragment.roomMicSeatMagical(entity.getGift_magical_source(), bean.getRoom_seat_number() - 1);
                }
            }
        }
    }
    //###########################################################        IM消息监听   end ##################################################################

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void eventBusData(EventBusBean event) {
        if (HnConstants.EventBus.Network_Change_Hint.equals(event.getType())) {
            if (getActivity() != null) {
                ((HnRoomActivity) getActivity()).setImConnectState(HnNetworkUtils.NetworkType.NETWORK_NO != HnNetworkUtils.getNetworkType() ? 0 : 2);
            }
        } else if (HnConstants.RoomImMsg.Room_Heart_Reconnect_IM.equals(event.getType())) {
            judgeLoginReconnect();
        } else if (HnConstants.RoomImMsg.Change_HeadWear_Success.equals(event.getType())) {
            if (getMineSeatPosition() == TtRoomConstans.HOST_SEAT_NUMBER) {
                mHostMessage.setUser_avatar_frame(HnUserControl.getInstance().getUserInfo().getUser_avatar_frame());
                mHostMessage.setUser_frame_source(HnUserControl.getInstance().getUserInfo().getUser_frame_source());
                mHostMessage.setUser_avatar_frame_svga(HnUserControl.getInstance().getUserInfo().getUser_avatar_frame_svga());
                if (mIvHeadWear != null) {


                    if (!TextUtils.isEmpty(mHostMessage.getUser_frame_source()) || !TextUtils.isEmpty(mHostMessage.getUser_avatar_frame_svga())) {
                        mIvHeadWear.setVisibility(View.VISIBLE);
                        mIvHeadWear.loadUrl(mHostMessage.getUser_frame_source(), CommonUtil.getCompleteUserAvatarFrameSvga(mHostMessage.getUser_avatar_frame_svga()));
                    } else {
                        mIvHeadWear.setVisibility(View.GONE);
                        mIvHeadWear.unbind();
                    }

                }
            }
            if (getMineSeatPosition() == TtRoomConstans.BOSS_SEAT_NUMBER) {
                if (mBossMessage == null) return;
                mBossMessage.setUser_avatar_frame(HnUserControl.getInstance().getUserInfo().getUser_avatar_frame());
                mBossMessage.setUser_frame_source(HnUserControl.getInstance().getUserInfo().getUser_frame_source());
                if (mIvBossHeadWear != null) {
                    if (!TextUtils.isEmpty(mBossMessage.getUser_frame_source()) || !TextUtils.isEmpty(mBossMessage.getUser_avatar_frame_svga())) {
                        mIvBossHeadWear.setVisibility(View.VISIBLE);
                        mIvBossHeadWear.loadUrl(mBossMessage.getUser_frame_source(), mBossMessage.getUser_avatar_frame_svga());
                    } else {
                        mIvBossHeadWear.setVisibility(View.GONE);
                        mIvBossHeadWear.unbind();
                    }
                }
            } else if (getMineSeatPosition() > 0) {
                if (mSeatFragment != null)
                    mSeatFragment.roomMicSeatUserMessageChange(null, getMineSeatPosition() - 1, HnUserControl.getInstance().getUserInfo().getUser_avatar_frame(), null);
            }
        } else if (HnConstants.RoomImMsg.Change_SpeakHalo_Success.equals(event.getType())) {
            if (getMineSeatPosition() == TtRoomConstans.HOST_SEAT_NUMBER) {
                if (mHostMessage != null)
                    mHostMessage.setUser_sound_wave_source(HnUserControl.getInstance().getUserInfo().getUser_sound_wave_source());
                setSvgaSpeakHalo(mSVGASpeak, HnUserControl.getInstance().getUserInfo().getUser_sound_wave_source(), true);
            }
            if (getMineSeatPosition() == TtRoomConstans.BOSS_SEAT_NUMBER) {
                if (mBossMessage != null)
                    mBossMessage.setUser_sound_wave_source(HnUserControl.getInstance().getUserInfo().getUser_sound_wave_source());
                setSvgaSpeakHalo(mSVGABossSpeak, HnUserControl.getInstance().getUserInfo().getUser_sound_wave_source(), true);
            } else if (getMineSeatPosition() > 0) {
                if (mSeatFragment != null)
                    mSeatFragment.roomMicSeatUserMessageChange(null, getMineSeatPosition() - 1, null, HnUserControl.getInstance().getUserInfo().getUser_sound_wave_source());
            }
        } else if (HnConstants.RoomImMsg.User_Not_InThisRoom.equals(event.getType())) {
            HnToastUtils.showToastShort("房间服务断开，请重新进入");
            if (getActivity() == null || getActivity().isFinishing()) return;
            ((HnRoomActivity) getActivity()).setCompleteLeaveRoom(true);
            setUserLeaveChannel();
            getActivity().finish();
        } else if (HnConstants.RoomImMsg.Rand_Reward_Start.equals(event.getType())) {
            HnImMessageBean bean = (HnImMessageBean) event.getObj();
            if (bean != null && bean.getData() != null && !TextUtils.isEmpty(bean.getData().getRand_reward_id()) && !"0".equals(bean.getData().getRand_reward_id())) {
                if (getActivity() != null) {
                    ((HnRoomActivity) getActivity()).setRoomRedpacketId(bean.getData().getRand_reward_id(), bean.getData().getEnd_duration());
                }
            }
            if (bean != null && bean.getData() != null && !TextUtils.isEmpty(bean.getData().getMsg_show())) {
                addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_NOTICE).setContent(bean.getData().getMsg_show()).build(), null);
            }
        } else if (HnConstants.RoomImMsg.Rand_Reward_Show.equals(event.getType())) {
            HnImMessageBean bean = (HnImMessageBean) event.getObj();
            if (bean != null && bean.getData() != null && !TextUtils.isEmpty(bean.getData().getMsg_show())) {
                addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_NOTICE).setContent(bean.getData().getMsg_show()).build(), null);
            }
        } else if (HnConstants.RoomImMsg.Rand_Reward_End.equals(event.getType())) {
            HnImMessageBean bean = (HnImMessageBean) event.getObj();
            if (bean != null && bean.getData() != null && !TextUtils.isEmpty(bean.getData().getMsg_show())) {
                addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_NOTICE).setContent(bean.getData().getMsg_show()).build(), null);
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
        HnPrefUtils.setBoolean(HnConstants.Setting.ROOM_FLOAT_MUSIC_PLAY, mIsPlayMusic);
        if (getMineSeatPosition() == 0 && !MINE_MIC_OPEN) {
            setMineMuteState(mIsPlayMusic);
        }

//        mPlayMusicInfo = event.getInfo();
//        mIsPlayMusic = event.isPlay();
//        mPlayMusicInfo.setMusicState(mIsPlayMusic ? 1 : 0);
//        HnPrefUtils.setBoolean(HnConstants.Setting.ROOM_FLOAT_MUSIC_PLAY, mIsPlayMusic);
//        if (getMineSeatPosition() == 0 && !MINE_MIC_OPEN){
//            setMineMuteState(mIsPlayMusic);
//        }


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


    /**
     * 设置麦是否闭麦
     *
     * @param open
     */
    private void setMicMuteState(boolean open, boolean isClick) {
        if (isClick) setMineMicOpen(open);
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
            if (MINE_MIC_OPEN) {
                mIvCloseHostMic.setVisibility(View.GONE);
            } else {
                mIvCloseHostMic.setVisibility(View.VISIBLE);
            }

        } else if (getMineSeatPosition() == TtRoomConstans.BOSS_SEAT_NUMBER) {
            if (MINE_MIC_OPEN) {
                mIvBossCloseMic.setVisibility(View.GONE);
            } else {
                mIvBossCloseMic.setVisibility(View.VISIBLE);
            }
        } else if (getMineSeatPosition() > 0) {
            if ((getMineSeatPosition() - 1) >= getMicSeatUserData().size()) return;

            if (mSeatFragment != null)
                mSeatFragment.roomMicSeatVoiceChange(getMineSeatPosition() - 1, MINE_MIC_OPEN ? "Y" : "N", true);
        }

    }

    /**
     * 上麦方法
     */
    private synchronized void setUpMicSeat(int seatPos, boolean haveVoice, boolean isClick) {
        setMineSeatPostion(seatPos);
        setRoomMineMicVisibility(true);
        if (isPattedRoom() && seatPos != TtRoomConstans.HOST_SEAT_NUMBER) {
            setShareMusicVisibility(false);
        } else {
            setShareMusicVisibility(true);
        }
        setMicMuteState(haveVoice, isClick);

        upOrDownMicChangeTeamStepName();
        if (getMineSeatPosition() == 0) {
            setMineMuteState(true);
        }

    }

    /**
     * 下麦方法
     */
    private synchronized void setDownMicSeat(boolean isCloseMic) {
        setMineMuteState(false);
        setRoomMineMicVisibility(false);
        setShareMusicVisibility(false);
        mRoomBean.setWait_flg("N");
        setUserLeaveMicSeat();
        setMineSeatPostion(-1);
        setMineMicOpen(false);
        mPlayMusicInfo = null;
        mIsPlayMusic = false;
        HnPrefUtils.setBoolean(HnConstants.Setting.ROOM_FLOAT_MUSIC_PLAY, mIsPlayMusic);
        mMusicManager.stop();

        upOrDownMicChangeTeamStepName();
    }


    private void setMineMicOpen(boolean mineMicOpen) {
        MINE_MIC_OPEN = mineMicOpen;
        HnPrefUtils.setBoolean(HnConstants.Setting.ROOM_SAVE_NOW_MIC_OPEN, MINE_MIC_OPEN);
    }

    private void setRoomMineMicVisibility(boolean visibility) {
        if (mIvMic != null) {
            mIvMic.setVisibility(visibility ? View.VISIBLE : View.GONE);
        }
        if (ivEmotion != null) {
            ivEmotion.setVisibility(visibility ? View.VISIBLE : View.GONE);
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
        if (open) {
            TtZegoInit.getInstance().openMic(true);
        } else {
            TtZegoInit.getInstance().openMic(false);
        }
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
        //设为观众
        TtZegoInit.getInstance().stopPublishingStream();
    }

    /**
     * 用户离开频道
     **/
    public void setUserLeaveChannel() {
        if (getMineSeatPosition() > -1) setDownMicSeat(true);
        if (mTcChatRoomListener != null) mTcChatRoomListener.quitGroup(mRoomId);
        ZegoMusicPlayer.getInstance().stop();
        TtZegoInit.getInstance().setUserLeaveChannel(mRoomId);
        TtZegoInit.getInstance().removeIZegoEventHandler(zegoEventHandler);
        HnPrefUtils.setBoolean(HnConstants.Setting.ROOM_SAVE_NOW_MIC_OPEN, false);

    }


    //############################################################   动画   #########################################################################


    private void startShakeByPropertyAnim(View view) {
        if (view == null) {
            return;
        }
        PropertyValuesHolder scaleXValuesHolder = PropertyValuesHolder.ofFloat("scaleX", 1.0f, 0.85f, 1.0f);
        PropertyValuesHolder scaleYValuesHolder = PropertyValuesHolder.ofFloat("scaleY", 1.0f, 0.85f, 1.0f);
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

    private Controller mGuideController;

    public void showOrderGuide() {
        if (mIvHost == null) return;
        if (Hawk.contains(HnConstants.GuideSetting.Guide_Room_Normal)) return;
        mIvHost.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (mActivity == null) return;
                Hawk.put(HnConstants.GuideSetting.Guide_Room_Normal, true);
                try {
                    mGuideController = NewbieGuide.with(mActivity).setLabel("guideRoomNormal").alwaysShow(false).addGuidePage(GuidePage.newInstance().setEverywhereCancelable(true).addHighLight(mIvHost, GuideHighLight.Shape.CIRCLE, HnUtils.dip2px(mActivity, 6), 0).setLayoutRes(R.layout.layout_guide_room_order).setOnLayoutInflatedListener(new OnLayoutInflatedListener() {
                        @Override
                        public void onLayoutInflated(View view, Controller controller) {
                            if (view != null) {
                                view.findViewById(R.id.ivSkip).setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View v) {
                                        if (mGuideController != null) {
                                            mGuideController.remove();
                                        }
                                    }
                                });
                            }
                        }
                    })).addGuidePage(GuidePage.newInstance().setEverywhereCancelable(true).addHighLight(mIvPublicChat, GuideHighLight.Shape.ROUND_RECTANGLE, HnUtils.dip2px(mActivity, 1), HnUtils.dip2px(mActivity, 17)).setLayoutRes(R.layout.layout_guide_room_step_2).setOnLayoutInflatedListener(new OnLayoutInflatedListener() {
                        @Override
                        public void onLayoutInflated(View view, Controller controller) {
                            if (view != null) {
                                view.findViewById(R.id.ivGuideRoomSkip2).setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View v) {
                                        if (mGuideController != null) {
                                            mGuideController.remove();
                                        }
                                    }
                                });
                            }
                        }
                    })).addGuidePage(GuidePage.newInstance().setEverywhereCancelable(true).addHighLight(mIvGift, GuideHighLight.Shape.CIRCLE, HnUtils.dip2px(mActivity, 2), 0).setLayoutRes(R.layout.layout_guide_room_step_3)).show();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }, 500);
    }

    public void showNormalGuide() {
        if (mIvHost == null) return;
        if (Hawk.contains(HnConstants.GuideSetting.Guide_Room_Normal)) return;
        mIvHost.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (mActivity == null) return;
                Hawk.put(HnConstants.GuideSetting.Guide_Room_Normal, true);
                try {
                    mGuideController = NewbieGuide.with(mActivity).setLabel("guideRoomNormal").alwaysShow(false).addGuidePage(GuidePage.newInstance().setEverywhereCancelable(true).addHighLight(mIvHost, GuideHighLight.Shape.CIRCLE, HnUtils.dip2px(mActivity, 6), 0).setLayoutRes(R.layout.layout_guide_room_step_1).setOnLayoutInflatedListener(new OnLayoutInflatedListener() {
                        @Override
                        public void onLayoutInflated(View view, Controller controller) {
                            if (view != null) {
                                view.findViewById(R.id.ivGuideRoomSkip1).setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View v) {
                                        if (mGuideController != null) {
                                            mGuideController.remove();
                                        }
                                    }
                                });
                            }
                        }
                    })).addGuidePage(GuidePage.newInstance().setEverywhereCancelable(true).addHighLight(mIvPublicChat, GuideHighLight.Shape.ROUND_RECTANGLE, HnUtils.dip2px(mActivity, 1), HnUtils.dip2px(mActivity, 17)).setLayoutRes(R.layout.layout_guide_room_step_2).setOnLayoutInflatedListener(new OnLayoutInflatedListener() {
                        @Override
                        public void onLayoutInflated(View view, Controller controller) {
                            if (view != null) {
                                view.findViewById(R.id.ivGuideRoomSkip2).setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View v) {
                                        if (mGuideController != null) {
                                            mGuideController.remove();
                                        }
                                        if (isFirstJoin && !Hawk.contains(HnConstants.Setting.ROOM_SHOW_NOTICE_ROOM_ID) || !mRoomId.equals(Hawk.get(HnConstants.Setting.ROOM_SHOW_NOTICE_ROOM_ID))) {
                                            if (!TtRoomConstans.userIsManage(mRoomBean.getUser_role_flg()))
                                                mHandler.sendEmptyMessage(ROOM_SHOW_NOTICE_POP_AUTO);
                                        }
                                    }
                                });
                            }
                        }
                    })).addGuidePage(GuidePage.newInstance().setEverywhereCancelable(true).addHighLight(mIvGift, GuideHighLight.Shape.CIRCLE, HnUtils.dip2px(mActivity, 2), 0).setLayoutRes(R.layout.layout_guide_room_step_3)).show();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }, 500);
    }

    public void showPkGuide() {
        if (mRoomBean == null || !"Y".equals(mRoomBean.getCan_pk_flg())) return;
        if (!HnPrefUtils.getBoolean(HnConstants.GuideSetting.Guide_Room_Pk, false)) {
            mIvMore.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                @Override
                public void onGlobalLayout() {
                    int[] location = new int[2];
                    mIvMore.getLocationOnScreen(location);
                    mIvMore.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    HnRoomGuideDialog.newInstance(location, mIvMore.getHeight(), mIvMore.getWidth()).setOnClickListener(new HnRoomGuideDialog.OnClickListener() {
                        @Override
                        public void itemClick() {
                            showMoreFunDialog();
                        }
                    }).show(getChildFragmentManager(), "roomGuideDialog");
                }
            });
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
        Log.e("----check room","judgeLoginReconnect" + mRoomId );
        TtRoomJoinGroupUtil.getInstence().loginAndJoinRoom(mRoomId, reconnect, new TtRoomJoinGroupUtil.TtRoomJoinGroupCallback() {
            @Override
            public void onSuccess(String roomId, boolean reconnect) {
                Log.e("----check room","judgeLoginReconnect" + roomId+"   "+reconnect );
                if (getActivity() != null) {
                    ((HnRoomActivity) getActivity()).setImConnectState(0);
                }
                mImReconnectNum = 0;
                if (reconnect) {
                    OkGo.<TtEnterRoomMessageModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_DETAIL)).params("room_id", mRoomId).isMultipart(true).execute(new JsonCallback<TtEnterRoomMessageModel>() {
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
                                setWaitMicNum();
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
                Log.e("----check room","judgeLoginReconnect onFailure" + code+"   "+msg );
                if (mImReconnectNum >= 5) {
                    if (getActivity() != null) {
                        HnToastUtils.showToastShort("由于网络波动，房间消息服务已断开，请检测网络并重新进入房间");
                    }
                    if (getActivity() != null) {
                        ((HnRoomActivity) getActivity()).setImConnectState(1);
                    }
                    return;
                }
                if (getActivity() != null) {
                    ((HnRoomActivity) getActivity()).setImConnectState(2);
                }

                mImReconnectNum++;
                HnToastUtils.showToastShort(msg + "：" + code);
            }
        });
    }

    //是否是派单厅或者小圈厅（主持旁边有老板位）
    private boolean isOrderOrCircle() {
        if (mRoomBean == null) {
            return false;
        }
        if (TtRoomConstans.ROOM_CATE_ORDER.equals(mRoomBean.getRoom_category()) || TtRoomConstans.ROOM_SMALL_CIRCLE.equals(mRoomBean.getRoom_category())) {
            return true;
        }
        return false;
    }

    //是否是拍拍厅
    private boolean isPattedRoom() {
        if (mRoomBean == null) {
            return false;
        }
        if (TtRoomConstans.ROOM_CATE_PATTED.equals(mRoomBean.getRoom_category())) {
            return true;
        }
        return false;
    }

    //是否拍卖房
    private boolean isBiding() {
        if (mRoomBean == null) {
            return false;
        }
        if (TtRoomConstans.ROOM_CATE_BIDING.equals(mRoomBean.getRoom_category())) {
            return true;
        }
        return false;
    }

    /**
     * 拍拍厅步骤变化
     *
     * @param step 0. 等待缘分
     *             1. 心动表白
     *             2. 等待牵手
     *             3. 约会成功
     */
    private void changePattedStepState(int step) {
        switch (step) {
            case 0:
                mIvPattedPro1.setImageResource(R.drawable.icon_patted_step_progress_wait);
                mIvPattedPro2.setImageResource(R.drawable.icon_patted_step_progress_wait);
                mTvPattedStep1.setBackgroundResource(R.drawable.icon_patted_step_now);
                mTvPattedStep2.setVisibility(View.VISIBLE);
                mTvPattedStepNow2.setVisibility(View.GONE);
                mTvPattedStep3.setBackgroundResource(R.drawable.icon_patted_step_wait);

                if (getMineSeatPosition() == TtRoomConstans.HOST_SEAT_NUMBER) {
                    mIvPattedStart.setVisibility(View.VISIBLE);
                } else {
                    mIvPattedStart.setVisibility(View.GONE);
                }

                mRlPattedTime.setVisibility(View.GONE);
                mIvPattedTimeUser.setVisibility(View.GONE);
                mIvSetPattedFinish.setVisibility(View.GONE);
                mIvSetPattedGx2.setVisibility(View.GONE);
                stopPattedStepTwoTimer();
                break;
            case 1:
                mIvPattedPro1.setImageResource(R.drawable.icon_patted_step_progress_now);
                mIvPattedPro2.setImageResource(R.drawable.icon_patted_step_progress_wait);
                mTvPattedStep1.setBackgroundResource(R.drawable.icon_patted_step_wait);
                mTvPattedStep2.setVisibility(View.GONE);
                mTvPattedStepNow2.setVisibility(View.VISIBLE);
                mTvPattedStep3.setBackgroundResource(R.drawable.icon_patted_step_wait);

                mIvPattedStart.setVisibility(View.GONE);


                mIvSetPattedGx2.setVisibility(View.GONE);
                startPattedStepTwoimer(mRoomBean.getPatted_count_down_duration());
                if (getMineSeatPosition() == TtRoomConstans.HOST_SEAT_NUMBER) {
                    mIvSetPattedFinish.setVisibility(View.VISIBLE);
                    mIvAddPattedTime.setVisibility(View.VISIBLE);
                    mRlPattedTime.setVisibility(View.VISIBLE);
                } else {
                    mIvSetPattedFinish.setVisibility(View.GONE);
                    mRlPattedTime.setVisibility(View.GONE);
                    mIvPattedTimeUser.setVisibility(View.VISIBLE);
                }
                break;
            case 2:
                mIvPattedPro1.setImageResource(R.drawable.icon_patted_step_progress_now);
                mIvPattedPro2.setImageResource(R.drawable.icon_patted_step_progress_now);
                mTvPattedStep1.setBackgroundResource(R.drawable.icon_patted_step_wait);
                mTvPattedStep2.setVisibility(View.VISIBLE);
                mTvPattedStepNow2.setVisibility(View.GONE);
                mTvPattedStep3.setBackgroundResource(R.drawable.icon_patted_step_now);

                mIvPattedStart.setVisibility(View.GONE);
                mRlPattedTime.setVisibility(View.GONE);
                mIvPattedTimeUser.setVisibility(View.GONE);
                mIvSetPattedFinish.setVisibility(View.GONE);
                mIvSetPattedGx2.setVisibility(View.GONE);
                stopPattedStepTwoTimer();

                if (getMineSeatPosition() == TtRoomConstans.HOST_SEAT_NUMBER) {
                    mIvSetPattedGx2.setVisibility(View.VISIBLE);
                } else {
                    mIvSetPattedGx2.setVisibility(View.GONE);
                }
                break;

        }
    }


    private void startPattedStepTwoimer(long time) {
        if (mPattedCountDownTimer != null) mPattedCountDownTimer.cancel();
        mPattedCountDownTimer = null;
        mTvPattedTime.setText(HnDateUtils.getMinute(time / 1000));
        mIvPattedTimeUser.setText(HnDateUtils.getMinute(time / 1000));
        if (time == 0) {
            return;
        }
        time = time * 1000;

        mPattedCountDownTimer = new CountDownTimer(time, 1000) {
            public void onTick(long millisUntilFinished) {
                if (getActivity() == null || mTvPattedTime == null) return;
                mRoomBean.setPatted_count_down_duration((int) (millisUntilFinished / 1000));
                mTvPattedTime.setText(HnDateUtils.getMinute(millisUntilFinished / 1000));
                mIvPattedTimeUser.setText(HnDateUtils.getMinute(millisUntilFinished / 1000));
            }

            public void onFinish() {
                if (getActivity() == null) return;
//                if(TtRoomConstans.HOST_SEAT_NUMBER==getMineMicSeatPosition()){
//                    mRoomBiz.setPattedRoomFinishTime(mRoomId);
//                }

//                setStepState(STEP_THREE, false);
            }

        }.start();
    }

    private void stopPattedStepTwoTimer() {
        if (mPattedCountDownTimer != null) mPattedCountDownTimer.cancel();
    }

    private synchronized void setBossMessage(TtEnterRoomMessageModel.DBean.RoomSeatBean bossMessage) {

        if (!isOrderOrCircle() && !isPattedRoom() && !isBiding()) {
            view123.setVisibility(View.VISIBLE);
            mRlBossSeat.setVisibility(View.GONE);
            mRlPattedStep.setVisibility(View.GONE);
            if (mLlCamption.getVisibility() != View.VISIBLE) {
                mLlCamption.setVisibility(View.VISIBLE);
            }
            bidingViewBinding = null;
            bidingRoomSpace.setVisibility(View.GONE);
            mRlBidingStep.setVisibility(View.GONE);
            return;
        } else {
            view123.setVisibility(View.GONE);
            mRlBossSeat.setVisibility(View.VISIBLE);
        }

        if (bossMessage == null) {
            bossMessage = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
            bossMessage.setUser_id("0");
        }
        mBossMessage = bossMessage;
        if (mActivity == null || mIvBossHead == null) return;
        if (!mBossMessage.haveUser()) {
            if (mBossMessage != null && !"N".equals(mBossMessage.getRoom_seat_open_flg())) {
                FrescoExtKt.setControllerDefRes(mIvBossHead, R.drawable.icon_room_mic_user_end);
            } else {
                FrescoExtKt.setControllerDefRes(mIvBossHead, R.drawable.icon_room_no_open_mic_end);
            }
            mTvBossMicName.setTextColor(ContextCompat.getColor(mActivity, R.color.comm_text_color_white));

            if (isBiding()) {
                mTvBossType.setText("贵宾");
                mTvBossMicName.setText("虚位以待");
            } else {
                mTvBossType.setText("老板");
                mTvBossMicName.setText("等待上麦");
            }
            mIvBossMicEmoji.setVisibility(View.GONE);
            mBossMessage.getEmojiEmojiIds().clear();
            mBossMessage.getMagicalUrls().clear();
            mIvBossHeadWear.setVisibility(View.GONE);
            mIvBossCloseMic.setVisibility(View.GONE);
            mTvBossType.setVisibility(View.VISIBLE);

            mSVGABossSpeak.setVisibility(View.GONE);
            mSVGASpeak.stopAnimation(true);
            mSVGASpeak.clearAnimation();
            mSVGASpeak.clear();
            mIvBossHeadWear.unbind();
        } else {
            FrescoExtKt.setControllerRoomHead(mIvBossHead, mBossMessage.getUser_avatar());
            if ("Y".equals(mBossMessage.getIs_last_month_super_user())) {
                mTvBossMicName.setTextColor(ContextCompat.getColor(mActivity, R.color.super_rich_in_room));
            } else {
                mTvBossMicName.setTextColor(ContextCompat.getColor(mActivity, R.color.comm_text_color_white));
            }
            mTvBossMicName.setText( HnColorfulNicknameUtil.buildNickname(mBossMessage.getUser_nickname(), mBossMessage.getUser_colorful_nickname()));
            setSvgaSpeakHalo(mSVGABossSpeak, mBossMessage.getUser_sound_wave_source(), true);
            mSVGABossSpeak.setVisibility(View.VISIBLE);
            mTvBossType.setVisibility(View.GONE);
            if (!TextUtils.isEmpty(mBossMessage.getUser_frame_source()) || !TextUtils.isEmpty(mBossMessage.getUser_avatar_frame_svga())) {
                mIvBossHeadWear.setVisibility(View.VISIBLE);
                mIvBossHeadWear.loadUrl(mBossMessage.getUser_frame_source(), mBossMessage.getUser_avatar_frame_svga());
            } else {
                mIvBossHeadWear.setVisibility(View.GONE);
                mIvBossHeadWear.unbind();
            }

            if (HnUserControl.getInstance().isMe(mBossMessage.getUser_id())) {
              /*  MINE_MIC_SERVER_OPEN = true;
                if (isFirstJoin) {
                    setMineMicOpen(true);
                    setUpMicSeat(TtRoomConstans.BOSS_SEAT_NUMBER, MINE_MIC_OPEN, false);
                } else {
                    setMineMicOpen(MINE_MIC_OPEN);
                    setUpMicSeat(TtRoomConstans.BOSS_SEAT_NUMBER, MINE_MIC_OPEN, false);
                }*/

                if ("Y".equals(mBossMessage.getRoom_seat_voice_flg())) {
                    MINE_MIC_SERVER_OPEN = true;
                    setUpMicSeat(TtRoomConstans.BOSS_SEAT_NUMBER, MINE_MIC_OPEN, false);
                } else {
                    MINE_MIC_SERVER_OPEN = false;
                    setUpMicSeat(TtRoomConstans.BOSS_SEAT_NUMBER, false, false);
                }
            }
            if ("Y".equals(mBossMessage.getRoom_seat_voice_flg())) {
                if (!HnPrefUtils.getBoolean(HnConstants.Setting.ROOM_SAVE_NOW_MIC_OPEN, false) && HnUserControl.getInstance().isMe(mBossMessage.getUser_id())) {
                    mIvBossCloseMic.setVisibility(View.VISIBLE);
                } else {
                    mIvBossCloseMic.setVisibility(View.GONE);
                }
            } else {
                mIvBossCloseMic.setVisibility(View.VISIBLE);
            }
        }
        setBossOrderShow();
        setWaitBossMicNum();
        startBossTimer();

    }

    private synchronized void setWaitBossMicNum() {
        if (mRoomBean == null || mRlBossOrder == null || mActivity == null) return;
        if (!TtRoomConstans.ROOM_CATE_ORDER.equals(mRoomBean.getRoom_category())) {
            mRlBossOrder.setVisibility(View.GONE);
            return;
        }

        mRlBossOrder.setVisibility(View.VISIBLE);

        mTvGoBossMic.setText("点单");
        if (getMineSeatPosition() == 0) {
            mTvBossUserNum.setText(mRoomBean.getNew_room_seat_wait_count().getBossWaitNum());
            mTvBossUserNum.setVisibility(View.VISIBLE);
        } else if (TtRoomConstans.isRoomWaitBoss(mRoomBean.getNew_wait_location())) {
            mTvBossUserNum.setVisibility(View.VISIBLE);
            mTvBossUserNum.setText(mRoomBean.getNew_room_seat_wait_count().getBossWaitNum());
        } else if (getMineSeatPosition() == TtRoomConstans.BOSS_SEAT_NUMBER) {
            mTvBossUserNum.setVisibility(View.GONE);
            mTvGoBossMic.setText("下麦");
        } else {
            mTvBossUserNum.setVisibility(View.GONE);
        }

        if (mRlGoMic != null) {
            if (TtRoomConstans.BOSS_SEAT_NUMBER == getMineSeatPosition()) {
                mRlGoMic.setVisibility(View.GONE);
            } else {
                mRlGoMic.setVisibility(View.VISIBLE);
            }
        }
    }

    public synchronized void setBossOrderShow() {
        if (mIvBossNeed == null || mSeatFragment == null) return;
        if (mRoomBean != null && TtRoomConstans.ROOM_CATE_ORDER.equals(mRoomBean.getRoom_category())) {
            if (mOrderBean != null && mOrderBean.haveId()) {
                if (mSeatFragment instanceof HnOrderMicSeatFragment) {
                    ((HnOrderMicSeatFragment) mSeatFragment).setOrderSkillPort(false);
                }
            } else {
                if (mSeatFragment instanceof HnOrderMicSeatFragment) {
                    ((HnOrderMicSeatFragment) mSeatFragment).setOrderSkillPort(true);
                }
            }
        }
    }


    public void orderCancel() {
        if (mActivity == null || mOrderBean == null || !mOrderBean.haveId()) return;
        CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
            @Override
            public void leftClick() {
            }

            @Override
            public void rightClick() {
                mRoomBiz.changeOrderState(mRoomId, mOrderBean.getId(), TtRoomConstans.ORDER_STATE_CANCEL);
            }
        }).setContent("确认取消派单?").showDialog();
    }

    public void orderComplete() {
        if (mActivity == null || mOrderBean == null || !mOrderBean.haveId()) return;
        CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
            @Override
            public void leftClick() {
            }

            @Override
            public void rightClick() {
                mRoomBiz.changeOrderState(mRoomId, mOrderBean.getId(), TtRoomConstans.ORDER_STATE_OVER);
            }
        }).setContent("确认完成派单?").showDialog();
    }

    public void orderEdit() {
        if (mRoomBiz == null || mOrderBean == null || !mOrderBean.haveId()) return;
        mRoomBiz.getOrderSkillList();
    }

    private synchronized void showBossOrderMessage() {
        if (mOrderBean == null || !mOrderBean.haveId() || mSeatFragment == null) {
            return;
        }
        if (mSeatFragment instanceof HnOrderMicSeatFragment) {
            ((HnOrderMicSeatFragment) mSeatFragment).setBossNeedInfo(mOrderBean);
        }
    }

    private synchronized void startBossTimer() {
        if (mBossCountDownTimer != null) mBossCountDownTimer.cancel();
        if (mBossMessage != null && mBossMessage.getRoom_seat_count_down_duration() > 0) {
            mBossCountDownTimer = new CountDownTimer(mBossMessage.getRoom_seat_count_down_duration() * 1000, 1000) {
                @Override
                public void onTick(long l) {
                    if (mActivity == null || mActivity.isFinishing()) return;
                    if (mTvBossTimeCount != null) {
                        if (mBossMessage == null)
                            mBossMessage = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
                        if (mBossMessage.getRoom_seat_count_down_duration() > 0) {
                            if (View.VISIBLE != mTvBossTimeCount.getVisibility()) {
                                mTvBossTimeCount.setVisibility(View.VISIBLE);
                            }
                            mBossMessage.setRoom_seat_count_down_duration((int) (l / 1000));
                            mTvBossTimeCount.setText(l / 1000 + "s");
                        } else {
                            if (mHandler != null)
                                mHandler.sendEmptyMessage(CANCLE_BOSS_COUNTDOWN_TIMER);
                            mBossMessage.setRoom_seat_count_down_duration(0);
                            if (mTvBossTimeCount != null) mTvBossTimeCount.setVisibility(View.GONE);
                        }
                    }
                }

                @Override
                public void onFinish() {
                    if (mBossMessage != null) mBossMessage.setRoom_seat_count_down_duration(0);
                    if (mTvBossTimeCount != null) mTvBossTimeCount.setVisibility(View.GONE);
                }
            };
            mBossCountDownTimer.start();
        } else {
            if (mBossMessage != null) mBossMessage.setRoom_seat_count_down_duration(0);
            mTvBossTimeCount.setVisibility(View.GONE);
        }
    }

    /**
     * 点击主持位
     * <p>
     * 1没有主持
     * a.是房主或管理员  弹窗上麦
     * b.普通用户 提示无权限
     * 2有主持
     * a.我是主持，出现下麦弹窗
     * b.我不是主持
     * （1）我是房主  弹窗是否抢占主持位
     * （2）我是管理员或用户  弹窗用户信息
     */
    public synchronized void clickBossApply() {
        if (mRoomBean == null || TtRoomConstans.isRoomWaitNormal(mRoomBean.getNew_wait_location()))
            return;
        /**
         * 排麦模式
         */
        if (-1 == getMineSeatPosition()) {//不在麦上
            if (mRoomBean.getWait_flg()) {//在等待位上
                HnRoomOrderBossApplyMicDialog.newInstance(mRoomId, false).setOnItemClickListener(new HnOnDialogDismissListener() {
                    @Override
                    public void onDismiss(HnOnDialogDismissBean bean) {
                        if (bean != null && mRoomBean != null) {
                            mRoomBean.setWait_flg(bean.getMyWaitFlg());
                            mRoomBean.setNew_wait_location(mRoomBean.getWait_flg() ? TtRoomConstans.ROOM_WAIT_BOSS : null);
                            mRoomBean.getNew_room_seat_wait_count().setBoss(Integer.parseInt(bean.getWaitCount()));
                            setWaitBossMicNum();
                        }
                    }
                }).show(mActivity.getSupportFragmentManager(), "BossApply");
            } else {//不在等待位上
                HnRoomOrderBossApplyOrDownDialog.newInstance(mRoomId, true).setOnDismissListener(new HnOnDialogDismissListener() {
                    @Override
                    public void onDismiss(HnOnDialogDismissBean bean) {
                        if (bean != null && mRoomBean != null) {
                            mRoomBean.setWait_flg(bean.getMyWaitFlg());
                            mRoomBean.setNew_wait_location(mRoomBean.getWait_flg() ? TtRoomConstans.ROOM_WAIT_BOSS : null);
                            mRoomBean.getNew_room_seat_wait_count().setBoss(Integer.parseInt(bean.getWaitCount()));
                            setWaitBossMicNum();
                        }
                    }
                }).show(mActivity.getSupportFragmentManager(), "BossApply");
            }
        } else if (TtRoomConstans.HOST_SEAT_NUMBER == getMineSeatPosition()) {//在主持位
            HnRoomOrderBossApplyMicDialog.newInstance(mRoomId, true).setOnItemClickListener(new HnOnDialogDismissListener() {
                @Override
                public void onDismiss(HnOnDialogDismissBean bean) {
                    if (bean != null && mRoomBean != null) {
                        mRoomBean.setWait_flg(bean.getMyWaitFlg());
                        mRoomBean.setNew_wait_location(mRoomBean.getWait_flg() ? TtRoomConstans.ROOM_WAIT_BOSS : null);
                        mRoomBean.getNew_room_seat_wait_count().setBoss(Integer.parseInt(bean.getWaitCount()));
                        setWaitBossMicNum();
                    }
                }
            }).show(mActivity.getSupportFragmentManager(), "BossApply");
        } else if (getMineMicSeatPosition() == TtRoomConstans.BOSS_SEAT_NUMBER) {//在其他位置

            HnRoomOrderBossApplyOrDownDialog.newInstance(mRoomId, false).setOnDismissListener(new HnOnDialogDismissListener() {
                @Override
                public void onDismiss(HnOnDialogDismissBean bean) {
                    if (bean != null && mRoomBean != null) {
                        mRoomBean.setWait_flg(bean.getMyWaitFlg());
                        mRoomBean.setNew_wait_location(mRoomBean.getWait_flg() ? TtRoomConstans.ROOM_WAIT_BOSS : null);
                        setWaitBossMicNum();
                    }
                }
            }).show(mActivity.getSupportFragmentManager(), "BossApply");
        }
    }

    private synchronized void clickBossSeat() {
        if (mRoomBean == null || TtRoomConstans.isRoomWaitNormal(mRoomBean.getNew_wait_location()))
            return;
        if (!mBossMessage.haveUser()) {
            if (!showCanClickTouch()) return;
            if (-1 == getMineSeatPosition()) {//不在麦上
                if ("N".equals(mBossMessage.getRoom_seat_open_flg())) return;
                if (isBiding()){
                    HnToastUtils.showToastShort("请等待主持抱麦");
                    return;
                }
                if (TtRoomConstans.ROOM_MODEL_FREE.equals(mRoomBean.getRoom_live_model())) {
                    mRoomBiz.setGoToSeat(mRoomId, TtRoomConstans.BOSS_SEAT_NUMBER + "");
                } else if (mRoomBean.getWait_flg()) {//在等待位上
                    HnRoomOrderBossApplyMicDialog.newInstance(mRoomId, false).setOnItemClickListener(new HnOnDialogDismissListener() {
                        @Override
                        public void onDismiss(HnOnDialogDismissBean bean) {
                            if (bean != null && mRoomBean != null) {
                                mRoomBean.setWait_flg(bean.getMyWaitFlg());
                                mRoomBean.setNew_wait_location(mRoomBean.getWait_flg() ? TtRoomConstans.ROOM_WAIT_BOSS : null);
                                mRoomBean.getNew_room_seat_wait_count().setBoss(Integer.parseInt(bean.getWaitCount()));
                                setWaitBossMicNum();
                            }
                        }
                    }).show(mActivity.getSupportFragmentManager(), "BossApply");
                } else {//不在等待位上
                    HnRoomOrderBossApplyOrDownDialog.newInstance(mRoomId, true).setOnDismissListener(new HnOnDialogDismissListener() {
                        @Override
                        public void onDismiss(HnOnDialogDismissBean bean) {
                            if (bean != null && mRoomBean != null) {
                                mRoomBean.setWait_flg(bean.getMyWaitFlg());
                                mRoomBean.setNew_wait_location(mRoomBean.getWait_flg() ? TtRoomConstans.ROOM_WAIT_BOSS : null);
                                mRoomBean.getNew_room_seat_wait_count().setBoss(Integer.parseInt(bean.getWaitCount()));
                                setWaitBossMicNum();
                            }
                        }
                    }).show(mActivity.getSupportFragmentManager(), "BossApply");
                }
            } else if (TtRoomConstans.HOST_SEAT_NUMBER == getMineSeatPosition()) {
                HnRoomMicOperateDialog.newInstance(mBossMessage.getRoom_seat_open_flg(), mRoomBean.getRoom_heart_stat_open_flg(), mBossMessage.getRoom_seat_count_down_duration()).setOnItemClickListener(new HnRoomMicOperateDialog.OnItemClickListener() {
                    @Override
                    public void onTimer(boolean isStart) {
                        if (isStart) {
                            HnRoomMicTimerDialog.newInstance().setOnItemTimeClickListener(new HnRoomMicTimerDialog.OnItemTimeClickListener() {
                                @Override
                                public void onClick(int position, String time) {
                                    onSetMicTimerState(mBossMessage.getRoom_seat_number(), time, "Y");
                                }
                            }).show(mActivity.getSupportFragmentManager(), "timer");
                        } else {

                            onSetMicTimerState(mBossMessage.getRoom_seat_number(), "0", "N");
                        }
                    }

                    @Override
                    public void onClearHeartbeat() {
                        /**
                         清空心动值
                         */
                        CommDialog.newInstance(getActivity()).setClickListen(new CommDialog.TwoSelDialog() {
                            @Override
                            public void leftClick() {

                            }

                            @Override
                            public void rightClick() {
                                onSetMicHeartCoin(mBossMessage.getRoom_seat_number(), true);

                            }
                        }).setContent(getString(R.string.sure_clear_mic_heartbeat)).showDialog();
                    }

                    @Override
                    public void onClick(boolean isLock, boolean lockOpen) {
                        if (isLock) {
                            /**
                             * 解锁 解锁
                             */
                            if (lockOpen) {
                                CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
                                    @Override
                                    public void leftClick() {

                                    }

                                    @Override
                                    public void rightClick() {
                                        onSetRoomMicLock(TtRoomConstans.BOSS_SEAT_NUMBER + "", "Y");
                                    }
                                }).setContent(HnUiUtils.getString(R.string.sure_open_this_mic_lock)).showDialog();
                            } else {
                                onSetRoomMicLock(TtRoomConstans.BOSS_SEAT_NUMBER + "", "N");
                            }
                        } else if (isBiding()) {
                            //拍卖房没有boss排麦队列,改为跟自由麦一样直接邀请在线用户
                             HnRoomOnlineUserActivity.luncher(mActivity, mRoomId, mRoomBean, TtRoomConstans.BOSS_SEAT_NUMBER);
                        } else {
                            HnRoomOrderBossApplyMicDialog.newInstance(mRoomId, true).setOnItemClickListener(new HnOnDialogDismissListener() {
                                @Override
                                public void onDismiss(HnOnDialogDismissBean bean) {
                                    if (bean != null && mRoomBean != null) {
                                        mRoomBean.setWait_flg(bean.getMyWaitFlg());
                                        mRoomBean.setNew_wait_location(mRoomBean.getWait_flg() ? TtRoomConstans.ROOM_WAIT_BOSS : null);
                                        mRoomBean.getNew_room_seat_wait_count().setBoss(Integer.parseInt(bean.getWaitCount()));
                                        setWaitBossMicNum();
                                    }
                                }
                            }).show(mActivity.getSupportFragmentManager(), "BossApply");
                        }
                    }
                }).show(mActivity.getSupportFragmentManager(), "micOperate");
            }
        } else {
            showUserDialog(mBossMessage.getUser_id());
        }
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
                    currentCountdownTime = l;
                    HnLogUtils.e("shechaohai", currentCountdownTime+"");
                    if (mActivity == null || mTvRedracketTime == null) return;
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
        if (LyRedpacketContents.Redpacket_Type_All.equals(entity.getData().getGet_type())){
            ///如果是本房间
            if (mRoomId.equals(entity.getData().getRoom_id())) {
                mRoomBean.getRed_envelope().setDataCount(mRoomBean.getRed_envelope().getDataCount() + 1);
                if (mRedpacketBean == null)
                    mRedpacketBean = new HnEnterRoomRedpacketBean.DataBean();
                if (!mRedpacketBean.havaRedpacket() || currentCountdownTime > Integer.parseInt(entity.getData().getStart_time())*1000) {
                    mRedpacketBean.setRoom_id(entity.getData().getRoom_id());
                    mRedpacketBean.setContent(entity.getData().getContent());
                    mRedpacketBean.setDuraiont_time(entity.getData().getStart_time());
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
                    addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_REDPACKET_ALL_NOTIFY).setContent(entity.getData().getContent()).setUserId(entity.getData().getFuser().getUser_id()).setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname()).setUserAvater(entity.getData().getFuser().getUser_avatar()).setUserSex(entity.getData().getFuser().getUser_gender()).setUserType(entity.getData().getUser_role_flg()).setUserShowNew(entity.getData().getFuser().getUserShowNew()).setGuardType(entity.getData().getUser_radio_guard_top_flg()).setUserRichLv(entity.getData().getFuser().getUser_rich_level()).setUserNumber(entity.getData().getFuser().getUser_number()).setUserCharmLv(entity.getData().getFuser().getUser_charm_level()).setUserNobilitySource(entity.getData().getFuser().getUser_nobility_source()).setRoomId(entity.getData().getRoom_id()).setUser_agent_category(entity.getData().getUser_agent_category()).setRoomName(entity.getData().getRoom_name()).setCount_down_time(entity.getData().getStart_time()).build(), null);
                } else {
                    addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_REDPACKET_ALL_NOTIFY).setContent(entity.getData().getContent()).setUserId(entity.getData().getFuser().getUser_id()).setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname()).setUserAvater(entity.getData().getFuser().getUser_avatar()).setUserSex(entity.getData().getFuser().getUser_gender()).setUserType(entity.getData().getUser_role_flg()).setUserShowNew(entity.getData().getFuser().getUserShowNew()).setGuardType(entity.getData().getUser_radio_guard_top_flg()).setUserRichLv(entity.getData().getFuser().getUser_rich_level()).setUserNumber(entity.getData().getFuser().getUser_number()).setUserCharmLv(entity.getData().getFuser().getUser_charm_level()).setUserNobilitySource(entity.getData().getFuser().getUser_nobility_source()).setRoomId(entity.getData().getRoom_id()).setUser_agent_category(entity.getData().getFuser().getUser_agent_category()).setRoomName(entity.getData().getRoom_name()).setCount_down_time(entity.getData().getStart_time()).build(), null);
                }
                ///根据产品要求在同一个房间里面发的全服红包也需要显示飘窗。
                if (mRedpacketAllManager == null) {
                    mRedpacketAllManager = new HnRedpacketAllManager(mHScrollRedpacket, mActivity);
                }
                mRedpacketAllManager.addData(entity.getData());

            } else {
                ///非本房间发的
                mNowRedpacketAllRoomId = entity.getData().getRoom_id();
                addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_REDPACKET_ALL_NOTIFY_OTHER_ROOM).setUserId(entity.getData().getFuser().getUser_id()).setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname()).setUserAvater(entity.getData().getFuser().getUser_avatar()).setRoomId(entity.getData().getRoom_id()).setRoomName(entity.getData().getRoom_name()).setCount_down_time(entity.getData().getStart_time()).build(), null);

                if (mRedpacketAllManager == null) {
                    mRedpacketAllManager = new HnRedpacketAllManager(mHScrollRedpacket, mActivity);
                }
                mRedpacketAllManager.addData(entity.getData());
            }
        } else if (mRoomId.equals(entity.getData().getRoom_id())) {
            if (entity.getData().getFuser() == null || TextUtils.isEmpty(entity.getData().getFuser().getUser_agent_category())) {
                addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_REDPACKET_OPEN).setContent(entity.getData().getContent()).setRepacketId(entity.getData().getT_id()).setRepacketType(LyRedpacketContents.Open_Can).setUserId(entity.getData().getFuser().getUser_id()).setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname()).setUserAvater(entity.getData().getFuser().getUser_avatar()).setUserSex(entity.getData().getFuser().getUser_gender()).setUserRichLv(entity.getData().getFuser().getUser_rich_level()).setUserType(entity.getData().getUser_role_flg()).setUserShowNew(entity.getData().getFuser().getUserShowNew()).setGuardType(entity.getData().getUser_radio_guard_top_flg()).setUserNumber(entity.getData().getFuser().getUser_number()).setUserCharmLv(entity.getData().getFuser().getUser_charm_level()).setUserNobilitySource(entity.getData().getFuser().getUser_nobility_source()).setUser_agent_category(entity.getData().getUser_agent_category()).build(), null);
            } else {
                addPublicChatData(new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_REDPACKET_OPEN).setContent(entity.getData().getContent()).setRepacketId(entity.getData().getT_id()).setRepacketType(LyRedpacketContents.Open_Can).setUserId(entity.getData().getFuser().getUser_id()).setUserName(entity.getData().getFuser().getUser_nickname()).setUserColorfulNickname(entity.getData().getFuser().getUser_colorful_nickname()).setUserAvater(entity.getData().getFuser().getUser_avatar()).setUserSex(entity.getData().getFuser().getUser_gender()).setUserRichLv(entity.getData().getFuser().getUser_rich_level()).setUserType(entity.getData().getUser_role_flg()).setUserShowNew(entity.getData().getFuser().getUserShowNew()).setGuardType(entity.getData().getUser_radio_guard_top_flg()).setUserNumber(entity.getData().getFuser().getUser_number()).setUserCharmLv(entity.getData().getFuser().getUser_charm_level()).setUserNobilitySource(entity.getData().getFuser().getUser_nobility_source()).setUser_agent_category(entity.getData().getFuser().getUser_agent_category()).build(), null);
            }
            mRoomBean.getRed_envelope().setDataCount(mRoomBean.getRed_envelope().getDataCount() + 1);
            if (mRedpacketBean == null)
                mRedpacketBean = new HnEnterRoomRedpacketBean.DataBean();
            if (!mRedpacketBean.havaRedpacket() || currentCountdownTime > Integer.parseInt(entity.getData().getStart_time()) * 1000) {
                mRedpacketBean.setRoom_id(entity.getData().getRoom_id());
                mRedpacketBean.setContent(entity.getData().getContent());
                mRedpacketBean.setDuraiont_time(entity.getData().getStart_time());
                mRedpacketBean.setGet_type(entity.getData().getGet_type());
                mRedpacketBean.setUser_id(entity.getData().getFuser().getUser_id());
                mRedpacketBean.setUser_avatar(entity.getData().getFuser().getUser_avatar());
                mRedpacketBean.setUser_nickname(entity.getData().getFuser().getUser_nickname());
                mRedpacketBean.setT_id(entity.getData().getT_id());
                setRedpacketData(mRedpacketBean);
            } else {
                mTvRedpacketNum.setText(mRoomBean.getRed_envelope().getRecpacketCount());
            }
        }
    }


    //#############################################   ########################################################
    private TransformersTip mRecommendRoomPop;
    private long mRecommendRoomTime = 0;


    private synchronized void showRecommendRoomPop(View view, boolean isLeft) {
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
        }, mBannerRecommRoomData).setOnItemClickListener(position -> {
            if (getActivity() == null || position >= mBannerRecommRoomData.size()) return;
            if (!TextUtils.isEmpty(mRoomId) && !mRoomId.equals(mBannerRecommRoomData.get(position).getRoom_id())) {
                HnRoomEnterActivity.luncher(mActivity, mBannerRecommRoomData.get(position).getRoom_id(), false, "", "");
            }
        });
    }

    private void getRecommendRoomUserId(String streamID) {
        if (!isVisibleToUser) return;
        if (mRoomBean != null && "Y".equals(mRoomBean.getTop_recommend_room_flg()) && System.currentTimeMillis() - mRecommendRoomTime > 30000) {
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
        OkGo.<HnRecommendRoomModel>post(NetConstant.setHttpUrl(HnUrl.USER_ORGANIZATION_USER_ROOM_LIST)).params(map).isMultipart(true).execute(new JsonCallback<HnRecommendRoomModel>() {
            @Override
            public void onRequestSuccess(HnRecommendRoomModel model, String response) {
                if (getActivity() == null || model.getD() == null || model.getD().getList() == null || model.getD().getList().size() == 0)
                    return;
                if (mBannerRecommRoomData == null) mBannerRecommRoomData = new ArrayList<>();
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

    public void showFreeGiftHotPop(HnRoomImMsgEntity.DataBean entity) {
        dismissFreeGiftHotTip();
        mHandler.removeMessages(FREE_GIFT_RANK_HOT_RESULT);
        mFreeGiftHotPop = new TransformersTip(tvRoomHotValue, R.layout.pop_free_gift_hot) {
            private HnSkinTextView mTvRankState;

            @Override
            protected void initView(View contentView) {
                ((TextView) contentView.findViewById(R.id.mTvRank)).setText("获得名次：" + entity.getRank_index());
                ((TextView) contentView.findViewById(R.id.mTvHot)).setText("总热度：" + entity.getHot_value());
                mTvRankState = contentView.findViewById(R.id.mTvRankState);
                if (entity.getChange_number() > 0) {
                    mTvRankState.setTextColor(0xFFFF6B64);
                    mTvRankState.setRightDrawable(R.drawable.icon_free_gift_rank_up);
                } else if (entity.getChange_number() == 0) {
                    mTvRankState.setTextColor(ContextCompat.getColor(mActivity, R.color.comm_text_color_black_s));
                    mTvRankState.setRightDrawable(R.drawable.icon_free_gift_rank_balance);
                } else if (entity.getChange_number() < 0) {
                    mTvRankState.setTextColor(0xFF29EB80);
                    mTvRankState.setRightDrawable(R.drawable.icon_free_gift_rank_down);
                }

            }
        }.setBgColor(Color.parseColor("#00000000"))
//                .setShadowColor(Color.parseColor("#33000000")) // 设置阴影色
                .setArrowHeightDp(0) // 设置箭头高度
                .setRadiusDp(0) // 设置浮窗圆角半径
                .setTipGravity(TipGravity.TO_BOTTOM_ALIGN_END) // 设置浮窗相对于锚点控件展示的位置
                .setTipOffsetXDp(20) // 设置浮窗在 x 轴的偏移量
                .setTipOffsetYDp(10) // 设置浮窗在 y 轴的偏移量
                .setArrowOffsetXDp(-16) // 设置箭头在 x 轴的偏移量
                .setArrowOffsetYDp(0) // 设置箭头在 y 轴的偏移量
                .setArrowGravity(ArrowGravity.TO_BOTTOM_ALIGN_END) // 设置浮窗相对于锚点控件展示的位置
                .setShadowSizeDp(0) // 设置阴影宽度
                .setBackgroundDimEnabled(false) // 设置是否允许浮窗的背景变暗
                .setDismissOnTouchOutside(true) // 设置点击浮窗外部时是否自动关闭浮窗
                .show(); // 显示浮窗

        mHandler.sendEmptyMessageDelayed(FREE_GIFT_RANK_HOT_RESULT, 3500);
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
                .setTipGravity(loction == 0 ? TipGravity.TO_TOP_CENTER : (loction == -1 ? TipGravity.TO_TOP_ALIGN_START : TipGravity.TO_TOP_ALIGN_END)) // 设置浮窗相对于锚点控件展示的位置
                .setTipOffsetXDp(0) // 设置浮窗在 x 轴的偏移量
                .setTipOffsetYDp(loction == 0 ? -10 : 6) // 设置浮窗在 y 轴的偏移量
                .setArrowOffsetXDp(loction == 0 ? 0 : (loction == -1 ? 16 : -16)) // 设置箭头在 x 轴的偏移量
                .setArrowOffsetYDp(0) // 设置箭头在 y 轴的偏移量
                .setArrowGravity(loction == 0 ? TipGravity.TO_BOTTOM_CENTER : (loction == -1 ? TipGravity.TO_BOTTOM_ALIGN_START : TipGravity.TO_BOTTOM_ALIGN_END)) // 设置浮窗相对于锚点控件展示的位置
                .setShadowSizeDp(0) // 设置阴影宽度
                .setBackgroundDimEnabled(false) // 设置是否允许浮窗的背景变暗
                .setDismissOnTouchOutside(true) // 设置点击浮窗外部时是否自动关闭浮窗
                .show(); // 显示浮窗

        mHandler.sendEmptyMessageDelayed(INVITE_USER_DIALOG_DISMISS, 3000);

    }

    class HnBannerRankViewHolder implements MZViewHolder<String> {
        private LinearLayout mLl1;
        private TextView mTvFreeGiftRank;
        private HnPileView mRecyclerRank;
        private boolean isfirst = true;

        @Override
        public View createView(Context context) {
            // 返回页面布局文件
            View view = LayoutInflater.from(context).inflate(R.layout.room_banner_rank_viewholder, null);
            mLl1 = view.findViewById(R.id.mLl1);
            mTvFreeGiftRank = view.findViewById(R.id.mTvFreeGiftRank);
            mRecyclerRank = view.findViewById(R.id.mRecyclerRank);
            return view;
        }

        @Override
        public void onBind(Context context, int position, String aa) {
            // 数据绑定
            switch (position % 2) {
                case 0:
                    mLl1.setVisibility(View.VISIBLE);
                    mTvFreeGiftRank.setVisibility(View.GONE);
                    if (!TextUtils.isEmpty(mRoomBean.getWeek_rank_top_avatar()) && !mRoomBean.getWeek_rank_top_avatar().equals(mRecyclerRank.getData())) {
                        mRecyclerRank.setUrls(Arrays.asList(mRoomBean.getWeek_rank_top_avatar().split(",")));
                    } else if (!TextUtils.isEmpty(mRecyclerRank.getData())) {
                        mRecyclerRank.clearData();
                    } else if (isfirst) {
                        isfirst = false;
                        mRecyclerRank.clearData();
                    }
                    break;
                case 1:
                    mLl1.setVisibility(View.GONE);
                    mTvFreeGiftRank.setVisibility(View.VISIBLE);
                    mTvFreeGiftRank.setText(mRoomBean.getRoomHotInfoValue());
                    break;
            }
        }
    }

    private synchronized void showMagicalGif(boolean isHost) {
        if (getActivity() == null) return;
        String url;
        if (isHost) {
            if (mIvMicHostMagical == null || mHostMessage == null || TextUtils.isEmpty(mHostMessage.getUser_id()) || mHostMessage.getMagicalUrls().size() == 0 || View.VISIBLE == mIvMicHostMagical.getVisibility())
                return;
            url = mHostMessage.getMagicalUrls().get(0);
            if (mHostMessage.getMagicalUrls().size() > 0) {
                mHostMessage.getMagicalUrls().remove(0);
            }
        } else {
            if (mIvBossMicMagical == null || mBossMessage == null || TextUtils.isEmpty(mBossMessage.getUser_id()) || mBossMessage.getMagicalUrls().size() == 0 || View.VISIBLE == mIvBossMicMagical.getVisibility())
                return;
            url = mBossMessage.getMagicalUrls().get(0);
            if (mBossMessage.getMagicalUrls().size() > 0) {
                mBossMessage.getMagicalUrls().remove(0);
            }
        }
        if (TextUtils.isEmpty(url) || getActivity() == null) return;
        FrescoConfig.showGifOnce(isHost ? mIvMicHostMagical : mIvBossMicMagical, url, new FrescoGifListener() {
            @Override
            public void onStart() {

            }

            @Override
            public void onStop() {
                if (getActivity() == null) return;
                if (isHost) {
                    if (mIvMicHostMagical != null) mIvMicHostMagical.setVisibility(View.GONE);
                } else {
                    if (mIvBossMicMagical != null) mIvBossMicMagical.setVisibility(View.GONE);
                }

                if (isHost) {
                    if (mHostMessage == null || TextUtils.isEmpty(mHostMessage.getUser_id()) || mHostMessage.getMagicalUrls().size() == 0)
                        return;
                    showMagicalGif(isHost);
                } else {
                    if (mBossMessage == null || TextUtils.isEmpty(mBossMessage.getUser_id()) || mBossMessage.getMagicalUrls().size() == 0)
                        return;
                    showMagicalGif(isHost);
                }
            }
        });
    }

    private ArrayList<String> randomMic = new ArrayList<>();

    private String getRandomMicPos() {
        randomMic.clear();
        if (TtRoomConstans.ROOM_SMALL_CIRCLE.equals(mRoomBean.getRoom_category())) {
            for (int i = 0; i < 5; i++) {
                if (mRoomBean.getRoom_seat().get(i) == null) continue;
                if (!mRoomBean.getRoom_seat().get(i).haveUser()) {
                    if ("0".equals(mRoomBean.getRoom_seat().get(i).getRoom_seat_number())) {
                        continue;
                    }
                    if ("N".equals(mRoomBean.getRoom_seat().get(i).getRoom_seat_open_flg())) {
                        continue;
                    }
                    randomMic.add(mRoomBean.getRoom_seat().get(i).getRoom_seat_number());
                }
            }
        } else {
            for (int i = 0; i < mRoomBean.getRoom_seat().size(); i++) {
                if (mRoomBean.getRoom_seat().get(i) == null) continue;
                if (!mRoomBean.getRoom_seat().get(i).haveUser()) {
                    if (String.valueOf(TtRoomConstans.HOST_SEAT_NUMBER).equals(mRoomBean.getRoom_seat().get(i).getRoom_seat_number()))
                        continue;// || "8".equals(mRoomBean.getRoom_seat().get(i).getRoom_seat_number())
                    if ("N".equals(mRoomBean.getRoom_seat().get(i).getRoom_seat_open_flg())) {
                        continue;
                    }
                    if ("N".equals(mRoomBean.getRoom_seat().get(i).getRoom_seat_open_flg())) {
                        continue;
                    }
                    randomMic.add(mRoomBean.getRoom_seat().get(i).getRoom_seat_number());
                }
            }
        }

        HnLogUtils.e("所有麦位：", "randomMic：" + randomMic.toString());
        if (randomMic.size() <= 0) {
            return "-1";
        }
        int result = (int) (Math.random() * randomMic.size());
        HnLogUtils.e("随机生成麦位：", "result mic：" + randomMic.get(result));
        if (randomMic.get(result) == null) {
            return "-1";
        } else {
            return randomMic.get(result);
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
        }

        @Override
        public void onRemoteSoundLevelUpdate(HashMap<String, Float> soundLevels) {
            super.onRemoteSoundLevelUpdate(soundLevels);
            if (getActivity() == null || mActivity == null) return;
            int haveNum = 0;
            String pos = "-1";
            for (HashMap.Entry<String, Float> entry : soundLevels.entrySet()) {
                String streamId = entry.getKey();
//                HnLogUtils.e("onRemoteSoundLevelUpdate", "1111111111111111111111111111");
                if (TextUtils.isEmpty(streamId) || !streamId.startsWith(mRoomId + "_")) continue;
//                HnLogUtils.e("onRemoteSoundLevelUpdate", "1111122222222222222222222：" + entry.getValue());
                if (entry.getValue() >= 0.5) {
                    if (mHostMessage != null && (streamId.equals(mRoomId + "_" + mHostMessage.getUser_id()) || streamId.equals(mHostMessage.getUser_id()))) {
                        if (getMineSeatPosition() == 0) {
                            if (mPortraitAnimator != null && MINE_MIC_OPEN && mActivity.mActivityOnResume)
                                mPortraitAnimator.startAnimation();
                        } else {
                            if (mPortraitAnimator != null && mActivity.mActivityOnResume)
                                mPortraitAnimator.startAnimation();
                        }
                        continue;
                    } else if (mBossMessage != null && (streamId.equals(mRoomId + "_" + mBossMessage.getUser_id()) || streamId.equals(mBossMessage.getUser_id()))) {
                        if (getMineSeatPosition() == TtRoomConstans.BOSS_SEAT_NUMBER) {
                            if (mPortraitBossAnimator != null && MINE_MIC_OPEN && mActivity.mActivityOnResume)
                                mPortraitBossAnimator.startAnimation();
                        } else {
                            if (mPortraitBossAnimator != null && mActivity.mActivityOnResume)
                                mPortraitBossAnimator.startAnimation();
                        }
                        continue;
                    } else {
                        if (haveNum < 2) {
                            pos = streamId;
                        }
                        haveNum++;
                        setAudioVolumeItemState(streamId);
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
                if (mHostMessage != null && mMyStreamId.equals(mRoomId + "_" + mHostMessage.getUser_id()) || mMyStreamId.equals(mHostMessage.getUser_id())) {
                    if (getMineSeatPosition() == 0) {
                        if (mPortraitAnimator != null && mActivity.mActivityOnResume && MINE_MIC_OPEN)
                            mPortraitAnimator.startAnimation();
                    } else {
                        if (mPortraitAnimator != null && mActivity.mActivityOnResume)
                            mPortraitAnimator.startAnimation();
                    }
                } else if (mBossMessage != null && (mMyStreamId.equals(mRoomId + "_" + mBossMessage.getUser_id()) || mMyStreamId.equals(mBossMessage.getUser_id()))) {
                    if (getMineSeatPosition() == TtRoomConstans.BOSS_SEAT_NUMBER) {
                        if (mPortraitBossAnimator != null && mActivity.mActivityOnResume && MINE_MIC_OPEN)
                            mPortraitBossAnimator.startAnimation();
                    } else {
                        if (mPortraitBossAnimator != null && mActivity.mActivityOnResume)
                            mPortraitBossAnimator.startAnimation();
                    }
                } else {
                    setAudioVolumeItemState(mMyStreamId);
                }
        }

        @Override
        public void onRoomStreamUpdate(String roomID, ZegoUpdateType updateType, ArrayList<ZegoStream> streamList, JSONObject extendedData) {
            super.onRoomStreamUpdate(roomID, updateType, streamList, extendedData);
            handleSudGameStreamUpdate(roomID, updateType, streamList);
        }


        @Override
        public void onPublisherStateUpdate(String streamID, ZegoPublisherState state, int errorCode, JSONObject extendedData) {
            super.onPublisherStateUpdate(streamID, state, errorCode, extendedData);
            if (TtZegoInit.isSudAudioStream(streamID)) {
                HnLogUtils.d("QuickStartGame", "sud game publisher state streamId ==>> " + streamID + ", state ==>> " + state + ", errorCode ==>> " + errorCode);
                if (errorCode != 0) {
                    mSudAudioDisabled = true;
                    mSudGameVoicePublishing = false;
                    TtZegoInit.getInstance().stopPublishingSudGameStream();
                    stopSudAudioPush(false);
                }
                return;
            }
            if (0 == errorCode) {
                mRestartPublishStreamNum = 0;
            } else if (1000002 == errorCode) {

                TtZegoInit.getInstance().setLoginRoom(mRoomId, mRoomBean.getRoom_sound_effect_level());
            } else {
                if (mRestartPublishStreamNum > 3) {
                    mRestartPublishStreamNum = 0;
                    HnToastUtils.showToastShort("上麦失败，请联系客服：" + errorCode);
                    mRoomBiz.setLeaveMicSeat(mRoomId, -1);
                } else {
                    mRestartPublishStreamNum++;
                }
            }
        }

        @Override
        public void onPublisherCapturedAudioFirstFrame() {
            super.onPublisherCapturedAudioFirstFrame();
            if (mSudGameVoicePublishing) {
                HnLogUtils.d("QuickStartGame", "sud game publisher captured audio first frame");
            }
        }

        @Override
        public void onPlayerStateUpdate(String streamID, ZegoPlayerState state, int errorCode, JSONObject extendedData) {
            super.onPlayerStateUpdate(streamID, state, errorCode, extendedData);
            if (TtZegoInit.isSudGameStream(streamID)) {
                HnLogUtils.d("QuickStartGame", "sud game player state streamId ==>> " + streamID + ", state ==>> " + state + ", errorCode ==>> " + errorCode);
            }
        }

        @Override
        public void onPlayerRecvAudioFirstFrame(String streamID) {
            super.onPlayerRecvAudioFirstFrame(streamID);
            if (TtZegoInit.isSudGameStream(streamID)) {
                HnLogUtils.d("QuickStartGame", "sud game player recv audio first frame streamId ==>> " + streamID);
            }
        }
    };

    private void setAudioVolumeItemState(String streamId) {
        List<HnMicSeatVacancy> mMicData = getMicSeatUserData();
        inter:
        for (int j = 0; j < mMicData.size(); j++) {
            if (mMicData.get(j) == null || mMicData.get(j).getSeat() == null || "0".equals(mMicData.get(j).getSeat().getUser_id())) {
                continue;
            } else if (streamId.equals(mRoomId + "_" + mMicData.get(j).getSeat().getUser_id()) || streamId.equals(mMicData.get(j).getSeat().getUser_id())) {
                if (mSeatFragment != null && mActivity.mActivityOnResume)
                    mSeatFragment.startAnimations(j);
                break inter;
            }
        }
    }

    private void showFirstEnterRoomDialog(String gift_logo, String gift_name, String gift_num) {
        HnRoomFirstCardDialog.newInstance(gift_logo, gift_name, gift_num).setListener(new HnRoomFirstCardDialog.OnUseListener() {
            @Override
            public void onUse() {
                if (getActivity() == null) return;
                ((HnRoomActivity) getActivity()).showGiftDialog(mFreeGiftPacketPopShow, true);
                mFreeGiftPacketPopShow = false;
            }

            @Override
            public void dismiss() {
//                        hnNewUserRewardModel = null;
            }
        }).show(getChildFragmentManager(), "");
    }

    public void initHostBgSvga() {
        if (mRoomBean == null) return;
        if (TtRoomConstans.ROOM_CATE_ORDER.equals(mRoomBean.getRoom_category())) return;
        if (!TextUtils.isEmpty(mRoomBean.getHost_seat_effects_source())) {
            passCacheLoad(TYPE_CACHE_HOST_WEAR, mRoomBean.getHost_seat_effects_source(), mRoomBean.getHost_seat_effects_source(), null);
        } else {
            if (mSVGARoomHostBg != null) {
                mSVGARoomHostBg.clear();
                mSVGARoomHostBg.setVisibility(View.INVISIBLE);
            }
        }
    }

    public static final int TYPE_CACHE_HOST_WEAR = 100;//主持装饰
    public static final int TYPE_CACHE_HOST_SPEAK = 200;//主持光波

    public interface OnCacheLoadCallBack {
        void callback(SVGAVideoEntity svgaVideoEntity);

    }

    //通过缓存加载svga
    public void passCacheLoad(int type, String id, String url, OnCacheLoadCallBack callBack) {
        SVGALoadUtilKt.loadSVGAWithCache(type == TYPE_CACHE_HOST_SPEAK ? mSVGASpeak : mSVGARoomHostBg, url, new Function1<SVGAVideoEntity, Unit>() {
            @Override
            public Unit invoke(SVGAVideoEntity videoItem) {
                switch (type) {
                    case TYPE_CACHE_HOST_WEAR:
                        if (mSVGARoomHostBg != null) {
                            mSVGARoomHostBg.setVisibility(View.VISIBLE);
                            mSVGARoomHostBg.setVideoItem(videoItem);
                            mSVGARoomHostBg.startAnimation();
                        }
                        break;
                    case TYPE_CACHE_HOST_SPEAK:
                        if (callBack != null) {
                            callBack.callback(videoItem);
                        }
                        break;
                }
                return null;
            }
        }, () -> null);
    }

    public void updateHostBgSvga(String url) {
        if (mRoomBean == null || mSVGARoomHostBg == null) return;
        mRoomBean.setHost_seat_effects_source(url);
        if (TextUtils.isEmpty(url)) {
            mSVGARoomHostBg.clear();
            mSVGARoomHostBg.setVisibility(View.INVISIBLE);
        } else {
            initHostBgSvga();
        }
    }

    //自带背景
    public void updateHostBgSvga(String img, String svgaImg, String hostSeatUrl) {
        if (mRoomBean == null || mSVGARoomHostBg == null) return;
        mRoomBean.setHost_seat_effects_source(hostSeatUrl);
        if (TextUtils.isEmpty(hostSeatUrl)) {
            mSVGARoomHostBg.clear();
            mSVGARoomHostBg.setVisibility(View.INVISIBLE);
        } else {
            initHostBgSvga();
        }
        mRoomBean.setRoom_background_img(img);
        mRoomBean.setRoom_background_source(svgaImg);
        ((HnRoomActivity) mActivity).updateRoomBg(img, svgaImg);
        ((HnRoomActivity) mActivity).setRoomBg(mRoomBean.getRoom_category(), mRoomBean.getRoom_background());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void roomMsgForbiddenAdd(RoomMsgSendModel model) {
        if (model == null || model.getBean() == null) {
            return;
        }
        addPublicChatData(model.getBean());
    }

    //    @Subscribe(threadMode = ThreadMode.MAIN)
//    public void onForestBossNotice(ForestBossNotice model) {
//        ForestBossNotice.DataBean bean = model.getData();
//        if (bean != null && HnAppConfigUtil.isCanChowPublicSuper()) {
//            HnRoomPublicChatBean newMsg = new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_ROOM_FOREST_BOSS).setContent(bean.getMsg()).build();
//            addPublicChatData(newMsg);
//        }
//    }

    //    @Subscribe(threadMode = ThreadMode.MAIN)
//    public void onForestGiftNotice(ForestGiftNotice model) {
//        ForestGiftNotice.DataBean bean = model.getData();
////        if (bean != null) {
////            addNotifyAnim(new HnRoomNotifyBean(HnRoomNotifyBean.Notify_Forest, bean.getUser_nickname(), bean.getGift_name(), bean.getGift_logo(), bean.getGift_number()));
////        }
//
//        if (bean != null && HnAppConfigUtil.isCanChowPublicSuper()) {
//            HnRoomPublicChatBean newMsg = new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_ROOM_FOREST_GIFT).setUserName(bean.getUser_nickname()).setGiftName(bean.getGift_name()).setGiftNumber(bean.getGift_number()).build();
//            addPublicChatData(newMsg);
//        }
//    }

//    public void onSpaceTravelGiftNotice(SpaceTravelGiftNotice model) {
//        SpaceTravelGiftNotice.DataBean bean = model.getData();
//        if (bean == null) return;
//
//        ArrayList<HnRoomImGiftMsgEntity.DataBean.GiftBean> giftBeans = new ArrayList<>();
//        List<SpaceTravelGiftNotice.GiftBean> giftInfo = bean.getGift_info();
//        if (giftInfo != null && !giftInfo.isEmpty()) {
//            for (SpaceTravelGiftNotice.GiftBean giftItem : giftInfo) {
//                HnRoomImGiftMsgEntity.DataBean.GiftBean gift = new HnRoomImGiftMsgEntity.DataBean.GiftBean();
//                gift.setGift_name(giftItem.getName());
//                gift.setGift_number(giftItem.getNum());
//                gift.setGift_coin(giftItem.getPrice());
//                giftBeans.add(gift);
//            }
//        }
//
//        addNotifyAnim(new HnRoomNotifyBean(HnRoomNotifyBean.Notify_SpaceTravel, bean.getUser_nickname(), bean.getGame_name(), giftBeans));
//
//        if (HnAppConfigUtil.isCanChowPublicSuper()) {
//            HnRoomPublicChatBean newMsg = new HnRoomPublicChatBean.Builder().setItemType(HnRoomPublicChatBean.MSG_ROOM_SPACE_TRAVEL_GIFT).setUserName(bean.getUser_nickname()).setContent(bean.getGame_name()).setGiftList(giftBeans).build();
//            addPublicChatData(newMsg);
//        }
//    }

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
