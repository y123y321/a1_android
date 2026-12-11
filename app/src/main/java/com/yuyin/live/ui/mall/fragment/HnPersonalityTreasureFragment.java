package com.yuyin.live.ui.mall.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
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
import com.hn.library.config.HnConstants;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.ext.ExtKt;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.livedatabus.BusConstant;
import com.hn.library.livedatabus.LiveDataBus;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.network.HnNetworkUtils;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.edit.HnSkinTextView;
import com.hn.library.view.image.HnImageView;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.event.HnGiftEvent;
import com.reslibrarytwo.model.HnGiftListModel;
import com.reslibrarytwo.model.HnMallListModel;
import com.reslibrarytwo.model.HnTreasureModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.mall.adapter.HnMallTreasureAdapter;
import com.yuyin.live.ui.gift.dialog.HnBoxRuleDialog;
import com.yuyin.live.ui.gift.HnGiftBiz;
import com.yuyin.live.ui.gift.dialog.HnGiftDialog;
import com.yuyin.live.ui.gift.dialog.HnGiftOneKeySendDialog;
import com.yuyin.live.ui.gift.dialog.HnGiftSendNumPopWindow;
import com.yuyin.live.ui.gift.dialog.HnBlindBoxV2ResultDialog;
import com.yuyin.live.ui.gift.HnBlindBoxV2Biz;
import com.yuyin.live.ui.gift.model.HnBlindBoxV2DetailModel;
import com.yuyin.live.ui.gift.model.HnBlindBoxV2Stage;
import com.yuyin.live.ui.gift.HnSendGiftModel;
import com.yuyin.live.ui.mall.dialog.HnMallTreasureRewardDialog;
import com.yuyin.live.ui.mall.dialog.HnMallTreasureRewardOneDialog;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/**
 */

public class HnPersonalityTreasureFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {

    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.mTvCoin)
    HnSkinTextView mTvCoin;
    @BindView(R.id.mTvToRecharge)
    TextView mTvToRecharge;
    @BindView(R.id.mIvSelectNum)
    HnImageView mIvSelectNum;
    @BindView(R.id.mTvSendNum)
    TextView mTvSendNum;
    @BindView(R.id.mTvSend)
    TextView mTvSend;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;
    @BindView(R.id.rlHintRoot)
    RelativeLayout rlHintRoot;
    @BindView(R.id.tvQuestion)
    TextView tvQuestion;
    @BindView(R.id.fivGiftLogo)
    FrescoImageView fivGiftLogo;
    @BindView(R.id.tvHintText)
    TextView tvHintText;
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
    @BindView(R.id.llBlindBoxV2Progress)
    LinearLayout mBlindBoxV2ProgressRoot;
    @BindView(R.id.pbBlindBoxV2Progress)
    ProgressBar mPbBlindBoxV2Progress;
    @BindView(R.id.tvBlindBoxV2ProgressValue)
    TextView mTvBlindBoxV2ProgressValue;

    private View mEmptyLayout;

    private HnMallTreasureAdapter mAdapter;
    private HnGiftBiz mGiftBiz;
    private HnBlindBoxV2Biz mBlindBoxV2Biz;
    private boolean mBlindBoxV2SilentDetailRequest;
    private List<HnGiftListModel.DBean.GiftBean.ItemsBean> mBlindBoxV2Items = new ArrayList<>();
    private HnBlindBoxV2Stage mBlindBoxV2Stage;
    private String mBlindBoxV2RuleUrl, mBlindBoxV2RuleImageUrl;
    private HnGiftSendNumPopWindow mNumPopWindow;
    private long mSendNum = 1;//送出礼物数量

    private HnGiftEvent mSelectGift;//选中的礼物

    public static HnPersonalityTreasureFragment newInstance() {
        HnPersonalityTreasureFragment fragment = new HnPersonalityTreasureFragment();
        Bundle bundle = new Bundle();
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_mall_treasure;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if(Hawk.contains(HnConstants.Setting.Gift_Num_Select_Save)){
//            mSendNum=Hawk.get(HnConstants.Setting.Gift_Num_Select_Save,1);
        }
        mGiftBiz = new HnGiftBiz(mActivity);
        mGiftBiz.setListener(this);
        mBlindBoxV2Biz = new HnBlindBoxV2Biz(this);
        mIvBlindBoxV2Detail.setOnClickListener(v -> openBlindBoxV2Detail());
        mTvSendNum.setText(String.valueOf(mSendNum));
        setUserCoin(HnUserControl.getInstance().getUserCoin());

//        mTvSendNum.addTextChangedListener(new TextWatcher() {
//            @Override
//            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
//
//            }
//
//            @Override
//            public void onTextChanged(CharSequence s, int start, int before, int count) {
//
//            }
//
//            @Override
//            public void afterTextChanged(Editable s) {
//                if (TextUtils.isEmpty(s.toString())) {
//                    mSendNum = 0;
//                } else {
//                    mSendNum = Long.parseLong(s.toString());
//                }
//            }
//        });
        initListener();
        ExtKt.onClick(mTvSend, 1000, new Function1<TextView, Unit>() {
            @Override
            public Unit invoke(TextView textView) {
                if (HnUserControl.getInstance().isTouristUser()) {
                    HnBindPhoneHintActivity.luncher(getActivity());
                    return null;
                }
                sendGift();
                return null;
            }
        });

        LiveDataBus.INSTANCE.with(BusConstant.Setting.Treasure_Switch_Mall).observeStick(this, object -> {
            mSelectGift = null;
            mBlindBoxV2Items.clear();
            mBlindBoxV2Stage = null;
            dismissWallPop();
            fetchData();
        }, false);
    }

    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.NONE);
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            fetchData();
        });
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) mRefresh.getLayoutParams();
        layoutParams.topMargin = HnUtils.dip2px(mActivity, 16);
        layoutParams.leftMargin = HnUtils.dip2px(mActivity, 12);
        layoutParams.rightMargin = HnUtils.dip2px(mActivity, 5);
        mRefresh.setLayoutParams(layoutParams);

