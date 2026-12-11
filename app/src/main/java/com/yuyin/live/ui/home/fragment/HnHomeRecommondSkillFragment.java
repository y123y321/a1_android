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
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.base.BaseParseModel;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.location.HnLocationBiz;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.userguide.newbieguide.core.Controller;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.lzy.okgo.OkGo;
import com.orhanobut.hawk.Hawk;
import com.rance.chatui.enity.MessageType;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnBannerModel;
import com.reslibrarytwo.model.HnHomeSkillFunModel;
import com.reslibrarytwo.model.HnHomeSkillFunNewModel;
import com.reslibrarytwo.model.HnSkillLevelModel;
import com.reslibrarytwo.model.HnSkillUserListModel;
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
import com.yuyin.live.ui.invite.activity.HnInviteActivity;
import com.yuyin.live.ui.setting.activity.HnRealNameActivity;
import com.yuyin.live.ui.setting.activity.HnRealNameStateActivity;
import com.yuyin.live.ui.skill.activity.HnSkillAllCateActivity;
import com.yuyin.live.ui.skill.activity.HnSkillCateDetailActivity;
import com.yuyin.live.ui.user.activity.HnMineSignAndTaskActivity;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.home.adapter.HnHomeSkillAdapter;
import com.yuyin.live.ui.home.adapter.HnHomeSkillFunAdapter;
import com.yuyin.live.ui.skill.adapter.HnSkillCateUserAdapter;
import com.yuyin.live.base.fragment.BaseScollFragment;
import com.yuyin.live.biz.HnHomeBiz;
import com.yuyin.live.biz.HnMusicBiz;
import com.yuyin.live.biz.HnSkillBiz;
import com.yuyin.live.ui.skill.dialog.HnSkillSingleFilterPop;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.ui.mall.activity.HnMyDressUpActivity;
import com.yuyin.live.ui.skill.model.HnSexFilterModel;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;
import com.yuyin.live.widget.scollorlayout.ScrollableRecyclerLayout;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import razerdp.basepopup.BasePopupWindow;

/**
 * 首页推荐
 */
public class HnHomeRecommondSkillFragment extends BaseScollFragment implements BaseRequestStateListener {

    private PtrClassicFrameLayout mRefresh;
    private ScrollableRecyclerLayout mScrollableLayout;
    private RecyclerView mRecyclerFun;
    private LinearLayout llRecommendHead;
    private TextView mTvAccompanyProject;
    private TextView mTvAccompanyReceiver;
    private TextView mTvAccompanyRecommend;
    private TextView mTvAccompanyLv;
    private TextView mTvAccompanySex;
    private TextView mTvAccompanyOther;
    private RecyclerView mRecycler;
    private HnLoadingLayout mLoadLayout;
    private ImageView rlCallEar;
    private LinearLayout llGuideContainer;
    private View viewTemp;

    private HnHomeBiz mHomeBiz;
    private HnMusicBiz musicBiz;
    private HnSkillBiz mSkillBiz;
    private int mPage = 1;

    private String mSkillHead, mMusicHead, mSkillRoomId;
    private List<HnHomeSkillFunModel.DBean.ListBean> mFunData = new ArrayList<>();
    private HnHomeSkillFunAdapter mFunAdapter;

    private HnSkillCateUserAdapter mAdapter;
    private View mEmptyLayout;

    private String mSelectLv = "0", mSelectSex = HnConstants.ALLSEX, mSelectOther = HnConstants.ALLSEX;
    private int mSelectLvPos = -1, mSelectSexPos = -1, mSelectOtherPos = -1;
    private HnSkillSingleFilterPop mFilterPop;
    private ArrayList<HnSexFilterModel> mLvData = new ArrayList<>();


    private RecyclerView rvHomeSkill;
    private HnHomeSkillAdapter mSkillAdapter;
    private ArrayList<HnHomeSkillFunModel.DBean.ListBean> mSkillData = new ArrayList<>();

