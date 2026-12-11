package com.yuyin.live.ui.home.fragment;


import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.banner.convenientbanner.ConvenientBanner;
import com.hn.library.banner.mzbanner.MZBannerView;
import com.hn.library.base.BaseParseModel;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.location.HnLocationBiz;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.lzy.okgo.OkGo;
import com.orhanobut.hawk.Hawk;
import com.rance.chatui.enity.MessageType;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnBannerModel;
import com.reslibrarytwo.model.HnHomeSkillFunModel;
import com.reslibrarytwo.model.HnHomeSkillFunNewModel;
import com.reslibrarytwo.model.HnHomeSkillPageModel;
import com.reslibrarytwo.model.HnSkillLevelModel;
import com.reslibrarytwo.model.HnStringModel;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.R;
import com.yuyin.live.ui.home.activity.HnHomeMatchActivity;
import com.yuyin.live.ui.newuser.activity.HnNewUserMarketActivity;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.chat.activity.HnChatMatchActivity;
import com.yuyin.live.ui.community.activity.HnCommunityActivity;
import com.yuyin.live.ui.community.activity.HnCommunityPublishActivity;
import com.yuyin.live.ui.home.activity.HnHomeNowCallEarActivity;
import com.yuyin.live.ui.invite.activity.HnInviteActivity;
import com.yuyin.live.ui.setting.activity.HnRealNameActivity;
import com.yuyin.live.ui.setting.activity.HnRealNameStateActivity;
import com.yuyin.live.ui.skill.activity.HnSkillAllCateActivity;
import com.yuyin.live.ui.skill.activity.HnSkillCateDetailActivity;
import com.yuyin.live.ui.skill.activity.SkillCateAllAndListActivity;
import com.yuyin.live.ui.user.activity.HnMineSignAndTaskActivity;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.home.adapter.HnSkillHomeSKillAdapter;
import com.yuyin.live.ui.banner.HnBannerAdapter;
import com.yuyin.live.ui.home.adapter.HnHomeSkillAdapter;
import com.yuyin.live.ui.home.adapter.HnHomeSkillFunAdapter2;
import com.yuyin.live.ui.tab.HnScrollViewPagerAdapter;
import com.yuyin.live.base.fragment.BaseScollFragment;
import com.yuyin.live.biz.HnHomeBiz;
import com.yuyin.live.biz.HnMusicBiz;
import com.yuyin.live.biz.HnSkillBiz;
import com.yuyin.live.ui.skill.dialog.HnSkillSingleFilterPop;
import com.yuyin.live.ui.mall.activity.HnMyDressUpActivity;
import com.yuyin.live.ui.skill.model.HnSexFilterModel;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;
import com.yuyin.live.widget.scollorlayout.ScrollableViewPagerLayout;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import razerdp.basepopup.BasePopupWindow;

/**
 * 首页推荐
 */
public class HnHomeRecommondSkillNewFragment extends BaseScollFragment implements BaseRequestStateListener {

    public void scrollToTop() {
        if (mScrollableLayout != null) {
            if (!mFragments.isEmpty()) {
                ((HnHomeSkillChildFragment) mFragments.get(0)).scrollToTop();
            }
            mScrollableLayout.scrollTo(0, 0);
        }
    }

    private PtrClassicFrameLayout mRefresh;
    private ScrollableViewPagerLayout mScrollableLayout;
    private RecyclerView mRecyclerFun;
    private LinearLayout llRecommendHead;
    private TextView mTvAccompanyReceiver;
    private TextView mTvAccompanyProject;
    private TextView tvPartyTitle;
    private TextView tvMoreSkill;
    private TextView title;
    private ImageView tvSkillIMG;

    private RecyclerView rvSkillHome;
    private HnSkillHomeSKillAdapter mSkillAdapter2;

    private View viewTemp;

    private HnHomeBiz mHomeBiz;
    private HnMusicBiz musicBiz;
    private HnSkillBiz mSkillBiz;
    private int mPage = 1;

    private String mSkillHead, mMusicHead, mSkillRoomId;
    private List<HnHomeSkillFunModel.DBean.ListBean> mFunData = new ArrayList<>();
    private HnHomeSkillFunAdapter2 mFunAdapter;


    private String mSelectLv = "0", mSelectSex = HnConstants.ALLSEX, mSelectOther = HnConstants.ALLSEX;
    private int mSelectLvPos = -1, mSelectSexPos = -1, mSelectOtherPos = -1;
    private HnSkillSingleFilterPop mFilterPop;
    private ArrayList<HnSexFilterModel> mLvData = new ArrayList<>();