//        mRecycler.setBackgroundColor(ContextCompat.getColor(mActivity, R.color.main_color));
        mRecycler.setPadding(6, 0, 6, 0);
        mRecycler.setHasFixedSize(true);
        mRecycler.setLayoutManager(new GridLayoutManager(mActivity, 2));

        mAdapter = new HnMallTreasureAdapter(new ArrayList<>());
        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);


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
                if (position < 0 || position >= mAdapter.getData().size()) return;
                String oldGiftId = mSelectGift == null ? null : mSelectGift.getGiftId();
                String newGiftId = mAdapter.getItem(position).getGift_id();
                if (mSelectGift != null) mAdapter.clearSelected(mSelectGift.getGiftId());

                HnGiftListModel.DBean.GiftBean.ItemsBean item = mAdapter.getItem(position);
                mSelectGift = new HnGiftEvent(
                        newGiftId,
                        item.getGift_name(),
                        item.getGift_coin(),
                        item.getGift_logo(),
                        item.getGift_source(),
                        item.getGift_score(),
                        !HnMallListModel.BuyTypeCoin.equals(item.getGift_buy_category()),
                        "Y".equals(item.getGift_draw_flg()),
                        "Y".equals(item.getGift_love_wall_flg()),
                        item.getLove_wall_show_time(),
                        item.getGoods_category(),
                        "Y".equals(item.getGift_continuous_flg()),
                        item.getGift_fans_group_level()
                );
                if (isBlindBoxV2(item)) {
                    mSelectGift.setGiftType(HnGiftDialog.GIFT_BlindBoxV2);
                    mSelectGift.setCanDouble(false);
                    mSelectGift.setBlindBoxV2ConfigId(item.getBlind_box_v2_config_id());
                    mSelectGift.setBlindBoxV2Name(item.getBlind_box_v2_name());
                    mSelectGift.setBlindBoxV2Logo(item.getBlind_box_v2_logo());
                    mSelectGift.setBlindBoxV2OpenUrl(item.getBlind_box_v2_open_url());
                    mSelectGift.setBlindBoxV2RuleUrl(item.getBlind_box_v2_rule_url());
                    mSelectGift.setBlindBoxV2RuleImageUrl(item.getBlind_box_v2_rule_image_url());
                    mSelectGift.setBlindBoxV2DrawCost(item.getBlind_box_v2_draw_cost());
                }
                if (TextUtils.isEmpty(oldGiftId) || !oldGiftId.equals(newGiftId)) {
                    resetSendNum();
                }
                mAdapter.getItem(position).setCheck(true);
                mAdapter.notifyItemChanged(position);

                if (isBlindBoxV2(item)) {
                    showBlindBoxV2Hint();
                } else {
                    showWallPopWindow(item.getTitle_show(), item.getTitle_rule_url(), item.getTitle_gift_logo());
                }
                setSendButtonState(true);
                return;

            }
        });
    }


    @Override
    public void fetchData() {
        if (mGiftBiz != null) {
            mGiftBiz.getGiftTreasure();
            mGiftBiz.getGiftIndexBlindBoxV2ForMall();
        }
    }

    @Override
    public void requesting() {
        if (mBlindBoxV2SilentDetailRequest) return;
        mActivity.showDoing("", null);
        setSendButtonState(false);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mGiftBiz == null) return;
        boolean silentDetail = HnBlindBoxV2Biz.Detail.equals(type)
                && mBlindBoxV2SilentDetailRequest;
        if (!silentDetail) mActivity.done();
        if (mGiftBiz.GiftData.equals(type)) {
            refreshFinish();
            HnTreasureModel model = (HnTreasureModel) obj;
            if (model != null && model.getD() != null && model.getD().getGift() != null) {
                mAdapter.setList(mergeBlindBoxV2Items(model.getD().getGift()));
            }
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter);

            if (model != null && model.getD() != null && !TextUtils.isEmpty(model.getD().getUser_coin())) {
                HnUserControl.getInstance().setUserCoin(model.getD().getUser_coin());
            }
            setUserCoin(HnUserControl.getInstance().getUserCoin());

        } else if (HnGiftBiz.GiftIndexBlindBoxV2.equals(type)) {
            appendBlindBoxV2FromGiftIndex((HnGiftListModel) obj);
        } else if (HnBlindBoxV2Biz.Detail.equals(type)) {
            mBlindBoxV2SilentDetailRequest = false;
            HnBlindBoxV2DetailModel model = (HnBlindBoxV2DetailModel) obj;
            if (model != null && model.getD() != null && isBlindBoxV2(mSelectGift)) {
                mBlindBoxV2Stage = model.getD().getGuarantee();
                updateBlindBoxV2Rules(model.getD().getRule_url(), model.getD().getRule_image_url());
                showBlindBoxV2HintContent();
            }
            setSendButtonState(true);
        } else if (HnGiftBiz.GiftSend.equals(type)) {

            setSendButtonState(true);
            HnSendGiftModel model = (HnSendGiftModel) obj;
            if(model!=null&&model.getD()!=null) {
                if (!TextUtils.isEmpty(model.getD().getUser_coin())) {
                    HnUserControl.getInstance().setUserCoin(model.getD().getUser_coin());
                }
                if (!TextUtils.isEmpty(model.getD().getUser_score())) {
                    HnUserControl.getInstance().setUserScore(model.getD().getUser_score());
                }
                setUserCoin(HnUserControl.getInstance().getUserCoin());
                if (model.getD().getGift_list() != null && !model.getD().getGift_list().isEmpty()) {
                    if (model.getD().getGift_list().size() == 1) {
                        HnMallTreasureRewardOneDialog.Companion.getInstance(model.getD().getGift_list().get(0)).show(getChildFragmentManager());
                    } else {
                        HnMallTreasureRewardDialog.Companion.getInstance(model.getD().getGift_list()).show(getChildFragmentManager());
                    }
                }
            }

        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mGiftBiz == null) return;
        boolean silentDetail = HnBlindBoxV2Biz.Detail.equals(type)
                && mBlindBoxV2SilentDetailRequest;
        if (!silentDetail) mActivity.done();
        if (HnGiftBiz.GiftData.equals(type)) {
            refreshFinish();
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter);
        } else if (HnGiftBiz.GiftIndexBlindBoxV2.equals(type)) {
            // 盲盒临时接口失败不影响商城原有宝箱列表。
            setSendButtonState(true);
        } else if (HnBlindBoxV2Biz.Detail.equals(type)) {
            mBlindBoxV2SilentDetailRequest = false;
            setSendButtonState(true);
        } else if (HnGiftBiz.GiftSend.equals(type)) {
            setSendButtonState(true);
            if (HnServiceErrorUtil.USER_COIN_NOT_ENOUGH == code) {
                toRecharge(msg);
            } else {
                HnToastUtils.showCenterToast(msg);
            }
            setUserCoin(HnUserControl.getInstance().getUserCoin());
        }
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

    @Override
    public void onResume() {
        super.onResume();
        setUserCoin(HnUserControl.getInstance().getUserCoin());

    }

    @OnClick({R.id.mTvCoin, R.id.mTvToRecharge, R.id.mIvSelectNum, R.id.mIvBackpack})

    public void onBindClick(View view) {
        switch (view.getId()) {
            case R.id.mTvCoin:
            case R.id.mTvToRecharge:
                startActivity(new Intent(mActivity, HnRechargeCoinActivity.class));
                break;
            case R.id.mIvSelectNum:
                rotateIcon(true);
                showPopWindow(view);
                break;
            case R.id.mIvBackpack:
                HnGiftOneKeySendDialog.newInstance(HnUserControl.getInstance().getUserName(),
                        HnUserControl.getInstance().getUserId(), HnUserControl.getInstance().getUserAvatar(),
                        "", HnGiftDialog.SendUser, false, false, false).show(getChildFragmentManager());
                break;

        }
    }

    private void toRecharge(String msg) {
        CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
            @Override
            public void leftClick() {

            }

            @Override
            public void rightClick() {
                startActivity(new Intent(mActivity, HnRechargeCoinActivity.class));
            }
        }).setCanceledOnOutside(false)
                .setContent(HnServiceErrorUtil.getUserCoinNotEnoughDialogContent(
                        HnServiceErrorUtil.USER_COIN_NOT_ENOUGH,
                        msg,
                        String.format(HnUiUtils.getString(R.string.user_coin_not_send_gift_to_recharge), HnAppConfigUtil.getmConfihBean().getCoin_name())))
                .setRightText(HnUiUtils.getString(R.string.go_to_recharge)).showDialog();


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
        if (mNumPopWindow == null) {
            mNumPopWindow = new HnGiftSendNumPopWindow(getActivity(), mSendNum, true);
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
        mNumPopWindow.resetType(mSendNum, true);
        mNumPopWindow.showUp2(view);
    }

    private void resetSendNum() {
        mSendNum = 1;
        if (mTvSendNum != null) {
            mTvSendNum.setText(String.valueOf(mSendNum));
        }
    }

    private void setUserCoin(String coin) {
        if (getActivity() == null) return;
        if (mTvCoin == null) return;
//        mTvCoin.setText(HnUtils.setTwoPoint(coin));
        mTvCoin.setText(HnUtils.setNoPointAndUnit(coin));
        mTvCoin.setLeftDrawable(R.drawable.icon_coin_48);
        mTvToRecharge.setText(R.string.gift_to_recharge);
    }

    private void setSendButtonState(boolean enabled) {
        if (getActivity() == null) return;
        if (mTvSend != null) {
            mTvSend.setEnabled(enabled);
            mTvSend.setSelected(enabled);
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
            if (mSelectGift == null) return;
            if (isBlindBoxV2(mSelectGift)) {
                showBlindBoxV2Result();
                return;
            }
            setSendButtonState(false);
            mGiftBiz.sendGift(null, mSelectGift.getGiftId(),
                    HnUserControl.getInstance().getUserId(),
                    mSendNum, HnGiftDialog.SendUser, false, mSelectGift.getGiftType(), false);
        } catch (
                Exception e) {
        }


    }

    private boolean isBlindBoxV2(HnGiftEvent event) {
        return event != null && HnGiftDialog.GIFT_BlindBoxV2.equals(event.getGiftType());
    }

    private void appendBlindBoxV2FromGiftIndex(HnGiftListModel model) {
        if (model == null || model.getD() == null || model.getD().getGift() == null) return;
        mBlindBoxV2Items.clear();
        for (HnGiftListModel.DBean.GiftBean category : model.getD().getGift()) {
            if (category == null || category.getItems() == null) continue;
            for (HnGiftListModel.DBean.GiftBean.ItemsBean item : category.getItems()) {
                if (isBlindBoxV2(item)) {
                    mBlindBoxV2Items.add(item);
                }
            }
        }
        mAdapter.setList(mergeBlindBoxV2Items(mAdapter.getData()));
        showEmptyView();
        HnUiUtils.setRefreshMode(mAdapter);
    }

    private List<HnGiftListModel.DBean.GiftBean.ItemsBean> mergeBlindBoxV2Items(
            List<HnGiftListModel.DBean.GiftBean.ItemsBean> items) {
        List<HnGiftListModel.DBean.GiftBean.ItemsBean> data = new ArrayList<>();
        for (HnGiftListModel.DBean.GiftBean.ItemsBean blindBox : mBlindBoxV2Items) {
            if (blindBox == null) continue;
            boolean exists = false;
            for (HnGiftListModel.DBean.GiftBean.ItemsBean item : data) {
                if (item != null && TextUtils.equals(item.getGift_id(), blindBox.getGift_id())) {
                    exists = true;
                    break;
                }
            }
            if (!exists) data.add(blindBox);
        }
        if (items != null) {
            for (HnGiftListModel.DBean.GiftBean.ItemsBean item : items) {
                if (!isBlindBoxV2(item)) data.add(item);
            }
        }
        return data;
    }

    private boolean isBlindBoxV2(HnGiftListModel.DBean.GiftBean.ItemsBean item) {
        return item != null && (HnGiftDialog.GIFT_BlindBoxV2.equals(item.getGoods_category())
                || "Y".equals(item.getBlind_box_v2_flg()));
    }

    private void showBlindBoxV2Hint() {
        if (!isBlindBoxV2(mSelectGift)) return;
        dismissWallPop();
        mBlindBoxV2RuleUrl = mSelectGift.getBlindBoxV2RuleUrl();
        mBlindBoxV2RuleImageUrl = mSelectGift.getBlindBoxV2RuleImageUrl();
        mBlindBoxV2Stage = null;
        showBlindBoxV2HintContent();
        mBlindBoxV2HintRoot.setVisibility(View.VISIBLE);
        requestBlindBoxV2Detail();
    }

    private void showBlindBoxV2HintContent() {
        String name = TextUtils.isEmpty(mSelectGift.getBlindBoxV2Name())
                ? mSelectGift.getGiftName() : mSelectGift.getBlindBoxV2Name();
        HnBlindBoxV2Stage.TopReward reward = mBlindBoxV2Stage == null
                ? null : mBlindBoxV2Stage.getTop_reward();
        String rewardName = reward == null ? null : reward.getReward_name();
        mTvBlindBoxV2HintTitle.setText("有机会开出【"
                + (TextUtils.isEmpty(rewardName) ? name : rewardName) + "】");
        String logo = reward == null ? null : reward.getReward_logo();
        mFivBlindBoxV2HintRewardLogo.setVisibility(TextUtils.isEmpty(logo) ? View.GONE : View.VISIBLE);
        if (!TextUtils.isEmpty(logo)) FrescoExtKt.setControllerOriginal(mFivBlindBoxV2HintRewardLogo, logo);
        String value = reward == null ? null : reward.getTotal_value();
        if (TextUtils.isEmpty(value) && reward != null) value = reward.getReward_value();
        boolean hasValue = !TextUtils.isEmpty(value);
        mTvBlindBoxV2HintRewardValue.setVisibility(hasValue ? View.VISIBLE : View.GONE);
        mIvBlindBoxV2HintDiamond.setVisibility(hasValue ? View.VISIBLE : View.GONE);
        if (hasValue) mTvBlindBoxV2HintRewardValue.setText(value);

        String trigger = mBlindBoxV2Stage == null ? null : mBlindBoxV2Stage.getTrigger_count();
        String minValue = mBlindBoxV2Stage == null ? null : mBlindBoxV2Stage.getMin_reward_value();
        mTvBlindBoxV2HintSubtitle.setText(TextUtils.isEmpty(trigger) || TextUtils.isEmpty(minValue)
                ? "" : "每赠送" + trigger + "次必出" + minValue + "钻石及以上礼物");
        int total = parseBlindBoxV2Count(trigger);
        mBlindBoxV2ProgressRoot.setVisibility(total > 0 ? View.VISIBLE : View.GONE);
        if (total > 0) {
            int current = Math.max(0, Math.min(total,
                    parseBlindBoxV2Count(mBlindBoxV2Stage.getCurrent_count())));
            mPbBlindBoxV2Progress.setMax(total);
            mPbBlindBoxV2Progress.setProgress(current);
            mTvBlindBoxV2ProgressValue.setText(current + "/" + total);
        }
        mIvBlindBoxV2Detail.setVisibility(TextUtils.isEmpty(mBlindBoxV2RuleUrl)
                && TextUtils.isEmpty(mBlindBoxV2RuleImageUrl) ? View.GONE : View.VISIBLE);
    }

    private int parseBlindBoxV2Count(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException ignored) {
            return 0;
        }
    }

    private void updateBlindBoxV2Rules(String ruleUrl, String ruleImageUrl) {
        if (!TextUtils.isEmpty(ruleUrl)) mBlindBoxV2RuleUrl = ruleUrl;
        if (!TextUtils.isEmpty(ruleImageUrl)) mBlindBoxV2RuleImageUrl = ruleImageUrl;
    }

    private void showBlindBoxV2Result() {
        if (!isAdded() || mActivity == null || !isBlindBoxV2(mSelectGift)) return;
        if (getChildFragmentManager().findFragmentByTag("blindBoxV2Result") != null) return;
        String name = TextUtils.isEmpty(mSelectGift.getBlindBoxV2Name())
                ? mSelectGift.getGiftName() : mSelectGift.getBlindBoxV2Name();
        int drawCount = (int) Math.max(1L, Math.min(Integer.MAX_VALUE, mSendNum));
        HnBlindBoxV2ResultDialog.newInstance(null, mSelectGift.getBlindBoxV2ConfigId(), name, drawCount)
                .setOnDrawSuccessListener(userCoin -> {
                    if (!TextUtils.isEmpty(userCoin)) {
                        HnUserControl.getInstance().setUserCoin(userCoin);
                        setUserCoin(userCoin);
                    }
                    refreshBlindBoxV2HintAfterDraw();
                    setSendButtonState(true);
                })
                .show(getChildFragmentManager(), "blindBoxV2Result");
    }

    private void refreshBlindBoxV2HintAfterDraw() {
        if (!isAdded() || mBlindBoxV2Biz == null || !isBlindBoxV2(mSelectGift)) return;
        requestBlindBoxV2Detail();
    }

    private void requestBlindBoxV2Detail() {
        if (mBlindBoxV2Biz == null || !isBlindBoxV2(mSelectGift)) return;
        mBlindBoxV2SilentDetailRequest = true;
        mBlindBoxV2Biz.getDetail(mSelectGift.getBlindBoxV2ConfigId());
    }

    private void openBlindBoxV2Detail() {
        if (!isBlindBoxV2(mSelectGift)) return;
        String rule = !TextUtils.isEmpty(mBlindBoxV2RuleUrl)
                ? mBlindBoxV2RuleUrl : mBlindBoxV2RuleImageUrl;
        if (TextUtils.isEmpty(rule)) rule = mSelectGift.getBlindBoxV2OpenUrl();
        if (TextUtils.isEmpty(rule)) return;
        rule = rule.trim();
        if (!rule.startsWith("http://") && !rule.startsWith("https://")) {
            rule = NetConstant.getBaseHttpUrl() + (rule.startsWith("/") ? "" : "/") + rule;
        }
        HnBoxRuleDialog.newInstance(rule).show(getChildFragmentManager(), "howPlay");
    }

    public void dismissWallPop() {
        try {
            tvHintText.setText("");
            rlHintRoot.setVisibility(View.GONE);
            mBlindBoxV2HintRoot.setVisibility(View.GONE);
        } catch (Exception e) {
        }
    }

    private void showWallPopWindow(String day, String url, String title_gift_logo) {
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
                String ruleUrl;
                if (url.startsWith("http://") || url.startsWith("https://")) {
                    ruleUrl = url;
                } else if (isBlindBoxV2(mSelectGift)) {
                    ruleUrl = NetConstant.getBaseHttpUrl() + (url.startsWith("/") ? "" : "/") + url;
                } else {
                    ruleUrl = NetConstant.getWebHttpUrl() + url;
                }
                HnBoxRuleDialog.newInstance(ruleUrl).show(getChildFragmentManager(), "howPlay");
            }
            return null;
        });
        rlHintRoot.setBackgroundResource(R.drawable.icon_gift_hint_bg_with_question);
        tvHintText.setText(day);

    }

}