    public static HnHomeRecommondSkillFragment newInstance() {
        HnHomeRecommondSkillFragment fragment = new HnHomeRecommondSkillFragment();
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_home_recommond_skill;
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

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initViewId(view);
        initViewListener();
        initMView();
        fetchData();
    }


    private void initViewListener() {
        if (rlCallEar != null) {
            ExtKt.onClick(rlCallEar, 1000, imageView -> {
//                SkillCateAllAndListActivity.Companion.start(mActivity);
                return null;
            });
        }
        if (mTvAccompanyProject != null) {
            ExtKt.onClick(mTvAccompanyProject, 800, new Function1<TextView, Unit>() {
                @Override
                public Unit invoke(TextView textView) {
                    if (mScrollableLayout != null) {
                        mScrollableLayout.scrollTo(0, 0);
                    }
                    if (mRecycler != null) {
                        mRecycler.smoothScrollToPosition(0);
                    }
                    return null;
                }
            });
        }
        if (mTvAccompanyRecommend != null) {
            ExtKt.onClick(mTvAccompanyRecommend, 800, new Function1<TextView, Unit>() {
                @Override
                public Unit invoke(TextView textView) {
                    setFilterTextColor("");
                    mSelectLv = "0";
                    mSelectSex = HnConstants.ALLSEX;
                    mSelectOther = HnConstants.ALLSEX;
                    mPage = 1;
                    getSkillUserData();
                    return null;
                }
            });
        }
        if (mTvAccompanyLv != null) {
            ExtKt.onClick(mTvAccompanyLv, 800, new Function1<TextView, Unit>() {
                @Override
                public Unit invoke(TextView textView) {
                    showFilterPop(textView, HnSkillSingleFilterPop.Companion.getTYPE_SELECT_LV(), mSelectLvPos);
                    return null;
                }
            });
        }

        if (mTvAccompanySex != null) {
            ExtKt.onClick(mTvAccompanySex, 800, new Function1<TextView, Unit>() {
                @Override
                public Unit invoke(TextView textView) {
                    showFilterPop(textView, HnSkillSingleFilterPop.Companion.getTYPE_SELECT_SEX(), mSelectSexPos);
                    return null;
                }
            });
        }

        if (mTvAccompanyOther != null) {
            ExtKt.onClick(mTvAccompanyOther, 800, new Function1<TextView, Unit>() {
                @Override
                public Unit invoke(TextView textView) {
                    showFilterPop(textView, HnSkillSingleFilterPop.Companion.getTYPE_SELECT_OTHER(), mSelectOtherPos);
                    return null;
                }
            });
        }
    }

