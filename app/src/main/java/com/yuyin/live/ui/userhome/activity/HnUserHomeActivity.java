package com.yuyin.live.ui.userhome.activity;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.animation.ArgbEvaluator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;

import androidx.core.content.ContextCompat;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.google.gson.Gson;

import com.hn.library.banner.convenientbanner.ConvenientBanner;
import com.hn.library.banner.convenientbanner.holder.CBViewHolderCreator;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.statusbar.HnStatusBarCompat;
import com.hn.library.svga.SVGAUtilKt;
import com.hn.library.tab.SlidingTabLayout;
import com.hn.library.utils.ClipBoardUtil;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.view.HnHeadWearContainerView;
import com.hn.library.view.edit.HnSkinCenterTextView;
import com.hn.library.view.edit.HnSkinTextView;
import com.lzy.okgo.OkGo;
import com.opensource.svgaplayer.SVGACallback;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.orhanobut.hawk.Hawk;
import com.rance.chatui.enity.IMMessageImpl;
import com.rance.chatui.enity.MessageBuilder;
import com.rance.chatui.enity.MessageInfo;
import com.rance.chatui.enity.MessageType;
import com.rance.chatui.imsdk.ChatSendMessageUtil;
import com.rance.chatui.util.MediaManager;
import com.reslibrarytwo.bean.HnChatFriendMsgBean;
import com.reslibrarytwo.bean.HnGiftSendSucceccBean;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.reslibrarytwo.event.HnGiftEvent;
import com.reslibrarytwo.event.HnSendMsgUpdataMsgListEvent;
import com.hn.library.utils.HnLevelUtil;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnFollowModel;
import com.reslibrarytwo.model.HnStringModel;
import com.reslibrarytwo.model.HnUserMessageDetailModel;
import com.reslibrarytwo.model.RelationTopModel;
import com.tencent.imsdk.v2.V2TIMMessage;
import com.umeng.socialize.ShareAction;
import com.umeng.socialize.UMShareAPI;
import com.yuyin.live.R;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.ui.chat.activity.HnChatActivity;
import com.yuyin.live.ui.community.activity.HnCommunityLookMaxImageActivity;
import com.yuyin.live.ui.user.activity.HnEditMessageActivity;
import com.yuyin.live.ui.user.activity.HnFansAndFollowActivityKt;
import com.yuyin.live.ui.user.activity.HnRecordSoundActivity;
import com.yuyin.live.ui.user.activity.HnUserForbiddenActivity;
import com.yuyin.live.ui.tab.HnScrollViewPagerAdapter;
import com.yuyin.live.base.fragment.BaseScollFragment;
import com.yuyin.live.biz.HnRelationShipBiz;
import com.yuyin.live.biz.HnUserBiz;
import com.hn.library.control.HnUserVisitBiz;
import com.yuyin.live.ui.user.dialog.HnShareDialog;
import com.yuyin.live.ui.userhome.dialog.HnUserHomeFunPop;
import com.yuyin.live.ui.skill.dialog.HnSkillSureOrderDialog;
import com.yuyin.live.ui.userhome.dialog.HnRecordSoundDialog;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.ui.fansgroup.HnFansGroupRankActivity;
import com.yuyin.live.ui.userhome.fragment.HnUserHomeAllFragment;
import com.yuyin.live.ui.userhome.fragment.HnUserHomeCommunityFragment;
import com.yuyin.live.ui.userhome.fragment.HnUserHomeGiftFragment;
import com.yuyin.live.ui.gift.dialog.HnGiftDialog;
import com.yuyin.live.ui.gift.dialog.HnGiftWallDialog;
import com.yuyin.live.ui.gift.HnOnSendGiftListener;
import com.yuyin.live.ui.relationship.HnRelationShipSelectDialog;
import com.yuyin.live.ui.relationship.model.HnRelationShipListModel;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.room.activity.HnRoomReportActivity;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;
import com.yuyin.live.widget.HnBannerImageHolderView;
import com.yuyin.live.widget.scollorlayout.ScrollableViewPagerLayout;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/**
 * https://www.jianshu.com/p/2eca433869e9
 */

public class HnUserHomeActivity extends BaseActivity implements BaseRequestStateListener, HnOnSendGiftListener {

    private final int Send_Msg = 0x10011;
    private final int Send_Msg_Hi = 0x10012;

    @BindView(R.id.mIvHead)
    FrescoImageView mIvHead;
    @BindView(R.id.mIvHeadWear)
    HnHeadWearContainerView mIvHeadWear;
    @BindView(R.id.mTvLong)
    TextView mTvLong;
    @BindView(R.id.mTvName)
    HnSkinTextView mTvName;
    @BindView(R.id.mIvService)
    ImageView mIvService;
    @BindView(R.id.mIvRichLv)
    ImageView mIvRichLv;
    @BindView(R.id.mIvMedal)
    FrescoImageView mIvMedal;
    @BindView(R.id.mIvHeadTitle)
    FrescoImageView mIvHeadTitle;
    @BindView(R.id.mIvCharmLv)
    ImageView mIvCharmLv;
    @BindView(R.id.mTvLabor)
    TextView mTvLabor;
    @BindView(R.id.mRlOrgLabor)
    RelativeLayout mRlOrgLabor;
    @BindView(R.id.mIvOrgLabor)
    FrescoImageView mIvOrgLabor;

//    @BindView(R.id.mLlLv)
//    LinearLayout mLlLv;

    @BindView(R.id.mSquareTop)
    RelativeLayout mSquareTop;
    @BindView(R.id.mRlTop)
    View mRlTop;

    private ConvenientBanner cbRelationShip;


    @BindView(R.id.mHnLoadingLayout)
    HnLoadingLayout mHnLoadingLayout;

    @BindView(R.id.mLlFuntion)
    LinearLayout mLlFuntion;
    @BindView(R.id.mTvUserName)
    AppCompatTextView mTvUserName;
    @BindView(R.id.mRlBar)
    LinearLayout mRlBar;
    @BindView(R.id.mIvBack)
    AppCompatImageButton mIvBack;
    @BindView(R.id.mIvMore)
    AppCompatImageButton mIvMore;
    @BindView(R.id.mIvEdit)
    AppCompatImageButton mIvEdit;

    @BindView(R.id.mViewTop)
    View mViewTop;

    @BindView(R.id.mLlVoice)
    LinearLayout mRlVoice;
    @BindView(R.id.mRecyclerGuard)
    RecyclerView mRecyclerGuard;
    @BindView(R.id.mSVGAImage)
    SVGAImageView mSVGAImage;
    @BindView(R.id.mTvNoLong)
    TextView mTvNoLong;


    //    @BindView(R.id.svUserHome)
//    HnMyScrollView svUserHome;
    @BindView(R.id.tvTitleOnline)
    TextView tvTitleOnline;

    @BindView(R.id.tvOrder)
    HnSkinCenterTextView tvOrder;

    @BindView(R.id.ivVoiceWave)
    ImageView ivVoiceWave;

    @BindView(R.id.tvMyFansGroup)
    ImageView tvMyFansGroup;
    @BindView(R.id.tvId)
    TextView tvId;

    @BindView(R.id.mTvFollowNum)
    TextView mTvFollowNum;
    @BindView(R.id.mTvFansNum)
    TextView mTvFansNum;
    @BindView(R.id.ivAddRelationShip)
    ImageView ivAddRelationShip;

    @BindView(R.id.mAlbumBanner)
    ConvenientBanner mAlbumBanner;
    @BindView(R.id.vsRelationShip)
    ViewStub vsRelationShip;

    @BindView(R.id.mTvChat)
    HnSkinCenterTextView mTvChat;

    @BindView(R.id.mContributionLevel)
    RecyclerView mContributionLevel;

