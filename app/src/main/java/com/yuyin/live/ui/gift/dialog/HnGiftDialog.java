package com.yuyin.live.ui.gift.dialog;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.ViewPager;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.Editable;
import android.text.InputType;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.view.animation.ScaleAnimation;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.example.redpacketlibrary.activity.LyRedpackSendPriActivity;
import com.example.redpacketlibrary.activity.LyRedpacketSendActivity;
import com.google.gson.Gson;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.dialog.TxBaseDialogCallBack;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.livedatabus.BusConstant;
import com.hn.library.livedatabus.LiveDataBus;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.network.HnNetworkUtils;
import com.hn.library.progressbar.progress.MagicProgressCircle;
import com.hn.library.recycler.HnGridLayoutManager;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.tab.SlidingTabLayout;
import com.hn.library.tab.listener.OnTabSelectListener;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.view.edit.HnSkinTextView;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.bean.FuserBean;
import com.reslibrarytwo.bean.HnGiftDownBean;
import com.reslibrarytwo.bean.HnGiftSendSucceccBean;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.event.HnGiftEvent;
import com.reslibrarytwo.model.HnFansGroupUserLevelModel;
import com.reslibrarytwo.model.HnGiftBackpackModel;
import com.reslibrarytwo.model.HnGiftListModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnFansGroupBiz;
import com.yuyin.live.ui.account.activity.HnMyDotActivity;
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.gift.HnBlindBoxV2Biz;
import com.yuyin.live.ui.gift.HnGiftBiz;
import com.yuyin.live.ui.gift.fragment.HnGiftPagerFragment;
import com.yuyin.live.ui.gift.HnGiftWallEvent;
import com.yuyin.live.ui.gift.HnOnSendGiftListener;
import com.yuyin.live.ui.gift.HnSendGiftModel;
import com.yuyin.live.ui.gift.model.HnBlindBoxV2DetailModel;
import com.yuyin.live.ui.gift.model.HnBlindBoxV2DrawModel;
import com.yuyin.live.ui.gift.model.HnBlindBoxV2Stage;
import com.yuyin.live.ui.user.activity.HnMineSignAndTaskActivity;
import com.yuyin.live.ui.gift.adapter.HnMicPersonAdapter;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.ui.gift.adapter.HnGiftBackpackAdapter;
import com.yuyin.live.ui.gift.adapter.HnRecyclerIndicatorAdapter;
import com.yuyin.live.ui.relationship.HnRelationShipSelectDialog;
import com.yuyin.live.room.adapter.HnRoomMicGiftAdapter;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;
import com.yuyin.live.utils.MyCountDownTimer;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;


