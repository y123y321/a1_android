package com.yuyin.live.ui.home.fragment;

import static com.yuyin.live.room.TtRoomConstans.ROOM_LIST_TYPE_PART_CATEGORY;

import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.viewpager.widget.ViewPager;

import com.alibaba.android.arouter.launcher.ARouter;
import com.aliyun.aliyunface.utils.StringUtil;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.google.gson.Gson;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.banner.convenientbanner.ConvenientBanner;
import com.hn.library.banner.mzbanner.MZBannerView;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.tab.SlidingTabLayout;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnColorfulNicknameUtil;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.hn.library.view.group.HnLinearLayout;
import com.hn.library.view.image.HnImageView;
import com.orhanobut.hawk.Hawk;
import com.rance.chatui.util.EmotionUtils;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.reslibrarytwo.model.HnBannerModel;
import com.reslibrarytwo.model.HnHomeCateRoomModel;
import com.reslibrarytwo.model.HnHomeRecommendHotChatModel;
import com.reslibrarytwo.model.HnHomeRoomCateModel;
import com.yanzhenjie.permission.util.StringUtils;
import com.yuyin.live.R;
import com.yuyin.live.base.fragment.BaseScollFragment;
import com.yuyin.live.biz.HnHomeBiz;
import com.yuyin.live.floatingview.RedEnvelopeFloatingView;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.track.HnTrackingConstant;
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity;
import com.yuyin.live.ui.banner.DaDaBannerAdapter;
import com.yuyin.live.ui.chat.activity.HnChatPublicAndRichActivity;

import com.yuyin.live.ui.chat.model.HnPublicChatHistoryModel;
import com.yuyin.live.ui.chat.model.HnQuickRoomModel;
import com.yuyin.live.ui.home.activity.HnLiveRoomListActivity;
import com.yuyin.live.ui.home.activity.HnSkillGoldActivity;
import com.yuyin.live.ui.home.adapter.HnHomeCateRoomAdapter;
import com.yuyin.live.ui.home.adapter.HnHomePartyRecommendAdapter;
import com.yuyin.live.ui.invite.activity.HnInviteActivity;
import com.yuyin.live.ui.main.HnHomeNewPartyFragment;
import com.yuyin.live.ui.tab.HnScrollViewPagerAdapter;
import com.yuyin.live.ui.user.activity.HnMineSignAndTaskActivity;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.widget.DadaPublicChatView;
import com.yuyin.live.widget.scollorlayout.ScrollableViewPagerLayout;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 首页-玩柚
 */

public class HnHomePartyFragment extends BaseScollFragment implements BaseRequestStateListener {

//    View bannerLayout;
//    MZBannerView mBanner;
//    TextView mTvPublicChat;
//    LinearLayout publicChat;
//    HnImageView ivQuickHot,ivQuickFriend,ivQuickSkill;
//    ImageView mIvTuoCaoDaHui;
//    ImageView mIvDianTai;
//    ImageView mIvPaiPai;
    @BindView(R.id.recyclerview)
    HnMeaRecyclerView mRecycler;
    @BindView(R.id.loading_layout)
    HnLoadingLayout loading_layout;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;


    @BindView(R.id.rvRecommend)
    RecyclerView rvRecommend;
    @BindView(R.id.bannerLayout)
    HnLinearLayout bannerLayout;
    @BindView(R.id.mBanner)
    MZBannerView mBanner;
    @BindView(R.id.mTvPublicChat)
    TextView mTvPublicChat;
    @BindView(R.id.publicChat)
    LinearLayout publicChat;
    @BindView(R.id.ivQuickHot)
    HnImageView ivQuickHot;
    @BindView(R.id.ivQuickFriend)
    HnImageView ivQuickFriend;
    @BindView(R.id.ivQuickSkill)
    HnImageView ivQuickSkill;
    @BindView(R.id.recommendRoot)
    RelativeLayout recommendRoot;
    @BindView(R.id.userHeader)
    FrescoImageView userHeader;
    @BindView(R.id.userName)
    TextView userName;

    private HnHomePartyRecommendAdapter mRecommendAdapter;

    private List<HnBannerModel.DBean.CarouselBean> mBannerData = new ArrayList<>();


    private HnHomeBiz mHomeBiz;
    private int mPage = 1;
    private HnHomeCateRoomAdapter mAdapter;
    private View mEmptyLayout;


    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mHomeBiz = new HnHomeBiz(mActivity);
        mHomeBiz.setListener(this);
        initAdapter();
    }
    @Override
    public int getContentViewId() {
        return R.layout.fragment_home;
    }

    private void initAdapter(){

        mRefresh.disableWhenHorizontalMove(true);
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                fetchData();
            }
        });
        setLoadViewState(HnLoadingLayout.Loading, loading_layout);
