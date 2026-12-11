package com.yuyin.live.ui.main;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.hn.library.banner.convenientbanner.ConvenientBanner;
import com.hn.library.banner.mzbanner.MZBannerView;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.ext.ExtKt;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.hn.library.utils.ClipBoardUtil;
import com.hn.library.utils.DateUtils;
import com.hn.library.utils.HnDateUtils;
import com.hn.library.utils.HnColorfulNicknameUtil;
import com.hn.library.utils.HnLevelUtil;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.HnHeadWearContainerView;
import com.hn.library.view.edit.HnSkinTextView;
import com.hn.library.view.image.HnImageView;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.bean.HnSkillUserFiveResponseBean;
import com.reslibrarytwo.model.HnBannerModel;
import com.reslibrarytwo.model.HnLoginModel;
import com.reslibrarytwo.model.HnSignDetailModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnSkillBiz;
import com.yuyin.live.live.LiveRoomStartSetMessageActivity;
import com.yuyin.live.manager.HnSuperRichConfig;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.room.activity.HnRoomSetMessageActivity;
import com.yuyin.live.track.HnTrackingConstant;
import com.yuyin.live.ui.account.activity.HnMyDotActivity;
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity;
import com.yuyin.live.ui.banner.DaDaBannerAdapter;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.community.activity.HnCommunityMyRelateActivity;
import com.yuyin.live.ui.fansgroup.HnFansGroupActivity;
import com.yuyin.live.ui.guild.activity.HnGuildRankActivity;
import com.yuyin.live.ui.invite.activity.HnInviteActivity;
import com.yuyin.live.ui.level.activity.HnMyLevelActivity;
import com.yuyin.live.ui.mall.activity.HnPersonalityMallActivity;
import com.yuyin.live.ui.mine.activity.HnMyActivityCenterActivity;
import com.yuyin.live.ui.mine.activity.HnPrivilegeActivity;
import com.yuyin.live.ui.mine.dailog.HnHomeRoomBottomDialog;
import com.yuyin.live.ui.setting.activity.HnSettingActivity;
import com.yuyin.live.ui.skill.activity.HnSkillManagerActivity;
import com.yuyin.live.ui.skill.activity.HnSkillManitoExclusiveNewActivity;
import com.yuyin.live.ui.skill.activity.HnSkillOrderLogActivity;
import com.yuyin.live.ui.skill.activity.HnSkillTaskActivity;
import com.yuyin.live.ui.skill.dialog.HnSkillQuestionDialog;
import com.yuyin.live.ui.skillauth.activity.HnSkillAuthChooseSkillActivity;
import com.yuyin.live.ui.user.activity.HnEditMessageActivity;
import com.yuyin.live.ui.user.activity.HnFansAndFollowActivityKt;
import com.yuyin.live.ui.user.activity.HnMineSignAndTaskActivity;
import com.yuyin.live.ui.user.activity.HnRoomCollectActivity;
import com.yuyin.live.ui.user.dialog.HnSignDialog;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.ui.web.HnWebServiceActivity;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/**
 */

public class HnMainMineFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {
    @BindView(R.id.mIvHead)
    FrescoImageView mIvHead;
    @BindView(R.id.mIvHeadWear)
    HnHeadWearContainerView mIvHeadWear;
    @BindView(R.id.mTvName)
    HnSkinTextView mTvName;
    @BindView(R.id.mTvId)
    HnSkinTextView mTvId;
    @BindView(R.id.mIvRichLv)
    ImageView mIvRichLv;
    @BindView(R.id.mIvCharmLv)
    ImageView mIvCharmLv;
    @BindView(R.id.mIvMedal)
    FrescoImageView mIvMedal;
    @BindView(R.id.mIvHeadTitle)
    FrescoImageView mIvHeadTitle;
    @BindView(R.id.mTvFollowNum)
    TextView mTvFollowNum;
    @BindView(R.id.mTvFansNum)
    TextView mTvFansNum;
    @BindView(R.id.mTvCommunityNum)
    TextView mTvCommunityNum;
    @BindView(R.id.mTvCollectNum)
    TextView mTvCollectNum;
    @BindView(R.id.mTvCoinNum)
    TextView mTvCoinNum;

//    @BindView(R.id.mRecycler)
//    HnMeaRecyclerView mRecycler;
    @BindView(R.id.mGridView)
    HnMeaRecyclerView mGridView;