    private String mUserId;
    private List<BaseScollFragment> mFragments = new ArrayList<>();
    private float mScrollFactor;//头部滑动距离
    private boolean canUpdateScrollUi = false;//能否更新UI
    private HnUserBiz mUserBiz;
    private HnRelationShipBiz mRelationBiz;
    private List<RelationTopModel.ListBean> mRelationShipData = new ArrayList<>();
    private boolean mRelationShipLoaded = false;

    private HnUserMessageDetailModel.DBean mUserBean;
    private HnUserHomeFunPop mPopWindow;

    private UMShareAPI mShareAPI = null;
    private ShareAction mShareAction;
    private int mStatusBarHeight = 0;

    private List<String> mGuardData = new ArrayList<>();
    private CommRecyclerAdapter mGuardAdapter;
    private boolean isFirst = true;

    private CommRecyclerAdapter mContributionListAdapter;
    private String fromSkillId = "";//是否是从技能过来的
    private String rule_url;
    private ArrayList<String> mBannerData = new ArrayList<>();

    public static void luncher(Context mActivity, String userId, String skillId) {
        if (TextUtils.isEmpty(userId) || "0".equals(userId) || "-1".equals(userId)) {
            return;
        }
        mActivity.startActivity(new Intent(mActivity, HnUserHomeActivity.class)
                .putExtra("userId", userId)
                .putExtra("pos", 0)
                .putExtra("skillId", skillId)
        );
    }

    public static void luncher(Context mActivity, String userId) {
        luncher(mActivity, userId, 0);
    }

    public static void luncher(Context mActivity, String userId, int pos) {
        if (TextUtils.isEmpty(userId) || "0".equals(userId) || "-1".equals(userId)) {
            return;
        }
        mActivity.startActivity(new Intent(mActivity, HnUserHomeActivity.class)
                .putExtra("userId", userId)
                .putExtra("pos", pos)
        );
    }

