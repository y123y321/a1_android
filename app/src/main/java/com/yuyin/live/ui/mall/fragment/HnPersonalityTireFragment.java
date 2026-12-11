package com.yuyin.live.ui.mall.fragment;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.reslibrarytwo.model.HnMallListModel;
import com.reslibrarytwo.model.HnStringModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.user.activity.HnMineSignAndTaskActivity;
import com.yuyin.live.ui.mall.adapter.HnMallPersonalityTireNewAdapter;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.ui.mall.activity.HnPersonalityMallActivity;
import com.yuyin.live.biz.HnMallBiz;
import com.yuyin.live.ui.mall.dialog.HnMallPreviewDialog;
import com.yuyin.live.ui.mall.dialog.HnMallPreviewEnterDialog;
import com.yuyin.live.ui.mall.dialog.HnMallPreviewHostDialog;
import com.yuyin.live.ui.mall.dialog.HnColorfulNamePreviewDialog;

import butterknife.BindView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/**
 */

public class HnPersonalityTireFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {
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

    public static final String PersonalityName_Color = "user_colorful";//彩色昵称
    public static final String PersonalityUserIntimacy = "user_intimacy";//关系加速卡
    public static final String PersonalityRoomHot = "room_hot";//房间热度值卡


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

//    private HnMallPersonalityTireAdapter mAdapter;
    private HnMallPersonalityTireNewAdapter mAdapter;

    private HnMallBiz mMallBiz;
    private String mType;

