package com.yuyin.live.activity.heartbeat;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;

import com.airbnb.lottie.LottieAnimationView;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.svga.SVGAUtilKt;
import com.hn.library.utils.DateUtils;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnToastUtils;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.model.HnHeartbeatCardModel;
import com.reslibrarytwo.model.HnHeartbeatConfigModel;
import com.reslibrarytwo.model.HnHeartbeatMatchTechnicianModel;
import com.reslibrarytwo.model.HnSkillOrderCenterModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.account.dailog.HnRechargeHearBeatDialog;
import com.yuyin.live.ui.heartbeat.activity.HnHeartbeatCallVoiceActivity;
import com.yuyin.live.ui.heartbeat.activity.HnHeartbeatCardFragment;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.biz.HnHeartBeatCallBiz;

import java.math.BigDecimal;
import java.util.concurrent.TimeUnit;

import butterknife.BindView;
import butterknife.OnClick;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/**
 * 创建日期：2022/3/24 5:50 下午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明： 心动信号首页
 */
public class HnHeartbeatHomeActivity extends BaseActivity implements BaseRequestStateListener {
    //背景SVG
    @BindView(R.id.svg_bg)
    SVGAImageView mSvgBg;

    @BindView(R.id.view_status)
    View mViewStatus;
    //主页背景
    @BindView(R.id.iv_bg)
    ImageView mIvBg;
    //心动连麦按钮
    @BindView(R.id.iv_tab_normal)
    ImageView mIvTabNormal;
    //挚爱连麦按钮
    @BindView(R.id.iv_tab_super)
    ImageView mIvTabSuper;
    //立即匹配按钮
    @BindView(R.id.siv_call)
    SVGAImageView mSivCall;
    //价格
    @BindView(R.id.tv_coin)
    TextView mTvCoin;
    //折扣价格
    @BindView(R.id.tv_discount_coin)
    TextView mTvDiscountCoin;
    //折扣时间
    @BindView(R.id.tv_discount_time)
    TextView mTvDiscountTime;
    //折扣标签
    @BindView(R.id.iv_discount_tag)
    ImageView mIvDiscountTag;
    //性别切换
    @BindView(R.id.lottie_sex_switch)
    LottieAnimationView mLottieSexSwitch;

    //卡片标识符 true=挚爱卡片 false=心动卡片
    private boolean isSuper;
    //筛选的性别标识符 true=男 false=女
    private boolean isBoy;

    private HnHeartBeatCallBiz mCallBiz;
    //规则链接
    private String mRuleUrl;
    //心动模式价格
    private HnHeartbeatConfigModel.Price mNormalPrice;
    //挚爱模式价格
    private HnHeartbeatConfigModel.Price mSuperPrice;
    //语音配置项
    private HnHeartbeatConfigModel.Config mConfig;

    @Override
    public int getContentViewId() {
        return R.layout.aciviity_heartbeat_home;
    }

    private void updateCheckedState() {
        playCallButtonAnimation();
        updateCoin();
        if (isSuper) {
            mIvBg.setImageResource(R.drawable.heartbeat_home_bg_super);
            mIvTabSuper.setImageResource(R.drawable.icon_heartbeat_super_tab_checked);
            mIvTabNormal.setImageResource(R.drawable.icon_heartbeat_tab_normal_unchecked);
        } else {
            mIvBg.setImageResource(R.drawable.heartbeat_home_bg_normal);
            mIvTabNormal.setImageResource(R.drawable.icon_heartbeat_tab_normal_checked);
            mIvTabSuper.setImageResource(R.drawable.icon_heartbeat_super_tab_unchecked);
        }
        reloadCardData();
    }

    private void playBgAnimation() {
        SVGAUtilKt.loadSVGAFromAssets(mSvgBg, "heartbeat/call_voice_bg.svga", new Function1<SVGAVideoEntity, Unit>() {
            @Override
            public Unit invoke(SVGAVideoEntity videoItem) {
                mSvgBg.setVideoItem(videoItem);
                mSvgBg.startAnimation();
                return null;
            }
        }, () -> {
            return null;
        });
    }

    private void stopBgAnimation() {
        mSvgBg.stopAnimation();
    }