    private Handler mHandler = new Handler() {
        @Override
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            if (isFinishing() || !mActivityOnResume) return;
            if (Send_Msg == msg.what) {
                getMessageNotify();
            } else if (Send_Msg_Hi == msg.what) {
                HnUserControl.getInstance().sayHi(HnUserControl.getInstance().SAYHI_Type_Profile, mUserId, "", "");
            }
        }
    };

    @Override
    public int getContentViewId() {
        return R.layout.activity_user_home;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {

        mHnLoadingLayout.setStatus(HnLoadingLayout.Success);
        setShowTitleBar(false);
        setImmersionStatue();
        mStatusBarHeight = addLinearStatusBar(mViewTop);
        mUserBiz = new HnUserBiz(this);
        mUserBiz.setListener(this);
        mRelationBiz = new HnRelationShipBiz();
        mRelationBiz.setListener(this);

        mUserId = getIntent().getStringExtra("userId");

        fromSkillId = getIntent().getStringExtra("skillId");

        mShareAPI = UMShareAPI.get(this);
        mShareAction = new ShareAction(this);

        initListener();
        initRefresh();
        initPop();
        initRv();

        // mTvFansNum.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/DIN_Alternate_Bold.ttf"));
        initGuardAdapter();

        if (HnUserControl.getInstance().isMe(mUserId)) {
            mLlFuntion.setVisibility(View.GONE);
            mIvMore.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.icon_shared));
            mIvEdit.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.icon_editor2));
        } else {
            mIvMore.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.icon_userhome_more_white));
            mIvEdit.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.icon_userhome_unfollow_white));
            mHandler.sendEmptyMessageDelayed(Send_Msg, 5 * 1000);
        }
        //  getSupportFragmentManager().beginTransaction().replace(R.id.mFrameLayout,mFragments.get(0)).commitAllowingStateLoss();

        if("Y".equals(HnUserControl.getInstance().getUserInfo().getUser_teenagers_flg())){
            mTvChat.setVisibility(View.GONE);
        }
    }

    private List<Integer> mContributionData = new ArrayList<>();

    private void initRv() {

        //初始化贡献等级List
        mContributionListAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                ((ImageView) holder.getView(R.id.mLvIcon)).setImageResource(mContributionData.get(position));
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.item_contribution_list;
            }

            @Override
            public int getItemCount() {
                return mContributionData.size();
            }
        };

        mContributionLevel.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        mContributionLevel.setAdapter(mContributionListAdapter);
    }

    private void initRefresh() {
//        svUserHome.setOnScrollChanged(new HnMyScrollView.OnScrollChanged() {
//            @Override
//            public void onScroll(int l, int t, int oldl, int oldt) {
//                HnLogUtils.e("HnUserHomeActivity","t:"+t+",mScrollFactor:"+mScrollFactor + "，t / mScrollFactor=" + (t / mScrollFactor));
//                if (t / mScrollFactor > 1){
//                    mRlBar.setBackgroundColor((Integer) new ArgbEvaluator()
//                            .evaluate(1, Color.TRANSPARENT, getResources().getColor(R.color.main_toolbar_color)));
//                }else {
//                    mRlBar.setBackgroundColor((Integer) new ArgbEvaluator()
//                            .evaluate(t / mScrollFactor, Color.TRANSPARENT, getResources().getColor(R.color.main_toolbar_color)));
//                }
//                if (t > mScrollFactor){
//                    if (canUpdateScrollUi || mUserBean == null) return;
//                    HnStatusBarCompat.changeToLightStatusBar(HnUserHomeActivity.this);
//                    mTvUserName.setText(mUserBean.getUser_nickname());
//                    mIvBack.setImageResource(R.drawable.ic_back_black);
//                    if (!HnUserControl.getInstance().isMe(mUserId)) {
//                        mIvMore.setImageResource(R.drawable.icon_userhome_more);
//                    } else {
//                        mIvMore.setImageResource(R.drawable.icon_shared_black);
//                        mIvEdit.setImageResource(R.drawable.icon_editor_black);
//                    }
//                    setFollowState(mUserBean.getUser_follow_flg(),false);
//                    canUpdateScrollUi = true;
//                }else {
//                    if (!canUpdateScrollUi || mUserBean == null) return;
//                    HnStatusBarCompat.cancelLightStatusBar(HnUserHomeActivity.this);
//                    mTvUserName.setText("");
//                    mIvBack.setImageResource(R.drawable.ic_back_white);
//                    if (!HnUserControl.getInstance().isMe(mUserId)) {
//                        mIvMore.setImageResource( R.drawable.icon_userhome_more_white);
//                    } else {
//                        mIvMore.setImageResource(R.drawable.icon_shared);
//                        mIvEdit.setImageResource(R.drawable.icon_editor2);
//                    }
//                    setFollowState(mUserBean.getUser_follow_flg(),true);
//                    canUpdateScrollUi = false;
//                }
//            }
//        });
    }


    public void getMessageNotify() {
        HnHashMap map = new HnHashMap();
        map.put("to_user_id", mUserId);
        map.put("category", "stay_chat");
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_MESSAGE_NOTIFICATIONSEND))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {

                    }
                });
    }

    private void initRelationShip() {
        HnUserHomeAllFragment relationFragment = getUserHomeRelationFragment();
        if (relationFragment != null) {
            relationFragment.updateRelationData(mRelationShipData);
        }
        /*
        if (update) {
            try {
                if (cbRelationShip != null) {
                    cbRelationShip.notifyDataSetChanged();
                }
            } catch (Exception e) {
            }
            return;
        }

        if (mRelationShipData == null || mRelationShipData.isEmpty()) {
            if (HnUserControl.getInstance().isMe(mUserId)) {
                if (ivAddRelationShip != null) {
                    ivAddRelationShip.setVisibility(View.GONE);
                }
            } else {
                if (ivAddRelationShip != null) {
                    ivAddRelationShip.setVisibility(View.VISIBLE);
                }
            }
            return;
        }
       if (ViewExtKt.haveNotInflated(vsRelationShip)) {
            if (ivAddRelationShip != null) {
                ivAddRelationShip.setVisibility(View.GONE);
            }
            View view = vsRelationShip.inflate();
            cbRelationShip = view.findViewById(R.id.cbRelationShip);
            if (mRelationShipData.size() > 1) {
                cbRelationShip.startTurning();
            } else {
                cbRelationShip.stopTurning();
            }
            cbRelationShip.setPages(new CBViewHolderCreator() {
                @Override
                public Holder createHolder(View itemView) {
                    return new HnBannerUserHomeRelationShipView(itemView, new HnBannerUserHomeRelationShipView.OnUserHeadClickListener() {
                        @Override
                        public void onHeadClick(String userId) {
                            HnUserHomeActivity.luncher(HnUserHomeActivity.this, userId);
                        }
                    });
                }

                @Override
                public int getLayoutId() {
                    return R.layout.banner_user_home_relationship;
                }
            }, mRelationShipData)
                    .setPageIndicatorAlign(ConvenientBanner.PageIndicatorAlign.CENTER_HORIZONTAL, HnDimenUtil.dp2px(this, 6))
                    .setPageIndicator(new int[]{R.drawable.indicator_normal, R.drawable.icon_banner_select}, HnDimenUtil.dp2px(this, 1))
                    .setOnItemClickListener(position -> {
                        if (mRelationShipData == null || mRelationShipData.isEmpty() || isFinishing()
                                || position < 0 || position >= mRelationShipData.size()) {
                            return;
                        }
                        if (HnUserControl.getInstance().isMe(mUserId)) {
                            HnRelationShipMyHaveDialog.Companion.getInstance(mUserId, space_url).show(getSupportFragmentManager());
                        } else {
                            HnRelationShipHisDialog.Companion.getInstance(
                                    mUserId, mUserBean.getUser_avatar(), mUserBean.getUser_nickname(), space_url
                            ).show(getSupportFragmentManager());
                        }
                    });
        }*/
    }

    public void updateRelationShipData() {
        if (mRelationBiz != null && mUserBean != null && mUserBean.isAllow_patted_relation()) {
            mRelationBiz.getRelationTop(mUserId);
        }
    }

    private void initGuardAdapter() {
        mGuardAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position < mGuardData.size()) {
                    holder.getView(R.id.mIvGuardHead).setVisibility(View.VISIBLE);
                    FrescoConfig.getGlideGifController(HnUserHomeActivity.this, holder.getView(R.id.mIvGuardHead), mGuardData.get(position));
                } else {
                    holder.getView(R.id.mIvGuardHead).setVisibility(View.GONE);
                }
                holder.setImageResource(R.id.mIvGuardNo, position == 0 ? R.drawable.icon_userhome_guard_no1 :
                        (position == 1 ? R.drawable.icon_userhome_guard_no2 : R.drawable.icon_userhome_guard_no3));
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_user_home_guard_head;
            }

            @Override
            public int getItemCount() {
                return 3;
            }
        };
        mRecyclerGuard.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        mRecyclerGuard.setHasFixedSize(true);
        mRecyclerGuard.setAdapter(mGuardAdapter);
        mGuardAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (mUserBean == null) return;
                isFirst = false;
                HnUserHomeGuardActivity.luncher(HnUserHomeActivity.this, mUserBean.getUser_nickname(),
                        mUserBean.getUser_id(), mUserBean.getUser_avatar());
            }
        });

    }

    private void updataRankHead(String rankHead) {
        mGuardData.clear();
        if (!TextUtils.isEmpty(rankHead)) {
            mGuardData.addAll(Arrays.asList(rankHead.split(",")));
        }
        if (mGuardAdapter != null) mGuardAdapter.notifyDataSetChanged();
    }

    private void initPop() {
        if (mPopWindow == null) {
            mPopWindow = new HnUserHomeFunPop(this);
            mPopWindow.setOnItemClickListener(new HnUserHomeFunPop.OnItemClickListener() {
                @Override
                public void itemClick(String name, String type) {
                    if (HnUserHomeFunPop.Black.equals(type)) {
                        if (mUserBean == null) return;
                        if ("N".equals(mUserBean.getUser_black_flg())) {
                            CommDialog.newInstance(HnUserHomeActivity.this).setClickListen(new CommDialog.TwoSelDialog() {
                                @Override
                                public void leftClick() {

                                }

                                @Override
                                public void rightClick() {
                                    setBlack();
                                }
                            })
                                    .setContent(HnUiUtils.getString(R.string.user_home_black_content))
                                    .showDialog();
                        } else {
                            setBlack();
                        }
                    } else if (HnUserHomeFunPop.Report.equals(type)) {
                        if (mUserBean == null) return;
                        HnRoomReportActivity.luncher(HnUserHomeActivity.this, mUserId, mUserBean.getUser_nickname(), false);
                    } else if ((HnUserHomeFunPop.Ban.equals(type))) {
                        if (mUserBean == null) return;
                        HnUserForbiddenActivity.luncher(HnUserHomeActivity.this, mUserBean.getUser_id(), mUserBean.getUser_nickname());
                    } else {
                        if (mUserBean == null || mUserBean.getShare() == null) return;
                        HnShareDialog.newInstance(mShareAction, mUserBean.getShare().getTitle(), mUserBean.getShare().getContent(),
                                mUserBean.getShare().getImage(), mUserBean.getShare().getUrl(), HnShareDialog.ShareTypeProfile, mUserId).show(getSupportFragmentManager(), "share");
                    }
                }

                @Override
                public void dismissLis() {
                }
            });
        }
    }

    private void setBlack() {
        HnUserControl.getInstance().setBlackState(mUserId, mUserBean.getUser_black_flg(), new HnUserControl.OnUserFollowListener() {
            @Override
            public void onSuccess(String uid, String state, Object response) {
                if (isFinishing() || !mUserId.equals(uid)) return;
                if ("Y".equals(state)) {
                    mUserBean.setUser_black_flg("N");
                } else {
                    mUserBean.setUser_black_flg("Y");
                }
                setTipDialog("操作成功", HnTipDialog.Builder.ICON_TYPE_SUCCESS);
            }

            @Override
            public void onError(int errCode, String msg) {
                if (isFinishing()) return;
                HnToastUtils.showCenterToast(msg);
            }
        });
    }

    public HnUserMessageDetailModel.DBean getUserInfo() {
        return mUserBean;
    }

    public void refreshComplete() {
    }


    @BindView(R.id.scrollable_layout)
    ScrollableViewPagerLayout mScrollableLayout;
    @BindView(R.id.mViewPager)
    ViewPager mViewPager;
    @BindView(R.id.mSlidTab)
    SlidingTabLayout mSlidTab;


    protected List<HnTabCateBean> mTitles = new ArrayList<>();
    private boolean mUserHomeTabsInitialized = false;
    private boolean mAllowPattedRelationTab = false;

    private void initUserHomeTabs(boolean allowPattedRelation) {
        if (mUserHomeTabsInitialized && mAllowPattedRelationTab == allowPattedRelation) {
            return;
        }

        int currentItem = mViewPager == null ? 0 : mViewPager.getCurrentItem();
        if (mUserHomeTabsInitialized && mViewPager != null) {
            mViewPager.setAdapter(null);
            try {
                androidx.fragment.app.FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
                for (BaseScollFragment fragment : mFragments) {
                    if (fragment != null && fragment.isAdded()) {
                        transaction.remove(fragment);
                    }
                }
                transaction.commitNowAllowingStateLoss();
            } catch (Exception e) {
            }
        }

        mAllowPattedRelationTab = allowPattedRelation;
        mUserHomeTabsInitialized = true;

        mTitles.clear();
        mFragments.clear();
        mTitles.add(new HnTabCateBean(mUserId, "资料"));
        mFragments.add(HnUserHomeCommunityFragment.newInstance(mUserId));
        if (allowPattedRelation) {
            mTitles.add(new HnTabCateBean(mUserId, "关系"));
            mFragments.add(HnUserHomeAllFragment.newInstance(mUserId));
        }

//        if (HnUserControl.getInstance().isMe(mUserId)) {
//            mTitles.add(new HnTabCateBean(mUserId, "礼物墙"));
//            mFragments.add(HnUserHomeGiftFragment.newInstance(mUserId));
//        }
        mTitles.add(new HnTabCateBean(mUserId, "礼物墙"));
        mFragments.add(HnUserHomeGiftFragment.newInstance(mUserId));

        HnScrollViewPagerAdapter adapter = new HnScrollViewPagerAdapter(getSupportFragmentManager(), mFragments, mTitles);
        int targetItem = Math.min(currentItem, mFragments.size() - 1);
        targetItem = Math.max(targetItem, 0);
        mScrollableLayout.getHelper().setCurrentScrollableContainer(mFragments.get(targetItem));
        mViewPager.setOffscreenPageLimit(mFragments.size());
        mViewPager.setAdapter(adapter);
        mSlidTab.setViewPager(mViewPager);
        mViewPager.setCurrentItem(targetItem);
        mSlidTab.setCurrentTab(targetItem);
        setCheckTitle(targetItem);
    }

    private HnUserHomeCommunityFragment getUserHomeCommunityFragment() {
        if (mFragments.isEmpty() || !(mFragments.get(0) instanceof HnUserHomeCommunityFragment)) {
            return null;
        }
        return (HnUserHomeCommunityFragment) mFragments.get(0);
    }

    private HnUserHomeAllFragment getUserHomeRelationFragment() {
        for (BaseScollFragment fragment : mFragments) {
            if (fragment instanceof HnUserHomeAllFragment) {
                return (HnUserHomeAllFragment) fragment;
            }
        }
        return null;
    }

    private void loadRelationShipDataIfNeed(boolean force) {
        if (mUserBean == null || !mUserBean.isAllow_patted_relation() || mRelationBiz == null) {
            return;
        }
        if (!force && mRelationShipLoaded) {
            initRelationShip();
            return;
        }
        mRelationBiz.getRelationTop(mUserId);
    }

    private void initListener() {
        mHnLoadingLayout.setEmptyImage(R.drawable.icon_def_empty).setEmptyText("用户不存在");
        mHnLoadingLayout.setErrorImage(R.drawable.icon_def_empty).setErrorText("用户不存在");
        mHnLoadingLayout.setOnReloadListener(new HnLoadingLayout.OnReloadListener() {
            @Override
            public void onReload(View v) {
                getInitData();
            }
        });

        mIvBack.setImageResource(R.drawable.ic_back_white);
        mIvMore.setImageResource(R.drawable.icon_userhome_more_white);
        getHeadHeight();
        mSVGAImage.setCallback(new SVGACallback() {
            @Override
            public void onPause() {

            }

            @Override
            public void onFinished() {
                if (isFinishing() || mSVGAImage == null) return;
                mSVGAImage.stopAnimation(true);
                mSVGAImage.clearAnimation();
                mSVGAImage.setVisibility(View.GONE);
            }

            @Override
            public void onRepeat() {

            }

            @Override
            public void onStep(int frame, double percentage) {

            }
        });


        mScrollableLayout.setOnScrollListener((currentY, maxY) -> {

            mScrollFactor = 10 * currentY * 0.1f / maxY;

            mRlBar.setBackgroundColor((Integer) new ArgbEvaluator()
                    .evaluate(Math.min(1, mScrollFactor),
                            Color.TRANSPARENT, getResources().getColor(R.color.main_toolbar_color)));


            if (mScrollFactor > 0.5f) {
                if (canUpdateScrollUi || mUserBean == null) return;
                HnStatusBarCompat.changeToLightStatusBar(HnUserHomeActivity.this);
                mTvUserName.setText( HnColorfulNicknameUtil.buildNickname(mUserBean.getUser_nickname(), mUserBean.getUser_colorful_nickname()));
                mIvBack.setImageResource(R.drawable.ic_back_black);
                if (!HnUserControl.getInstance().isMe(mUserId)) {
                    mIvMore.setImageResource(R.drawable.icon_userhome_more);
                } else {
                    mIvMore.setImageResource(R.drawable.icon_shared);
                    mIvEdit.setImageResource(R.drawable.icon_editor2);
                }
                setFollowState(mUserBean.getUser_follow_flg(), false);
                canUpdateScrollUi = true;
            } else {
                if (!canUpdateScrollUi || mUserBean == null) return;
                HnStatusBarCompat.cancelLightStatusBar(HnUserHomeActivity.this);
                mTvUserName.setText("");
                mIvBack.setImageResource(R.drawable.ic_back_white);
                if (!HnUserControl.getInstance().isMe(mUserId)) {
                    mIvMore.setImageResource(R.drawable.icon_userhome_more_white);
                } else {
                    mIvMore.setImageResource(R.drawable.icon_shared);
                    mIvEdit.setImageResource(R.drawable.icon_editor2);
                }
                setFollowState(mUserBean.getUser_follow_flg(), true);
                canUpdateScrollUi = false;
            }

        });


        mViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
                setCheckTitle(position);
                mScrollableLayout.getHelper().setCurrentScrollableContainer(mFragments.get(position));
                if (mScrollFactor < 1 && position < mFragments.size()) {
                    mFragments.get(position).gotoTop();
                }
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });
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
    public void getInitData() {
        if (mUserBiz != null) {
            mUserBiz.getUserMessageDetail(mUserId, "N");
        }
    }

    public void setIsFirst(boolean isFirst) {
        this.isFirst = isFirst;
    }

    @Override
    protected void onPause() {
        super.onPause();
//        HnTracking.INSTANCE.onPageEnd(HnTrackingConstant.Companion.getUSER_HOME_PAGE_Hn(), random);
        MediaManager.pause();
        MediaManager.release();
        isPlayPause = false;
        isPlayVoice = false;
        if (mAlbumBanner != null) {
            mAlbumBanner.stopTurning();
        }
        if (mUserBean == null) return;
        updateVoiceState();
    }

    @Override
    protected void onResume() {
        super.onResume();
        random = HnTracking.INSTANCE.getRandomStr();
//        HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getUSER_HOME_PAGE_Hn(), random);
        if (!isFirst) {
            if (mUserBiz != null) mUserBiz.getUserMessageDetail(mUserId, "Y");
        }
        if (mAlbumBanner != null && mBannerData.size() > 1) {
            mAlbumBanner.startTurning();
        }

    }
    private boolean isChecking = false;
    @Override
    protected void onStop() {
        super.onStop();
        isChecking = false;
        OkGo.cancelTag(OkGo.getInstance().getOkHttpClient(), "strangerMsg");
        if (mHandler != null) mHandler.removeMessages(Send_Msg);
        if (mHandler != null) mHandler.removeMessages(Send_Msg_Hi);
    }

    @OnClick({R.id.mTvChat, R.id.mTvGift, R.id.mLlVoice, R.id.ivVoiceWave, R.id.mTvLong,
            R.id.mIvBack, R.id.mIvMore, R.id.mIvEdit, R.id.tvId, R.id.mTvFollowNum,
            R.id.mTvFollow, R.id.mTvFansNum, R.id.mTvFans, R.id.tvMyFansGroup,
            R.id.tvOrder, R.id.mRlInRoom, R.id.ivAddRelationShip,R.id.mIvHead})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.ivAddRelationShip:
                if (mUserBean != null && !TextUtils.isEmpty(mUserBean.getUser_avatar())) {
//                    HnRelationShipSelectDialog
//                            .Companion.getInstance(mUserId, mUserBean.getUser_avatar(), mUserBean.getUser_nickname(), rule_url)
//                            .show(getSupportFragmentManager());
                }
                break;
            case R.id.mRlInRoom:
            case R.id.mIvHead:
                if (mUserBean == null
                        || TextUtils.isEmpty(mUserBean.getRoom_id())
                        || "0".equals(mUserBean.getRoom_id())
                        || HnUserMessageDetailModel.ROOM_TYPE_Music_Game.equals(mUserBean.getRoom_type()))
                    return;
                if (HnUserMessageDetailModel.ROOM_TYPE_Music_Team.equals(mUserBean.getRoom_type())) {
                    enterRoom();
                } else if (HnUserMessageDetailModel.ROOM_TYPE_Live.equals(mUserBean.getRoom_type())) {
                    //进入直播间
                    HnRoomEnterActivity.actionStart(this, HnTrackingConstant.Companion.getENTER_ROOM_USER_HOME_PAGE(), mUserBean.getRoom_id(), false, "", mUserBean.getUser_id());
                } else if (mUserBean.getUser_enter_room() != null
                        && !"0".equals(mUserBean.getUser_enter_room().getRoom_id())
                        && "Y".equals(mUserBean.getUser_enter_room().getRoom_open_flg())) {
                    HnRoomEnterActivity.actionStart(this, HnTrackingConstant.Companion.getENTER_ROOM_USER_HOME_PAGE(), mUserBean.getUser_enter_room().getRoom_id(), false,
                            mUserBean.getUser_enter_room().getRoom_user_id(), mUserBean.getUser_id());
                }
                break;
            case R.id.tvOrder:
                if (mUserBean == null || mUserBean.getTechnician_list() == null || mUserBean.getTechnician_list().size() <= 0) {
                    HnToastUtils.showCenterToast("该用户暂时还没有技能");
                    return;
                }
                if (mUserBean.getTechnician_list().get(0) == null) return;
                if (TextUtils.isEmpty(fromSkillId)) {
                    HnSkillSureOrderDialog
                            .newInstance(mUserBean.getTechnician_list().get(0).getUser_id(), mUserBean.getTechnician_list().get(0).getTechnician_id())
                            .show(getSupportFragmentManager(), "");
                } else {
                    HnSkillSureOrderDialog
                            .newInstance(mUserBean.getUser_id(), fromSkillId)
                            .show(getSupportFragmentManager(), "");
                }

                break;
            case R.id.tvMyFansGroup:
                if (mUserBean != null) {
                    HnFansGroupRankActivity.Companion.actionStart(
                            HnUserHomeActivity.this,
                            mUserBean.getUser_id(), mUserBean.getUser_nickname());
                }
                break;
