package com.yuyin.live.ui.mall.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.reslibrarytwo.model.HnMallPartyLicenseBuyModel;
import com.reslibrarytwo.model.HnMallPartyRoomLicenseModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.user.activity.HnMineSignAndTaskActivity;
import com.yuyin.live.ui.mall.adapter.HnMallPartyLicenseAdapter;
import com.yuyin.live.biz.HnMallBiz;
import com.hn.library.ext.ExtKt;

import butterknife.BindView;

/**
 */

public class HnMallPartyRoomFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {
    //允许值: 'avatar_frame(头饰)', 'mount(座驾)', 'bubble(气泡)', 'sound_wave(说话光波)', 'entrance_effects(入场特效)'
    public static final String PersonalityFrame = "avatar_frame";
    public static final String PersonalityMount = "mount";
    public static final String PersonalityBubble = "bubble";
    public static final String PersonalityEntranceEffects = "entrance_effects";
    public static final String PersonalitySoundWave = "sound_wave";
    public static final String PersonalityHeadTitle = "title";//头衔
    public static final String PersonalityHome = "profile_effects";//主页特效
    public static final String HostSeat = "host_seat";//主持位特效框
    public static final String Score = "score";//积分兑换

    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    @BindView(R.id.rlCoinPrice)
    RelativeLayout rlCoinPrice;
    @BindView(R.id.tvCoinNum)
    TextView tvCoinNum;
    @BindView(R.id.tvDay)
    TextView tvDay;
    @BindView(R.id.tvBuy)
    TextView tvBuy;
    @BindView(R.id.tvHint)
    TextView tvHint;
    @BindView(R.id.rlBottom)
    RelativeLayout rlBottom;


    private View mEmptyLayout;
    private int mPage = 1;

    private HnMallPartyLicenseAdapter mAdapter;

    private HnMallBiz mMallBiz;
    private String mType;

    public static HnMallPartyRoomFragment newInstance(String type) {
        HnMallPartyRoomFragment fragment = new HnMallPartyRoomFragment();
        Bundle bundle = new Bundle();
        bundle.putString("type", type);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_mall_personality;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mType = getArguments().getString("type");

        mMallBiz = new HnMallBiz(mActivity);
        mMallBiz.setListener(this);

        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) mRefresh.getLayoutParams();
        layoutParams.topMargin = HnUtils.dip2px(mActivity, 16);
        layoutParams.leftMargin = HnUtils.dip2px(mActivity, 12);
        layoutParams.rightMargin = HnUtils.dip2px(mActivity, 5);
        mRefresh.setLayoutParams(layoutParams);

        initListener();
        if (tvBuy != null) {
            ExtKt.onClick(tvBuy, 1000, textView -> {
                if (mActivity == null || mAdapter == null
                        || mAdapter.getData().isEmpty()
                        || mAdapter.getPressPosition() < 0
                        || mAdapter.getPressPosition() >= mAdapter.getData().size()) {
                    return null;
                }
                if (HnUserControl.getInstance().isTouristUser()) {
                    HnBindPhoneHintActivity.luncher(getActivity());
                    return null;
                }
                HnMallPartyRoomLicenseModel.DBean.ListBean mBean = mAdapter.getData().get(mAdapter.getPressPosition());
                if (mBean != null && mMallBiz != null) {
                    float userCoin = Float.parseFloat(HnUserControl.getInstance().getUserCoin());
                    float needCoin = Float.parseFloat(mBean.getParty_license_coin());
                    if (userCoin < needCoin) {
                        showCoinNotEnoughDialog();
                    } else {
                        mActivity.showDoing("", null);
                        mMallBiz.buyPartyLicense(mBean.getParty_license_id());
                    }
                }

                return null;
            });
        }
    }

    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.NONE);
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            mPage = 1;
            fetchData();
        });
//        mRecycler.setBackgroundColor(ContextCompat.getColor(mActivity, R.color.main_color));
        mRecycler.setPadding(10, 0, 10, 0);
        mRecycler.setHasFixedSize(true);
//        if (PersonalityEntranceEffects.equals(mType)){
//            mRecycler.setLayoutManager(new WrapContentLinearLayoutManager(mActivity));
//        }else {
        mRecycler.setLayoutManager(new GridLayoutManager(mActivity, 2));