/**
 * 类描述：礼物弹窗
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnGiftDialog extends AppCompatDialogFragment implements BaseRequestStateListener {

    private static final long GIFT_CACHE_TTL_MS = 10 * 60 * 1000L;
    private static final String GIFT_CACHE_TIME_SUFFIX = "_time";

    //礼物缓存

    private final int TIMER_LONG = 2000;
    private final int TIMER_INTERVAL = 10;

    public static final String SendRoomUser = "SendRoomUser";
    public static final String SendRoomMic = "SendRoomMic";
    public static final String SendUser = "SendUser";
    public static final String SendUserCommunity = "SendUserCommunity";

    public static final String RedpacketId = "-100";

    // 'gift(礼物）', 'red_envelope(红包)', 'treasure(宝箱)'
    public static final String GIFT_Gift = "gift";
    public static final String GIFT_Redpacket = "red_envelope";
    public static final String GIFT_Treasure = "treasure";
    public static final String GIFT_BlindBoxV2 = "blind_box_v2";
    public static final String GIFT_Wall = "wall";
    public static final String GIFT_Title = "title";

    @BindView(R.id.tvMicAll)
    TextView tvMicAll;
    @BindView(R.id.mRecyclerMic)
    RecyclerView mRecyclerMic;
    @BindView(R.id.mSlidTab)
    SlidingTabLayout mSlidTab;
    @BindView(R.id.mViewPager)
    ViewPager mViewPager;
    @BindView(R.id.mTvCoin)
    HnSkinTextView mTvCoin;
    @BindView(R.id.mTvToRecharge)
    TextView mTvToRecharge;
    @BindView(R.id.mTvSend)
    TextView mTvSend;
    @BindView(R.id.mTvSendNum)
    TextView mTvSendNum;
    @BindView(R.id.mLlPer)
    LinearLayout mLlPer;
    @BindView(R.id.mRlMic)
    RelativeLayout mRlMic;
    @BindView(R.id.mLlUser)
    LinearLayout mLlUser;
    @BindView(R.id.mIvUserHead)
    FrescoImageView mIvUserHead;
    @BindView(R.id.mTvUserName)
    TextView mTvUserName;
    @BindView(R.id.mTvToSendAll)
    TextView mTvToSendAll;


    @BindView(R.id.mTvBackpack)
    TextView mTvBackpack;
    @BindView(R.id.mRecyclerBackpack)
    RecyclerView mRecyclerBackpack;
    @BindView(R.id.mRecyclerBackpackIndicator)
    RecyclerView mRecyclerBackpackIndicator;
    @BindView(R.id.mLoadingLayout)
    HnLoadingLayout mLoadingLayout;
    @BindView(R.id.mTvBackpackTotalValue)
    TextView mTvBackpackTotalValue;


    @BindView(R.id.mLlDoubleHit)
    RelativeLayout mLlDoubleHit;
    @BindView(R.id.mProgressCircle)
    MagicProgressCircle mProgressCircle;

    @BindView(R.id.mRlTop)
    RelativeLayout mRlTop;
    @BindView(R.id.mTvToScrawl)
    TextView mTvToScrawl;
    @BindView(R.id.mTvDoubleHit)
    TextView mTvDoubleHit;

    @BindView(R.id.rlHintRoot)
    RelativeLayout rlHintRoot;
    @BindView(R.id.tvQuestion)
    TextView tvQuestion;
    @BindView(R.id.fivGiftLogo)
    FrescoImageView fivGiftLogo;
    @BindView(R.id.tvHintText)
    TextView tvHintText;
    @BindView(R.id.mIvSelectNum)
    ImageView mIvSelectNum;
    @BindView(R.id.mLlSendNum)
    LinearLayout mLlSendNum;
    @BindView(R.id.mRlSendRoot)
    RelativeLayout mRlSendRoot;
    @BindView(R.id.rlMicRoot)
    RelativeLayout rlMicRoot;
    @BindView(R.id.mProgressLoading)
    ProgressBar mProgressLoading;
    @BindView(R.id.rlBlindBoxV2HintRoot)
    RelativeLayout mBlindBoxV2HintRoot;
    @BindView(R.id.tvBlindBoxV2HintTitle)
    TextView mTvBlindBoxV2HintTitle;
    @BindView(R.id.fivBlindBoxV2HintRewardLogo)
    FrescoImageView mFivBlindBoxV2HintRewardLogo;
    @BindView(R.id.tvBlindBoxV2HintRewardValue)
    TextView mTvBlindBoxV2HintRewardValue;
    @BindView(R.id.ivBlindBoxV2HintDiamond)
    ImageView mIvBlindBoxV2HintDiamond;
    @BindView(R.id.tvBlindBoxV2HintSubtitle)
    TextView mTvBlindBoxV2HintSubtitle;
    @BindView(R.id.ivBlindBoxV2Detail)
    ImageView mIvBlindBoxV2Detail;
    @BindView(R.id.pbBlindBoxV2Progress)
    ProgressBar mPbBlindBoxV2Progress;
    @BindView(R.id.tvBlindBoxV2ProgressValue)
    TextView mTvBlindBoxV2ProgressValue;
    @BindView(R.id.llBlindBoxV2Progress)
    LinearLayout mBlindBoxV2ProgressRoot;

    private ScaleAnimation mDoubleAnim;
    private BaseActivity mActivity;
    private String mRoomOrPostId, mUserId, mUserName, mUserAvater, mRedpacketFlg = "N";
    private HnGiftSendNumPopWindow mNumPopWindow;
    private long mSendNum = 1;//送出礼物数量
    private int mSendUserNum = 1;//送礼人数
    private int mDoubleHitNum = 1;//连击次数
    private List<HnTabCateBean> mTitles = new ArrayList<>();
    private List<HnGiftPagerFragment> mFragments = new ArrayList<>();
    private List<String> mSelectUserId = new ArrayList<>();

    private ArrayList<TtEnterRoomMessageModel.DBean.RoomSeatBean> mMicData = new ArrayList<>();
    private HnRoomMicGiftAdapter mMicAdapter;

    private HnGiftBiz mGiftBiz;
    private HnBlindBoxV2Biz mBlindBoxV2Biz;
    private boolean mSelectAllMic = false;
    private boolean mGetServerData = false;
    private boolean mPublicChat = false;//公聊大厅送礼
    private boolean mInRoom = false;//是否在房间
    private boolean isShowGuide = false;
    private HnGiftEvent mSelectGift;//选中的礼物
    private String mBlindBoxV2RequestId;
    private String mBlindBoxV2PendingGiftId;
    private String mBlindBoxV2PendingConfigId;
    private String mBlindBoxV2RoomId;
    private String mBlindBoxV2PendingSendType;
    private List<HnBlindBoxV2Biz.Recipient> mBlindBoxV2Recipients;
    private String mBlindBoxV2RuleUrl, mBlindBoxV2RuleImageUrl;
    private HnBlindBoxV2Stage mBlindBoxV2Stage;
    private boolean mBlindBoxV2DetailLoaded;
    private String mSendType = SendUser;

    private TimeCount mTimeCount;
    private Unbinder mUnbinder;

    private boolean haveFansGroup;
    private String mFansLevel;
    private HnFansGroupBiz mFansGroupBiz;
    private int mFansTabPos = -1;
    private String mHiddenGiftId;


    private HnRecyclerIndicatorAdapter mIndicatorAdapter;
    private List<String> mIndicatorList = new ArrayList<>();
    private boolean mNeedIndicator = false;
    private HnGridLayoutManager mBackpackManager;
    private HnGiftBackpackAdapter mBackpackAdapter;
    private List<HnGiftBackpackModel.DBean.ListBean> mBackpackPageLists = new ArrayList<>();

    public static HnGiftDialog newInstance(String roomOrPostId, String userId, String name, String avater,
                                           ArrayList<TtEnterRoomMessageModel.DBean.RoomSeatBean> mAllMicUserData, String sendType,
                                           boolean publicChat) {
        HnGiftDialog sDialog = new HnGiftDialog();
        Bundle bundle = new Bundle();
        bundle.putString("roomOrPostId", roomOrPostId);
        bundle.putString("userId", userId);
        bundle.putString("name", name);
        bundle.putString("avater", avater);
        bundle.putString("sendType", sendType);
        bundle.putBoolean("publicChat", publicChat);
        bundle.putBoolean("inRoom", false);
        bundle.putParcelableArrayList("micSeat", mAllMicUserData);
        sDialog.setArguments(bundle);

        return sDialog;
    }

    public static HnGiftDialog newInstance(String roomOrPostId, String userId, String name, String avater,
                                           ArrayList<TtEnterRoomMessageModel.DBean.RoomSeatBean> mAllMicUserData, String sendType,
                                           boolean publicChat, boolean inRoom, String redpacketFlg, boolean mFreeGiftPacketPopShow) {
        HnGiftDialog sDialog = new HnGiftDialog();
        Bundle bundle = new Bundle();
        bundle.putString("roomOrPostId", roomOrPostId);
        bundle.putString("userId", userId);
        bundle.putString("name", name);
        bundle.putString("avater", avater);
        bundle.putString("sendType", sendType);
        bundle.putString("redpacketFlg", redpacketFlg);
        bundle.putBoolean("publicChat", publicChat);
        bundle.putBoolean("inRoom", inRoom);
        bundle.putBoolean("mFreeGiftPacketPopShow", mFreeGiftPacketPopShow);
        bundle.putParcelableArrayList("micSeat", mAllMicUserData);
        sDialog.setArguments(bundle);

        return sDialog;
    }

    public static HnGiftDialog newInstance(String roomOrPostId, String userId, String name, String avater,
                                           ArrayList<TtEnterRoomMessageModel.DBean.RoomSeatBean> mAllMicUserData, String sendType,
                                           boolean publicChat, boolean inRoom,
                                           String redpacketFlg, boolean mFreeGiftPacketPopShow, boolean isShowGuide) {
        HnGiftDialog sDialog = new HnGiftDialog();
        Bundle bundle = new Bundle();
        bundle.putString("roomOrPostId", roomOrPostId);
        bundle.putString("userId", userId);
        bundle.putString("name", name);
        bundle.putString("avater", avater);
        bundle.putString("sendType", sendType);
        bundle.putString("redpacketFlg", redpacketFlg);
        bundle.putBoolean("publicChat", publicChat);
        bundle.putBoolean("inRoom", inRoom);
        bundle.putBoolean("isShowGuide", isShowGuide);
        bundle.putBoolean("mFreeGiftPacketPopShow", mFreeGiftPacketPopShow);
        bundle.putParcelableArrayList("micSeat", mAllMicUserData);
        sDialog.setArguments(bundle);

        return sDialog;
    }

    public HnGiftDialog setHiddenGiftId(String hiddenGiftId) {
        mHiddenGiftId = hiddenGiftId;
        Bundle bundle = getArguments();
        if (bundle != null) {
            bundle.putString("hiddenGiftId", hiddenGiftId);
        }
        return this;
    }

    //https://blog.csdn.net/zengchao2013/article/details/80105448

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        setStyle(DialogFragment.STYLE_NO_TITLE, R.style.BottomDialogTranslucent);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public void onDestroy() {
        if (mBlindBoxV2Biz != null) mBlindBoxV2Biz.cancel();
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mUnbinder != null) mUnbinder.unbind();
    }

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        getDialog().setCanceledOnTouchOutside(true);
        View view = inflater.inflate(R.layout.dialog_gift, container);
        mUnbinder = ButterKnife.bind(this, view);
        mGiftBiz = new HnGiftBiz(mActivity);
        mGiftBiz.setListener(this);
        mBlindBoxV2Biz = new HnBlindBoxV2Biz(this);
        mFansGroupBiz = new HnFansGroupBiz(mActivity);
        mFansGroupBiz.setListener(this);

        mRoomOrPostId = getArguments().getString("roomOrPostId");
        mUserId = getArguments().getString("userId");
        mUserName = getArguments().getString("name");
        mUserAvater = getArguments().getString("avater");
        mSendType = getArguments().getString("sendType");
        mRedpacketFlg = getArguments().getString("redpacketFlg");
        mPublicChat = getArguments().getBoolean("publicChat", false);
        isShowGuide = getArguments().getBoolean("isShowGuide", false);
        mInRoom = getArguments().getBoolean("inRoom", false);
        mHiddenGiftId = getArguments().getString("hiddenGiftId", mHiddenGiftId);
        if (TextUtils.isEmpty(mRedpacketFlg)) {
            mRedpacketFlg = "N";
        }
        clearCacheData();

        return view;
    }

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        mRlTop.setBackgroundColor(0x00000000);
        mTvToScrawl.setVisibility(View.GONE);
        mTvBackpack.setSelected(false);
        mTvSend.setSelected(true);
        mLoadingLayout.setEmptyText("背包暂时没有礼物哦~");
        mIvBlindBoxV2Detail.setOnClickListener(v -> openBlindBoxV2Detail());

//        if (Hawk.contains(HnConstants.Setting.Gift_Num_Select_Save)) {
//            mSendNum = Hawk.get(HnConstants.Setting.Gift_Num_Select_Save, 1);
//        }

        if (SendRoomMic.equals(mSendType)) {
            if (getArguments().getParcelableArrayList("micSeat") != null)
                mMicData.addAll(getArguments().getParcelableArrayList("micSeat"));

//            if (mMicData.size() > 0 && "0".equals(mMicData.get(0).getRoom_seat_number())) {
////
//                if (mMicData.size() == 1) {
//                    mMicData.get(0).setCheck(true);
//                    mSelectAllMic = true;
//                    mViewSelect.setVisibility(mSelectAllMic ? View.VISIBLE : View.GONE);
//                }
//            } else {
            mSendUserNum = 0;
//            }
            mRlMic.setVisibility(View.VISIBLE);
            mLlUser.setVisibility(View.GONE);
            haveFansGroup = false;
            initAdapterMic();
        } else {
            mRlMic.setVisibility(View.GONE);
            mLlUser.setVisibility(View.VISIBLE);
            haveFansGroup = true;
            mTvUserName.setText(mUserName);
            FrescoExtKt.setControllerDefUrlNoPlace(mIvUserHead, mUserAvater);
        }
        setUserCoin(isCoinGift() ? HnUserControl.getInstance().getUserCoin() : HnUserControl.getInstance().getUserScore());

        if (mTvSendNum != null){
            mTvSendNum.setText(String.valueOf(mSendNum));
            mTvSendNum.setInputType(InputType.TYPE_NULL);
        }

        boolean useGiftListCache = canUseGiftListCache();
        recordGiftListCacheScene();
        HnGiftListModel.DBean bean = useGiftListCache ? Hawk.get(getGiftListCacheKey()) : null;

        if (bean == null || bean.getGift() == null || bean.getGift().isEmpty()) {
            mGetServerData = true;
            mGiftBiz.getGiftIndex(mInRoom, mRoomOrPostId,false);
        } else {
            mGetServerData = false;
            initTab(bean.getGift());
            mGiftBiz.getGiftIndex(mInRoom, mRoomOrPostId,false);
        }

        initBackpackAdapter();
        mSlidTab.setOnTabSelectListener(new OnTabSelectListener() {
            @Override
            public void onTabSelect(int position) {
                dismissWallPop();
                mTvBackpack.setSelected(false);
                changeShowBackpack(false);
                if (mSelectGift != null && mSelectGift.isBackpack()) {
                    if (mBackpackAdapter != null)
                        mBackpackAdapter.clearSelected(mSelectGift.getGiftId());
                    mSelectGift = null;
                }
                if (View.VISIBLE != mViewPager.getVisibility()) {
                    mSlidTab.setCurrentTab(position);
                    mSlidTab.setTextSelectColor(ContextCompat.getColor(mActivity, R.color.gift_dialog_yellow));
                    mSlidTab.setIndicatorColor(ContextCompat.getColor(mActivity, R.color.gift_dialog_yellow));
                    mViewPager.setVisibility(View.VISIBLE);
                    mLoadingLayout.setVisibility(View.GONE);

                }
                setUserCoin(isCoinGift() ? HnUserControl.getInstance().getUserCoin() : HnUserControl.getInstance().getUserScore());
            }

            @Override
            public void onTabReselect(int position) {
                mTvBackpack.setSelected(false);
                changeShowBackpack(false);
                if (mSelectGift != null && mSelectGift.isBackpack()) {
                    if (mBackpackAdapter != null)
                        mBackpackAdapter.clearSelected(mSelectGift.getGiftId());
                    mSelectGift = null;
                }
                if (View.VISIBLE != mViewPager.getVisibility()) {
                    mSlidTab.setCurrentTab(position);
                    mSlidTab.setTextSelectColor(ContextCompat.getColor(mActivity, R.color.gift_dialog_yellow));
                    mSlidTab.setIndicatorColor(ContextCompat.getColor(mActivity, R.color.gift_dialog_yellow));
                    mViewPager.setVisibility(View.VISIBLE);
                    mLoadingLayout.setVisibility(View.GONE);

                }
                setUserCoin(isCoinGift() ? HnUserControl.getInstance().getUserCoin() : HnUserControl.getInstance().getUserScore());
            }
        });

        mViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int i, float v, int i1) {

            }

            @Override
            public void onPageSelected(int i) {
                dismissWallPop();
                setUserCoin(isCoinGift() ? HnUserControl.getInstance().getUserCoin() : HnUserControl.getInstance().getUserScore());
            }

            @Override
            public void onPageScrollStateChanged(int i) {

            }
        });

        mTvDoubleHit.setTypeface(Typeface.createFromAsset(mActivity.getAssets(), "fonts/DIN_Alternate_Bold.ttf"));

        mTvSendNum.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                if (TextUtils.isEmpty(s.toString())) {
                    mSendNum = 0;
                } else {
                    try {
                        mSendNum = Long.parseLong(s.toString());
                    }catch (Exception e){
                        mSendNum = 0;
                    }
                }
            }
        });
        if (isShowGuide) {
            if (mRlTop != null) {
                mRlTop.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                    @Override
                    public void onGlobalLayout() {
                        int[] location = new int[2];
                        mRlTop.getLocationOnScreen(location);
                        mRlTop.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        HnGiftGuideDialog
                                .newInstance(location, mRlTop.getHeight())
                                .show(getFragmentManager(), "");
                    }
                });
            }
        }
    }

    private void initBackpackAdapter() {
        mIndicatorAdapter = new HnRecyclerIndicatorAdapter(mIndicatorList);
        mRecyclerBackpackIndicator.setLayoutManager(new HnLinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false));
        mRecyclerBackpackIndicator.setHasFixedSize(true);
        mRecyclerBackpackIndicator.setAdapter(mIndicatorAdapter);

        mBackpackManager = new HnGridLayoutManager(getActivity(), 4);
        mBackpackAdapter = new HnGiftBackpackAdapter(mBackpackPageLists);
        mRecyclerBackpack.setLayoutManager(mBackpackManager);
        mRecyclerBackpack.setHasFixedSize(true);
        mRecyclerBackpack.setAdapter(mBackpackAdapter);
        mGiftBiz.getGiftBackpack(mInRoom, mRoomOrPostId, true);

        mRecyclerBackpack.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                if (!mNeedIndicator) return;
                if (!recyclerView.canScrollVertically(-1)) {
                    //到顶部
                    mRecyclerBackpackIndicator.smoothScrollToPosition(0);
                    mIndicatorAdapter.setSelectItem(1);
                } else if (!recyclerView.canScrollVertically(1)) {
                    //到底部
                    mRecyclerBackpackIndicator.smoothScrollToPosition(mIndicatorAdapter.getDefItemCount() - 1);
                    mIndicatorAdapter.setSelectItem(mIndicatorAdapter.getDefItemCount());
                } else {
                    int firstItemPosition = mBackpackManager.findFirstVisibleItemPosition() + 1;
                    if (firstItemPosition != 0) {
                        int num = firstItemPosition / 8 + (firstItemPosition % 8 != 0 ? 1 : 0);
                        mRecyclerBackpackIndicator.smoothScrollToPosition(num);
                        mIndicatorAdapter.setSelectItem(num);
                    }
                }
            }
        });


        LiveDataBus.INSTANCE.with(BusConstant.Setting.Treasure_Switch_Gift).observeStick(this, object -> {
            if (isAdded() && mActivity != null) {
                mSelectGift = null;
                dismissWallPop();
                showCanScrawl();
                mGiftBiz.getGiftIndex(mInRoom, mRoomOrPostId,true);
            }
        }, false);

    }

    @Override
    public void onStart() {
        super.onStart();
        try {
            Window window = getDialog().getWindow();
            WindowManager.LayoutParams params = window.getAttributes();
            params.width = WindowManager.LayoutParams.MATCH_PARENT;
            params.height = WindowManager.LayoutParams.MATCH_PARENT;
            params.gravity = Gravity.BOTTOM;

            window.setAttributes(params);
        } catch (Exception e) {
        }


    }

    private void initAnimation(Context context) {
        mDoubleAnim = (ScaleAnimation) AnimationUtils.loadAnimation(context, R.anim.gift_anim_once);
    }

    private void sendGift() {
        try {
            if (getActivity() == null) return;
            if (mSendNum == 0) {
                mSendNum = 1;
            }

            if (HnNetworkUtils.NETWORK_NONE == HnNetworkUtils.getNetWorkState(mActivity)) {
                HnToastUtils.showCenterToast("网络已断开,请先链接网络");
                return;
            }
            if (mSelectGift == null || TextUtils.isEmpty(mSelectGift.getGiftId())) {
                HnToastUtils.showCenterToast((R.string.please_select_gift));
                return;
            }
            if (isBlindBoxV2Selected()) {
                openBlindBoxV2InRoom();
                return;
            }
            if (!SendUserCommunity.equals(mSendType) && mSelectGift.isGiftWallFlg()) {
                if (mSendListener != null) {
                    mSendListener.onWall(mRoomOrPostId, mUserId, mUserName, mUserAvater, mMicData, mSendType, mPublicChat, mInRoom, mSelectGift);
                } else {
                    HnGiftWallDialog.newInstance(mRoomOrPostId, mUserId, mUserName, mUserAvater, mMicData, mSendType,
                            mPublicChat, mInRoom, mSelectGift).show(mActivity.getSupportFragmentManager(), "");
                }
                if (!isKeepGiftDialogOpen()) {
                    dialogDismiss();
                }
                return;
            }
            if (mSelectGift.isBackpack()) {
                if (TextUtils.isEmpty(mSelectGift.getBackGiftNum()) || (mSendNum * mSendUserNum) > Integer.parseInt(mSelectGift.getBackGiftNum())) {
                    HnToastUtils.showCenterToast("亲，背包礼物数量不够哦~");
                    return;
                }
                if (HnUserControl.getInstance().isMe(mUserId) && mSelectGift.isNotSendMineFlg()) {
                    HnToastUtils.showCenterToast(mSelectGift.getGiftName() + "不能送给自己哦~");
                    return;
                }
            } else if (!isSendCoinGift()) {
                if (!HnUserControl.getInstance().userScoreEnough((Double.parseDouble(mSelectGift.getGiftScore()) * mSendNum * mSendUserNum) + "")) {
                    toGetIntegral();
                    return;
                }
            } else {
                if (!HnUserControl.getInstance().userCoinEnough((Double.parseDouble(mSelectGift.getGiftCoin()) * mSendNum * mSendUserNum) + "")) {
                    toRecharge();
                    return;
                }
            }
            if (mSendUserNum != 1 || !mSelectGift.isCanDouble()) {
                toSendGift(true);
            } else {
                if (mTimeCount != null) mTimeCount.cancel();
                toSendGift(false);
                mTvSend.setVisibility(View.INVISIBLE);
                mLlDoubleHit.setVisibility(View.VISIBLE);
                if (mDoubleAnim == null) initAnimation(getActivity());
                mLlDoubleHit.setBackgroundResource(R.drawable.icon_gift_double_click_first);
                mLlDoubleHit.startAnimation(mDoubleAnim);
                mTvDoubleHit.setText(mDoubleHitNum + "");
                mTimeCount = new TimeCount(TIMER_LONG, TIMER_INTERVAL);
                mTimeCount.start();
            }
        } catch (Exception e) {
        }


    }

    private void toSendGift(boolean dismissDialog) {
        if (mSelectGift == null) return;
        // 礼物 410 发送成功后保留礼物面板，其他礼物沿用原有关闭逻辑。
        dismissDialog = dismissDialog && !isKeepGiftDialogOpen();
        if (SendUserCommunity.equals(mSendType)) {
            if (mSelectGift.isBackpack()) {
                mGiftBiz.sendGiftBackpack(mRoomOrPostId, mSelectGift.getGiftBackpackId(),
                        null, mSendNum, mSendType, mPublicChat, dismissDialog,
                        mSelectGift.getGiftType(), mSelectGift.getGiftId(), mSelectGift.getKnapsack_category());
            } else {
//                if (HnUserControl.getInstance().isMe(mUserId) && !GIFT_Treasure.equals(mSelectGift.getGiftType())) {
//                    if (!isSendCoinGift()) {
//                        HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.do_not_buy_score_gift_to_me));
//                    } else {
//                        HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.do_not_buy_gift_to_me));
//                    }
//                    return;
//                }
                mGiftBiz.sendGift(mRoomOrPostId, mSelectGift.getGiftId(), null, mSendNum, mSendType, mPublicChat, mSelectGift.getGiftType(), dismissDialog);
            }

        } else if (SendRoomUser.equals(mSendType)) {
            if (mSelectGift.isBackpack()) {
                mGiftBiz.sendGiftBackpack(mRoomOrPostId, mSelectGift.getGiftBackpackId(), mUserId,
                        mSendNum, mSendType, mPublicChat, dismissDialog,
                        mSelectGift.getGiftType(), mSelectGift.getGiftId(), mSelectGift.getKnapsack_category());
            } else {
//                if (HnUserControl.getInstance().isMe(mUserId) && !GIFT_Treasure.equals(mSelectGift.getGiftType())) {
//                    if (!isSendCoinGift()) {
//                        HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.do_not_buy_score_gift_to_me));
//                    } else {
//                        HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.do_not_buy_gift_to_me));
//                    }
//                    return;
//                }
                mGiftBiz.sendGift(mRoomOrPostId, mSelectGift.getGiftId(), mUserId, mSendNum, mSendType, mPublicChat, mSelectGift.getGiftType(), dismissDialog);
            }
        } else if (SendRoomMic.equals(mSendType)) {
            mSelectUserId.clear();
            for (TtEnterRoomMessageModel.DBean.RoomSeatBean bean : mMicData) {
                if (mSelectAllMic || bean.isCheck()) {
                    mSelectUserId.add(bean.getUser_id());
                }
            }
            if (mSelectUserId.size() == 0) {
                if (mMicData.size() != 0) {
                    HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.please_select_send_user));
                } else {
                    HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.please_select_send_no_user));
                    dialogDismiss();
                }
                return;
            }
            if (mSelectGift.isBackpack()) {
                mGiftBiz.sendGiftBackpack(mRoomOrPostId, mSelectGift.getGiftBackpackId(),
                        TextUtils.join(",", mSelectUserId),
                        mSendNum, mSendType, mPublicChat, dismissDialog,
                        mSelectGift.getGiftType(), mSelectGift.getGiftId(), mSelectGift.getKnapsack_category());
            } else {
                mGiftBiz.sendGift(mRoomOrPostId, mSelectGift.getGiftId(), TextUtils.join(",", mSelectUserId),
                        mSendNum, mSendType, mPublicChat, mSelectGift.getGiftType(), dismissDialog);
            }
        } else {
            if (mSelectGift.isBackpack()) {
                mGiftBiz.sendGiftBackpack(null, mSelectGift.getGiftBackpackId(),
                        mUserId, mSendNum, mSendType, mPublicChat, dismissDialog,
                        mSelectGift.getGiftType(), mSelectGift.getGiftId(), mSelectGift.getKnapsack_category());
            } else {
//                if (HnUserControl.getInstance().isMe(mUserId) && !GIFT_Treasure.equals(mSelectGift.getGiftType())) {
//                    if (!isSendCoinGift()) {
//                        HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.do_not_buy_score_gift_to_me));
//                    } else {
//                        HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.do_not_buy_gift_to_me));
//                    }
//                    return;
//                }
                mGiftBiz.sendGift(null, mSelectGift.getGiftId(), mUserId, mSendNum, mSendType, mPublicChat, mSelectGift.getGiftType(), dismissDialog);
            }
        }
    }

    private void toRecharge() {
        toRecharge(null);
    }

    private void toRecharge(String msg) {
        CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
                    @Override
                    public void leftClick() {

                    }

                    @Override
                    public void rightClick() {
                        mActivity.startActivity(new Intent(mActivity, HnRechargeCoinActivity.class));
                    }
                }).setCanceledOnOutside(false)
                .setContent(HnServiceErrorUtil.getUserCoinNotEnoughDialogContent(
                        HnServiceErrorUtil.USER_COIN_NOT_ENOUGH,
                        msg,
                        String.format(HnUiUtils.getString(R.string.user_coin_not_send_gift_to_recharge), HnAppConfigUtil.getmConfihBean().getCoin_name())))
                .setRightText(HnUiUtils.getString(R.string.go_to_recharge)).showDialog();
    }

    private void toGetIntegral() {
        CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
                    @Override
                    public void leftClick() {

                    }

                    @Override
                    public void rightClick() {
                        mActivity.startActivity(new Intent(mActivity, HnMineSignAndTaskActivity.class));
                    }
                }).setCanceledOnOutside(false)
                .setContent(HnUiUtils.getString(R.string.user_score_not_send_gift_to_recharge))
                .setRightText(HnUiUtils.getString(R.string.go_to_get_score)).showDialog();


    }

    @SuppressLint("CheckResult")
    private void initTab(List<HnGiftListModel.DBean.GiftBean> data) {
        Observable.<Boolean>create(new ObservableOnSubscribe<Boolean>() {
                    @Override
                    public void subscribe(@NonNull ObservableEmitter<Boolean> emitter) throws Exception {
                        mTitles.clear();
                        mFragments.clear();
                        for (HnGiftListModel.DBean.GiftBean bean : data) {
                            List<HnGiftListModel.DBean.GiftBean.ItemsBean> items = prepareGiftItems(bean.getItems());
                            if (items != null && !items.isEmpty()) {

//                                if (bean.getCategory_name().contains("普通")) {
//                                    List<HnGiftListModel.DBean.GiftBean.ItemsBean> filteredItems = new ArrayList<>();
//                                    for (HnGiftListModel.DBean.GiftBean.ItemsBean item : bean.getItems()) {
//                                        if (!item.getGift_name().contains("宝箱")) {
//                                            filteredItems.add(item);
//                                        }
//                                    }
//                                    bean.setItems(filteredItems);
//                                }

                                HnTabCateBean tab = new HnTabCateBean(bean.getCategory_id(), bean.getCategory_name());
                                mTitles.add(tab);
                                mFragments.add(HnGiftPagerFragment.newInstance(items, haveFansGroup, mFansLevel, false, bean.getCategory_id()));
                                HnGiftListModel.DBean.GiftBean.ItemsBean itemsBean = items.get(0);
                                if (!TextUtils.isEmpty(itemsBean.getGift_fans_group_level())
                                        && !"0".equals(itemsBean.getGift_fans_group_level())) {
                                    try {
                                        int p = Integer.parseInt(itemsBean.getGift_fans_group_level());
                                        if (p > 0) {
                                            mFansTabPos = mFragments.size() - 1;
                                        }
                                    } catch (Exception e) {
                                    }

                                }
                            }
                        }
                        emitter.onNext(true);
                        emitter.onComplete();
                    }
                })
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(new Consumer<Boolean>() {
                    @Override
                    public void accept(Boolean aBoolean) throws Exception {
                        mViewPager.setOffscreenPageLimit(mFragments.size());
                        mViewPager.setAdapter(new FragmentPagerListAdapter(getChildFragmentManager()));
                        mSlidTab.setViewPager(mViewPager);
                        mViewPager.setCurrentItem(0);
                        mSlidTab.setCurrentTab(0);

                        if (haveFansGroup) {
                            mFansGroupBiz.getMyFansGroupLevel(mUserId);
                        }
                    }
                }, new Consumer<Throwable>() {
                    @Override
                    public void accept(Throwable throwable) throws Exception {
                        throwable.printStackTrace();
                    }
                });


    }

    private void initAdapterMic() {

        mRecyclerMic.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.HORIZONTAL, false));
        mMicAdapter = new HnRoomMicGiftAdapter(mMicData);
        mRecyclerMic.setAdapter(mMicAdapter);
        mMicAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (position >= mMicData.size()) return;
//            if (mSelectGift != null && "treasure".equals(mSelectGift.getGiftType()) && mMicAdapter.getChoseMicNum() >= 1 && !mMicData.get(position).isCheck()) {
//                HnToastUtils.showCenterToast("宝箱只能赠送给一个人哦～");
//                return;
//            }
            mMicData.get(position).setCheck(!mMicData.get(position).isCheck());
            boolean isAll = true;
            mSendUserNum = 0;
            for (TtEnterRoomMessageModel.DBean.RoomSeatBean bean : mMicData) {
                if (!bean.isCheck()) {
                    isAll = false;
                } else {
                    mSendUserNum++;
                }
            }
            setDoubleViewGone();
            mDoubleHitNum = 1;
            mSelectAllMic = isAll;
            tvMicAll.setSelected(mSelectAllMic);
            mMicAdapter.selectAllMic(mSelectAllMic);
        });
    }

    private void updateAdapterMic(ArrayList<TtEnterRoomMessageModel.DBean.RoomSeatBean> mMicData){
        if (mMicAdapter != null) {
            boolean isAll = true;
            mSendUserNum = 0;

            for (TtEnterRoomMessageModel.DBean.RoomSeatBean bean : mMicData) {
                boolean isCheck = isExists(bean.getUser_id());
                if (!isCheck) {
                    isAll = false;
                } else {
                    bean.setCheck(true);
                    mSendUserNum++;
                }
            }
            mSelectAllMic = isAll;
            tvMicAll.setSelected(mSelectAllMic);

            mMicAdapter.updateDate(mMicData, isAll);
        }
    }

    private boolean isExists(String id) {
        if (TextUtils.isEmpty(id)) return false;
        for (TtEnterRoomMessageModel.DBean.RoomSeatBean item : mMicData) {
            if (id.equals(item.getUser_id()) && item.isCheck()) {
                return true;
            }
        }
        return false;
    }


    private void setUserCoin(String coin) {
        if (getActivity() == null) return;
        if (mTvCoin == null) return;
        if (!isCoinGift()) {
            mTvCoin.setText(coin);
            mTvCoin.setLeftDrawable(R.drawable.icon_integral_small);
            mTvToRecharge.setText(R.string.gift_to_get_score);
        } else {
            mTvCoin.setText(HnUtils.setNoPointAndUnit(coin));
            mTvCoin.setLeftDrawable(R.drawable.icon_coin_48);
            mTvToRecharge.setText(R.string.gift_to_recharge);
        }
    }

    private void changeShowBackpack(boolean showBackpack) {
        if (showBackpack && !SendRoomMic.equals(mSendType)) {
            mTvToSendAll.setVisibility(View.VISIBLE);
            mTvCoin.setVisibility(View.GONE);
            mTvToRecharge.setVisibility(View.GONE);
        } else {
            mTvToSendAll.setVisibility(View.GONE);
            mTvCoin.setVisibility(View.VISIBLE);
            mTvToRecharge.setVisibility(View.VISIBLE);
        }
    }


    @OnClick({R.id.tvMicAll, R.id.mTvToExchange, R.id.mTvToSendAll, R.id.mTvToRecharge, R.id.mTvCoin, R.id.mIvSelectNum, R.id.mTvSend, R.id.mTvBackpack, R.id.mIvBackpack,R.id.mLlDoubleHit, R.id.mRlTop,R.id.mTvSendNum})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvToExchange:
                HnMyDotActivity.luncher(getActivity(), "");
                break;
            case R.id.mTvToSendAll:
                HnGiftOneKeySendDialog.newInstance(mUserName, mUserId, mUserAvater,
                        mRoomOrPostId, mSendType, mPublicChat, mInRoom, true).setCallBack(new TxBaseDialogCallBack() {
                    @Override
                    public void callBack(String type, String other, Object obj) {
                        if ("send".equals(type)) {
                            HnSendGiftModel model = (HnSendGiftModel) obj;

                            if (mBackpackAdapter != null && model.getD() != null)
                                mBackpackAdapter.updateSelected(model.getD().getGift_id(), model.getD().getItem_number());
                            HnWriteLogSDCard.writeLog("赠送礼物成功", "giftId=" + model.getD().getGift_id(), null);

                            if (mSendListener != null)
                                mSendListener.onSuccess(new HnGiftSendSucceccBean(model.getD().getGift_id(), model.getD().getGift_name(),
                                        model.getD().getGift_logo(), model.getD().getGift_number(), model.getD().getRich_exp(), model.getD().getCharm_exp(), model.getD().getGift_source()));

                        } else {
                            dialogDismiss();
                        }
                    }
                }).show(getChildFragmentManager());
                break;
            case R.id.mRlTop:
                if (mTvToScrawl.getVisibility() == View.VISIBLE) {
                    if (mSelectGift == null) {
                        dialogDismiss();
                        return;
                    }
                    if (SendRoomMic.equals(mSendType)) {
                        HnGiftScrawlDialog.newInstance(mRoomOrPostId, mUserId, mUserName, mUserAvater,
                                mMicData, mSendType, false, mSelectGift.getGiftId()).show(mActivity.getSupportFragmentManager(), "giftScrawl");
                    } else {
                        HnGiftScrawlDialog.newInstance(mRoomOrPostId, mUserId, mUserName, mUserAvater,
                                null, mSendType, false, mSelectGift.getGiftId()).show(mActivity.getSupportFragmentManager(), "giftScrawl");
                    }
                }
                dialogDismiss();
                break;
            case R.id.mTvBackpack:
            case R.id.mIvBackpack:
                if (mTvBackpack.isSelected()) return;
                if (mSelectGift != null) {
                    if (mSelectGift.isBackpack()) {
                        if (mBackpackAdapter != null)
                            mBackpackAdapter.clearSelected(mSelectGift.getGiftId());
                    } else {
                        EventBus.getDefault().post(new EventBusBean(0, HnGiftEvent.ClearSelect, ""));
                    }
                }
                changeShowBackpack(true);
                mSelectGift = null;
                dismissWallPop();
                updateBlindBoxV2SelectionUi();
                mTvBackpack.setSelected(true);
                mSlidTab.setTextSelectColor(ContextCompat.getColor(mActivity, R.color.comm_text_color_black_s));
                mSlidTab.setIndicatorColor(ContextCompat.getColor(mActivity, R.color.transparent));
                mViewPager.setVisibility(View.GONE);
                mLoadingLayout.setVisibility(View.VISIBLE);
                break;
            case R.id.mTvSend:
                if (HnUserControl.getInstance().isTouristUser()) {
                    HnBindPhoneHintActivity.luncher(getActivity());
                    return;
                }
                sendGift();
                break;
            case R.id.mLlDoubleHit:
                try {
                    if (mDoubleAnim == null) initAnimation(getActivity());
                    mLlDoubleHit.startAnimation(mDoubleAnim);
                    if (mSendNum == 0) {
                        mSendNum = 1;
                    }
                    if (HnNetworkUtils.NETWORK_NONE == HnNetworkUtils.getNetWorkState(mActivity)) {
                        HnToastUtils.showCenterToast("网络已断开,请先链接网络");
                        return;
                    }
                    if (mSelectGift == null || TextUtils.isEmpty(mSelectGift.getGiftId())) {
                        HnToastUtils.showCenterToast("请选择礼物");
                        return;
                    }
                    if (mSelectGift.isBackpack()) {
                        if (TextUtils.isEmpty(mSelectGift.getBackGiftNum()) || mSendNum > Integer.parseInt(mSelectGift.getBackGiftNum())) {
                            HnToastUtils.showCenterToast("背包礼物已不足");
                            return;
                        }
                    } else if (!isSendCoinGift()) {
                        if (!HnUserControl.getInstance().userScoreEnough((Double.parseDouble(mSelectGift.getGiftScore()) * mSendNum) + "")) {
                            HnToastUtils.showCenterToast("积分已不足");
                            return;
                        }
                    } else {
                        if (!HnUserControl.getInstance().userCoinEnough((Double.parseDouble(mSelectGift.getGiftCoin()) * mSendNum) + "")) {
                            HnToastUtils.showCenterToast(HnAppConfigUtil.getCoinName() + "已不足");
                            return;
                        }
                    }
                    if (mTimeCount != null) mTimeCount.cancel();
                    mLlDoubleHit.setBackgroundResource(R.drawable.icon_gift_double_click);
                    toSendGift(false);
                    mTvDoubleHit.setVisibility(View.VISIBLE);
                    mDoubleHitNum++;
                    mTvDoubleHit.setText(mDoubleHitNum + "");
//                    if (!mSelectGift.isBackpack())
//                        setDoubleHitCoin();

                    mTimeCount = new TimeCount(TIMER_LONG, TIMER_INTERVAL);
                    mTimeCount.start();
                } catch (Exception e) {
                }
                break;
            case R.id.tvMicAll:
                if (mMicData.size() < 0) return;
//                if (mSelectGift != null && "treasure".equals(mSelectGift.getGiftType()) && mMicData.size() > 1) {
//                    HnToastUtils.showCenterToast("宝箱只能赠送给一个人哦～");
//                    return;
//                }
                mSelectAllMic = !mSelectAllMic;
                mDoubleHitNum = 1;
                setDoubleViewGone();
                if (mSelectAllMic) {
                    mSendUserNum = mMicData.size();
                    for (int i = 0; i < mMicData.size(); i++) {
                        mMicData.get(i).setCheck(true);
                    }
                } else {
                    mSendUserNum = 0;
                   /* for (TtEnterRoomMessageModel.DBean.RoomSeatBean bean : mMicData) {
                        if (bean.isCheck()) {
                            mSendUserNum++;
                        }
                    }*/
                    for (int i = 0; i < mMicData.size(); i++) {
                        mMicData.get(i).setCheck(false);
                    }
                }

                tvMicAll.setSelected(mSelectAllMic);
                mMicAdapter.selectAllMic(mSelectAllMic);
                break;
            case R.id.mTvToRecharge:
            case R.id.mTvCoin:
                if (!isCoinGift()) {
                    mActivity.startActivity(new Intent(mActivity, HnMineSignAndTaskActivity.class));
                } else {
                    mActivity.startActivity(new Intent(mActivity, HnRechargeCoinActivity.class));
                }
                break;
            case R.id.mIvSelectNum:
            case R.id.mTvSendNum:
                rotateIcon(true);
                showPopWindow(view);
                break;

        }
    }

    /**
     * 是否赠送金币礼物
     *
     * @return
     */
    private boolean isSendCoinGift() {
        if (mSelectGift != null && mSelectGift.isIntegral()) {
            return false;
        }
        return true;
    }

    /**
     * 是否金币礼物
     *
     * @return
     */
    private boolean isCoinGift() {
        if (mTitles != null && mViewPager != null) {
            int currentItem = mViewPager.getCurrentItem();
            if (currentItem >= 0 && currentItem < mTitles.size()) {
                HnTabCateBean bean = mTitles.get(currentItem);
                if (bean != null && "99".equals(bean.getId())) {
                    return false;
                }
            }
        }
        return true;
    }

    private void setDoubleHitCoin() {
        try {
            if (!isCoinGift()) {
                double v = Double.parseDouble(HnUserControl.getInstance().getUserScore()) - (Double.parseDouble(mSelectGift.getGiftScore()) * mSendNum);
                setUserCoin(v + "");
            } else {
                double v = Double.parseDouble(HnUserControl.getInstance().getUserCoin()) - (Double.parseDouble(mSelectGift.getGiftCoin()) * mSendNum);
                setUserCoin(v + "");
            }
        } catch (Exception e) {
        }
    }

    private synchronized void rotateIcon(boolean reserve) {
        RotateAnimation animation = new RotateAnimation(
                reserve ? 0f : 180f, reserve ? 180f : 360f,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f);
        animation.setRepeatCount(0);
        animation.setDuration(200);
        animation.setFillAfter(true);
        animation.setInterpolator(new LinearInterpolator());
        animation.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {
            }

            @Override
            public void onAnimationEnd(Animation animation) {
                if (mIvSelectNum != null) {
                    if (!reserve) {
                        mIvSelectNum.clearAnimation();
                    }
                }
            }

            @Override
            public void onAnimationRepeat(Animation animation) {
            }
        });
        if (mIvSelectNum != null) {
            mIvSelectNum.startAnimation(animation);
        }
    }

    private void showPopWindow(View view) {
        boolean treasureGift = isSelectTreasureGift();
        if (mNumPopWindow == null) {
            mNumPopWindow = new HnGiftSendNumPopWindow(getActivity(), mSendNum, treasureGift);
            mNumPopWindow.setOnItemClickListener(new HnGiftSendNumPopWindow.OnItemClickListener() {
                @Override
                public void itemClick(int num) {
                    mSendNum = num;
                    if (mTvSendNum != null) mTvSendNum.setText("" + num);
                }
            });
            mNumPopWindow.setOnDismissListener(new PopupWindow.OnDismissListener() {
                @Override
                public void onDismiss() {
                    rotateIcon(false);
                }
            });
        }
        mNumPopWindow.resetType(mSendNum, treasureGift);
        mNumPopWindow.showUp(view, mLlPer.getMeasuredHeight());
    }

    private boolean isSelectTreasureGift() {
        return mSelectGift != null && (GIFT_Treasure.equals(mSelectGift.getGiftType())||"blind_box_v2".equals(mSelectGift.getGiftType()) || mSelectGift.getGiftId().equals("410"));
//        return mSelectGift != null && (GIFT_Treasure.equals(mSelectGift.getGiftType()) );
    }

    private boolean isGiftChanged(HnGiftEvent event) {
        if (event == null) return false;
        if (mSelectGift == null) return true;
        return !TextUtils.equals(mSelectGift.getGiftId(), event.getGiftId())
                || !TextUtils.equals(mSelectGift.getBlindBoxV2ConfigId(), event.getBlindBoxV2ConfigId())
                || !TextUtils.equals(mSelectGift.getGiftBackpackId(), event.getGiftBackpackId())
                || mSelectGift.isBackpack() != event.isBackpack();
    }

    private void resetSendNum() {
        mSendNum = 1;
        if (mTvSendNum != null) mTvSendNum.setText("1");
    }

    @Override
    public void requesting() {
        setSendButtonState(false);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mActivity.isFinishing()) return;
        if (HnBlindBoxV2Biz.Detail.equals(type)) {
            HnBlindBoxV2DetailModel model = (HnBlindBoxV2DetailModel) obj;
            if (model == null || model.getD() == null) {
                setSendButtonState(true);
                HnToastUtils.showCenterToast("盲盒信息加载失败，请重试");
                return;
            }
            if (isBlindBoxV2Selected()) {
                mBlindBoxV2Stage = model.getD().getGuarantee();
                updateBlindBoxV2Progress(model.getD().getGuarantee());
                updateBlindBoxV2HintReward(model.getD().getGuarantee());
                updateBlindBoxV2Rules(model.getD().getRule_url(), model.getD().getRule_image_url());
            }
            mBlindBoxV2DetailLoaded = true;
            if (!TextUtils.isEmpty(mBlindBoxV2RequestId)) {
                drawBlindBoxV2InRoom();
            } else {
                setSendButtonState(true);
            }
        } else if (HnBlindBoxV2Biz.Draw.equals(type)) {
            HnBlindBoxV2DrawModel model = (HnBlindBoxV2DrawModel) obj;
            setSendButtonState(true);
            if (model == null || model.getD() == null) {
                HnToastUtils.showCenterToast("盲盒开启失败，请重试");
                return;
            }
            HnBlindBoxV2DrawModel.DBean drawData = model.getD().getLastResult();
            if (drawData == null) {
                HnToastUtils.showCenterToast("盲盒开启失败，请重试");
                return;
            }
            String completedGiftId = mBlindBoxV2PendingGiftId;
            String completedConfigId = mBlindBoxV2PendingConfigId;
            clearBlindBoxV2PendingRequest();
            if (isBlindBoxV2Selected() && TextUtils.equals(completedGiftId, mSelectGift.getGiftId())
                    && TextUtils.equals(completedConfigId, mSelectGift.getBlindBoxV2ConfigId())) {
                mBlindBoxV2Stage = drawData.getGuarantee();
                updateBlindBoxV2Progress(drawData.getGuarantee());
                updateBlindBoxV2HintReward(drawData.getGuarantee());
                updateBlindBoxV2Rules(drawData.getRule_url(), drawData.getRule_image_url());
            }
            String userCoin = TextUtils.isEmpty(model.getD().getUser_coin())
                    ? drawData.getUser_coin() : model.getD().getUser_coin();
            if (!TextUtils.isEmpty(userCoin)) {
                HnUserControl.getInstance().setUserCoin(userCoin);
                setUserCoin(userCoin);
            }
        } else if (mFansGroupBiz.FansGroupMyLevel.equals(type)) {
            setSendButtonState(true);
            HnFansGroupUserLevelModel model = (HnFansGroupUserLevelModel) obj;
            if (model == null || model.getD() == null) {
                return;
            }
            mFansLevel = model.getD().getLevel();
            if (mFansTabPos >= 0 && mFansTabPos < mFragments.size()) {
                HnGiftPagerFragment fragment = mFragments.get(mFansTabPos);
                fragment.updateFansGroup(mFansLevel);
            }
        } else if (HnGiftBiz.GiftData.equals(type)) {
            if (mGiftBiz == null) return;
            if (getActivity() == null) return;
            HnGiftListModel model = (HnGiftListModel) obj;
            if (model.getD().getGift() != null) {
                HnGiftListModel.DBean oldBean = Hawk.get(getGiftListCacheKey());
                boolean giftChanged = oldBean == null || !TextUtils.equals(
                        new Gson().toJson(oldBean.getGift()), new Gson().toJson(model.getD().getGift()));
                Hawk.put(getGiftListCacheKey(), model.getD());
                Hawk.put(getGiftListCacheTimeKey(), System.currentTimeMillis());
                if ("Y".equals(response)) {
                    if (!mFragments.isEmpty() && !model.getD().getGift().isEmpty()) {
                        HnGiftListModel.DBean.GiftBean giftBean = model.getD().getGift().get(0);
                        giftBean.setItems(prepareGiftItems(giftBean.getItems()));
                        (mFragments.get(0)).changeSwitchTreasure(giftBean);
                    }
                } else if (mGetServerData || giftChanged) {
                    initTab(model.getD().getGift());
                }
            }
            if (!TextUtils.isEmpty(model.getD().getUser_coin())) {
                HnUserControl.getInstance().setUserCoin(model.getD().getUser_coin());
            }
            if (!TextUtils.isEmpty(model.getD().getUser_score())) {
                HnUserControl.getInstance().setUserScore(model.getD().getUser_score());
            }
            setUserCoin(isCoinGift() ? HnUserControl.getInstance().getUserCoin() : HnUserControl.getInstance().getUserScore());
        } else if (HnGiftBiz.GiftSend.equals(type)) {

            setSendButtonState(true);
            HnSendGiftModel model = (HnSendGiftModel) obj;

            if (model != null && model.getD() != null) {
                if (!TextUtils.isEmpty(model.getD().getUser_coin())) {
                    HnUserControl.getInstance().setUserCoin(model.getD().getUser_coin());
                }
                if (!TextUtils.isEmpty(model.getD().getUser_score())) {
                    HnUserControl.getInstance().setUserScore(model.getD().getUser_score());
                }
                setUserCoin(isCoinGift() ? HnUserControl.getInstance().getUserCoin() : HnUserControl.getInstance().getUserScore());

                if (mSendListener != null)
                    mSendListener.onSuccess(new HnGiftSendSucceccBean(model.getD().getGift_id(), model.getD().getGift_name(),
                            model.getD().getGift_logo(), model.getD().getGift_number(), model.getD().getRich_exp(), model.getD().getCharm_exp(), model.getD().getGift_source()));

                if (model.getD().getReward_list() != null && model.getD().getReward_list().size() > 0) {
                    HnGiftActivityDialog.newInstance(model.getD().getReward_list(), model.getD().getTitle_img_url(),
                            model.getD().getBtn_img_url(), model.getD().getBtn_href()).show(mActivity.getSupportFragmentManager(), "");
                }
            }
            if ("Y".equals(response) && !isKeepGiftDialogOpen())
                dialogDismiss();
        } else if (HnGiftBiz.GiftBackpack.equals(type)) {
            if (getActivity() == null) return;
            HnGiftBackpackModel model = (HnGiftBackpackModel) obj;
            if (isHidden() || !isAdded()) return;
            if (model.getD() != null && model.getD().getList() != null && model.getD().getList().size() > 0) {
                showBackpackEmpty(false);
                mBackpackPageLists.clear();
                mBackpackPageLists.addAll(model.getD().getList());

                if (mTvBackpack != null && getArguments().getBoolean("mFreeGiftPacketPopShow", false)) {
                    mTvBackpack.performClick();
                    changeShowBackpack(true);
                }

                // 计算并显示礼物总价值
                calculateAndShowBackpackTotalValue(model.getD().getTotal_coin());

            } else {
                showBackpackEmpty(true);
                // 隐藏总价值显示
                if (mTvBackpackTotalValue != null) {
                    mTvBackpackTotalValue.setVisibility(View.GONE);
                }
            }

            if (mBackpackAdapter.getDefItemCount() <= 8) {
                mNeedIndicator = false;
                mRecyclerBackpackIndicator.setVisibility(View.GONE);
            } else {
                mNeedIndicator = true;
                mRecyclerBackpackIndicator.setVisibility(View.VISIBLE);
                int pageNum = mBackpackAdapter.getDefItemCount() / 8;
                int remainder = mBackpackAdapter.getDefItemCount() % 8;
                if (remainder != 0) {
                    pageNum = pageNum + 1;
                }
                for (int i = 0; i < pageNum; i++) {
                    mIndicatorList.add(String.valueOf(i + 1));
                }
                mIndicatorAdapter.setSelectItem(0);
            }
        } else if (HnGiftBiz.GiftSendBackpack.equals(type)) {

            setSendButtonState(true);
            HnSendGiftModel model = (HnSendGiftModel) obj;
            if (model != null && model.getD() != null) {
                String leftNum = getBackpackGiftLeftNum(model.getD());
                if (mBackpackAdapter != null && model.getD() != null)
                    mBackpackAdapter.updateSelected(model.getD().getGift_id(), leftNum);
                if (mSelectGift != null && mSelectGift.isBackpack()) {
                    mSelectGift.setBackGiftNum(leftNum);
                }
                HnWriteLogSDCard.writeLog("赠送礼物成功", "giftId=" + model.getD().getGift_id(), null);

                if (mSendListener != null)
                    mSendListener.onSuccess(new HnGiftSendSucceccBean(model.getD().getGift_id(), model.getD().getGift_name(),
                            model.getD().getGift_logo(), model.getD().getGift_number(), model.getD().getRich_exp(), model.getD().getCharm_exp(), model.getD().getGift_source()));
                if (model.getD().getReward_list() != null && model.getD().getReward_list().size() > 0) {
                    HnGiftActivityDialog.newInstance(model.getD().getReward_list(), model.getD().getTitle_img_url(),
                            model.getD().getBtn_img_url(), model.getD().getBtn_href()).show(mActivity.getSupportFragmentManager(), "");
                }
            }
            if ("Y".equals(response) && !isKeepGiftDialogOpen())
                dialogDismiss();
        }
    }

    private String getBackpackGiftLeftNum(HnSendGiftModel.DBean data) {
        if (data != null && !TextUtils.isEmpty(data.getRawItem_number())) {
            return data.getRawItem_number();
        }
        long currentNum = getBackpackGiftCurrentNum(data == null ? null : data.getGift_id());
        if (currentNum < 0) {
            currentNum = parseLong(mSelectGift == null ? null : mSelectGift.getBackGiftNum());
        }
        long sendUserNum = Math.max(1, mSendUserNum);
        long sendNum = parseLong(data == null ? null : data.getGift_number());
        if (sendNum <= 0) {
            sendNum = mSendNum;
        }
        long leftNum = currentNum - (sendNum * sendUserNum);
        return String.valueOf(Math.max(0, leftNum));
    }

    private long getBackpackGiftCurrentNum(String giftId) {
        if (TextUtils.isEmpty(giftId) || mBackpackAdapter == null) return -1;
        for (HnGiftBackpackModel.DBean.ListBean bean : mBackpackAdapter.getData()) {
            if (bean != null && TextUtils.equals(giftId, bean.getGift_id())) {
                return parseLong(bean.getGift_number());
            }
        }
        return -1;
    }

    private long parseLong(String value) {
        if (TextUtils.isEmpty(value)) return 0;
        try {
            return Long.parseLong(value);
        } catch (Exception e) {
            return 0;
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (getActivity() == null) return;
        if (HnBlindBoxV2Biz.Detail.equals(type) || HnBlindBoxV2Biz.Draw.equals(type)) {
            setSendButtonState(true);
            HnToastUtils.showCenterToast(TextUtils.isEmpty(msg) ? "盲盒开启失败，请重试" : msg);
        } else if (HnGiftBiz.GiftData.equals(type)) {
            HnToastUtils.showBottomToast(msg);
        } else if (HnGiftBiz.GiftSend.equals(type)) {
            setSendButtonState(true);
            mDoubleHitNum--;
            if (HnServiceErrorUtil.USER_COIN_NOT_ENOUGH == code) {
                toRecharge(msg);
            } else if (HnServiceErrorUtil.USER_SCORE_NOT_ENOUGH == code) {
                toGetIntegral();
            } else {
                HnToastUtils.showBottomToast(msg);
            }
            setUserCoin(isCoinGift() ? HnUserControl.getInstance().getUserCoin() : HnUserControl.getInstance().getUserScore());
        } else if (HnGiftBiz.GiftSendBackpack.equals(type)) {
            mDoubleHitNum--;
            setSendButtonState(true);
            HnToastUtils.showCenterToast(msg);
            setUserCoin(isCoinGift() ? HnUserControl.getInstance().getUserCoin() : HnUserControl.getInstance().getUserScore());
        } else if (HnGiftBiz.GiftBackpack.equals(type)) {
            showBackpackEmpty(true);
        }
    }

    /**
     * 赠送时设置是否可点击
     *
     * @param enabled
     */
    private void setSendButtonState(boolean enabled) {
        if (getActivity() == null) return;
        if (mTvSend != null) {
            mTvSend.setText(enabled ? getString(R.string.gift_send) : "");
            mTvSend.setEnabled(enabled);
//            mTvSend.setSelected(enabled);
        }
        if (mProgressLoading != null) {
            mProgressLoading.setVisibility(enabled ? View.GONE : View.VISIBLE);
        }
        try {
            if (enabled) {
                if (mTvSendNum != null) {
                    mSendNum = Long.parseLong(mTvSendNum.getText().toString());
                }
            }
        } catch (Exception e) {
        }
    }
//########################################################################################################################


    class FragmentPagerListAdapter extends FragmentPagerAdapter {


        public FragmentPagerListAdapter(FragmentManager fm) {
            super(fm);
        }

        @Override
        public Fragment getItem(int position) {
            HnGiftPagerFragment fragment = mFragments.get(position);
            return fragment;
        }

        @Override
        public int getCount() {
            return mTitles.size();
        }

        @Override
        public CharSequence getPageTitle(int position) {
            return mTitles.get(position).getName();
        }

    }

    /**
     * 分页数据，每页8个
     */
    public List<HnGiftListModel.DBean.GiftBean.ItemsBean> setPaging(List<HnGiftListModel.DBean.GiftBean.ItemsBean> data, boolean show) {

        if (data == null || data.isEmpty()) {
            return null;
        }
        if (show) {
            HnGiftListModel.DBean.GiftBean.ItemsBean bean = new HnGiftListModel.DBean.GiftBean.ItemsBean();
            bean.setGift_id("-965");
            bean.setGift_name("亲密关系");
            bean.setGift_logo("-965");
            data.add(0, bean);
        }
        return data;

    }


    private void showBackpackEmpty(boolean isShowEmpty) {
        if (mLoadingLayout == null) return;
        if (isShowEmpty) {
            mLoadingLayout.setLoadViewState(HnLoadingLayout.Empty, mLoadingLayout);
        } else {
            mLoadingLayout.setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
        }
    }

    /**
     * 计算并显示背包礼物总价值
     */
    private void calculateAndShowBackpackTotalValue(String totalCoin) {
        if (mTvBackpackTotalValue == null) return;
        mTvBackpackTotalValue.setText("礼物总价值："+totalCoin );
        mTvBackpackTotalValue.setVisibility(View.VISIBLE);
    }
//######################################        背包   ####################################################

    private void setDoubleViewGone() {
        if (mViewPager != null) mViewPager.post(new Runnable() {
            @Override
            public void run() {
                if (mLlDoubleHit != null) {
                    mLlDoubleHit.clearAnimation();
                    mLlDoubleHit.setVisibility(View.GONE);
                }
                if (mTvDoubleHit != null) mTvDoubleHit.setVisibility(View.GONE);
                if (mTvSend != null) mTvSend.setVisibility(View.VISIBLE);
                setSendButtonState(true);
            }
        });

    }

    /**
     * 倒计时
     */
    class TimeCount extends MyCountDownTimer {
        public TimeCount(long millisInFuture, long countDownInterval) {
            super(millisInFuture, countDownInterval);
        }

        @Override
        public void onTick(long millisUntilFinished) {//计时过程
            if (mProgressCircle != null) {
                mProgressCircle.setPercent(((float) (TIMER_LONG - millisUntilFinished)) / (float) TIMER_LONG);
            }
        }

        @Override
        public void onFinish() {//计时完毕
            if (mProgressCircle != null) {
                mProgressCircle.setPercent(1);
            }
            if (mTimeCount != null) {
                mTimeCount = null;
            }
            setDoubleViewGone();
            if (!isKeepGiftDialogOpen()) {
                dialogDismiss();
            }
           /* if (mSendNum != 0) {
                toSendGift();
            }*/

        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public synchronized void micSeatNumUpdate(EventBusBean bean) {
        if (HnConstants.RoomImMsg.Room_Seat_SendALL_Update.equals(bean.getType())) {
            updateAdapterMic((ArrayList<TtEnterRoomMessageModel.DBean.RoomSeatBean>) bean.getObj());
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onGiftEventHandle(HnGiftEvent event) {
        try {
            if (mTimeCount != null) {
                mTimeCount.cancel();
                mTimeCount = null;
            }
            if (mLlDoubleHit != null && mLlDoubleHit.getVisibility() == View.VISIBLE) {
                setDoubleViewGone();
                if (mSendNum != 0) {
//                    toSendGift(true);
                }
            }
            mDoubleHitNum = 1;
            if (mTvSend != null && mTvSend.getVisibility() == View.GONE) {
                mTvSend.setVisibility(View.VISIBLE);
            }
            if (mSelectGift != null && mSelectGift.isBackpack() && mBackpackAdapter != null)
                mBackpackAdapter.clearSelected(mSelectGift.getGiftId());
            if (event.isBackpack() && mBackpackAdapter != null) {
                mBackpackAdapter.updateSelected(event.getGiftId());
            }
            boolean giftChanged = isGiftChanged(event);
            mSelectGift = event;
            if (giftChanged) {
                resetSendNum();
                mBlindBoxV2DetailLoaded = false;
                mBlindBoxV2Stage = null;
            }
            boolean blindBoxV2 = isBlindBoxV2Selected();
            updateBlindBoxV2SelectionUi();
            if (blindBoxV2) {
                showBlindBoxV2Hint();
            } else {
                dismissWallPop();
            }

            if (RedpacketId.equals(event.getGiftId())) {
                if (mInRoom) {
                    LyRedpacketSendActivity.Companion.luncher(mActivity, mRoomOrPostId, mMicData.size() + "");
                } else {
                    LyRedpackSendPriActivity.Companion.luncher(mActivity, mUserId, mUserName, mUserAvater);

                }
                dialogDismiss();
            } else {
                showCanScrawl();
//                HnGiftDownManager.getInstance().isNeedDownloadBigGift(event);
            }
        } catch (Exception e) {
        }
    }

    private void showCanScrawl() {
        if (mInRoom && mSelectGift != null && !mSelectGift.isBackpack() && mSelectGift.isGiftDrawFlg()) {
            mRlTop.setBackgroundColor(0x33000000);
            mTvToScrawl.setVisibility(View.VISIBLE);
        } else {
            mRlTop.setBackgroundColor(0x00000000);
            mTvToScrawl.setVisibility(View.GONE);
        }
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            if (getDialog() != null && getDialog().isShowing()) {

            } else {
                manager.beginTransaction().remove(this).commitAllowingStateLoss();
                super.show(manager, "gift");
            }

        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }
    }


    private HnOnSendGiftListener mSendListener;

    public HnGiftDialog setOnSendGiftListener(HnOnSendGiftListener mListener) {
        this.mSendListener = mListener;
        return this;
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        haveFansGroup = true;
        mFansLevel = "";
        dismissWallPop();
    }

    private void clearCacheData() {
        mSelectGift = null;
        mSelectUserId.clear();
        mSelectAllMic = false;
        mMicData.clear();
        mSendNum = 1;
        mSendUserNum = 1;
        mDoubleHitNum = 1;
    }

    private String getGiftListCacheKey() {
        if (mInRoom) {
            return HnGiftDownBean.GIFT_LIST_DATA_ROOM;
        }
        if (SendUserCommunity.equals(mSendType)) {
            return HnGiftDownBean.GIFT_LIST_DATA_COMMUNITY;
        }
        return HnGiftDownBean.GIFT_LIST_DATA_OTHER;
    }

    private boolean canUseGiftListCache() {
        String lastScene = Hawk.get(HnGiftDownBean.GIFT_LIST_LAST_SCENE);
        if (!TextUtils.isEmpty(lastScene) && !TextUtils.equals(lastScene, getGiftListCacheScene())) return false;
        Long cachedAt = Hawk.get(getGiftListCacheTimeKey());
        return cachedAt != null && System.currentTimeMillis() - cachedAt < GIFT_CACHE_TTL_MS;
    }

    private String getGiftListCacheTimeKey() {
        return getGiftListCacheKey() + GIFT_CACHE_TIME_SUFFIX;
    }

    private void recordGiftListCacheScene() {
        Hawk.put(HnGiftDownBean.GIFT_LIST_LAST_SCENE, getGiftListCacheScene());
    }

    private String getGiftListCacheScene() {
        if (mInRoom) {
            return "room";
        }
        if (SendUserCommunity.equals(mSendType)) {
            return "community";
        }
        return "other";
    }

    /**
     * dialog消失
     */
    private void dialogDismiss() {
        if (getActivity() == null) return;
        if (getDialog() != null && getDialog().isShowing()) {
            dismissAllowingStateLoss();
        }
    }

    private boolean isKeepGiftDialogOpen() {
        return mSelectGift != null && TextUtils.equals("410", mSelectGift.getGiftId());
    }

    @Override
    public void onResume() {
        super.onResume();
        setUserCoin(isCoinGift() ? HnUserControl.getInstance().getUserCoin() : HnUserControl.getInstance().getUserScore());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onGiftWallEvent(HnGiftWallEvent event) {
        if (event == null) return;
        if ("relation".equals(event.getType())) {
            if (SendRoomMic.equals(mSendType)) {
                HnMicPersonAdapter.Companion.start(mMicData).show(getChildFragmentManager());
            } else {
//                HnRelationShipSelectDialog.Companion
//                        .getInstance(mUserId, mUserAvater, mUserName, "")
//                        .show(getChildFragmentManager());
            }
        } else {
            if (SendUserCommunity.equals(mSendType)) return;
//            if (mSelectGift != null && "treasure".equals(mSelectGift.getGiftType())) {//是宝箱礼物的话锁定赠送个数
//                if (mMicAdapter != null) {
//                    if (mMicAdapter.getChoseMicNum() > 1) {
//                        HnToastUtils.showBottomToast("宝箱只能赠送给一个人哦～");
//                        mMicAdapter.reset();
//                        mSelectAllMic = false;
//                        mSelectUserId.clear();
//                    }
//                }
//                mTvSendNum.setText("1");
//                mSendNum = 1;
//                mIvSelectNum.setClickable(false);
//                mTvSendNum.setInputType(InputType.TYPE_NULL);
//                mTvSendNum.setKeyListener(null);
//
//            }else {
//                mIvSelectNum.setClickable(true);
//                mTvSendNum.setInputType(InputType.TYPE_CLASS_NUMBER);
//                mTvSendNum.setOnKeyListener(keyListener);
//            }
            mIvSelectNum.setClickable(true);
            mTvSendNum.setInputType(InputType.TYPE_CLASS_NUMBER);
            mTvSendNum.setOnKeyListener(keyListener);
            if (event.isShow() && !"0".equals(event.getHint())) {
                showWallPopWindow(event.getHint(), event.getUrl(), event.getType(), event.getTitle_gift_logo());
            } else {
                dismissWallPop();
            }
        }

    }

    EditText.OnKeyListener keyListener = new EditText.OnKeyListener() {
        @Override
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            return false;
        }
    };

    public void dismissWallPop() {
        try {
            tvHintText.setText("");
            rlHintRoot.setVisibility(View.GONE);
            mBlindBoxV2HintRoot.setVisibility(View.GONE);
        } catch (Exception e) {
        }
    }

    private boolean isBlindBoxV2Selected() {
        return mSelectGift != null && GIFT_BlindBoxV2.equals(mSelectGift.getGiftType());
    }

    private void updateBlindBoxV2SelectionUi() {
        if (mLlSendNum == null || mTvSend == null || mActivity == null) return;
        // 盲盒沿用普通礼物的赠送栏，通过数量选择和 mRlSendRoot 统一赠送。
        mLlSendNum.setVisibility(View.VISIBLE);
        RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) mTvSend.getLayoutParams();
        params.width = HnDimenUtil.dp2px(mActivity, 60);
        mTvSend.setLayoutParams(params);
        mTvSend.setBackgroundResource(R.drawable.select_main_gray_bg_max);
        mTvSend.setText(R.string.gift_send);
    }

    private void showBlindBoxV2Hint() {
        if (!isBlindBoxV2Selected()) return;
        dismissWallPop();
        String name = TextUtils.isEmpty(mSelectGift.getBlindBoxV2Name())
                ? mSelectGift.getGiftName() : mSelectGift.getBlindBoxV2Name();
        mTvBlindBoxV2HintTitle.setText("有机会开出【" + name + "】");
        mTvBlindBoxV2HintSubtitle.setText("");
        mBlindBoxV2RuleUrl = mSelectGift.getBlindBoxV2RuleUrl();
        mBlindBoxV2RuleImageUrl = mSelectGift.getBlindBoxV2RuleImageUrl();
        updateBlindBoxV2Rules(null, null);
        updateBlindBoxV2Progress(mBlindBoxV2Stage);
        updateBlindBoxV2HintReward(mBlindBoxV2Stage);
        mBlindBoxV2HintRoot.setVisibility(View.VISIBLE);
        if (!mBlindBoxV2DetailLoaded && mBlindBoxV2Biz != null) {
            mBlindBoxV2Biz.getDetail(mSelectGift.getBlindBoxV2ConfigId());
        }
    }

    private void updateBlindBoxV2Progress(HnBlindBoxV2Stage guarantee) {
        if (mBlindBoxV2ProgressRoot == null) return;
        int total = guarantee == null ? 0 : parseInt(guarantee.getTrigger_count(), 0);
        mBlindBoxV2ProgressRoot.setVisibility(total > 0 ? View.VISIBLE : View.GONE);
        if (total <= 0) return;
        int current = parseInt(guarantee.getCurrent_count(), 0);
        current = Math.max(0, Math.min(total, current));
        mPbBlindBoxV2Progress.setMax(total);
        mPbBlindBoxV2Progress.setProgress(current);
        mTvBlindBoxV2ProgressValue.setText(current + "/" + total);
    }

    private void updateBlindBoxV2HintReward(HnBlindBoxV2Stage guarantee) {
        HnBlindBoxV2Stage.TopReward reward = guarantee == null ? null : guarantee.getTop_reward();
        if (reward != null && !TextUtils.isEmpty(reward.getReward_name())) {
            mTvBlindBoxV2HintTitle.setText("有机会开出【" + reward.getReward_name() + "】");
        }
        updateBlindBoxV2HintSubtitle(guarantee);
        String logo = reward == null ? null : reward.getReward_logo();
        mFivBlindBoxV2HintRewardLogo.setVisibility(TextUtils.isEmpty(logo) ? View.GONE : View.VISIBLE);
        if (!TextUtils.isEmpty(logo)) {
            FrescoExtKt.setControllerOriginal(mFivBlindBoxV2HintRewardLogo, logo);
        }
        String value = reward == null ? null : reward.getTotal_value();
        if (TextUtils.isEmpty(value) && reward != null) value = reward.getReward_value();
        boolean hasValue = !TextUtils.isEmpty(value);
        mTvBlindBoxV2HintRewardValue.setVisibility(hasValue ? View.VISIBLE : View.GONE);
        mIvBlindBoxV2HintDiamond.setVisibility(hasValue ? View.VISIBLE : View.GONE);
        if (hasValue) mTvBlindBoxV2HintRewardValue.setText(value);
    }

    private void updateBlindBoxV2HintSubtitle(HnBlindBoxV2Stage guarantee) {
        if (guarantee == null) {
            mTvBlindBoxV2HintSubtitle.setText("");
            return;
        }
        String triggerCount = guarantee.getTrigger_count();
        String minRewardValue = guarantee.getMin_reward_value();
        if (TextUtils.isEmpty(triggerCount) || TextUtils.isEmpty(minRewardValue)) {
            mTvBlindBoxV2HintSubtitle.setText("");
            return;
        }
        mTvBlindBoxV2HintSubtitle.setText("每赠送" + triggerCount
                + "次必出" + minRewardValue + "钻石及以上礼物");
    }

    private void updateBlindBoxV2Rules(String ruleUrl, String ruleImageUrl) {
        if (!TextUtils.isEmpty(ruleUrl)) mBlindBoxV2RuleUrl = ruleUrl;
        if (!TextUtils.isEmpty(ruleImageUrl)) mBlindBoxV2RuleImageUrl = ruleImageUrl;
        mIvBlindBoxV2Detail.setVisibility(TextUtils.isEmpty(mBlindBoxV2RuleUrl)
                && TextUtils.isEmpty(mBlindBoxV2RuleImageUrl) ? View.GONE : View.VISIBLE);
    }

    private int parseInt(String value, int defaultValue) {
        try {
            return Integer.parseInt(value);
        } catch (Exception ignored) {
            return defaultValue;
        }
    }

    private void openBlindBoxV2Detail() {
        if (!isBlindBoxV2Selected()) return;
        String rule = !TextUtils.isEmpty(mBlindBoxV2RuleUrl)
                ? mBlindBoxV2RuleUrl : mBlindBoxV2RuleImageUrl;
        if (TextUtils.isEmpty(rule)) return;
        rule = rule.trim();
        if (!rule.startsWith("http://") && !rule.startsWith("https://")) {
            rule = NetConstant.getBaseHttpUrl() + (rule.startsWith("/") ? "" : "/") + rule;
        }
        HnBoxRuleDialog.newInstance(rule).show(getChildFragmentManager(), "howPlay");
    }

    private void openBlindBoxV2InRoom() {
        if (mBlindBoxV2Biz == null || mActivity == null) return;
        if (!mInRoom) {
            HnToastUtils.showCenterToast("请在房间内开启盲盒送礼");
            return;
        }
        String cost = TextUtils.isEmpty(mSelectGift.getBlindBoxV2DrawCost())
                ? mSelectGift.getGiftCoin() : mSelectGift.getBlindBoxV2DrawCost();
        int count = (int) Math.min(Integer.MAX_VALUE, Math.max(1L, mSendNum));
        List<HnBlindBoxV2Biz.Recipient> currentRecipients = buildBlindBoxV2Recipients(count);
        if (currentRecipients == null) return;

        if (!TextUtils.isEmpty(mBlindBoxV2RequestId)
                && (!TextUtils.equals(mBlindBoxV2PendingGiftId, mSelectGift.getGiftId())
                || !TextUtils.equals(mBlindBoxV2PendingConfigId, mSelectGift.getBlindBoxV2ConfigId())
                || !TextUtils.equals(mBlindBoxV2RoomId, mRoomOrPostId)
                || !TextUtils.equals(mBlindBoxV2PendingSendType, mSendType)
                || !sameBlindBoxV2Recipients(mBlindBoxV2Recipients, currentRecipients))) {
            clearBlindBoxV2PendingRequest();
        }

        if (TextUtils.isEmpty(mBlindBoxV2RequestId)) {
            if (TextUtils.isEmpty(mRoomOrPostId) || "0".equals(mRoomOrPostId)
                    || currentRecipients.isEmpty()) {
                if (SendRoomMic.equals(mSendType)) {
                    HnToastUtils.showCenterToast(mMicData.isEmpty()
                            ? HnUiUtils.getString(R.string.please_select_send_no_user)
                            : HnUiUtils.getString(R.string.please_select_send_user));
                } else {
                    HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.please_select_send_user));
                }
                return;
            }
            try {
                double totalCost = Double.parseDouble(cost) * count * currentRecipients.size();
                if (!HnUserControl.getInstance().userCoinEnough(String.valueOf(totalCost))) {
                    toRecharge();
                    return;
                }
            } catch (NumberFormatException ignored) {
            }
            mBlindBoxV2RoomId = mRoomOrPostId;
            mBlindBoxV2Recipients = currentRecipients;
            mBlindBoxV2PendingGiftId = mSelectGift.getGiftId();
            mBlindBoxV2PendingConfigId = mSelectGift.getBlindBoxV2ConfigId();
            mBlindBoxV2PendingSendType = mSendType;
            mBlindBoxV2RequestId = UUID.randomUUID().toString();
        }
        setSendButtonState(false);
        if (mBlindBoxV2DetailLoaded) {
            drawBlindBoxV2InRoom();
        } else {
            mBlindBoxV2Biz.getDetail(mBlindBoxV2PendingConfigId);
        }
    }

    private void drawBlindBoxV2InRoom() {
        if (mBlindBoxV2Biz == null || TextUtils.isEmpty(mBlindBoxV2RequestId)) return;
        mBlindBoxV2Biz.drawInRoom(mBlindBoxV2RequestId, mBlindBoxV2PendingConfigId,
                mBlindBoxV2RoomId, mBlindBoxV2Recipients);
    }

    private List<HnBlindBoxV2Biz.Recipient> buildBlindBoxV2Recipients(int count) {
        List<HnBlindBoxV2Biz.Recipient> recipients = new ArrayList<>();
        if (SendRoomMic.equals(mSendType)) {
            for (TtEnterRoomMessageModel.DBean.RoomSeatBean seat : mMicData) {
                if ((mSelectAllMic || seat.isCheck()) && !TextUtils.isEmpty(seat.getUser_id())) {
                    try {
                        recipients.add(new HnBlindBoxV2Biz.Recipient(
                                Long.parseLong(seat.getUser_id()), count));
                    } catch (NumberFormatException e) {
                        HnToastUtils.showCenterToast("房间收礼人无效");
                        return null;
                    }
                }
            }
        } else if (SendRoomUser.equals(mSendType) && !TextUtils.isEmpty(mUserId)) {
            try {
                recipients.add(new HnBlindBoxV2Biz.Recipient(Long.parseLong(mUserId), count));
            } catch (NumberFormatException e) {
                HnToastUtils.showCenterToast("房间收礼人无效");
                return null;
            }
        }
        return recipients;
    }

    private boolean sameBlindBoxV2Recipients(List<HnBlindBoxV2Biz.Recipient> first,
                                             List<HnBlindBoxV2Biz.Recipient> second) {
        return TextUtils.equals(new Gson().toJson(first), new Gson().toJson(second));
    }

    private void clearBlindBoxV2PendingRequest() {
        mBlindBoxV2RequestId = null;
        mBlindBoxV2PendingGiftId = null;
        mBlindBoxV2PendingConfigId = null;
        mBlindBoxV2RoomId = null;
        mBlindBoxV2PendingSendType = null;
        mBlindBoxV2Recipients = null;
    }

    private void showWallPopWindow(String day, String url, String type, String title_gift_logo) {
        if (mActivity == null || getActivity() == null) return;
        if (rlHintRoot == null || tvHintText == null || tvQuestion == null || fivGiftLogo == null)
            return;
        dismissWallPop();
        rlHintRoot.setVisibility(View.VISIBLE);
        tvQuestion.setVisibility(TextUtils.isEmpty(url) ? View.GONE : View.VISIBLE);
        fivGiftLogo.setVisibility(TextUtils.isEmpty(title_gift_logo) ? View.GONE : View.VISIBLE);
        if (!TextUtils.isEmpty(title_gift_logo)) {
            FrescoExtKt.setControllerOriginal(fivGiftLogo, title_gift_logo);
        }
        ExtKt.onClick(tvQuestion, 1000, imageView -> {
            if (!TextUtils.isEmpty(url)) {
                String finalUrl;
                String processedUrl = url.trim();
                if (processedUrl.startsWith("http://") || processedUrl.startsWith("https://")) {
                    finalUrl = processedUrl;
                } else
                    finalUrl = NetConstant.getWebHttpUrl() + processedUrl;
                HnBoxRuleDialog.newInstance(finalUrl).show(getChildFragmentManager(), "howPlay");
            }
            return null;
        });

        if (TextUtils.isEmpty(url)) {
            rlHintRoot.setBackgroundResource(R.drawable.icon_gift_hint_bg);
        } else {
            rlHintRoot.setBackgroundResource(R.drawable.icon_gift_hint_bg_with_question);
        }

        if (HnGiftDialog.GIFT_Treasure.equals(type)) {
            tvHintText.setText(day);
        } else if (HnGiftDialog.GIFT_Wall.equals(type)) {
            tvHintText.setText(String.format(HnUiUtils.getString(R.string.wall_show_day), day));
        } else {
            tvHintText.setText(day);
        }

    }

    private List<HnGiftListModel.DBean.GiftBean.ItemsBean> prepareGiftItems(List<HnGiftListModel.DBean.GiftBean.ItemsBean> items) {
        if (items == null || items.isEmpty()) {
            return items;
        }
        List<HnGiftListModel.DBean.GiftBean.ItemsBean> redPacketItems = new ArrayList<>();
        List<HnGiftListModel.DBean.GiftBean.ItemsBean> blindBoxV2Items = new ArrayList<>();
        List<HnGiftListModel.DBean.GiftBean.ItemsBean> filteredItems = new ArrayList<>();
        for (HnGiftListModel.DBean.GiftBean.ItemsBean item : items) {
            boolean blindBoxV2 = item != null && (GIFT_BlindBoxV2.equals(item.getGoods_category())
                    || "Y".equals(item.getBlind_box_v2_flg()));
            if (!mInRoom && blindBoxV2) {
                continue;
            }
            if (item == null || TextUtils.isEmpty(mHiddenGiftId)
                    || !TextUtils.equals(mHiddenGiftId, item.getGift_id())) {
                if (item != null && (GIFT_Redpacket.equals(item.getGoods_category())
                        || RedpacketId.equals(item.getGift_id()))) {
                    redPacketItems.add(item);
                } else if (blindBoxV2) {
                    blindBoxV2Items.add(item);
                } else {
                    filteredItems.add(item);
                }
            }
        }
        // 红包、盲盒 v2、其他礼物依次展示，各组内保持接口顺序。
        redPacketItems.addAll(blindBoxV2Items);
        redPacketItems.addAll(filteredItems);
        return redPacketItems;
    }
}