    public static HnPersonalityTireFragment newInstance(String type) {
        HnPersonalityTireFragment fragment = new HnPersonalityTireFragment();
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
        layoutParams.topMargin = HnUtils.dip2px(mActivity,16);
        layoutParams.leftMargin = HnUtils.dip2px(mActivity,12);
        layoutParams.rightMargin = HnUtils.dip2px(mActivity,5);
        mRefresh.setLayoutParams(layoutParams);

        initListener();
        if (tvBuy != null){
            ExtKt.onClick(tvBuy,1000,textView -> {
                if (mActivity == null || mAdapter == null
                        || mAdapter.getData().isEmpty()
                        || mAdapter.getPressPosition() < 0
                        || mAdapter.getPressPosition() >= mAdapter.getData().size()){
                    return null;
                }
                if(HnUserControl.getInstance().isTouristUser()){
                    HnBindPhoneHintActivity.luncher(getActivity());
                    return null;
                }
                HnMallListModel.DBean.ListBean mBean = mAdapter.getItem(mAdapter.getPressPosition());

                if (HnMallListModel.BuyTypeScore.equals(mBean.getOrnament_buy_category())) {
                    if (!HnUserControl.getInstance().userScoreEnough(mBean.getOrnament_sale_score())) {
                        HnToastUtils.showToastShort(HnUiUtils.getString(R.string.user_score_not_enough));
                        HnMineSignAndTaskActivity.luncher(mActivity);
                        return null;
                    }
                    mActivity.showDoing("",null);
                    mMallBiz.buyMall(mBean.getOrnament_id(),mBean.getOrnament_source());
                } else if (HnMallListModel.BuyTypeCoin.equals(mBean.getOrnament_buy_category())) {
                    if (!HnUserControl.getInstance().userCoinEnough(mBean.getOrnament_sale_coin())) {
                        HnToastUtils.showToastShort(HnUiUtils.getString(R.string.user_coin_not_enough));
                        HnRechargeCoinActivity.luncher(mActivity);
                        return null;
                    }
                    mActivity.showDoing("",null);
                    mMallBiz.buyMall(mBean.getOrnament_id(),mBean.getOrnament_source());
                }else if(HnMallListModel.BuyTypeActivity.equals(mBean.getOrnament_buy_category())){
                    if(!TextUtils.isEmpty(mBean.getActivity_target_info())){
                        HnWebActivity.luncher(mActivity,mBean.getOrnament_subtitle(),mBean.getActivity_target_info(),HnWebActivity.Activity);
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

        mAdapter = new HnMallPersonalityTireNewAdapter(
                PersonalityMount.equals(mType) || PersonalityHome.equals(mType)
                        || PersonalityEntranceEffects.equals(mType) || PersonalityHeadTitle.equals(mType)
                        || HostSeat.equals(mType) || PersonalityName_Color.equals(mType),
                PersonalityEntranceEffects.equals(mType) || HostSeat.equals(mType),
                Score.equals(mType),mType
        );
        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            mPage += 1;
            fetchData();
        });

        if (mRecycler.getItemAnimator() != null){
            mRecycler.getItemAnimator().setChangeDuration(0);
            if (mRecycler.getItemAnimator() instanceof SimpleItemAnimator){
                ((SimpleItemAnimator)mRecycler.getItemAnimator()).setSupportsChangeAnimations(false);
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
                if (mAdapter.getLastPressPosition() >= 0 && mAdapter.getLastPressPosition() < mAdapter.getData().size()){
                    mAdapter.notifyItemChanged(mAdapter.getLastPressPosition());
                }
                mAdapter.notifyItemChanged(position);
                mAdapter.setLastPressPosition(position);

                //更新底部
                updateBottomBar(mAdapter.getItem(position));
               /* if (PersonalityMount.equals(mType) || PersonalityHome.equals(mType)
                        || PersonalityEntranceEffects.equals(mType) || PersonalityHeadTitle.equals(mType) || HostSeat.equals(mType)){
                    if (HostSeat.equals(mType)){
                        HnMallPreviewHostDialog.Companion.getInstance(mAdapter.getItem(position).getOrnament_id(),mAdapter.getItem(position).getOrnament_source()).show(getChildFragmentManager());
                    }else if(PersonalityEntranceEffects.equals(mType)){
                        HnMallPreviewEnterDialog.Companion.getInstance(
                                mAdapter.getItem(position).getOrnament_source(),
                                mAdapter.getItem(position).getOrnament_source(),
                                PersonalityMount.equals(mType)
                                        || PersonalityEntranceEffects.equals(mType)
                                        || PersonalityHome.equals(mType)
                        ).show(getChildFragmentManager());
                    }else {
                        HnMallPreviewDialog.Companion.getInstance(
                                mAdapter.getItem(position).getOrnament_source(),
                                mAdapter.getItem(position).getOrnament_source(),
                                PersonalityMount.equals(mType)
                                        || PersonalityEntranceEffects.equals(mType)
                                        || PersonalityHome.equals(mType)
                        ).show(getChildFragmentManager());
                    }
                }else {
                    //更新顶部 还要戴上
                    updateTopView(mAdapter.getItem(position));
                }*/
                String ornamentCategory=mAdapter.getItem(position).getOrnament_category();
                if (PersonalityName_Color.equals(ornamentCategory) || PersonalityName_Color.equals(mType)) {
                    HnColorfulNamePreviewDialog.Companion
                            .getInstance(mAdapter.getItem(position).getOrnament_attributes())
                            .show(getChildFragmentManager());
                } else if (PersonalityMount.equals(ornamentCategory) || PersonalityHome.equals(ornamentCategory)
                        || PersonalityEntranceEffects.equals(ornamentCategory) || PersonalityHeadTitle.equals(ornamentCategory) || HostSeat.equals(ornamentCategory)){
                    if (HostSeat.equals(ornamentCategory)){
                        HnMallPreviewHostDialog.Companion.getInstance(mAdapter.getItem(position).getOrnament_id(),mAdapter.getItem(position).getOrnament_source()).show(getChildFragmentManager());
                    }else {
                        boolean isNeedCache = PersonalityMount.equals(ornamentCategory)
                                || PersonalityEntranceEffects.equals(ornamentCategory)
                                || PersonalityHome.equals(ornamentCategory);
                        if(PersonalityEntranceEffects.equals(ornamentCategory)){
                            HnMallPreviewEnterDialog.Companion.getInstance(
                                    mAdapter.getItem(position).getOrnament_source(),
                                    mAdapter.getItem(position).getOrnament_source(),
                                    isNeedCache
                            ).show(getChildFragmentManager());
                        }else {
                            HnMallPreviewDialog.Companion.getInstance(
                                    mAdapter.getItem(position).getOrnament_source(),
                                    mAdapter.getItem(position).getOrnament_source(),
                                    isNeedCache
                            ).show(getChildFragmentManager());
                        }
                    }
                }else {
                    //更新顶部 还要戴上
                    updateTopView(mAdapter.getItem(position));
                }
            }
        });
        mAdapter.setPreviewListener(new Function2<Integer, HnMallListModel.DBean.ListBean, Unit>() {
            @Override
            public Unit invoke(Integer position, HnMallListModel.DBean.ListBean listBean) {
                if (mActivity == null || mActivity.isFinishing() || listBean == null){
                    return null;
                }
                if (mAdapter == null || position < 0 || position >= mAdapter.getData().size()) {
                    return null;
                }
                mAdapter.setPressPosition(position);
                if (mAdapter.getLastPressPosition() >= 0 && mAdapter.getLastPressPosition() < mAdapter.getData().size()){
                    mAdapter.notifyItemChanged(mAdapter.getLastPressPosition());
                }
                mAdapter.notifyItemChanged(position);
                mAdapter.setLastPressPosition(position);

                //更新底部
                updateBottomBar(listBean);
                if (HostSeat.equals(mType)){
                    HnMallPreviewHostDialog.Companion.getInstance(listBean.getOrnament_id(),listBean.getOrnament_source()).show(getChildFragmentManager());
                }else {
                    HnMallPreviewDialog.Companion.getInstance(
                            listBean.getOrnament_source(),
                            listBean.getOrnament_source(),
                            PersonalityMount.equals(mType)
                                    || PersonalityEntranceEffects.equals(mType)
                                    || PersonalityHome.equals(mType)
                    ).show(getChildFragmentManager());
                }
                return null;
            }
        });
    }

    private void updateTopView(HnMallListModel.DBean.ListBean listBean) {
        if (mActivity == null) return;
        if (HnPersonalityTireFragment.PersonalitySoundWave.equals(listBean.getOrnament_category())){
            //发言光波
            ((HnPersonalityMallActivity) mActivity).updatePreviewMagic(listBean.getOrnament_source());
        }else if (HnPersonalityTireFragment.PersonalityFrame.equals(listBean.getOrnament_category())){
            //个性头饰
            ((HnPersonalityMallActivity) mActivity).updatePreviewWear(listBean.getOrnament_source(),listBean.getOrnament_svga_source());
        }
/*
        if (HnPersonalityTireFragment.PersonalitySoundWave.equals(mType)){
            //发言光波
            ((HnPersonalityMallActivity) mActivity).updatePreviewMagic(listBean.getOrnament_source());
        }else if (HnPersonalityTireFragment.PersonalityFrame.equals(mType)){
            //个性头饰
            ((HnPersonalityMallActivity) mActivity).updatePreviewWear(listBean.getOrnament_source());
        }
*/
    }

    private void updateBottomBar(HnMallListModel.DBean.ListBean listBean) {
        if (rlBottom == null || rlCoinPrice == null || tvHint == null) return;
        if (listBean == null){
            ExtKt.visible(rlBottom,false);
            return;
        }
        if (rlBottom.getVisibility() != View.VISIBLE){
            ExtKt.visible(rlBottom,true);
        }
        if (HnMallListModel.BuyTypeScore.equals(listBean.getOrnament_buy_category())){
            ExtKt.visible(rlCoinPrice,true);
            ExtKt.visible(tvHint,false);
            tvCoinNum.setText(listBean.getOrnament_sale_score() + "积分");
            tvCoinNum.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_integral_small,0,0,0);
            if ("-1".equals(listBean.getOrnament_effective_day())){
                tvDay.setText("（永久）");
            }else {
                tvDay.setText("（" + listBean.getOrnament_effective_day() + "天）");
            }
        }else if (HnMallListModel.BuyTypeCoin.equals(listBean.getOrnament_buy_category())){
            ExtKt.visible(rlCoinPrice,true);
            ExtKt.visible(tvHint,false);
            tvCoinNum.setText(listBean.getOrnament_sale_coin() + "" + HnAppConfigUtil.getCoinName());
            tvCoinNum.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_coin_48,0,0,0);
            if ("-1".equals(listBean.getOrnament_effective_day())){
                tvDay.setText("（永久）");
            }else {
                tvDay.setText("（" + listBean.getOrnament_effective_day() + "天）");
            }
        }else if (!TextUtils.isEmpty(listBean.getOrnament_get_desc())){
            ExtKt.visible(rlCoinPrice,false);
            ExtKt.visible(tvHint,true);
            tvHint.setText(listBean.getOrnament_get_desc() + "");
        }else {
            ExtKt.visible(rlBottom,false);
        }
    }