//        }

        mAdapter = new HnMallPartyLicenseAdapter();
        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        View footerView = LayoutInflater.from(mActivity).inflate(R.layout.footer_mall_party_room, null);
        ((TextView) footerView).setText(getString(R.string.party_room_license_notice, HnAppConfigUtil.getAppName()));
        mAdapter.addFooterView(footerView);

        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            mPage += 1;
            fetchData();
        });

        if (mRecycler.getItemAnimator() != null) {
            mRecycler.getItemAnimator().setChangeDuration(0);
            if (mRecycler.getItemAnimator() instanceof SimpleItemAnimator) {
                ((SimpleItemAnimator) mRecycler.getItemAnimator()).setSupportsChangeAnimations(false);
            }
        }

        mRecycler.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (mAdapter == null || position < 0 || position >= mAdapter.getData().size()) {
                    return;
                }
                mAdapter.setPressPosition(position);
                if (mAdapter.getLastPressPosition() >= 0 && mAdapter.getLastPressPosition() < mAdapter.getData().size()) {
                    mAdapter.notifyItemChanged(mAdapter.getLastPressPosition());
                }
                mAdapter.notifyItemChanged(position);
                mAdapter.setLastPressPosition(position);

                //更新底部
                updateBottomBar(mAdapter.getData().get(position));
            }
        });
    }

    private void updateBottomBar(HnMallPartyRoomLicenseModel.DBean.ListBean listBean) {
        if (rlBottom == null || rlCoinPrice == null || tvHint == null) return;
        if (listBean == null) {
            ExtKt.visible(rlBottom, false);
            return;
        }
        if (rlBottom.getVisibility() != View.VISIBLE) {
            ExtKt.visible(rlBottom, true);
        }
        ExtKt.visible(rlCoinPrice, true);
        ExtKt.visible(tvHint, false);
        tvCoinNum.setText(listBean.getParty_license_coin() + "" + HnAppConfigUtil.getCoinName());
        tvCoinNum.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_coin_48, 0, 0, 0);
        tvDay.setText("");
    }

    private void buySuccess(String text) {
        if (mActivity != null && !mActivity.isFinishing()) {
            mActivity.done();
            CommDialog
                    .newInstance(mActivity)
                    .setTitleHint("购买成功")
                    .setClickListen(new CommDialog.OneSelDialog() {
                        @Override
                        public void sureClick() {
                        }
                    })
                    .setRightText("知道了")
                    .setContent("" + text)
                    .showDialog();
        }
    }

    @Override
    public void fetchData() {
        if (mMallBiz != null) {
            mMallBiz.getPartyLicense();
        }
    }

    @Override
    public void requesting() {
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mMallBiz == null) return;
        if (mMallBiz.MallPartyLicense.equals(type)) {
            refreshFinish();
            HnMallPartyRoomLicenseModel model = (HnMallPartyRoomLicenseModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
                showEmptyView();
            } else {
                if (mPage == 1) {
                    mAdapter.setList(model.getD().getList());
                    if (!mAdapter.getData().isEmpty()) {
                        updateBottomBar(mAdapter.getData().get(0));
                    }
                } else {
                    mAdapter.addData(model.getD().getList());
                }

                showEmptyView();
                HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.getData().size());
            }
        } else if (mMallBiz.MallPartyLicenseBuy.equals(type)) {
            mActivity.done();
            HnMallPartyLicenseBuyModel model = (HnMallPartyLicenseBuyModel) obj;
            if (model == null || model.getD() == null) {
                return;
            }
            if ("Y".equals(model.getD().getUser_coin())) {
                HnUserControl.getInstance().setUserCoin(model.getD().getUser_coin());
            }
            buySuccess(model.getD().getText());
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mMallBiz == null) return;
        if (mMallBiz.MallPartyLicense.equals(type)) {
            refreshFinish();
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.getData().size());
            if (mPage == 1 && mAdapter.getData().isEmpty()) {
                updateBottomBar(null);
            }
        } else if (mMallBiz.MallPartyLicenseBuy.equals(type)) {
            mActivity.done();
            if (getActivity() == null) return;

            if (HnServiceErrorUtil.USER_COIN_NOT_ENOUGH == code) {
                showCoinNotEnoughDialog(msg);
            } else if (HnServiceErrorUtil.USER_SCORE_NOT_ENOUGH == code) {
                CommDialog.newInstance(mActivity)
                        .setClickListen(new CommDialog.TwoSelDialog() {
                            @Override
                            public void leftClick() {
                            }

                            @Override
                            public void rightClick() {
                                if (mActivity != null && !mActivity.isFinishing()) {
                                    HnMineSignAndTaskActivity.luncher(mActivity);
                                }
                            }
                        })
                        .setTitleHint("积分不足")
                        .setContent("当前积分不足，是否前往获取？")
                        .setRightText("前往")
                        .show();
            } else {
                if (!TextUtils.isEmpty(msg)) {
                    HnToastUtils.showBottomToast(msg);
                }
            }
        }
    }

    private void showCoinNotEnoughDialog() {
        showCoinNotEnoughDialog(null);
    }

    private void showCoinNotEnoughDialog(String msg) {
        if (mActivity == null) {
            return;
        }
        CommDialog.newInstance(mActivity)
                .setClickTwoListener(new CommDialog.TwoSelDialog() {
                    @Override
                    public void leftClick() {
                    }

                    @Override
                    public void rightClick() {
                        if (mActivity != null && !mActivity.isFinishing()) {
                            HnRechargeCoinActivity.luncher(mActivity);
                        }
                    }
                })
                .setTitleHint("余额不足")
                .setContent(HnServiceErrorUtil.getUserCoinNotEnoughDialogContent(
                        HnServiceErrorUtil.USER_COIN_NOT_ENOUGH,
                        msg,
                        "当前钻石不足，是否充值？"))
                .setRightText("充值")
                .show();
    }

    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        if (mAdapter.getData().size() < 1) {
            if (mAdapter != null && mEmptyLayout != null) {
                if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                mAdapter.setEmptyView(mEmptyLayout);
            }
        }
        setNetwork(mLoadLayout);

    }

    protected void refreshFinish() {
        if (mRefresh != null) mRefresh.refreshComplete();
    }

}