//        loading_layout.setOnReloadListener(v -> {
//            mPage = 1;
//            fetchData();
//        });

//        ViewGroup.MarginLayoutParams layoutParams = (ViewGroup.MarginLayoutParams) mRecycler.getLayoutParams();
//        int i = HnUtils.dip2px(getContext(), 7);
//        layoutParams.leftMargin = i;
//        layoutParams.rightMargin = i;
//        mRecycler.setLayoutParams(layoutParams);

        mRecycler.setHasFixedSize(true);
        mRecycler.setLayoutManager(new HnLinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnHomeCateRoomAdapter(new ArrayList<>());

        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
//        mLoadLayout.setHintTextColor(Color.WHITE);
        mLoadLayout.setEmptyImage(R.drawable.icon_def_empty).setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mRecycler.setAdapter(mAdapter);
//        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            mPage += 1;
            fetchData();
        });


        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (position >= mAdapter.getDefItemCount()) return;

            HnRoomEnterActivity.actionStart(mActivity, HnTrackingConstant.Companion.getENTER_ROOM_PARTY_LIST(), mAdapter.getItem(position).getRoom_id(),
                    "Y".equals(mAdapter.getItem(position).getRoom_auth_flg()),
                    mAdapter.getItem(position).getRoom_user_id(), null);

        });
        mAdapter.setOnRvClickListener(new HnHomeCateRoomAdapter.OnRvClickListener() {
            @Override
            public void onClick(int position) {
                if (position >= mAdapter.getDefItemCount() || position < 0) return;
                HnRoomEnterActivity.actionStart(mActivity, HnTrackingConstant.Companion.getENTER_ROOM_PARTY_LIST(), mAdapter.getItem(position).getRoom_id(),
                        "Y".equals(mAdapter.getItem(position).getRoom_auth_flg()),
                        mAdapter.getItem(position).getRoom_user_id(), null);
            }
        });
        mAdapter.setTabBgMap(getTabBgMap());
//        mAdapter.setTabNameMap(getTagTextMap());