    @OnClick({R.id.iv_tab_normal, R.id.iv_tab_super, R.id.siv_call, R.id.tv_rule, R.id.lottie_sex_switch, R.id.iv_back})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.iv_back:
                finish();
                break;
            //心动连麦tab
            case R.id.iv_tab_normal:
                if (!isSuper) {
                    return;
                }
                isSuper = false;
                updateCheckedState();
                break;
            //挚爱连麦tab
            case R.id.iv_tab_super:
                if (isSuper) {
                    return;
                }
                isSuper = true;
                updateCheckedState();
                break;
            //呼叫
            case R.id.siv_call:
                if (HnPrefUtils.getBoolean(HnConstants.Setting.IS_IN_CALL_VOICE, false)) {
                    HnToastUtils.showCenterToast("当前正在通话中，结束通话再来吧");
                    return;
                }

                if (Hawk.contains(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN)) {
                    HnToastUtils.showCenterToast("请退出房间在进行匹配哦...");
                    return;
                }
                if (isRechargeCoin()) {
                    //充值
                    rechargeCoin();
                } else {
                    //匹配下单
                    matchTechnician();
                }
                break;
            //规则
            case R.id.tv_rule:
                if (!TextUtils.isEmpty(mRuleUrl)) {
                    HnWebActivity.luncher(this, "心动连麦规则", mRuleUrl, HnWebActivity.Rule);
                }
                break;
            //性别切换
            case R.id.lottie_sex_switch:
                if (isBoy) {
                    playSexSwitchAnimation(0.5f, 1f);
                } else {
                    playSexSwitchAnimation(0f, 0.5f);
                }
                isBoy = !isBoy;
                reloadCardData();
                break;
        }
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setImmersionStatue();
        setShowTitleBar(false);
        addConstraintStatusBar(mViewStatus);
        playCallButtonAnimation();
        initSexSwitchAnimation();
        playBgAnimation();
    }

    @Override
    public void getInitData() {
        mCallBiz = new HnHeartBeatCallBiz(this);
        mCallBiz.setListener(this);
        reloadCardData();
    }

    private void playCallButtonAnimation() {
        String path = isSuper ? "heartbeat/home_super_match_bg.svga" : "heartbeat/home_normal_match_bg.svga";
        SVGAImageView svgaImageView = mSivCall;
        SVGAUtilKt.loadSVGAFromAssets(svgaImageView, path, new Function1<SVGAVideoEntity, Unit>() {
            @Override
            public Unit invoke(SVGAVideoEntity videoItem) {
                svgaImageView.setVideoItem(videoItem);
                svgaImageView.startAnimation();
                return null;
            }
        }, () -> {
            return null;
        });
    }

    private void stopCallButtonAnimation() {
        SVGAImageView svgaImageView = mSivCall;
        svgaImageView.stopAnimation();
    }


    /**
     * 初始化性别切换动画
     */
    private void initSexSwitchAnimation() {
        mLottieSexSwitch.setAnimation("heartbeat/home_sex_swtich.json");
        mLottieSexSwitch.setImageAssetsFolder("heartbeat/images");
        float progress = 0;
        String userGender = HnUserControl.getInstance().getUserGender();
        if (HnConstants.BOY.equals(userGender)) {
            progress = 1.0f;
            isBoy = false;
        } else if (HnConstants.GIRL.equals(userGender)) {
            progress = 0.5f;
            isBoy = true;
        }
        mLottieSexSwitch.setProgress(progress);
    }

    @Override
    protected void onStop() {
        super.onStop();
        stopBgAnimation();
    }

    private ValueAnimator mValueAnimator;

    /**
     * 性别切换动画
     * 0.0 - 0.5 女->男
     * 0.5 -1.0 男->女
     */
    private void playSexSwitchAnimation(float... values) {
        stopSexSwitchAnimation();
        mValueAnimator = ValueAnimator.ofFloat(values);
        mValueAnimator.setDuration(500);
        mValueAnimator.setInterpolator(new LinearInterpolator());
        mValueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public void onAnimationUpdate(ValueAnimator animation) {
                float progress = (float) animation.getAnimatedValue();
                mLottieSexSwitch.setProgress(progress);
            }
        });
        mValueAnimator.start();
    }

    private void stopSexSwitchAnimation() {
        if (mValueAnimator != null) {
            mValueAnimator.cancel();
            mValueAnimator = null;
        }
    }


    @Override
    public void requesting() {
        showDoing("", null);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || isDestroyed() || mCallBiz == null) return;
        done();
        if (mCallBiz.HEARTBEAT_CONFIG.equals(type)) {
            //获取心动配置
            HnHeartbeatConfigModel model = (HnHeartbeatConfigModel) obj;
            mRuleUrl = model.getD().getRule_url();

            mNormalPrice = model.getD().getPrice().get(0);
            mSuperPrice = model.getD().getPrice().get(1);
            mConfig = model.getD();

            mTvCoin.setText("");
            updateCoin();
        } else if (mCallBiz.HEARTBEAT_MATCH.equals(type)) {
            HnHeartbeatMatchTechnicianModel model = (HnHeartbeatMatchTechnicianModel) obj;
            //匹配成功
            matchSuccess(model.getD().getUser_release_order_id());
        }
    }

    /**
     * 匹配成功，跳转语音通话界面
     */
    private void matchSuccess(String orderId) {
        HnSkillOrderCenterModel.DBean.ListBean model = new HnSkillOrderCenterModel.DBean.ListBean();
        model.setRelease_order_id(orderId);
        model.setCallVoiceStatus(HnHeartbeatCallVoiceActivity.WAITING_CONNECTION_STATUS);
        model.setOrder_type(isSuper ? HnConstants.HeartBeat.SUPER_ORDER : HnConstants.HeartBeat.NORMAL_ORDER);
        model.setOrder_coin(getOrderCoin());
        model.setUser_gender(isBoy ? HnConstants.BOY : HnConstants.GIRL);
        HnHeartbeatCallVoiceActivity.launch(this, mConfig, model);
    }


    /**
     * 是否需要充值银石
     */
    private boolean isRechargeCoin() {
        if (mConfig == null || mSuperPrice == null || mNormalPrice == null) {
            return true;
        }
        HnLogUtils.d("user_technician_coin：" + mConfig.getUser_technician_coin());
        BigDecimal coin = null;
        if (isSuper) {
            coin = new BigDecimal(mSuperPrice.discounts_price);
        } else {
            coin = new BigDecimal(mNormalPrice.discounts_price);
        }
        BigDecimal userCoin = new BigDecimal(mConfig.getUser_technician_coin());
//        BigDecimal userCoin = new BigDecimal(HnUserControl.getInstance().getUserDiamond());
        return userCoin.compareTo(coin) < 0;
    }

    /**
     * 充值金额
     */
    private void rechargeCoin() {
        if (mConfig == null || mSuperPrice == null || mNormalPrice == null) {
            return;
        }
        BigDecimal coin = null;
        if (isSuper) {
            coin = new BigDecimal(mSuperPrice.discounts_price);
        } else {
            coin = new BigDecimal(mNormalPrice.discounts_price);
        }
        HnUserControl.getInstance().getUserCoin();
        BigDecimal userCoin = new BigDecimal(mConfig.getUser_technician_coin());
//        BigDecimal userCoin = new BigDecimal(HnUserControl.getInstance().getUserDiamond());
        String rechargeCoin = coin.subtract(userCoin).multiply(new BigDecimal(mConfig.getMoney_to_coin())).toPlainString();
        HnRechargeHearBeatDialog dialog = HnRechargeHearBeatDialog.getInstance(rechargeCoin, mConfig.getMoney_to_coin());
        dialog.setOnRechargeListener(new HnRechargeHearBeatDialog.OnRechargeListener() {
            @Override
            public void onRechargeSuccess(String orderId) {
                //充值成功，继续去下单
                if (mConfig != null) {
                    mConfig.setUser_technician_coin(HnUserControl.getInstance().getUserDiamond());
                }
                matchTechnician();
            }
        });
        dialog.show(getSupportFragmentManager(), HnRechargeHearBeatDialog.class.getSimpleName());
    }

    @Override
    protected void onResume() {
        super.onResume();
        mCallBiz.getHeartbeatConfig();
    }

    /**
     * 获取订单金额
     */
    public String getOrderCoin() {
        if (isSuper && mSuperPrice != null) {
            return mSuperPrice.price;
        }
        if (mNormalPrice != null) {
            return mNormalPrice.price;
        }
        return null;
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        done();
        if (isFinishing() || mCallBiz == null) return;
        if (type.equals(mCallBiz.HEARTBEAT_MATCH) && code == 10070) {
            //金币余额不足，提示去充值
            rechargeCoin();
        } else {
            HnToastUtils.showCenterToast(msg);
        }
    }

    /**
     * 匹配下单
     */
    private void matchTechnician() {
        if (mCardFragment == null) {
            return;
        }
        HnHeartbeatCardModel.Card selectedCard = mCardFragment.getSelectedCard();
        if (selectedCard == null) {
            return;
        }
        mCallBiz.matchTechnician(selectedCard.getHeartbeat_card_id());
    }

    /**
     * 更新银石
     */
    private void updateCoin() {
        String coin = "";
        String discountCoin = "";
        String discountTime = "";
        boolean isDiscountActivity = false;
        boolean isCountdown = false;
        if (isSuper) {
            //挚爱连麦价格
            if (mSuperPrice != null) {
                coin = mSuperPrice.price;
                discountCoin = mSuperPrice.discounts_price;
                discountTime = mSuperPrice.discounts_date;
                isDiscountActivity = mSuperPrice.isDiscountActivity();
                isCountdown = mSuperPrice.isDiscountActivityCountdown();
            }
        } else {
            //普通连麦价格
            if (mNormalPrice != null) {
                coin = mNormalPrice.price;
                discountCoin = mNormalPrice.discounts_price;
                discountTime = mNormalPrice.discounts_date;
                isDiscountActivity = mNormalPrice.isDiscountActivity();
                isCountdown = mNormalPrice.isDiscountActivityCountdown();
            }
        }

        if (isDiscountActivity) {
            //有折扣活动
            mTvCoin.setText(String.format("%s%s", coin, HnAppConfigUtil.getDiamondName()));
            //中划线
            mTvCoin.getPaint().setFlags(Paint.STRIKE_THRU_TEXT_FLAG | Paint.ANTI_ALIAS_FLAG);
            mTvDiscountCoin.setText(String.format("优惠价 %s%s", discountCoin, HnAppConfigUtil.getDiamondName()));
            mTvDiscountTime.setText("限时半价 " + discountTime);

            if (isCountdown) {
                mIvDiscountTag.setImageResource(R.drawable.icon_heartbeat_discount_new_people);
                mCountdownNum = Long.valueOf(discountTime);
                startDiscountCountdown();
            } else {
                mIvDiscountTag.setImageResource(R.drawable.icon_heartbeat_discount_week);
            }
        } else {
            //无
            mTvCoin.setText(String.format("（%s%s）", coin, HnAppConfigUtil.getDiamondName()));
            mTvCoin.getPaint().setFlags(Paint.ANTI_ALIAS_FLAG);
        }
        mTvDiscountCoin.setVisibility(isDiscountActivity ? View.VISIBLE : View.INVISIBLE);
        mIvDiscountTag.setVisibility(isDiscountActivity ? View.VISIBLE : View.INVISIBLE);
        mTvDiscountTime.setVisibility(isDiscountActivity ? View.VISIBLE : View.INVISIBLE);
    }

    private long mCountdownNum;

    private Disposable mDiscountCountdown;

    /**
     * 开启折扣倒计时
     */
    @SuppressLint("CheckResult")
    private void startDiscountCountdown() {
        stopDiscountCountdown();
        String text = DateUtils.secondToTime(mCountdownNum);
        mTvDiscountTime.setText(text);
        mDiscountCountdown = Observable.interval(1, TimeUnit.SECONDS)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe((s) -> {
                    mCountdownNum--;
                    if (mCountdownNum <= 0) {
                        stopDiscountCountdown();
                        mTvDiscountTime.setText("");
                        mIvDiscountTag.setVisibility(View.GONE);
                        return;
                    }
                    String num = DateUtils.secondToTime(mCountdownNum);
                    mTvDiscountTime.setText(num);
                });
    }

    /**
     * 停止倒计时
     */
    private void stopDiscountCountdown() {
        if (mDiscountCountdown != null) {
            mDiscountCountdown.dispose();
            mDiscountCountdown = null;
        }
    }

    private HnHeartbeatCardFragment mCardFragment;

    private void reloadCardData() {
        mCardFragment = HnHeartbeatCardFragment.newInstance(isSuper, isBoy ? HnConstants.BOY : HnConstants.GIRL);
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fl_container, mCardFragment)
                .commitAllowingStateLoss();
//        mCallBiz.getHeartbeatCard(isSuper, isBoy ? HnConstants.BOY : HnConstants.GIRL);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopCallButtonAnimation();
        stopSexSwitchAnimation();
        stopDiscountCountdown();
    }
}