    private void initViewId(View view) {
        mRefresh = view.findViewById(R.id.ptr_refresh);
        mScrollableLayout = view.findViewById(R.id.scrollable_layout);
        mRecyclerFun = view.findViewById(R.id.mRecyclerFun);
        llRecommendHead = view.findViewById(R.id.llRecommendHead);
        mTvAccompanyProject = view.findViewById(R.id.mTvAccompanyProject);
        mTvAccompanyReceiver = view.findViewById(R.id.mTvAccompanyReceiver);
        mTvAccompanyReceiver.setText(getString(R.string.accompany_receiver, HnAppConfigUtil.getAppName()));
        mTvAccompanyRecommend = view.findViewById(R.id.mTvAccompanyRecommend);
        mTvAccompanyLv = view.findViewById(R.id.mTvAccompanyLv);
        mTvAccompanySex = view.findViewById(R.id.mTvAccompanySex);
        mTvAccompanyOther = view.findViewById(R.id.mTvAccompanyOther);
        mLoadLayout = view.findViewById(R.id.loading);
        mRecycler = view.findViewById(R.id.mRecycler);
        viewTemp = view.findViewById(R.id.viewTemp);
        rlCallEar = view.findViewById(R.id.rlCallEar);
        llGuideContainer = view.findViewById(R.id.llGuideContainer);
        rvHomeSkill = view.findViewById(R.id.rvHomeSkill);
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
        mLoadLayout.setStatus(HnLoadingLayout.Loading);
        mLoadLayout.setEmptyText((R.string.now_no_data));
        mLoadLayout.setOnReloadListener(new HnLoadingLayout.OnReloadListener() {
            @Override
            public void onReload(View v) {
                mPage = 1;
                fetchData();
            }
        });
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
        GridLayoutManager manager = new GridLayoutManager(mActivity, 6) {
            @Override
            public boolean canScrollVertically() {
                return false;
            }

            @Override
            public boolean canScrollHorizontally() {
                return false;
            }
        };
        manager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() {
            @Override
            public int getSpanSize(int position) {
                if (position < mFunData.size() && HnHomeSkillFunModel.TYPE_Banner == mFunData.get(position).getType()) {
                    return 3;
                } else if (position < mFunData.size() && HnHomeSkillFunModel.TYPE_Bottom == mFunData.get(position).getType()) {
                    return 3;
                } else {
                    return 2;//独占一行
                }
            }
        });
        mRecyclerFun.setLayoutManager(manager);
        mFunAdapter = new HnHomeSkillFunAdapter(mActivity, mFunData);
        mRecyclerFun.setAdapter(mFunAdapter);
        mRecyclerFun.setHasFixedSize(true);