    private void buySuccess() {
        if (mActivity != null && !mActivity.isFinishing()){
            mActivity.setTipDialog("购买成功", HnTipDialog.Builder.ICON_TYPE_SUCCESS);
        }
    }

    @Override
    public void fetchData() {
        if (mMallBiz != null){
            mMallBiz.getMallList(mPage,mType,!Score.equals(mType));
        }
    }

    @Override
    public void requesting() { }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mMallBiz == null) return;
        if (mMallBiz.MallData.equals(type)) {
            refreshFinish();
            HnMallListModel model = (HnMallListModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
                showEmptyView();
            } else {
                if (mPage == 1) {
                    mAdapter.setList(model.getD().getList());
                    if (!mAdapter.getData().isEmpty()){
                        updateBottomBar(mAdapter.getItem(0));
                        updateTopView(mAdapter.getItem(0));
                    }
                }else {
                    mAdapter.addData(model.getD().getList());
                }

                showEmptyView();
                HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.getData().size());
            }
        }else if (mMallBiz.MallBuy.equals(type)) {
            mActivity.done();
            HnStringModel model = (HnStringModel) obj;
            if (model == null || model.getD() == null){
                return;
            }
            if ("Y".equals(model.getD().getSet_flg())) {
                HnUserControl.getInstance().getUserInfo().setUser_frame_source(response);
            }
            buySuccess();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mMallBiz == null) return;
        if (mMallBiz.MallData.equals(type)) {
            refreshFinish();
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.getData().size());
            if (mPage == 1 && mAdapter.getData().isEmpty()) {
                updateBottomBar(null);
            }
        }else if (mMallBiz.MallBuy.equals(type)) {
            mActivity.done();
            if (getActivity() == null) return;

            if (HnServiceErrorUtil.USER_COIN_NOT_ENOUGH == code) {
                CommDialog.newInstance(mActivity)
                        .setClickTwoListener(new CommDialog.TwoSelDialog() {
                            @Override
                            public void leftClick() { }
                            @Override
                            public void rightClick() {
                                if (mActivity != null && !mActivity.isFinishing()){
                                    HnRechargeCoinActivity.luncher(mActivity);
                                }
                            }
                        })
                        .setTitleHint("余额不足")
                        .setContent(HnServiceErrorUtil.getUserCoinNotEnoughDialogContent(
                                code, msg, "当前钻石不足，是否充值？"))
                        .setRightText("充值")
                        .show();
            } else if (HnServiceErrorUtil.USER_SCORE_NOT_ENOUGH == code) {
                CommDialog.newInstance(mActivity)
                        .setClickListen(new CommDialog.TwoSelDialog() {
                            @Override
                            public void leftClick() { }
                            @Override
                            public void rightClick() {
                                if (mActivity != null && !mActivity.isFinishing()){
                                    HnMineSignAndTaskActivity.luncher(mActivity);
                                }
                            }
                        })
                        .setTitleHint("积分不足")
                        .setContent("当前积分不足，是否前往获取？")
                        .setRightText("前往")
                        .show();
            }else {
                if (!TextUtils.isEmpty(msg)){
                    HnToastUtils.showBottomToast(msg);
                }
            }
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

}