    @BindView(R.id.tvPlayAuth)
    TextView tvPlayAuth;
    @BindView(R.id.mIvOpen)
    HnImageView mIvOpen;
    @BindView(R.id.llSkillRoot)
    LinearLayout llSkillRoot;


//    @BindView(R.id.mTvCoinName)
//    TextView mTvCoinName;
//    @BindView(R.id.mTvDotName)
//    TextView mTvDotName;
    @BindView(R.id.mTvDotNum)
    TextView mTvDotNum;


    @BindView(R.id.mRlBanner)
    RelativeLayout mRlBanner;
    @BindView(R.id.mBanner)
    MZBannerView mBanner;
    @BindView(R.id.backBg)
    FrescoImageView backBg;
    @BindView(R.id.ivSign)
    ImageView ivSign;
    @BindView(R.id.ivSetting)
    ImageView ivSetting;


    @BindView(R.id.mTvSexAndAge)
    TextView mTvSexAndAge;

    private CommRecyclerAdapter mAdapter;
    private List<String> mData = new ArrayList<>();

    private HnSkillBiz mSkillBiz;

    private List<HnBannerModel.DBean.CarouselBean> mBannerData = new ArrayList<>();

    @Override
    public int getContentViewId() {
        return R.layout.fragment_mine;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        initBanner();
        mSkillBiz = new HnSkillBiz(mActivity);
        mSkillBiz.setListener(this);


//        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false) {
//            @Override
//            public boolean canScrollVertically() {
//                return false;
//            }
//
//            @Override
//            public boolean canScrollHorizontally() {
//                return false;
//            }
//        });
        mGridView.setLayoutManager(new GridLayoutManager(mActivity, 4));

        mGridView.setHasFixedSize(true);
        initAdapter();
        mGridView.setAdapter(mAdapter);

        if (mTvId != null && mActivity != null) {
            ExtKt.onClick(mTvId, 1000, new Function1<HnSkinTextView, Unit>() {
                @Override
                public Unit invoke(HnSkinTextView hnSkinTextView) {
                    ClipBoardUtil.copyText(mActivity, HnUserControl.getInstance().getUserNumber());
                    return null;
                }
            });
        }
        if (mIvOpen != null) {
            ExtKt.onClick(mIvOpen, 800, imageView -> {
                if (mActivity == null || mActivity.isFinishing() || mSkillBiz == null) return null;
                if ("Y".equals(HnUserControl.getInstance().getUserInfo().getTechnician_user_status())) {
                    mSkillBiz.changeFiveResponseStatus();
                }
                return null;
            });
        }
//        if (llMineHeader != null){
//            llMineHeader.setBackgroundResource(HnUserControl.getInstance().getUserBgRes(HnUserControl.getInstance().getUserId()));
//        }

//        mTvDotName.setText(HnAppConfigUtil.getDotName() + ":");
//        mTvCoinName.setText(HnAppConfigUtil.getCoinName() + ":");
        if (mActivity != null) {
            mTvFollowNum.setTypeface(Typeface.createFromAsset(mActivity.getAssets(), "fonts/DIN_Alternate_Bold.ttf"));
            mTvFansNum.setTypeface(Typeface.createFromAsset(mActivity.getAssets(), "fonts/DIN_Alternate_Bold.ttf"));
            mTvCommunityNum.setTypeface(Typeface.createFromAsset(mActivity.getAssets(), "fonts/DIN_Alternate_Bold.ttf"));
            mTvCollectNum.setTypeface(Typeface.createFromAsset(mActivity.getAssets(), "fonts/DIN_Alternate_Bold.ttf"));
            mTvCoinNum.setTypeface(Typeface.createFromAsset(mActivity.getAssets(), "fonts/DIN_Alternate_Bold.ttf"));
            mTvDotNum.setTypeface(Typeface.createFromAsset(mActivity.getAssets(), "fonts/DIN_Alternate_Bold.ttf"));
        }

    }