    private RecyclerView rvHomeSkill;
    private HnHomeSkillAdapter mSkillAdapter;
    private ArrayList<HnHomeSkillFunModel.DBean.ListBean> mSkillData = new ArrayList<>();

    private MZBannerView mBanner;
    private List<HnBannerModel.DBean.CarouselBean> mBannerData = new ArrayList<>();


    private ViewPager mViewPager;

    public static HnHomeRecommondSkillNewFragment newInstance() {
        HnHomeRecommondSkillNewFragment fragment = new HnHomeRecommondSkillNewFragment();
        return fragment;
    }

    private List<BaseScollFragment> mFragments = new ArrayList<>();
    private List<HnTabCateBean> mTitles = new ArrayList<>();


    @Override
    public int getContentViewId() {
        return R.layout.fragment_home_recommond_skill_new;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
    }

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        return View.inflate(mActivity, getContentViewId(), null);
    }

    private String type = "";

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initViewId(view);

        initMView();
        initBanner();
        initRvSkill();
        initvp();
        fetchData();
        tvMoreSkill.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!TextUtils.isEmpty(type) && mActivity != null) {
                    if ("new_market_user".equals(type)) {
                        HnNewUserMarketActivity.Companion.actionStart(mActivity);
                    } else {
                        SkillCateAllAndListActivity.Companion.start(mActivity, "");
                    }
                }
            }
        });
    }

    private void initvp() {
        mFragments.clear();
        mTitles.clear();
        mTitles.add(new HnTabCateBean("-1", "热门"));
        mFragments.add(new HnHomeSkillChildFragment());
        mViewPager.setOffscreenPageLimit(mTitles.size());
        mViewPager.setAdapter(new HnScrollViewPagerAdapter(getChildFragmentManager(), mFragments, mTitles));
        mScrollableLayout.getHelper().setCurrentScrollableContainer(mFragments.get(0));
    }

    private void initRvSkill() {
        mSkillAdapter2 = new HnSkillHomeSKillAdapter();
        mSkillAdapter2.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (mActivity == null || position < 0 || position >= mSkillAdapter2.getData().size())
                    return;
                HnUserHomeActivity.luncher(mActivity, mSkillAdapter2.getData().get(position).getUser_id());
            }
        });
        rvSkillHome.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.HORIZONTAL, false));
        rvSkillHome.setAdapter(mSkillAdapter2);
        for (int i = 0; i < 4; i++) {
            HnHomeSkillPageModel.DBean.ListBean bean = new HnHomeSkillPageModel.DBean.ListBean();
            bean.setUser_avatar("");
            bean.setUser_nickname("");
            mSkillAdapter2.addData(bean);
        }
    }

    private void initViewId(View view) {
        mRefresh = view.findViewById(R.id.ptr_refresh);
        mScrollableLayout = view.findViewById(R.id.scrollable_layout);
        mRecyclerFun = view.findViewById(R.id.mRecyclerFun);
        llRecommendHead = view.findViewById(R.id.llRecommendHead);
        mTvAccompanyReceiver = view.findViewById(R.id.mTvAccompanyReceiver);
        mTvAccompanyProject = view.findViewById(R.id.mTvAccompanyProject);
        mTvAccompanyProject.setText(getString(R.string.hot_party, HnAppConfigUtil.getAppName()));

        tvMoreSkill = view.findViewById(R.id.tvMoreSkill);
        title = view.findViewById(R.id.title);
        tvSkillIMG = view.findViewById(R.id.tvSkillIMG);

        viewTemp = view.findViewById(R.id.viewTemp);

        rvHomeSkill = view.findViewById(R.id.rvHomeSkill);
        mBanner = view.findViewById(R.id.mBanner);
        rvSkillHome = view.findViewById(R.id.rvSkillHome);

        mViewPager = view.findViewById(R.id.mViewPager);
    }

    private void initMView() {
        mHomeBiz = new HnHomeBiz(mActivity);
        mHomeBiz.setListener(this);
        musicBiz = new HnMusicBiz(mActivity);
        musicBiz.setListener(this);
        mSkillBiz = new HnSkillBiz(mActivity);
        mSkillBiz.setListener(this);

        initFragments();
        initRefresh();
        initFunAdapter();
        initSkillRv();
        addFunSkelenomData();

        mSkillBiz.getSkillLv(new BaseRequestStateListener() {
            @Override
            public void requesting() {

            }

            @Override
            public void requestSuccess(String type, String response, Object obj) {
                if (mActivity == null) return;
                HnSkillLevelModel model = (HnSkillLevelModel) obj;
                mLvData.clear();
                if (model.getD() != null) {
                    for (HnSkillLevelModel.DBean.ListBean bean : model.getD().getList()) {
                        mLvData.add(new HnSexFilterModel(bean.getTechnician_level_level(), bean.getTechnician_level_name(), false));
                    }
                }
                setSkillLevelData();
            }

            @Override
            public void requestFail(String type, int code, String msg) {
                if (mActivity == null) return;
                setSkillLevelData();
            }
        });
        setFilterTextColor("");
    }

    private void initSkillRv() {
        if (rvHomeSkill == null || mActivity == null) {
            return;
        }
        rvHomeSkill.setHasFixedSize(true);
        rvHomeSkill.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.HORIZONTAL, false) {
            @Override
            public boolean canScrollVertically() {
                return false;
            }
        });
        if (mSkillAdapter == null) {
            mSkillAdapter = new HnHomeSkillAdapter(mSkillData);
            mSkillAdapter.setListener(builder -> {
                builder.clickFun(listBean -> {
                    if (listBean != null) {
                        onAdapterItemClick(listBean);
                    }
                    return null;
                });
                return null;
            });
            rvHomeSkill.setAdapter(mSkillAdapter);
        }
    }

    private void setSkillLevelData() {
        if (mLvData.size() <= 0) {
            mLvData.add(new HnSexFilterModel("1", "新人", false));
            mLvData.add(new HnSexFilterModel("2", "优质", false));
            mLvData.add(new HnSexFilterModel("3", "镇店", false));
            mLvData.add(new HnSexFilterModel("4", "金牌", false));
        }

    }

    private void initFunAdapter() {

        mRecyclerFun.setLayoutManager(new HnLinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        mFunAdapter = new HnHomeSkillFunAdapter2(mActivity, mFunData);
        mRecyclerFun.setAdapter(mFunAdapter);
        mRecyclerFun.setHasFixedSize(true);

        mFunAdapter.setOnItemViewClickListener(new HnHomeSkillFunAdapter2.OnItemViewClickListener() {
            @Override
            public void onItemClick(HnHomeSkillFunModel.DBean.ListBean bean) {
                if (bean == null || TextUtils.isEmpty(bean.getTarget_type())) {
                    return;
                }
                if (bean.getItemType() == HnHomeSkillFunModel.TYPE_Banner) {
                    if (bean.getRoom_list() != null && !bean.getRoom_list().isEmpty()) {
                        int i = random2.nextInt(bean.getRoom_list().size());
                        if (i < 0) {
                            i = 0;
                        }
                        if (i >= bean.getRoom_list().size()) {
                            i = bean.getRoom_list().size() - 1;
                        }
                        HnRoomEnterActivity.actionStart(
                                mActivity, HnTrackingConstant.Companion.getENTER_ROOM_HOME_PARTY_BANNER(),
                                bean.getRoom_list().get(i).getRoom_id(),
                                false, "", "");
                    }
                } else {
                    switch (bean.getTarget_type()) {
                        case HnBannerModel.Room:
                            mHomeBiz.getHomeRecommendRoom(bean.getTarget_type(), bean.getTarget_id(), bean.getPage_id());
                            break;
                        case HnBannerModel.call_technician:
                            HnHomeNowCallEarActivity.Companion.actionStart(mActivity);
                            break;
                        case HnBannerModel.MatchFriend:
                            mActivity.openActivity(HnHomeMatchActivity.class);
                            break;
                        case HnBannerModel.MusicGame:
                            break;
                        case HnBannerModel.Party_Room:
                            EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.Home_Change_Tab, "1"));
                            break;
                        case HnBannerModel.Skill_Item:
                            SkillCateAllAndListActivity.Companion.start(mActivity, bean.getTarget_id());
                            break;
                        case HnBannerModel.Skill:
                            if (mActivity != null) {
                                SkillCateAllAndListActivity.Companion.start(mActivity, "");
                            }
                       /* random = HnTracking.INSTANCE.getRandomStr();
                        HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getHOME_DISCOVERY_GAME(), random);

                        if (HnUserControl.getInstance().showSkill()) {
                            HnSkillShareActivity.luncher(mActivity, mFunData.get(position).getTarget_id());
//                            HnHomeSkillDialog.newInstance(mSkillHead).show(mActivity.getSupportFragmentManager(), "");
                        } else {
                            if (TextUtils.isEmpty(mSkillRoomId) || "0".equals(mSkillRoomId)) return;
                            HnRoomEnterActivity.luncher(mActivity, mSkillRoomId, false, "0", null);
                        }*/
                            break;

                        case HnBannerModel.Externally:
                            if (!TextUtils.isEmpty(bean.getTarget_id())) {
                                HnWebActivity.luncher(mActivity, HnAppConfigUtil.getAppName(), bean.getTarget_id(), HnWebActivity.Banner);
                            }
                            break;
                        case HnBannerModel.InviteFriend:
                            HnInviteActivity.actionStart(mActivity);
                            break;
                        case HnBannerModel.Recharge:
                            HnRechargeCoinActivity.luncher(mActivity);
                            break;
                        case HnBannerModel.TodaySignIn:
                            HnMineSignAndTaskActivity.luncher(mActivity);
                            break;
                        case HnBannerModel.SendPosts:
                            getCommunityPublishPermission(bean.getTarget_id());
                            break;

                        case HnBannerModel.UserProfile:
                            if (!TextUtils.isEmpty(bean.getTarget_id())) {
                                HnUserHomeActivity.luncher(mActivity, bean.getTarget_id());
                            }
                            break;
                        case HnBannerModel.UserDress:
                            openActivity(HnMyDressUpActivity.class);
                            break;
                        case HnBannerModel.Certificatio:
                            if (HnUserControl.getInstance().getUserInfo() == null) return;
                            if ("Y".equals(HnUserControl.getInstance().getUserInfo().getUser_certification_flg()) ||
                                    "R".equals(HnUserControl.getInstance().getUserInfo().getUser_certification_flg()) ||
                                    "C".equals(HnUserControl.getInstance().getUserInfo().getUser_certification_flg())) {
                                openActivity(HnRealNameStateActivity.class);
                            } else {
                                openActivity(HnRealNameActivity.class);
                            }
                            break;
                        case HnBannerModel.DynamicSquare:
                            HnCommunityActivity.actionStart(mActivity, 0);
                            break;
                        case MessageType.QUICK_MATCH:
                            mActivity.showDoing("", null);
                            HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
                                @Override
                                public void onGranted() {
                                    if (getActivity() == null || mActivity == null) return;
                                    mActivity.done();
                                    HnLocationBiz.getInsrance().startLocation(getActivity());
                                    openActivity(HnChatMatchActivity.class);
                                }

                                @Override
                                public void onDenied(String message) {
                                    if (getActivity() == null || mActivity == null) return;
                                    mActivity.done();
                                    openActivity(HnChatMatchActivity.class);
                                    HnToastUtils.showCenterToast((R.string.open_location_have_match_good_user));
                                }

                                @Override
                                public void rationale(boolean goPeimission) {

                                }
                            }).checkPermission(mActivity, Permission.Group.LOCATION);
                            break;
                        case HnBannerModel.New_Market:
                            if (getActivity() == null || mActivity == null) {
                                return;
                            }
                            HnNewUserMarketActivity.Companion.actionStart(mActivity);
                            break;
                    }
                }
            }
        });


    }

    private Random random2 = new Random();

    private void onAdapterItemClick(HnHomeSkillFunModel.DBean.ListBean bean) {
        if (bean == null || TextUtils.isEmpty(bean.getTarget_type())) return;
        switch (bean.getTarget_type()) {
            case HnBannerModel.Room:
                mHomeBiz.getHomeRecommendRoom(bean.getTarget_type(), bean.getTarget_id(), bean.getPage_id());
                break;
            case HnBannerModel.MatchFriend:
                mActivity.openActivity(HnHomeMatchActivity.class);
                break;
            case HnBannerModel.MusicGame:
                break;
            case HnBannerModel.Party_Room:
//                        EventBus.getDefault().post(new EventBusBean(1, HnConstants.EventBus.Home_Change_Tab, "1"));
                break;
            case HnBannerModel.Skill_Item:
                HnSkillCateDetailActivity.actionStart(mActivity, bean.getTarget_id(),
                        bean.getSkill_detail_bg_color(),
                        bean.getTitle_name(),
                        bean.getText_color(),
                        bean.getPage_id()
                );
                break;
            case HnBannerModel.Skill:
                if (mActivity != null) {
                    HnSkillAllCateActivity.actionStart(mActivity, bean.getPage_id());
                }
                       /* random = HnTracking.INSTANCE.getRandomStr();
                        HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getHOME_DISCOVERY_GAME(), random);

                        if (HnUserControl.getInstance().showSkill()) {
                            HnSkillShareActivity.luncher(mActivity, mFunData.get(position).getTarget_id());
//                            HnHomeSkillDialog.newInstance(mSkillHead).show(mActivity.getSupportFragmentManager(), "");
                        } else {
                            if (TextUtils.isEmpty(mSkillRoomId) || "0".equals(mSkillRoomId)) return;
                            HnRoomEnterActivity.luncher(mActivity, mSkillRoomId, false, "0", null);
                        }*/
                break;

            case HnBannerModel.Externally:
                if (!TextUtils.isEmpty(bean.getTarget_id())) {
                    HnWebActivity.luncher(mActivity, HnAppConfigUtil.getAppName(), bean.getTarget_id(), HnWebActivity.Banner);
                }
                break;
            case HnBannerModel.InviteFriend:
                HnInviteActivity.actionStart(mActivity);
                break;
            case HnBannerModel.Recharge:
                HnRechargeCoinActivity.luncher(mActivity);
                break;
            case HnBannerModel.TodaySignIn:
                HnMineSignAndTaskActivity.luncher(mActivity);
                break;
            case HnBannerModel.SendPosts:
                getCommunityPublishPermission(bean.getTarget_id());
                break;

            case HnBannerModel.UserProfile:
                if (!TextUtils.isEmpty(bean.getTarget_id())) {
                    HnUserHomeActivity.luncher(mActivity, bean.getTarget_id());
                }
                break;
            case HnBannerModel.UserDress:
                openActivity(HnMyDressUpActivity.class);
                break;
            case HnBannerModel.Certificatio:
                if (HnUserControl.getInstance().getUserInfo() == null) return;
                if ("Y".equals(HnUserControl.getInstance().getUserInfo().getUser_certification_flg()) ||
                        "R".equals(HnUserControl.getInstance().getUserInfo().getUser_certification_flg()) ||
                        "C".equals(HnUserControl.getInstance().getUserInfo().getUser_certification_flg())) {
                    openActivity(HnRealNameStateActivity.class);
                } else {
                    openActivity(HnRealNameActivity.class);
                }
                break;
            case HnBannerModel.DynamicSquare:
                HnCommunityActivity.actionStart(mActivity, 0);
                break;
            case MessageType.QUICK_MATCH:
                mActivity.showDoing("", null);
                HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
                    @Override
                    public void onGranted() {
                        if (getActivity() == null || mActivity == null) return;
                        mActivity.done();
                        HnLocationBiz.getInsrance().startLocation(getActivity());
                        openActivity(HnChatMatchActivity.class);
                    }

                    @Override
                    public void onDenied(String message) {
                        if (getActivity() == null || mActivity == null) return;
                        mActivity.done();
                        openActivity(HnChatMatchActivity.class);
                        HnToastUtils.showCenterToast((R.string.open_location_have_match_good_user));
                    }

                    @Override
                    public void rationale(boolean goPeimission) {

                    }
                }).checkPermission(mActivity, Permission.Group.LOCATION);
                break;

        }
    }

    private void initFragments() {
        /**空数据*/

    }


    private void initRefresh() {
        mRefresh.disableWhenHorizontalMove(true);
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                fetchData();
                if (!mFragments.isEmpty())
                    mFragments.get(0).fetchData();
            }

            @Override
            public boolean checkCanDoRefresh(PtrFrameLayout frame, View content, View header) {
                if (mScrollableLayout.isCanPullToRefresh()) {
                    return PtrDefaultHandler.checkContentCanBePulledDown(frame, content, header);
                }
                return false;
            }
        });
        mScrollableLayout.setOnScrollListener((currentY, maxY) -> {
            if (maxY - currentY > 180) {
                if (mTvAccompanyReceiver.isSelected()) {
                    mTvAccompanyReceiver.setSelected(false);
                    if (!mFragments.isEmpty()) {
                        ((HnHomeSkillChildFragment) mFragments.get(0)).changeColor1(false);
                    }
                }
            } else {
                if (!mTvAccompanyReceiver.isSelected()) {
                    mTvAccompanyReceiver.setSelected(true);
                    if (!mFragments.isEmpty()) {
                        ((HnHomeSkillChildFragment) mFragments.get(0)).changeColor1(true);
                    }
                }
            }
//            try {
//                int heightLocation = ((HnHomeSkillChildFragment) mFragments.get(0)).getHeightLocation();
//                if (currentY > heightLocation - 140) {
//                    if (mTvAccompanyProject.isSelected()){
//                        mTvAccompanyProject.setSelected(false);
//                        if (!mFragments.isEmpty()){
//                            ((HnHomeSkillChildFragment)mFragments.get(0)).changeColor2(true);
//                        }
//                    }
//                }else {
//                    if (!mTvAccompanyProject.isSelected()) {
//                        mTvAccompanyProject.setSelected(true);
//                        if (!mFragments.isEmpty()){
//                            ((HnHomeSkillChildFragment)mFragments.get(0)).changeColor2(false);
//                        }
//                    }
//                }
//
//            }catch (Exception e){
//                e.printStackTrace();
//            }
        });
    }

    @Override
    public void fetchData() {
        if (mPage == 1) {
//            mHomeBiz.getHomeSkillFunDataNew();
            mHomeBiz.getBanner(mHomeBiz.Bannerposts);
            mHomeBiz.getHomeSkillFun();
//            mHomeBiz.getHomeLive();

            mHomeBiz.getSkillHomePage();
        }
        getSkillUserData();
    }

    private void addFunSkelenomData() {
        mFunData.clear();
        mFunData.add(new HnHomeSkillFunModel.DBean.ListBean(HnHomeSkillFunModel.TYPE_Bottom));
        mFunData.add(new HnHomeSkillFunModel.DBean.ListBean(HnHomeSkillFunModel.TYPE_Bottom));
        mFunData.add(new HnHomeSkillFunModel.DBean.ListBean(HnHomeSkillFunModel.TYPE_Bottom));
    }

    private void getSkillUserData() {
        mSkillBiz.getSkillUserList("-1", mPage, mSelectLv, mSelectSex, mSelectOther, true);
    }

    @Override
    public void requesting() {
        if (mActivity != null) mActivity.showDoing("", null);
    }


    @Override
    public void onResume() {
        super.onResume();
        startBanner();
    }

    @Override
    public void onPause() {
        super.onPause();
        stopPlayingVoice();
        stopBanner();
    }

    @Override
    public void requestSuccess(String type, String pageId, Object obj) {
        if (mActivity == null || mHomeBiz == null) return;
        refreshComplete();
        mActivity.done();
        if (mHomeBiz.HomeSkill.equals(type)) {
            HnHomeSkillPageModel model = (HnHomeSkillPageModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
                return;
            }
            if (title != null && tvSkillIMG != null) {
                this.type = model.getD().getType();
                if ("new_market_user".equals(model.getD().getType())) {
                    title.setText("新人专享");
                    tvSkillIMG.setVisibility(View.VISIBLE);
                } else {
                    title.setText("优质");
                    tvSkillIMG.setVisibility(View.INVISIBLE);
                }
            }
            if (mSkillAdapter2 != null) {
                mSkillAdapter2.setStatus("new_market_user".equals(model.getD().getType()));
                mSkillAdapter2.setList(model.getD().getList());
            }
            setFunEmpty();
        } else if (mHomeBiz.HomeBanner.equals(type)) {
            HnBannerModel model = (HnBannerModel) obj;
            mBannerData.clear();
            if (model.getD().getCarousel() == null) {
                mBannerData.add(new HnBannerModel.DBean.CarouselBean(ConvenientBanner.NO_IMAGE));
            } else {
                mBannerData.addAll(model.getD().getCarousel());
            }
            if (mBanner != null)
                mBanner.setPages(mBannerData, () -> new HnBannerAdapter());
            startBanner();
            String svga = model.getD().getSvga_bg();
            if (TextUtils.isEmpty(svga)) {
                svga = "";

            }
            if (getParentFragment() != null) {
//                ((HnHomeFragment) getParentFragment()).setShow(!TextUtils.isEmpty(svga));
            }
            EventBus.getDefault().post(new EventBusBean(9999, svga, null));
            setFunEmpty();
        } else if (mHomeBiz.Home_Skill_Fun.equals(type)) {
            HnHomeSkillFunModel model = (HnHomeSkillFunModel) obj;
            if (model.getD().getList() != null) {
                mFunData.clear();
                for (int i = 0; i < model.getD().getList().size(); i++) {
                    if (HnBannerModel.Party_Room.equals(model.getD().getList().get(i).getTarget_type()) && model.getD().getList().get(i).getRoom_list().size() > 0) {
                        model.getD().getList().get(i).setType(HnHomeSkillFunModel.TYPE_Banner);
                    } else {
                        model.getD().getList().get(i).setType(HnHomeSkillFunModel.TYPE_Bottom);
                    }
                }
                mFunData.clear();
                mFunData.addAll(model.getD().getList());
                mFunAdapter.notifyDataSetChanged();
            }
            setFunEmpty();

        } else if (mHomeBiz.Home_Skill_Fun_NEW.equals(type)) {
            HnHomeSkillFunNewModel model = (HnHomeSkillFunNewModel) obj;
            if (model.getD().getList_1() != null && !model.getD().getList_1().isEmpty()) {
                mFunData.clear();
                for (int i = 0; i < model.getD().getList_1().size(); i++) {
                    if (HnBannerModel.Party_Room.equals(model.getD().getList_1().get(i).getTarget_type())
                            && model.getD().getList_1().get(i).getRoom_list() != null
                            && model.getD().getList_1().get(i).getRoom_list().size() > 0) {
                        model.getD().getList_1().get(i).setType(HnHomeSkillFunModel.TYPE_Banner);
                    } else {
                        model.getD().getList_1().get(i).setType(HnHomeSkillFunModel.TYPE_Bottom);
                    }
                }
                mFunData.addAll(model.getD().getList_1());
                if (mFunAdapter != null) {
                    mFunAdapter.notifyDataSetChanged();
                }
            }
            if (model.getD().getList_2() != null && !model.getD().getList_2().isEmpty()) {
                mSkillData.clear();
                mSkillData.addAll(model.getD().getList_2());
                if (mSkillAdapter != null) {
                    mSkillAdapter.notifyDataSetChanged();
                }
            }
            setFunEmpty();

        } else if (mHomeBiz.Home_Recommend_RoomId.equals(type)) {
            HnStringModel model = (HnStringModel) obj;
            if (!TextUtils.isEmpty(model.getD().getRoom_id())) {
                HnRoomEnterActivity.actionStart(mActivity,
                        pageId,
                        model.getD().getRoom_id(),
                        false,
                        "",
                        null);
            }
        }
    }


    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mHomeBiz == null) return;
        mActivity.done();
        if (mSkillBiz.SkillUserList.equals(type)) {
            HnUiUtils.closeRefresh(mRefresh);

        } else if (mHomeBiz.Home_Skill_Fun.equals(type)) {
            setFunEmpty();
        } else {
            HnToastUtils.showCenterToast(msg);
        }
    }


    private void setFunEmpty() {
        if (llRecommendHead == null) return;
        if (mFunData.size() > 0) {
            llRecommendHead.setVisibility(View.VISIBLE);
        } else {
            llRecommendHead.setVisibility(View.GONE);
        }
        getHeadHeight();
    }