//            case R.id.mIvHead:
//                if (mUserBean != null && !TextUtils.isEmpty(mUserBean.getUser_avatar())) {
//                    List<String> list = new ArrayList<>();
//                    list.add(mUserBean.getUser_avatar());
//                    HnCommunityLookMaxImageActivity.luncher(this, list, 0);
//                }
//                break;
            case R.id.mTvFollowNum:
            case R.id.mTvFollow:
                HnFansAndFollowActivityKt.startFansAndFollowActivity(this, mUserId, 0);
                break;
            case R.id.mTvFansNum:
            case R.id.mTvFans:
                HnFansAndFollowActivityKt.startFansAndFollowActivity(this, mUserId, 1);

                break;
            case R.id.tvId:
                ClipBoardUtil.copyText(this, tvId.getText().toString());
                break;
            case R.id.mTvNoLong:
            case R.id.mLlVoice:
                if (mUserBean == null) return;
                if (Hawk.contains(HnConstants.Setting.IS_IN_CALL_VOICE)) {
                    if (Hawk.get(HnConstants.Setting.IS_IN_CALL_VOICE)) {
                        HnToastUtils.showCenterToast("当前正在通话中，结束通话再来吧");
                        return;
                    }
                }
                if (mUserBean == null) return;
                if (HnUserControl.getInstance().isMe(mUserBean.getUser_id())) {
                    if (!TextUtils.isEmpty(mUserBean.getUser_voice_intro())) {
                        isPlayPause = true;
                        setVoice();
                        MediaManager.pause();
                    }else {
                        HnRecordSoundDialog.newInstance()
                                .setOnDismissListener(new HnRecordSoundDialog.OnDismissListener() {
                                    @Override
                                    public void onDismiss(String url, String time) {
                                        getInitData();
                                    }
                                })
                                .show(getSupportFragmentManager(), "recordSoundDialog");
                    }
                }