    private void initAdapter() {
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mData.size() || position < 0) return;
                switch (mData.get(position)) {
                    case "room":
                        holder.setTextViewText(R.id.mTvItem, "房间");
                        holder.setImageResource(R.id.mIvItem, R.drawable.zy_icon_mine_room);
                        break;
                    case "hostAuth":
                        if (HnUserControl.getInstance().isAnchor()) {
                            if (!TextUtils.isEmpty(HnSuperRichConfig.getInstance().getAnchorCenterUrl())) {
                                holder.setTextViewText(R.id.mTvItem, "主播中心");
                            } else {
                                holder.setTextViewText(R.id.mTvItem, "已认证");
                            }
                        } else {
                            holder.setTextViewText(R.id.mTvItem, "主播认证");
                        }
                        holder.setImageResource(R.id.mIvItem, R.drawable.zy_icon_mine_tauth);
                        break;


//                    case "activity_center":
//                        holder.setTextViewText(R.id.mTvItem, "专属客服");
////                        holder.setTextViewText(R.id.mTvItem, "帮助与反馈");
//                        holder.setImageResource(R.id.mIvItem, R.drawable.zy_icon_mine_service);
//                        break;
                    case "skill":
                        holder.setTextViewText(R.id.mTvItem, HnUserControl.getInstance().haveSkill() ? "我的达人" : "认证达人");
                        holder.setImageResource(R.id.mIvItem, R.drawable.icon_mine_skill);
                        break;
                    case "recruitment":
                        holder.setTextViewText(R.id.mTvItem,"邀请好礼");
                        holder.setImageResource(R.id.mIvItem, com.reslibrarytwo.R.drawable.zy_icon_mine_invite);
                        break;

                    case "feedback":
                        holder.setTextViewText(R.id.mTvItem,"反馈有礼");
                        holder.setImageResource(R.id.mIvItem, com.reslibrarytwo.R.drawable.icon_feedback);
                        break;
                    case "invite":
                        holder.setTextViewText(R.id.mTvItem, R.string.mine_invite_friend);
                        holder.setImageResource(R.id.mIvItem, R.drawable.zy_icon_mine_invite);
                        break;
                    case "help":
                        holder.setTextViewText(R.id.mTvItem, "专属客服");
//                        holder.setTextViewText(R.id.mTvItem, "帮助与反馈");
                        holder.setImageResource(R.id.mIvItem, R.drawable.zy_icon_mine_service);
                        break;
                    case "setting":
                        holder.setTextViewText(R.id.mTvItem, "通用设置");
                        holder.setImageResource(R.id.mIvItem, R.drawable.zy_icon_mine_setting);
                        break;
                    case "mylevel":
                        holder.setTextViewText(R.id.mTvItem, "我的等级");
                        holder.setImageResource(R.id.mIvItem, R.drawable.zy_icon_mine_mylevel);
                        break;
                    case "fans":
                        holder.setTextViewText(R.id.mTvItem, "粉丝团");
                        holder.setImageResource(R.id.mIvItem, R.drawable.zy_icon_mine_fans);
                        break;
                    case "activityCenter"://活动中心
                        holder.setTextViewText(R.id.mTvItem, "活动中心");
                        holder.setImageResource(R.id.mIvItem, R.drawable.zy_icon_mine_activity);
                        break;
                    case "user_protocol":
                        holder.setImageResource(R.id.mIvItem, R.drawable.zy_icon_mine_user);
                        holder.setTextViewText(R.id.mTvItem, "用户协议");
                        break;
                    case "private_protocol":
                        holder.setImageResource(R.id.mIvItem, R.drawable.zy_icon_mine_private);
                        holder.setTextViewText(R.id.mTvItem, "隐私政策");
                        break;
                    case "order":
                        holder.setImageResource(R.id.mIvItem, R.drawable.zy_icon_mine_orders);
                        holder.setTextViewText(R.id.mTvItem, "下单记录");
                        break;


                }
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_mine;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position >= mData.size() || position < 0) return;
                switch (mData.get(position)) {
                    case "hostAuth"://主播认证
//                        HnToastUtils.showBottomToast("敬请期待");

                        if (!HnUserControl.getInstance().isAnchor()) {
                            String url = HnUrl.LIVE_HOST_AUTH + HnUserControl.getInstance().getUserId();
                            HnWebActivity.luncher(mActivity, "主播认证申请", url, HnBannerModel.Certificatio);
                        } else {
                            if (!TextUtils.isEmpty(HnSuperRichConfig.getInstance().getAnchorCenterUrl())) {
                                String anchorCenterUrl = HnSuperRichConfig.getInstance().getAnchorCenterUrl();
                                HnWebActivity.luncher(mActivity, "主播中心", anchorCenterUrl, HnBannerModel.AnchorCenter);
                                return;
                            }
                        }
                        break;

                    case "room":
                        if (!showCanClickTouch()) return;
                        showBottomDialog();
                        break;
                    case "user_protocol":
                        HnWebActivity.luncher(mActivity, HnUiUtils.getString(R.string.user_register_rule), HnUrl.REGISTER_AGREEMENT, HnWebActivity.Rule);
                        break;

                    case "private_protocol":
                        HnWebActivity.luncher(mActivity, HnUiUtils.getString(R.string.private_rule_title), HnUrl.PRIVACY_AGREEMENT, HnWebActivity.Rule);
                        break;

                    case "activity_center"://在线客服
                        if (mActivity == null) return;
//                        openActivity(HnFeedbackActivity.class);
                        HnWebServiceActivity.luncher(mActivity, "常见问题", HnUserControl.getInstance().getCustomerServiceUrl(), HnWebActivity.Help);
                        break;
                    case "invite":
                        HnInviteActivity.actionStart(mActivity);
                        break;
                    case "order":
                        HnSkillOrderLogActivity.luncher(mActivity, false);
                        break;
                    case "recruitment":
                        HnWebActivity.luncher(mActivity, "", HnUserControl.getInstance().getUserInfo().getActivity_invites_open_url(), HnWebActivity.Other);
                        break;
                    case "feedback": //反馈有礼
                        HnWebActivity.luncher(mActivity, "", HnUserControl.getInstance().getUserInfo().getFeedback(), HnWebActivity.Other);
                        break;
                    case "skill":
//                        HnToastUtils.showBottomToast("敬请期待");
                        if (HnUserControl.getInstance().getUserInfo() == null) return;
                        if (HnUserControl.getInstance().haveSkill()) {
                            HnSkillManagerActivity.actionStart(mActivity, HnTrackingConstant.Companion.getSKILL_APPLY_MANAGER());
                        } else {
                            HnSkillAuthChooseSkillActivity.luncher(mActivity);
                        }
                        break;
                    case "help":
                        if (HnUserControl.getInstance().getUserInfo() == null) {
                            return;
                        }
                        HnWebServiceActivity.luncher(mActivity, "常见问题", HnUserControl.getInstance().getCustomerServiceUrl(), HnWebActivity.Help);
                        break;
                    case "setting":
                        mActivity.openActivity(HnSettingActivity.class);
                        break;
                    case "mylevel":
                        openActivity(HnMyLevelActivity.class);

                        break;
                    case "fans"://粉丝团
//                        HnToastUtils.showBottomToast("敬请期待");
                        if (mActivity != null) {
                            HnFansGroupActivity.Companion.actionStart(mActivity);
                        }
                        break;
                    case "activityCenter"://活动中心
                        if (mActivity != null) {
                            HnMyActivityCenterActivity.Companion.actionStart(mActivity);
                        }
                        break;
                }
            }
        });
    }

    @Override
    public void fetchData() {
        updateUi();
        HnUserControl.getInstance().getBanner(HnConstants.BannerType.BannerMine, new HnUserControl.OnBannerListener() {
            @Override
            public void onSuccess(List<HnBannerModel.DBean.CarouselBean> banners) {
                if (banners != null && !banners.isEmpty()) {
                    if (mRlBanner != null) mRlBanner.setVisibility(View.VISIBLE);
                    mBannerData.clear();
                    mBannerData.addAll(banners);
                    if (mBanner != null) {
                        mBanner.setPages(mBannerData, () -> new DaDaBannerAdapter());
                    }
                    startBanner();

                } else {
                    if (mRlBanner != null) mRlBanner.setVisibility(View.GONE);
                }
            }

            @Override
            public void onError(int errCode, String msg) {
                if (mRlBanner != null) mRlBanner.setVisibility(View.GONE);
            }
        });
    }

    private void initData() {
        mData.clear();
        mData.add("room");

        if (!HnAppConfigUtil.isMarket()) {
            if(HnUserControl.getInstance().isAnchor() || HnUserControl.getInstance().isUserHaveOrganization()){
                mData.add("skill");
                if(HnUserControl.getInstance().haveRecruitmentUrl()){
                    mData.add("recruitment");
                }
            }
//            mData.add("activityCenter");//活动中心
            if (!HnUserControl.getInstance().isAnchor()) {
//                mData.add("hostAuth");//主播认证
            } else {
//                if (!TextUtils.isEmpty(HnSuperRichConfig.getInstance().getAnchorCenterUrl())) {
//                    mData.add("hostAuth");//主播中心
//                }
            }
            mData.add("mylevel");//我的等级
//            mData.add("fans");
        }
//            mData.add("order");//下单记录

//        if (!HnAppConfigUtil.isMarket() && HnAppConfigUtil.getmConfihBean() != null && "Y".equals(HnAppConfigUtil.getmConfihBean().getInvite_view_show_flg())) {
//            mData.add("invite");
//        }
        if(HnUserControl.getInstance().haveFeedBackUrl()){
            mData.add("feedback");//反馈有礼
        }
        if (HnUserControl.getInstance().haveCustomerServiceUrl()) {
            mData.add("help");//设置
        }
//        mData.add("user_protocol");// 用户协议
//        mData.add("private_protocol");//隐私政策
        mData.add("setting");//设置
        mAdapter.notifyDataSetChanged();
    }


    @SuppressLint("SetTextI18n")
    public void updateUi() {
        HnLoginModel.DBean userInfo = HnUserControl.getInstance().getUserInfo();
        if (userInfo == null) return;
        initData();
        FrescoExtKt.setControllerDefUrl(mIvHead, HnUserControl.getInstance().getUserAvatar());
        FrescoExtKt.setControllerBlur(backBg,HnUserControl.getInstance().getUserAvatar(),4,2);

        mIvHeadWear.loadUrl(userInfo.getUser_frame_source(), userInfo.getUser_avatar_frame_svga());
        HnColorfulNicknameUtil.setNickname(
                mTvName,
                userInfo.getUser_nickname(),
                userInfo.getUser_colorful_nickname()
        );
        mTvId.setText(HnUserControl.getInstance().getUserNumber());
        if (HnUiUtils.isOtherChannel() && HnUserControl.getInstance().userIsNewDevice()) {
            mTvId.setLeftAndRightDrawable(R.drawable.icon_new_user_type, R.drawable.icon_user_home_copy_id);
        }
        mTvName.setSelected(1 == HnUserControl.getInstance().getUserSex());
        HnLevelUtil.setUserLevel(mIvCharmLv, userInfo.getUser_charm_level(),
                mIvRichLv, userInfo.getUser_rich_level(),
                mIvMedal, userInfo.getUser_nobility_source(),
                mIvHeadTitle, userInfo.getUser_title_source()
                );

        mTvFollowNum.setText(HnUtils.setNoPoint(userInfo.getUser_follow_total()));
        mTvFansNum.setText(HnUtils.setNoPoint(userInfo.getUser_fans_total()));
        mTvCommunityNum.setText(HnUtils.setNoPoint(userInfo.getUser_posts_total()));
        mTvCollectNum.setText(HnUtils.setNoPoint(userInfo.getUser_room_collect_total()));

        mTvCoinNum.setText(HnUtils.setNoPointAndUnit(HnUserControl.getInstance().getUserCoin()));
        mTvDotNum.setText(HnUtils.setTwoPoint(HnUserControl.getInstance().getUserDot()));

//        mTvSexAndAge.setText(String.valueOf(DateUtils.getAge(userInfo.getUser_birth())));
        mTvSexAndAge.setSelected(HnConstants.GIRL.equals(userInfo.getUser_gender()));

       /* if (NetConstant.funIsTest()) {
            if (HnUserControl.getInstance().haveSkill()) {
                tvPlayAuth.setVisibility(View.GONE);
                llSkillRoot.setVisibility(View.VISIBLE);
                mIvOpen.setSelected(HnUserControl.getInstance().isSkillFiveResponseOpen());
            } else {
                if ("N".equals(HnUserControl.getInstance().getUserInfo().getTechnician_user_status())) {
                    tvPlayAuth.setVisibility(View.GONE);
                    llSkillRoot.setVisibility(View.VISIBLE);
                    mIvOpen.setSelected(HnUserControl.getInstance().isSkillFiveResponseOpen());
                    return;
                }
                llSkillRoot.setVisibility(View.GONE);
                if (!HnAppConfigUtil.isMarket()) {
                    tvPlayAuth.setVisibility(View.VISIBLE);
                } else {
                    tvPlayAuth.setVisibility(View.GONE);
                }
            }
        }*/
    }

    private void showBottomDialog() {
        if (!HnUserControl.getInstance().isUserHaveOrganization()) {
            if (HnAppConfigUtil.getOpenlive()) {
                if (HnUserControl.getInstance().isHavePhone()) {
                    LiveRoomStartSetMessageActivity.luncher(mActivity, "");
                } else {
                    HnBindPhoneHintActivity.luncher(mActivity, HnUiUtils.getString(R.string.create_room_need_bind_phone));
                }
            } else {
               HnToastUtils.showBottomToast("暂无权限");
            }
        } else {
            HnHomeRoomBottomDialog.newInstance()
                    .setOnItemClickListener(new HnHomeRoomBottomDialog.OnItemClickListener() {
                        @Override
                        public void onMyLiveRoomClick() {
                            if (HnUserControl.getInstance().isHavePhone()) {
                                LiveRoomStartSetMessageActivity.luncher(mActivity, HnUserControl.getInstance().getOwnerLiveRoomId());
                            } else {
                                HnBindPhoneHintActivity.luncher(mActivity, HnUiUtils.getString(R.string.create_room_need_bind_phone));
                            }

                        }

                        @Override
                        public void onPartyRoomClick() {
                            if (HnUserControl.getInstance().isHavePhone()) {
                                if ("0".equals(HnUserControl.getInstance().getUserRoomId())) {
                                    HnRoomSetMessageActivity.luncher(mActivity, "");
                                } else {
                                    HnRoomEnterActivity.luncher(mActivity, HnUserControl.getInstance().getUserRoomId(), false, HnUserControl.getInstance().getUserId(), null);
                                }
                            } else {
                                HnBindPhoneHintActivity.luncher(mActivity, HnUiUtils.getString(R.string.create_room_need_bind_phone));
                            }
                        }
                    })
                    .show(getFragmentManager(), "bottomPop");
        }

    }

    private long mClickTime = 0;

    private boolean showCanClickTouch() {
        if ((System.currentTimeMillis() - mClickTime) < 1000) {
            return false;
        } else {
            mClickTime = System.currentTimeMillis();
            return true;
        }
    }


    @OnClick({R.id.mIvHead, R.id.mIvGo, R.id.mIvVip, R.id.mLlFollowNum, R.id.mLlFansNum, R.id.mLlCommunityNum,
            R.id.ivEdit, R.id.ivQuestion, R.id.mTvOrg,R.id.mTvActivity, R.id.mTvMall, R.id.mTvTask, R.id.mTvLevel,
            R.id.mLlCollectNum, R.id.tvPlayAuth, R.id.walletRl1, R.id.walletRl2,R.id.ivSign,R.id.ivSetting,
            R.id.tvSkillLevel, R.id.tvSkillProject, R.id.tvSkillTask, R.id.tvSkillOrder})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvMall:
