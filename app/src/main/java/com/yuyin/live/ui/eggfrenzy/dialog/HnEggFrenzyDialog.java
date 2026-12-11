package com.yuyin.live.ui.eggfrenzy.dialog;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.svga.SVGAUtilKt;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.view.loading.ZLoadingView;
import com.opensource.svgaplayer.SVGACallback;
import com.opensource.svgaplayer.SVGADrawable;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.yuyin.live.ui.eggfrenzy.model.HnEggHammerModel;
import com.reslibrarytwo.model.HnUserEggInfoModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.biz.HnEggBiz;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;


/**
 * 类描述：金蛋
 * Version:  1.0.0
 */
public class HnEggFrenzyDialog extends AppCompatDialogFragment implements BaseRequestStateListener {

    private final String HAMMER_ONE = "hammerOne";
    private final String HAMMER_TEN = "hammerTen";
    private final String HAMMER_HUNDRED = "hammerHundred";
    private final String HAMMER_AUTO = "hammerAuto";

    private static HnEggFrenzyDialog sDialog;
    @BindView(R.id.mTvHammerNum)
    TextView mTvHammerNum;

    @BindView(R.id.mSVGAImage)
    SVGAImageView mSVGAImage;
    @BindView(R.id.mIvAutoHammer)
    FrescoImageView mIvAutoHammer;
    @BindView(R.id.mIvHammerOne)
    FrescoImageView mIvHammerOne;
    @BindView(R.id.mIvHammerTen)
    FrescoImageView mIvHammerTen;
    @BindView(R.id.mIvHammerHundred)
    FrescoImageView mIvHammerHundred;
    @BindView(R.id.mZLoadingView)
    ZLoadingView mZLoadingView;
    @BindView(R.id.mIvGift)
    FrescoImageView mIvGift;

    private BaseActivity mActivity;

    private String mRoomId;
    private HnEggBiz mEggBiz;
    private HnUserEggInfoModel.DBean mBean;
    private List<HnEggHammerModel.DBean.GiftBean> mGiftData = new ArrayList<>();
    private String mHammerType;

    private boolean autoHammering = false;
    private Unbinder mUnbinder;
    