//                if (TextUtils.isEmpty(mUserBean.getUser_voice_intro()) && HnUserControl.getInstance().isMe(mUserBean.getUser_id())) {
//                    startActivityForResult(new Intent(this, HnRecordSoundActivity.class), HnRecordSoundActivity.REQUEST_CODE);
//                }
                break;


            case R.id.ivVoiceWave:
            case R.id.mTvLong:
                if (mUserBean == null) return;
                if (Hawk.contains(HnConstants.Setting.IS_IN_CALL_VOICE)) {
                    if (Hawk.get(HnConstants.Setting.IS_IN_CALL_VOICE)) {
                        HnToastUtils.showCenterToast("当前正在通话中，结束通话再来吧");
                        return;
                    }
                }
                playVoice();
                break;
            case R.id.mIvMore:
                if (mUserBean == null) return;
                if (HnUserControl.getInstance().isMe(mUserId)) {
//                    if (mUserBean == null || mUserBean.getShare() == null) return;
//                    HnShareDialog.newInstance(mShareAction, mUserBean.getShare().getTitle(), mUserBean.getShare().getContent(),
//                            mUserBean.getShare().getImage(), mUserBean.getShare().getUrl(), HnShareDialog.ShareTypeProfile, mUserId).show(getSupportFragmentManager(), "share");
                } else {
                    initPop();
                    mPopWindow.setBlack(mUserBean.getUser_black_flg(), HnUserControl.getInstance().isMe(mUserId));
                    mPopWindow.showUp(view, mUserBean.getUser_black_flg());
                }
                break;
            case R.id.mIvBack:
                finish();
                break;
            case R.id.mTvChat:
                if (mUserBean == null) return;
                if (isChecking) return;
                isChecking = true;
                HnHashMap mParam = new HnHashMap();
                mParam.put("toUserId", mUserId);
                final Activity act = this;
                OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl("/user/call/strangerMsg"))
                        .params(mParam)
                        .tag("strangerMsg")
                        .execute(new JsonCallback<BaseResponseModel>() {
                            @Override
                            public void onRequestSuccess(BaseResponseModel model, String response) {
                                if (act.isDestroyed() || act.isFinishing()) return;
                                HnChatActivity.luncher(act, new HnChatFriendMsgBean(mUserId,
                                        mUserBean.getUser_avatar(),
                                        mUserBean.getUser_nickname(),
                                        mUserBean.getUser_frame_source(),
                                        mUserBean.getUser_bubble_info()
                                ), false);
                            }

                            @Override
                            public void onRequestFailure(int code, String msg) {
                                isChecking = false;
                                HnToastUtils.showToastShort(TextUtils.isEmpty(msg) ? "请稍后再试" : msg);
                            }
                        });
                break;
            case R.id.mTvGift:
                if (mUserBean == null) return;
                HnGiftDialog.newInstance(null, mUserId, mUserBean.getUser_nickname(),
                        mUserBean.getUser_avatar(), null, HnGiftDialog.SendUser, false)
                        .setOnSendGiftListener(this).show(getSupportFragmentManager(), "gift");
                break;
            case R.id.mIvEdit:
                if (mUserBean == null) return;
                if (HnUserControl.getInstance().isMe(mUserBean.getUser_id())) {
                    openActivity(HnEditMessageActivity.class);
                } else {
                    doOnFollowClicked();
                }
                break;
        }
    }

    public void enterRoom() {
        OkGo.<HnStringModel>post(NetConstant.setHttpUrl(HnUrl.USER_USER_INVITE_CODEUSER))
                .params("team_id", mUserBean.getRoom_id())
                .params("user_id", mUserBean.getUser_id())
                .isMultipart(true)
                .execute(new JsonCallback<HnStringModel>() {
                    @Override
                    public void onRequestSuccess(HnStringModel model, String response) {
                        if (isFinishing()) return;
                        if (model.getD() != null) {
                            //可进入
                            if ("game".equals(model.getD().getCategory())) {
                                //进入进入游戏房
//                                HnGameEnterActivity.actionStart(HnUserHomeActivity.this, HnTrackingConstant.Companion.getENTER_ROOM_USER_HOME_PAGE(), model.getD().getGame_id() + "", "", false);
//                                HnGameEnterActivity.luncher(HnUserHomeActivity.this,model.getD().getGame_id()+"","",false);
                            } else if ("team".equals(model.getD().getCategory())) {
                                //进入组队房
//                                HnRoomEnterUtil.inviteTeamTrack(HnUserHomeActivity.this, HnTrackingConstant.Companion.getENTER_ROOM_USER_HOME_PAGE(), model.getD().getTeam_id() + "", HnRoomFloatBean.ROOM_Type_MusicTeam, HnMusicBiz.TEAM_ROOM_Profile, false);
                            } else {
                                HnToastUtils.showCenterToast(model.getD().getMsg());
                            }
                        } else {
                            HnToastUtils.showCenterToast("当前房间不可进入");

                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        HnToastUtils.showCenterToast(msg);
                    }
                });
    }

    private void sendGiftSuccess(HnGiftSendSucceccBean bean) {
        if (isFinishing()) return;
        HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.send_gift_success));

        if (mUserBean == null) return;
        if (HnUserControl.getInstance().isMe(mUserId)) return;
        IMMessageImpl giftMessage = MessageBuilder.createGiftMessage(mUserId, MessageType.P2P, bean);
        giftMessage.setReadType(MessageType.READ_NORAML);
        giftMessage.setToUser(new IMMessageImpl.UserBean(mUserBean.getUser_avatar(), mUserId, mUserBean.getUser_nickname()));
        giftMessage.setFromUser(new IMMessageImpl.UserBean(HnUserControl.getInstance().getUserAvatar(), HnUserControl.getInstance().getUserId(), HnUserControl.getInstance().getUserName()));

        MessageInfo messageInfo = new MessageInfo(giftMessage);
        ChatSendMessageUtil.getInstence().sendP2PMessage(mUserId, messageInfo, true, new ChatSendMessageUtil.OnMessageSendListener() {
            @Override
            public void onSuccess(MessageInfo messageInfo, V2TIMMessage msg, String isStranger) {
                messageInfo.getImMessage().setTime(msg.getTimestamp());
                HnSendMsgUpdataMsgListEvent mSendMsg = new HnSendMsgUpdataMsgListEvent(messageInfo.getImMessage().getToUser().getUser_avatar(),
                        messageInfo.getImMessage().getToUser().getUser_nickname(), messageInfo.getImMessage().getTime(),
                        messageInfo.getContent(), mUserId);
                mSendMsg.setContent("送了" + messageInfo.getImMessage().getGift().getGiftNum() + "个" + messageInfo.getImMessage().getGift().getGiftName());
                EventBus.getDefault().post(mSendMsg);
            }

            @Override
            public void onFailure(int code, String desc, V2TIMMessage msg, MessageInfo messageInfo, boolean forbid) {

            }
        });

    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mUserBiz == null) return;
        if (mRelationBiz.RelationShipList.equals(type)) {
            RelationTopModel model = (RelationTopModel) obj;
            mRelationShipLoaded = true;
            mRelationShipData.clear();
            if (model != null && model.getD() != null) {
                List<RelationTopModel.ListBean> list = model.getD().getList();
                if (list != null && !list.isEmpty()) {
                    mRelationShipData.addAll(list);
                }
            }
            initRelationShip();
        } else if (mUserBiz.UserMessageDetail.equals(type)) {
            setLoadViewState(HnLoadingLayout.Success, mHnLoadingLayout);
            HnUserMessageDetailModel model = (HnUserMessageDetailModel) obj;
            mUserBean = model.getD();
            initUserHomeTabs(mUserBean != null && mUserBean.isAllow_patted_relation());

            //更新数据
            HnUserHomeCommunityFragment communityFragment = getUserHomeCommunityFragment();
            if (communityFragment != null) {
                communityFragment.updateUserBean(mUserBean);
            }
            loadRelationShipDataIfNeed("N".equals(response));
//            ((HnUserHomeAllFragment) mFragments.get(1)).updateUserBean(mUserBean);


           /* if (tvOrder != null) {
                if (mUserBean == null ||
                        mUserBean.getTechnician_list() == null ||
                        mUserBean.getTechnician_list().size() <= 0 ||
                        HnUserControl.getInstance().isMe(mUserBean.getUser_id())) {
                    ExtKt.visible(tvOrder, false);
                } else {
                    ExtKt.visible(tvOrder, true);
                }
            }*/

            if (model.getD().getUser_stars() > 0) {
                mContributionLevel.setVisibility(View.VISIBLE);
                mContributionData.clear();
                mContributionData.addAll(HnUserControl.getInstance().getContributionLevIcon(model.getD().getUser_stars()));
                mContributionListAdapter.notifyDataSetChanged();
            } else {
                mContributionLevel.setVisibility(View.GONE);
            }

            mBannerData.clear();
            if (mUserBean.getUser_image() != null) {
                for (HnUserMessageDetailModel.DBean.UserImageBean imageBean : mUserBean.getUser_image()) {
                    mBannerData.add(imageBean.getUser_image_url());
                }
            }
            if (mBannerData.isEmpty()) {
                mBannerData.add(mUserBean.getUser_avatar());
            }
            setBanner();

            if ("N".equals(response)) {
                if (mUserBean != null && mHandler != null) {
                    mHandler.sendEmptyMessageDelayed(Send_Msg_Hi, mUserBean.getSay_hi_stay_duration() * 1000);
                }
                setMessage();
            } else {
                tvId.setText(mUserBean.getUser_number());
                if (HnUserControl.getInstance().isGoodUserNumber(mUserBean.getUser_number(), "")) {
                    tvId.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_goodnumber_type, 0, R.drawable.icon_user_home_copy_id_white, 0);
                } else {
                    tvId.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.icon_user_home_copy_id_white, 0);
//                    tvId.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_goodnumber_type, 0, R.drawable.icon_user_home_copy_id_white, 0);

                }
                FrescoExtKt.setControllerDefUrl(mIvHead, mUserBean.getUser_avatar());
                mTvFollowNum.setText(mUserBean.getUser_follow_total());

                mTvFansNum.setText(mUserBean.getUser_fans_total());
                mTvName.setText( HnColorfulNicknameUtil.buildNickname(mUserBean.getUser_nickname(), mUserBean.getUser_colorful_nickname()));
                if ("Y".equals(mUserBean.getUser_written_off_flg()) || "Y".equals(mUserBean.getUser_login_forbid_flg())) {

//                    mRlBar.setVisibility(View.GONE);
                    mIvMore.setVisibility(View.GONE);
                    mIvEdit.setVisibility(View.GONE);
                    if ("Y".equals(mUserBean.getUser_login_forbid_flg())) {
//                        mSquareTop.setBackgroundResource(R.drawable.icon_user_home_fenghao_bg);
                        mRlTop.setBackgroundResource(R.drawable.icon_user_home_fenghao_bg);
                        mAlbumBanner.setVisibility(View.INVISIBLE);
                    }


                    mRlVoice.setVisibility(View.GONE);
                    mLlFuntion.setVisibility(View.GONE);
                    mIvMore.setVisibility(View.GONE);


//                    mLlLv.setVisibility(View.GONE);

                    mRecyclerGuard.setVisibility(View.GONE);

                    return;
                }