//                char[] chars = "https".toCharArray();
//                List<Integer >aaa=new ArrayList<>();
//                for (char c: chars) {
//                aaa.add((int) (c^= 0xAA));
//                }
//                HnLogUtils.e("aaa");
                openActivity(HnPersonalityMallActivity.class);
                break;
            case R.id.mTvLevel:
                openActivity(HnMyLevelActivity.class);
                break;
            case R.id.ivSign: //签到
                getSignDetail(true);
                break;
            case R.id.ivSetting: //设置
                openActivity(HnSettingActivity.class);
                break;
            case R.id.mIvVip:
                openActivity(HnPrivilegeActivity.class);
                break;
            case R.id.mTvTask:
                HnToastUtils.showBottomToast("敬请期待");
//                openActivity(HnMineSignAndTaskActivity.class);
                break;
            case R.id.mTvActivity: //活动中心
                if (mActivity != null) {
                    HnMyActivityCenterActivity.Companion.actionStart(mActivity);
                }
                break;
            case R.id.mTvOrg:
                if (mActivity != null) {
//                    if (HnUserControl.getInstance().isUserHaveOrganization()) {
//                        HnGuildActivity.Companion.start(mActivity, "");
//                        return;
//                    }
                    HnGuildRankActivity.Companion.start(mActivity);
                }
                break;

            case R.id.ivQuestion:
                HnSkillQuestionDialog.newInstance(HnUserControl.getInstance().getFiveResponseDesc())
                        .show(getChildFragmentManager(), "");
                break;
            case R.id.tvSkillOrder:
                if (HnUserControl.getInstance().getUserInfo() == null) {
                    return;
                }
                if (TextUtils.isEmpty(HnUserControl.getInstance().getUserInfo().getTechnician_user_status())) {
                    //不是陪玩
                    return;
                }
                if ("N".equals(HnUserControl.getInstance().getUserInfo().getTechnician_user_status())) {
                    HnToastUtils.showBottomToast(HnUserControl.getInstance().getUserInfo().getTechnician_user_cancel_desc());
                    return;
                }
                if (mActivity != null) {
                    HnSkillOrderLogActivity.actionStart(mActivity, true, HnTrackingConstant.Companion.getSKILL_APPLY_ORDER_RECORD());
                }
                break;
            case R.id.tvSkillTask:
                if (HnUserControl.getInstance().getUserInfo() == null) {
                    return;
                }
                if (TextUtils.isEmpty(HnUserControl.getInstance().getUserInfo().getTechnician_user_status())) {
                    //不是陪玩
                    return;
                }
                if ("N".equals(HnUserControl.getInstance().getUserInfo().getTechnician_user_status())) {
                    HnToastUtils.showBottomToast(HnUserControl.getInstance().getUserInfo().getTechnician_user_cancel_desc());
                    return;
                }
                if (mActivity != null) {
                    HnSkillTaskActivity.Companion.actionStart(mActivity);
                }
                break;
            case R.id.tvSkillProject:
                if (HnUserControl.getInstance().getUserInfo() == null) {
                    return;
                }
                if (TextUtils.isEmpty(HnUserControl.getInstance().getUserInfo().getTechnician_user_status())) {
                    //不是陪玩
                    return;
                }
                if ("N".equals(HnUserControl.getInstance().getUserInfo().getTechnician_user_status())) {
                    HnToastUtils.showBottomToast(HnUserControl.getInstance().getUserInfo().getTechnician_user_cancel_desc());
                    return;
                }
                if (mActivity != null) {
                    HnSkillManagerActivity.actionStart(mActivity, HnTrackingConstant.Companion.getSKILL_APPLY_MANAGER());
                }
                break;
            case R.id.tvSkillLevel:
                if (HnUserControl.getInstance().getUserInfo() == null) {
                    return;
                }
                if (TextUtils.isEmpty(HnUserControl.getInstance().getUserInfo().getTechnician_user_status())) {
                    //不是陪玩
                    return;
                }
                if ("N".equals(HnUserControl.getInstance().getUserInfo().getTechnician_user_status())) {
                    HnToastUtils.showBottomToast(HnUserControl.getInstance().getUserInfo().getTechnician_user_cancel_desc());
                    return;
                }
                openActivity(HnSkillManitoExclusiveNewActivity.class);
                break;
            case R.id.ivEdit:
                openActivity(HnEditMessageActivity.class);
                break;
            case R.id.walletRl1:
                HnRechargeCoinActivity.luncher(mActivity);
                break;
            case R.id.tvPlayAuth:
                if (HnUserControl.getInstance().getUserInfo() == null) return;
                if (HnUserControl.getInstance().haveSkill()) {

                } else {
                    HnSkillAuthChooseSkillActivity.luncher(mActivity);
                }
                break;
            case R.id.walletRl2:
                openActivity(HnMyDotActivity.class);
                break;

            case R.id.mIvHead:
            case R.id.mIvGo:
                HnUserHomeActivity.luncher(mActivity, HnUserControl.getInstance().getUserId());
                break;
            case R.id.mLlFollowNum:
                HnFansAndFollowActivityKt.startFansAndFollowActivity(mActivity, HnUserControl.getInstance().getUserId(), 0);
                break;
            case R.id.mLlFansNum:
                HnFansAndFollowActivityKt.startFansAndFollowActivity(mActivity, HnUserControl.getInstance().getUserId(), 1);
                break;
            case R.id.mLlCommunityNum:
                mActivity.openActivity(HnCommunityMyRelateActivity.class);
                break;
            case R.id.mLlCollectNum:
                mActivity.openActivity(HnRoomCollectActivity.class);
                break;
        }
    }

    private void toMineRoom() {
        if (HnUserControl.getInstance().isHavePhone()) {
            if ("0".equals(HnUserControl.getInstance().getUserRoomId())) {
                HnRoomSetMessageActivity.luncher(mActivity, "");
            } else {
                HnRoomEnterActivity.luncher(mActivity, HnUserControl.getInstance().getUserRoomId(), false, HnUserControl.getInstance().getUserId(), null);
            }
        } else {
            HnBindPhoneHintActivity.luncher(mActivity, HnUiUtils.getString(R.string.create_room_need_bind_phone));
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (mActivity == null) return;
    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mActivity.isFinishing() || mSkillBiz == null) return;
        if (mSkillBiz.OrderFiveResponse.equals(type)) {
            HnSkillUserFiveResponseBean bean = (HnSkillUserFiveResponseBean) obj;
            if (bean == null || bean.getD() == null || TextUtils.isEmpty(bean.getD().getFive_response_flg()))
                return;
            mIvOpen.setSelected("Y".equals(bean.getD().getFive_response_flg()));
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {

    }

    private void initBanner() {
        mBanner.setIndicatorVisible(true);
        mBanner.setIndicatorRes(R.drawable.indicator_normal, R.drawable.icon_banner_select);
        mBanner.setBannerPageClickListener((view, position) -> {
            if (position < 0 || position > mBannerData.size() - 1 || mActivity == null)
                return;
            //"externally(外链),inviteFriend(邀请好友),recharge(充值)
            if (mBannerData.get(position) != null
                    && !ConvenientBanner.NO_IMAGE.equals(mBannerData.get(position).getCarousel_url())) {
                if (HnBannerModel.InviteFriend.equals(mBannerData.get(position).getCarousel_target_type())) {
                    HnInviteActivity.actionStart(mActivity);
                } else if (HnBannerModel.Recharge.equals(mBannerData.get(position).getCarousel_target_type())) {
                    mActivity.openActivity(HnRechargeCoinActivity.class);
                } else if (HnBannerModel.TodaySignIn.equals(mBannerData.get(position).getCarousel_target_type())) {
                    mActivity.openActivity(HnMineSignAndTaskActivity.class);
                } else if (HnBannerModel.Room.equals(mBannerData.get(position).getCarousel_target_type())
                        && !TextUtils.isEmpty(mBannerData.get(position).getCarousel_href())) {
                    HnRoomEnterActivity.actionStart(mActivity, HnTrackingConstant.Companion.getENTER_ROOM_BANNER(), mBannerData.get(position).getCarousel_href(), false, "0", null);
                } else if (HnBannerModel.UserProfile.equals(mBannerData.get(position).getCarousel_target_type())
                        && !TextUtils.isEmpty(mBannerData.get(position).getCarousel_href())) {
                    HnUserHomeActivity.luncher(mActivity, mBannerData.get(position).getCarousel_href());
                } else if (!TextUtils.isEmpty(mBannerData.get(position).getCarousel_href())) {
                    HnWebActivity.luncher(mActivity, HnUiUtils.getString(R.string.app_name), mBannerData.get(position).getCarousel_href(),
                            HnWebActivity.Banner, mBannerData.get(position).getCarousel_id(), mBannerData.get(position).getShare_flg());
                }
            }
        });
    }

    public void getSignDetail(boolean isClick) {
        OkGo.<HnSignDetailModel>post(NetConstant.setHttpUrl(HnUrl.USER_TASK_SIGNINDETAIL))
                .execute(new JsonCallback<HnSignDetailModel>() {
                    @Override
                    public void onRequestSuccess(HnSignDetailModel model, String response) {
                        if (getActivity() == null || getActivity().isFinishing()) return;
                        if (model.getD() != null && "N".equals(model.getD().getToday_is_signin())) { //今日未签到
                            ivSign.clearColorFilter();
//                            ivSign.setEnabled(true);
                            if(isClick){
                                HnPrefUtils.setString(HnConstants.Setting.SIGN_DIALOG, HnDateUtils.dateFormat(System.currentTimeMillis() / 1000 + ""));
                                HnSignDialog.newInstance(model.getD()).show(getActivity().getSupportFragmentManager(), "signDetail");
                            }
                        }else {
                            ColorMatrix matrix = new ColorMatrix();
                            matrix.setSaturation(0); // 将饱和度设为0，使图像变为灰度
                            matrix.setScale(0.75f, 0.75f, 0.75f, 1); // 将红色通道设为1，其他通道设为0，保持红色
                            ColorMatrixColorFilter filter = new ColorMatrixColorFilter(matrix);
                            ivSign.setColorFilter(filter);
                            if(isClick){
                                HnToastUtils.showCenterToast("今日已签到");
                            }
//                            ivSign.setEnabled(false);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {

                    }
                });
    }

    @Override
    public void onPause() {
        super.onPause();
        stopBanner();

    }

    @Override
    public void onResume() {
        super.onResume();
        startBanner();
//        getSignDetail(false);
    }

    public void startBanner() {
        if (mBanner != null && mBannerData.size() > 0) mBanner.start();
    }

    public void stopBanner() {
        if (mBanner != null) mBanner.pause();
    }

}