//    private void setFunEmpty() {
//        if (llRecommendHead == null) return;
//        if (mFunData.size() > 0 || !mSkillData.isEmpty()) {
//            llRecommendHead.setVisibility(View.VISIBLE);
//        } else {
//            llRecommendHead.setVisibility(View.GONE);
//        }
//        getHeadHeight();
//    }


    private void getHeadHeight() {
        if (llRecommendHead != null)
            llRecommendHead.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                @Override
                public void onGlobalLayout() {
                    if (mScrollableLayout != null)
                        mScrollableLayout.setScrollMaxY(llRecommendHead.getHeight());
                    if (llRecommendHead != null) {
                        llRecommendHead.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    }
                }
            });
    }

    @Override
    public void pullToRefresh() {
        mPage = 1;
        fetchData();
    }

    public void refreshComplete() {
        if (mRefresh != null) {
            mRefresh.refreshComplete();
        }
    }

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (!isVisibleToUser) {
            stopPlayingVoice();
        }
    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (hidden) stopPlayingVoice();
    }

    public void stopPlayingVoice() {

    }

    public void pageResume() {
        random = HnTracking.INSTANCE.getRandomStr();
        HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getHOME_RECOMMEND(), random);
    }

    public void pagePause() {
        HnTracking.INSTANCE.onPageEnd(HnTrackingConstant.Companion.getHOME_RECOMMEND(), random);
    }


    public synchronized void getCommunityPublishPermission(String tagName) {
        if (mActivity == null) return;
        mActivity.showDoing("", null);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_CHECKRULE))
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (mActivity == null) return;
                        mActivity.done();
                        startActivity(new Intent(mActivity, HnCommunityPublishActivity.class)
                                .putExtra("tagName", tagName));
                    }

                    @Override
                    public void onRequestFailure(final int code, String msg) {
                        if (mActivity == null) return;
                        mActivity.done();
                        if (HnServiceErrorUtil.NOT_BIND_PHONE == code) {
                            HnBindPhoneHintActivity.luncher(mActivity);
                        } else {
                            openActivity(HnCommunityActivity.class);
                        }
                    }
                });
    }

    public void isShowUserAvatar(String skillRoomId, String music_game_show_avatar, String technician_show_avatar) {
        mSkillRoomId = skillRoomId;
        if (!TextUtils.isEmpty(music_game_show_avatar)) {
            mMusicHead = music_game_show_avatar;
        }
        if (!TextUtils.isEmpty(technician_show_avatar)) {
            mSkillHead = technician_show_avatar;

        }
    }

    public void notifyFastMatch() {
        if (mRefresh == null || getActivity() == null) return;
        mRefresh.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (mHomeBiz == null || getActivity() == null) return;
                if (Hawk.contains(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN)) {
                    CommDialog.newInstance(getActivity()).setClickListen(new CommDialog.OneSelDialog() {
                        @Override
                        public void sureClick() {

                        }
                    }).setContent(HnUiUtils.getString(R.string.please_exit_now_room)).showDialog();
                    return;
                }
            }
        }, 300);
    }

    @Override
    public View getScrollableView() {
        return null;
    }

    //    @OnClick({R.id.mTvAccompanyProject, R.id.mTvAccompanyReceiver,  R.id.mTvAccompanyLv,