//                mRlBar.setVisibility(View.VISIBLE);
                mIvMore.setVisibility(View.VISIBLE);
                mIvEdit.setVisibility(View.VISIBLE);
                mTvUserName.setText(HnColorfulNicknameUtil.buildNickname(
                        canUpdateScrollUi && mUserBean != null ? mUserBean.getUser_nickname() : "",
                        canUpdateScrollUi && mUserBean != null ? mUserBean.getUser_colorful_nickname() : null));

                updataRankHead(mUserBean.getUser_rank_avatar());
                setFollowState(mUserBean.getUser_follow_flg(), true);
                updateVoiceState();
            }

            EventBus.getDefault().post(mUserBean);
        }
    }

    private void setBanner() {
        if (mBannerData.size() < 2) {
            mAlbumBanner.stopTurning();
        } else {
            mAlbumBanner.startTurning();
        }
        mAlbumBanner.setPages(new CBViewHolderCreator() {
            @Override
            public HnBannerImageHolderView createHolder(View itemView) {
                return new HnBannerImageHolderView(itemView);
            }

            @Override
            public int getLayoutId() {
                return R.layout.banner_user_home_item;
            }
        }, mBannerData)
                .setPageIndicatorAlign(ConvenientBanner.PageIndicatorAlign.CENTER_HORIZONTAL, HnDimenUtil.dp2px(this, 0))
                .setPageIndicatorAndBottomMargin(new int[]{R.drawable.indicator_normal, R.drawable.icon_banner_select}, HnDimenUtil.dp2px(this, 24));
//                .setOnItemClickListener(position -> {
//                    if (mBannerData == null || mBannerData.isEmpty() || isFinishing() || position < 0 || position >= mBannerData.size())
//                        return;
//                    HnCommunityLookMaxImageActivity.luncher(this, mBannerData, position);
//                });
    }

    private void updateVoiceState() {
        if (mUserBean == null || mTvLong == null) return;
        if (HnUserControl.getInstance().isMe(mUserBean.getUser_id())) {
            if (!TextUtils.isEmpty(mUserBean.getUser_voice_intro()) && mUserBean.getUser_voice_intro().startsWith("http")) {
//                mRlVoice.setBackground(ContextCompat.getDrawable(this, R.drawable.shape_gradient_voice_14));
                ivVoiceWave.setImageResource(R.drawable.icon_skill_voice_play_new);

                mTvLong.setText(mUserBean.getUser_voice_intro_duration() + "''");
                mTvLong.setTextColor(ContextCompat.getColor(this, R.color.comm_text_color_white));
            } else {
//                mRlVoice.setBackground(ContextCompat.getDrawable(this, R.drawable.shape_gradient_voice_14));
//                ivVoiceWave.setImageResource(R.drawable.icon_skill_voice_play_new);
                ivVoiceWave.setVisibility(View.GONE);
                mTvNoLong.setVisibility(View.VISIBLE);
                mTvLong.setVisibility(View.GONE);
                mTvNoLong.setPadding(HnDimenUtil.dp2px(this,30),0,HnDimenUtil.dp2px(this,10),0);
                mTvLong.setTextColor(ContextCompat.getColor(this, R.color.comm_text_color_white));
            }
        } else {
            if (!TextUtils.isEmpty(mUserBean.getUser_voice_intro()) && mUserBean.getUser_voice_intro().startsWith("http")) {
                mRlVoice.setVisibility(View.VISIBLE);
//                mRlVoice.setBackground(ContextCompat.getDrawable(this, R.drawable.shape_gradient_voice_14));
                ivVoiceWave.setImageResource(R.drawable.icon_skill_voice_play_new);

                mTvLong.setText(mUserBean.getUser_voice_intro_duration() + "''");
                mTvLong.setTextColor(ContextCompat.getColor(this, R.color.comm_text_color_white));
            } else {
                mRlVoice.setVisibility(View.VISIBLE);
//                mRlVoice.setBackground(ContextCompat.getDrawable(this, R.drawable.shape_gradient_voice_14));
                ivVoiceWave.setImageResource(R.drawable.icon_skill_voice_play_new);
                mTvLong.setText("00''");
                mTvLong.setTextColor(ContextCompat.getColor(this, R.color.comm_text_color_black));
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mUserBiz.UserMessageDetail.equals(type)) {
            mIvBack.setImageResource(R.drawable.ic_back_black);
            setLoadViewState(HnLoadingLayout.Error, mHnLoadingLayout);
        }
    }

    public void setMyFansGroupVisible(boolean visible) {
        if (tvMyFansGroup != null) {
//            ExtKt.visible(tvMyFansGroup, visible);
            ExtKt.visible(tvMyFansGroup, false);
        }
    }

    @BindView(R.id.mRlInRoom)
    RelativeLayout mRlInRoom;

    @BindView(R.id.mIvRoomGIf)
    ImageView mIvRoomGIf;


    private void setMessage() {
        if (mUserBean == null) {
            setLoadViewState(HnLoadingLayout.Error, mHnLoadingLayout);
            return;
        }

        //是否在房间
        if ("Y".equals(mUserBean.getUser_written_off_flg())
                || "Y".equals(mUserBean.getUser_login_forbid_flg())
                || TextUtils.isEmpty(mUserBean.getRoom_id())
                || "0".equals(mUserBean.getRoom_id())
                || mUserBean.getUser_enter_room() == null
                || "0".equals(mUserBean.getUser_enter_room().getRoom_id())) {
            mRlInRoom.setVisibility(View.GONE);
        } else {
            mRlInRoom.setVisibility(View.VISIBLE);
//            FrescoConfig.getGlideGif(this, mIvRoomGIf, R.drawable.zy_icon_party_play_gif);
        }

        tvId.setText(mUserBean.getUser_number());
        if (HnUserControl.getInstance().isGoodUserNumber(mUserBean.getUser_number(), "")) {
            tvId.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_goodnumber_type, 0, R.drawable.icon_user_home_copy_id_white, 0);
        } else {
            tvId.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.icon_user_home_copy_id_white, 0);
//            tvId.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_goodnumber_type, 0, R.drawable.icon_user_home_copy_id_white, 0);

        }
        FrescoExtKt.setControllerDefUrl( mIvHead, mUserBean.getUser_avatar());
        mIvHeadWear.loadUrl(mUserBean.getUser_frame_source(), mUserBean.getUser_avatar_frame_svga());
        mTvFollowNum.setText(mUserBean.getUser_follow_total());
        mTvFansNum.setText(mUserBean.getUser_fans_total());
        mTvName.setText( HnColorfulNicknameUtil.buildNickname(mUserBean.getUser_nickname(), mUserBean.getUser_colorful_nickname()));
        HnLevelUtil.setUserLevel(mIvCharmLv, mUserBean.getUser_charm_level(),
                mIvRichLv, mUserBean.getUser_rich_level(),
                mIvMedal, mUserBean.getUser_nobility_source(),
                mIvHeadTitle, mUserBean.getUser_title_source());

        if ("Y".equals(mUserBean.getUser_written_off_flg()) || "Y".equals(mUserBean.getUser_login_forbid_flg())) {
            if ("Y".equals(mUserBean.getUser_login_forbid_flg())) {
//                mSquareTop.setBackgroundResource(R.drawable.icon_user_home_fenghao_bg);
                mRlTop.setBackgroundResource(R.drawable.icon_user_home_fenghao_bg);
                mAlbumBanner.setVisibility(View.INVISIBLE);
            }

//            mRlBar.setVisibility(View.GONE);
            mIvMore.setVisibility(View.GONE);
            mIvEdit.setVisibility(View.GONE);
            mRlVoice.setVisibility(View.GONE);
            mLlFuntion.setVisibility(View.GONE);
            mIvMore.setVisibility(View.GONE);


//            mLlLv.setVisibility(View.GONE);

            mRecyclerGuard.setVisibility(View.GONE);
            return;
        }

