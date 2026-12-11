package com.yuyin.live.ui.home.fragment;

import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.banner.convenientbanner.ConvenientBanner;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.HnBannerModel;
import com.reslibrarytwo.model.HnHomeCateRoomModel;
import com.reslibrarytwo.model.HnLiveRoomModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity;
import com.yuyin.live.ui.invite.activity.HnInviteActivity;
import com.yuyin.live.ui.user.activity.HnMineSignAndTaskActivity;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.home.adapter.HnHomeCateRoomNewAdapter;
import com.yuyin.live.ui.home.adapter.HnHomeLiveRoomAdapter;
import com.yuyin.live.base.fragment.BaseScollFragment;
import com.yuyin.live.biz.HnHomeBiz;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.track.HnTrackingConstant;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;

import butterknife.BindView;

public class HnHomeSkillChildFragment extends BaseScollFragment implements BaseRequestStateListener {

    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private View mEmptyLayout;
    private View headerView;
    private HnHomeLiveRoomAdapter mAdapterLive;
    private RecyclerView rvPartyHOme;
    private TextView tvHost;
    private TextView tvPartyTitle;
    private TextView tvMorelIVe;
    private TextView tvMoreSkill;
    private RelativeLayout rlHostitle;
    private HnHomeCateRoomNewAdapter mAdapterParty;
    private HnHomeBiz mHomeBiz;

    public void scrollToTop() {
        if (mRecycler != null) {
            mRecycler.scrollToPosition(0);
        }
    }

    @Override
    public void pullToRefresh() {

    }