//        mHeaderView = LayoutInflater.from(mActivity).inflate(R.layout.header_layout_party_home_top, null);
//        rvRecommend = mHeaderView.findViewById(R.id.rvRecommend);
//        bannerLayout = mHeaderView.findViewById(R.id.bannerLayout);
//        mBanner = mHeaderView.findViewById(R.id.mBanner);
//        mTvPublicChat = mHeaderView.findViewById(R.id.mTvPublicChat);
//        publicChat = mHeaderView.findViewById(R.id.publicChat);
//        ivQuickHot = mHeaderView.findViewById(R.id.ivQuickHot);
//        ivQuickFriend = mHeaderView.findViewById(R.id.ivQuickFriend);
//        ivQuickSkill = mHeaderView.findViewById(R.id.ivQuickSkill);
//        mIvTuoCaoDaHui = mHeaderView.findViewById(R.id.mIvTuoCaoDaHui);
//        mIvDianTai = mHeaderView.findViewById(R.id.mIvDianTai);
//        mIvPaiPai = mHeaderView.findViewById(R.id.mIvPaiPai);
//        recommendRoot = mHeaderView.findViewById(R.id.recommendRoot);

        mRecommendAdapter = new HnHomePartyRecommendAdapter(getTabBgMap());
        rvRecommend.setLayoutManager(new GridLayoutManager(mActivity, 3) {
            @Override
            public boolean canScrollHorizontally() {
                return false;
            }

            @Override
            public boolean canScrollVertically() {
                return false;
            }
        });
        ivQuickHot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {  //视听盛宴
                mHomeBiz.getQuickRoom("hot");
            }
        });
        ivQuickFriend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {//玩柚交友
//                mHomeBiz.getQuickRoom("party_category");
                HnLiveRoomListActivity.launch(mActivity, "-1");
            }
        });
        ivQuickSkill.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) { //萌新
                if(HnUserControl.getInstance().haveSkill()){
                    HnSkillGoldActivity.launch(mActivity, 3);
                }else {//开黑
                    if(getParentFragment() instanceof HnHomeNewPartyFragment){
                        ((HnHomeNewPartyFragment) getParentFragment()).selectedTabByType(1);
                    }
                }
            }
        });
        publicChat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                HnChatPublicAndRichActivity.actionStart(mActivity, 0, "-1");
            }
        });
        mRecommendAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (mRecommendAdapter == null || position >= mRecommendAdapter.getData().size() || mActivity == null)
                    return;
                HnRoomEnterActivity.actionStart(mActivity,
                        HnTrackingConstant.Companion.getENTER_ROOM_PARTY_LIST(),
                        mRecommendAdapter.getData().get(position).getRoom_id(),
                        "Y".equals(mRecommendAdapter.getData().get(position).getRoom_auth_flg()),
                        mRecommendAdapter.getData().get(position).getRoom_user_id(), null);
            }
        });


        rvRecommend.setAdapter(mRecommendAdapter);

        initBanner();
    }


    @Override
    public void requesting() {
        //开始请求时，显示进度加载弹窗
        setLoadViewState(HnLoadingLayout.Loading, loading_layout);
    }

    private Map<String, String> getTabBgMap() {
        if (getParentFragment() != null) {
            if(getParentFragment() instanceof HnHomeNewPartyFragment){
                return ((HnHomeNewPartyFragment) getParentFragment()).getTagBgMap();
            }
        }
        return new HashMap<>();
    }
    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || getActivity() == null || mHomeBiz == null) return;
        refreshFinish();
        if (mHomeBiz.PublicChatHistory.equals(type)){
            if (!isAdded() || getView() == null || userHeader == null
                    || userName == null || mTvPublicChat == null) {
                return;
            }
            HnPublicChatHistoryModel bean = (HnPublicChatHistoryModel)obj;
            if(bean !=null&&bean.getD() !=null && bean.getD().getList() !=null && !bean.getD().getList().isEmpty()){
                HnPublicChatHistoryModel.DBean.ListBean chatBean = bean.getD().getList().get(0);
                if (chatBean == null) return;
                FrescoExtKt.setControllerDefUrl(userHeader,chatBean.getUser_avatar());
                String nickName = chatBean.getUser_nickname();
                String displayNickname = !TextUtils.isEmpty(nickName)
                        ? (nickName.length() > 6 ? nickName.substring(0, 6) + "..." : nickName) : "";
                userName.setText(HnColorfulNicknameUtil.buildNickname(
                        displayNickname, chatBean.getUser_colorful_nickname()));
                mTvPublicChat.setText(EmotionUtils.getCenterEmotionContent(
                        mActivity, mTvPublicChat, "：" + chatBean.getPublic_chat_content()));
            }
        }else if(mHomeBiz.QuickRoom.equals(type)){
            HnQuickRoomModel bean = (HnQuickRoomModel)obj;
            if(bean !=null&&bean.getD() !=null){
                HnRoomEnterActivity.actionStart(mActivity,
                        HnTrackingConstant.Companion.getENTER_ROOM_HOME_RECOMMOND(),
                        bean.getD().getRoom_id(),
                        false,
                        bean.getD().getRoom_user_id(),
                        null);
            }
        } else if (mHomeBiz.HomeRoomList.equals(type)) {
            HnHomeCateRoomModel model = (HnHomeCateRoomModel) obj;
            int times_remove = 0;//移除次数
            if (model != null && model.getD() != null) {
                HnHomeCateRoomModel.DBean dBean = model.getD();
                List<HnHomeCateRoomModel.DBean.ListBean> roomList = dBean.getList();
                List<HnHomeCateRoomModel.DBean.ListBean> recommendList = dBean.getRecommend_list();
                if (roomList != null && !roomList.isEmpty()) {

                    if (recommendList != null && !recommendList.isEmpty()) {
                        HnHomeCateRoomModel.DBean.ListBean bean;
                        HnHomeCateRoomModel.DBean.ListBean recommendBean;
                        for (int i = roomList.size() - 1; i >= 0; i--) {
                            if (times_remove >= recommendList.size()) break;
                            bean = roomList.get(i);
                            for (int j = 0; j < recommendList.size(); j++) {
                                recommendBean = recommendList.get(j);
                                if (bean != null && !TextUtils.isEmpty(bean.getRoom_id())) {
                                    if (recommendBean != null && bean.getRoom_id().equals(recommendBean.getRoom_id())) {
                                        roomList.remove(i);
                                        times_remove++;
                                    }
                                }
                            }
                        }
                    }
                    if (mPage == 1) {
                        mAdapter.setList(roomList);
                    } else {
                        mAdapter.addData(roomList);
                    }
                } else if (mPage == 1) {
                    mAdapter.setList(null);
                }

                if(recommendList!=null){
                    if (recommendList != null && !recommendList.isEmpty()) {
                        recommendRoot.setVisibility(View.VISIBLE);
                        mRecommendAdapter.setList(recommendList);
                    }else {
                        recommendRoot.setVisibility(View.GONE);
                        mRecommendAdapter.setList(null);
                    }
//                    mRecommendAdapter.getLoadMoreModule().loadMoreComplete();
                }
            } else {
                if (mPage == 1) {
                    mAdapter.setList(null);
                }
            }
            showEmptyView();
            List<HnHomeCateRoomModel.DBean.ListBean> roomList = model != null && model.getD() != null ? model.getD().getList() : null;
            if ((20 - times_remove) < 16 || roomList == null
                    || roomList.size()<6) {
                mAdapter.getLoadMoreModule().loadMoreEnd(false);
            } else {
                mAdapter.getLoadMoreModule().loadMoreComplete();
            }
            refreshFinish();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || getActivity() == null) return;
        //成功之后关闭进度加载

        if (mHomeBiz.HomeRoomList.equals(type)) {
            if (mRecommendAdapter.getDefItemCount() == 0) {
                if(recommendRoot!=null){
                    recommendRoot.setVisibility(View.GONE);
                }
            }
            HnToastUtils.showBottomToast(msg);
            refreshFinish();
        }
    }



    @Override
    public void fetchData() {
        mHomeBiz.getPublicChatHistory(true);
        mHomeBiz.getRoomListData("hot", "-1", mPage, true);
        getBannerData();
        setmRefresh();
    }


    private void refreshAll(){
//        mHomeBiz.getHomeRecommendHotChatList();//热聊

        mHomeBiz.getRoomListData("hot", "-1", mPage, true);
    }

    private void initBanner() {
        Log.e("---ssssbanner",mBannerData.size()+"");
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
                    HnWebActivity.luncher(mActivity, HnAppConfigUtil.getAppName(), mBannerData.get(position).getCarousel_href(),
                            HnWebActivity.Banner, mBannerData.get(position).getCarousel_id(), mBannerData.get(position).getShare_flg());
                }
            }
        });

        getBannerData();
    }


    @Override
    public void onResume() {
        super.onResume();
        setmRefresh();
    }


    private void setmRefresh(){
        if(ivQuickSkill!=null){
            if(HnUserControl.getInstance().haveSkill()){
                ivQuickSkill.setImageResource(R.drawable.icon_quick_roomenter4);
            }else {
                ivQuickSkill.setImageResource(R.drawable.icon_quick_roomenter3);
            }
        }
    }


    @Override
    public void onPause() {
        super.onPause();
        stopBanner();
    }

    public void startBanner() {
        if (mBanner != null && mBannerData.size() > 0) mBanner.start();
    }

    public void stopBanner() {
        if (mBanner != null) mBanner.pause();
    }

    private void getBannerData() {
        HnUserControl.getInstance().getBanner(HnConstants.BannerType.BannerParty, new HnUserControl.OnBannerListener() {
            @Override
            public void onSuccess(List<HnBannerModel.DBean.CarouselBean> banners) {
                if (bannerLayout != null) bannerLayout.setVisibility(View.VISIBLE);
                mBannerData.clear();
                mBannerData.addAll(banners);
                if (mBanner != null) {
                    mBanner.setPages(mBannerData, () -> new DaDaBannerAdapter());
                }
                startBanner();
            }

            @Override
            public void onError(int errCode, String msg) {
                stopBanner();
                if (bannerLayout != null) bannerLayout.setVisibility(View.GONE);
                HnToastUtils.showBottomToast(msg);
            }
        });

    }

    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, loading_layout);

        if (mAdapter != null && mAdapter.getDefItemCount() < 1 && mEmptyLayout != null) {
            if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
            mAdapter.setEmptyView(mEmptyLayout);
        }
        setNetwork(loading_layout);
    }

    protected void refreshFinish() {
        if (mRefresh != null) {
            mRefresh.refreshComplete();
        }
//        refreshComplete();
    }


    @Override
    public void pullToRefresh() {
        mPage = 1;
//        refreshAll();
        fetchData();
    }

    @Override
    public void refreshComplete() {

    }

    @Override
    public void onDestroyView() {
        if (mHomeBiz != null) {
            mHomeBiz.setListener(null);
        }
        super.onDestroyView();
    }

    @Override
    public View getScrollableView() {
        return mRecycler;
    }
}