//            R.id.mTvAccompanySex, R.id.mTvAccompanyOther,R.id.mTvAccompanyRecommend})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvAccompanyProject:

                break;
            case R.id.mTvAccompanyReceiver:
                break;
            case R.id.mTvAccompanyRecommend:
                setFilterTextColor("");
                mSelectLv = "0";
                mSelectSex = HnConstants.ALLSEX;
                mSelectOther = HnConstants.ALLSEX;
                mPage = 1;
                getSkillUserData();
                break;
            case R.id.mTvAccompanyLv:
                showFilterPop(view, HnSkillSingleFilterPop.Companion.getTYPE_SELECT_LV(), mSelectLvPos);
                break;
            case R.id.mTvAccompanySex:
                showFilterPop(view, HnSkillSingleFilterPop.Companion.getTYPE_SELECT_SEX(), mSelectSexPos);
                break;
            case R.id.mTvAccompanyOther:
                showFilterPop(view, HnSkillSingleFilterPop.Companion.getTYPE_SELECT_OTHER(), mSelectOtherPos);
                break;
        }
    }

    private void showFilterPop(View view, String type, int mSelectPos) {

        setFilterTextColor(type);
        if (mFilterPop == null) {
            mFilterPop = new HnSkillSingleFilterPop(mActivity);
            mFilterPop.init(type, new Function3<String, HnSexFilterModel, Integer, Unit>() {
                @Override
                public Unit invoke(String type, HnSexFilterModel item, Integer pos) {
                    if (HnSkillSingleFilterPop.Companion.getTYPE_SELECT_LV().equals(type)) {
                        mSelectLvPos = pos;
                        mSelectLv = item.getId();
                    } else if (HnSkillSingleFilterPop.Companion.getTYPE_SELECT_OTHER().equals(type)) {
                        mSelectOtherPos = pos;
                        mSelectOther = item.getId();
                    } else if (HnSkillSingleFilterPop.Companion.getTYPE_SELECT_SEX().equals(type)) {
                        mSelectSexPos = pos;
                        mSelectSex = item.getId();
                    }

                    mPage = 1;
                    getSkillUserData();
                    setFilterTextColor("-1");
                    return null;
                }
            });
            mFilterPop.setOnDismissListener(new BasePopupWindow.OnDismissListener() {
                @Override
                public void onDismiss() {
                    mFilterPop = null;
                    setFilterTextColor("-1");
                }
            });
        }
        if (mFilterPop == null) return;
        mFilterPop.setData(mSelectPos, type, mLvData);

        if (!mFilterPop.isShowing()) {
            mFilterPop.showPopupWindow(view);
        }
    }

    private void setFilterTextColor(String type) {

    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void refreshHome(BaseParseModel model) {
        if (model == null) {
            return;
        }
        if (BaseParseModel.TYPE_REFRESH_HOME == model.getType()) {
            mPage = 1;
            fetchData();
        }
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
//                    HnRoomEnterActivity.luncher(mActivity, mBannerData.get(position).getCarousel_href(), false, "0", null);
                    HnRoomEnterActivity.actionStart(mActivity, HnTrackingConstant.Companion.getENTER_ROOM_BANNER(), mBannerData.get(position).getCarousel_href(), false, "0", null);
                } else if (HnBannerModel.UserProfile.equals(mBannerData.get(position).getCarousel_target_type())
                        && !TextUtils.isEmpty(mBannerData.get(position).getCarousel_href())) {
                    HnUserHomeActivity.luncher(mActivity, mBannerData.get(position).getCarousel_href());
                } else if (!TextUtils.isEmpty(mBannerData.get(position).getCarousel_href())) {
                    HnWebActivity.luncher(mActivity, HnAppConfigUtil.getAppName(), mBannerData.get(position).getCarousel_href(),
                            HnWebActivity.Banner, mBannerData.get(position).getCarousel_id(), mBannerData.get(position).getShare_flg());
                }
            }
        });
    }

    public void startBanner() {
        if (mBanner != null && mBannerData.size() > 0) mBanner.start();
    }

    public void stopBanner() {
        if (mBanner != null) mBanner.pause();
    }
}