    public void changeColor1(boolean white) {
        if (mActivity == null || tvPartyTitle == null) {
            return;
        }
        if (white) {
            tvPartyTitle.setTextColor(ContextCompat.getColor(mActivity, R.color.comm_text_color_white));
            tvMoreSkill.setTextColor(ContextCompat.getColor(mActivity, R.color.comm_text_color_white));
            tvMoreSkill.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.icon_right22, 0);
        } else {
            tvPartyTitle.setTextColor(ContextCompat.getColor(mActivity, R.color.comm_text_color_black));
            tvMoreSkill.setTextColor(ContextCompat.getColor(mActivity, R.color.comm_text_color_black_s));
            tvMoreSkill.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.icon_right, 0);

        }
    }

    public void changeColor2(boolean white) {
        if (mActivity == null || tvHost == null) {
            return;
        }
        if (white) {
            tvHost.setTextColor(ContextCompat.getColor(mActivity, R.color.comm_text_color_white));

        } else {
            tvHost.setTextColor(ContextCompat.getColor(mActivity, R.color.comm_text_color_black));

        }
    }

    @Override
    public void refreshComplete() {

    }

    @Override
    public int getContentViewId() {
        return R.layout.common_layout;
//        return R.layout.fragment_home_skill_child;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        if (mActivity != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mRefresh.getLayoutParams();
            layoutParams.topMargin = HnUtils.dip2px(mActivity, 0);
            layoutParams.leftMargin = HnUtils.dip2px(mActivity, 8);
            layoutParams.rightMargin = HnUtils.dip2px(mActivity, 8);
            mRefresh.setLayoutParams(layoutParams);

//            mLoadLayout.setBackground(ContextCompat.getDrawable(mActivity, R.drawable.shape_bg_main_gradient));
        }

        mHomeBiz = new HnHomeBiz(mActivity);
        mHomeBiz.setListener(this);
        mRefresh.setMode(PtrFrameLayout.Mode.NONE);
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            fetchData();
        });
        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        headerView = LayoutInflater.from(mActivity).inflate(R.layout.header_home_skill, null);
        rvPartyHOme = headerView.findViewById(R.id.rvPartyHOme);
        rlHostitle = headerView.findViewById(R.id.rlHostitle);
        tvHost = headerView.findViewById(R.id.tvHost);
        tvPartyTitle = headerView.findViewById(R.id.tvPartyTitle);
        tvPartyTitle.setText(getString(R.string.hot_party, HnAppConfigUtil.getAppName()));
        tvMoreSkill = headerView.findViewById(R.id.tvMoreSkill);
        tvMorelIVe = headerView.findViewById(R.id.tvMorelIVe);
        tvMorelIVe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                EventBus.getDefault().post(new EventBusBean(980, "", null));
            }
        });
        tvMoreSkill.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                EventBus.getDefault().post(new EventBusBean(981, "", null));
            }
        });
        initRvParty();
        initRvLIVE();
    }

    private int mHeight = 0;

    public int getHeightLocation() {
        return mHeight;
    }

    private void getLocation() {
        if (tvHost == null) return;
        tvHost.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                int[] mHostLocation = new int[2];
                tvHost.getLocationOnScreen(mHostLocation);
                mHeight = mHostLocation[1];
                HnLogUtils.e("getLocation", "height:" + mHeight);
                tvHost.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
    }

    private void initRvLIVE() {
        mAdapterLive = new HnHomeLiveRoomAdapter(new ArrayList<>());
        GridLayoutManager layoutManager = new GridLayoutManager(mActivity, 2);
        mRecycler.setLayoutManager(layoutManager);

        mAdapterLive.setOnItemClickListener((adapter, view, position) -> {
            if (position >= mAdapterLive.getData().size()) return;
            HnRoomEnterActivity.luncher(mActivity, mAdapterLive.getData().get(position).getRoom_id(), false, "", null);
        });
//        mAdapterLive.setOnRvClickListener(new HnHomeLiveRoomAdapter4.OnRvClickListener() {
//            @Override
//            public void onBannerClick(HnBannerModel.DBean.CarouselBean banner) {
//                if (banner != null && !ConvenientBanner.NO_IMAGE.equals(banner.getCarousel_url()) && mActivity != null) {
//                    if (HnBannerModel.InviteFriend.equals(banner.getCarousel_target_type())) {
//                        HnInviteActivity.actionStart(mActivity);
//                    } else if (HnBannerModel.Recharge.equals(banner.getCarousel_target_type())) {
//                        mActivity.openActivity(HnRechargeCoinActivity.class);
//                    } else if (HnBannerModel.TodaySignIn.equals(banner.getCarousel_target_type())) {
//                        mActivity.openActivity(HnMineSignAndTaskActivity.class);
//                    } else if (HnBannerModel.Room.equals(banner.getCarousel_target_type())
//                            && !TextUtils.isEmpty(banner.getCarousel_href())) {
//                        HnRoomEnterActivity.actionStart(mActivity, HnTrackingConstant.Companion.getENTER_ROOM_BANNER(), banner.getCarousel_href(), false, "0", null);
//                    } else if (HnBannerModel.UserProfile.equals(banner.getCarousel_target_type())
//                            && !TextUtils.isEmpty(banner.getCarousel_href())) {
//                        HnUserHomeActivity.luncher(mActivity, banner.getCarousel_href());
//                    } else if (!TextUtils.isEmpty(banner.getCarousel_href())) {
//                        HnWebActivity.luncher(mActivity, HnUiUtils.getString(R.string.app_name), banner.getCarousel_href(),
//                                HnWebActivity.Banner, banner.getCarousel_id(), banner.getShare_flg());
//                    }
//                }
//            }
//        });
        mAdapterLive.addHeaderView(headerView);
        mRecycler.setAdapter(mAdapterLive);
    }

    private void initRvParty() {
        if (rvPartyHOme == null) return;
        mAdapterParty = new HnHomeCateRoomNewAdapter(new ArrayList<>());
        mAdapterParty.setOnItemClickListener((adapter, view, position) -> {
            if (position >= mAdapterParty.getData().size()) return;
            HnRoomEnterActivity.actionStart(mActivity, HnTrackingConstant.Companion.getENTER_ROOM_PARTY_LIST(), mAdapterParty.getData().get(position).getRoom_id(),
                    "Y".equals(mAdapterParty.getData().get(position).getRoom_auth_flg()),
                    mAdapterParty.getData().get(position).getRoom_user_id(), null);

        });
        mAdapterParty.setOnRvClickListener(new HnHomeCateRoomNewAdapter.OnRvClickListener() {
            @Override
            public void onClick(int position) {
                if (position >= mAdapterParty.getData().size() || position < 0) return;
                HnRoomEnterActivity.actionStart(mActivity, HnTrackingConstant.Companion.getENTER_ROOM_PARTY_LIST(), mAdapterParty.getData().get(position).getRoom_id(),
                        "Y".equals(mAdapterParty.getData().get(position).getRoom_auth_flg()),
                        mAdapterParty.getData().get(position).getRoom_user_id(), null);
            }

            @Override
            public void onBannerClick(HnBannerModel.DBean.CarouselBean banner) {
                if (banner != null && !ConvenientBanner.NO_IMAGE.equals(banner.getCarousel_url()) && mActivity != null) {
                    if (HnBannerModel.InviteFriend.equals(banner.getCarousel_target_type())) {
                        HnInviteActivity.actionStart(mActivity);
                    } else if (HnBannerModel.Recharge.equals(banner.getCarousel_target_type())) {
                        mActivity.openActivity(HnRechargeCoinActivity.class);
                    } else if (HnBannerModel.TodaySignIn.equals(banner.getCarousel_target_type())) {
                        mActivity.openActivity(HnMineSignAndTaskActivity.class);
                    } else if (HnBannerModel.Room.equals(banner.getCarousel_target_type())
                            && !TextUtils.isEmpty(banner.getCarousel_href())) {
                        HnRoomEnterActivity.actionStart(mActivity, HnTrackingConstant.Companion.getENTER_ROOM_BANNER(), banner.getCarousel_href(), false, "0", null);
                    } else if (HnBannerModel.UserProfile.equals(banner.getCarousel_target_type())
                            && !TextUtils.isEmpty(banner.getCarousel_href())) {
                        HnUserHomeActivity.luncher(mActivity, banner.getCarousel_href());
                    } else if (!TextUtils.isEmpty(banner.getCarousel_href())) {
                        HnWebActivity.luncher(mActivity, HnAppConfigUtil.getAppName(), banner.getCarousel_href(),
                                HnWebActivity.Banner, banner.getCarousel_id(), banner.getShare_flg());
                    }
                }
            }
        });
        rvPartyHOme.addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                outRect.bottom = HnUtils.dip2px(view.getContext(), -2);
            }
        });
        rvPartyHOme.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        rvPartyHOme.setAdapter(mAdapterParty);
    }

    @Override
    public void fetchData() {
        mHomeBiz.getHomeParty();
        mHomeBiz.getHomeLive();
    }

    @Override
    public View getScrollableView() {
        return mRecycler;
    }

    @Override
    public void requesting() {

    }

    public synchronized void showEmptyView() {
        if (mAdapterParty != null && tvPartyTitle != null) {
            if (mAdapterParty.getData().isEmpty()) {
                tvPartyTitle.setVisibility(View.GONE);
            } else {
                tvPartyTitle.setVisibility(View.VISIBLE);
            }
        }
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mHomeBiz.HomeParty.equals(type)) {
            HnHomeCateRoomModel model = (HnHomeCateRoomModel) obj;
            if (model.getD() != null && model.getD().getList() != null) {
                mAdapterParty.setList(model.getD().getList());
            }
            showEmptyView();
        } else if (mHomeBiz.HomeLive.equals(type)) {
            HnLiveRoomModel model = (HnLiveRoomModel) obj;
            if (model.getD() != null && model.getD().getList() != null) {
                mAdapterLive.setList(model.getD().getList());
            }
            if (rlHostitle != null && mAdapterLive != null) {
                if (mAdapterLive.getData().isEmpty()) {
                    rlHostitle.setVisibility(View.INVISIBLE);
                } else {
                    rlHostitle.setVisibility(View.VISIBLE);
                }
            }
            getLocation();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {

    }
}