    // 预加载的 SVGA 动画实体和 Drawable
    private SVGAVideoEntity mSvgaStartOne;
    private SVGAVideoEntity mSvgaStartTen;
    private SVGAVideoEntity mSvgaStop;
    private SVGADrawable mSvgaStartOneDrawable;
    private SVGADrawable mSvgaStartTenDrawable;
    private SVGADrawable mSvgaStopDrawable;
    private boolean mSvgaPreloaded = false;
    
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if(mUnbinder!=null)mUnbinder.unbind();
        releaseSvgaResources();
    }
    public static synchronized HnEggFrenzyDialog newInstance(String roomId) {

        Bundle args = new Bundle();
        if (sDialog == null)
            sDialog = new HnEggFrenzyDialog();
        args.putString("roomId", roomId);
        sDialog.setArguments(args);
        return sDialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public void onPause() {
        super.onPause();
        reseHammertState();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        mRoomId = getArguments().getString("roomId");
        mEggBiz = new HnEggBiz(mActivity);
        mEggBiz.setListener(this);
        View view = View.inflate(mActivity, R.layout.dialog_egg_frenzy, null);
        mUnbinder= ButterKnife.bind(this, view);
        setHammerState(true);

        initSvgaImageView(false);

        Dialog dialog = new Dialog(mActivity, R.style.PXBottomTraDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.BOTTOM);

        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = mActivity.getWindowManager().getDefaultDisplay().getWidth();
        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 1.2);
        alertWindow.setAttributes(params);

        mEggBiz.getUserEggInfo(mRoomId);
        
        // 预加载 SVGA 动画，避免切换时的空白时间差
        preloadSvgaAnimations();
        
        return dialog;
    }

    private void initSvgaImageView(boolean isStart) {
        if (mSVGAImage == null) return;
        mSVGAImage.stopAnimation(false);
        mSVGAImage.setLoops(0);
        
        // 优先使用预加载的 Drawable，避免空白时间差
        SVGADrawable targetDrawable = null;
        SVGAVideoEntity targetEntity = null;
        
        if (isStart) {
            if (HAMMER_AUTO.equals(mHammerType) || HAMMER_ONE.equals(mHammerType)) {
                targetDrawable = mSvgaStartOneDrawable;
                targetEntity = mSvgaStartOne;
            } else {
                targetDrawable = mSvgaStartTenDrawable;
                targetEntity = mSvgaStartTen;
            }
        } else {
            targetDrawable = mSvgaStopDrawable;
            targetEntity = mSvgaStop;
        }
        
        // 如果有预加载的 Drawable，直接使用
        if (targetDrawable != null) {
            try {
                // 如果是需要动态替换图片的类型，重新创建 drawable
                if (isStart && (HAMMER_AUTO.equals(mHammerType) || HAMMER_ONE.equals(mHammerType))) {
                    if (!mGiftData.isEmpty() && targetEntity != null) {
                        SVGADynamicEntity dynamicEntity = new SVGADynamicEntity();
                        dynamicEntity.setDynamicImage(mGiftData.get(0).getGift_logo(), "img_433");
                        SVGADrawable drawable = new SVGADrawable(targetEntity, dynamicEntity);
                        mSVGAImage.setImageDrawable(drawable);
                    } else {
                        mSVGAImage.setImageDrawable(targetDrawable);
                    }
                } else {
                    mSVGAImage.setImageDrawable(targetDrawable);
                }
                mSVGAImage.stepToFrame(0, true);
                return;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        
        // 回退到异步加载方式
        String path;
        if (isStart) {
//            if (HAMMER_AUTO.equals(mHammerType) || HAMMER_ONE.equals(mHammerType)) {
//                path = "svga_egg_start_1";
//            } else {
//                path = "svga_egg_start_10";
//            }
            path = "svga_egg_start_1";
        } else {
            path = "svga_egg_stop";
        }
        SVGAUtilKt.loadSVGAFromAssets(mSVGAImage, "game/" + path + ".svga", new Function1<SVGAVideoEntity, Unit>() {
            @Override
            public Unit invoke(SVGAVideoEntity svgaVideoEntity) {
                try {
                    if (mSVGAImage == null) return null;
                    if (HAMMER_AUTO.equals(mHammerType) || HAMMER_ONE.equals(mHammerType)) {
                        if (!mGiftData.isEmpty()) {
                            SVGADynamicEntity dynamicEntity = new SVGADynamicEntity();
                            dynamicEntity.setDynamicImage(mGiftData.get(0).getGift_logo(), "img_433");
                            SVGADrawable drawable = new SVGADrawable(svgaVideoEntity, dynamicEntity);
                            mSVGAImage.setImageDrawable(drawable);
                        } else {
                            mSVGAImage.setVideoItem(svgaVideoEntity);
                        }
                    } else {
                        mSVGAImage.setVideoItem(svgaVideoEntity);
                    }
                    mSVGAImage.stepToFrame(0, true);
                } catch (Exception e) {
                }
                return null;
            }
        }, () -> null);
    }

    /**
     * 预加载所有 SVGA 动画，避免切换时的空白时间差
     */
    private void preloadSvgaAnimations() {
        if (mSvgaPreloaded) return;
        
        // 预加载 svga_egg_start_1
        SVGAUtilKt.loadSVGAFromAssets(mSVGAImage, "game/svga_egg_start_1.svga", new Function1<SVGAVideoEntity, Unit>() {
            @Override
            public Unit invoke(SVGAVideoEntity svgaVideoEntity) {
                mSvgaStartOne = svgaVideoEntity;
                mSvgaStartOneDrawable = new SVGADrawable(svgaVideoEntity);
                checkPreloadComplete();
                return null;
            }
        }, () -> null);
        
//        // 预加载 svga_egg_start_10
//        SVGAUtilKt.loadSVGAFromAssets("game/svga_egg_start_10.svga", new Function1<SVGAVideoEntity, Unit>() {
//            @Override
//            public Unit invoke(SVGAVideoEntity svgaVideoEntity) {
//                mSvgaStartTen = svgaVideoEntity;
//                mSvgaStartTenDrawable = new SVGADrawable(svgaVideoEntity);
//                checkPreloadComplete();
//                return null;
//            }
//        }, () -> null);
        
        // 预加载 svga_egg_stop
        SVGAUtilKt.loadSVGAFromAssets(mSVGAImage, "game/svga_egg_stop.svga", new Function1<SVGAVideoEntity, Unit>() {
            @Override
            public Unit invoke(SVGAVideoEntity svgaVideoEntity) {
                mSvgaStop = svgaVideoEntity;
                mSvgaStopDrawable = new SVGADrawable(svgaVideoEntity);
                checkPreloadComplete();
                return null;
            }
        }, () -> null);
    }
    
    /**
     * 检查预加载是否完成
     */
    private void checkPreloadComplete() {
        if (mSvgaStartOne != null && mSvgaStartTen != null && mSvgaStop != null) {
            mSvgaPreloaded = true;
        }
    }
    
    /**
     * 释放预加载的 SVGA 资源，避免内存泄漏
     */
    private void releaseSvgaResources() {
        if (mSVGAImage != null) {
            mSVGAImage.stopAnimation(true);
            mSVGAImage.clearAnimation();
            mSVGAImage.setCallback(null);
            mSVGAImage.setImageDrawable(null);
        }
        
        // 释放预加载的资源
        mSvgaStartOne = null;
        mSvgaStartTen = null;
        mSvgaStop = null;
        mSvgaStartOneDrawable = null;
        mSvgaStartTenDrawable = null;
        mSvgaStopDrawable = null;
        mSvgaPreloaded = false;
    }
  
    private void startHammerAnimation() {
        if (mSVGAImage == null) return;
        initSvgaImageView(true);
        mSVGAImage.setCallback(new SVGACallback() {
            @Override
            public void onPause() { }
            @Override
            public void onFinished() { }
            @Override
            public void onRepeat() {
                if (mSVGAImage == null || mIvGift == null || getActivity() == null || isDetached())
                    return;
                mSVGAImage.setCallback(null);
                initSvgaImageView(false);
                switch (mHammerType) {
                    case HAMMER_AUTO:
                        if (autoHammering){
                            hammerEgg(HAMMER_AUTO, false);
                        }
                        break;
                    case HAMMER_ONE:
                        reseHammertState();
                        if (mGiftData != null && mGiftData.size() > 0) {
                            // 使用精美礼物展示弹窗，传递 hammerOne=true 显示查看更多记录按钮
                            HnEggGiftShowDialog.newInstance(mGiftData.get(0), true).show(mActivity.getSupportFragmentManager(), "giftShow");
                        }
                        break;
                    case HAMMER_TEN:
                    case HAMMER_HUNDRED:
                        reseHammertState();
                        if (mGiftData != null && mGiftData.size() > 0) {
                            // 先显示精美礼物展示弹窗，点击查看更多记录时打开完整列表
                            HnEggGiftShowDialog.newInstance(mGiftData.get(0), false, mGiftData).show(mActivity.getSupportFragmentManager(), "giftShow");
                        }
                        break;
                    default:
                        reseHammertState();
                        break;
                }
            }
            @Override
            public void onStep(int i, double v) { }
        });

    }

    private void reseHammertState() {
        mHammerType = "";
        autoHammering = false;
        setHammerState(true);
        setHammerNum();
    }

    private void setHammerState(boolean select) {
        if (mIvAutoHammer == null || isDetached()) return;
        if (!HAMMER_AUTO.equals(mHammerType)) {
            mIvAutoHammer.setEnabled(select);
        }
        mIvHammerOne.setEnabled(select);
        mIvHammerTen.setEnabled(select);
        mIvHammerHundred.setEnabled(select);

        if (select){
            mIvAutoHammer.setImageResource(R.drawable.icon_egg_za_auto);
            mIvHammerOne.setImageResource(R.drawable.icon_egg_za_1);
            mIvHammerTen.setImageResource(R.drawable.icon_egg_za_10);
            mIvHammerHundred.setImageResource(R.drawable.icon_egg_za_100);
        }else {
            mIvAutoHammer.setImageResource(R.drawable.icon_egg_za_auto_unselect);
            mIvHammerOne.setImageResource(R.drawable.icon_egg_za_1_unselect);
            mIvHammerTen.setImageResource(R.drawable.icon_egg_za_10_unselect);
            mIvHammerHundred.setImageResource(R.drawable.icon_egg_za_100_unselect);
        }
//        mIvAutoHammer.setSelected(select);
//        mIvHammerOne.setSelected(select);
//        mIvHammerTen.setSelected(select);
//        mIvHammerHundred.setSelected(select);
    }

    /**
     * dialog消失
     */
    private void dialogDismiss() {
        if (sDialog != null) {
            sDialog.dismissAllowingStateLoss();
            sDialog = null;
        }
    }

    @Override
    public void dismiss() {
        super.dismiss();
        sDialog = null;
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "eggFrenzy");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }


    @OnClick({R.id.mTvHammerNum, R.id.mIvRank, R.id.mIvSetting, R.id.mIvHint, R.id.mIvLog, R.id.mIvAutoHammer, R.id.mIvHammerOne, R.id.mIvHammerTen, R.id.mIvHammerHundred})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvHammerNum:
                showBuyHanmmer();
                break;
            case R.id.mIvRank:
                HnEggRankDialog.newInstance().show(mActivity.getSupportFragmentManager(), "eggRank");
                break;
            case R.id.mIvSetting:
                if (mBean == null) return;
                HnEggSettingDialog.newInstance(mBean.getNotice_gift_flg()).setOnSettingSuccessListener(new HnEggSettingDialog.OnSettingSuccessListener() {
                    @Override
                    public void success(String flg) {
                        if (mBean == null) mBean = new HnUserEggInfoModel.DBean();
                        mBean.setNotice_gift_flg(flg);
                    }
                }).show(mActivity.getSupportFragmentManager(), "eggSet");

                break;
            case R.id.mIvHint:
                if (mBean == null || TextUtils.isEmpty(mBean.getActivity_rule_url())) return;
                HnEggHowPlayDialog.newInstance(mBean.getActivity_rule_url(),HnUiUtils.getString(R.string.how_play)).show(mActivity.getSupportFragmentManager(), "howPlay");
                break;
            case R.id.mIvLog:
                HnEggWinningLogsDialog.newInstance().show(mActivity.getSupportFragmentManager(), "winningLogs");
                break;

            case R.id.mIvAutoHammer:
                if(HnUserControl.getInstance().isTouristUser()){
                    HnBindPhoneHintActivity.luncher(getActivity());
                    return;
                }
                if (autoHammering) {
                    reseHammertState();
                } else {
                    hammerEgg(HAMMER_AUTO, true);
                }

                break;
            case R.id.mIvHammerOne:
                if(HnUserControl.getInstance().isTouristUser()){
                    HnBindPhoneHintActivity.luncher(getActivity());
                    return;
                }
                hammerEgg(HAMMER_ONE, true);
                break;
            case R.id.mIvHammerTen:
                if(HnUserControl.getInstance().isTouristUser()){
                    HnBindPhoneHintActivity.luncher(getActivity());
                    return;
                }
                hammerEgg(HAMMER_TEN, true);
                break;
            case R.id.mIvHammerHundred:
                if(HnUserControl.getInstance().isTouristUser()){
                    HnBindPhoneHintActivity.luncher(getActivity());
                    return;
                }
                hammerEgg(HAMMER_HUNDRED, true);
                break;
        }
    }

    private void showBuyHanmmer() {
        if (mBean == null) return;
        HnEggBuyHammerDialog.newInstance(mRoomId, mBean.getEggs_hammer_coin()).setOnBuySuccessListener(new HnEggBuyHammerDialog.OnBuySuccessListener() {
            @Override
            public void buySuccess(int num) {
                if (mBean == null) mBean = new HnUserEggInfoModel.DBean();
                mBean.setHammer_number(num);
                setHammerNum();

            }
        }).show(mActivity.getSupportFragmentManager(), "buyEgg");
    }

    private void hammerEgg(String type, boolean click) {
        if (mBean == null) return;
        if (mSVGAImage == null) return;
        if (1 > mBean.getHammer_number()) {
            showBuyHammerDialog();
            return;
        }
        switch (type) {
            case HAMMER_ONE:
                mHammerType = type;
                setHammerState(false);
                mEggBiz.hammerEgg(1, mRoomId, click);
                break;
            case HAMMER_TEN:
                if (10 > mBean.getHammer_number()) {
                    showBuyHammerDialog();
                    return;
                }
                mHammerType = type;
                setHammerState(false);
                mEggBiz.hammerEgg(10, mRoomId, click);
                break;
            case HAMMER_HUNDRED:
                if (100 > mBean.getHammer_number()) {
                    showBuyHammerDialog();
                    return;
                }
                mHammerType = type;
                setHammerState(false);
                mEggBiz.hammerEgg(100, mRoomId, click);
                break;
            case HAMMER_AUTO:

                autoHammering = true;
                mHammerType = type;
                setHammerState(false);
                mEggBiz.hammerEgg(1, mRoomId, click);
                break;
        }

    }

    private void showBuyHammerDialog() {
        reseHammertState();
        CommDialog.newInstance(getActivity()).setClickListen(new CommDialog.TwoSelDialog() {
            @Override
            public void leftClick() {

            }

            @Override
            public void rightClick() {
                showBuyHanmmer();
            }
        })
                .setContent("锤子数量不足，请购买锤子").showDialog();
    }

    @Override
    public void requesting() {
        if (mZLoadingView != null) mZLoadingView.setVisibility(View.VISIBLE);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (getActivity() == null || mEggBiz == null || isDetached()) return;
        if (mZLoadingView != null) mZLoadingView.setVisibility(View.GONE);
        if (mEggBiz.UserEggInfo.equals(type)) {
            HnUserEggInfoModel model = (HnUserEggInfoModel) obj;
            mBean = model.getD();
            setMessage();
        } else if (mEggBiz.UserEggHammer.equals(type)) {
            HnEggHammerModel model = (HnEggHammerModel) obj;
            if (model.getD() == null || model.getD().getGift() == null || model.getD().getGift().size() == 0)
                return;
            mGiftData.clear();
            mGiftData.addAll(model.getD().getGift());
            if (mBean == null) mBean = new HnUserEggInfoModel.DBean();
            mBean.setHammer_number(model.getD().getHammer_number());
            setHammerNum();
            if (HAMMER_ONE.equals(mHammerType) || HAMMER_AUTO.equals(mHammerType)) {
                FrescoExtKt.setControllerOriginal(mIvGift, mGiftData.get(0).getGift_logo());
            }
            if (HAMMER_AUTO.equals(mHammerType)) {
//                mTvAutoHammer.setText("停止金蛋");
            }
            startHammerAnimation();
        }
    }


    @Override
    public void requestFail(String type, int code, String msg) {
        if (getActivity() == null || mEggBiz == null) return;
        if (mZLoadingView != null) mZLoadingView.setVisibility(View.GONE);
        HnToastUtils.showBottomToast(msg);
        if (mEggBiz.UserEggHammer.equals(type)) {
            reseHammertState();
            if (HnServiceErrorUtil.EGG_HAMMER_NOT_ENOUGH == code) {
                showBuyHammerDialog();
            }
        }

    }

    private void setMessage() {
        if (getActivity() == null || mBean == null) return;
        HnUserControl.getInstance().setUserCoin(mBean.getUser_coin() + "");
        setHammerNum();
    }

    private void setHammerNum() {
        if (mBean == null) return;
        if (mTvHammerNum != null) {
            mTvHammerNum.setText(mBean.getHammer_number() + "");
        }
        if (mIvAutoHammer != null){
//            mTvAutoHammer.setText(HnUiUtils.getString(R.string.auto_hanmmer_egg) + mBean.getHammer_number());
        }
    }

    //#############################################       一次礼物动画     ###################################################################

    private AnimatorSet mGiftAnimator;

    private void startAnimator() {
        if (mIvGift == null) return;
        if (HAMMER_AUTO.equals(mHammerType) || HAMMER_ONE.equals(mHammerType)){
            if (mGiftAnimator == null) {
                mGiftAnimator = new AnimatorSet();
                mGiftAnimator.playSequentially(getEnterAnimator(mIvGift), getMiddleAnimator(mIvGift), getExitAnimator(mIvGift));
                mGiftAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
                mGiftAnimator.addListener(new Animator.AnimatorListener() {
                    @Override
                    public void onAnimationStart(Animator animator) {
                    }

                    @Override
                    public void onAnimationEnd(Animator animator) {
                        if (mIvGift == null || mSVGAImage == null) {
                            return;
                        }
                        mIvGift.setVisibility(View.GONE);
                        mSVGAImage.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                if (mSVGAImage == null || mIvGift == null || getActivity() == null || isDetached()){
                                    return;
                                }
                                if (View.VISIBLE == mIvGift.getVisibility()){
                                    mIvGift.setVisibility(View.GONE);
                                }


                            }
                        }, 250);

                    }

                    @Override
                    public void onAnimationCancel(Animator animator) {

                    }

                    @Override
                    public void onAnimationRepeat(Animator animator) {

                    }
                });
            }
            mIvGift.setVisibility(View.VISIBLE);
            mGiftAnimator.start();
        }else {
            mIvGift.setVisibility(View.GONE);
            reseHammertState();
            if (mGiftData != null && mGiftData.size() > 0) {
                HnEggNowLogDialog.newInstance(mGiftData).show(mActivity.getSupportFragmentManager(), "nowLog");
            }
        }

    }

    private AnimatorSet getEnterAnimator(final View view) {
        ObjectAnimator alpha = ObjectAnimator.ofFloat(view, View.ALPHA, 0.9f, 1f);
        ObjectAnimator scaleX = ObjectAnimator.ofFloat(view, View.SCALE_X, 0.4f, 1f);
        ObjectAnimator scaleY = ObjectAnimator.ofFloat(view, View.SCALE_Y, 0.4f, 1f);
        AnimatorSet enter = new AnimatorSet();
        enter.setDuration(350);
        enter.setInterpolator(new AccelerateDecelerateInterpolator());
        enter.playTogether(alpha, scaleX, scaleY);
        enter.setTarget(view);
        return enter;
    }

    private ObjectAnimator getMiddleAnimator(final View view) {
        PropertyValuesHolder scaleXValuesHolder = PropertyValuesHolder.ofFloat("scaleX",
                1.0f, 0.9f, 1.0f);
        PropertyValuesHolder scaleYValuesHolder = PropertyValuesHolder.ofFloat("scaleY",
                1.0f, 0.9f, 1.0f);
        ObjectAnimator mEggAnimation = ObjectAnimator.ofPropertyValuesHolder(view, scaleXValuesHolder, scaleYValuesHolder);
        mEggAnimation.setDuration(400);
        mEggAnimation.setRepeatCount(1);
        mEggAnimation.start();
        return mEggAnimation;
    }

    private AnimatorSet getExitAnimator(final View view) {

        ObjectAnimator alpha = ObjectAnimator.ofFloat(view, View.ALPHA, 1.0f, 0.1f);
        ObjectAnimator scaleX = ObjectAnimator.ofFloat(view, View.SCALE_X, 1.0f, 0.6f);
        ObjectAnimator scaleY = ObjectAnimator.ofFloat(view, View.SCALE_Y, 1.0f, 0.6f);
        AnimatorSet enterSmall = new AnimatorSet();
        enterSmall.playTogether(alpha, scaleX, scaleY);
        enterSmall.setDuration(200);
        enterSmall.setInterpolator(new DecelerateInterpolator());
        enterSmall.setTarget(view);

        return enterSmall;
    }


}