//        mRlBar.setVisibility(View.VISIBLE);
        mIvMore.setVisibility(View.VISIBLE);
        mIvEdit.setVisibility(View.VISIBLE);
        HnUserHomeCommunityFragment communityFragment = getUserHomeCommunityFragment();
        if (communityFragment != null) {
            communityFragment.hideCancelAccountHint();
        }

        updateEff();


        mTvName.setText( HnColorfulNicknameUtil.buildNickname(mUserBean.getUser_nickname(), mUserBean.getUser_colorful_nickname()));
        if (TextUtils.isEmpty(mUserBean.getOrganization_name())) {
            mRlOrgLabor.setVisibility(View.GONE);
        } else {
            mRlOrgLabor.setVisibility(View.VISIBLE);
            mTvLabor.setText(mUserBean.getOrganization_name());
            FrescoExtKt.setControllerDefUrl(mIvOrgLabor, mUserBean.getOrganization_level_icon());
            if (!TextUtils.isEmpty(mUserBean.getOrganization_level_icon())) {
                FrescoExtKt.setControllerDefUrl(mIvOrgLabor, mUserBean.getOrganization_level_icon(), FrescoExtKt.Width_Size_Max);
            }
        }

        updateVoiceState();
        setFollowState(mUserBean.getUser_follow_flg(), true);
        if (HnUserControl.getInstance().isMe(mUserId)) {
            mLlFuntion.setVisibility(View.GONE);
        }

        updataRankHead(mUserBean.getUser_rank_avatar());