        mFunAdapter.setOnItemViewClickListener(new HnHomeSkillFunAdapter.OnItemViewClickListener() {
            @Override
            public void onItemClick(HnHomeSkillFunModel.DBean.ListBean bean) {
                if (bean == null || TextUtils.isEmpty(bean.getTarget_type())) {
                    return;
                }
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
                        EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.Home_Change_Tab, "1"));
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
                    case HnBannerModel.New_Market:
                        if (getActivity() == null || mActivity == null) {
                            return;
                        }
                        HnNewUserMarketActivity.Companion.actionStart(mActivity);
                        break;
                }
            }
        });


    }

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
        mRecycler.setHasFixedSize(true);
        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnSkillCateUserAdapter(new ArrayList<>(), false);
        mRecycler.setAdapter(mAdapter);

        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mEmptyLayout.setBackgroundColor(ContextCompat.getColor(mActivity, R.color.main_item_bg));
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);
        mScrollableLayout.getHelper().setCurrentScrollableContainer(this);

        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(3);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            mPage = mPage + 1;
            getSkillUserData();
        });
    }


    private void initRefresh() {
        mRefresh.disableWhenHorizontalMove(true);
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                fetchData();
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
            if (mTvAccompanyProject == null) return;
            if (maxY - currentY > 40) {
                if (mTvAccompanyProject.getVisibility() == View.VISIBLE) {
                    mTvAccompanyProject.setVisibility(View.GONE);
                    mTvAccompanyReceiver.setSelected(false);
                    mTvAccompanyReceiver.setTextSize(14);
                }
            } else {
                if (mTvAccompanyProject.getVisibility() != View.VISIBLE) {
                    mTvAccompanyProject.setVisibility(View.VISIBLE);
                    mTvAccompanyReceiver.setSelected(true);
                    mTvAccompanyReceiver.setTextSize(16);
                }
            }
        });
    }

    @Override
    public void fetchData() {
        if (mPage == 1) {
//            mHomeBiz.getHomeSkillFunDataNew();
            mHomeBiz.getHomeSkillFun();
        }
        getSkillUserData();
    }

    private void addFunSkelenomData() {
        mFunData.clear();
        mFunData.add(new HnHomeSkillFunModel.DBean.ListBean(HnHomeSkillFunModel.TYPE_Top));
        mFunData.add(new HnHomeSkillFunModel.DBean.ListBean(HnHomeSkillFunModel.TYPE_Top));
        mFunData.add(new HnHomeSkillFunModel.DBean.ListBean(HnHomeSkillFunModel.TYPE_Top));
        mFunData.add(new HnHomeSkillFunModel.DBean.ListBean(HnHomeSkillFunModel.TYPE_Bottom));
        mFunData.add(new HnHomeSkillFunModel.DBean.ListBean(HnHomeSkillFunModel.TYPE_Bottom));
        mFunData.add(new HnHomeSkillFunModel.DBean.ListBean(HnHomeSkillFunModel.TYPE_Bottom));
        mFunData.add(new HnHomeSkillFunModel.DBean.ListBean(HnHomeSkillFunModel.TYPE_Banner));
//        if (mSkillAdapter != null) {
//            mSkillData.clear();
//            mSkillData.add(new HnHomeSkillFunModel.DBean.ListBean(HnHomeSkillFunModel.TYPE_Top));
//            mSkillData.add(new HnHomeSkillFunModel.DBean.ListBean(HnHomeSkillFunModel.TYPE_Top));
//            mSkillData.add(new HnHomeSkillFunModel.DBean.ListBean(HnHomeSkillFunModel.TYPE_Top));
//        }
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
    }

    @Override
    public void onPause() {
        super.onPause();
        stopPlayingVoice();
    }

    @Override
    public void requestSuccess(String type, String pageId, Object obj) {
        if (mActivity == null || mHomeBiz == null) return;
        refreshComplete();
        mActivity.done();
        if (mHomeBiz.Home_Skill_Fun.equals(type)) {
            HnHomeSkillFunModel model = (HnHomeSkillFunModel) obj;
            if (model.getD().getList() != null) {
                mFunData.clear();
                for (int i = 0; i < model.getD().getList().size(); i++) {
                    if (HnBannerModel.Party_Room.equals(model.getD().getList().get(i).getTarget_type()) && model.getD().getList().get(i).getRoom_list().size() > 0) {
                        model.getD().getList().get(i).setType(HnHomeSkillFunModel.TYPE_Banner);
                    } else if (i < 3) {
                        model.getD().getList().get(i).setType(HnHomeSkillFunModel.TYPE_Top);
                    } else {
                        model.getD().getList().get(i).setType(HnHomeSkillFunModel.TYPE_Bottom);
                    }
                }
                mFunData.clear();
                mFunData.addAll(model.getD().getList());
                mFunAdapter.notifyDataSetChanged();
            }
            setFunEmpty();
            showGuide();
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
            showGuide();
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
        } else if (mSkillBiz.SkillUserList.equals(type)) {
            HnUiUtils.closeRefresh(mRefresh);
            HnSkillUserListModel model = (HnSkillUserListModel) obj;
            if (model.getD() != null && model.getD().getList() != null) {
                if (model.getD().getList().size() <= 0) {
                    HnUiUtils.showEmptyView(mLoadLayout, mAdapter.getData().size(), mAdapter, mEmptyLayout);
                    loadSuccess(false);
                    return;
                }
                if (mPage == 1) {
                    mAdapter.setNewInstance(model.getD().getList());
                } else {
                    mAdapter.addData(model.getD().getList());
                }
            }
            HnUiUtils.showEmptyView(mLoadLayout, mAdapter.getData().size(), mAdapter, mEmptyLayout);
            loadSuccess(!"N".equals(model.getD().getNext_page()));
            if (mPage == 1 && mRecycler != null && mAdapter != null && mAdapter.getData().size() > 0) {
                mRecycler.smoothScrollToPosition(0);
            }
        }
    }


    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mHomeBiz == null) return;
        mActivity.done();
        if (mSkillBiz.SkillUserList.equals(type)) {
            HnUiUtils.closeRefresh(mRefresh);
            HnUiUtils.showEmptyView(mLoadLayout, mAdapter.getData().size(), mAdapter, mEmptyLayout);
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.getData().size());
        } else if (mHomeBiz.Home_Skill_Fun.equals(type)) {
            setFunEmpty();
        } else {
            HnToastUtils.showCenterToast(msg);
        }
    }

    private void loadSuccess(boolean canLoadMore) {
        try {
            if (mAdapter == null) return;
            if (!canLoadMore) {
                mAdapter.getLoadMoreModule().loadMoreEnd(false);
            } else {
                mAdapter.getLoadMoreModule().loadMoreComplete();
            }
        } catch (Exception e) {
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

    public synchronized void showEmptyView() {
        if (mAdapter == null || mAdapter.getData().size() < 1) {
            if (mAdapter != null && mEmptyLayout != null) {
                if ((ViewGroup) (mEmptyLayout.getParent()) != null) {
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                }
                mAdapter.setEmptyView(mEmptyLayout);
            }
        }
    }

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
        if (mAdapter != null) {
            mAdapter.setPlayingStop();
        }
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
        return mRecycler;
    }

    //    @OnClick({R.id.mTvAccompanyProject, R.id.mTvAccompanyReceiver,  R.id.mTvAccompanyLv,
//            R.id.mTvAccompanySex, R.id.mTvAccompanyOther,R.id.mTvAccompanyRecommend})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvAccompanyProject:
                if (mScrollableLayout != null) {
                    mScrollableLayout.scrollTo(0, 0);
                }
                if (mRecycler != null) {
                    mRecycler.smoothScrollToPosition(0);
                }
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
        if (!mScrollableLayout.isSticked()) {
            mScrollableLayout.scrollTo(0, mScrollableLayout.getMaxY());
        }
        setFilterTextColor(type);
        if (mFilterPop == null) {
            mFilterPop = new HnSkillSingleFilterPop(mActivity);
            mFilterPop.init(type, new Function3<String, HnSexFilterModel, Integer, Unit>() {
                @Override
                public Unit invoke(String type, HnSexFilterModel item, Integer pos) {
                    if (HnSkillSingleFilterPop.Companion.getTYPE_SELECT_LV().equals(type)) {
                        mSelectLvPos = pos;
                        mTvAccompanyLv.setText(item.getText());
                        mSelectLv = item.getId();
                    } else if (HnSkillSingleFilterPop.Companion.getTYPE_SELECT_OTHER().equals(type)) {
                        mSelectOtherPos = pos;
                        mTvAccompanyOther.setText(item.getText());
                        mSelectOther = item.getId();
                        if (mSelectOtherPos == 1)
                            mTvAccompanyOther.setText(R.string.order_receiving);
                    } else if (HnSkillSingleFilterPop.Companion.getTYPE_SELECT_SEX().equals(type)) {
                        mSelectSexPos = pos;
                        mTvAccompanySex.setText(item.getText());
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
        if (TextUtils.isEmpty(type)) {
            mTvAccompanyRecommend.setSelected(true);
            mTvAccompanyLv.setSelected(false);
            mTvAccompanySex.setSelected(false);
            mTvAccompanyOther.setSelected(false);

            mTvAccompanyLv.setText(R.string.level);
            mTvAccompanySex.setText(R.string.user_sex);
            mTvAccompanyOther.setText(R.string.other);
            return;
        }
        if (HnSkillSingleFilterPop.Companion.getTYPE_SELECT_LV().equals(type)) {
            mTvAccompanyLv.setSelected(true);
            mTvAccompanySex.setSelected(false);
            mTvAccompanyOther.setSelected(false);
            mTvAccompanyRecommend.setSelected(false);
        } else if (HnSkillSingleFilterPop.Companion.getTYPE_SELECT_OTHER().equals(type)) {
            mTvAccompanyLv.setSelected(false);
            mTvAccompanySex.setSelected(false);
            mTvAccompanyOther.setSelected(true);
            mTvAccompanyRecommend.setSelected(false);
        } else if (HnSkillSingleFilterPop.Companion.getTYPE_SELECT_SEX().equals(type)) {
            mTvAccompanyLv.setSelected(false);
            mTvAccompanySex.setSelected(true);
            mTvAccompanyOther.setSelected(false);
            mTvAccompanyRecommend.setSelected(false);
        } else {
            mTvAccompanyLv.setSelected(false);
            mTvAccompanySex.setSelected(false);
            mTvAccompanyOther.setSelected(false);
            mTvAccompanyRecommend.setSelected(false);
        }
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

    private Controller guideMain;

    public void showGuide() {

//        if (mActivity == null || ((HnMainActivity) mActivity).getCurrentVpPos() != 0 || llGuideContainer == null)
//            return;
//        if (Hawk.contains(HnConstants.GuideSetting.Guide_Home_Main)) return;
//        llGuideContainer.postDelayed(new Runnable() {
//            @Override
//            public void run() {
//                if (mActivity == null) return;
//                if (HnUtils.findFragmentByTag(mActivity)) return;
//                if (((HnMainActivity) mActivity).isShowGuide()) return;
//                Hawk.put(HnConstants.GuideSetting.Guide_Home_Main, true);
//                try {
//                    guideMain = NewbieGuide.with(mActivity)
//                            .setLabel("guideMain")
//                            .alwaysShow(true)
//                            .setOnPageChangedListener(new OnPageChangedListener() {
//                                @Override
//                                public void onPageChanged(int page) {
//                                    if (page == 1) {
//                                        if (mScrollableLayout != null) {
//                                            mScrollableLayout.scrollTo(0, mScrollableLayout.getMaxY());
//                                        }
//                                    }
//                                }
//                            })
//                            .setOnGuideChangedListener(new OnGuideChangedListener() {
//                                @Override
//                                public void onShowed(Controller controller) {
//                                    if (mActivity == null || mActivity.isFinishing()) return;
//                                    ((HnMainActivity) mActivity).setShowGuide(true);
//                                }
//
//                                @Override
//                                public void onRemoved(Controller controller) {
//                                    if (mActivity == null || mActivity.isFinishing()) return;
//                                    ((HnMainActivity) mActivity).setShowGuide(false);
//                                    if (mScrollableLayout != null) {
//                                        mScrollableLayout.scrollTo(0, 0);
//                                    }
//                                }
//                            })
//                            .addGuidePage(
//                                    GuidePage.newInstance()
//                                            .setEverywhereCancelable(true)
//                                            .addHighLight(llGuideContainer, GuideHighLight.Shape.ROUND_RECTANGLE, 0, HnUtils.dip2px(mActivity, 8))
//                                            .setLayoutRes(R.layout.layout_guide_main_step_1, R.id.ivGuideMainSkip)
//                                            .setOnLayoutInflatedListener(new OnLayoutInflatedListener() {
//                                                @Override
//                                                public void onLayoutInflated(View view, Controller controller) {
//                                                    if (view != null) {
//                                                        view.findViewById(R.id.ivGuideMainSkip).setOnClickListener(new View.OnClickListener() {
//                                                            @Override
//                                                            public void onClick(View v) {
//                                                                if (guideMain != null) {
//                                                                    guideMain.remove();
//                                                                }
//                                                            }
//                                                        });
//                                                    }
//                                                }
//                                            })
//                            )
//                            .addGuidePage(
//                                    GuidePage.newInstance()
//                                            .setEverywhereCancelable(true)
//                                            .addHighLight(viewTemp, GuideHighLight.Shape.ROUND_RECTANGLE, 0, HnUtils.dip2px(mActivity, 8))
//                                            .setLayoutRes(R.layout.layout_guide_main_step_2, R.id.ivSkip2)
//                            )
//                            .show();
//                } catch (Exception e) {
//                    e.printStackTrace();
//                }
//            }
//        }, 500);
    }
}