//        if (!TextUtils.isEmpty(mUserBean.getUser_voice_intro())
//                && mUserBean.getUser_voice_intro().startsWith("http")
//                && !HnUserControl.getInstance().isMe(mUserBean.getUser_id())) {
//            playVoice();
//        }

        if ("Y".equals(mUserBean.getUser_online_flg())) {
            tvTitleOnline.setText("在线");
            tvTitleOnline.setTextColor(Color.parseColor("#ff29eb80"));
        } else {
            tvTitleOnline.setText("近期在线");
            tvTitleOnline.setTextColor(ContextCompat.getColor(HnUserHomeActivity.this, R.color.comm_text_color_black_hs));
        }
        if ("Y".equals(mUserBean.getUser_show_new())) {
            HnLevelUtil.setNewUserIcon(mTvName, mUserBean.getUser_agent_category());
        } else {
            mTvName.setLeftDrawable(0);
        }
        mIvService.setVisibility(HnUserControl.getInstance().isSuperAdmin(mUserBean.getUser_group_flg())?View.VISIBLE:View.GONE);
    }

    private void setVoice() {
        updateVoiceState();
    }

    private void setVoicePlay() {
//        FrescoConfig.getGlideGif(this, ivVoiceWave, R.drawable.icon_white_wave_gif_big_new);
    }

    private void getHeadHeight() {
        if (mSquareTop != null) {
            mSquareTop.getViewTreeObserver().addOnGlobalLayoutListener(
                    new ViewTreeObserver.OnGlobalLayoutListener() {
                        @Override
                        public void onGlobalLayout() {
                            mScrollableLayout.setScrollMaxY(mSquareTop.getHeight() - mStatusBarHeight - HnDimenUtil.dp2px(HnUserHomeActivity.this, 50));

//                            mScrollFactor = mRlHead.getHeight();
//                            mScrollFactor = mScrollFactor * 2 / 3;
                            mSquareTop.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                        }
                    });
        }
    }


    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 11001) {
            //刷新相册
            getInitData();
        } else if (HnRecordSoundActivity.REQUEST_CODE == requestCode && data != null) {
        }
        //将数据返给SDK处理
        UMShareAPI.get(this).onActivityResult(requestCode, resultCode, data);
    }


    private boolean isPlayVoice = false;
    private boolean isPlayPause = false;

    private void playVoice() {
        if (mUserBean == null || ivVoiceWave == null) {
            HnToastUtils.showToastShort("他没有录制语音介绍哦~");
            return;
        }
        if (TextUtils.isEmpty(mUserBean.getUser_voice_intro())) {
            if (!HnUserControl.getInstance().isMe(mUserBean.getUser_id())) {
                HnToastUtils.showToastShort("他没有录制语音介绍哦~");
            }
            return;
        }
        if (isPlayVoice && !isPlayPause) {
            isPlayPause = true;
            setVoice();
            MediaManager.pause();
        } else {
            if (isPlayPause) {
                isPlayPause = false;
                setVoicePlay();
                HnUserVisitBiz.userVisit(mUserId, HnUserVisitBiz.TYPE_VOICE);
                MediaManager.resume();
            } else {
                isPlayVoice = true;
                isPlayPause = false;
                setVoicePlay();
                HnUserVisitBiz.userVisit(mUserId, HnUserVisitBiz.TYPE_VOICE);
                MediaManager.playSound(mUserBean.getUser_voice_intro(), mp -> {
                    isPlayPause = false;
                    isPlayVoice = false;
                    setVoice();
                });
            }
        }
    }


    @Override
    public void onSuccess(HnGiftSendSucceccBean bean) {
        sendGiftSuccess(bean);
    }

    @Override
    public void onWall(String mRoomOrPostId, String mUserId, String mUserName, String mUserAvater, ArrayList<TtEnterRoomMessageModel.DBean.RoomSeatBean> mMicData, String mSendType, boolean mPublicChat, boolean mInRoom, HnGiftEvent mSelectGift) {
        HnGiftWallDialog.newInstance(mRoomOrPostId, mUserId, mUserName, mUserAvater, mMicData, mSendType, mPublicChat, mInRoom, mSelectGift).setOnSendGiftListener(this)
                .show(getSupportFragmentManager(), "");
    }


    private void updateEff() {
        if (mSVGAImage == null) return;
        if (mUserBean == null || TextUtils.isEmpty(mUserBean.getUser_profile_effects_source())) {
            mSVGAImage.stopAnimation(true);
            mSVGAImage.clearAnimation();
            mSVGAImage.setVisibility(View.GONE);
        } else {
            mSVGAImage.setVisibility(View.VISIBLE);
            try {
                SVGAUtilKt.loadSVGAFromUrl(mSVGAImage, mUserBean.getUser_profile_effects_source(), new Function1<SVGAVideoEntity, Unit>() {
                    @Override
                    public Unit invoke(SVGAVideoEntity videoItem) {
                        if (mSVGAImage != null) {
                            mSVGAImage.setVideoItem(videoItem);
                            mSVGAImage.stepToFrame(0, true);
                        }
                        return null;
                    }
                }, () -> null);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void setFollowState(String followState, boolean isWhiteIcon) {
        if (isFinishing() || mIvEdit == null || mUserBean == null) return;
        if (HnUserControl.getInstance().isMe(mUserBean.getUser_id())) return;
        if ("Y".equals(followState)) {
            //关注
            if (isWhiteIcon) {
                mIvEdit.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.icon_userhome_follow_white));
            } else {
                mIvEdit.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.icon_userhome_follow_black));
            }
        } else {
            //未关注
            if (isWhiteIcon) {
                mIvEdit.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.icon_userhome_unfollow_white));
            } else {
                mIvEdit.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.icon_userhome_unfollow_black));
            }
        }
    }

    private void doOnFollowClicked() {
        if (mUserBean == null || mIvEdit == null) return;
        mIvEdit.setEnabled(false);
        HnUserControl.getInstance().setFollowState(mUserBean.getUser_id(), mUserBean.getUser_follow_flg(), new HnUserControl.OnUserFollowListener() {
            @Override
            public void onSuccess(String uid, String state, Object obj) {
                if (isFinishing() || mUserBean == null || mIvEdit == null) return;
                if (!mUserBean.getUser_id().equals(uid)) return;
                mIvEdit.setEnabled(true);
                if ("Y".equals(state)) {
                    mUserBean.setUser_follow_flg("N");
                } else {
                    mUserBean.setUser_follow_flg("Y");
                }
                setFollowState(mUserBean.getUser_follow_flg(), !canUpdateScrollUi);
                if ("N".equals(state)) {
                    HnFollowModel model = (HnFollowModel) obj;
                    HnUserControl.getInstance().setCollectRoom(HnUserHomeActivity.this, model.getD().getRoom_collect_flg(), model.getD().getRoom_id());
                }
            }

            @Override
            public void onError(int errCode, String msg) {
                if (isFinishing() || mIvEdit == null) return;
                mIvEdit.setEnabled(true);
                HnToastUtils.showCenterToast(msg);
            }
        });
    }

    public static void finisHnelf() {

    }
}
